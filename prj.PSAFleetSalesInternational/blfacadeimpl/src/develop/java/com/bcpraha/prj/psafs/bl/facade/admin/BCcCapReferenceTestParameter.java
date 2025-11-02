package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCapReferenceTestParameter}
 * </p>
 * <p>
 * Description: Cap Reference Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.02.2022 16:55
 */
public class BCcCapReferenceTestParameter implements BCiCapReferenceTestParameter {

	private final Integer expectedCapReferenceCount;
	private final BCcDataId externalCarModelVersionId;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCapReferenceTestParameter}
	 *
	 * @param aExpectedCapReferenceCount expected CAP reference count
	 * @param aExternalCarModelVersionId external car model version ID
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCapReferenceTestParameter(
			Integer aExpectedCapReferenceCount,
			BCcDataId aExternalCarModelVersionId,
			BCiExpectedExceptions aExpectedExceptions) {

		expectedCapReferenceCount = aExpectedCapReferenceCount;
		externalCarModelVersionId = aExternalCarModelVersionId;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public Integer getExpectedCapReferenceCount() {
		return expectedCapReferenceCount;
	}

	@Override
	public BCcDataId getExternalCarModelVersionId() {
		return externalCarModelVersionId;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
