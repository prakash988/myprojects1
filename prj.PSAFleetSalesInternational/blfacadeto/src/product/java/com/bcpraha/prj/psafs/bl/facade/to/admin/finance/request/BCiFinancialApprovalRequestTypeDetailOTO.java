package com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request;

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
 * Title: {@link BCiFinancialApprovalRequestTypeDetailOTO}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 17:32
 */
@PlTO
@BlTO
public interface BCiFinancialApprovalRequestTypeDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets financial approval request type id.
	 *
	 * @return the financial approval request type id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.FINANCIAL_APPROVAL_REQUEST_TYPE_ID_NULLABLE)
	BCcDataId getFinancialApprovalRequestTypeId();

	/**
	 * Gets financial approval request type name.
	 *
	 * @return the financial approval request type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_TYPE_ENTITY.REQUEST_TYPE_NAME_LENGTH)
	String getFinancialApprovalRequestTypeName();


	/* Action permissions */

	/**
	 * Indicates whether financial approval request type can be modified or not
	 *
	 * @return permission level for the financial approval request type modification
	 */
	BCnPermissionLevel getFinancialApprovalRequestTypeModificationPermissionLevel();

	/**
	 * Indicates whether financial approval request type be deleted or not
	 *
	 * @return permission level for the financial approval request type deletion
	 */
	BCnPermissionLevel getFinancialApprovalRequestTypeDeletionPermissionLevel();
}
