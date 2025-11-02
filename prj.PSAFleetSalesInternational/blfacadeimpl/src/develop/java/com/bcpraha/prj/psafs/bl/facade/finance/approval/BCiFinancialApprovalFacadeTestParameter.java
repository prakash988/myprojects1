package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.BCiFinancialApprovalAuthorizationTestParameter;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalFacadeTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 16:02
 */
public interface BCiFinancialApprovalFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return financial approval test parameter
	 */
	BCiFinancialApprovalTestParameter getFinancialApprovalTestParameter();

	/**
	 * @return financial approval authorization test parameter
	 */
	BCiFinancialApprovalAuthorizationTestParameter getFinancialApprovalAuthorizationTestParameter();

	/**
	 * @return financial approval request test parameter
	 */
	BCiFinancialApprovalRequestTestParameter getFinancialApprovalRequestTestParameter();
}
