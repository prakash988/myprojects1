package com.bcpraha.prj.sdsc.bl.core.competition.provider.arona2017;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionIbizaAndArona2017EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: Sales competition "New Ibiza 2017" evaluation group provider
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
public abstract class BCcSalesCompetitionIbizaAndArona2017EvaluationGroupProvider extends BCcSalesCompetitionEvaluationGroupProvider {

	protected static final Set<String> VALID_CAR_LINE_CODES_SET = Stream.of("KJ1", "KJ7").collect(Collectors.toSet());

	private static final BCnUserRole[] REQUIRED_USER_ROLES = new BCnUserRole[] {
			BCnUserRole.PRIVATE_SALESMAN, BCnUserRole.BUSINESS_SALESMAN
	};

	private Date aronaDoubleCoinsEndDate;

	/**
	 * Constructs {@link BCcSalesCompetitionIbizaAndArona2017EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionIbizaAndArona2017EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected BCnUserRole[] getRequiredUserRoles() {
		return REQUIRED_USER_ROLES;
	}

	@Override
	protected String getRemainingPointsToWinLabel() {
		return "Zu Platz 3 fehlen";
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
		return false;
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

		String carModelCode = aSaleRegistrationEO.getCarModelCode();
		carModelCode = carModelCode.toUpperCase();
		if (carModelCode.startsWith("KJ7")) {
			Date sellingDate = aSaleRegistrationEO.getSellingDate();
			if (!sellingDate.after(aronaDoubleCoinsEndDate)) {
				return 2;
			}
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
		carModelCode = carModelCode.toUpperCase();

		for (String carLineCode : VALID_CAR_LINE_CODES_SET) {
			if (carModelCode.startsWith(carLineCode)) {
				return true;
			}
		}

		appendInvalidCarModelReason(aInvalidSaleRegistrationReasonList, carModelCode);
		return false;
	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();
		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionIbizaAndArona2017SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionIbizaAndArona2017SlotMachineLotteryProvider.BEAN_NAME);
	}

	@Override
	protected void initializeProvider() {
		super.initializeProvider();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		calendar.set(2017, Calendar.NOVEMBER, 4);
		BCsDateTimeUtils.resolveEndOfDay(calendar);

		aronaDoubleCoinsEndDate = calendar.getTime();
	}

}
