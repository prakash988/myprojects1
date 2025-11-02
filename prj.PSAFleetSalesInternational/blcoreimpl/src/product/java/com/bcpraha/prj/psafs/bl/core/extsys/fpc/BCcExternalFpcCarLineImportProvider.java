package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcCarLineImportProvider}
 * </p>
 * <p>
 * Description: External FPC car line import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.01.2023 19:02
 */
@Service
public class BCcExternalFpcCarLineImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalFpcCommonAfterImportProvider {

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFpcDAO fpcDAO = daoManager.getFpcDAO();

		BCsExternalFpcImportUtils.processData(
				() -> fpcDAO.getCarModelCodeList(
						aConfiguration.getFpcMarketMandantId(),
						aConfiguration.getMarketMandantId(),
						aConfiguration.getVehicleTypeCode(),
						false),
				aExternalFpcCarModelVersionOptionItemList -> importCarLine(
						aConfiguration.getMarketMandantId(),
						aExternalSystemLogId,
						aExternalFpcCarModelVersionOptionItemList,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void importCarLine(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemLogId,
			List<String> aCarModelCodeList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (String carModelCode : aCarModelCodeList) {

			BCcExternalCarLineEO externalCarLineEO = new BCcExternalCarLineEO();
			externalCarLineEO.setMarketMandant(marketMandantEO);
			externalCarLineEO.setCarLineCode(carModelCode);
			externalCarLineEO.setCarLineName(carModelCode);
			externalCarLineEO.setState(BCnCarModelAttributeState.OPEN);
			externalCarLineEO.setSortOrder(1);
			externalCarLineEO.setImportDate(externalSystemLogEO.getPerformedAt());
			externalCarLineEO.setIncomplete(false);

			if (validateInsert(externalCarLineEO, List.of(carModelCode), aViolationCollector)) {
				carModelDAO.insertExternalCarLine(externalCarLineEO);
			}
		}
	}

}
