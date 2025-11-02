package com.bcpraha.prj.psafs.bl.facade.extsys;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcExternalSystemFacadeTestParameter}
 * </p>
 * <p>
 * Description: External system facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22/03/2021 17:26
 */
public class BCcExternalSystemFacadeTestParameter extends BCcCommonTestParameter implements BCiExternalSystemFacadeTestParameter {

	private final BCiExternalSystemTestParameter externalSystemTestParameter;
	private final BCiExternalSystemLogTestParameter externalSystemLogTestParameter;

	/**
	 * Constructs {@link BCcExternalSystemFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aExternalSystemTestParameter external system test parameter
	 * @param aExternalSystemLogTestParameter external system log test parameter
	 */
	public BCcExternalSystemFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiExternalSystemTestParameter aExternalSystemTestParameter,
			BCiExternalSystemLogTestParameter aExternalSystemLogTestParameter) {
		super(aUserTestParameter);
		externalSystemTestParameter = aExternalSystemTestParameter;
		externalSystemLogTestParameter = aExternalSystemLogTestParameter;
	}

	@Override
	public BCiExternalSystemTestParameter getExternalSystemTestParameter() {
		return externalSystemTestParameter;
	}

	@Override
	public BCiExternalSystemLogTestParameter getExternalSystemLogTestParameter() {
		return externalSystemLogTestParameter;
	}
}
