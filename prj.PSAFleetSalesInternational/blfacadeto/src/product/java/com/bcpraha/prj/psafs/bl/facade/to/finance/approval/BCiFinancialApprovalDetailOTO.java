package com.bcpraha.prj.psafs.bl.facade.to.finance.approval;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataOriginTypeAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalDetailOTO}
 * </p>
 * <p>
 * Description: Financial Approval Detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 18:08
 */
@PlTO
@BlTO
public interface BCiFinancialApprovalDetailOTO
		extends BCiMarketMandantContextAwareOTO, BCiOutputDataObject, BCiDataOriginTypeAwareOTO, BCiVersionable {

	/**
	 * @return financial approval id
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * @return state
	 */
	BCnFinancialApprovalState getState();

	/**
	 * @return the reason for cancellation (it's filled only when the state is {@link BCnFinancialApprovalState#CANCELED})
	 */
	BCnFinancialApprovalCancellationReason getCancellationReason();

	/**
	 * @return responsible user name
	 */
	String getResponsibleUserName();

	/**
	 * @return customer category name
	 */
	String getCustomerCategoryName();

	/**
	 * Gets financial approval car utilization type
	 *
	 * @return financial approval car utilization type
	 */
	BCnFinancialApprovalTypeCarUtilizationType getCarUtilizationType();

	/**
	 * @return financial approval type name
	 */
	String getFinancialApprovalTypeName();

	/**
	 * Gets financial approval car utilization type
	 *
	 * @return financial approval car utilization type
	 */
	String getFinancialApprovalAuthorizationRuleNames();

	/**
	 * @return is confidential
	 */
	boolean isConfidential();

	/* Customer */

	/**
	 * @return the customer identifier
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.CUSTOMER_ID_NULLABLE)
	BCcDataId getCustomerId();

	/**
	 * @return the customer code
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_CODE_LENGTH)
	String getCustomerCode();

	/**
	 * @return the customer national ident
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	String getCustomerNationalIdent();

	/**
	 * @return the customer legal name
	 */
	@Nullable(BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_LEGAL_NAME_LENGTH)
	String getCustomerLegalName();

	/**
	 * @return the street and number
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NULLABLE
			|| BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_LENGTH
			+ BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.STREET_NUMBER_LENGTH + 1)
	String getStreetAndNumber();

	/**
	 * @return the zip and city
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_NULLABLE || BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.ZIP_LENGTH + BCcgTOConstraintMetadata.DCU_CUSTOMER_ENTITY.CITY_LENGTH + 1)
	String getZipAndCity();

	/* Protocol */

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/* Protocol request */

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return protocol request code
	 */
	String getProtocolRequestCode();


	/* Profitability study */

	/**
	 * @return profitability study id
	 */
	BCcDataId getProfitabilityStudyId();

	/**
	 * Gets profitability study code.
	 *
	 * @return the profitability study code
	 */
	String getProfitabilityStudyCode();

	/**
	 * Gets profitability study external url.
	 *
	 * @return the profitability study external url
	 */
	String getExternalProfitabilityStudyUrl();

	/**
	 * @return profitability study created at
	 */
	Date getProfitabilityStudyCreatedAt();

	/* Statistics */

	/**
	 * @return name of the user who created the financial approval
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return name of the user who created the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return name of the user who changed the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return name of the user who changed the protocol
	 */
	@Nullable(BCcgTOConstraintMetadata.DFA_FINANCIAL_APPROVAL_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/* Action Securities */

	/**
	 * Gets financial approval deletion permission level.
	 *
	 * @return the financial approval deletion permission level
	 */
	BCnPermissionLevel getFinancialApprovalDeletionPermissionLevel();

	/**
	 * Gets financial approval state modification permission level.
	 *
	 * @return the financial approval state modification permission level
	 */
	BCnPermissionLevel getFinancialApprovalStateModificationPermissionLevel();

	/**
	 * @return permission level for the "customer" viewing
	 */
	BCnPermissionLevel getCustomerViewingPermissionLevel();

	/**
	 * @return permission level for the "protocol" viewing
	 */
	BCnPermissionLevel getProtocolViewingPermissionLevel();

	/**
	 * @return permission level for the "protocol request" viewing
	 */
	BCnPermissionLevel getProtocolRequestViewingPermissionLevel();

	/**
	 * @return permission level for the "profitability study" viewing
	 */
	BCnPermissionLevel getExternalProfitabilityStudyViewingPermissionLevel();

	/* Tabs */

	/**
	 * @return permission level for accessing financial approval base data
	 */
	BCnPermissionLevel getViewFinancialApprovalBaseDataPermissionLevel();

	/**
	 * @return the financial approval request list viewing permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalAuthorizationListPermissionLevel();

	/**
	 * Gets financial approval request list viewing permission level.
	 *
	 * @return the financial approval request list viewing permission level
	 */
	BCnPermissionLevel getViewFinancialApprovalRequestListPermissionLevel();
}
