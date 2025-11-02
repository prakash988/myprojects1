package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestDetailOTO}
 * </p>
 * <p>
 * Description: Financial approval request detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2022 9:58
 */
@PlTO
public interface BCiFinancialApprovalRequestDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return financial approval request id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_ID_NULLABLE)
	BCcDataId getFinancialApprovalRequestId();

	/**
	 * @return financial approval request type
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getFinancialApprovalRequestType();

	/**
	 * @return subject
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_ENTITY.SUBJECT_LENGTH)
	String getSubject();

	/**
	 * @return financial approval authorization group list
	 */
	@Nullable(false)
	List<BCiKeyValueOTO<BCcDataId, String>> getFinancialApprovalAuthorizationGroupList();

	/**
	 * @return createdByUserName
	 */
	String getCreatedByUserName();

	/**
	 * @return createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return changedByUserName
	 */
	String getChangedByUserName();

	/**
	 * @return changedAt
	 */
	Date getChangedAt();

	/**
	 * @return financial approval request message list
	 */
	@Nullable(false)
	List<BCiFinancialApprovalRequestMessageOTO> getFinancialApprovalRequestMessageList();


	/* Permissions */

	/**
	 * @return financial approval request message creation permission level
	 */
	BCnPermissionLevel getFinancialApprovalRequestMessageCreationPermissionLevel();
}
