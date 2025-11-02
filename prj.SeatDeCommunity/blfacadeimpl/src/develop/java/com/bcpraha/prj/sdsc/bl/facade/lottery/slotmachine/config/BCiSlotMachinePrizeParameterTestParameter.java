package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeParameterTestParameter}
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
 * @date 06.10.2017 15:53
 */
public interface BCiSlotMachinePrizeParameterTestParameter {

	/**
	 * @return slot machine prize parameter id
	 */
	BCcDataId getSlotMachinePrizeParameterId();

	/**
	 * @return expected slot machine period count
	 */
	Integer getExpectedSlotMachinePrizeParameterCount();

	/**
	 * @return expected exceptions
	 */
	BCiExpectedExceptions getExpectedExceptions();
}
