package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.user;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.user.BCiFinancialApprovalUserItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalUserBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial approval user browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev: 526 $
 * @date 23.08.2022 21:02:34
 */
@PlTO
public interface BCiFinancialApprovalUserBrowseViewOTO extends BCiBaseDataListOTO<BCiFinancialApprovalUserItemOTO> {

	/**
	 * Indicates whether a list of users can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getFinancialApprovalUserListExportPermissionLevel();
}
