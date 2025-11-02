package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcLogisticCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalLogisticCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcLogisticCarModelVersionImportProvider}
 * </p>
 * <p>
 * Description: FPC commercial car model version import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 14:56
 */
@Service
public class BCcExternalFpcLogisticCarModelVersionImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalFpcCommonAfterImportProvider {

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCsExternalFpcImportUtils.processData(
				() -> fpcDAO.getExternalFpcLogisticCarModelVersionItemList(
						aConfiguration.getFpcMarketMandantId(),
						aConfiguration.getMarketMandantId(),
						aConfiguration.getVehicleTypeCode(),
						false),
				aExternalFpcCarModelVersionOptionItemList -> updateImportedData(
						aExternalSystemLogId,
						aExternalFpcCarModelVersionOptionItemList,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void updateImportedData(
			BCcDataId aExternalSystemLogId,
			List<BCiExternalFpcLogisticCarModelVersionItemOTO> aExternalFpcLogisticCarModelVersionItemList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (BCiExternalFpcLogisticCarModelVersionItemOTO externalFpcLogisticCarModelVersionItemOTO : aExternalFpcLogisticCarModelVersionItemList) {
			BCcExternalCarLineEO externalCarLineEO = null;
			if (externalFpcLogisticCarModelVersionItemOTO.getExternalCarLineId() != null) {
				externalCarLineEO = carModelDAO.getExternalCarLine(externalFpcLogisticCarModelVersionItemOTO.getExternalCarLineId(), LockMode.NONE);
			}

			BCcExternalLogisticCarModelVersionEO externalLogisticCarModelVersionEO = new BCcExternalLogisticCarModelVersionEO();
			externalLogisticCarModelVersionEO.setExternalCarLine(externalCarLineEO);
			externalLogisticCarModelVersionEO.setLogisticCarModelVersionCode(externalFpcLogisticCarModelVersionItemOTO.getLogisticCarModelVersionCode());
			externalLogisticCarModelVersionEO.setLogisticCarModelVersionName(externalFpcLogisticCarModelVersionItemOTO.getLogisticCarModelVersionCode());
			externalLogisticCarModelVersionEO.setState(BCnCarModelAttributeState.OPEN);
			externalLogisticCarModelVersionEO.setSortOrder(1);
			externalLogisticCarModelVersionEO.setImportDate(externalSystemLogEO.getPerformedAt());

			validateAndInsertOrUpdate(
					externalLogisticCarModelVersionEO,
					List.of(externalFpcLogisticCarModelVersionItemOTO.getLogisticCarModelVersionCode()),
					carModelDAO::insertExternalLogisticCarModelVersion,
					aViolationCollector);
		}

	}

}
