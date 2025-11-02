package com.bcpraha.prj.psafs.bl.core.finance;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiFinanceSecurityResolver}
 * </p>
 * <p>
 * Description: Finance Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 16:36
 */
public interface BCiFinanceSecurityResolver extends BCiCommonSecurityResolver<BCnFinanceSecurityAction> {

	/* Financial Approval */

	/**
	 * Resolves permission level for the financial approval list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval list export
	 */
	BCnPermissionLevel resolveFinancialApprovalListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval overview viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval overview viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for financial approval report generation
	 *
	 * @param aSessionUser session user
	 * @return financial approval report generation permission level
	 */
	BCnPermissionLevel resolveFinancialApprovalReportGenerationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for financial approval viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId The identifier of the financial approval
	 * @return permission level for financial approval viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval creation
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerId the customer identification
	 * @return permission level for financial approval creation
	 */
	BCnPermissionLevel resolveFinancialApprovalCreationForCustomerPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId);

	/**
	 * Resolves permission level for financial approval creation
	 *
	 * @param aSessionUser Session user
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId the profitability study identification
	 * @return permission level for financial approval creation
	 */
	BCnPermissionLevel resolveFinancialApprovalCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId);

	/**
	 * Resolves permission level for financial approval deletion
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId The identifier of the financial approval
	 * @return permission level for financial approval deletion
	 */
	BCnPermissionLevel resolveFinancialApprovalDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval state modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId The identifier of the financial approval
	 * @return permission level for financial approval state modification
	 */
	BCnPermissionLevel resolveFinancialApprovalStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId The identifier of the financial approval
	 * @return permission level for financial approval base data viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalBaseDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId The identifier of the financial approval
	 * @return permission level for financial approval base data modification
	 */
	BCnPermissionLevel resolveFinancialApprovalBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval market field
	 *
	 * @param aSessionUser the session user
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval market field
	 */
	BCnPermissionLevel resolveFinancialApprovalMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval mandant field
	 */
	BCnPermissionLevel resolveFinancialApprovalMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalProfitabilityStudyCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalIsConfidentialFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalTotalCarCountFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestedTotalCarCountFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalIceCarCountFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalBevFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalPhevFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalGrossProfitPerCarFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalGrossProfitRatioFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalGrossProfitGapFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalExchangeRateFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalSalesTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalFinancingTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalAdditionalF2mMarginFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalBuybackTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalAverageMonthlyHoldingCostFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalEnvisagedReturnFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalMaximalMileageFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalMinimalRetentionInMonthsFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalIsPaymentTermsFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalPaymentTermLeadTimeTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalPaymentTermLeadTimeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalPaymentTermLeadTimeTypeNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for  financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalPaymentTermLeadTimeInDaysFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval document modification
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @param aFinancialApprovalDocumentId Identifier of the financial approval document
	 * @param aDocumentId Identifier of the document
	 * @return permission level for financial approval document modification
	 */
	BCnPermissionLevel resolveFinancialApprovalDocumentModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			BCcDataId aFinancialApprovalDocumentId,
			BCcDataId aDocumentId);

	/**
	 * Resolves permission level for financial approval document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalDocumentId The identifier of the financial approval document
	 * @return permission level for financial approval document downloading
	 */
	BCnPermissionLevel resolveFinancialApprovalDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalDocumentId);

	/**
	 * Resolves permission level for financial approval field
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return permission level for financial approval field
	 */
	BCnPermissionLevel resolveFinancialApprovalPropertiesFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves the security condition for the financial approval entity
	 *
	 * @param aSessionUser Session user
	 * @param aIsProtocolManagementSupported indicates whether protocol management is supported
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the financial approval entity
	 */
	BCiFinancialApprovalSecurityCondition resolveFinancialApprovalSecurityCondition(
			BCiSessionUser aSessionUser,
			Boolean aIsProtocolManagementSupported,
			boolean aWriteableAccess);

	/**
	 * Financial approval field security condition
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return financial approval field security condition
	 */
	BCiFinancialApprovalFieldSecurityCondition resolveFinancialApprovalFieldSecurityCondition(
			BCiSessionUser aSessionUser, BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/* Financial approval authorization */

	/**
	 * Resolves permission level for the financial approval authorization list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId the financial approval identification
	 * @return permission level for the financial approval authorization list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for the financial approval authorization list exporting
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId the financial approval identification
	 * @return permission level for the financial approval authorization list export
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for the financial approval authorization modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalAuthorizationId the financial approval authorization identification
	 * @return permission level for the financial approval authorization modification
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalAuthorizationId);

	/**
	 * Resolves permission level for the financial approval authorizations updating
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval authorizations updating
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationsUpdatingPermissionLevel(BCiSessionUser aSessionUser);


	/* Financial approval authorization request */

	/**
	 * Resolves permission level for the financial approval authorization request summary list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval authorization request summary list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRequestSummaryListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval authorization request list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval authorization request list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRequestListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval authorization request viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalAuthorizationId financial approval authorization id
	 * @return permission level for the financial approval authorization request viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRequestViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalAuthorizationId);

	/* Financial Approval Request */

	/**
	 * Resolves permission level for the financial approval request list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId the financial approval identification
	 * @return permission level for the financial approval request list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for the financial approval request list exporting
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId the financial approval identification
	 * @return permission level for the financial approval request list export
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestListExportPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval request viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalRequestId The identifier of the financial approval
	 * @return permission level for financial approval request viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestId);

	/**
	 * Resolves permission level for financial approval request creation
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId the financial approval identification
	 * @return permission level for financial approval request creation
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aFinancialApprovalId);

	/**
	 * Resolves permission level for financial approval request message creation
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalRequestId the financial approval request identification
	 * @return permission level for financial approval request message creation
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestMessageCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestId);

	/**
	 * Resolves permission level for financial approval request message document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalRequestMessageDocumentId The identifier of the financial approval message document
	 * @return permission level for financial approval request message document downloading
	 */
	BCnPermissionLevel resolveFinancialApprovalRequestMessageDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalRequestMessageDocumentId);

	/**
	 * Resolves permission level for financial approval pending authorizations notifications
	 *
	 * @param aSessionUser Session user
	 * @return permission level for financial approval pending authorizations notifications
	 */
	BCnPermissionLevel resolveFinancialApprovalPendingAuthorizationsNotificationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves security condition for financial approval request list
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalId financial approval id
	 * @param aWriteableAccess is writable access?
	 * @return data parameters for financial approval requests list
	 */
	BCiFinancialApprovalRequestSecurityCondition resolveFinancialApprovalRequestSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalId,
			boolean aWriteableAccess);

	/* Financial Approval Type */

	/**
	 * Resolves permission level for the financial approval type list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval type list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval type list exporting
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval type list export
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeListExportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for financial approval type viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeId The identifier of the financial approval type
	 * @return permission level for financial approval type viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Resolves permission level for international financial approval type creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for international financial approval type creation
	 */
	BCnPermissionLevel resolveFinancialApprovalInternationalTypeCreationPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for national financial approval type creation
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeId The identifier of the financial approval type
	 * @return permission level for national financial approval type creation
	 */
	BCnPermissionLevel resolveFinancialApprovalNationalTypeCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Resolves permission level for financial approval type modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeId The identifier of the financial approval type
	 * @return permission level for financial approval type modification
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Resolves permission level for financial approval type deletion
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeId The identifier of the financial approval type
	 * @return permission level for financial approval type deletion
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Resolves permission level for financial approval type market field
	 *
	 * @param aSessionUser the session user
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @return permission level for financial approval type market field
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeMarketFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Resolves permission level for financial approval type mandant field
	 *
	 * @param aSessionUser the session user
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @return permission level for financial approval type mandant field
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeMandantFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Resolves permission level for financial approval type field
	 *
	 * @param aSessionUser the session user
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @return permission level for  financial approval type field
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Resolves permission level for financial approval type field
	 *
	 * @param aSessionUser the session user
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @return permission level for  financial approval type field
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeCarUtilizationFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/**
	 * Resolves permission level for financial approval type field
	 *
	 * @param aSessionUser the session user
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @return permission level for  financial approval type field
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId);

	/* Financial approval type authorization */

	/**
	 * Resolves permission level for the financial approval type authorization list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @param aAuthorizationLevel authorization level
	 * @return permission level for the financial approval type authorization list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel);

	/**
	 * Resolves permission level for the financial approval type authorization list export
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @param aAuthorizationLevel authorization level
	 * @return permission level for the financial approval type authorization list export
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel);

	/**
	 * Resolves permission level for financial approval type authorization viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeAuthorizationId The identifier of the financial approval type authorization
	 * @return permission level for financial approval type authorization viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId);

	/**
	 * Resolves permission level for financial approval creation
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @param aAuthorizationLevel authorization level
	 * @return permission level for financial approval creation
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel);

	/**
	 * Resolves permission level for financial approval type authorization modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeAuthorizationId The identifier of the financial approval type authorization
	 * @return permission level for financial approval type authorization modification
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId);

	/**
	 * Resolves permission level for financial approval type authorization "mandatory" field
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeAuthorizationId The identifier of the financial approval type authorization
	 * @return permission level for financial approval type authorization "mandatory" field
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationMandatoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId);

	/**
	 * Resolves permission level for financial approval type authorization deletion
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeAuthorizationId The identifier of the financial approval type authorization
	 * @return permission level for financial approval type authorization deletion
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId);

	/**
	 * Resolves the security condition for the financial approval type entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the financial approval type entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalTypeSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Financial approval type authorization user */

	/**
	 * Resolves permission level for the financial approval type authorization user list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeAuthorizationId Identifier of the financial approval type authorization
	 * @return permission level for the financial approval type authorization user list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationUserListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId);

	/**
	 * Resolves permission level for the financial approval type authorization user list export
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalTypeAuthorizationId Identifier of the financial approval type authorization
	 * @return permission level for the financial approval type authorization user list export
	 */
	BCnPermissionLevel resolveFinancialApprovalTypeAuthorizationUserListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalTypeAuthorizationId);

	/**
	 * Resolves the security condition for the financial approval type authorization user entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the financial approval type authorization user entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalTypeAuthorizationUserSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess);

	/* Financial approval authorization rule */

	/**
	 * Resolves permission level for the financial approval authorization rule list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval authorization rule list viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleListViewingPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the financial approval authorization rule list export
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the financial approval authorization rule list export
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleListExportPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for financial approval authorization rule viewing
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalAuthorizationRuleId The identifier of the financial approval authorization rule
	 * @return permission level for financial approval authorization rule viewing
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalAuthorizationRuleId);

	/**
	 * Resolves permission level for financial approval authorization rule creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for financial approval authorization rule creation
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleCreationPermissionLevel(
			BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for financial approval authorization rule modification
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalAuthorizationRuleId The identifier of the financial approval authorization rule
	 * @return permission level for financial approval authorization rule modification
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalAuthorizationRuleId);

	/**
	 * Resolves permission level for financial approval authorization rule deletion
	 *
	 * @param aSessionUser Session user
	 * @param aFinancialApprovalAuthorizationRuleId The identifier of the financial approval authorization rule
	 * @return permission level for financial approval authorization rule deletion
	 */
	BCnPermissionLevel resolveFinancialApprovalAuthorizationRuleDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aFinancialApprovalAuthorizationRuleId);

	/**
	 * Resolves the security condition for the financial approval authorization rule entity
	 *
	 * @param aSessionUser Session user
	 * @param aAuthorizationRuleAccess Indicates the access to the single/multiple authorization rule record(s)
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the financial approval authorization rule entity
	 */
	BCiGeneralMarketMandantSecurityCondition resolveFinancialApprovalAuthorizationRuleSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aAuthorizationRuleAccess,
			boolean aWriteableAccess);
}
