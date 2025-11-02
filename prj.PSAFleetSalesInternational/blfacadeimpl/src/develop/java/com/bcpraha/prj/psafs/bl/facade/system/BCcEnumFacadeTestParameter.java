package com.bcpraha.prj.psafs.bl.facade.system;

import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcEnumFacadeTestParameter}
 * </p>
 * <p>
 * Description: Enum facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 06.02.2024 14:29
 */
public class BCcEnumFacadeTestParameter extends BCcCommonTestParameter implements BCiEnumFacadeTestParameter{

	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcEnumFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcEnumFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		expectedExceptions = aExpectedExceptions;
	}


	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
