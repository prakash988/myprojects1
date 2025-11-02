package com.bcpraha.prj.psafs.bl.facade.protocol;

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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelOptionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelVersionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDefinitionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelStateSwitchingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestResponsibilityOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestScoringAdoptionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnOwnerAssignmentFilterType;

/**
 * <p>
 * Title: {@link BCiProtocolRequestFacade}
 * </p>
 * <p>
 * Description: Protocol request facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11 /20/2020 9:38 AM
 */
@Validated
public interface BCiProtocolRequestFacade {

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aResponsibleUserId responsible user id
	 * @param aDataFilter protocol request data filter
	 * @return view for protocol data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestBrowseViewOTO getProtocolRequestBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aResponsibleUserId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aViewType view type
	 * @param aGridConfigurationOTO grid configuration to be modified
	 * @param aCustomerCareUserRole customer care user role
	 * @param aProtocolRequestState state
	 * @param aOwnerAssignmentFilterType filter type
	 * @param aOwnerUserId owner user name
	 * @param aOwnerAreaId owner area id
	 * @param aProtocolIdFilter the identifier of the protocol for setup of the filter criterion
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolRequestGridConfiguration(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			@NotNull BCnProtocolRequestGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO,
			@Deprecated BCnCustomerCareUserRole aCustomerCareUserRole,
			BCnProtocolRequestState aProtocolRequestState,
			BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			BCcDataId aOwnerUserId,
			BCcDataId aOwnerAreaId,
			BCcDataId aProtocolIdFilter);

	/**
	 * Creates the asynchronous process for exporting protocol request data
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aResponsibleUserId Identifier of the responsible user
	 * @param aFilter data filter
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolRequestBrowseExportAsyncProcess(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aResponsibleUserId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aOwnerAssignmentFilterITO filter ITO
	 * @param aUseDefault use default
	 * @return protocol request overview OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestOverviewOTO getProtocolRequestOverview(
			@NotNull @Valid @ValidTO BCiOwnerAssignmentFilterITO aOwnerAssignmentFilterITO,
			boolean aUseDefault);

	/**
	 * @return filter list
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiOwnerAssignmentFilterOTO> getAvailableProtocolRequestOverviewFilterList();

	/**
	 * Finds users for the protocol request overview portlet according to search pattern. At least three
	 * characters has to be entered. The method tries to find the user according to the first name or
	 * last name
	 *
	 * @param aOwnerAssignmentFilterType the customer care user role
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findProtocolRequestOverviewUsers(
			@NotNull BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			String aSearchPattern);

	/**
	 * Finds owner areas for given filter type
	 *
	 * @param aOwnerAssignmentFilterType the customer care user role
	 * @param aSearchPattern search pattern
	 * @return list of areas
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> findProtocolRequestOverviewOwnerAreas(
			@NotNull BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			String aSearchPattern);

	/**
	 * @param aResponsibleUserId responsible user id
	 * @return protocol requestResponsibility overview OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestResponsibilityOverviewOTO getProtocolRequestResponsibilityOverview(BCcDataId aResponsibleUserId);

	/**
	 * Finds users for the protocol requestResponsibility overview portlet according to search pattern. At least three
	 * characters has to be entered. The method tries to find the user according to the first name or
	 * last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findProtocolRequestResponsibilityOverviewUsers(String aSearchPattern);

	/**
	 * Creates the protocol request for given protocol
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aValidSince if null currentDate+1 is used as default
	 * @return creation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCreationResultOTO createProtocolRequest(@NotNull BCcDataId aProtocolId, Date aValidSince);

	/**
	 * Creates the protocol request for cancellation
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @return protocol request creation result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCreationResultOTO createProtocolCancellationRequest(@NotNull BCcDataId aProtocolId);

	/**
	 * Deletes the protocol request
	 *
	 * @param aProtocolRequestId protocol request id
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteProtocolRequest(@NotNull BCcDataId aProtocolRequestId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets the protocol request data
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @return the protocol request data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestDataOTO getProtocolRequestData(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Initialize the protocol request
	 *
	 * @param aProtocolRequestId the identifier of the protocol  request
	 */
	void initializeProtocolRequest(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Gets the protocol request detail
	 *
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @return the protocol request detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestDetailOTO getProtocolRequestDetail(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Modifies the protocol request "valid since"
	 *
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aOpportunityId opportunity
	 * @param aValidSince the new valid since
	 * @param aChangeTimestamp the change timestamp
	 * @param aForceUpdate Indicates whether the change can be performed without showing any warning
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO modifyProtocolRequestValidSince(
			@NotNull BCcDataId aProtocolRequestId,
			BCcDataId aOpportunityId,
			@NotNull Date aValidSince,
			@NotNull Long aChangeTimestamp,
			boolean aForceUpdate);

	/**
	 * Modifies the protocol request state
	 *
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aProtocolRequestState the new protocol request state
	 * @param aResponsibleUserGroup responsible user group
	 * @param aComment the comment
	 * @param aOpportunityId the opportunity id
	 * @param aChangeTimestamp the change timestamp
	 * @param aSkippedValidationList skipped validations
	 * @return the modification result
	 */
	@ValidTO
	@NotNull
	@Valid
	BCiProtocolRequestStateModificationResultOTO modifyProtocolRequestState(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull BCnProtocolRequestState aProtocolRequestState,
			BCnProtocolRequestResponsibleUserGroup aResponsibleUserGroup,
			String aComment,
			BCcDataId aOpportunityId,
			@NotNull Long aChangeTimestamp,
			List<String> aSkippedValidationList);

	/**
	 * Modifies the responsible user for the protocol request
	 *
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aResponsibleUserGroup the identifier of the responsible user group
	 * @param aChangeTimestamp the change timestamp
	 */
	void modifyProtocolRequestResponsibleUserGroup(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull BCnProtocolRequestResponsibleUserGroup aResponsibleUserGroup,
			@NotNull Long aChangeTimestamp);

	/**
	 * Modifies financing type
	 *
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aProtocolFinancingType financing type
	 * @param aChangeTimestamp the change timestamp
	 */
	void modifyProtocolRequestFinancingType(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull BCnProtocolFinancingType aProtocolFinancingType,
			@NotNull Long aChangeTimestamp);

	/**
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @return protocol financing type list
	 */
	@NotNull
	List<BCnProtocolFinancingType> getAvailableProtocolFinancingTypeList(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Gets protocol request assignment.
	 *
	 * @param aProtocolRequestId the protocol request id
	 * @return the protocol request assignment
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestAssignmentOTO getProtocolRequestAssignment(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Modify protocol request assignment
	 *
	 * @param aProtocolRequestAssignmentITO the protocol request assignment
	 * @return the protocol request assignment modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestAssignmentModificationResultOTO modifyProtocolRequestAssignment(@NotNull @Valid @ValidTO BCiProtocolRequestAssignmentITO aProtocolRequestAssignmentITO);

	/**
	 * @param aProtocolRequestId protocol request id
	 * @return available protocol type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolTypeKeyValueOTO> getAvailableProtocolTypeList(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolTypeId protocol type id
	 * @return available promo code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull BCcDataId aProtocolTypeId);

	/**
	 * Adapts actual scoring from protocol request
	 *
	 * @param aProtocolRequestId protocol request id
	 * @return protocol request scoring adaption result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestScoringAdoptionResultOTO adoptProtocolRequestSolicitationScoring(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Modifies the responsible user for the protocol request
	 *
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aCarPoolTotalCount car pool total count
	 * @param aChangeTimestamp the change timestamp
	 */
	void modifyProtocolRequestSolicitationCarPoolTotalCount(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull Integer aCarPoolTotalCount,
			@NotNull Long aChangeTimestamp);

	/**
	 * Gets protocol request protocol data
	 *
	 * @param aProtocolRequestId protocol request id
	 * @return protocol request protocol data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestProtocolDataOTO getProtocolRequestProtocolData(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Modifies protocol request protocol data
	 *
	 * @param aProtocolRequestProtocolITO data
	 */
	void modifyProtocolRequestProtocolData(@NotNull @Valid @ValidTO BCiProtocolRequestProtocolITO aProtocolRequestProtocolITO);

	/**
	 * Gets list of the available promo codes
	 *
	 * @param aProtocolRequestId protocol request id
	 * @return promo code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolPromoCodeOTO> getAvailablePromoCodeList(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Gets list of the available protocol benefits
	 *
	 * @param aProtocolRequestId protocol request id
	 * @return list of available protocol benefits
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolBenefitOTO> getAvailableProtocolBenefitList(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Get list of currently filtered protocol request car model and total count of available protocol request car models.
	 *
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aDataFilter protocol request car model data filter
	 * @return view for protocol request model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelBrowseViewOTO getProtocolRequestCarModelBrowseView(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol request car model grid configuration according to given view type.
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aViewType protocol request car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolRequestCarModelGridConfiguration(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull BCnProtocolRequestCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolRequestCarModelBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO bulkApproveProtocolRequestCarModel(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO bulkRejectProtocolRequestCarModel(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Gets the protocol request car model detail (for modification)
	 *
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @param aProtocolRequestCarModelITO (optional) Data for intermediate changes
	 * @return the protocol request car model detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelDetailOTO getProtocolRequestCarModelDetail(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@Valid @ValidTO BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO);

	/**
	 * Modifies the protocol request car model data (car count, discount, validity period, ...)
	 *
	 * @param aProtocolRequestCarModelITO the data for the modified protocol request car model
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelModificationResultOTO modifyProtocolRequestCarModelData(@NotNull @Valid @ValidTO BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO);

	/**
	 * @param aProtocolRequestCarModelId protocol request car model
	 * @param aChangeTimestamp change timestamp
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelStateSwitchingResultOTO switchProtocolRequestCarModelState(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull Long aChangeTimestamp);

	/**
	 * @param aProtocolRequestCarModelId protocol request car model
	 * @param aChangeTimestamp change timestamp
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelModificationResultOTO resetProtocolRequestCarModel(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Gets car model detail for the car model in the context of the protocol request
	 *
	 * @param aProtocolRequestCarModelId Identifier of the protocol request car model
	 * @return car model detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetail(@NotNull BCcDataId aProtocolRequestCarModelId);

	/**
	 * Gets car model detail for creation of a new car model in the context of the protocol request
	 *
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @return car model detail for new car model
	 */
	@NotNull
	@ValidTO
	BCiCarModelDetailOTO getCarModelDetailForNew(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Creates new car model
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aCarModelITO the data for the new car model
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelModificationResultOTO createCarModel(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull @Valid @ValidTO BCiCarModelITO aCarModelITO);

	/**
	 * Replaces car model
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aChangeTimestamp change time stamp
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelModificationResultOTO replaceCarModel(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Modifies car model
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aChangeTimestamp change time stamp
	 * @param aCarModelITO the data for the new car model
	 * @param aCarModelChangeTimestamp car model change timestamp
	 * @param aDataFilter data filter
	 * @param aForceUpdate force update
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelDefinitionModificationResultOTO modifyCarModel(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			Long aChangeTimestamp,
			@NotNull @Valid @ValidTO BCiCarModelITO aCarModelITO,
			Long aCarModelChangeTimestamp,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter,
			boolean aForceUpdate);

	/**
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @return the modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelModificationResultOTO addCarModel(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull BCcDataId aProtocolBaseConditionCarModelId);

	/**
	 * @param aProtocolRequestId protocol request id
	 * @param aOnlyOpenCarModels only open car models flag
	 * @param aOnlySignificantCarModels only significant car models flag
	 * @param aSearchPattern search pattern
	 * @return list of the available car models
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolBaseConditionCarModelOTO> getAvailableCarModelList(
			@NotNull BCcDataId aProtocolRequestId,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			String aSearchPattern);

	/**
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolBaseConditionCarModelIdList car model id list
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO addCarModelList(
			@NotNull BCcDataId aProtocolRequestId,
			@NotNull @NotNull List<BCcDataId> aProtocolBaseConditionCarModelIdList);

	/**
	 * @param aProtocolRequestId protocol request id
	 * @return available detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiAvailableProtocolBaseConditionCarModelDetailOTO getAvailableCarModelDetail(@NotNull BCcDataId aProtocolRequestId);

	/* Car model option assignment */

	/**
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return protocol car model option assignment detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentDetailOTO getProtocolRequestCarModelOptionAssignmentDetail(@NotNull BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentBrowseViewOTO getProtocolRequestCarModelOptionBrowseView(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol car model option assignment grid configuration according to given view type.
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aViewType protocol car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolRequestCarModelOptionGridConfiguration(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCnProtocolRequestCarModelOptionAssignmentGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolRequestCarModelOptionBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @param aTransactionId the identifier of the transaction
	 * @param aIsSelected is selected
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolRequestCarModelOptionSelection(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aCarModelOptionId,
			@NotNull BCcDataId aTransactionId,
			boolean aIsSelected,
			Long aChangeTimestamp);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @param aTransactionId the identifier of the transaction
	 * @param aDiscount changed data
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolRequestCarModelOptionDiscount(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aCarModelOptionId,
			@NotNull BCcDataId aTransactionId,
			BigDecimal aDiscount,
			Long aChangeTimestamp);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @param aTransactionId the identifier of the transaction
	 * @param aDiscountAmount changed data
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelOptionAssignmentModificationResultOTO modifyProtocolRequestCarModelOptionDiscountAmount(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aCarModelOptionId,
			@NotNull BCcDataId aTransactionId,
			BigDecimal aDiscountAmount,
			Long aChangeTimestamp);

	/**
	 * Commits car model option assignment transaction
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelModificationResultOTO commitProtocolRequestCarModelOptionAssignmentTransaction(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aTransactionId,
			Long aChangeTimestamp);

	/**
	 * Rollbacks car model option assignment transaction
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aTransactionId the identifier of the transaction
	 */
	void rollbackProtocolRequestCarModelOptionAssignmentTransaction(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aTransactionId);

	/* Car model version assignment */

	/**
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return protocol car model version assignment detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionAssignmentDetailOTO getProtocolRequestCarModelVersionAssignmentDetail(@NotNull BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionAssignmentBrowseViewOTO getProtocolRequestCarModelVersionBrowseView(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol car model version assignment grid configuration according to given view type.
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aViewType protocol car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolRequestCarModelVersionGridConfiguration(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCnProtocolRequestCarModelVersionAssignmentGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolRequestCarModelVersionBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol car model
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aTransactionId the identifier of the transaction
	 * @param aIsSelected changed data
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolRequestCarModelVersionSelection(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aCarModelVersionId,
			@NotNull BCcDataId aTransactionId,
			boolean aIsSelected,
			Long aChangeTimestamp);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol car model
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarCount changed data
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarModelVersionAssignmentModificationResultOTO modifyProtocolRequestCarModelVersionCarCount(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aCarModelVersionId,
			@NotNull BCcDataId aTransactionId,
			Integer aCarCount,
			Long aChangeTimestamp);

	/**
	 * Commits car model version assignment transaction
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aChangeTimestamp change timestamp
	 * @param aForceUpdate force update
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO commitProtocolRequestCarModelVersionAssignmentTransaction(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aTransactionId,
			Long aChangeTimestamp,
			boolean aForceUpdate);

	/**
	 * Rollbacks car model version assignment transaction
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aTransactionId the identifier of the transaction
	 */
	void rollbackProtocolRequestCarModelVersionAssignmentTransaction(
			@NotNull BCcDataId aProtocolRequestCarModelId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @return detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProfitabilityStudyCarModelDetailOTO getProfitabilityStudyCarModelDetail(@NotNull BCcDataId aProtocolRequestCarModelId);

	/* Request - other tabs... */

	/**
	 * Gets protocol request profitability study data
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @return protocol request profitability study data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProfitabilityStudyDataOTO getProfitabilityStudyData(@NotNull BCcDataId aProtocolRequestId);

	/**
	 * Gets protocol request solicitation data
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @return protocol request solicitation data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolRequestSolicitationDataOTO getProtocolRequestSolicitationData(@NotNull BCcDataId aProtocolRequestId);

	/* Support methods */

	/**
	 * @param aSearchPattern search pattern
	 * @return List of found responsible users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findResponsibleUsers(String aSearchPattern);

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
	 * @return available customer payment term lead type name list for filter
	 */
	@ValidTO
	@NotNull
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterPaymentTermLeadTimeTypeNameList();

}
