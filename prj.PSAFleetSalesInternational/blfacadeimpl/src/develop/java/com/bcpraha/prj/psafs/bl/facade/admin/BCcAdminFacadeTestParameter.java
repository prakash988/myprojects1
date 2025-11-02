package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcAdminFacadeTestParameter}
 * </p>
 * <p>
 * Description: Admin facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev$
 * @date 6. 12. 2013 11:42:34
 */
public class BCcAdminFacadeTestParameter extends BCcCommonTestParameter implements BCiAdminFacadeTestParameter {

	private final BCiAdminUserTestParameter adminUserTestParameter;
	private final BCiAdminCustomerInterestTestParameter adminCustomerInterestTestParameter;

	/**
	 * Constructs {@link BCcAdminFacadeTestParameter}
	 *
	 * @param aUserTestParameter user parameter
	 * @param aAdminUserTestParameter admin user test parameter
	 * @param aAdminCustomerInterestTestParameter admin customer interest test parameter
	 */
	public BCcAdminFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiAdminUserTestParameter aAdminUserTestParameter,
			BCiAdminCustomerInterestTestParameter aAdminCustomerInterestTestParameter) {

		super(aUserTestParameter);
		adminUserTestParameter = aAdminUserTestParameter;
		adminCustomerInterestTestParameter = aAdminCustomerInterestTestParameter;
	}

	@Override
	public BCiAdminUserTestParameter getAdminUserTestParameter() {
		return this.adminUserTestParameter;
	}

	@Override
	public BCiAdminCustomerInterestTestParameter getAdminCustomerInterestTestParameter() {
		return adminCustomerInterestTestParameter;
	}

}
