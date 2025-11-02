package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.06.2022 15:55
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleBrowseViewOTO
		extends BCiBaseDataListOTO<BCiFinancialApprovalAuthorizationRuleItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for creation of new financial approval authorization rule
	 */
	BCnPermissionLevel getFinancialApprovalAuthorizationRuleCreationPermissionLevel();

	/**
	 * @return the permission level for the financial approval authorization rule list exporting
	 */
	BCnPermissionLevel getFinancialApprovalAuthorizationRuleListExportPermissionLevel();

}
