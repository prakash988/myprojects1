package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial approval type authorization browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 12:33
 */
@PlTO
public interface BCiFinancialApprovalTypeAuthorizationBrowseViewOTO
		extends BCiBaseDataListOTO<BCiFinancialApprovalTypeAuthorizationItemOTO> {

	/**
	 * @return the permission level for the financial approval type authorization creation
	 */
	BCnPermissionLevel getFinancialApprovalTypeAuthorizationCreationPermissionLevel();

	/**
	 * @return the permission level for the financial approval type authorization list exporting
	 */
	BCnPermissionLevel getFinancialApprovalTypeAuthorizationListExportPermissionLevel();

}
