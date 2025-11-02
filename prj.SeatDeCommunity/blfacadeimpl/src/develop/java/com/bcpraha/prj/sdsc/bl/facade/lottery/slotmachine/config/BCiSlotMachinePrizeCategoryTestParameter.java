package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeCategoryTestParameter}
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
 * @date 27.09.2017 17:05
 */
public interface BCiSlotMachinePrizeCategoryTestParameter {

	/**
	 * @return slot machine prize category id
	 */
	BCcDataId getSlotMachinePrizeCategoryId();

	/**
	 * @return expected slot machine prize category count
	 */
	Integer getExpectedSlotMachinePrizeCategoryCount();

	/**
	 * @return slot machine prize category image id
	 */
	BCcDataId getSlotMachinePrizeCategoryImageId();

	/**
	 * @return expected exceptions
	 */
	BCiSlotMachinePrizeCategoryExpectedExceptions getSlotMachinePrizeCategoryExpectedExceptions();
}
