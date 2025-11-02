package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.request.BCiFinancialApprovalRequestTypeItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestTypeBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 16:00
 */
@PlTO
public interface BCiFinancialApprovalRequestTypeBrowseViewOTO extends BCiBaseDataListOTO<BCiFinancialApprovalRequestTypeItemOTO> {

	/**
	 * Indicates whether a new financial approval request type can be created or not
	 *
	 * @return permission level for the financial approval request type creation
	 */
	BCnPermissionLevel getFinancialApprovalRequestTypeCreationPermissionLevel();

	/**
	 * Indicates whether a list of financial approval request types can be exported
	 *
	 * @return permission level for the financial approval request type list exporting
	 */
	BCnPermissionLevel getFinancialApprovalRequestTypeListExportPermissionLevel();
}
