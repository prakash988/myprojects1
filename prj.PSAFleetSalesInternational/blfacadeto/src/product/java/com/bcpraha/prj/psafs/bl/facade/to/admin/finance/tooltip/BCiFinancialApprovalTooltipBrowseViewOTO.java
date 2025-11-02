package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.tooltip.BCiFinancialApprovalTooltipItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTooltipBrowseViewOTO}
 * </p>
 * <p>
 * Description: financial approval tooltip browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.10.2022 13:26
 */
@PlTO
public interface BCiFinancialApprovalTooltipBrowseViewOTO extends BCiBaseDataListOTO<BCiFinancialApprovalTooltipItemOTO> {
	/**
	 * Indicates whether a new financial approval tooltip can be created or not
	 *
	 * @return permission level for the financial approval tooltip creation
	 */
	BCnPermissionLevel getFinancialApprovalTooltipCreationPermissionLevel();

	/**
	 * Indicates whether a list of financial approvals tooltip can be exported
	 *
	 * @return permission level for the financial approval tooltip list exporting
	 */
	BCnPermissionLevel getFinancialApprovalTooltipListExportPermissionLevel();
}
