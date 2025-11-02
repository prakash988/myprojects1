package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiAdminFacadeTestParameter}
 * </p>
 * <p>
 * Description: BCiAdminFacadeTestParameter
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
 * @date 6. 12. 2013 11:43:11
 */
public interface BCiAdminFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return User test parameter
	 */
	BCiAdminUserTestParameter getAdminUserTestParameter();

	/**
	 * @return External system log test parameter
	 */
	BCiAdminExternalSystemLogTestParameter getAdminExternalSystemLogTestParameter();

	/**
	 * @return admin customer interest test parameter
	 */
	BCiAdminCustomerInterestTestParameter getAdminCustomerInterestTestParameter();

	/**
	 * @return admin customer contract condition test parameter
	 */
	BCiAdminCustomerContractConditionTestParameter getAdminCustomerContractConditionTestParameter();
}
