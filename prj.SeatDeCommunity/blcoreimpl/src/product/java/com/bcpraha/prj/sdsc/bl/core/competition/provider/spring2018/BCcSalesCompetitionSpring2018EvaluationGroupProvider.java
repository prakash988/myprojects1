package com.bcpraha.prj.sdsc.bl.core.competition.provider.spring2018;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSpring2018EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: Sales competition "Spring 2018" evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 13. 4. 2017 16:45:16
 */
public abstract class BCcSalesCompetitionSpring2018EvaluationGroupProvider extends BCcSalesCompetitionEvaluationGroupProvider {

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	/**
	 * Constructs {@link BCcSalesCompetitionSpring2018EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionSpring2018EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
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
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionSpring2018SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionSpring2018SlotMachineLotteryProvider.BEAN_NAME);
	}

}
