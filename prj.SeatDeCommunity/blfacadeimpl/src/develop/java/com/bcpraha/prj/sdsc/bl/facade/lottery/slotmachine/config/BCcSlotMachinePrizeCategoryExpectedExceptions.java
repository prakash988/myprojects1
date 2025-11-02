package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSlotMachinePrizeCategoryExpectedExceptions}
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
 * @date 5/22/2019 9:44 AM
 */
public class BCcSlotMachinePrizeCategoryExpectedExceptions implements BCiSlotMachinePrizeCategoryExpectedExceptions {

	private final BCiExpectedExceptions expectedExceptions;
	private final Class<?> expectedViewingSlotMachinePrizeCategoryMonetaryDataException;
	private final Class<?> expectedModificationSlotMachinePrizeCategoryMonetaryDataException;

	/**
	 * @param aExpectedExceptions exceptions
	 * @param aExpectedViewingSlotMachinePrizeCategoryMonetaryDataException exception
	 * @param aExpectedModificationSlotMachinePrizeCategoryMonetaryDataException exception
	 */
	public BCcSlotMachinePrizeCategoryExpectedExceptions(
			BCiExpectedExceptions aExpectedExceptions,
			Class<?> aExpectedViewingSlotMachinePrizeCategoryMonetaryDataException,
			Class<?> aExpectedModificationSlotMachinePrizeCategoryMonetaryDataException) {

		expectedExceptions = aExpectedExceptions;
		expectedViewingSlotMachinePrizeCategoryMonetaryDataException = aExpectedViewingSlotMachinePrizeCategoryMonetaryDataException;
		expectedModificationSlotMachinePrizeCategoryMonetaryDataException = aExpectedModificationSlotMachinePrizeCategoryMonetaryDataException;
	}

	/**
	 * @param aExpectedException exception
	 */
	public BCcSlotMachinePrizeCategoryExpectedExceptions(Class<?> aExpectedException) {

		expectedExceptions = new BCcExpectedExceptions(aExpectedException);
		expectedViewingSlotMachinePrizeCategoryMonetaryDataException = aExpectedException;
		expectedModificationSlotMachinePrizeCategoryMonetaryDataException = aExpectedException;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public Class<?> getExpectedViewingSlotMachinePrizeCategoryMonetaryDataException() {
		return expectedViewingSlotMachinePrizeCategoryMonetaryDataException;
	}

	@Override
	public Class<?> getExpectedModificationSlotMachinePrizeCategoryMonetaryDataException() {
		return expectedModificationSlotMachinePrizeCategoryMonetaryDataException;
	}
}
