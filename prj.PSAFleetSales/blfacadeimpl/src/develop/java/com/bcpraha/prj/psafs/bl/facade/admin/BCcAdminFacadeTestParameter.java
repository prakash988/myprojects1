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
	private final BCiAdminExternalSystemLogTestParameter adminExternalSystemLogTestParameter;
	private final BCiAdminCustomerInterestTestParameter adminCustomerInterestTestParameter;
	private final BCiAdminCustomerContractConditionTestParameter adminCustomerContractConditionTestParameter;

	/**
	 * Constructs {@link BCcAdminFacadeTestParameter}
	 *
	 * @param aUserTestParameter user parameter
	 * @param aAdminUserTestParameter admin user test parameter
	 * @param aAdminExternalSysteLogTestParameter admin external system test parameter
	 * @param aAdminCustomerInterestTestParameter admin customer interest test parameter
	 * @param aAdminCustomerContractConditionTestParameter admin customer contract condition test parameter
	 */
	public BCcAdminFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiAdminUserTestParameter aAdminUserTestParameter,
			BCiAdminExternalSystemLogTestParameter aAdminExternalSysteLogTestParameter,
			BCiAdminCustomerInterestTestParameter aAdminCustomerInterestTestParameter,
			BCiAdminCustomerContractConditionTestParameter aAdminCustomerContractConditionTestParameter) {

		super(aUserTestParameter);
		adminUserTestParameter = aAdminUserTestParameter;
		adminExternalSystemLogTestParameter = aAdminExternalSysteLogTestParameter;
		adminCustomerInterestTestParameter = aAdminCustomerInterestTestParameter;
		adminCustomerContractConditionTestParameter = aAdminCustomerContractConditionTestParameter;
	}

	@Override
	public BCiAdminUserTestParameter getAdminUserTestParameter() {
		return this.adminUserTestParameter;
	}

	@Override
	public BCiAdminExternalSystemLogTestParameter getAdminExternalSystemLogTestParameter() {
		return adminExternalSystemLogTestParameter;
	}

	@Override
	public BCiAdminCustomerInterestTestParameter getAdminCustomerInterestTestParameter() {
		return adminCustomerInterestTestParameter;
	}

	@Override
	public BCiAdminCustomerContractConditionTestParameter getAdminCustomerContractConditionTestParameter() {
		return adminCustomerContractConditionTestParameter;
	}

}
