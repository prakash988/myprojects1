package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestMessageOTO}
 * </p>
 * <p>
 * Description: Financial approval request message OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2022 10:16
 */
@PlTO
public interface BCiFinancialApprovalRequestMessageOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return financial approval request message id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_NULLABLE)
	BCcDataId getFinancialApprovalRequestMessageId();

	/**
	 * @return createdByUserName
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return createdAt
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return message
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_ENTITY.MESSAGE_NULLABLE)
	String getMessage();

	/**
	 * @return document list
	 */
	@Nullable(value = true)
	List<BCiKeyValueOTO<BCcDataId, String>> getDocumentList();

}
