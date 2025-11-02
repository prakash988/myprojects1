package com.bcpraha.prj.sdsc.bl.core.competition.provider.racing2022;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraRacingExperience2022EvaluationGroupPrivateProvider}
 * </p>
 * <p>
 * Description: Sales competition racing experience 2022 evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/5/2022 1:06 PM
 */
@Component(BCcSalesCompetitionCupraRacingExperience2022EvaluationGroupPrivateProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraRacingExperience2022EvaluationGroupPrivateProvider extends BCcSalesCompetitionEvaluationGroupProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraRacingExperience2022EvaluationGroupPrivateProvider";
	public static final String SALE_EVALUATION_GROUP_CODE = "SCR2022_R";

	protected static final Set<String> VALID_CAR_MODEL_CODE_SET = Stream.of(
			"KHPCJS",
			"KM7BEX",
			"KM7BEZ",
			"KM7BHT",
			"KM7BLX",
			"KM7BLT",
			"KM7BUY",
			"KM7CRZ",
			"KM7CQT",
			"KM7CVY",
			"KM7RZT",
			"KL1BRZ",
			"KL1BEX",
			"KL1BEZ",
			"KL1BUY",
			"KL1CIZ",
			"KL1CVY",
			"KL1CIZ",
			"KL8BRZ",
			"KL8BEX",
			"KL8BEZ",
			"KL8BUY",
			"KL8CIZ",
			"KL8CQS",
			"KL8CVY",
			"KL8CIZ",
			"KL8CQS",
			"K11B3C",
			"K11C5C",
			"K11C5D",
			"KBPCJS",
			"KHP6JS",
			"KM7BDX",
			"KL1BHZ",
			"KL1BFZ",
			"KU1BEX",
			"KU1BFZ",
			"KU1BRZ",
			"KU1BUY",
			"KU1BHZ",
			"KU1CIZ",
			"KU1CVY",
			"KLUCIZ",
			"KLUCVY",
			"KU8BRZ",
			"KU8BUY",
			"KU8BHZ",
			"KL8BFZ",
			"KU8BEX",
			"KU8BFZ",
			"KU8CQS",
			"KL8BHZ",
			"KU8CVY",
			"KU8CIZ",
			"K11B4A").collect(Collectors.toSet());

	private static final Set<String> VALID_CUSTOMER_CATEGORY_CODE_SET = new HashSet<>(Arrays.asList(
			"PRIVAT",
			"FSPRIVAT",
			"EKA_PRIVAT",
			"GK9000",
			"EKA_GK9000",
			"SA1000",
			"SA3000",
			"SA7000",
			"SA8100",
			"EKA_SA1000",
			"EKA_SA3000",
			"EKA_SA7000",
			"EKA_SA8100"));

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	/**
	 * Constructs {@link BCcSalesCompetitionCupraRacingExperience2022EvaluationGroupPrivateProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupraRacingExperience2022EvaluationGroupPrivateProvider(BCcDataId aSaleEvaluationGroupId) {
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
		return true;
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
	protected Integer calculateSaleRegistrationPoints(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		Integer points = resolveSaleRegistrationPoints(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);

		return points;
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

		String carModelCode = aSaleRegistrationEO.getCarModelCode();
		if (carModelCode == null) {
			appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, null);
			return false;
		}

		carModelCode = StringUtils.trim(carModelCode.toUpperCase());
		if (VALID_CAR_MODEL_CODE_SET.contains(carModelCode)) {
			return true;
		}

		appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, carModelCode);
		return false;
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

		if (VALID_CUSTOMER_CATEGORY_CODE_SET.contains(customerCategoryCode)) {
			return true;
		}

		appendInvalidCustomerCategoryReason(aInvalidSaleRegistrationReasonList, customerCategoryCode);
		return false;
	}

	@Override
	public Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> restrictionSet = new HashSet<>();

		/* Common restrictions */
		Set<String> commonCustomerCategoryCodeSet = new HashSet<>(VALID_CUSTOMER_CATEGORY_CODE_SET);

		restrictionSet.add(BCsCompetitionProviderUtils.fillSaleRegistrationValidityRestrictionOTO(
				new BCcgdSaleRegistrationValidityRestrictionOTO(),
				getGlobalSellingStartDate(),
				getGlobalSellingEndDate(),
				null,
				commonCustomerCategoryCodeSet,
				VALID_CAR_MODEL_CODE_SET,
				null,
				null,
				null));

		return restrictionSet;
	}

	@Override
	protected void initializeProvider() {
		super.initializeProvider();
	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionCupraRacingExperience2022SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionCupraRacingExperience2022SlotMachineLotteryProvider.BEAN_NAME);
	}
}
