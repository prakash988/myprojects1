package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPrizeCategoryTestParameter}
 * </p>
 * <p>
 * Description: Spinning wheel prize category test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 9:06
 */
public class BCcSpinningWheelPrizeCategoryTestParameter implements BCiSpinningWheelPrizeCategoryTestParameter {

	private final BCcDataId spinningWheelPrizeCategoryId;
	private final Integer expectedSpinningWheelPrizeCategoryCount;
	private final BCiSpinningWheelPrizeCategoryExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcSpinningWheelPrizeCategoryTestParameter}
	 *
	 * @param aSpinningWheelPrizeCategoryId spinning wheel prize category id
	 * @param aExpectedSpinningWheelPrizeCategoryCount expected spinning wheel prize category count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcSpinningWheelPrizeCategoryTestParameter(
			BCcDataId aSpinningWheelPrizeCategoryId,
			Integer aExpectedSpinningWheelPrizeCategoryCount,
			BCiSpinningWheelPrizeCategoryExpectedExceptions aExpectedExceptions) {
		spinningWheelPrizeCategoryId = aSpinningWheelPrizeCategoryId;
		expectedSpinningWheelPrizeCategoryCount = aExpectedSpinningWheelPrizeCategoryCount;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the spinningWheelPrizeCategoryId
	 */
	@Override
	public BCcDataId getSpinningWheelPrizeCategoryId() {
		return spinningWheelPrizeCategoryId;
	}

	/**
	 * @return expectedSpinningWheelPrizeCategoryCount
	 */
	@Override
	public Integer getExpectedSpinningWheelPrizeCategoryCount() {
		return expectedSpinningWheelPrizeCategoryCount;
	}

	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCiSpinningWheelPrizeCategoryExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
