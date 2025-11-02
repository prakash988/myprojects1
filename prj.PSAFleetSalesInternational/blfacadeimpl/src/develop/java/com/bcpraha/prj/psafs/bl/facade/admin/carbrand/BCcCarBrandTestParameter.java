package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCarBrandTestParameter}
 * </p>
 * <p>
 * Description: Car brand test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 19:55
 */
public class BCcCarBrandTestParameter implements BCiCarBrandTestParameter {

	private final BCcDataId carBrandId;
	private final String carBrandName;
	private final String carBrandNewName;
	private final String carBrandCode;
	private final String carBrandNewCode;
	private final int expectedAvailableCarBrandCount;
	private final BCiCarBrandExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarBrandTestParameter}.
	 *
	 * @param aCarBrandId car brand ID
	 * @param aCarBrandName car brand name
	 * @param aCarBrandNewName new car brand name
	 * @param aCarBrandCode car brand code
	 * @param aCarBrandNewCode new car brand code
	 * @param aExpectedAvailableCarBrandCount expected available car brand count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarBrandTestParameter(
			BCcDataId aCarBrandId,
			String aCarBrandName,
			String aCarBrandNewName,
			String aCarBrandCode,
			String aCarBrandNewCode,
			int aExpectedAvailableCarBrandCount,
			BCiCarBrandExpectedExceptions aExpectedExceptions) {
		carBrandId = aCarBrandId;
		carBrandName = aCarBrandName;
		carBrandNewName = aCarBrandNewName;
		carBrandCode = aCarBrandCode;
		carBrandNewCode = aCarBrandNewCode;
		expectedAvailableCarBrandCount = aExpectedAvailableCarBrandCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarBrandExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCarBrandId() {
		return carBrandId;
	}

	@Override
	public String getCarBrandName() {
		return carBrandName;
	}

	@Override
	public String getCarBrandNewName() {
		return carBrandNewName;
	}

	@Override
	public String getCarBrandCode() {
		return carBrandCode;
	}

	@Override
	public String getCarBrandNewCode() {
		return carBrandNewCode;
	}

	@Override
	public int getExpectedAvailableCarBrandCount() {
		return expectedAvailableCarBrandCount;
	}
}
