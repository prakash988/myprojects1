package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDocumentITO}
 * </p>
 * <p>
 * Description: Financial approval document ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.06.2022 16:27
 */
@PlTO
public interface BCiFinancialApprovalDocumentITO extends BCiInputDataObject {

	/**
	 * @return document id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	BCcDataId getDocumentId();

	/**
	 * @return document type id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE)
	BCcDataId getFinancialApprovalDocumentTypeId();

}
