package com.bcpraha.prj.psafs.bl.facade.protocol;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiChangedProtocolBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiNewProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiChangedProtocolDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiChangedProtocolLeaserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolFacade}
 * </p>
 * <p>
 * Description: Protocol facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2020 4:43 PM
 */
@Validated
public interface BCiProtocolFacade {

	/**
	 * Get list of currently filtered protocols and their total count.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter protocol data filter
	 * @return view for protocol data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBrowseViewOTO getProtocolBrowseView(BCcDataId aCustomerId, @NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get protocol browse total count.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter data filter
	 * @return total count
	 */
	@NotNull
	Long getProtocolBrowseTotalCount(BCcDataId aCustomerId, @NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to a given view type.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @param aCustomerCareUserRole customer care user role
	 * @param aProtocolState protocol state
	 * @param aResponsibleUserGroup responsible user group
	 * @param aOwnerUserId owner user name
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolGridConfiguration(
			BCcDataId aCustomerId,
			@NotNull BCnProtocolGridViewType aViewType,
			@Valid @ValidTO @NotNull BCiGridConfigurationOTO aGridConfigurationOTO,
			BCnCustomerCareUserRole aCustomerCareUserRole,
			BCnProtocolState aProtocolState,
			BCnProtocolResponsibleUserGroup aResponsibleUserGroup,
			BCcDataId aOwnerUserId);

	/**
	 * Creates the asynchronous process for exporting protocol data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolBrowseExportAsyncProcess(BCcDataId aCustomerId, @NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aCustomerCareUserRole customer care user role
	 * @param aOwnerUserId owner user id
	 * @param aUseDefault use default
	 * @return protocol  overview OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolOverviewOTO getProtocolOverview(
			BCnCustomerCareUserRole aCustomerCareUserRole,
			BCcDataId aOwnerUserId,
			boolean aUseDefault);

	/**
	 * Finds users for the protocol  overview portlet according to search pattern. At least three
	 * characters has to be entered. The method tries to find the user according to the first name or
	 * last name
	 *
	 * @param aCustomerCareUserRole customer care user role
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findProtocolOverviewUsers(
			@NotNull BCnCustomerCareUserRole aCustomerCareUserRole,
			String aSearchPattern);

	/**
	 * Gets the protocol detail data
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aProtocolRequestId the identifier of the protocol request (optional).
	 * 		The protocol request will be shown in the protocol detail regardless it is still in process or not
	 * @return the protocol detail data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolDetailOTO getProtocolDetail(@NotNull BCcDataId aProtocolId, BCcDataId aProtocolRequestId);

	/**
	 * Gets the protocol detail data for the new protocol
	 *
	 * @param aCustomerId the identifier of the customer
	 * @return the protocol detail data
	 */
	@NotNull
	@ValidTO
	BCiProtocolDetailOTO getProtocolDetailForNew(@NotNull BCcDataId aCustomerId);

	/**
	 * Creates new protocol
	 *
	 * @param aNewProtocolITO the input data for new protocol
	 * @return the result data - e.g. the identifier of the new protocol and information about next step
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCreationResultOTO createProtocol(@NotNull @Valid @ValidTO BCiNewProtocolITO aNewProtocolITO);

	/**
	 * Deletes protocol
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteProtocol(@NotNull BCcDataId aProtocolId, @NotNull Long aChangeTimestamp);

	/**
	 * Schedules external system protocol export.
	 *
	 * @param aProtocolId Identifier of the protocol
	 */
	void scheduleExternalSystemProtocolDataExport(@NotNull BCcDataId aProtocolId);

	/**
	 * Gets the protocol base data
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @return the protocol base data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolBaseDataOTO getProtocolBaseData(@NotNull BCcDataId aProtocolId);

	/**
	 * Gets the protocol base data for the new protocol
	 *
	 * @param aCustomerId the identifier of the customer
	 * @return the protocol base data
	 */
	@NotNull
	@ValidTO
	BCiProtocolBaseDataOTO getProtocolBaseDataForNew(@NotNull BCcDataId aCustomerId);

	/**
	 * Modifies existing protocol (base data)
	 *
	 * @param aChangedProtocolBaseDataITO the input data for changed protocol
	 * @param aSkippedProtocolBusinessRuleValidationList skipped validations
	 * @return the protocol modification result data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolModificationResultOTO modifyProtocolBaseData(
			@NotNull @Valid @ValidTO BCiChangedProtocolBaseDataITO aChangedProtocolBaseDataITO,
			List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList);

	/**
	 * Validates the protocol attributes
	 *
	 * @param aCustomerId The identifier of the customer
	 * @param aMandantId The identifier of the mandant
	 * @param aProtocolId The identifier of the protocol (<code>null</code> if the
	 * 		new protocol is being created)
	 * @param aProtocolBaseConditionId The identifier of the base condition (might be null)
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aPromoCodeList the list of promo code identifiers
	 * @param aProtocolState The current protocol state
	 * @param aProtocolOwnerAreaId protocol owner id
	 * @param aProtocolFinancingType protocol financing type
	 * @param aIsConfidential is confidential
	 * @param aTcoCode tco code
	 * @param aCashCcbCode ccb code
	 * @param aLeaserCcbCode ccb code
	 * @param aChangeTimestamp the change timestamp
	 * @return The result of the validation
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolValidationResultOTO validateProtocolAttributes(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolBaseConditionId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull BCcDataId aProtocolTypeId,
			@NotNull List<BCcDataId> aPromoCodeList,
			BCnProtocolState aProtocolState,
			BCcDataId aProtocolOwnerAreaId,
			BCnProtocolFinancingType aProtocolFinancingType,
			boolean aIsConfidential,
			String aTcoCode,
			String aCashCcbCode,
			String aLeaserCcbCode,
			Long aChangeTimestamp);

	/**
	 * Gets data for protocol state modification
	 *
	 * @param aProtocolId protocol id
	 * @return modification data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolStateModificationDataOTO getProtocolStateModificationData(@NotNull BCcDataId aProtocolId);

	/**
	 * Modifies protocol state
	 *
	 * @param aProtocolStateModificationDataITO modification data
	 * @param aSkippedProtocolBusinessRuleValidationList skipped validations
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolStateModificationResultOTO modifyProtocolState(
			@NotNull @Valid @ValidTO BCiProtocolStateModificationDataITO aProtocolStateModificationDataITO,
			List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList);

	/**
	 * Gets protocol dealer access data
	 *
	 * @param aProtocolId Identifier of the protocol
	 * @return protocol dealer access data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolDealerAccessDataOTO getProtocolDealerAccessData(@NotNull BCcDataId aProtocolId);

	/**
	 * Modify protocol dealer access data.
	 *
	 * @param aChangedProtocolDealerAccessDataITO data to be modified
	 * @param aForceUpdate force update
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO modifyProtocolDealerAccessData(
			@NotNull @Valid @ValidTO BCiChangedProtocolDealerAccessDataITO aChangedProtocolDealerAccessDataITO,
			boolean aForceUpdate);

	/**
	 * Gets the protocol dealer access item for new dealer access
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aDealerId the identifier of the dealer
	 * @return the protocol dealer access item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolDealerAccessItemOTO getProtocolDealerAccessItemForNewDealerAccess(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aDealerId);

	/**
	 * Gets the protocol dealer access item for modified dealer access
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aDealerId the identifier of the dealer
	 * @param aValidSince valid since
	 * @param aValidUntil the new "valid until"
	 * @return the protocol dealer access item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolDealerAccessItemOTO getProtocolDealerAccessItemForModifiedDealerAccess(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aDealerId,
			Date aValidSince,
			Date aValidUntil);

	/**
	 * Gets the protocol dealer access item for deactivated dealer access
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aDealerId the identifier of the dealer access
	 * @return the protocol dealer access item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolDealerAccessItemOTO getProtocolDealerAccessItemForDeactivatedDealerAccess(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aDealerId);

	/**
	 * Finds dealers for the protocol dealer access according to search pattern.
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aSearchPattern Search pattern
	 * @param aExcludedDealerIdList excluded dealer id list
	 * @return dealers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findDealers(
			@NotNull BCcDataId aProtocolId,
			String aSearchPattern,
			List<BCcDataId> aExcludedDealerIdList);

	/**
	 * Gets protocol leaser data
	 *
	 * @param aProtocolId Identifier of the protocol
	 * @return protocol leaser data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolLeaserDataOTO getProtocolLeaserData(@NotNull BCcDataId aProtocolId);

	/**
	 * Modify protocol leaser data.
	 *
	 * @param aChangedProtocolLeaserDataITO data to be modified
	 * @param aForceUpdate force update
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO modifyProtocolLeaserData(
			@NotNull @Valid @ValidTO BCiChangedProtocolLeaserDataITO aChangedProtocolLeaserDataITO,
			boolean aForceUpdate);

	/**
	 * Gets the protocol leaser item for new leaser
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aLeaserId the identifier of the leaser
	 * @return the protocol leaser item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolLeaserItemOTO getProtocolLeaserItemForNewLeaser(@NotNull BCcDataId aProtocolId, @NotNull BCcDataId aLeaserId);

	/**
	 * Gets the protocol leaser item for modified leaser
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aLeaserId the identifier of the leaser
	 * @param aValidSince valid since
	 * @param aValidUntil the new "valid until"
	 * @return the protocol leaser item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolLeaserItemOTO getProtocolLeaserItemForModifiedLeaser(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aLeaserId,
			Date aValidSince,
			Date aValidUntil);

	/**
	 * Gets the protocol leaser item for deactivated leaser
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aLeaserId the identifier of the leaser
	 * @return the protocol leaser item
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolLeaserItemOTO getProtocolLeaserItemForDeactivatedLeaser(@NotNull BCcDataId aProtocolId, @NotNull BCcDataId aLeaserId);

	/**
	 * Finds leasers for the protocol leaser according to search pattern.
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @return List of found leasers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerKeyValueOTO> findLeasers(
			@NotNull BCcDataId aProtocolId,
			String aSearchPattern,
			List<BCcDataId> aExcludedCustomerIdList);

	/**
	 * Get list of currently filtered protocol histories and their total count.
	 *
	 * @param aProtocolId protocol identifier
	 * @param aDataFilter protocol data filter
	 * @return view for protocol history data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolHistoryBrowseViewOTO getProtocolHistoryBrowseView(
			@NotNull BCcDataId aProtocolId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aProtocolId protocol identifier
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolHistoryGridConfiguration(
			@NotNull BCcDataId aProtocolId,
			@NotNull BCnProtocolHistoryGridViewType aViewType,
			@Valid @ValidTO @NotNull BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Creates the asynchronous process for exporting protocol history data
	 *
	 * @param aProtocolId protocol identifier
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolHistoryBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets the configuration data for the protocol overlapping fix
	 *
	 * @return the configuration data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolOverlappingFixConfigurationOTO getProtocolOverlappingFixConfiguration();

	/**
	 * Fixes the overlapping protocols and returns the Excel file with results
	 *
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aCustomerId customer id
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getFixOverlappingProtocolsPreviewAsyncProcess(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aCustomerId);

	/**
	 * Fixes the overlapping protocols and returns the Excel file with results
	 *
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aCustomerId customer id
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getFixOverlappingProtocolsAsyncProcess(
			@NotNull BCcDataId aMarketId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aCustomerId);

	/**
	 * Gets protocol car model overlapping report
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aDataFilter protocol data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolCarModelOverlappingReportAsyncProcess(BCcDataId aCustomerId, @NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 *
	 */
	void fixInvalidProtocolCarModels();

	/**
	 * @param aDocumentId the document id
	 * @return process ID
	 */
	@NotNull
	String getBulkScheduleExternalSystemProtocolDataExportAsyncProcess(@NotNull BCcDataId aDocumentId);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantList(@NotNull BCcDataId aCustomerId);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aMandantId Identifier of the mandant
	 * @param aProtocolId Identifier of the protocol
	 * @param aSearchPattern search pattern
	 * @return available protocol owner area list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAreaAssigmentOTO> getAvailableProtocolOwnerAreaList(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aProtocolId,
			String aSearchPattern);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aMandantId Identifier of the mandant
	 * @param aProtocolId Identifier of the protocol (NULL - in case of creation)
	 * @param aProtocolValidSince protocol valid since
	 * @return available protocol type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolTypeKeyValueOTO> getAvailableProtocolTypeList(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aProtocolId,
			@NotNull Date aProtocolValidSince);

	/**
	 * @param aProtocolId protocol id
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aProtocolValidSince protocol valid since
	 * @param aDefaultProtocolPromoCodeIdList the list of the default protocol promo codes
	 * @param aDefaultOnly Indicates whether only default or alternative promo codes are offered (NULL = all)
	 * @return available promo code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolPromoCodeOTO> getAvailablePromoCodeList(
			BCcDataId aProtocolId,
			@NotNull BCcDataId aProtocolTypeId,
			@NotNull Date aProtocolValidSince,
			List<BCcDataId> aDefaultProtocolPromoCodeIdList,
			boolean aDefaultOnly);

	/**
	 * Gets list of available protocol states
	 *
	 * @param aCustomerId The identifier of the customer
	 * @param aMandantId The identifier of the mandant
	 * @param aProtocolId The identifier of the protocol or <code>null</code> if the
	 * 		protocol still doesn't exist
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aPromoCodeList The list of promo code identifiers
	 * @return list of available protocol states
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolStateOTO> getAvailableProtocolStateList(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aProtocolId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull List<BCcDataId> aPromoCodeList);

	/**
	 * Gets list of available protocol states
	 *
	 * @param aProtocolId protocol id
	 * @return list of available protocol states
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolStateOTO> getAvailableProtocolStateList(@NotNull BCcDataId aProtocolId);

	/**
	 * @param aCustomerId The identifier of the customer
	 * @param aMandantId The identifier of the mandant
	 * @param aProtocolId The identifier of the protocol or <code>null</code> if the
	 * 		protocol still doesn't exist
	 * @return protocol financing type list
	 */
	@NotNull
	List<BCnProtocolFinancingType> getAvailableProtocolFinancingTypeList(
			@NotNull BCcDataId aCustomerId,
			@NotNull BCcDataId aMandantId,
			BCcDataId aProtocolId);

	/**
	 * @param aProtocolId protocol id
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aProtocolValidSince protocol valid since
	 * @return available tco codes
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableTcoCodeList(
			BCcDataId aProtocolId,
			@NotNull BCcDataId aProtocolTypeId,
			@NotNull Date aProtocolValidSince);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aProtocolValidSince protocol valid since
	 * @return available ccb codes
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableCashCcbCodeList(
			@NotNull BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			@NotNull BCcDataId aProtocolTypeId,
			@NotNull Date aProtocolValidSince);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aProtocolValidSince protocol valid since
	 * @return available ccb codes
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableLeaserCcbCodeList(
			@NotNull BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			@NotNull BCcDataId aProtocolTypeId,
			@NotNull Date aProtocolValidSince);

	/**
	 * Gets list of the available protocol benefits
	 *
	 * @param aCustomerId The identifier of the customer
	 * @param aProtocolId The identifier of the protocol or <code>null</code> if the
	 * 		protocol still doesn't exist
	 * @return list of available protocol benefits
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolBenefitOTO> getAvailableProtocolBenefitList(
			@NotNull BCcDataId aCustomerId,
			BCcDataId aProtocolId);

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
	List<BCnMandant> getAvailableFilterMandantList();

	/**
	 * @return owner area type list
	 */
	@NotNull
	List<BCnOwnerAreaType> getAvailableFilterOwnerAreaTypeList();

	/**
	 * @param aSearchPattern Search pattern
	 * @return available protocol type name list for filter
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableFilterProtocolTypeNameList(String aSearchPattern);

	/**
	 * Gets the list of available protocol states for filter
	 *
	 * @return the list of available protocol states
	 */
	@NotNull
	List<BCnProtocolState> getAvailableFilterProtocolStateList();

	/**
	 * @return available customer payment term lead type name list for filter
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterPaymentTermLeadTimeTypeNameList();

}
