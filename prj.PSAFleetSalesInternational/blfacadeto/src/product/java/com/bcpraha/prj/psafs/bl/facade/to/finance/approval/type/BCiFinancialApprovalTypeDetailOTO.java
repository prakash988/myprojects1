package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeDetailOTO}
 * </p>
 * <p>
 * Description: Financial Approval Type Detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 24.04.2022 10:52
 */
@PlTO
@BlTO
public interface BCiFinancialApprovalTypeDetailOTO extends BCiMarketMandantContextAwareOTO, BCiOutputDataObject, BCiVersionable {

	/**
	 * @return financial approval type id
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_ID_NULLABLE)
	BCcDataId getFinancialApprovalTypeId();

	/**
	 * @return transaction id (not null in create mode)
	 */
	@Nullable(true)
	BCcDataId getTransactionId();

	/**
	 * @return type code
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_CODE_NULLABLE)
	String getFinancialApprovalTypeCode();

	/**
	 * @return type name
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.FINANCIAL_APPROVAL_TYPE_NAME_NULLABLE)
	String getFinancialApprovalTypeName();

	/**
	 * @return financial approval type state
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_VERSION_ENTITY.FINANCIAL_APPROVAL_TYPE_STATE_NULLABLE)
	BCnFinancialApprovalTypeState getFinancialApprovalTypeState();

	/**
	 * @return car utilization
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType();

	/**
	 * @return name of the user who created the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return name of the user who created the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return name of the user who changed the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return name of the user who changed the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_TYPE_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/**
	 * @return financial approval type customer category
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getFinancialApprovalCustomerCategoryList();


	/* Field permissions */

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getFinancialApprovalTypeNameFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getCarUtilizationTypeFieldPermissionLevel();

	/**
	 * Indicates whether field can be modified or not
	 *
	 * @return permission level for field modification
	 */
	BCnPermissionLevel getFinancialApprovalCustomerCategoryFieldPermissionLevel();

	/* Permissions */

	/**
	 * @return the financial approval request list viewing permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalTypeNationalAuthorizationListPermissionLevel();

	/**
	 * @return the financial approval request list viewing permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalTypeInternationalAuthorizationListPermissionLevel();

	/* Action Securities */

	/**
	 * Gets financial approval type creation permission level.
	 *
	 * @return the financial approval type creation permission level
	 */
	BCnPermissionLevel getFinancialApprovalNationalTypeCreationPermissionLevel();

	/**
	 * Gets financial approval type modification permission level
	 *
	 * @return the financial approval type deletion modification level
	 */
	BCnPermissionLevel getFinancialApprovalTypeModificationPermissionLevel();

	/**
	 * Gets financial approval type deletion permission level.
	 *
	 * @return the financial approval type deletion permission level
	 */
	BCnPermissionLevel getFinancialApprovalTypeDeletionPermissionLevel();
}
