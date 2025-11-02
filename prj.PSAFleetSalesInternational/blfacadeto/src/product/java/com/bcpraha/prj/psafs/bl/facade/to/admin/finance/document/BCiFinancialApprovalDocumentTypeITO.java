package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDocumentTypeITO}
 * </p>
 * <p>
 * Description: Benefit ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 12:14
 */
@PlTO
public interface BCiFinancialApprovalDocumentTypeITO extends BCiInputDataObject {

	/**
	 * Gets financial approval document type name
	 *
	 * @return financial approval document type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_LENGTH)
	String getFinancialApprovalDocumentTypeName();

}
