package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSpinningWheelConfigurationTestParameter}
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
 * @date 19.07.2024 8:30
 */
public interface BCiSpinningWheelConfigurationTestParameter extends BCiCommonTestParameter {

	/**
	 * @return competition id
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return spinning wheel period test parameter
	 */
	BCiSpinningWheelPeriodTestParameter getSpinningWheelPeriodTestParameter();

	/**
	 * @return spinning wheel prize category test parameter
	 */
	BCiSpinningWheelPrizeCategoryTestParameter getSpinningWheelPrizeCategoryTestParameter();

	/**
	 * @return spinning wheel prize parameter test parameter
	 */
	BCiSpinningWheelPrizeParameterTestParameter getSpinningWheelPrizeParameterTestParameter();

	/**
	 * @return lottery restriction test parameter
	 */
	BCiLotteryRestrictionTestParameter getLotteryRestrictionTestParameter();
}
