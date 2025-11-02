package com.bcpraha.prj.sdsc.bl.core.competition.provider.snow2019;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSnowExperience2019EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: Sales competition "Snow Experience 2019" evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/13/2019 10:35 AM
 */
public abstract class BCcSalesCompetitionSnowExperience2019EvaluationGroupProvider extends BCcSalesCompetitionEvaluationGroupProvider {

	protected static final Set<String> VALID_CAR_MODEL_CODE_SET = Stream.of(
			"KH76GS",
			"5F168Z",
			"5F868Z",
			"5F86GS").collect(Collectors.toSet());

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	/**
	 * Constructs {@link BCcSalesCompetitionSnowExperience2019EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionSnowExperience2019EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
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
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionSnowExperience2019SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionSnowExperience2019SlotMachineLotteryProvider.BEAN_NAME);
	}
}

