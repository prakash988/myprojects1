package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSpinningWheelConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Spinning wheel configuration test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 9:21
 */
public class BCcSpinningWheelConfigurationTestParameter extends BCcCommonTestParameter
		implements BCiSpinningWheelConfigurationTestParameter {

	private final BCcDataId competitionId;
	private final BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter;
	private final BCiSpinningWheelPrizeCategoryTestParameter spinningWheelPrizeCategoryTestParameter;
	private final BCiSpinningWheelPrizeParameterTestParameter spinningWheelPrizeParameterTestParameter;
	private final BCiLotteryRestrictionTestParameter lotteryRestrictionTestParameter;

	/**
	 * Constructs {@link BCcSpinningWheelConfigurationTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCompetitionId identifier of the competition
	 * @param aSpinningWheelPeriodTestParameter spinning wheel period test parameter
	 * @param aSpinningWheelPrizeCategoryTestParameter spinning wheel prize category test parameter
	 * @param aSpinningWheelPrizeParameterTestParameter spinning wheel prize parameter test parameter
	 * @param aLotteryRestrictionTestParameter lottery restriction test parameter
	 */
	public BCcSpinningWheelConfigurationTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCompetitionId,
			BCiSpinningWheelPeriodTestParameter aSpinningWheelPeriodTestParameter,
			BCiSpinningWheelPrizeCategoryTestParameter aSpinningWheelPrizeCategoryTestParameter,
			BCiSpinningWheelPrizeParameterTestParameter aSpinningWheelPrizeParameterTestParameter,
			BCiLotteryRestrictionTestParameter aLotteryRestrictionTestParameter) {
		super(aUserTestParameter);
		competitionId = aCompetitionId;
		spinningWheelPeriodTestParameter = aSpinningWheelPeriodTestParameter;
		spinningWheelPrizeCategoryTestParameter = aSpinningWheelPrizeCategoryTestParameter;
		spinningWheelPrizeParameterTestParameter = aSpinningWheelPrizeParameterTestParameter;
		lotteryRestrictionTestParameter = aLotteryRestrictionTestParameter;
	}

	@Override
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	/**
	 * @return the spinningWheelPeriodTestParameter
	 */
	@Override
	public BCiSpinningWheelPeriodTestParameter getSpinningWheelPeriodTestParameter() {
		return spinningWheelPeriodTestParameter;
	}

	/**
	 * @return the spinningWheelPrizeCategoryTestParameter
	 */
	@Override
	public BCiSpinningWheelPrizeCategoryTestParameter getSpinningWheelPrizeCategoryTestParameter() {
		return spinningWheelPrizeCategoryTestParameter;
	}

	/**
	 * @return the spinningWheelPrizeParameterTestParameter
	 */
	@Override
	public BCiSpinningWheelPrizeParameterTestParameter getSpinningWheelPrizeParameterTestParameter() {
		return spinningWheelPrizeParameterTestParameter;
	}

	/**
	 * @return the lotteryRestrictionTestParameter
	 */
	@Override
	public BCiLotteryRestrictionTestParameter getLotteryRestrictionTestParameter() {
		return lotteryRestrictionTestParameter;
	}
}
