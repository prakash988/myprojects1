package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.document.BCiFinancialApprovalDocumentTypeItemOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDocumentTypeBrowseViewOTO}
 * </p>
 * <p>
 * Description: Financial Approval Document Type Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 12:11
 */
@PlTO
public interface BCiFinancialApprovalDocumentTypeBrowseViewOTO extends BCiBaseDataListOTO<BCiFinancialApprovalDocumentTypeItemOTO> {

	/**
	 * Gets financial approval document type creation permission level
	 *
	 * @return financial approval document type creation permission level
	 */
	BCnPermissionLevel getFinancialApprovalDocumentTypeCreationPermissionLevel();

	/**
	 * Gets financial approval document type list export permission level
	 *
	 * @return financial approval document type list export permission level
	 */
	BCnPermissionLevel getFinancialApprovalDocumentTypeListExportPermissionLevel();
}
