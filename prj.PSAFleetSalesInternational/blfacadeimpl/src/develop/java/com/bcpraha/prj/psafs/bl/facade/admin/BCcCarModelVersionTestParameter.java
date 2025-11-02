package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: Car model version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2022 9:33
 */
public class BCcCarModelVersionTestParameter implements BCiCarModelVersionTestParameter {

	private final BCcDataId carModelId;
	private final BCcDataId carModelVersionId;
	private final Integer expectedCarModelVersionCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aCarModelId car model id
	 * @param aCarModelVersionId car model version id
	 * @param aExpectedCarModelVersionCount expected car model version count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarModelVersionTestParameter(
			BCcDataId aCarModelId,
			BCcDataId aCarModelVersionId,
			Integer aExpectedCarModelVersionCount,
			BCiExpectedExceptions aExpectedExceptions) {
		carModelId = aCarModelId;
		carModelVersionId = aCarModelVersionId;
		expectedCarModelVersionCount = aExpectedCarModelVersionCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public BCcDataId getCarModelVersionId() {
		return carModelVersionId;
	}

	@Override
	public Integer getExpectedCarModelVersionCount() {
		return expectedCarModelVersionCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
