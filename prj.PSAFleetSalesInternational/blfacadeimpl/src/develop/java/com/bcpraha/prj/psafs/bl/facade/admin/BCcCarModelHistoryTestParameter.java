package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarModelHistoryTestParameter}
 * </p>
 * <p>
 * Description: car model history test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/24/2021 8:25 AM
 */
public class BCcCarModelHistoryTestParameter implements BCiCarModelHistoryTestParameter {

	private final BCcDataId carModelId;
	private final Integer expectedCarModelHistoryCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarModelHistoryTestParameter}
	 *
	 * @param aCarModelId car model  id
	 * @param aExpectedCarModelHistoryCount expected car model history count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarModelHistoryTestParameter(
			BCcDataId aCarModelId,
			Integer aExpectedCarModelHistoryCount,
			BCiExpectedExceptions aExpectedExceptions) {
		super();
		carModelId = aCarModelId;
		expectedCarModelHistoryCount = aExpectedCarModelHistoryCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public Integer getExpectedCarModelHistoryCount() {
		return expectedCarModelHistoryCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
