package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelSpecialSerieItemOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelSpecialSerieEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcCarModelSpecialSerieImportProvider}
 * </p>
 * <p>
 * Description: FPC car model special serie import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2023 17:29
 */
@Service
public class BCcExternalFpcCarModelSpecialSerieImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalFpcCommonAfterImportProvider {

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiFpcDAO fpcDAO = getDaoManager().getFpcDAO();
		BCsExternalFpcImportUtils.processData(
				() -> fpcDAO.getExternalFpcCarModelSpecialSerieItemList(
						aConfiguration.getFpcMarketMandantId(),
						aConfiguration.getMarketMandantId(),
						aConfiguration.getVehicleTypeCode(),
						false),
				aData -> updateImportedData(
						aExternalSystemLogId,
						aData,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
	}

	private void updateImportedData(
			BCcDataId aExternalSystemLogId,
			List<BCiExternalFpcCarModelSpecialSerieItemOTO> aExternalFpcCarModelSpecialSerieItemList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (BCiExternalFpcCarModelSpecialSerieItemOTO externalFpcCarModelSpecialSerieItemOTO : aExternalFpcCarModelSpecialSerieItemList) {
			BCcExternalCarLineEO externalCarLineEO = null;
			if (externalFpcCarModelSpecialSerieItemOTO.getExternalCarLineId() != null) {
				externalCarLineEO = carModelDAO.getExternalCarLine(externalFpcCarModelSpecialSerieItemOTO.getExternalCarLineId(), LockMode.NONE);
			}

			BCcExternalCarModelSpecialSerieEO externalCarModelSpecialSerieEO = new BCcExternalCarModelSpecialSerieEO();
			externalCarModelSpecialSerieEO.setExternalCarLine(externalCarLineEO);
			externalCarModelSpecialSerieEO.setCarModelSpecialSerieCode(externalFpcCarModelSpecialSerieItemOTO.getCarModelSpecialSerieCode());
			externalCarModelSpecialSerieEO.setCarModelSpecialSerieName(externalFpcCarModelSpecialSerieItemOTO.getCarModelSpecialSerieCode());
			externalCarModelSpecialSerieEO.setState(BCnCarModelAttributeState.OPEN);
			externalCarModelSpecialSerieEO.setSortOrder(1);
			externalCarModelSpecialSerieEO.setImportDate(externalSystemLogEO.getPerformedAt());

			validateAndInsertOrUpdate(
					externalCarModelSpecialSerieEO,
					List.of(externalFpcCarModelSpecialSerieItemOTO.getCarModelSpecialSerieCode()),
					carModelDAO::insertExternalCarModelSpecialSerie,
					aViolationCollector);
		}

	}

}
