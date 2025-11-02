package com.bcpraha.prj.sdsc.bl.core.competition.provider.summit2022;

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
 * Title: {@link BCcSalesCompetitionCupraSummit2022EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: sales competition snow experience 2022 evaluation group provider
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
public abstract class BCcSalesCompetitionCupraSummit2022EvaluationGroupProvider extends BCcSalesCompetitionEvaluationGroupProvider {

	protected static final Set<String> VALID_CAR_MODEL_CODE_SET = Stream.of(
			"KM7BEX",
			"KM7BEZ",
			"KM7BLX",
			"KM7BLT",
			"K11B3C",
			"K11C5C",
			"K11C5D").collect(Collectors.toSet());

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	/**
	 * Constructs {@link BCcSalesCompetitionCupraSummit2022EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupraSummit2022EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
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
				BCcSalesCompetitionCupraSummit2022SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionCupraSummit2022SlotMachineLotteryProvider.BEAN_NAME);
	}
}
