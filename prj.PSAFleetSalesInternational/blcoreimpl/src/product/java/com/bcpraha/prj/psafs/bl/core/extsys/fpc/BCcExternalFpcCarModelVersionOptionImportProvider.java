package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelVersionOptionOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcCarModelVersionOptionImportProvider}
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
public class BCcExternalFpcCarModelVersionOptionImportProvider extends BCcExternalCommonImportProvider
		implements BCiExternalFpcCommonAfterImportProvider {

	@Override
	public void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiFpcDAO fpcDAO = daoManager.getFpcDAO();

		BCsExternalFpcImportUtils.processData(
				() -> fpcDAO.getExternalFpcCarModelVersionOptionItemList(
						aConfiguration.getFpcMarketMandantId(),
						aConfiguration.getMarketMandantId(),
						aExternalSystemLogIdCollection, true),
				aExternalFpcCarModelVersionOptionItemList -> importCarModelVersionOptions(
						aConfiguration.getMarketMandantId(),
						aExternalSystemLogId,
						aExternalFpcCarModelVersionOptionItemList,
						aViolationCollector),
				500,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void importCarModelVersionOptions(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemLogId,
			List<BCiExternalFpcCarModelVersionOptionOTO> aExternalFpcCarModelVersionOptionItemList,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

		for (BCiExternalFpcCarModelVersionOptionOTO externalFpcCarModelVersionOptionOTO : aExternalFpcCarModelVersionOptionItemList) {

			BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO = carModelDAO.findExternalCarModelVersionOption(
					externalFpcCarModelVersionOptionOTO.getExternalCarModelVersionId(),
					externalFpcCarModelVersionOptionOTO.getExternalCarModelOptionId());

			if (externalCarModelVersionOptionEO == null) {
				BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.getExternalCarModelVersion(
						externalFpcCarModelVersionOptionOTO.getExternalCarModelVersionId(),
						LockMode.NONE);
				BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelDAO.getExternalCarModelOption(
						externalFpcCarModelVersionOptionOTO.getExternalCarModelOptionId(),
						LockMode.NONE);

				externalCarModelVersionOptionEO = new BCcExternalCarModelVersionOptionEO();
				externalCarModelVersionOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
				externalCarModelVersionOptionEO.setExternalCarModelVersion(externalCarModelVersionEO);
				externalCarModelVersionOptionEO.setSortOrder(1);
				externalCarModelVersionOptionEO.setIncomplete(false);
				externalCarModelVersionOptionEO.setSignificant(false);
			}

			BCnCarModelAttributeState state = BCsExternalFpcImportUtils.resolveCarModelAttributeState(
					externalFpcCarModelVersionOptionOTO.getStartDateOrder(),
					externalFpcCarModelVersionOptionOTO.getEndDateOrder(),
					externalFpcCarModelVersionOptionOTO.getStartDateSales(),
					externalFpcCarModelVersionOptionOTO.getEndDateSales());

			boolean changed = updateValue(
					externalFpcCarModelVersionOptionOTO.getMinimalPrice(),
					externalCarModelVersionOptionEO.getMinimalPrice(),
					externalCarModelVersionOptionEO::setMinimalPrice,
					false);
			changed = updateValue(
					externalFpcCarModelVersionOptionOTO.getMaximalPrice(),
					externalCarModelVersionOptionEO.getMaximalPrice(),
					externalCarModelVersionOptionEO::setMaximalPrice,
					changed);
			changed = updateValue(
					externalFpcCarModelVersionOptionOTO.getStartDateOrder(),
					externalCarModelVersionOptionEO.getValidSince(),
					externalCarModelVersionOptionEO::setValidSince,
					changed);
			changed = updateValue(
					externalFpcCarModelVersionOptionOTO.getEndDateOrder(),
					externalCarModelVersionOptionEO.getValidUntil(),
					externalCarModelVersionOptionEO::setValidUntil,
					changed);
			changed = updateValue(
					state,
					externalCarModelVersionOptionEO.getState(),
					externalCarModelVersionOptionEO::setState,
					changed);

			if (changed || externalCarModelVersionOptionEO.getExternalCarModelVersionOptionId() == null) {
				externalCarModelVersionOptionEO.setImportDate(externalSystemLogEO.getPerformedAt());
				externalCarModelVersionOptionEO.getExternalCarModelVersion().setLastExternalSystemLog(externalSystemLogEO);
			}

			validateAndInsertOrUpdate(
					externalCarModelVersionOptionEO,
					List.of(
							externalCarModelVersionOptionEO.getExternalCarModelVersion().getExternalCarModelVersionId().toString(),
							externalCarModelVersionOptionEO.getExternalCarModelOption().getExternalCarModelOptionId().toString()),
					carModelDAO::insertExternalCarModelVersionOption,
					aViolationCollector);
		}

	}

}
