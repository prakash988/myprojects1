package com.bcpraha.prj.psafs.bl.facade.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSecurityActionTestParameter}
 * </p>
 * <p>
 * Description: SecurityActionTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 28-04-2023 13:18
 */
public class BCcSecurityActionTestParameter implements BCiSecurityActionTestParameter {

	private final BCcDataId applicationVersionId;
	private final Integer expectedSecurityActionCount;
	private final BCiSecurityActionExpectedExceptions expectedExceptions;

	/**
	 * @param aApplicationVersionId applicationVersionId
	 * @param aExpectedSecurityActionCount ExpectedSecurityActionCount
	 * @param aExpectedExceptions ExpectedExceptions
	 */
	public BCcSecurityActionTestParameter(
			BCcDataId aApplicationVersionId,
			Integer aExpectedSecurityActionCount,
			BCiSecurityActionExpectedExceptions aExpectedExceptions) {
		applicationVersionId = aApplicationVersionId;
		expectedExceptions = aExpectedExceptions;
		expectedSecurityActionCount = aExpectedSecurityActionCount;
	}

	/**
	 * @return the applicationVersionId
	 */
	public BCcDataId getApplicationVersionId() {
		return applicationVersionId;
	}

	/**
	 * @return the expectedSecurityActionCount
	 */
	public Integer getExpectedSecurityActionCount() {
		return expectedSecurityActionCount;
	}

	@Override
	public BCiSecurityActionExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
