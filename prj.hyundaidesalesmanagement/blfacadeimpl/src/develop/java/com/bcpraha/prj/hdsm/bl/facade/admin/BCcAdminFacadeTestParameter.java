package com.bcpraha.prj.hdsm.bl.facade.admin;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;

/**
 * <p>
 * Title: {@link BCcAdminFacadeTestParameter}
 * </p>
 * <p>
 * Description: Admin facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/18/2019 9:23 AM
 */
public class BCcAdminFacadeTestParameter extends BCcCommonTestParameter implements BCiAdminFacadeTestParameter {

	private BCiAdminBenutzerTestParameter adminUserTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 */
	public BCcAdminFacadeTestParameter(BCiBenutzerTestParameter aUserTestParameter, BCiAdminBenutzerTestParameter aAdminUserTestParameter) {
		super(aUserTestParameter);
		adminUserTestParameter = aAdminUserTestParameter;
	}

	@Override
	public BCiAdminBenutzerTestParameter getAdminBenutzerTestParameter() {
		return adminUserTestParameter;
	}


}
