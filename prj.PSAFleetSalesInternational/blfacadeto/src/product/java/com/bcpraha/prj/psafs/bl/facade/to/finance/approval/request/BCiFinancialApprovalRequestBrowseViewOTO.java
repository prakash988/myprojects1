package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial Approval Request Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 7:29
 */
@PlTO
public interface BCiFinancialApprovalRequestBrowseViewOTO extends BCiBaseDataListOTO<BCiFinancialApprovalRequestItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for creation of new financial approval request
	 */
	BCnPermissionLevel getFinancialApprovalRequestCreationPermissionLevel();

	/**
	 * @return the permission level for the financial approval request list exporting
	 */
	BCnPermissionLevel getFinancialApprovalRequestListExportPermissionLevel();
}