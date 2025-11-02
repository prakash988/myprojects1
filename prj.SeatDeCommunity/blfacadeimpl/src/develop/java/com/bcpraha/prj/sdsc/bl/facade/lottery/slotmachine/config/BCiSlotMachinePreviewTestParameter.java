package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSlotMachinePreviewTestParameter}
 * </p>
 * <p>
 * Description: Slot machine preview test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.10.2017 14:13
 */
public interface BCiSlotMachinePreviewTestParameter extends BCiCommonTestParameter {

	/**
	 * @return slot machine period id
	 */
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return slot machine image id
	 */
	BCcDataId getSlotMachineImageId();

	/**
	 * @return expected exceptions
	 */
	BCiSlotMachinePreviewExpectedExceptions getExpectedExceptions();

}
