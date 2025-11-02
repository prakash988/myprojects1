package com.bcpraha.prj.psafs.bl.facade.system;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSecurityActionFacadeTestParameter}
 * </p>
 * <p>
 * Description: SecurityActionFacadeTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-05-2023 10:50
 */
public class BCcSecurityActionFacadeTestParameter extends BCcCommonTestParameter implements BCiSecurityActionFacadeTestParameter {

	private final BCiSecurityActionTestParameter securityActionTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aSecurityActionTestParameter SecurityActionTestParameter
	 */
	public BCcSecurityActionFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter, BCiSecurityActionTestParameter aSecurityActionTestParameter) {
		super(aUserTestParameter);
		securityActionTestParameter = aSecurityActionTestParameter;
	}

	@Override
	public BCiSecurityActionTestParameter getSecurityActionTestParameter() {
		return securityActionTestParameter;
	}
}
