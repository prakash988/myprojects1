package com.bcpraha.prj.psafs.bl.facade.finance;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnAvailableFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiAvailableFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCustomerSelectionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiAvailableFinancialApprovalCarSegmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiChangedFinancialApprovalBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalDocumentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiNewFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalFacade}
 * </p>
 * <p>
 * Description: Financial Approval Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 12:33
 */
@Validated
public interface BCiFinancialApprovalFacade {

	/**
	 * Get list of currently filtered financial approvals and total count of available financial approvals.
	 *
	 * @param aDataFilter financial approval data filter
	 * @return view for financial approval data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalBrowseViewOTO getFinancialApprovalBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval grid configuration according to the given view type.
	 *
	 * @param aViewType financial approval view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @param aProtocolId identifier of the protocol
	 * @param aFinancialApprovalAuthorizationGroupId identifier of the financial approval group
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalGridConfiguration(
			@NotNull BCnFinancialApprovalGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration,
			BCcDataId aProtocolId,
			BCcDataId aFinancialApprovalAuthorizationGroupId);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getFinancialApprovalBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFinancialApprovalAuthorizationGroupId financial approval authorization group id
	 * @param aUseDefault use default
	 * @return financial approval authorization group id
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalOverviewOTO getFinancialApprovalAuthorizationOverview(
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			boolean aUseDefault);

	/**
	 * @param aSearchPattern search pattern
	 * @return financial approval authorization
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findFinancialApprovalAuthorizationGroups(String aSearchPattern);

	/**
	 * Gets financial approval authorization report async process
	 *
	 * @param aDataFilter data filter
	 * @return financial approval authorization report async process
	 */
	@NotNull
	String getFinancialApprovalReportAsyncProcess(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval detail
	 *
	 * @param aFinancialApprovalId the identifier of the financial approval
	 * @return financial approval detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalDetailOTO getFinancialApprovalDetail(@NotNull BCcDataId aFinancialApprovalId);

	/**
	 * Gets financial approval detail for new
	 *
	 * @param aCustomerId the customer identification
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId profitability study identification
	 * @return financial approval detail
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalDetailOTO getFinancialApprovalDetailForNew(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId);

	/**
	 * Creates new financial approval
	 *
	 * @param aNewFinancialApprovalITO the input data
	 * @param aConfirmedMessageCodeList confirmed message code list
	 * @return identifier of the new financial approval
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalCreationResultOTO createFinancialApproval(
			@NotNull @Valid @ValidTO BCiNewFinancialApprovalITO aNewFinancialApprovalITO,
			List<String> aConfirmedMessageCodeList);

	/**
	 * @return financial approval customer selection
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalCustomerSelectionOTO getFinancialApprovalCustomerSelection();

	/**
	 * Finds customers to search pattern.
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found leasers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findCustomers(String aSearchPattern);

	/**
	 * Deletes financial approval
	 *
	 * @param aFinancialApprovalId the identifier of the financial approval
	 * @param aChangeTimestamp change time stamp
	 */
	void deleteFinancialApproval(@NotNull BCcDataId aFinancialApprovalId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets the financial approval base data
	 *
	 * @param aFinancialApprovalId the identifier of the financial approval
	 * @return the financial approval base data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalBaseDataOTO getFinancialApprovalBaseData(@NotNull BCcDataId aFinancialApprovalId);

	/**
	 * Gets financial approval detail for new
	 *
	 * @param aCustomerId the customer identification
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId profitability study identification
	 * @param aSourceFinancialApprovalId source financial approval id
	 * @param aCopySourceFinancialApprovalDocuments copy source financial approval documents
	 * @return financial approval detail
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalBaseDataOTO getFinancialApprovalBaseDataForNew(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aSourceFinancialApprovalId,
			Boolean aCopySourceFinancialApprovalDocuments);

	/**
	 * Gets available financial approval browse view OTO
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId profitability study id
	 * @param aMandantId market mandant id
	 * @param aDataFilter data filter
	 * @return available financial approval browse view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiAvailableFinancialApprovalBrowseViewOTO getAvailableFinancialApprovalBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aMandantId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies available financial approval grid configuration
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid config
	 * @return grid config
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyAvailableFinancialApprovalGridConfiguration(
			@NotNull BCnAvailableFinancialApprovalGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCustomerId id
	 * @param aProtocolId id
	 * @param aProtocolRequestId id
	 * @param aProfitabilityStudyId id
	 * @param aMandantId id
	 * @param aFilter filter
	 * @return async process id
	 */
	@NotNull
	String getAvailableFinancialApprovalBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aMandantId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Modifies financial approval base data
	 *
	 * @param aChangedFinancialApprovalBaseDataITO Changed financial approval data
	 */
	void modifyFinancialApprovalBaseData(
			@NotNull @Valid @ValidTO BCiChangedFinancialApprovalBaseDataITO aChangedFinancialApprovalBaseDataITO);

	/**
	 * Validates attributes
	 *
	 * @param aCustomerId customer
	 * @param aMandantId mandant id
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId profitability study id
	 * @param aFinancialApprovalId financial approval id
	 * @param aTotalCarCount total car count
	 * @param aRequestedTotalCarCount requested total car count
	 * @param aBevPercentage bev percentage
	 * @param aPhevPercentage phev percentage
	 * @param aProtocolFinancingType financing type
	 * @param aAdditionalF2mMargin additional f2m margin
	 * @param aFinancialApprovalBuybackType financial approval buyback type
	 * @param aAverageMonthlyHoldingCost average monthly holding cost
	 * @param aEnvisagedReturnSince envisaged return since
	 * @param aEnvisagedReturnUntil envisaged return until
	 * @param aMaximalMileage maximal millage
	 * @param aMinimalRetentionInMonths minimal retention in months
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalValidationResultOTO validateFinancialApprovalAttributes(
			BCcDataId aCustomerId,
			BCcDataId aMandantId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			Integer aTotalCarCount,
			Integer aRequestedTotalCarCount,
			BigDecimal aBevPercentage,
			BigDecimal aPhevPercentage,
			BCnProtocolFinancingType aProtocolFinancingType,
			BigDecimal aAdditionalF2mMargin,
			BCnFinancialApprovalBuybackType aFinancialApprovalBuybackType,
			BigDecimal aAverageMonthlyHoldingCost,
			Date aEnvisagedReturnSince,
			Date aEnvisagedReturnUntil,
			Integer aMaximalMileage,
			Integer aMinimalRetentionInMonths);

	/**
	 * Get OTO for new document
	 *
	 * @param aDocumentId document id
	 * @param aFinancialApprovalDocumentTypeId financial approval document type id
	 * @return financial approval document OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalDocumentOTO getFinancialApprovalDocumentForNewDocument(
			@NotNull BCcDataId aDocumentId,
			@NotNull BCcDataId aFinancialApprovalDocumentTypeId);

	/**
	 * @param aFinancialApprovalId financial approval id
	 * @param aFinancialApprovalState financial approval state
	 * @param aIsInternational is international
	 * @param aChangeTimeStamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalStateModificationResultOTO modifyFinancialApprovalState(
			@NotNull BCcDataId aFinancialApprovalId,
			@NotNull BCnFinancialApprovalState aFinancialApprovalState,
			Boolean aIsInternational,
			@NotNull Long aChangeTimeStamp);

	/* Financial approval authorization */

	/**
	 * Get list of currently filtered financial approval authorizations and total count of available financial approval authorizations
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aDataFilter financial approval authorization data filter
	 * @return view for financial approval authorization data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalAuthorizationBrowseViewOTO getFinancialApprovalAuthorizationBrowseView(
			@NotNull BCcDataId aFinancialApprovalId, @NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval authorization grid configuration according to the given view type
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aViewType financial approval authorization view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalAuthorizationGridConfiguration(
			@NotNull BCcDataId aFinancialApprovalId,
			@NotNull BCnFinancialApprovalAuthorizationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aFilter data filter
	 * @return process identifier
	 */
	@NotNull
	String getFinancialApprovalAuthorizationBrowseExportAsyncProcess(
			@NotNull BCcDataId aFinancialApprovalId, @NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFinancialApprovalAuthorizationITO ITO
	 */
	void modifyFinancialApprovalAuthorization(@NotNull @Valid @ValidTO BCiFinancialApprovalAuthorizationITO aFinancialApprovalAuthorizationITO);

	/**
	 * Updates financial approval authorizations
	 */
	void updateFinancialApprovalAuthorizations();

	/**
	 * Notifies pending financial approval authorizations
	 */
	void notifyPendingFinancialApprovalAuthorizations();

	/* Financial approval request */

	/**
	 * Get list of currently filtered financial approval requests and total count of available financial approval requests
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aDataFilter financial approval request data filter
	 * @return view for financial approval request data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalRequestBrowseViewOTO getFinancialApprovalRequestBrowseView(
			@NotNull BCcDataId aFinancialApprovalId, @NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify financial approval request grid configuration according to the given view type
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aViewType financial approval request view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyFinancialApprovalRequestGridConfiguration(
			@NotNull BCcDataId aFinancialApprovalId,
			@NotNull BCnFinancialApprovalRequestGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aFilter data filter
	 * @return process identifier
	 */
	@NotNull
	String getFinancialApprovalRequestBrowseExportAsyncProcess(
			@NotNull BCcDataId aFinancialApprovalId, @NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets financial approval request detail
	 *
	 * @param aFinancialApprovalRequestId the identifier of the financial approval request
	 * @return financial approval request detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiFinancialApprovalRequestDetailOTO getFinancialApprovalRequestDetail(@NotNull BCcDataId aFinancialApprovalRequestId);

	/**
	 * Gets financial approval request detail for new
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @return financial approval request detail OTO
	 */
	@NotNull
	@ValidTO
	BCiFinancialApprovalRequestDetailOTO getFinancialApprovalRequestDetailForNew(@NotNull BCcDataId aFinancialApprovalId);

	/**
	 * Creates new financial approval request
	 *
	 * @param aNewFinancialApprovalRequestITO data
	 * @return identifier of the new financial approval request
	 */
	@NotNull
	BCcDataId createFinancialApprovalRequest(@NotNull @Valid @ValidTO BCiNewFinancialApprovalRequestITO aNewFinancialApprovalRequestITO);

	/**
	 * Creates new financial approval request message
	 *
	 * @param aNewFinancialApprovalRequestMessageITO data
	 * @return identifier of the new financial approval request message
	 */
	@NotNull
	BCcDataId createFinancialApprovalRequestMessage(@NotNull @Valid @ValidTO BCiNewFinancialApprovalRequestMessageITO aNewFinancialApprovalRequestMessageITO);

	/* Support */

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return available financial approval state list
	 */
	@NotNull
	List<BCnFinancialApprovalState> getAvailableFinancialApprovalStateList(BCcDataId aFinancialApprovalId);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @param aIsConfidential is confidential
	 * @param aSearchPattern search pattern
	 * @return responsible user list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableResponsibleUserList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId,
			boolean aIsConfidential,
			String aSearchPattern);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId Identifier of the profitability study
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @return available sales type list
	 */
	@NotNull
	List<BCnFinancialApprovalSalesType> getAvailableFinancialApprovalSalesTypeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * @return financial approval document type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getFinancialApprovalDocumentTypeList();

	/**
	 * @return available financial approval request type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalRequestTypeList();

	/**
	 * @param aFinancialApprovalId the financial approval id
	 * @return available financial approval group list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalGroupList(@NotNull BCcDataId aFinancialApprovalId);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId identifier of the profitability study
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @return available protocol financing type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnProtocolFinancingType> getAvailableProtocolFinancingTypeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId identifier of the profitability study
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @return available financial approval customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCustomerCategoryList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId identifier of the profitability study
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @return available financial approval car segment list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFinancialApprovalCarSegmentList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId identifier of the profitability study
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @return available financial approval car segment list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAvailableFinancialApprovalCarSegmentOTO> getAvailableFinancialApprovalCarSegmentList2(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId the protocol identification
	 * @param aProtocolRequestId the protocol request identification
	 * @param aProfitabilityStudyId identifier of the profitability study
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @return available financial approval car segment list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnFinancialApprovalBuybackType> getAvailableFinancialApprovalBuybackTypeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aProfitabilityStudyId,
			BCcDataId aFinancialApprovalId);

	/**
	 * @return available market name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList();

	/**
	 * @return available mandant list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterMandantList();

	/**
	 * @return available financial approval group list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterFinancialApprovalGroupList();
}
