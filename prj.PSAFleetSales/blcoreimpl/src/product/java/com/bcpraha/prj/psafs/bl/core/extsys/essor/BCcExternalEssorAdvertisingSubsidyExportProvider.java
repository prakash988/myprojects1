package com.bcpraha.prj.psafs.bl.core.extsys.essor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCcExternalEssorAdvertisingSubsidyExportData;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.data.BCiExternalEssorAdvertisingSubsidyExportData;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationAdvertisingSubsidyExportEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusAdvertisingSubsidyEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcExternalEssorAdvertisingSubsidyExportProvider}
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
public class BCcExternalEssorAdvertisingSubsidyExportProvider extends
		BCcExternalEssorCommonExportProvider<BCiExternalEssorAdvertisingSubsidyExportData, BCcExternalEssorAdvertisingSubsidyExportProvider.BCcExternalEssorAdvertisingSubsidyExportContextHolder>
		implements BCiExternalEssorAdvertisingSubsidyExportProvider {

	private static final BCnCarBonusApplicationState[] SUPPORTED_CAR_BONUS_APPLICATION_STATES = new BCnCarBonusApplicationState[] {
			BCnCarBonusApplicationState.TRANSMITTED_TO_ESSOR,
			BCnCarBonusApplicationState.TRANSMITTED_TO_PROFLEETS,
			BCnCarBonusApplicationState.PAID
	};

	@Override
	protected List<BCcDataId> getCarBonusApplicationIdListForExport(
			BCcExternalEssorAdvertisingSubsidyExportContextHolder aExportContextHolder) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCnExternalSystemDataExportType exportType = aExportContextHolder.getExportType();

		List<BCcDataId> carBonusApplicationIdList = carDAO.getCarBonusApplicationIdList(
				aExportContextHolder.getMandantId(),
				true,
				null,
				null,
				BCnExternalSystemDataExportType.ESSOR_ADVERTISING_SUBSIDY_ADDITIONAL_PAYMENT.equals(exportType)
						? Boolean.TRUE
						: Boolean.FALSE,
				true,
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

		if (!aCarBonusApplicationEO.isAdvertisingSubsidyExportRequired()) {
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
			BCcCarBonusApplicationEO aCarBonusApplicationEO, BCcExternalEssorAdvertisingSubsidyExportContextHolder aExportContextHolder) {
		aCarBonusApplicationEO.setAdvertisingSubsidyExportRequired(false);
	}

	@Override
	protected List<BCiExternalEssorAdvertisingSubsidyExportData> resolveExportData(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			Map<BCcDataId, Integer> aCarBonusApplicationCountMap,
			BCcExternalEssorAdvertisingSubsidyExportContextHolder aExportContextHolder) {

		/* ESSOR advertising subsidy */

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = aCarBonusApplicationEO.getCustomerContractCarModelBonus();
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();

		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
		if (!customerContractEO.isAdvertisingSubsidySupported()) {
			return Collections.emptyList();
		}

		if (customerContractEO.getValidSince().before(aExportContextHolder.getAdvertisingSubsidyExportSince())) {
			return Collections.emptyList();
		}

		BCnCustomerContractAdvertisingSubsidyType advertisingSubsidyType = customerContractEO.getAdvertisingSubsidyType();
		BigDecimal totalAdvertisingSubsidy = null;

		Collection<BCcCarBonusApplicationAdvertisingSubsidyExportEO> carBonusApplicationAdvertisingSubsidyExportCollection = aCarBonusApplicationEO.getCarBonusApplicationAdvertisingSubsidyExportCollection();
		for (BCcCarBonusApplicationAdvertisingSubsidyExportEO advertisingSubsidyExportEO : carBonusApplicationAdvertisingSubsidyExportCollection) {
			BCnCustomerContractAdvertisingSubsidyType exportAdvertisingSubsidyType = advertisingSubsidyExportEO.getAdvertisingSubsidyType();
			if (!BCsObjectUtils.objectsEqual(advertisingSubsidyType, exportAdvertisingSubsidyType)) {
				return Collections.emptyList();
			}

			totalAdvertisingSubsidy = BCsCommonUtils.sumBigDecimals(
					totalAdvertisingSubsidy,
					advertisingSubsidyExportEO.getAdvertisingSubsidy());
		}

		BigDecimal advertisingSubsidy = null;

		List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = customerContractEO.getCustomerContractAdvertisingSubsidyCollection();
		if (!customerContractAdvertisingSubsidyCollection.isEmpty()) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			customerDAO.flush();

			Integer carBonusApplicationCount;
			if (aCarBonusApplicationCountMap.containsKey(customerContractEO.getCustomerContractId())) {
				carBonusApplicationCount = aCarBonusApplicationCountMap.get(customerContractEO.getCustomerContractId());
			}
			else {
				carBonusApplicationCount = customerDAO.resolveCustomerContractCarBonusApplicationCount(
						customerContractEO.getCustomerContractId(),
						null,
						null,
						null,
						BCnCarBonusApplicationState.PAID);
				aCarBonusApplicationCountMap.put(customerContractEO.getCustomerContractId(), carBonusApplicationCount);
			}

			if (carBonusApplicationCount == null) {
				return Collections.emptyList();
			}

			BCcCustomerContractAdvertisingSubsidyEO selectedCustomerContractAdvertisingSubsidyEO = null;
			for (BCcCustomerContractAdvertisingSubsidyEO customerContractAdvertisingSubsidyEO : customerContractAdvertisingSubsidyCollection) {
				if (customerContractAdvertisingSubsidyEO.getApplicationFrom().compareTo(carBonusApplicationCount) > 0) {
					continue;
				}
				if (customerContractAdvertisingSubsidyEO.getApplicationTo().compareTo(carBonusApplicationCount) < 0) {
					continue;
				}
				selectedCustomerContractAdvertisingSubsidyEO = customerContractAdvertisingSubsidyEO;
				break;
			}

			if (selectedCustomerContractAdvertisingSubsidyEO == null) {
				return Collections.emptyList();
			}

			Collection<BCcCustomerContractCarModelBonusAdvertisingSubsidyEO> customerContractCarModelBonusAdvertisingSubsidyCollection = customerContractCarModelBonusEO.getCustomerContractCarModelBonusAdvertisingSubsidyCollection();
			for (BCcCustomerContractCarModelBonusAdvertisingSubsidyEO customerContractCarModelBonusAdvertisingSubsidyEO : customerContractCarModelBonusAdvertisingSubsidyCollection) {
				if (BCsObjectUtils.objectsEqual(
						customerContractCarModelBonusAdvertisingSubsidyEO.getCustomerContractAdvertisingSubsidy(),
						selectedCustomerContractAdvertisingSubsidyEO)) {
					advertisingSubsidy = customerContractCarModelBonusAdvertisingSubsidyEO.getAdvertisingSubsidy();
					break;
				}
			}
		}
		else {
			advertisingSubsidy = customerContractCarModelBonusEO.getAdvertisingSubsidy();
		}

		if (advertisingSubsidy == null) {
			return Collections.emptyList();
		}

		advertisingSubsidy = BCsCommonUtils.subtractBigDecimals(advertisingSubsidy, totalAdvertisingSubsidy);
		if (advertisingSubsidy.compareTo(BigDecimal.ZERO) <= 0) {
			return Collections.emptyList();
		}

		BCcExternalEssorAdvertisingSubsidyExportData exportData = new BCcExternalEssorAdvertisingSubsidyExportData();
		fillExportData(exportData, aCarBonusApplicationEO, customerContractEO.getDealerNumberForCustomer());

		exportData.setAlreadyPaid(totalAdvertisingSubsidy != null);
		exportData.setAdvertisingSubsidyType(advertisingSubsidyType);

		if (BCnCustomerContractAdvertisingSubsidyType.EURO.equals(advertisingSubsidyType)) {
			exportData.setAdvertisingSubsidy(advertisingSubsidy);
			exportData.setAdvertisingSubsidyPercentage(null);
		}
		else if (BCnCustomerContractAdvertisingSubsidyType.PERCENTAGE.equals(advertisingSubsidyType)) {
			exportData.setAdvertisingSubsidy(null);
			exportData.setAdvertisingSubsidyPercentage(advertisingSubsidy);
		}
		else {
			throw new IllegalStateException("Invalid subsidy type!");
		}

		return Collections.singletonList(exportData);

	}

	@Override
	protected void executeAfterExportProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			List<BCiExternalEssorAdvertisingSubsidyExportData> aExportDataList,
			BCcExternalEssorAdvertisingSubsidyExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
				aExportContextHolder.getExternalSystemLogId(),
				LockMode.NONE);

		for (BCiExternalEssorAdvertisingSubsidyExportData exportData : aExportDataList) {
			BigDecimal advertisingSubsidy = BCnCustomerContractAdvertisingSubsidyType.EURO.equals(exportData.getAdvertisingSubsidyType())
					? exportData.getAdvertisingSubsidy()
					: exportData.getAdvertisingSubsidyPercentage();

			BCcCarBonusApplicationAdvertisingSubsidyExportEO advertisingSubsidyExportEO = new BCcCarBonusApplicationAdvertisingSubsidyExportEO();
			advertisingSubsidyExportEO.setCarBonusApplication(aCarBonusApplicationEO);
			advertisingSubsidyExportEO.setExternalSystemLog(externalSystemLogEO);
			advertisingSubsidyExportEO.setAdvertisingSubsidyType(exportData.getAdvertisingSubsidyType());
			advertisingSubsidyExportEO.setAdvertisingSubsidy(advertisingSubsidy);

			carDAO.insertCarBonusApplicationAdvertisingSubsidyExport(advertisingSubsidyExportEO);
		}
	}

	@Override
	protected void executeRollbackProcess(
			BCcCarBonusApplicationEO aCarBonusApplicationEO, BCcExternalEssorAdvertisingSubsidyExportContextHolder aExportContextHolder) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		aCarBonusApplicationEO.setAdvertisingSubsidyExportRequired(true);

		List<BCcCarBonusApplicationAdvertisingSubsidyExportEO> carBonusApplicationAdvertisingSubsidyExportList = new ArrayList<>(
				aCarBonusApplicationEO.getCarBonusApplicationAdvertisingSubsidyExportCollection());

		for (BCcCarBonusApplicationAdvertisingSubsidyExportEO carBonusApplicationAdvertisingSubsidyExportEO : carBonusApplicationAdvertisingSubsidyExportList) {
			if (!BCsObjectUtils.objectsEqual(
					carBonusApplicationAdvertisingSubsidyExportEO.getExternalSystemLog().getExternalSystemLogId(),
					aExportContextHolder.getExternalSystemLogId())) {
				continue;
			}
			carDAO.deleteCarBonusApplicationAdvertisingSubsidyExport(carBonusApplicationAdvertisingSubsidyExportEO);
		}

	}

	@Override
	protected BCcExternalEssorAdvertisingSubsidyExportContextHolder createExportContextHolder(
			BCcExternalSystemEO aExternalSystemEO, BCcDataId aExternalSystemLogId, BCnExternalSystemDataExportType aExportType) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aExternalSystemEO.getMandantId());

		return new BCcExternalEssorAdvertisingSubsidyExportContextHolder(
				aExternalSystemEO.getMandantId(),
				aExternalSystemLogId,
				aExportType,
				new HashMap<>(),
				systemConfigurationEO.getAdvertisingSubsidyExportSince());
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.ESSOR_ADVERTISING_SUBSIDY_ADDITIONAL_PAYMENT,
				BCnExternalSystemDataExportType.ESSOR_ADVERTISING_SUBSIDY_INITIAL_PAYMENT
		};
	}

	@Override
	protected Class<BCiExternalEssorAdvertisingSubsidyExportData> getExportDataClass() {
		return BCiExternalEssorAdvertisingSubsidyExportData.class;
	}

	protected static class BCcExternalEssorAdvertisingSubsidyExportContextHolder extends BCcExternalEssorExportContextHolder
			implements BCiExternalEssorExportContextHolder {

		private final Map<BCcDataId, Integer> carBonusApplicationCountMap;
		private final Date advertisingSubsidyExportSince;

		public BCcExternalEssorAdvertisingSubsidyExportContextHolder(
				BCcDataId aMandantId,
				BCcDataId aExternalSystemLogId,
				BCnExternalSystemDataExportType aExportType,
				Map<BCcDataId, Integer> aCarBonusApplicationCountMap,
				Date aAdvertisingSubsidyExportSince) {
			super(aMandantId, aExternalSystemLogId, aExportType);
			carBonusApplicationCountMap = aCarBonusApplicationCountMap;
			advertisingSubsidyExportSince = aAdvertisingSubsidyExportSince;
		}

		/**
		 * @return the carBonusApplicationCountMap
		 */
		public Map<BCcDataId, Integer> getCarBonusApplicationCountMap() {
			return carBonusApplicationCountMap;
		}

		/**
		 * @return the advertisingSubsidyExportSince
		 */
		public Date getAdvertisingSubsidyExportSince() {
			return advertisingSubsidyExportSince;
		}
	}
}
