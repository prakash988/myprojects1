package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2022;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.util.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionClub2022EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2022" provider for evaluation group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.08.2022 13:32
 */
public abstract class BCcSalesCompetitionClub2022EvaluationGroupProvider extends BCcSalesCompetitionEvaluationGroupProvider {

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	private static final Set<String> INVALID_CUSTOMER_SET = Stream.of(
					"Rhenus Prinz Verwaltungs GmbH",
					"Erich Epple Verwaltungs GmbH + Co. KG",
					"Ernst Scherer Baustoffe GmbH & Co. KG",
					"PS Auto Leasing GmbH",
					"Hagelstein GmbH")
			.map(String::toUpperCase)
			.collect(Collectors.toSet());

	/**
	 * Constructs {@link BCcSalesCompetitionClub2022EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionClub2022EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected final BCnUserRole[] getRequiredUserRoles() {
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
		return true;
	}

	/* Sale registration */

	@Override
	protected Integer calculateSaleRegistrationPoints(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		return resolveSaleRegistrationPoints(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
	}

	@Override
	protected Integer calculateSaleRegistrationCoins(BCcSaleRegistrationEO aSaleRegistrationEO) {
		if (!isCoinsSupported()) {
			return null;
		}

		return 1;
	}

	@Override
	protected boolean resolveIsCustomerValid(BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {

		String customerName1 = aSaleRegistrationEO.getCustomerName1();
		if (StringUtils.isEmpty(customerName1)) {
			return true;
		}

		if (INVALID_CUSTOMER_SET.contains(customerName1.toUpperCase())) {
			appendInvalidCustomerReason(aInvalidSaleRegistrationReasonList, customerName1);
			return false;
		}

		return super.resolveIsCustomerValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionClub2022SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionClub2022SlotMachineLotteryProvider.BEAN_NAME);
	}

	/**
	 * Gets INVALID_CUSTOMER_SET
	 *
	 * @return INVALID_CUSTOMER_SET
	 */
	protected Set<String> getInvalidCustomerSet() {
		return INVALID_CUSTOMER_SET;
	}
}
