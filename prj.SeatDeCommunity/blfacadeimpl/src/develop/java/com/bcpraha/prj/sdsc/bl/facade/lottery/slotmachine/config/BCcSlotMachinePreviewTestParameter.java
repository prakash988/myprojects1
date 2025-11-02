package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSlotMachinePreviewTestParameter}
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
 * @date 30.10.2017 14:25
 */
public class BCcSlotMachinePreviewTestParameter extends BCcCommonTestParameter implements BCiSlotMachinePreviewTestParameter {

	private final BCcDataId slotMachinePeriodId;
	private final BCcDataId slotMachineImageId;
	private final BCiSlotMachinePreviewExpectedExceptions expectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aSlotMachinePeriodId slot machine period id
	 * @param aSlotMachineImageId slot machine image id
	 * @param aExpectedExceptions exceptions
	 */
	public BCcSlotMachinePreviewTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aSlotMachinePeriodId,
			BCcDataId aSlotMachineImageId,
			BCiSlotMachinePreviewExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		slotMachinePeriodId = aSlotMachinePeriodId;
		slotMachineImageId = aSlotMachineImageId;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getSlotMachinePeriodId() {
		return slotMachinePeriodId;
	}

	@Override
	public BCcDataId getSlotMachineImageId() {
		return slotMachineImageId;
	}

	@Override
	public BCiSlotMachinePreviewExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

}
