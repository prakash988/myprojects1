package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSlotMachinePrizeParameterTestParameter}
 * </p>
 * <p>
 * Description: Slot machine prize parameter test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.10.2017 15:55
 */
public class BCcSlotMachinePrizeParameterTestParameter implements BCiSlotMachinePrizeParameterTestParameter {

	private final BCcDataId slotMachinePrizeParameterId;
	private final Integer expectedSlotMachinePrizeParameterCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aSlotMachinePrizeParameterId parameter id
	 * @param aExpectedSlotMachinePrizeParameterCount expected count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcSlotMachinePrizeParameterTestParameter(
			BCcDataId aSlotMachinePrizeParameterId,
			Integer aExpectedSlotMachinePrizeParameterCount, BCiExpectedExceptions aExpectedExceptions) {
		slotMachinePrizeParameterId = aSlotMachinePrizeParameterId;
		expectedSlotMachinePrizeParameterCount = aExpectedSlotMachinePrizeParameterCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getSlotMachinePrizeParameterId() {
		return slotMachinePrizeParameterId;
	}

	@Override
	public Integer getExpectedSlotMachinePrizeParameterCount() {
		return expectedSlotMachinePrizeParameterCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
