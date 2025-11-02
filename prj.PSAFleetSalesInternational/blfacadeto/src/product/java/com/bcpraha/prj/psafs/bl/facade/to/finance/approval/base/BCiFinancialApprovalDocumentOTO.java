package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDocumentOTO}
 * </p>
 * <p>
 * Description: Financial approval document OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.06.2022 16:23
 */
@PlTO(idProperty = "documentId")
public interface BCiFinancialApprovalDocumentOTO extends BCiOutputDataObject {

//	/**
//	 * @return financial approval id
//	 */
//	BCcDataId getFinancialApprovalDocumentId();

	/**
	 * @return document id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	BCcDataId getDocumentId();

	/**
	 * @return document type
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getFinancialApprovalDocumentType();

	/**
	 * @return file name
	 */
	String getFileName();

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @return the created by user name
	 */
	String getCreatedByUserName();

	/**
	 * Gets modification permission level
	 *
	 * @return modification permission level
	 */
	BCnPermissionLevel getModificationPermissionLevel();

}
