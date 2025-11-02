package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDocumentTypeDetailOTO}
 * </p>
 * <p>
 * Description: Financial Approval Document Type Detail OTO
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
@BlTO
public interface BCiFinancialApprovalDocumentTypeDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets financial approval document type id
	 *
	 * @return financial approval document type id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE)
	BCcDataId getFinancialApprovalDocumentTypeId();

	/**
	 * Gets financial approval document type name
	 *
	 * @return financial approval document type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_TYPE_ENTITY.DOCUMENT_TYPE_NAME_LENGTH)
	String getFinancialApprovalDocumentTypeName();

	/* Action permissions */

	/**
	 * Gets financial approval document type modification permission level
	 *
	 * @return financial approval document type modification permission level
	 */
	BCnPermissionLevel getFinancialApprovalDocumentTypeModificationPermissionLevel();

	/**
	 * Gets financial approval document type deletion permission level
	 *
	 * @return financial approval document type deletion permission level
	 */
	BCnPermissionLevel getFinancialApprovalDocumentTypeDeletionPermissionLevel();
}
