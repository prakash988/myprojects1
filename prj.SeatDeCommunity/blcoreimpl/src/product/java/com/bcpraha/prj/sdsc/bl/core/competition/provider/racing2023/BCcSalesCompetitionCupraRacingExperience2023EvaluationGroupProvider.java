package com.bcpraha.prj.sdsc.bl.core.competition.provider.racing2023;

import java.time.LocalDate;
import java.time.Month;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: sales competition snow experience 2022 evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.03.2023 13:05
 */
public abstract class BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupProvider
		extends BCcSalesCompetitionEvaluationGroupProvider {

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	private final BCcDateRange doublePointDateRange;

	/**
	 * Constructs {@link BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupraRacingExperience2023EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
		doublePointDateRange = BCcDateRange.of(
				BCsCommonUtils.normalizeValidSince(LocalDate.of(2023, Month.MAY, 1)),
				BCsCommonUtils.normalizeValidUntil(LocalDate.of(2023, Month.MAY, 31)));
	}

	@Override
	protected BCnUserRole[] getRequiredUserRoles() {
		return REQUIRED_USER_ROLES;
	}

	@Override
	protected boolean isCoinsSupported() {
		return true;
	}

	@Override
	protected boolean isCoinsVisible() {
		return false;
	}

	@Override
	protected boolean isLotterySupported() {
		return true;
	}

	@Override
	protected boolean isLotteryTicketVisible() {
		return false;
	}

	@Override
	protected boolean isEarlierSaleRegistrationValid() {
		return false;
	}

	@Override
	protected Integer calculateSaleRegistrationCoins(BCcSaleRegistrationEO aSaleRegistrationEO) {
		if (!isCoinsSupported()) {
			return null;
		}

		return 1;
	}

	@Override
	protected boolean resolveIsCarModelValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		BCnCarBrand carBrand = aSaleRegistrationEO.getCarBrand();
		if (!BCsObjectUtils.objectsEqual(BCnCarBrand.CUPRA, carBrand)) {
			appendInvalidCarModelBrandReason(aInvalidSaleRegistrationReasonList, carBrand);
			return false;
		}

		return true;
	}

	@Override
	protected boolean resolveIsCustomerCategoryValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		String customerCategoryCode = aSaleRegistrationEO.getCustomerCategoryCode();
		if (customerCategoryCode == null) {
			appendInvalidCustomerCategoryReason(aInvalidSaleRegistrationReasonList, null);
			return false;
		}
		customerCategoryCode = customerCategoryCode.toUpperCase();

		Set<String> validCustomerCategorySet = getValidCustomerCategorySet();
		if (validCustomerCategorySet.contains(customerCategoryCode)) {
			return true;
		}

		appendInvalidCustomerCategoryReason(aInvalidSaleRegistrationReasonList, customerCategoryCode);
		return false;
	}

	protected abstract Set<String> getValidCustomerCategorySet();

	@Override
	protected final Integer calculateSaleRegistrationPoints(
			BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {

		Integer points = resolveSaleRegistrationPoints(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (points != null) {
			boolean isDoublePoints = resolveIsDoublePoints(aSaleRegistrationEO);
			if (isDoublePoints) {
				points = points * 2;
			}
		}

		return points;
	}

	protected boolean resolveIsDoublePoints(BCcSaleRegistrationEO aSaleRegistrationEO) {
		String carLineCode = aSaleRegistrationEO.getCarLineCode();
		Date sellingDate = aSaleRegistrationEO.getSellingDate();
		if (carLineCode == null || sellingDate == null) {
			return false;
		}
		if (!StringUtils.startsWith(carLineCode.toUpperCase(), "K11")) {
			return false;
		}
		return BCsCommonUtils.resolveIsInDateRange(doublePointDateRange, sellingDate);

	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionCupraRacingExperience2023SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionCupraRacingExperience2023SlotMachineLotteryProvider.BEAN_NAME);
	}
}
