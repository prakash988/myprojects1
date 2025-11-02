package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCcExternalEssorCarBonusApplicationExportData;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCiExternalEssorCarBonusApplicationExportData;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalEssorCarBonusApplicationExportProvider}
 * </p>
 * <p>
 * Description: External essor car bonus application
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2019 9:47
 */
@Service
public class BCcExternalEssorCarBonusApplicationExportProvider
		extends BCcExternalEssorCommonExportProvider<BCiExternalEssorCarBonusApplicationExportData, BCcExternalEssorExportContextHolder>
		implements BCiExternalEssorCarBonusApplicationExportProvider {

	@Override
	protected List<BCcDataId> getCarBonusApplicationIdListForExport(
			BCcExternalEssorExportContextHolder aExportContextHolder) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcDataId> carBonusApplicationIdList = carDAO.getCarBonusApplicationIdList(
				aExportContextHolder.getMandantId(),
				true,
				false,
				null,
				null,
				null,
				false,
				BCnCarBonusApplicationState.PREPARED_FOR_ESSOR);

		return carBonusApplicationIdList;
	}

	@Override
	protected boolean resolveIsValid(BCcCarBonusApplicationEO aCarBonusApplicationEO) {
		boolean isValid = super.resolveIsValid(aCarBonusApplicationEO);
		if (!isValid) {
			return false;
		}

		if (aCarBonusApplicationEO.getCarBonusApplicationExportLog() != null) {
			return false;
		}

		if (!BCnCarBonusApplicationState.PREPARED_FOR_ESSOR.equals(aCarBonusApplicationEO.getCarBonusApplicationState())) {
			return false;
		}

		return true;
	}

	@Override
	protected void executeBeforeExportProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCcExternalEssorExportContextHolder aExportContextHolder) {

	}

	@Override
	protected List<BCiExternalEssorCarBonusApplicationExportData> resolveExportData(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			Map<BCcDataId, Integer> aCarBonusApplicationCountMap,
			BCcExternalEssorExportContextHolder aExportContextHolder) {

		BCcDealerEO dealerEO = aCarBonusApplicationEO.getDealer();
		String dealerNumber = dealerEO.getMainDealer() == null ? dealerEO.getDealerNumber() : dealerEO.getMainDealer().getDealerNumber();

		BCcExternalEssorCarBonusApplicationExportData exportData = new BCcExternalEssorCarBonusApplicationExportData();
		fillExportData(exportData, aCarBonusApplicationEO, dealerNumber);
		exportData.setBonus(aCarBonusApplicationEO.getBonus());
		exportData.setDiscount(aCarBonusApplicationEO.getDiscount());

		return Collections.singletonList(exportData);
	}

	@Override
	protected void executeAfterExportProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			List<BCiExternalEssorCarBonusApplicationExportData> aExportDataList, BCcExternalEssorExportContextHolder aExportContextHolder) {

		BCcExternalSystemLogEO externalSystemLogEO = getDaoManager().getExternalSystemDAO().getExternalSystemLog(
				aExportContextHolder.getExternalSystemLogId(),
				LockMode.NONE);
		aCarBonusApplicationEO.setCarBonusApplicationExportLog(externalSystemLogEO);
		updateCarBonusApplicationDealer(aCarBonusApplicationEO);

		getCarCoreService().updateCarBonusApplicationState(aCarBonusApplicationEO.getCarBonusApplicationId());
	}

	@Override
	protected void executeRollbackProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO, BCcExternalEssorExportContextHolder aExportContextHolder) {

		aCarBonusApplicationEO.setCarBonusApplicationExportLog(null);
		getCarCoreService().updateCarBonusApplicationState(aCarBonusApplicationEO.getCarBonusApplicationId());

	}

	@Override
	protected BCcExternalEssorExportContextHolder createExportContextHolder(
			BCcExternalSystemEO aExternalSystemEO, BCcDataId aExternalSystemLogId, BCnExternalSystemDataExportType aExportType) {
		return new BCcExternalEssorExportContextHolder(aExternalSystemEO.getMandantId(), aExternalSystemLogId, aExportType);
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.ESSOR_CAR_BONUS_APPLICATION
		};
	}

	@Override
	protected Class<BCiExternalEssorCarBonusApplicationExportData> getExportDataClass() {
		return BCiExternalEssorCarBonusApplicationExportData.class;
	}
}
