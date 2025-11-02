package com.bcpraha.prj.psafs.bl.facade.extsys;

/**
 * <p>
 * Title: {@link BCcExternalSystemTestParameter}
 * </p>
 * <p>
 * Description: External System Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.10.2019 10:25
 */
public class BCcExternalSystemTestParameter implements BCiExternalSystemTestParameter {

	private final BCiExternalSystemExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcExternalSystemTestParameter}
	 *
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcExternalSystemTestParameter(BCiExternalSystemExpectedExceptions aExpectedExceptions) {
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiExternalSystemExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
