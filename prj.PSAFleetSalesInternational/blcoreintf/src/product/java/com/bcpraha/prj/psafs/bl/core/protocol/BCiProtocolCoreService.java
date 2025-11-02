package com.bcpraha.prj.psafs.bl.core.protocol;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalCancellationReason;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelOptionData;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelVersionData;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationProcessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCiDataModificationContext;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiProtocolCoreService}
 * </p>
 * <p>
 * Description: protocol core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/29/2020 5:12 PM
 */
public interface BCiProtocolCoreService {

	/**
	 * Generates the promo code history
	 *
	 * @param aPromoCodeId the identifier of the promo code
	 */
	void generatePromoCodeHistory(BCcDataId aPromoCodeId);

	/**
	 * @param aProtocolBaseConditionId protocol base condition id
	 */
	void generateProtocolBaseConditions(BCcDataId aProtocolBaseConditionId);

	/**
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aSourceProtocolBaseConditionsId source protocol base condition id
	 * @param aCopyProtocolBaseConditionOptions copy option discounts
	 */
	void copyProtocolBaseConditions(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aSourceProtocolBaseConditionsId,
			boolean aCopyProtocolBaseConditionOptions);

	/**
	 * @param aModificationContext modification context
	 * @param aProtocolBaseConditionId protocol base condition id
	 */
	void updateProtocolBaseConditionState(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Generates the protocol base condition history
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 */
	void generateProtocolBaseConditionHistory(BCcDataId aProtocolBaseConditionId);

	/**
	 * Updates protocol base condition car models
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelSetId car model set id
	 */
	void updateProtocolBaseConditionCarModels(
			BCcDataId aMarketMandantId,
			BCcDataId aCarModelSetId);

	/**
	 * Updates protocol base condition options for base conditions containing given models
	 *
	 * @param aCarModelIdCollection car model id collection
	 */
	void updateProtocolBaseConditionOptions(Collection<BCcDataId> aCarModelIdCollection);

	/**
	 * Encodes protocol car model id
	 *
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
	 * @return protocol car model id
	 */
	BCcDataId encodeProtocolBaseConditionCarModelDataId(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId);

	/**
	 * Decodes protocol base condition car model data
	 *
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @return decoded protocol base condition car model id data
	 */
	BCiProtocolBaseConditionCarModelDataId decodeProtocolBaseConditionCarModelDataId(BCcDataId aProtocolBaseConditionCarModelId);

	/**
	 * Deletes the protocol base condition pending transactions
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base conditions
	 */
	void deleteProtocolBaseConditionPendingTransactions(BCcDataId aProtocolBaseConditionId);

	/**
	 * Generate scoring group history
	 *
	 * @param aScoringGroupId scoring group id
	 */
	void generateScoringGroupHistory(BCcDataId aScoringGroupId);

	/**
	 * Updates ScoringGroup States
	 *
	 * @param aDataModificationContext data modification context
	 * @param aScoringGroupId ScoringGroupId
	 */
	void updateScoringGroupState(BCiDataModificationContext aDataModificationContext, BCcDataId aScoringGroupId);

	/**
	 * Execute scoring group change request
	 *
	 * @param aModificationContext modification context
	 * @param aScoringGroupChangeRequestId scoring group change request id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 */
	void executeScoringGroupChangeRequest(
			BCiDataModificationContext aModificationContext,
			BCcDataId aScoringGroupChangeRequestId,
			Date aValidSince,
			Date aValidUntil);

	/**
	 * Updates the protocol authorization car models
	 *
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 */
	void updateProtocolAuthorizationCarModels(BCcDataId aProtocolAuthorizationId);

	/**
	 * Generates the protocol authorization restriction history
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 */
	void generateProtocolAuthorizationRestrictionHistory(BCiSessionUser aSessionUser, BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Updates the protocol authorization restriction conflicts
	 *
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 */
	void updateProtocolAuthorizationRestrictionConflicts(BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Gets the list of protocol authorization restriction conflicts
	 *
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 * @param aReferenceRestrictionIncluded Indicates whether the given restriction is included in case of conflict
	 * @return the list of protocol authorization identifiers in conflict
	 */
	List<BCcDataId> getProtocolAuthorizationRestrictionConflictIdList(
			BCcDataId aProtocolAuthorizationRestrictionId,
			boolean aReferenceRestrictionIncluded);

	/**
	 * Encodes protocol authorization restriction data id
	 *
	 * @param aProtocolAuthorizationRestrictionId Identifier of the protocol authorization restriction
	 * @param aProtocolAuthorizationCarModelId Identifier of the protocol authorization car model
	 * @param aPromoCodeId Identifier of the promo code
	 * @param aRestrictionValueType Restriction value type
	 * @return car id
	 */
	BCcDataId encodeProtocolAuthorizationRestrictionDataId(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCcDataId aProtocolAuthorizationCarModelId,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType);

	/**
	 * Decodes protocol authorization restriction data id
	 *
	 * @param aProtocolAuthorizationRestrictionId encoded car id
	 * @return decoded car id data
	 */
	BCiProtocolAuthorizationRestrictionDataId decodeProtocolAuthorizationRestrictionDataId(BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Encodes protocol accounting definition  data id
	 *
	 * @param aProtocolAccountingDefinitionId Identifier of the protocol accounting definition
	 * @param aPromoCodeId Identifier of the promo code
	 * @param aSubSubChannelId Identifier of the sub sub channel
	 * @return car id
	 */
	BCcDataId encodeProtocolAccountingDefinitionDataId(
			BCcDataId aProtocolAccountingDefinitionId,
			BCcDataId aPromoCodeId, BCcDataId aSubSubChannelId);

	/**
	 * Decodes protocol accounting definition data id
	 *
	 * @param aProtocolAuthorizationRestrictionId encoded  protocol accounting definition id
	 * @return decoded accounting definition data id
	 */
	BCiProtocolAccountingDefinitionDataId decodeProtocolAccountingDefinitionDataId(BCcDataId aProtocolAuthorizationRestrictionId);

	/**
	 * Resolves protocol owner
	 *
	 * @param aProtocolId the protocol id
	 * @return protocol owner
	 */
	BCcDataId resolveProtocolOwner(BCcDataId aProtocolId);

	/**
	 * @param aModificationContext the data modification context
	 * @param aProtocolId the identifier of the protocol
	 */
	void updateProtocolState(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId);

	/**
	 * Updates customer protocols
	 *
	 * @param aDataModificationContext the data modification context
	 * @param aCustomerId Identifier of the customer
	 * @param aUpdateProtocolDealerAccesses update protocol dealer accesses
	 */
	void updateCustomerProtocols(
			BCiDataModificationContext aDataModificationContext,
			BCcDataId aCustomerId,
			boolean aUpdateProtocolDealerAccesses);

	/**
	 * Updates customer protocols statistics
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId Identifier of the customer
	 */
	void updateCustomerProtocolStatistics(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Updates customer scoring reference
	 *
	 * @param aSessionUser session user
	 * @param aCustomerId Identifier of the customer
	 */
	void updateCustomerScoringReferenceProtocolRequestSolicitation(BCiSessionUser aSessionUser, BCcDataId aCustomerId);

	/**
	 * Updates dealer protocols
	 *
	 * @param aModificationContext the session user
	 * @param aDealerId the dealer id
	 */
	void updateDealerProtocols(BCiDataModificationContext aModificationContext, BCcDataId aDealerId);

	/**
	 * Updates protocol dealer accesses
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolId protocol id
	 */
	void updateProtocolDealerAccesses(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId);

	/**
	 * Generates the protocol history
	 *
	 * @param aProtocolId the identifier of the protocol
	 */
	void generateProtocolHistory(BCcDataId aProtocolId);

	/**
	 * Generates the protocol benefit history
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolBenefitId the identifier of the protocol benefit
	 * @param aIsDeleted is deleted flag
	 */
	void generateProtocolBenefitHistory(BCiDataModificationContext aModificationContext, BCcDataId aProtocolBenefitId, boolean aIsDeleted);

	/**
	 * Generates the protocol dealer access history
	 *
	 * @param aModificationContext the session user
	 * @param aProtocolDealerAccessId the identifier of the protocol dealer access
	 */
	void generateProtocolDealerAccessHistory(BCiDataModificationContext aModificationContext, BCcDataId aProtocolDealerAccessId);

	/**
	 * Generates the protocol leaser history
	 *
	 * @param aModificationContext The data modification context
	 * @param aProtocolLeaserId the identifier of the protocol leaser
	 */
	void generateProtocolLeaserHistory(BCiDataModificationContext aModificationContext, BCcDataId aProtocolLeaserId);

	/**
	 * Generates protocol leasers
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolId the protocol id
	 */
	void generateProtocolLeasers(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId);

	/**
	 * Resolve protocol financing type for existing protocol
	 *
	 * @param aProtocolId protocol id
	 * @return protocol financing type
	 */
	BCnProtocolFinancingType resolveProtocolFinancingType(BCcDataId aProtocolId);

	/**
	 * Resolve protocol financing type for new protocol
	 *
	 * @param aCustomerId customer id
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aReferenceDate reference date
	 * @return financing type
	 */
	BCnProtocolFinancingType resolveProtocolFinancingType(
			BCcDataId aCustomerId,
			BCcDataId aProtocolBaseConditionId,
			Date aReferenceDate);

	/**
	 * Deletes the protocol pending transactions
	 *
	 * @param aProtocolId the identifier of the protocol
	 */
	void deleteProtocolPendingTransactions(BCcDataId aProtocolId);

	/**
	 * Validates protocol overlapping
	 *
	 * @param aCustomerId customer id
	 * @param aOtherCustomerId other customer id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return true if there is no overlapping
	 */
	boolean validateProtocolOverlapping(BCcDataId aCustomerId, BCcDataId aOtherCustomerId, Date aValidSince, Date aValidUntil);

	/**
	 * Updates protocol promo code list
	 *
	 * @param aProtocolId protocol id
	 * @param aPromoCodeIdList promo code id list
	 * @param aOldValidSince old valid since
	 * @param aOldValidUntil old valid until
	 * @return true if the protocol promo codes have been changed
	 */
	boolean updateProtocolPromoCodeList(
			BCcDataId aProtocolId,
			List<BCcDataId> aPromoCodeIdList,
			Date aOldValidSince,
			Date aOldValidUntil);

	/**
	 * Updates periods of protocol dependant data (models,leasers,dealers)
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolId protocol id
	 * @param aOriginalProtocolState original protocol state
	 * @param aOriginalValidSince original valid since
	 * @param aOriginalValidUntil original valid until
	 */
	void updateProtocolValidityDependantData(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolId,
			BCnProtocolState aOriginalProtocolState,
			Date aOriginalValidSince,
			Date aOriginalValidUntil);

	/**
	 * Resolves protocol leaser tco code
	 *
	 * @param aProtocolId protocol id
	 * @param aCustomerId customer id
	 * @return usage type
	 */
	String resolveProtocolLeaserTcoCode(BCcDataId aProtocolId, BCcDataId aCustomerId);

	/**
	 * Generates the protocol car model code
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @return the protocol car model code
	 */
	String generateProtocolCarModelCode(BCcDataId aProtocolId);

	/**
	 * Generates the protocol car model history
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 */
	void generateProtocolCarModelHistory(BCiDataModificationContext aModificationContext, BCcDataId aProtocolCarModelId);

	/**
	 * Deletes (mark as deleted) protocol car model
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 */
	void deleteProtocolCarModel(BCiDataModificationContext aModificationContext, BCcDataId aProtocolCarModelId);

	/**
	 * Generates default models from base conditions
	 *
	 * @param aModificationContext modification context
	 * @param aProtocolId protocol id
	 */
	void generateProtocolCarModels(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId);

	/**
	 * Initializes the protocol car model transaction
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aGenerateCarModels Indicates whether the car models can be generated
	 */
	void initializeProtocolCarModelTransaction(BCcDataId aProtocolId, BCcDataId aTransactionId, boolean aGenerateCarModels);

	/**
	 * @param aProtocolId protocol id
	 */
	void validateProtocolCarModels(BCcDataId aProtocolId);

	/**
	 * @param aProtocolId protocol id
	 * @param aTransactionId transaction id
	 */
	void validateProtocolCarModels(BCcDataId aProtocolId, BCcDataId aTransactionId);

	/**
	 * Validates protocol car model discount
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId protocol id
	 * @param aProtocolCarModelTransactionId protocol car model transaction id
	 * @param aDiscount discount
	 * @param aMessageList message list
	 * @return validates protocol car model discounts
	 */
	boolean validateProtocolCarModelDiscount(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelTransactionId,
			BigDecimal aDiscount,
			List<String> aMessageList);

	/**
	 * Resolves protocol authorization level
	 *
	 * @param aUserRole user role
	 * @return user role
	 */
	BCnProtocolAuthorizationLevel resolveProtocolAuthorizationLevel(BCnUserRole aUserRole);

	/**
	 * @param aProtocolId identifier of the protocol
	 * 		Fixes protocol car model and protocol car model history EOs with invalid protocol base condition
	 */
	void fixInvalidProtocolCarModels(BCcDataId aProtocolId);

	/**
	 * @param aProtocolId protocol id
	 * @return protocol period list
	 */
	List<BCiProtocolPeriod> getProtocolPeriodList(BCcDataId aProtocolId);

	/**
	 * Resolves the protocol base condition car model in context of given base conditions
	 *
	 * @param aProtocolBaseConditionId the protocol base condition id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aProtocolId Optional - identifier of the protocol, if specified also the "custom" car models will be considered
	 * @return the identifier of the given protocol car model in given condition
	 */
	BCcDataId findProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolId);

	/**
	 * Resolves the protocol base condition car model in context of given base conditions
	 *
	 * @param aProtocolBaseConditionId the protocol base condition id
	 * @param aCarModelCode car model code
	 * @param aProtocolId Optional - identifier of the protocol, if specified also the "custom" car models will be considered
	 * @return the identifier of the given protocol car model in given condition
	 */
	BCcDataId findProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionId,
			String aCarModelCode,
			BCcDataId aProtocolId);

	/**
	 * Duplicates the existing the protocol base condition car model in context of other protocol base conditions
	 *
	 * @param aProtocolBaseConditionId the protocol base condition id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aProtocolId Identifier of the protocol
	 * @return the identifier of the given protocol car model in given condition
	 */
	BCcDataId duplicateProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolId);

	/**
	 * Resolves relevant car model in the transaction context
	 *
	 * @param aProtocolCarModelDataId protocol the car model id
	 * @param aTransactionId transaction id
	 * @return car model ident
	 */
	BCiCarModelIdent resolveRelevantCarModel(
			BCiProtocolCarModelDataId aProtocolCarModelDataId,
			BCcDataId aTransactionId);

	/**
	 * Encodes protocol car model id
	 *
	 * @param aProtocolCarModelId protocol car model id
	 * @param aProtocolCarModelTransactionId protocol car model transaction id
	 * @return protocol car model id
	 */
	BCcDataId encodeProtocolCarModelDataId(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId);

	/**
	 * Decodes protocol car model data
	 *
	 * @param aProtocolCarModelId protocol car model id
	 * @return decoded protocol car model id data
	 */
	BCiProtocolCarModelDataId decodeProtocolCarModelDataId(BCcDataId aProtocolCarModelId);

	/**
	 * Resolves default car model version
	 *
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @return car model version id
	 */
	BCcDataId resolveDefaultCarModelVersion(BCcDataId aProtocolBaseConditionCarModelId);

	/**
	 * Updates protocol mass operation state
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol mass operation state info
	 */
	BCiProtocolMassOperationProcessInfo updateProtocolMassOperationState(BCcDataId aProtocolMassOperationId);

	/**
	 * Resolves protocol mass operation process info
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return protocol mass operation process info
	 */
	BCiProtocolMassOperationProcessInfo resolveProtocolMassOperationProcessInfo(BCcDataId aProtocolMassOperationId);

	/**
	 * Deletes the protocol mass operation pending transactions
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 */
	void deleteProtocolMassOperationPendingTransactions(BCcDataId aProtocolMassOperationId);

	/**
	 * Evaluates protocol solicitation result
	 *
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return evaluation result
	 */
	BCiProtocolSolicitationScoreEvaluationResult evaluateProtocolSolicitationScore(BCcDataId aProtocolSolicitationId);

	/**
	 * Resolves effective protocol solicitation car pool count that is used for evaluation
	 *
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return car pool count
	 */
	Integer resolveProtocolSolicitationEffectiveCarPoolTotalCount(BCcDataId aProtocolSolicitationId);

	/**
	 * Resolves default protocol request responsible user group
	 *
	 * @param aProtocolId the protocol id
	 * @param aUserId user id
	 * @return default user group
	 */
	BCnProtocolRequestResponsibleUserGroup resolveProtocolRequestResponsibleUserGroup(
			BCcDataId aProtocolId, BCcDataId aUserId);

	/**
	 * Recalculates protocol request state
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolRequestId protocol request id
	 */
	void updateProtocolRequestState(BCiDataModificationContext aModificationContext, BCcDataId aProtocolRequestId);

	/**
	 * Generates the protocol request state history
	 *
	 * @param aModificationContext The data modification context
	 * @param aProtocolRequestId the identifier of the protocol request
	 */
	void generateProtocolRequestStateHistory(BCiDataModificationContext aModificationContext, BCcDataId aProtocolRequestId);

	/**
	 * "Super" method that should restore protocol consistency
	 * <p>
	 * Updates current protocol data and the protocol request car models.It checks the consistency of the protocol car model records.
	 * It also generates the possible new car models for the type {@link com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType#REQUEST_FOR_DISCOUNT}
	 * In case of {@link com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType#SOLICITATION}, it only checks the consistency.
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aForceProtocolRequestCarModelUpdate force update
	 */
	void updateProtocolRequest(BCcDataId aProtocolRequestId, boolean aForceProtocolRequestCarModelUpdate);

	/**
	 * Recalculates protocol request car model data changed flag
	 *
	 * @param aProtocolRequestId protocol request car model data changed flag
	 */
	void updateProtocolRequestCarModelDataChangedFlag(BCcDataId aProtocolRequestId);

	/**
	 * Recalculates protocol request solicitation scoring
	 *
	 * @param aProtocolRequestId protocol request identifier
	 */
	void updateProtocolRequestScoring(BCcDataId aProtocolRequestId);

	/**
	 * Initialize protocol request
	 *
	 * @param aModificationContext the modification context
	 * @param aProtocolRequestId protocol request identifier
	 */
	void initializeProtocolRequest(BCiDataModificationContext aModificationContext, BCcDataId aProtocolRequestId);

	/**
	 * Deletes the protocol request pending transactions
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 */
	void deleteProtocolRequestPendingTransactions(BCcDataId aProtocolRequestId);

	/**
	 * Finds protocol for given context
	 *
	 * @param aCustomerId customer id
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolTypeId protocol type id
	 * @param aProtocolLevel protocol level
	 * @param aProtocolSalesType protocol sales type
	 * @param aPromoCodeIdList promo code id list
	 * @param aReferenceDate reference date
	 * @param aIncludeRefusedProtocols true if refused protocol can be considered for request assignment
	 * @return protocol search result
	 */
	BCiProtocolRequestAssignmentData resolveProtocolRequestAssignmentData(
			BCcDataId aCustomerId,
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			List<BCcDataId> aPromoCodeIdList,
			Date aReferenceDate,
			boolean aIncludeRefusedProtocols);

	/**
	 * Finds protocol request car model
	 *
	 * @param aProtocolRequestId protocol request id
	 * @param aCarModelCode car model code
	 * @return protocol request car model
	 */
	BCcDataId findProtocolRequestCarModel(BCcDataId aProtocolRequestId, String aCarModelCode);

	/**
	 * Resolves relevant car model in protocol request car model
	 *
	 * @param aProtocolRequestCarModelId protocol request the car model id
	 * @return car model id
	 */
	BCcDataId resolveRelevantCarModelForProtocolRequestCarModel(BCcDataId aProtocolRequestCarModelId);

	/**
	 * Creates protocol request car models based on input data
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aProtocolRequestCarModelCreationDataStream input data stream
	 */
	void createProtocolRequestCarModels(
			BCcDataId aProtocolRequestId,
			Stream<BCiProtocolRequestCarModelCreationData> aProtocolRequestCarModelCreationDataStream);

	/**
	 * Adds protocol car request car model
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aProtocolBaseConditionCarModelId the identifier of the protocol base condition car model
	 * @return protocol car request car model
	 */
	BCcDataId addProtocolRequestCarModel(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolBaseConditionCarModelId);

	/**
	 * "Super" method that should restore protocol request car model consistency
	 * <p>
	 * Updates the protocol request car models. It checks the consistency of the protocol car model records.
	 * It also generates the possible new car models for the type {@link com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType#REQUEST_FOR_DISCOUNT}
	 * In case of {@link com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType#SOLICITATION}, it only checks the consistency.
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 */
	void updateProtocolRequestCarModels(BCcDataId aProtocolRequestId);

	/**
	 * "Super" method that should restore protocol request car model consistency + It allows modification of requested data via callback
	 * <p>
	 * Updates the protocol request car models. It checks the consistency of the protocol car model records.
	 * It also generates the possible new car models for the type {@link com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType#REQUEST_FOR_DISCOUNT}
	 * In case of {@link com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType#SOLICITATION}, it only checks the consistency.
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aProtocolRequestCarModelRequestedDataUpdater updater
	 */
	void updateProtocolRequestCarModels(
			BCcDataId aProtocolRequestId,
			Consumer<BCiProtocolRequestCarModelRequestedData> aProtocolRequestCarModelRequestedDataUpdater);

	/**
	 * Updates protocol request car model
	 *
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @param aForcedConsiderNullRequestedDiscountData considers null discount values as filled value
	 * @param aProtocolRequestCarModelRequestedDataUpdater updater
	 * @param aProtocolRequestCarModelStateResolver protocol request car model state resolver
	 * @return is changed
	 */
	boolean updateProtocolRequestCarModel(
			BCcDataId aProtocolRequestCarModelId,
			Boolean aForcedConsiderNullRequestedDiscountData,
			Consumer<BCiProtocolRequestCarModelRequestedData> aProtocolRequestCarModelRequestedDataUpdater,
			BCiProtocolRequestCarModelStateResolver aProtocolRequestCarModelStateResolver);

	/**
	 * Updates protocol request car models inconsistency flags
	 *
	 * @param aProtocolRequestCarModelId protocol request car model id
	 */
	void updateProtocolRequestCarModelInconsistencies(BCcDataId aProtocolRequestCarModelId);

	/**
	 * Resolves protocol request transform type
	 *
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @param aRequestedCarCount requested car count
	 * @param aRequestedDiscount requested discount
	 * @param aRequestedDiscountType requested discount type
	 * @param aRequestedDealerRestMargin requested dealer rest margin
	 * @param aRequestedDealerRestMarginAmount requested dealer rest margin amount
	 * @param aForcedValidSince forced valid since
	 * @param aValidUntil valid until
	 * @return transform type
	 */
	BCnProtocolRequestTransformType resolveProtocolRequestTransformType(
			BCcDataId aProtocolRequestCarModelId, Integer aRequestedCarCount,
			BigDecimal aRequestedDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestedDealerRestMargin,
			BigDecimal aRequestedDealerRestMarginAmount,
			Date aForcedValidSince,
			Date aValidUntil);

	/**
	 * @param aProtocolRequestCarModelId the protocol request car model identifier
	 * @return external protocol request car model data
	 */
	BCiProtocolRequestCarModelEffectiveData resolveProtocolRequestCarModelEffectiveData(BCcDataId aProtocolRequestCarModelId);

	/**
	 * Transfers the protocol request to the original protocol
	 *
	 * @param aSessionUser session user
	 * @param aModificationContext modification context
	 * @param aProtocolRequestId the identifier of the protocol request
	 */
	void transferProtocolRequestData(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolRequestId);

	/**
	 * Validates the protocol request car models
	 *
	 * @param aProtocolRequestId protocol request id
	 */
	void validateProtocolRequestCarModels(BCcDataId aProtocolRequestId);

	/**
	 * Validates the protocol request car model in protocol model context
	 *
	 * @param aProtocolRequestCarModelId The identifier of the protocol request car model
	 */
	void validateProtocolRequestCarModelInProtocol(BCcDataId aProtocolRequestCarModelId);

	/**
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @return base condition car model id
	 */
	BCcDataId resolveRelevantProtocolBaseConditionCarModel(BCcDataId aProtocolRequestCarModelId);

	/**
	 * Validates the protocol base condition assignment for the given protocol request car model
	 *
	 * @param aProtocolRequestCarModelId The identifier of the protocol request car model
	 * @return the validation result
	 */
	BCiProtocolRequestCarModelValidationResult validateProtocolRequestCarModel(BCcDataId aProtocolRequestCarModelId);

	/**
	 * Validates protocol request car model discount
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolRequestCarModelId The identifier of the protocol request car model
	 * @param aDiscount discount
	 * @param aMessageList message list
	 * @return validation result
	 */
	boolean validateProtocolRequestCarModelDiscount(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId,
			BigDecimal aDiscount, List<String> aMessageList);

	/**
	 * Invalidates current profitability study
	 *
	 * @param aSessionUser the session user
	 * @param aModificationContext the data modification context
	 * @param aProtocolId the protocol identifier
	 */
	void invalidateCurrentProtocolProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolId);

	/**
	 * Invalidates current financial approval
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolId the protocol identifier
	 * @param aPreferredFinancialApprovalCancellationReason the reason for the cancellation for the current financial approval
	 */
	void invalidateCurrentProtocolFinancialApproval(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolId,
			BCnFinancialApprovalCancellationReason aPreferredFinancialApprovalCancellationReason);

	/**
	 * Invalidates all protocol related financial approvals
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolId the protocol identifier
	 * @return returns flag if any financial approval was invalidated
	 */
	boolean invalidateAllProtocolRelatedFinancialApprovals(BCiDataModificationContext aModificationContext, BCcDataId aProtocolId);

	/**
	 * Invalidates current profitability study
	 *
	 * @param aSessionUser the session user
	 * @param aModificationContext the data modification context
	 * @param aProtocolRequestId the protocol request identifier
	 */
	void invalidateCurrentProtocolRequestProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolRequestId);

	/**
	 * Invalidates current financial approval
	 *
	 * @param aModificationContext the data modification context
	 * @param aProtocolRequestId the protocol request identifier
	 * @param aPreferredFinancialApprovalCancellationReason the reason for the cancellation for the current financial approval
	 */
	void invalidateCurrentProtocolRequestFinancialApproval(
			BCiDataModificationContext aModificationContext,
			BCcDataId aProtocolRequestId,
			BCnFinancialApprovalCancellationReason aPreferredFinancialApprovalCancellationReason);

	/**
	 * Validates protocol for profitability study creation - all protocol car models have discount
	 *
	 * @param aProfitabilityStudyType profitability study type
	 * @param aProtocolId the protocol identifier
	 * @param aWarningList warning list
	 */
	void validateProtocolProfitabilityStudyCreation(
			BCnProfitabilityStudyType aProfitabilityStudyType,
			BCcDataId aProtocolId,
			List<String> aWarningList);

	/**
	 * Validates protocol request for profitability study creation - all protocol request car models have discount
	 *
	 * @param aProfitabilityStudyType profitability study type
	 * @param aProtocolRequestId the protocol request identifier
	 * @param aWarningList warning list
	 */
	void validateProtocolRequestProfitabilityStudyCreation(
			BCnProfitabilityStudyType aProfitabilityStudyType,
			BCcDataId aProtocolRequestId,
			List<String> aWarningList);

	/**
	 * Validates protocol business rules
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolId the protocol identifier
	 * @param aSkippedValidationCollection the skipped validations
	 * @return validation result
	 */
	BCiProtocolBusinessRuleValidatorResult validateProtocolBusinessRules(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection);

	/**
	 * Validates protocol request business rules
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolRequestId the protocol identifier
	 * @param aSkippedValidationCollection the skipped validations
	 * @return validation result
	 */
	BCiProtocolBusinessRuleValidatorResult validateProtocolRequestBusinessRules(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestId,
			Collection<BCnProtocolBusinessRuleType> aSkippedValidationCollection);

	/**
	 * Updates analysis data
	 *
	 * @param aScoringGroupId the scoring group id
	 */
	void updateProtocolSolicitationAnalysisData(BCcDataId aScoringGroupId);

	interface BCiProtocolAccountingDefinitionDataId {

		/**
		 * @return is composite id flag
		 */
		boolean isCompositeId();

		/**
		 * @return identifier of the protocol accounting definition
		 */
		BCcDataId getProtocolAccountingDefinitionId();

		/**
		 * @return identifier of the promo code
		 */
		BCcDataId getPromoCodeId();

		/**
		 * @return identifier of the sub sub channel id
		 */
		BCcDataId getSubSubChannelId();

	}

	interface BCiProtocolAuthorizationRestrictionDataId {

		/**
		 * @return is composite id flag
		 */
		boolean isCompositeId();

		/**
		 * @return identifier of the protocol authorization discount
		 */
		BCcDataId getProtocolAuthorizationRestrictionId();

		/**
		 * @return identifier of the protocol authorization car model
		 */
		BCcDataId getProtocolAuthorizationCarModelId();

		/**
		 * @return identifier of the promo code
		 */
		BCcDataId getPromoCodeId();

		/**
		 * @return restriction value type
		 */
		BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType();
	}

	interface BCiProtocolCarModelDataId {

		/**
		 * @return is composite
		 */
		boolean isCompositeId();

		/**
		 * @return protocol car model id
		 */
		BCcDataId getProtocolCarModelId();

		/**
		 * @return car model transaction id
		 */
		BCcDataId getProtocolCarModelTransactionId();
	}

	interface BCiProtocolBaseConditionCarModelDataId {

		/**
		 * @return is composite
		 */
		boolean isCompositeId();

		/**
		 * @return protocolBaseCondition car model id
		 */
		BCcDataId getProtocolBaseConditionCarModelId();

		/**
		 * @return car model transaction id
		 */
		BCcDataId getProtocolBaseConditionCarModelTransactionId();
	}

	interface BCiProtocolPeriod {
		/**
		 * @return valid since
		 */
		Date getValidSince();

		/**
		 * @return valid until
		 */
		Date getValidUntil();
	}

	interface BCiProtocolRequestAssignmentData {

		/**
		 * @return is valid
		 */
		boolean isValid();

		/**
		 * @return the protocol id
		 */
		BCcDataId getProtocolId();

		/**
		 * @return protocol base condition id
		 */
		BCcDataId getProtocolBaseConditionId();

	}

	interface BCiProtocolRequestCarModelCreationData {

		/**
		 * @return the car model id
		 */
		BCcDataId getCarModelId();

		/**
		 * @return the car count
		 */
		Integer getRequestedCarCount();

		/**
		 * @return the discount
		 */
		BigDecimal getRequestedDiscount();

		/**
		 * @return the discount type
		 */
		BCnDiscountType getRequestedDiscountType();

		/**
		 * @return the dealer rest margin
		 */
		BigDecimal getRequestedDealerRestMargin();

		/**
		 * @return the dealer rest margin
		 */
		BigDecimal getRequestedDealerRestMarginAmount();

		/**
		 * @return original requested car count
		 */
		Integer getOriginalRequestedCarCount();

		/**
		 * @return original requested discount
		 */
		BigDecimal getOriginalRequestedDiscount();

		/**
		 * @return original requested discount type
		 */
		BCnDiscountType getOriginalRequestedDiscountType();

		/**
		 * @return the comment
		 */
		String getComment();

		/**
		 * @return protocol request car model option collection
		 */
		Collection<? extends BCiProtocolRequestCarModelOptionData> getProtocolRequestCarModelOptionCollection();

		/**
		 * @return protocol request car model version collection
		 */
		Collection<? extends BCiProtocolRequestCarModelVersionData> getProtocolRequestCarModelVersionCollection();

	}

	interface BCiProtocolRequestCarModelStateResolver {

		/**
		 * @param aOriginalState original state
		 * @param aRecalculatedState recalculated state
		 * @return new state
		 */
		BCnProtocolRequestCarModelState resolveState(
				BCnProtocolRequestCarModelState aOriginalState,
				BCnProtocolRequestCarModelState aRecalculatedState);

	}

	interface BCiProtocolRequestCarModelRequestedData {

		/**
		 * Gets protocol request car model id.
		 *
		 * @return the protocol request car model id
		 */
		BCcDataId getProtocolRequestCarModelId();

		/**
		 * @return protocol base condition car model id
		 */
		BCcDataId getProtocolBaseConditionCarModelId();

		/**
		 * @return valid until
		 */
		Date getValidUntil();

		/**
		 * @param aValidUntil valid until
		 */
		void setValidUntil(Date aValidUntil);

		/**
		 * @return forced valid since
		 */
		Date getForcedValidSince();

		/**
		 * @param aForcedValidSince forced valid since
		 */
		void setForcedValidSince(Date aForcedValidSince);

		/**
		 * Gets requested car count.
		 *
		 * @return the requested car count
		 */
		Integer getRequestedCarCount();

		/**
		 * Sets requested car count.
		 *
		 * @param aRequestedCarCount the requested car count
		 */
		void setRequestedCarCount(Integer aRequestedCarCount);

		/**
		 * Gets requested discount.
		 *
		 * @return the requested discount
		 */
		BigDecimal getRequestedDiscount();

		/**
		 * Sets requested discount.
		 *
		 * @param aRequestedDiscount the requested discount
		 */
		void setRequestedDiscount(BigDecimal aRequestedDiscount);

		/**
		 * @return requested discount type
		 */
		BCnDiscountType getRequestedDiscountType();

		/**
		 * @param aRequestedDiscountType RequestedDiscountType attribute
		 */
		void setRequestedDiscountType(BCnDiscountType aRequestedDiscountType);

		/**
		 * Gets requested dealer rest margin.
		 *
		 * @return requested dealer rest margin
		 */
		BigDecimal getRequestedDealerRestMargin();

		/**
		 * Sets requested dealer rest margin.
		 *
		 * @param aDealerRestMargin requested dealer rest margin
		 */
		void setRequestedDealerRestMargin(BigDecimal aDealerRestMargin);

		/**
		 * Gets requested dealer rest margin amount.
		 *
		 * @return requested dealer rest margin amount
		 */
		BigDecimal getRequestedDealerRestMarginAmount();

		/**
		 * Sets requested dealer rest margin amount.
		 *
		 * @param aDealerRestMarginAmount requested dealer rest margin amount
		 */
		void setRequestedDealerRestMarginAmount(BigDecimal aDealerRestMarginAmount);

		/**
		 * Gets requested protocol request car model option list.
		 *
		 * @return requested protocol request car model option list
		 */
		Collection<? extends BCiProtocolRequestCarModelOptionData> getRequestedProtocolRequestCarModelOptionList();

		/**
		 * Sets requested protocol request car model option list.
		 *
		 * @param aProtocolRequestCarModelOptionList requested protocol request car model option list
		 */
		void setRequestedProtocolRequestCarModelOptionList(Collection<? extends BCiProtocolRequestCarModelOptionData> aProtocolRequestCarModelOptionList);

		/**
		 * Gets requested protocol request car model version list.
		 *
		 * @return requested protocol request car model version list
		 */
		Collection<? extends BCiProtocolRequestCarModelVersionData> getRequestedProtocolRequestCarModelVersionList();

		/**
		 * Sets requested protocol request car model version list.
		 *
		 * @param aProtocolRequestCarModelVersionList requested protocol request car model version list
		 */
		void setRequestedProtocolRequestCarModelVersionList(Collection<? extends BCiProtocolRequestCarModelVersionData> aProtocolRequestCarModelVersionList);
	}

	interface BCiProtocolBaseCarModelPeriod {

		/**
		 * @return is valid period
		 */
		boolean isValidPeriod();

		/**
		 * @return the valid since
		 */
		Date getValidSince();

		/**
		 * @return the valid until
		 */
		Date getValidUntil();

		/**
		 * @return protocol base condition id
		 */
		BCcDataId getProtocolBaseConditionId();

		/**
		 * @return the protocol car model id
		 */
		BCcDataId getProtocolBaseConditionCarModelId();
	}

	interface BCiProtocolRequestCarModelValidationResult {

		/**
		 * @return true, if the current protocol base condition assignment is correct
		 */
		boolean isValid();

		/**
		 * @return true, if the custom car model
		 */
		boolean isCustomCarModel();

		/**
		 * @return the original protocol base condition car model identifier
		 */
		BCcDataId getOriginalProtocolBaseConditionCarModelId();

		/**
		 * @return the recalculated protocol base condition car model identifier
		 */
		BCcDataId getRecalculatedProtocolBaseConditionCarModelId();

		/**
		 * Gets protocol base car model period list.
		 *
		 * @return the protocol base car model period list
		 */
		List<BCiProtocolBaseCarModelPeriod> getProtocolBaseCarModelPeriodList();

		/**
		 * Gets conflicting protocol car model id list.
		 *
		 * @return the conflicting protocol car model id list
		 */
		List<BCcDataId> getOverlappingProtocolCarModelIdList();

	}

	interface BCiProtocolSolicitationScoreEvaluationResult {

		/**
		 * @return protocol base condition id
		 */
		BCcDataId getProtocolBaseConditionId();

		/**
		 * @return is forced manual solicitation
		 */
		boolean isForcedManualSolicitation();

		/**
		 * @return effective scoring protocol solicitation
		 */
		BCcDataId getEffectiveScoringProtocolSolicitationId();

		/**
		 * @return scoring level
		 */
		Integer getScoringLevel();

		/**
		 * @return kpi values
		 */
		List<BCiProtocolSolicitationScoringKpiValue> getProtocolSolicitationScoringKpiValueList();

	}

	interface BCiProtocolSolicitationScoringKpiValue {

		/**
		 * @return kpi type
		 */
		BCnScoringKpiType getKpiType();

		/**
		 * @return scoring kpi value id
		 */
		BCcDataId getScoringKpiValueId();

		/**
		 * @return volume
		 */
		Integer getVolume();

	}

	interface BCiProtocolMassOperationProcessInfo {

		/**
		 * @return state
		 */
		BCnProtocolMassOperationProcessType getProcessType();

		/**
		 * @return is process running
		 */
		boolean isProcessRunning();

		/**
		 * @return processed record count
		 */
		Integer getInProcessDescriptorCount();

		/**
		 * @return total record count
		 */
		Integer getTotalDescriptorCount();

	}

}
