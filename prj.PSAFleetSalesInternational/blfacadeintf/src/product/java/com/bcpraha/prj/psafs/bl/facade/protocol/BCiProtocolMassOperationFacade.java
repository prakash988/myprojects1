package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.common.grid.BCnAvailableProtocolMassModificationProtocolGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCreationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassModificationCarModeDiscountReferenceGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassModificationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassOperationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolModificationDescriptorCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolModificationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolOperationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolCreationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountReferenceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountReferenceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationProcessInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolOperationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassModificationCarModeDiscountReferenceFilterType;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationFacade}
 * </p>
 * <p>
 * Description: Protocol mass operation facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2023 16:19
 */
@Validated
public interface BCiProtocolMassOperationFacade {

	/**
	 * Gets protocol mass operation browse view
	 *
	 * @param aProtocolMassOperationContext protocol mass operation context
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aDataFilter data filter
	 * @return protocol mass operation browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationBrowseViewOTO getProtocolMassOperationBrowseView(
			@NotNull BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies protocol mass operation grid configuration
	 *
	 * @param aProtocolMassOperationContext protocol mass operation context
	 * @param aProtocolBaseConditionId protocol base condition
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration
	 * @return protocol mass operation grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolMassOperationGridConfiguration(
			@NotNull BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId,
			@NotNull BCnProtocolMassOperationGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets protocol mass operation browse export async process
	 *
	 * @param aProtocolMassOperationContext protocol mass operation context
	 * @param aProtocolBaseConditionId protocol base condition
	 * @param aFilter filter
	 * @return protocol mass operation browse export async process
	 */
	@NotNull
	String getProtocolMassOperationBrowseExportAsyncProcess(
			@NotNull BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolBaseConditionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets available market name list for filter
	 *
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
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @return protocol mass modification detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationDetailOTO getProtocolMassOperationDetail(@NotNull BCcDataId aProtocolMassOperationId);

	/**
	 * Modifies protocol mass modification
	 *
	 * @param aProtocolMassOperationITO modification data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationModificationResultOTO modifyProtocolMassOperation(@NotNull @Valid @ValidTO BCiProtocolMassOperationITO aProtocolMassOperationITO);

	/**
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @return protocol mass operation process info
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationProcessInfoOTO getProtocolMassOperationProcessInfo(@NotNull BCcDataId aProtocolMassOperationId);

	/**
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteProtocolMassOperation(@NotNull BCcDataId aProtocolMassOperationId, @NotNull Long aChangeTimestamp);

	/**
	 * Calculates protocol mass modification data consistency state
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aProtocolCreationDescriptorIdList the identifiers of the protocol creation descriptors
	 */
	void calculateProtocolMassCreationDataConsistencyState(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull List<BCcDataId> aProtocolCreationDescriptorIdList);

	/**
	 * Executes protocol mass creation
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aProtocolCreationDescriptorIdList protocol creation descriptor id list
	 */
	void executeProtocolMassCreation(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull List<BCcDataId> aProtocolCreationDescriptorIdList);

	/**
	 * Deletes protocol mass operation
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 */
	void rejectProtocolMassOperation(@NotNull BCcDataId aProtocolMassOperationId, @NotNull Long aChangeTimestamp);

	/**
	 * Mark protocol mass operation as ready for execution
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO markProtocolMassOperationAsReadyForExecution(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Unmark protocol mass operation as ready for execution
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO unmarkProtocolMassOperationAsReadyForExecution(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Gets execution data
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return execution data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationExecutionDataOTO getProtocolMassOperationExecutionData(@NotNull BCcDataId aProtocolMassOperationId);

	/**
	 * @param aProtocolMassOperationExecutionITO protocol mass operation execution ITO
	 * @param aConfirmedMessageCodeList confirmed message code list
	 * @return execution result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationExecutionResultOTO executeProtocolMassOperation(
			@NotNull @Valid @ValidTO BCiProtocolMassOperationExecutionITO aProtocolMassOperationExecutionITO,
			List<String> aConfirmedMessageCodeList);

	/**
	 * Cancel scheduled protocol mass operation execution
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiModificationResultOTO cancelScheduledProtocolMassOperationExecution(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull Long aChangeTimestamp);

	/**
	 * Executes protocol mass operations
	 */
	void executeProtocolMassOperations();

	/**
	 * Executes protocol mass operation
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 * @param aForceExecution force execution
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationExecutionResultOTO executeProtocolMassOperation(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull Long aChangeTimestamp,
			boolean aForceExecution);

	/**
	 * Gets protocol mass operation execution process
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 * @param aForceExecution force execution
	 * @return process ID
	 */
	String getProtocolMassOperationExecutionAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull Long aChangeTimestamp,
			boolean aForceExecution);

	/**
	 * Executes protocol mass creation
	 *
	 * @param aProtocolModificationDescriptorId the identifier of the protocol modification descriptor
	 */
	void executeProtocolMassModification(@NotNull BCcDataId aProtocolModificationDescriptorId);

	/**
	 * Updates protocol mass operations
	 */
	void updateProtocolMassOperations();

	/**
	 * Gets protocol operation descriptor browse view
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aDataFilter data filter
	 * @return protocol operation descriptor browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolOperationDescriptorBrowseViewOTO getProtocolOperationDescriptorBrowseView(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies protocol operation descriptor grid configuration
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration
	 * @return protocol operation descriptor grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolOperationDescriptorGridConfiguration(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCnProtocolOperationDescriptorGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets protocol operation descriptor browse export async process
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aFilter filter
	 * @return protocol operation descriptor browse export async process
	 */
	@NotNull
	String getProtocolOperationDescriptorBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolOperationDescriptorId protocol operation descriptor id
	 * @return messages
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMessageOTO> getProtocolOperationMessageList(@NotNull BCcDataId aProtocolOperationDescriptorId);

	/* Mass creation for base condition */

	/**
	 * Creates the asynchronous process for exporting protocol mass creation data
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return asynchronous process identifier.
	 */
	@NotNull
	String getProtocolMassCreationDataImportTemplateAsyncProcess(@NotNull BCcDataId aProtocolBaseConditionId);

	/**
	 * Creates the asynchronous process for importing protocol mass creation data
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aDocumentId the document id
	 * @return process ID
	 */
	@NotNull
	String getImportProtocolMassCreationDataAsyncProcess(@NotNull BCcDataId aProtocolBaseConditionId, @NotNull BCcDataId aDocumentId);


	/* Mass creation for customer*/

	/**
	 * @param aCustomerId the customer identifier
	 * @return creation data
	 */
	@NotNull
	@ValidTO
	BCiProtocolMassCreationForCustomerCreationDataOTO getProtocolMassCreationForCustomerCreationData(@NotNull BCcDataId aCustomerId);

	/**
	 * @param aProtocolMassCreationForCustomerCreationDataITO the creation data ITO
	 * @return the identifier of the protocol mass operation
	 */
	@NotNull
	BCcDataId createProtocolMassCreationForCustomer(@NotNull @Valid @ValidTO BCiProtocolMassCreationForCustomerCreationDataITO aProtocolMassCreationForCustomerCreationDataITO);

	/**
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @return definition data
	 */

	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassCreationForCustomerDefinitionDataOTO getProtocolMassCreationForCustomerDefinitionData(@NotNull BCcDataId aProtocolMassOperationId);

	/**
	 * @param aProtocolMassCreationForCustomerDefinitionDataITO definition data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationModificationResultOTO modifyProtocolMassCreationForCustomerDefinition(
			@NotNull @Valid @ValidTO BCiProtocolMassCreationForCustomerDefinitionDataITO aProtocolMassCreationForCustomerDefinitionDataITO);

	/**
	 * @param aCustomerId Identifier of the  customer
	 * @param aProtocolMassOperationId Identifier of the protocol mass operation id
	 * @param aProtocolMassCreationForCustomerDefinitionITO data
	 * @return validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO validateProtocolMassCreationForCustomerDefinition(
			BCcDataId aCustomerId,
			BCcDataId aProtocolMassOperationId,
			@NotNull @Valid @ValidTO BCiProtocolMassCreationForCustomerDefinitionITO aProtocolMassCreationForCustomerDefinitionITO);

	/**
	 * @param aCustomerId Identifier of the customer
	 * @param aMandantId Identifier of the mandant
	 * @param aProtocolMassOperationId Identifier of the protocol mass operation id
	 * @param aValidSince valid since
	 * @return available protocol type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableProtocolTypeList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aMandantId,
			@NotNull Date aValidSince);

	/**
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aValidSince protocol valid since
	 * @return available promo code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeList(
			@NotNull BCcDataId aProtocolTypeId,
			@NotNull Date aValidSince);

	/**
	 * Get list of currently filtered protocol creation descriptors and their total count.
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation id
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aDataFilter protocol creation descriptor data filter
	 * @return view for protocol base condition model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolCreationDescriptorBrowseViewOTO getProtocolCreationDescriptorBrowseView(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol creation descriptor grid configuration according to given view type.
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation id
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aViewType protocol creation descriptor view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolCreationDescriptorGridConfiguration(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId,
			@NotNull BCnProtocolCreationDescriptorGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation id
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolCreationDescriptorBrowseExportAsyncProcess(
			BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aProtocolBaseConditionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* Modification operation */

	/**
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return creation data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCreationDataOTO getProtocolMassModificationCreationData(BCcDataId aProtocolBaseConditionId);

	/**
	 * @param aModificationType modification type
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return the identifier of the protocol mass operation
	 */
	@NotNull
	BCcDataId createProtocolMassModification(@NotNull BCnProtocolMassOperationType aModificationType, BCcDataId aProtocolBaseConditionId);

	/**
	 * Finds leasers for the protocol mass operation
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @return List of found leasers
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiProtocolMassModificationLeaserKeyValueOTO> getAvailableProtocolMassModificationLeaserList(@NotNull BCcDataId aProtocolMassOperationId);

	/**
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @return protocol mass modification detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationInternalCommentDataOTO getProtocolMassModificationInternalCommentData(@NotNull BCcDataId aProtocolMassOperationId);

	/**
	 * @param aProtocolMassModificationInternalCommentITO data
	 */
	void modifyProtocolMassModificationInternalComment(@NotNull @Valid @ValidTO BCiProtocolMassModificationInternalCommentITO aProtocolMassModificationInternalCommentITO);

	/**
	 * Calculates protocol mass modification data consistency state
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aProtocolModificationDescriptorIdList the identifiers of the protocol modification descriptors
	 */
	void calculateProtocolMassModificationDataConsistencyState(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull List<BCcDataId> aProtocolModificationDescriptorIdList);

	/**
	 * Get list of currently filtered protocol modification descriptors and their total count.
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter protocol modification descriptor data filter
	 * @return view for protocol base condition model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolModificationDescriptorBrowseViewOTO getProtocolModificationDescriptorBrowseView(
			@NotNull BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol modification descriptor grid configuration according to given view type.
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aViewType protocol modification descriptor view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolModificationDescriptorGridConfiguration(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCnProtocolModificationDescriptorGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getProtocolModificationDescriptorBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @return transaction id
	 */
	@NotNull
	BCcDataId startProtocolModificationDescriptorTransaction(@NotNull BCcDataId aProtocolMassOperationId);

	/**
	 * @param aProtocolModificationDescriptorId the identifier of the protocol modification descriptor
	 * @param aTransactionId the identifier of the transaction
	 */
	void selectProtocolModificationDescriptor(@NotNull BCcDataId aProtocolModificationDescriptorId, @NotNull BCcDataId aTransactionId);

	/**
	 * @param aProtocolModificationDescriptorId the identifier of the protocol modification descriptor
	 * @param aTransactionId the identifier of the transaction
	 */
	void deselectProtocolModificationDescriptor(@NotNull BCcDataId aProtocolModificationDescriptorId, @NotNull BCcDataId aTransactionId);

	/**
	 * Selects the protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter aFilter data filter
	 * @return process identifier.
	 */
	String getSelectAllProtocolModificationDescriptorsAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Deselects the protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter aFilter data filter
	 * @return process identifier.
	 */
	String getDeselectAllProtocolModificationDescriptorsAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Deselects the protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter aFilter data filter
	 * @return process identifier.
	 */
	String getInvertProtocolModificationDescriptorSelectionAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Rollbacks protocol modification descriptor transaction
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 */
	void rollbackProtocolModificationDescriptorTransaction(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * @param aProtocolModificationDescriptorId Protocol modification descriptor id
	 * @return messages
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMessageOTO> getProtocolModificationDescriptorMessageList(@NotNull BCcDataId aProtocolModificationDescriptorId);

	/**
	 * Get list of currently filtered protocol modification descriptors and their total count.
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter protocol modification descriptor data filter
	 * @return view for protocol base condition model data list
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiAvailableProtocolMassModificationProtocolBrowseViewOTO getAvailableProtocolMassModificationProtocolBrowseView(
			@NotNull BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify protocol modification descriptor grid configuration according to given view type.
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aViewType protocol modification descriptor view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyAvailableProtocolMassModificationProtocolGridConfiguration(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCnAvailableProtocolMassModificationProtocolGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getAvailableProtocolMassModificationProtocolBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aProtocolMassOperationId id
	 * @param aProtocolId the identifier of the protocol modification descriptor
	 * @param aTransactionId the identifier of the transaction
	 */
	void selectAvailableProtocolMassModificationProtocol(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * @param aProtocolMassOperationId id
	 * @param aProtocolId the identifier of the protocol modification descriptor
	 * @param aTransactionId the identifier of the transaction
	 */
	void deselectAvailableProtocolMassModificationProtocol(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aProtocolId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Selects the protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter aFilter data filter
	 * @return process identifier.
	 */
	String getSelectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Deselects the protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter aFilter data filter
	 * @return process identifier.
	 */
	String getDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Deselects the protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter aFilter data filter
	 * @return process identifier.
	 */
	String getInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Rollbacks available protocol mass modification protocol transaction
	 *
	 * @param aProtocolMassOperationId protocol mass modification id
	 * @param aTransactionId transaction id
	 */
	void rollbackAvailableProtocolMassModificationProtocolTransaction(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Creates protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @return process identifier
	 */
	String getCreateProtocolModificationDescriptorsAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Removes protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 */
	@Deprecated
	void deleteProtocolModificationDescriptors(@NotNull BCcDataId aProtocolMassOperationId, @NotNull BCcDataId aTransactionId);

	/**
	 * Removes protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId Identifier of the transaction
	 * @return process identifier
	 */
	String getDeleteProtocolModificationDescriptorsAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Get Protocol Mass modification car model browse view
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId transaction id
	 * @param aDataFilterITO data filter ITO
	 * @return protocol mass modification car model rule browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelBrowseViewOTO getProtocolMassModificationCarModelBrowseView(
			@NotNull BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilterITO);

	/**
	 * Modify protocol mass modification car model grid configuration
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aViewType protocol modification descriptor view type
	 * @param aGridConfigurationOTO configuration oto
	 * @return configuration oto
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolMassModificationCarModelGridConfiguration(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCnProtocolMassModificationCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Get protocol mass modification car model export async process
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 * @param aDataFilterITO data filter ito
	 * @return protocol mass modification car model export async process
	 */
	@NotNull
	String getProtocolMassModificationCarModelBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aDataFilterITO);

	/**
	 * Start protocol mass modification car model transaction
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol mass modification car model transaction id
	 */
	@NotNull
	@Valid
	@ValidTO
	BCcDataId startProtocolMassModificationCarModelTransaction(@NotNull BCcDataId aProtocolMassOperationId);

	/**
	 * Modify protocol mass modification car model update rule
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @param aProtocolMassModificationCarModelUpdateRule protocol mass modification car model update rule
	 * @return protocol mass modification car model update rule
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelModificationResultOTO modifyProtocolMassModificationCarModelUpdateRule(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aTransactionId,
			BCnProtocolMassModificationCarModelUpdateRule aProtocolMassModificationCarModelUpdateRule);

	/**
	 * Modify protocol mass modification car model discount basis type
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @param aProtocolMassModificationCarModelDiscountBasisType protocol mass modification discount basis type
	 * @return protocol mass modification car model discount basis type
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelModificationResultOTO modifyProtocolMassModificationCarModelDiscountBasisType(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aTransactionId,
			BCnProtocolMassModificationCarModelDiscountBasisType aProtocolMassModificationCarModelDiscountBasisType);

	/**
	 * Modify protocol mass modification car model discount
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @param aDiscount discount
	 * @return protocol mass modification car model discount
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelModificationResultOTO modifyProtocolMassModificationCarModelDiscount(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aTransactionId,
			BigDecimal aDiscount);

	/**
	 * Gets protocol mass modification car model discount reference data OTO
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification car model discount reference data OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelDiscountReferenceDataOTO getProtocolMassModificationCarModelDiscountReferenceData(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Protocol mass modification car model discount reference browse view OTO
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aParentTransactionId parent transaction id (protocol mass modification car model transaction) - mandatory if transaction id not null
	 * @param aTransactionId transaction id
	 * @param aFilterType filter type
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelDiscountReferenceBrowseViewOTO getProtocolMassModificationCarModelDiscountReferenceBrowseView(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId,
			BCnProtocolMassModificationCarModeDiscountReferenceFilterType aFilterType);

	/**
	 * Modify protocol mass modification car model grid configuration
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aFilterType filter type
	 * @param aViewType protocol modification descriptor view type
	 * @param aGridConfigurationOTO configuration oto
	 * @return configuration oto
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolMassModificationCarModelDiscountReferenceGridConfiguration(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			BCnProtocolMassModificationCarModeDiscountReferenceFilterType aFilterType,
			@NotNull BCnProtocolMassModificationCarModeDiscountReferenceGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * Get protocol mass modification car model export async process
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aParentTransactionId parent transaction id (protocol mass modification car model transaction) - mandatory if transaction id not null
	 * @param aTransactionId transaction id
	 * @param aFilterType filter type
	 * @param aDataFilterITO data filter ito
	 * @return protocol mass modification car model export async process
	 */
	@NotNull
	String getProtocolMassModificationCarModelDiscountReferenceBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aParentTransactionId,
			BCcDataId aTransactionId,
			@NotNull BCnProtocolMassModificationCarModeDiscountReferenceFilterType aFilterType,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aDataFilterITO);

	/**
	 * Start protocol mass modification car model transaction
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aParentTransactionId parent transaction
	 * @return protocol mass modification car model transaction id
	 */
	@NotNull
	@Valid
	@ValidTO
	BCcDataId startProtocolMassModificationCarModelDiscountReferenceTransaction(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aParentTransactionId);

	/**
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aReferenceCarModelId reference car model id
	 * @param aPreviousReferenceId previous reference car model id
	 * @param aParentTransactionId parent transaction
	 * @param aTransactionId transaction
	 * @return result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO selectProtocolMassModificationCarModelDiscountReference(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aReferenceCarModelId,
			BCcDataId aPreviousReferenceId,
			@NotNull BCcDataId aParentTransactionId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aReferenceCarModelId reference car model id
	 * @param aParentTransactionId parent transaction
	 * @param aTransactionId transaction
	 * @return result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO deselectProtocolMassModificationCarModelDiscountReference(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aReferenceCarModelId,
			@NotNull BCcDataId aParentTransactionId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aReferenceCarModelId reference car model id
	 * @param aParentTransactionId parent transaction
	 * @param aTransactionId transaction
	 * @param aDiscount discount
	 * @return result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO modifyProtocolMassModificationCarModelDiscountReferenceDiscount(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aReferenceCarModelId,
			@NotNull BCcDataId aParentTransactionId,
			@NotNull BCcDataId aTransactionId,
			BigDecimal aDiscount);

	/**
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aReferenceCarModelId reference car model id
	 * @param aPreviousReferenceId previous reference id (referenceId with <sort order)
	 * @param aParentTransactionId parent transaction
	 * @param aTransactionId transaction
	 * @return result OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO modifyProtocolMassModificationCarModelDiscountReferenceSortOrder(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aReferenceCarModelId,
			BCcDataId aPreviousReferenceId,
			@NotNull BCcDataId aParentTransactionId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Commit protocol mass modification car model discount reference transaction
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aReferenceCarModelId reference car model id
	 * @param aParentTransactionId parent transaction
	 * @param aTransactionId transaction
	 * @return protocol mass modification car model transaction
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassModificationCarModelModificationResultOTO commitProtocolMassModificationCarModelDiscountReferenceTransaction(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aReferenceCarModelId,
			@NotNull BCcDataId aParentTransactionId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Rollback protocol mass modification car model discount reference transaction
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aReferenceCarModelId reference car model id
	 * @param aParentTransactionId parent transaction
	 * @param aTransactionId transaction id
	 */
	void rollbackProtocolMassModificationCarModelDiscountReferenceTransaction(
			@NotNull BCcDataId aProtocolMassModificationCarModelId,
			@NotNull BCcDataId aReferenceCarModelId,
			@NotNull BCcDataId aParentTransactionId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Commit protocol mass modification car model transaction
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification car model transaction
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolMassOperationModificationResultOTO commitProtocolMassModificationCarModelTransaction(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Rollback protocol mass modification car model transaction
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 */
	void rollbackProtocolMassModificationCarModelTransaction(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Gets protocol modification descriptor car model browse view
	 *
	 * @param aProtocolModificationDescriptorId protocol modification descriptor id
	 * @param aDataFilter data filter
	 * @return protocol modification descriptor car model browse view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiProtocolModificationDescriptorCarModelBrowseViewOTO getProtocolModificationDescriptorCarModelBrowseView(
			@NotNull BCcDataId aProtocolModificationDescriptorId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modifies protocol modification descriptor car model grid configuration
	 *
	 * @param aProtocolModificationDescriptorId protocol modification descriptor id
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration
	 * @return protocol modification descriptor car model grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyProtocolModificationDescriptorCarModelGridConfiguration(
			@NotNull BCcDataId aProtocolModificationDescriptorId,
			@NotNull BCnProtocolModificationDescriptorCarModelGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets protocol modification descriptor car model browse export async process id
	 *
	 * @param aProtocolModificationDescriptorId protocol modification descriptor car model id
	 * @param aFilter filter
	 * @return protocol modification descriptor car model browse export async process id
	 */
	@NotNull
	String getProtocolModificationDescriptorCarModelBrowseExportAsyncProcess(
			@NotNull BCcDataId aProtocolModificationDescriptorId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

}
