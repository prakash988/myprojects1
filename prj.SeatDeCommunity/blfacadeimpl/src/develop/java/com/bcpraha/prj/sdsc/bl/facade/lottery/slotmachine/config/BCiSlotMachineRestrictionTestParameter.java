package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSlotMachineRestrictionTestParameter}
 * </p>
 * <p>
 * Description: Slot machine restriction test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.10.2017 14:51
 */
public interface BCiSlotMachineRestrictionTestParameter {

	/**
	 * @return identifier of the slot machine restriction
	 */
	BCcDataId getSlotMachineRestrictionId();

	/**
	 * @return salesman id
	 */
	BCcDataId getSalesmanId();

	/**
	 * @return slot machine restriction expected count
	 */
	Integer getSlotMachineRestrictionExpectedCount();

	/**
	 * @return expected exceptions
	 */
	BCiExpectedExceptions getExpectedExceptions();
}
