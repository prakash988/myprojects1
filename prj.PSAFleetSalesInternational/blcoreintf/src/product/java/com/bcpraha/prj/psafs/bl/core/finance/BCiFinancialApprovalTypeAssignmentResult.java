package com.bcpraha.prj.psafs.bl.core.finance;

import java.util.List;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAssignmentResult}
 * </p>
 * <p>
 * Description: Is International Finacial Approval Type Result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.07.2022 8:39
 */
public interface BCiFinancialApprovalTypeAssignmentResult {

	/**
	 * Gets financial approval type version id
	 *
	 * @return financial approval type version id
	 */
	BCcDataId getFinancialApprovalTypeVersionId();

	/**
	 * Gets international
	 *
	 * @return international
	 */
	Boolean getInternational();

	/**
	 * @return financial approval authorization rule id
	 */
	Set<BCcDataId> getFinancialApprovalAuthorizationRuleIdSet();

	/**
	 * @return unresolvable financial approval authorization rule list
	 */
	List<String> getUnresolvableFinancialApprovalAuthorizationRuleList();

}
