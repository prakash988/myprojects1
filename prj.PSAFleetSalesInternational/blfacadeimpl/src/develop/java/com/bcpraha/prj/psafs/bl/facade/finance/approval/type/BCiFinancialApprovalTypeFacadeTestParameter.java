package com.bcpraha.prj.psafs.bl.facade.finance.approval.type;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationTestParameter;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeFacadeTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Type Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.05.2022 14:58
 */
public interface BCiFinancialApprovalTypeFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return financial approval type test parameter
	 */
	BCiFinancialApprovalTypeTestParameter getFinancialApprovalTypeTestParameter();

	/**
	 * @return financial approval type authorization test parameter
	 */
	BCiFinancialApprovalTypeAuthorizationTestParameter getFinancialApprovalTypeAuthorizationTestParameter();

}
