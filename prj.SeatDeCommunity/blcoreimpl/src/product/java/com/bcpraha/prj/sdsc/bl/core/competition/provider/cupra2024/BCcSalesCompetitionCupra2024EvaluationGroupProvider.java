package com.bcpraha.prj.sdsc.bl.core.competition.provider.cupra2024;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupra2024EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: sales competition cupra 2024 evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 12.04.2024 17:13
 */
public abstract class BCcSalesCompetitionCupra2024EvaluationGroupProvider
		extends BCcSalesCompetitionEvaluationGroupProvider {

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	private static final Set<String> EXCLUDED_CAR_MODEL_CODE_SET = new HashSet<>(Arrays.asList(
			"KUGC1Y",
			"KUDC3S",
			"KUDC1Y",
			"KMPB0T",
			"KMPCYZ",
			"KMPC3T",
			"KMPC1Y"));

	/**
	 * Constructs {@link BCcSalesCompetitionCupra2024EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupra2024EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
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
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();

		/* Common restrictions */
		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				getGlobalSellingEndDate(),
				BCnCarBrand.CUPRA,
				getValidCustomerCategorySet(),
				null,
				EXCLUDED_CAR_MODEL_CODE_SET,
				null,
				null));
		return restrictionSet;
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

		String carModelCode = aSaleRegistrationEO.getCarModelCode();
		if (carModelCode == null) {
			appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, carModelCode);
			return false;
		}

		carModelCode = StringUtils.trim(carModelCode.toUpperCase());
		if (EXCLUDED_CAR_MODEL_CODE_SET.contains(carModelCode)) {
			appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, carModelCode);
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
		if (carLineCode == null) {
			return false;
		}
		return StringUtils.startsWith(carLineCode.toUpperCase(), "K11");

	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionCupra2024SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionCupra2024SlotMachineLotteryProvider.BEAN_NAME);
	}
}