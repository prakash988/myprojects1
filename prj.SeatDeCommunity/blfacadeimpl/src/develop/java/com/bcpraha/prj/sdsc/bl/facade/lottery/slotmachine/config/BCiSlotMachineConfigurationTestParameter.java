package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSlotMachineConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Slot machine configuration test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2017 16:08
 */
public interface BCiSlotMachineConfigurationTestParameter extends BCiCommonTestParameter {

	/**
	 * @return competition id
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return slot machine period test parameter
	 */
	BCiSlotMachinePeriodTestParameter getSlotMachinePeriodTestParameter();

	/**
	 * @return slot machine prize category test parameter
	 */
	BCiSlotMachinePrizeCategoryTestParameter getSlotMachinePrizeCategoryTestParameter();

	/**
	 * @return slot machine prize parameter test parameter
	 */
	BCiSlotMachinePrizeParameterTestParameter getSlotMachinePrizeParameterTestParameter();

	/**
	 * @return slot machine restriction test parameter
	 */
	BCiSlotMachineRestrictionTestParameter getSlotMachineRestrictionTestParameter();

}
