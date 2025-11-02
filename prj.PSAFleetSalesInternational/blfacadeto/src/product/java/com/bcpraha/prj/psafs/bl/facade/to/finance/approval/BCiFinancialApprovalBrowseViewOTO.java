package com.bcpraha.prj.psafs.bl.facade.to.finance.approval;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial Approval Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 17:29
 */
@PlTO
public interface BCiFinancialApprovalBrowseViewOTO extends BCiBaseDataListOTO<BCiFinancialApprovalItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for creation of new financial approval
	 */
	BCnPermissionLevel getFinancialApprovalCreationPermissionLevel();

	/**
	 * @return the permission level for the financial approval list exporting
	 */
	BCnPermissionLevel getFinancialApprovalListExportPermissionLevel();

	/**
	 * @return the permission level for the financial approval authorization report generation
	 */
	BCnPermissionLevel getFinancialApprovalReportGenerationPermissionLevel();
}
