package com.bcpraha.prj.psafs.bl.facade.extsys;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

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
public class BCcExternalSystemTestParameter extends BCcCommonTestParameter implements BCiExternalSystemTestParameter {

	private final BCiExternalSystemExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcExternalSystemTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcExternalSystemTestParameter(BCiUserTestParameter aUserTestParameter, BCiExternalSystemExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiExternalSystemExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
