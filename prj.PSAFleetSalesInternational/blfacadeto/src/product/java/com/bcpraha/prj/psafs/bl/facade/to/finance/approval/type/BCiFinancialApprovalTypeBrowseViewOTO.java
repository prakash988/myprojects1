package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial Approval Type Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 10:36
 */
@PlTO
public interface BCiFinancialApprovalTypeBrowseViewOTO extends BCiBaseDataListOTO<BCiFinancialApprovalTypeItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for creation of new financial approval type
	 */
	BCnPermissionLevel getFinancialApprovalInternationalTypeCreationPermissionLevel();

	/**
	 * @return the permission level for the financial approval type list exporting
	 */
	BCnPermissionLevel getFinancialApprovalTypeListExportPermissionLevel();
}
