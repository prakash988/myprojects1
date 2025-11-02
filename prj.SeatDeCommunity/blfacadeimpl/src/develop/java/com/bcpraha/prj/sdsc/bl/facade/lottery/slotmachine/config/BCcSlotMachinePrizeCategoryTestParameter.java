package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSlotMachinePrizeCategoryTestParameter}
 * </p>
 * <p>
 * Description: Slot machine prize category test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.09.2017 17:09
 */
public class BCcSlotMachinePrizeCategoryTestParameter implements BCiSlotMachinePrizeCategoryTestParameter {

	private final BCcDataId slotMachinePrizeCategoryId;
	private final Integer expectedSlotMachinePrizeCategoryCount;
	private final BCcDataId slotMachinePrizeCategoryImageId;
	private final BCiSlotMachinePrizeCategoryExpectedExceptions slotMachinePrizeCategoryExpectedExceptions;

	/**
	 * @param aSlotMachinePrizeCategoryId slot machine period id
	 * @param aExpectedSlotMachinePrizeCategoryCount expected slot machine prize category count
	 * @param aSlotMachinePrizeCategoryImageId image id
	 * @param aSlotMachinePrizeCategoryExpectedExceptions expected exceptions
	 */
	public BCcSlotMachinePrizeCategoryTestParameter(
			BCcDataId aSlotMachinePrizeCategoryId,
			Integer aExpectedSlotMachinePrizeCategoryCount,
			BCcDataId aSlotMachinePrizeCategoryImageId,
			BCiSlotMachinePrizeCategoryExpectedExceptions aSlotMachinePrizeCategoryExpectedExceptions) {
		slotMachinePrizeCategoryId = aSlotMachinePrizeCategoryId;
		expectedSlotMachinePrizeCategoryCount = aExpectedSlotMachinePrizeCategoryCount;
		slotMachinePrizeCategoryImageId = aSlotMachinePrizeCategoryImageId;
		slotMachinePrizeCategoryExpectedExceptions = aSlotMachinePrizeCategoryExpectedExceptions;
	}

	@Override
	public BCcDataId getSlotMachinePrizeCategoryId() {
		return slotMachinePrizeCategoryId;
	}

	@Override
	public Integer getExpectedSlotMachinePrizeCategoryCount() {
		return expectedSlotMachinePrizeCategoryCount;
	}

	@Override
	public BCcDataId getSlotMachinePrizeCategoryImageId() {
		return slotMachinePrizeCategoryImageId;
	}

	@Override
	public BCiSlotMachinePrizeCategoryExpectedExceptions getSlotMachinePrizeCategoryExpectedExceptions() {
		return slotMachinePrizeCategoryExpectedExceptions;
	}
}
