package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCcExternalEssorSpecialBonusExportData;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCiExternalEssorSpecialBonusExportData;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalEssorSpecialBonusExportProvider}
 * </p>
 * <p>
 * Description: External essor special bonus export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2019 17:13
 */
@Service
public class BCcExternalEssorSpecialBonusExportProvider
		extends BCcExternalEssorCommonExportProvider<BCiExternalEssorSpecialBonusExportData, BCcExternalEssorExportContextHolder>
		implements BCiExternalEssorSpecialBonusExportProvider {

	private static final BCnCarBonusApplicationState[] SUPPORTED_CAR_BONUS_APPLICATION_STATES = new BCnCarBonusApplicationState[] {
			BCnCarBonusApplicationState.TRANSMITTED_TO_ESSOR,
			BCnCarBonusApplicationState.TRANSMITTED_TO_PROFLEETS,
			BCnCarBonusApplicationState.PAID
	};

	@Override
	protected List<BCcDataId> getCarBonusApplicationIdListForExport(
			BCcExternalEssorExportContextHolder aExportContextHolder) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcDataId> carBonusApplicationIdList = carDAO.getCarBonusApplicationIdList(
				aExportContextHolder.getMandantId(),
				true,
				null,
				false,
				null,
				null,
				false,
				SUPPORTED_CAR_BONUS_APPLICATION_STATES);

		return carBonusApplicationIdList;
	}

	@Override
	protected boolean resolveIsValid(BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		boolean isValid = super.resolveIsValid(aCarBonusApplicationEO);
		if (!isValid) {
			return false;
		}

		if (aCarBonusApplicationEO.getSpecialBonusExportLog() != null) {
			return false;
		}

		for (BCnCarBonusApplicationState carBonusApplicationState : SUPPORTED_CAR_BONUS_APPLICATION_STATES) {
			if (BCsObjectUtils.objectsEqual(carBonusApplicationState, aCarBonusApplicationEO.getCarBonusApplicationState())) {
				return true;
			}
		}

		return false;
	}

	@Override
	protected void executeBeforeExportProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO, BCcExternalEssorExportContextHolder aExportContextHolder) {

	}

	@Override
	protected List<BCiExternalEssorSpecialBonusExportData> resolveExportData(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			Map<BCcDataId, Integer> aCarBonusApplicationCountMap,
			BCcExternalEssorExportContextHolder aExportContextHolder) {

		Collection<BCcCarBonusApplicationSpecialBonusEO> carBonusApplicationSpecialBonusCollection = aCarBonusApplicationEO.getCarBonusApplicationSpecialBonusCollection();
		if (carBonusApplicationSpecialBonusCollection.isEmpty()) {
			return Collections.emptyList();
		}

		BCcDealerEO dealerEO = aCarBonusApplicationEO.getDealer();
		String dealerNumber = dealerEO.getMainDealer() == null ? dealerEO.getDealerNumber() : dealerEO.getMainDealer().getDealerNumber();

		List<BCiExternalEssorSpecialBonusExportData> exportDataList = new ArrayList<>();
		for (BCcCarBonusApplicationSpecialBonusEO carBonusApplicationSpecialBonusEO : carBonusApplicationSpecialBonusCollection) {
			BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO = carBonusApplicationSpecialBonusEO.getCustomerContractConditionSpecialBonus();

			BCcExternalEssorSpecialBonusExportData externalEssorSpecialBonusExportData = new BCcExternalEssorSpecialBonusExportData();

			fillExportData(externalEssorSpecialBonusExportData, aCarBonusApplicationEO, dealerNumber);
			// https://issues.bcpraha.com/browse/PSAFS-641
			externalEssorSpecialBonusExportData.setActionCode(null);
			externalEssorSpecialBonusExportData.setActionName(customerContractConditionSpecialBonusEO.getActionName());

			exportDataList.add(externalEssorSpecialBonusExportData);

		}

		return exportDataList;
	}

	@Override
	protected void executeAfterExportProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			List<BCiExternalEssorSpecialBonusExportData> aExportDataList, BCcExternalEssorExportContextHolder aExportContextHolder) {

		BCcExternalSystemLogEO externalSystemLogEO = getDaoManager().getExternalSystemDAO().getExternalSystemLog(
				aExportContextHolder.getExternalSystemLogId(),
				LockMode.NONE);

		aCarBonusApplicationEO.setSpecialBonusExportLog(externalSystemLogEO);
		updateCarBonusApplicationDealer(aCarBonusApplicationEO);
	}

	@Override
	protected void executeRollbackProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCcExternalEssorExportContextHolder aExportContextHolder) {
		aCarBonusApplicationEO.setSpecialBonusExportLog(null);
	}

	@Override
	protected BCcExternalEssorExportContextHolder createExportContextHolder(
			BCcExternalSystemEO aExternalSystemEO, BCcDataId aExternalSystemLogId, BCnExternalSystemDataExportType aExportType) {
		return new BCcExternalEssorExportContextHolder(aExternalSystemEO.getMandantId(), aExternalSystemLogId, aExportType);
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.ESSOR_SPECIAL_BONUS
		};
	}

	@Override
	protected Class<BCiExternalEssorSpecialBonusExportData> getExportDataClass() {
		return BCiExternalEssorSpecialBonusExportData.class;
	}
}
