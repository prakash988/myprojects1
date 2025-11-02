package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedFinancialApprovalDocumentTypeITO}
 * </p>
 * <p>
 * Description: Changed Financial Approval Document Type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 12:12
 */
@PlTO
public interface BCiChangedFinancialApprovalDocumentTypeITO extends BCiFinancialApprovalDocumentTypeITO, BCiVersionable {

	/**
	 * Gets financial approval document type id
	 *
	 * @return financial approval document type id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE)
	BCcDataId getFinancialApprovalDocumentTypeId();
}
