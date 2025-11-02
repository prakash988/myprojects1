package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalEmailNotificationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 15:53
 */
@PlTO
public interface BCiFinancialApprovalEmailNotificationBrowseViewOTO
		extends BCiBaseDataListOTO<BCiFinancialApprovalEmailNotificationItemOTO> {

	/**
	 * Indicates whether a new financial approval email notification can be created or not
	 *
	 * @return permission level for the financial approval email notification creation
	 */
	BCnPermissionLevel getFinancialApprovalEmailNotificationCreationPermissionLevel();

	/**
	 * Indicates whether a list of financial approval email notifications can be exported
	 *
	 * @return permission level for the financial approval email notification list exporting
	 */
	BCnPermissionLevel getFinancialApprovalEmailNotificationListExportPermissionLevel();
}
