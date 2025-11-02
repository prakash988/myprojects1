package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeCategoryExpectedExceptions}
 * </p>
 * <p>
 * Description: slot machine prize category expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/22/2019 9:40 AM
 */
public interface BCiSlotMachinePrizeCategoryExpectedExceptions {

	/**
	 * @return expected exceptions
	 */
	BCiExpectedExceptions getExpectedExceptions();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedViewingSlotMachinePrizeCategoryMonetaryDataException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedModificationSlotMachinePrizeCategoryMonetaryDataException();
}
