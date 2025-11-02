package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolAuthorizationPromoCodeFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestResponsibleUserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiScoringGroupCarModelFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnExternalProtocolCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationStatisticsType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupChangeRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.BCiProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.accounting.BCiProtocolAccountingDefinitionFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelOptionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.carmodel.BCiCarModelVersionAssignmentFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.channel.BCiSubSubChannelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolCreationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassModificationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassOperationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolOperationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringKpiValueItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.BCiProtocolSolicitationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisSourceDataItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.type.BCiProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolAccountingDefinitionLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolDealerAccessLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLeaserLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolPromoCodeLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolRequestLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAccountingDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAddLeaserMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCcbEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionTcoEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBenefitHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCustomerSubsidiaryAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelDiscountReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestBenefitEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationAnalysisKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolUpdateMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolValidityUpdateMassModificationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupChangeRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCiProtocolDAO}
 * </p>
 * <p>
 * Description: protocol DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2020 9:44 AM
 */
public interface BCiProtocolDAO extends BCiCommonDAO {

	/* Promo code group */

	/**
	 * Gets promo code group
	 *
	 * @param aPromoCodeGroupId promo code group id
	 * @param aLockMode Lock mode
	 * @return promo code group
	 */
	BCcPromoCodeGroupEO getPromoCodeGroup(BCcDataId aPromoCodeGroupId, LockMode aLockMode);

	/**
	 * Finds the promo code group according to the promo code group name
	 *
	 * @param aPromoCodeGroupName The promo code group name
	 * @return found promo code group of <code>null</code>
	 */
	BCcPromoCodeGroupEO findPromoCodeGroup(String aPromoCodeGroupName);

	/**
	 * Resolves whether the promo code group is referenced or not
	 *
	 * @param aPromoCodeGroupId Identifier of the promo code group
	 * @return <code>true</code> if the promo code group is referenced or not
	 */
	boolean resolveIsPromoCodeGroupReferenced(BCcDataId aPromoCodeGroupId);

	/**
	 * Inserts promo code group
	 *
	 * @param aPromoCodeGroupEO promo code group EO
	 * @return reloaded promo code group
	 */
	BCcPromoCodeGroupEO insertPromoCodeGroup(BCcPromoCodeGroupEO aPromoCodeGroupEO);

	/**
	 * Deletes promo code group data
	 *
	 * @param aPromoCodeGroupEO Promo code group EO
	 */
	void deletePromoCodeGroup(BCcPromoCodeGroupEO aPromoCodeGroupEO);

	/**
	 * Gets promo code group list
	 *
	 * @param aIncludePromoCodeGroupId promo code group id
	 * @param aIsActive is active
	 * @param aSearchPattern search pattern
	 * @return promo code group list
	 */
	List<BCcPromoCodeGroupEO> getPromoCodeGroupList(Boolean aIsActive, BCcDataId aIncludePromoCodeGroupId, String aSearchPattern);

	/**
	 * Get list of currently filtered promo code groups
	 *
	 * @param aDataFilter the data filter
	 * @return the promo code group list
	 */
	List<BCiPromoCodeGroupItemOTO> getPromoCodeGroupItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available promo code groups
	 *
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getPromoCodeGroupItemCount(BCiDataFilterITO<?> aDataFilter);

	/* Promo code */

	/**
	 * Finds promo code for given market mandant/promo code/date
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aPromoCode the promo code
	 * @param aPromoCodeReferenceDate reference date validSince<referenceDate<validUntil
	 * @return promo code
	 */
	BCcPromoCodeEO findPromoCode(BCcDataId aMarketMandantId, String aPromoCode, Date aPromoCodeReferenceDate);

	/**
	 * Gets promo code
	 *
	 * @param aPromoCodeId promo code id
	 * @param aLockMode Lock mode
	 * @return promo code
	 */
	BCcPromoCodeEO getPromoCode(BCcDataId aPromoCodeId, LockMode aLockMode);

	/**
	 * Resolves whether the promo code is referenced or not
	 *
	 * @param aPromoCodeId Identifier of the promo code
	 * @return <code>true</code> if the promo code is referenced or not
	 */
	boolean resolveIsPromoCodeReferenced(BCcDataId aPromoCodeId);

	/**
	 * Resolves whether the promo code is referenced in a protocol or not
	 *
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @param aPromoCodeId Identifier of the promo code
	 * @return <code>true</code> if the promo code is referenced or not
	 */
	boolean resolveIsPromoCodeReferencedInProtocol(BCcDataId aProtocolBaseConditionId, BCcDataId aPromoCodeId);

	/**
	 * Inserts promo code
	 *
	 * @param aPromoCodeEO promo code EO
	 * @return reloaded promo code
	 */
	BCcPromoCodeEO insertPromoCode(BCcPromoCodeEO aPromoCodeEO);

	/**
	 * Deletes promo code data
	 *
	 * @param aPromoCodeEO Promo code EO
	 */
	void deletePromoCode(BCcPromoCodeEO aPromoCodeEO);

	/**
	 * Gets the list of promo codes
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aPromoCode promo code
	 * @param aPromoCodeName The promo code name
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @return promo code list
	 */
	List<BCcPromoCodeEO> getPromoCodeList(
			BCcDataId aMarketMandantId,
			String aPromoCode,
			String aPromoCodeName,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange);

	/**
	 * Gets the list of promo codes
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolLevelCollection protocol level collection filter (only the promo codes used in the related base conditions are considered)
	 * @param aState the filter of the particular state
	 * @return promo code list
	 */
	List<BCcPromoCodeEO> getPromoCodeList(
			BCcDataId aMarketMandantId,
			Collection<BCnProtocolLevel> aProtocolLevelCollection,
			BCnDataLifecycleState aState);

	/**
	 * Gets the promo code count
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aPromoCode promo code
	 * @param aPromoCodeName The promo code name
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @return promo code count
	 */
	long getPromoCodeCount(
			BCcDataId aMarketMandantId,
			String aPromoCode,
			String aPromoCodeName,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange);

	/**
	 * Get list of currently filtered promo codes
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter the data filter
	 * @return the promo code list
	 */
	List<BCiPromoCodeItemOTO> getPromoCodeItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available promo codes
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getPromoCodeItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);


	/* Promo code history */

	/**
	 * Inserts new promo code history
	 *
	 * @param aPromoCodeHistoryEO Promo code history EO
	 * @return reloaded promo code history
	 */
	BCcPromoCodeHistoryEO insertPromoCodeHistory(BCcPromoCodeHistoryEO aPromoCodeHistoryEO);

	/* Promo code - sub sub channel */

	/**
	 * Fins promo code sub sub channel
	 *
	 * @param aPromoCodeId the promo code id
	 * @param aSubSubChannelId sub sub channel id
	 * @return promo code sub sub channel
	 */
	BCcPromoCodeSubSubChannelEO findPromoCodeSubSubChannel(BCcDataId aPromoCodeId, BCcDataId aSubSubChannelId);

	/**
	 * Inserts promo code sub sub channel
	 *
	 * @param aPromoCodeSubSubChannelEO promo code sub sub channel EO
	 * @return reloaded promo code sub sub channel
	 */
	BCcPromoCodeSubSubChannelEO insertPromoCodeSubSubChannel(BCcPromoCodeSubSubChannelEO aPromoCodeSubSubChannelEO);

	/**
	 * Deletes promo code sub sub channel data
	 *
	 * @param aPromoCodeSubSubChannelEO promo code sub sub channel EO
	 */
	void deletePromoCodeSubSubChannel(BCcPromoCodeSubSubChannelEO aPromoCodeSubSubChannelEO);

	/* Sub sub channel */

	/**
	 * Gets sub sub channel
	 *
	 * @param aSubSubChannelId sub sub channel id
	 * @param aLockMode Lock mode
	 * @return sub sub channel
	 */
	BCcSubSubChannelEO getSubSubChannel(BCcDataId aSubSubChannelId, LockMode aLockMode);

	/**
	 * Resolves whether the sub sub channel is referenced or not
	 *
	 * @param aSubSubChannelId Identifier of the sub sub channel
	 * @return <code>true</code> if the sub sub channel is referenced or not
	 */
	boolean resolveIsSubSubChannelReferenced(BCcDataId aSubSubChannelId);

	/**
	 * Inserts sub sub channel
	 *
	 * @param aSubSubChannelEO sub sub channel EO
	 * @return reloaded sub sub channel
	 */
	BCcSubSubChannelEO insertSubSubChannel(BCcSubSubChannelEO aSubSubChannelEO);

	/**
	 * Deletes sub sub channel data
	 *
	 * @param aSubSubChannelEO sub sub channel EO
	 */
	void deleteSubSubChannel(BCcSubSubChannelEO aSubSubChannelEO);

	/**
	 * Gets the list of sub sub channels
	 *
	 * @param aMarketId market id
	 * @param aSubSubChannelName The sub sub channel name
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @param aSubSubChannelIdList sub sub channel list
	 * @return sub sub channel list
	 */
	List<BCcSubSubChannelEO> getSubSubChannelList(
			BCcDataId aMarketId,
			String aSubSubChannelName,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			List<BCcDataId> aSubSubChannelIdList);

	/**
	 * Get list of currently filtered sub sub channels
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return the sub sub channel list
	 */
	List<BCiSubSubChannelItemOTO> getSubSubChannelItemList(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available sub sub channels
	 *
	 * @param aMarketCondition the market mandant condition
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getSubSubChannelItemCount(
			BCiMarketCondition aMarketCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aMarketId market id
	 * @return sub sub channel sequence
	 */
	BCcSubSubChannelSequenceEO findOrCreateSubSubChannelNumberSequence(BCcDataId aMarketId);

	/* Protocol accounting definition */

	/**
	 * Gets  protocol accounting definition EO
	 *
	 * @param aProtocolAccountingDefinitionId protocol accounting definition id
	 * @param aLockMode lock mode
	 * @return protocol accounting definition EO
	 */
	BCcProtocolAccountingDefinitionEO getProtocolAccountingDefinition(BCcDataId aProtocolAccountingDefinitionId, LockMode aLockMode);

	/**
	 * Inserts protocol account definition
	 *
	 * @param aProtocolAccountingDefinitionEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolAccountingDefinitionEO insertProtocolAccountingDefinition(BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO);

	/**
	 * Deletes protocol account definition
	 *
	 * @param aProtocolAccountingDefinitionEO EO to be deleted
	 */
	void deleteProtocolAccountingDefinition(BCcProtocolAccountingDefinitionEO aProtocolAccountingDefinitionEO);

	/**
	 * Gets protocol accounting definition list
	 *
	 * @param aPromoCodeId promo code id
	 * @param aSubSubChannelId sub sub channel id
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @return protocol accounting definition list
	 */
	List<BCcProtocolAccountingDefinitionEO> getProtocolAccountingDefinitionList(
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange);

	/**
	 * Gets protocol accounting definition id list
	 *
	 * @param aMarketMandantId market mandant
	 * @return protocol accounting definition id list
	 */
	List<BCcDataId> getProtocolAccountingDefinitionIdList(BCcDataId aMarketMandantId);

	/**
	 * Get list of currently filtered protocol base conditions
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return customer protocol base condition list
	 */
	List<BCiProtocolAccountingDefinitionFlatItemOTO> getProtocolAccountingDefinitionItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol base conditions
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolAccountingDefinitionItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets protocol accounting definition map
	 *
	 * @param aMarketId market id
	 * @param aMarketMandantCondition market mandant condition
	 * @param aReferenceDate reference date (mandatory)
	 * @return protocol accounting definition map
	 */
	Map<BCcPromoCodeSubSubChannelEO, BCcProtocolAccountingDefinitionEO> getProtocolAccountingDefinitionMap(
			BCcDataId aMarketId,
			BCiMarketMandantCondition aMarketMandantCondition,
			Date aReferenceDate);

	/**
	 * Gets valid since of first protocolAccountingDefinition in list that is defined by given conditions
	 *
	 * @param aPromoCodeId identifier of the promoCode
	 * @param aSubSubChannelId identifier of the subSubChannel
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @return valid since of first protocolAccountingDefinition in list that is defined by given conditions
	 */
	Date getMinimalProtocolAccountingDefinitionValidSince(
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange);

	/**
	 * Gets valid until of last protocolAccountingDefinition in list that is defined by given conditions
	 *
	 * @param aPromoCodeId identifier of the promoCode
	 * @param aSubSubChannelId identifier of the subSubChannel
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @return valid until of last protocolAccountingDefinition in list that is defined by given conditions
	 */
	Date getMaximalProtocolAccountingDefinitionValidUntil(
			BCcDataId aPromoCodeId,
			BCcDataId aSubSubChannelId,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange);

	/* External protocol account definition */

	/**
	 * Gets external protocolAccountingDefinition
	 *
	 * @param aExternalProtocolAccountingDefinitionId external protocolAccountingDefinition id
	 * @param aLockMode lock mode
	 * @return external protocolAccountingDefinition
	 */
	BCcExternalProtocolAccountingDefinitionEO getExternalProtocolAccountingDefinition(
			BCcDataId aExternalProtocolAccountingDefinitionId,
			LockMode aLockMode);

	/**
	 * Inserts external protocolAccountingDefinition
	 *
	 * @param aExternalProtocolAccountingDefinitionEO external protocolAccountingDefinition
	 * @return external protocolAccountingDefinition
	 */
	BCcExternalProtocolAccountingDefinitionEO insertExternalProtocolAccountingDefinition(BCcExternalProtocolAccountingDefinitionEO aExternalProtocolAccountingDefinitionEO);

	/**
	 * Gets external protocolAccountingDefinition id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external protocolAccountingDefinition id list
	 */
	List<BCcDataId> getExternalProtocolAccountingDefinitionIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external protocolAccountingDefinition log
	 *
	 * @param aExternalProtocolAccountingDefinitionLogEO external protocolAccountingDefinition log EO
	 * @return external protocolAccountingDefinition log
	 */
	BCcExternalProtocolAccountingDefinitionLogEO insertExternalProtocolAccountingDefinitionLog(BCcExternalProtocolAccountingDefinitionLogEO aExternalProtocolAccountingDefinitionLogEO);

	/**
	 * Deletes external protocolAccountingDefinition log
	 *
	 * @param aExternalProtocolAccountingDefinitionLogEO external protocolAccountingDefinition log
	 */
	void deleteExternalProtocolAccountingDefinitionLog(BCcExternalProtocolAccountingDefinitionLogEO aExternalProtocolAccountingDefinitionLogEO);


	/* Protocol type */

	/**
	 * Gets protocol type
	 *
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aLockMode lock mode
	 * @return protocol type
	 */
	BCcProtocolTypeEO getProtocolType(BCcDataId aProtocolTypeId, LockMode aLockMode);

	/**
	 * Finds protocol type by its name
	 *
	 * @param aMarketMandantId mandant ID
	 * @param aProtocolTypeCode protocol type name
	 * @return protocol type EO or null
	 */
	BCcProtocolTypeEO findProtocolType(BCcDataId aMarketMandantId, String aProtocolTypeCode);

	/**
	 * Resolves whether the protocol type is referenced or not
	 *
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @return <code>true</code> if the protocol type is referenced or not
	 */
	boolean resolveIsProtocolTypeReferenced(BCcDataId aProtocolTypeId);

	/**
	 * Inserts protocol type
	 *
	 * @param aProtocolTypeEO protocol type EO
	 * @return reloaded protocol type
	 */
	BCcProtocolTypeEO insertProtocolType(BCcProtocolTypeEO aProtocolTypeEO);

	/**
	 * Deletes protocol type data
	 *
	 * @param aProtocolTypeEO protocol type EO
	 */
	void deleteProtocolType(BCcProtocolTypeEO aProtocolTypeEO);

	/**
	 * Gets the protocol types according to the protocol type name
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolTypeName The protocol type name
	 * @return List of protocol types
	 */
	List<BCcProtocolTypeEO> getProtocolTypeList(BCcDataId aMarketMandantId, String aProtocolTypeName);

	/**
	 * Gets the protocol type count
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolTypeName The protocol type name
	 * @return count of protocol type count
	 */
	long getProtocolTypeCount(BCcDataId aMarketMandantId, String aProtocolTypeName);

	/**
	 * Gets the protocol types according to the search pattern - protocol type name
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketMandantId Identifier of market mandant
	 * @param aOriginTypeCollection the origin type collection
	 * @param aSearchPattern the search patter
	 * @return List of protocol types
	 */
	List<BCcProtocolTypeEO> getProtocolTypeList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aOriginTypeCollection,
			String aSearchPattern);

	/**
	 * Gets list of protocol types
	 *
	 * @param aMarketMandantId Identifier of the market/mandant
	 * @param aOriginTypeCollection the origin type collection
	 * @param aProtocolLevel The protocol level filter
	 * @param aProtocolSalesType The sales type filter
	 * @param aCarModelSetType car model set type
	 * @param aActive Active filter
	 * @param aProtocolBaseConditionReferenceDate protocol base condition reference date ( protocolBaseCondition.validSince< 'reference date' < protocolBaseCondition.validUntil)
	 * @param aProtocolBaseConditionStateCollection protocol base condition state collection
	 * @return the list of protocol types
	 */
	List<BCcProtocolTypeEO> getProtocolTypeList(
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aOriginTypeCollection,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			BCnProtocolCarModelSetType aCarModelSetType,
			Boolean aActive,
			Date aProtocolBaseConditionReferenceDate,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection);

	/**
	 * Get list of currently filtered protocol types
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return protocol type data list
	 */
	List<BCiProtocolTypeItemOTO> getProtocolTypeItemList(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol types
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return count of available protocol types
	 */
	Long getProtocolTypeItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);


	/* Protocol base condition */

	/**
	 * Gets the protocol base condition
	 *
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @param aLockMode the lock mode
	 * @return the protocol base condition
	 */
	BCcProtocolBaseConditionEO getProtocolBaseCondition(BCcDataId aProtocolBaseConditionId, LockMode aLockMode);

	/**
	 * Resolves whether the protocol base condition is referenced or not
	 *
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @return <code>true</code> if the protocol base condition is referenced or not
	 */
	boolean resolveIsProtocolBaseConditionReferenced(BCcDataId aProtocolBaseConditionId);

	/**
	 * Finds the protocol base condition for the given protocol type and a protocol since date
	 *
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aProtocolBaseConditionReferenceDate protocol base condition reference date ( protocolBaseCondition.validSince< 'reference date' < protocolBaseCondition.validUntil)
	 * @return the protocol base condition or <code>null</code>
	 */
	BCcProtocolBaseConditionEO findProtocolBaseCondition(
			BCcDataId aProtocolTypeId,
			Date aProtocolBaseConditionReferenceDate);

	/**
	 * Finds the protocol base condition for the given code
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolBaseConditionCode protocol base condition code
	 * @return the protocol base condition or <code>null</code>
	 */
	BCcProtocolBaseConditionEO findProtocolBaseCondition(
			BCcDataId aMarketMandantId,
			String aProtocolBaseConditionCode);

	/**
	 * Finds last protocol base condition in a given date range (ordered by "valid since"). If there is no protocol
	 * condition at all, returns <code>null</code>.
	 *
	 * @param aProtocolTypeId protocol type id
	 * @param aMaximalValidUntil maximal valid until
	 * @return found EO or <code>null</code>
	 */
	BCcProtocolBaseConditionEO findLastReleasedProtocolBaseCondition(BCcDataId aProtocolTypeId, Date aMaximalValidUntil);

	/**
	 * Gets protocol base condition list
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aProtocolTypeId protocol type id
	 * @param aProtocolLevel protocol level
	 * @param aProtocolSalesType protocol level
	 * @param aPromoCodeList promo code list
	 * @param aProtocolBaseConditionReferenceDate protocol base condition reference date ( protocolBaseCondition.validSince< 'reference date' < protocolBaseCondition.validUntil)
	 * @param aProtocolBaseConditionStateCollection protocol base condition state collection
	 * @return protocol base condition list
	 */
	List<BCcProtocolBaseConditionEO> getProtocolBaseConditionList(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			List<BCcDataId> aPromoCodeList,
			Date aProtocolBaseConditionReferenceDate,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection);

	/**
	 * Resolves the list of protocol base conditions according to given filter criteria
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aProtocolLevel protocol level
	 * @param aProtocolSalesType protocol sales type
	 * @param aValidSinceRange valid since range
	 * @param aValidUntilRange valid until range
	 * @param aCarModelSetId the identifier of the car model set
	 * @param aCarModelIdCollection the collection of the identifiers of the car models
	 * @param aProtocolSpecificCarModels can be use only with aCarModelIdCollection, defines if the models are "tender"/specific or common for whole base condition
	 * @param aAssignedToScoringGroup assigned to scoring group
	 * @param aScoringGroupId Identifier of the scoring group
	 * @param aIsLastProtocolBaseCondition the protocolBaseCondition is the latest for the protocolType (no other protocolBaseConditions after that)
	 * @param aProtocolBaseConditionStateCollection protocol base condition state collection
	 * @param aExcludedProtocolTypeIdCollection excluded protocol type id collection
	 * @return the list of protocol base conditions
	 */
	List<BCcProtocolBaseConditionEO> getProtocolBaseConditionList(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			BCcDateRange aValidSinceRange,
			BCcDateRange aValidUntilRange,
			BCcDataId aCarModelSetId,
			Collection<BCcDataId> aCarModelIdCollection,
			Boolean aProtocolSpecificCarModels,
			Boolean aAssignedToScoringGroup,
			BCcDataId aScoringGroupId,
			Boolean aIsLastProtocolBaseCondition,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection,
			Collection<BCcDataId> aExcludedProtocolTypeIdCollection);

	/**
	 * Gets protocol base condition count
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aProtocolTypeId protocol type id
	 * @param aProtocolLevel protocol level
	 * @param aProtocolSalesType protocol level
	 * @param aPromoCodeList promo code list
	 * @param aProtocolBaseConditionReferenceDate protocol base condition reference date ( protocolBaseCondition.validSince< 'reference date' < protocolBaseCondition.validUntil)
	 * @return protocol base condition count
	 */
	long getProtocolBaseConditionCount(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			List<BCcDataId> aPromoCodeList,
			Date aProtocolBaseConditionReferenceDate);

	/**
	 * Gets protocol base condition count
	 *
	 * @param aCarModelId car model id
	 * @return base condition count
	 */
	Long getProtocolBaseConditionCount(BCcDataId aCarModelId);

	/**
	 * Inserts protocol base condition
	 *
	 * @param aProtocolBaseConditionEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolBaseConditionEO insertProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseConditionEO);

	/**
	 * Deletes protocol base condition data
	 *
	 * @param aProtocolBaseConditionEO protocol base condition EO
	 */
	void deleteProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseConditionEO);

	/**
	 * @param aMarketMandantIdCollection market mandant id collection
	 * @param aMinimalProtocolBaseConditionId min protocol base condition id
	 * @param aRecordCount record count
	 * @return id list
	 */
	List<BCcDataId> getProtocolBaseConditionIdList(
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCcDataId aMinimalProtocolBaseConditionId,
			Integer aRecordCount);

	/**
	 * @param aMarketMandantIdCollection market mandant id collection
	 * @return count
	 */
	Long getProtocolBaseConditionCount(Collection<BCcDataId> aMarketMandantIdCollection);

	/**
	 * Get list of currently filtered protocol base conditions
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return customer protocol base condition list
	 */
	List<BCiProtocolBaseConditionItemOTO> getProtocolBaseConditionItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol base conditions
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolBaseConditionItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the minimal protocol base condition valid since
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aPromoCodeId the identifier of the promo code
	 * @return the minimal protocol base condition valid since
	 */
	Date getMinimalProtocolBaseConditionValidSince(BCcDataId aMarketMandantId, BCcDataId aPromoCodeId);

	/**
	 * Gets the maximal protocol base condition valid until
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aPromoCodeId the identifier of the promo code
	 * @return the maximal protocol base condition valid until
	 */
	Date getMaximalProtocolBaseConditionValidUntil(BCcDataId aMarketMandantId, BCcDataId aPromoCodeId);

	/**
	 * Inserts protocol base condition promo code
	 *
	 * @param aProtocolBaseConditionPromoCodeEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolBaseConditionPromoCodeEO insertProtocolBaseConditionPromoCode(BCcProtocolBaseConditionPromoCodeEO aProtocolBaseConditionPromoCodeEO);

	/**
	 * Deletes protocol base condition promo code
	 *
	 * @param aProtocolBaseConditionPromoCodeEO EO to be deleted
	 */
	void deleteProtocolBaseConditionPromoCode(BCcProtocolBaseConditionPromoCodeEO aProtocolBaseConditionPromoCodeEO);

	/**
	 * Gets the protocol base condition car model
	 *
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition car model
	 * @param aLockMode The lock mode
	 * @return the protocol base condition car model
	 */
	BCcProtocolBaseConditionCarModelEO getProtocolBaseConditionCarModel(
			BCcDataId aProtocolBaseConditionCarModelId,
			LockMode aLockMode);

	/**
	 * Finds protocol base condition car model
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolBaseConditionCode protocol base condition code
	 * @param aCarModelCode car model code
	 * @return protocol base condition car model
	 */
	BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcDataId aMarketMandantId,
			String aProtocolBaseConditionCode,
			String aCarModelCode);

	/**
	 * Finds protocol base condition car model
	 *
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aCarModelId car model id
	 * @return protocol base condition car model
	 */
	BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(BCcDataId aProtocolBaseConditionId, BCcDataId aCarModelId);

	/**
	 * Finds protocol base condition car model
	 *
	 * @param aProtocolTypeId protocol type id
	 * @param aProtocolCarModelValidSince valid since of the protocol car model
	 * @param aCarModelId car model id
	 * @param aProtocolId protocol id
	 * @return protocol base condition car model
	 */
	BCcProtocolBaseConditionCarModelEO findProtocolBaseConditionCarModel(
			BCcDataId aProtocolTypeId,
			Date aProtocolCarModelValidSince,
			BCcDataId aCarModelId,
			BCcDataId aProtocolId);

	/**
	 * Inserts protocol base condition car model
	 *
	 * @param aProtocolBaseConditionCarModelEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolBaseConditionCarModelEO insertProtocolBaseConditionCarModel(BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO);

	/**
	 * Deletes the protocol base condition car model
	 *
	 * @param aProtocolBaseConditionCarModelEO EO to be deleted
	 */
	void deleteProtocolBaseConditionCarModel(BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO);

	/**
	 * Resolves whether the protocol base condition car model is used (in the protocols)
	 *
	 * @param aCarModelSetId the identification of the car model set
	 * @param aCarModelId the identification of the car model
	 * @return true, if the protocol base condition car model is used
	 */
	boolean resolveIsProtocolBaseConditionCarModelUsed(BCcDataId aCarModelSetId, BCcDataId aCarModelId);

	/**
	 * Resolves whether the protocol base condition car model  is referenced or not
	 *
	 * @param aProtocolBaseConditionCarModelId Identifier of the protocol base condition
	 * @return <code>true</code> if the protocol base condition is referenced or not
	 */
	boolean resolveIsProtocolBaseConditionCarModelReferenced(BCcDataId aProtocolBaseConditionCarModelId);

	/**
	 * Resolves the maximal number of the sort order for protocol base condition car model
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @return the maximal number of the sort order
	 */
	Integer resolveMaximalProtocolBaseConditionCarModelSortOrder(BCcDataId aProtocolBaseConditionId);

	/**
	 * Gets protocol base condition car model list
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aProtocolTypeId the identifier of the protocol type
	 * @param aProtocolBaseConditionIdCollection the protocol base condition id collection
	 * @param aProtocolBaseConditionReferenceDate reference date
	 * @param aProtocolBaseConditionStateCollection protocol base condition state collection
	 * @param aProtocolIdCollection the protocol id collection
	 * @param aExcludedProtocolBaseConditionCarModelIdCollection excluded protocol base condition car model id collection
	 * @param aCarModelTypeCollection car model type collection
	 * @param aCarModelAttributeState the car model attribute state
	 * @param aSignificant significant filter
	 * @param aCarModelVersionCode lcdv code
	 * @param aCarModelAttributeConditionMap car model attribute condition map
	 * @param aCarModelAttributeMap car model attribute map
	 * @param aSearchPattern the search pattern
	 * @param aOrderByCarModelSortOrder order by car model sort order
	 * @param aRecordCount maximum count of results
	 * @return protocol base condition car model list
	 */
	List<BCcProtocolBaseConditionCarModelEO> getProtocolBaseConditionCarModelList(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolTypeId,
			Collection<BCcDataId> aProtocolBaseConditionIdCollection,
			Date aProtocolBaseConditionReferenceDate,
			Collection<BCnProtocolBaseConditionState> aProtocolBaseConditionStateCollection,
			Collection<BCcDataId> aProtocolIdCollection,
			Collection<BCcDataId> aExcludedProtocolBaseConditionCarModelIdCollection,
			Collection<BCnCarModelType> aCarModelTypeCollection,
			BCnCarModelAttributeState aCarModelAttributeState,
			Boolean aSignificant,
			String aCarModelVersionCode,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelAttributeConditionMap,
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap,
			String aSearchPattern,
			boolean aOrderByCarModelSortOrder,
			Integer aRecordCount);

	/**
	 * Gets protocol base condition car model item
	 *
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolBaseConditionCarModelId protocol ase condition car model id
	 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
	 * @param aTransactionId identifier of the transaction
	 * @return item OTO
	 */
	BCiProtocolBaseConditionCarModelFlatItemOTO getProtocolBaseConditionCarModelItem(
			BCcDataId aProtocolBaseConditionId, BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			BCcDataId aTransactionId);

	/**
	 * Get list of currently filtered protocol base conditions
	 *
	 * @param aProtocolBaseConditionId identifier of the protocol base condition
	 * @param aTransactionId identifier of the transaction
	 * @param aDataFilter data filter
	 * @return protocol base condition list
	 */
	List<BCiProtocolBaseConditionCarModelFlatItemOTO> getProtocolBaseConditionCarModelItemList(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol base condition car models
	 *
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aTransactionId identifier of the transaction
	 * @param aDataFilter data filter
	 * @return total count of available protocol base condition car models
	 */
	Long getProtocolBaseConditionCarModelItemCount(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get protocol base condition car model version ist
	 *
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
	 * @param aDataFilter the data filter
	 * @return car model version list
	 */
	List<BCiCarModelVersionItemOTO> getProtocolBaseConditionCarModelVersionItemList(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get protocol base condition car model version item count
	 *
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
	 * @param aDataFilter data filter
	 * @return protocol base condition car model version item count
	 */
	Long getProtocolBaseConditionCarModelVersionItemCount(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			BCiDataFilterITO<?> aDataFilter);


	/* Protocol base condition car model transaction */

	/**
	 * Gets protocol base condition car model transaction EO
	 *
	 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
	 * @param aLockMode lock model
	 * @return protocol base condition car model transaction EO
	 */
	BCcProtocolBaseConditionCarModelTransactionEO getProtocolBaseConditionCarModelTransaction(
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			LockMode aLockMode);

	/**
	 * Finds protocol base condition car model transaction EO
	 *
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aTransactionId transaction id
	 * @return protocol base condition car model transaction EO
	 */
	BCcProtocolBaseConditionCarModelTransactionEO findProtocolBaseConditionCarModelTransaction(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Finds protocol base condition car model transaction EO
	 *
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aCarModelId car model id
	 * @param aTransactionId transaction id
	 * @return protocol base condition car model transaction EO
	 */
	BCcProtocolBaseConditionCarModelTransactionEO findProtocolBaseConditionCarModelTransaction(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Inserts protocol base condition car model transaction EO
	 *
	 * @param aProtocolBaseConditionCarModelTransactionEO EO to insert
	 * @return protocol base condition car model transaction EO
	 */
	BCcProtocolBaseConditionCarModelTransactionEO insertProtocolBaseConditionCarModelTransaction(BCcProtocolBaseConditionCarModelTransactionEO aProtocolBaseConditionCarModelTransactionEO);

	/**
	 * Deletes protocol base condition car model transaction EO
	 *
	 * @param aProtocolBaseConditionCarModelTransactionEO EO to delete
	 */
	void deleteProtocolBaseConditionCarModelTransaction(BCcProtocolBaseConditionCarModelTransactionEO aProtocolBaseConditionCarModelTransactionEO);

	/**
	 * Gets protocol base condition car model transactions
	 *
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aTransactionId transaction id
	 * @param aIsDeleted is deleted
	 * @return protocol base condition car model transaction list
	 */
	List<BCcProtocolBaseConditionCarModelTransactionEO> getProtocolBaseConditionCarModelTransactionList(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aTransactionId,
			Boolean aIsDeleted);

	/* Protocol base condition history */

	/**
	 * Gets the protocol base condition history
	 *
	 * @param aProtocolBaseConditionHistoryId the identifier of the protocol base condition history
	 * @param aLockMode The lock mode
	 * @return the record
	 */
	BCcProtocolBaseConditionHistoryEO getProtocolBaseConditionHistory(
			BCcDataId aProtocolBaseConditionHistoryId,
			LockMode aLockMode);

	/**
	 * Inserts new protocol base condition history
	 *
	 * @param aProtocolBaseConditionHistoryEO Protocol base condition history EO
	 * @return reloaded protocol base condition history
	 */
	BCcProtocolBaseConditionHistoryEO insertProtocolBaseConditionHistory(BCcProtocolBaseConditionHistoryEO aProtocolBaseConditionHistoryEO);

	/* Protocol base condition promo code history */

	/**
	 * Inserts new protocol base condition promo code history
	 *
	 * @param aProtocolBaseConditionPromoCodeHistoryEO Protocol base condition promo code history EO
	 * @return reloaded protocol base condition promo code history
	 */
	BCcProtocolBaseConditionPromoCodeHistoryEO insertProtocolBaseConditionPromoCodeHistory(BCcProtocolBaseConditionPromoCodeHistoryEO aProtocolBaseConditionPromoCodeHistoryEO);

	/* Protocol base condition option */

	/**
	 * Gets the protocol base condition option
	 *
	 * @param aProtocolBaseConditionOptionId Identifier of the protocol base condition option
	 * @param aLockMode the lock mode
	 * @return the protocol base condition option
	 */
	BCcProtocolBaseConditionOptionEO getProtocolBaseConditionOption(BCcDataId aProtocolBaseConditionOptionId, LockMode aLockMode);

	/**
	 * Inserts new protocol base condition option
	 *
	 * @param aProtocolBaseConditionOptionEO Protocol base condition option
	 * @return reloaded protocol base condition option
	 */
	BCcProtocolBaseConditionOptionEO insertProtocolBaseConditionOption(BCcProtocolBaseConditionOptionEO aProtocolBaseConditionOptionEO);

	/**
	 * Deletes protocol base condition option
	 *
	 * @param aProtocolBaseConditionOptionEO Protocol base condition option
	 */
	void deleteProtocolBaseConditionOption(BCcProtocolBaseConditionOptionEO aProtocolBaseConditionOptionEO);

	/**
	 * Get list of currently filtered protocol base condition options
	 *
	 * @param aProtocolBaseConditionId identifier of the protocol base condition
	 * @param aDataFilter data filter
	 * @return customer protocol base condition option list
	 */
	List<BCiProtocolBaseConditionOptionItemOTO> getProtocolBaseConditionOptionItemList(
			BCcDataId aProtocolBaseConditionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol base condition options
	 *
	 * @param aProtocolBaseConditionId identifier of the protocol base condition
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolBaseConditionOptionItemCount(BCcDataId aProtocolBaseConditionId, BCiDataFilterITO<?> aDataFilter);

	/* Protocol base condition tco*/

	/**
	 * Inserts protocol base condition tco
	 *
	 * @param aProtocolBaseConditionTcoEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolBaseConditionTcoEO insertProtocolBaseConditionTco(BCcProtocolBaseConditionTcoEO aProtocolBaseConditionTcoEO);

	/**
	 * Deletes protocol base condition tco data
	 *
	 * @param aProtocolBaseConditionTcoEO protocol base condition tco EO
	 */
	void deleteProtocolBaseConditionTco(BCcProtocolBaseConditionTcoEO aProtocolBaseConditionTcoEO);

	/* Protocol base condition ccb*/

	/**
	 * Inserts protocol base condition ccb
	 *
	 * @param aProtocolBaseConditionCcbEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolBaseConditionCcbEO insertProtocolBaseConditionCcb(BCcProtocolBaseConditionCcbEO aProtocolBaseConditionCcbEO);

	/**
	 * Deletes protocol base condition ccb data
	 *
	 * @param aProtocolBaseConditionCcbEO protocol base condition ccb EO
	 */
	void deleteProtocolBaseConditionCcb(BCcProtocolBaseConditionCcbEO aProtocolBaseConditionCcbEO);

	/* Protocol base condition leaser*/

	/**
	 * Inserts protocol base condition leaser
	 *
	 * @param aProtocolBaseConditionLeaserEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolBaseConditionLeaserEO insertProtocolBaseConditionLeaser(BCcProtocolBaseConditionLeaserEO aProtocolBaseConditionLeaserEO);

	/**
	 * Deletes protocol base condition leaser data
	 *
	 * @param aProtocolBaseConditionLeaserEO protocol base condition leaser EO
	 */
	void deleteProtocolBaseConditionLeaser(BCcProtocolBaseConditionLeaserEO aProtocolBaseConditionLeaserEO);

	/**
	 * Gets protocol base condition leaser list
	 *
	 * @param aLeaserCustomerId leaser customer id
	 * @return protocol base condition leaser list
	 */
	List<BCcProtocolBaseConditionLeaserEO> getProtocolBaseConditionLeaserList(
			BCcDataId aLeaserCustomerId);

	/**
	 * Gets protocol base condition leaser count
	 *
	 * @param aLeaserCustomerId leaser customer id
	 * @return protocol base condition leaser count
	 */
	Long getProtocolBaseConditionLeaserCount(BCcDataId aLeaserCustomerId);

	/* Scoring kpi  */

	/**
	 * @param aMarketID MarketID
	 * @param aScoringKpiType ScoringKpiTypeType
	 * @return scoringKpi
	 */
	BCcScoringKpiEO findScoringKpi(BCcDataId aMarketID, BCnScoringKpiType aScoringKpiType);

	/**
	 * @param aScoringKpiId The identifier of the Scoring Kpi
	 * @param aLockMode Lock mode
	 * @return Scoring Kpi
	 */
	BCcScoringKpiEO getScoringKpi(BCcDataId aScoringKpiId, LockMode aLockMode);

	/**
	 * @param aScoringKpiEO ScoringKpiEO
	 * @return inserted scoring kpi
	 */
	BCcScoringKpiEO insertScoringKpi(BCcScoringKpiEO aScoringKpiEO);

	/* Scoring kpi version */

	/**
	 * @param aScoringKpiVersionId The identifier of the Scoring Kpi Version
	 * @param aLockMode Lock mode
	 * @return Scoring Kpi Version
	 */
	BCcScoringKpiVersionEO getScoringKpiVersion(BCcDataId aScoringKpiVersionId, LockMode aLockMode);

	/**
	 * @param aScoringKpiVersionEO ScoringKpiVersionEO
	 * @return inserted New Version
	 */
	BCcScoringKpiVersionEO insertScoringKpiVersion(BCcScoringKpiVersionEO aScoringKpiVersionEO);

	/* Scoring kpi value */

	/**
	 * Fins current kpi value
	 *
	 * @param aMarketId market id
	 * @param aScoringKpiType kpi type
	 * @param aVolume volume
	 * @return current kpi value
	 */
	BCcScoringKpiValueEO findCurrentKpiValue(BCcDataId aMarketId, BCnScoringKpiType aScoringKpiType, int aVolume);

	/**
	 * @param aScoringKpiValueId ScoringKpiValueId
	 * @param aLockMode LockMode permission
	 * @return ScoringKpiValue
	 */
	BCcScoringKpiValueEO getScoringKpiValue(BCcDataId aScoringKpiValueId, LockMode aLockMode);

	/**
	 * @param aScoringKpiValueEO ScoringKpiValueEO
	 * @return inserted Scoring Kpi Value
	 */
	BCcScoringKpiValueEO insertScoringKpiValue(BCcScoringKpiValueEO aScoringKpiValueEO);

	/**
	 * Get list of currently filtered ScoringKpiValues
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return ScoringKpiValue list
	 */
	List<BCiScoringKpiValueItemOTO> getScoringKpiValueItemList(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get count of currently filtered ScoringKpiValues
	 *
	 * @param aMarketCondition the market condition
	 * @param aDataFilter the data filter
	 * @return Count of Scoring Kpi Values
	 */
	Long getScoringKpiValueItemCount(BCiMarketCondition aMarketCondition, BCiDataFilterITO<?> aDataFilter);


	/* Scoring group */

	/**
	 * Gets scoring group
	 *
	 * @param aScoringGroupId scoring group id
	 * @param aLockMode lock mode
	 * @return scoring group
	 */
	BCcScoringGroupEO getScoringGroup(BCcDataId aScoringGroupId, LockMode aLockMode);

	/**
	 * Inserts scoring group
	 *
	 * @param aScoringGroupEO scoring group EO
	 * @return reloaded scoring group
	 */
	BCcScoringGroupEO insertScoringGroup(BCcScoringGroupEO aScoringGroupEO);

	/**
	 * Deletes scoring group data
	 *
	 * @param aScoringGroupEO scoring group EO
	 */
	void deleteScoringGroup(BCcScoringGroupEO aScoringGroupEO);

	/**
	 * Resolves whether the scoring group is referenced or not
	 *
	 * @param aScoringGroupId Identifier of the scoring group
	 * @return <code>true</code> if the scoring group is referenced or not
	 */
	boolean resolveIsScoringGroupReferenced(BCcDataId aScoringGroupId);

	/**
	 * Scoring group list
	 *
	 * @param aMarketId the market id
	 * @param aMandantId the mandant id
	 * @param aMarketMandantIdCollection market mandant id collection
	 * @param aIsAutomaticScoringAllowed is automatic scoring allowed
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @param aSolicitationOrder solicitation order
	 * @param aScoringGroupStateCollection states
	 * @return scoring group list
	 */
	List<BCcScoringGroupEO> getScoringGroupList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Collection<BCcDataId> aMarketMandantIdCollection,
			Boolean aIsAutomaticScoringAllowed,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			Integer aSolicitationOrder,
			Collection<BCnScoringGroupState> aScoringGroupStateCollection);

	/**
	 * Gets scoring group ids
	 *
	 * @param aIsAutomaticScoringAllowed is automatic scoring allowed
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @param aProtocolSolicitationAnalysisKpiExist analysis kpi exists
	 * @param aScoringGroupStateCollection states
	 * @return scoring group id list
	 */
	List<BCcDataId> getScoringGroupIdList(
			Boolean aIsAutomaticScoringAllowed,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			Boolean aProtocolSolicitationAnalysisKpiExist,
			Collection<BCnScoringGroupState> aScoringGroupStateCollection);

	/**
	 * Get list of currently filtered scoring groups
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter the data filter
	 * @return the scoring group list
	 */
	List<BCiScoringGroupItemOTO> getScoringGroupItemList(
			BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available scoring groups
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getScoringGroupItemCount(
			BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

	/* Scoring group change request */

	/**
	 * Gets scoring group change request
	 *
	 * @param aScoringGroupChangeRequestId scoring group change request id
	 * @param aLockMode lock mode
	 * @return scoring group change request
	 */
	BCcScoringGroupChangeRequestEO getScoringGroupChangeRequest(BCcDataId aScoringGroupChangeRequestId, LockMode aLockMode);

	/**
	 * Inserts scoring group change request
	 *
	 * @param aScoringGroupChangeRequestEO scoring group change request EO
	 * @return reloaded scoring group change request
	 */
	BCcScoringGroupChangeRequestEO insertScoringGroupChangeRequest(BCcScoringGroupChangeRequestEO aScoringGroupChangeRequestEO);

	/**
	 * Gets scoring group change request list
	 *
	 * @param aScoringGroupId scoring group id
	 * @param aScoringGroupChangeRequestStateCollection scoring group change request state collection
	 * @return scoring group change requests
	 */
	List<BCcScoringGroupChangeRequestEO> getScoringGroupChangeRequestList(
			BCcDataId aScoringGroupId,
			Collection<BCnScoringGroupChangeRequestState> aScoringGroupChangeRequestStateCollection);

	/* Scoring group change request car model */

	/**
	 * Gets scoring group change request car model
	 *
	 * @param aScoringGroupChangeRequestCarModelId scoring group change request car model id
	 * @param aLockMode lock mode
	 * @return scoring group change request car model
	 */
	BCcScoringGroupChangeRequestCarModelEO getScoringGroupChangeRequestCarModel(
			BCcDataId aScoringGroupChangeRequestCarModelId,
			LockMode aLockMode);

	/**
	 * Gets scoring group change request car model
	 *
	 * @param aScoringGroupChangeRequestId scoring group change request id
	 * @param aScoringGroupProtocolTypeId scoring group protocol type id
	 * @param aCarModelId car model id
	 * @return the scoring group change request car model
	 */
	BCcScoringGroupChangeRequestCarModelEO findScoringGroupChangeRequestCarModel(
			BCcDataId aScoringGroupChangeRequestId,
			BCcDataId aScoringGroupProtocolTypeId,
			BCcDataId aCarModelId);

	/**
	 * Inserts scoring group change request car model
	 *
	 * @param aScoringGroupChangeRequestCarModelEO scoring group change request car model EO
	 * @return reloaded scoring group change request car model
	 */
	BCcScoringGroupChangeRequestCarModelEO insertScoringGroupChangeRequestCarModel(
			BCcScoringGroupChangeRequestCarModelEO aScoringGroupChangeRequestCarModelEO);

	/**
	 * Deletes scoring group change request car model data
	 *
	 * @param aScoringGroupChangeRequestCarModelEO scoring group change request car model EO
	 */
	void deleteScoringGroupChangeRequestCarModel(BCcScoringGroupChangeRequestCarModelEO aScoringGroupChangeRequestCarModelEO);

	/**
	 * Gets scoring group car model item list.
	 *
	 * @param aScoringGroupId scoring group id
	 * @param aReferenceDate reference date
	 * @param aScoringGroupCarModelFieldDefinitionList ScoringGroupCarModelFieldDefinitionList
	 * @param aDataFilter DataFilter
	 * @return the scoring group car model item list
	 */
	List<BCiScoringGroupCarModelItemOTO> getScoringGroupCarModelItemList(
			BCcDataId aScoringGroupId,
			Date aReferenceDate,
			List<BCiScoringGroupCarModelFieldDefinition> aScoringGroupCarModelFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets scoring group car model item count.
	 *
	 * @param aScoringGroupId scoring group id
	 * @param aReferenceDate reference date
	 * @param aScoringGroupCarModelFieldDefinitionList ScoringGroupCarModelFieldDefinitionList
	 * @param aDataFilter DataFilter
	 * @return the scoring group car model item list
	 */
	Long getScoringGroupCarModelItemCount(
			BCcDataId aScoringGroupId,
			Date aReferenceDate,
			List<BCiScoringGroupCarModelFieldDefinition> aScoringGroupCarModelFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/* Scoring group protocol type */

	/**
	 * Gets scoring group protocol type
	 *
	 * @param aScoringGroupProtocolTypeId scoring group protocol type id
	 * @param aLockMode lock mode
	 * @return scoring group protocol type
	 */
	BCcScoringGroupProtocolTypeEO getScoringGroupProtocolType(BCcDataId aScoringGroupProtocolTypeId, LockMode aLockMode);

	/**
	 * Inserts scoring group protocol type
	 *
	 * @param aScoringGroupProtocolTypeEO scoring group protocol type EO
	 * @return reloaded scoring group protocol type
	 */
	BCcScoringGroupProtocolTypeEO insertScoringGroupProtocolType(BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO);

	/**
	 * Deletes scoring group protocol type
	 *
	 * @param aScoringGroupProtocolTypeEO scoring group protocol type
	 */
	void deleteScoringGroupProtocolType(BCcScoringGroupProtocolTypeEO aScoringGroupProtocolTypeEO);

	/* Scoring group protocol base condition */

	/**
	 * Gets scoring group protocol base condition
	 *
	 * @param aScoringGroupProtocolBaseConditionId scoring group protocol base condition id
	 * @param aLockMode lock mode
	 * @return scoring group
	 */
	BCcScoringGroupProtocolBaseConditionEO getScoringGroupProtocolBaseCondition(
			BCcDataId aScoringGroupProtocolBaseConditionId,
			LockMode aLockMode);

	/**
	 * Inserts scoring group protocol base condition
	 *
	 * @param aScoringGroupProtocolBaseConditionEO scoring group protocol base condition EO
	 * @return reloaded scoring group base condition
	 */
	BCcScoringGroupProtocolBaseConditionEO insertScoringGroupProtocolBaseCondition(BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseConditionEO);

	/**
	 * Deletes scoring group protocol base condition
	 *
	 * @param aScoringGroupProtocolBaseConditionEO scoring group protocol base condition
	 */
	void deleteScoringGroupProtocolBaseCondition(BCcScoringGroupProtocolBaseConditionEO aScoringGroupProtocolBaseConditionEO);

	/**
	 * Gets protocol authorization car model list
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aProtocolTypeIdCollection protocol type id collection
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aIsLastForProtocolType is protocol base condition the last for protocol type
	 * @return scoring group protocol base condition list
	 */
	List<BCcScoringGroupProtocolBaseConditionEO> getScoringGroupProtocolBaseConditionList(
			BCcDataId aScoringGroupId,
			Collection<BCcDataId> aProtocolTypeIdCollection,
			BCcDateRange aValidSince,
			BCcDateRange aValidUntil,
			Boolean aIsLastForProtocolType);

	/* Scoring group history */

	/**
	 * Inserts scoring group history EO
	 *
	 * @param aScoringGroupHistory scoring group history EO to insert
	 * @return reloaded scoring group  history (redundant - EO is reloaded automatically)
	 */
	BCcScoringGroupHistoryEO insertScoringGroupHistory(BCcScoringGroupHistoryEO aScoringGroupHistory);

	/* Scoring group history */

	/**
	 * Inserts scoring group protocol type history EO
	 *
	 * @param aScoringGroupProtocolTypeHistory scoring group protocol type history EO to insert
	 * @return reloaded scoring group protocol type history (redundant - EO is reloaded automatically)
	 */
	BCcScoringGroupProtocolTypeHistoryEO insertScoringGroupProtocolTypeHistory(BCcScoringGroupProtocolTypeHistoryEO aScoringGroupProtocolTypeHistory);

	/* Protocol mass operation */

	/**
	 * Finds protocol mass operation
	 *
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolMassOperationType operation type
	 * @return protocol mass operation
	 */
	BCcProtocolMassOperationEO findProtocolMassOperationInOpenState(
			BCcDataId aProtocolBaseConditionId,
			BCnProtocolMassOperationType aProtocolMassOperationType);

	/**
	 * Finds protocol mass operation
	 *
	 * @param aProtocolMassOperationId protocol mass operation
	 * @return protocol mass operation
	 */
	BCcProtocolMassOperationEO findProtocolMassOperation(BCcDataId aProtocolMassOperationId);

	/**
	 * Gets protocol mass operation
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aLockMode lock mode
	 * @return protocol mass operation
	 */
	BCcProtocolMassOperationEO getProtocolMassOperation(BCcDataId aProtocolMassOperationId, LockMode aLockMode);

	/**
	 * Inserts protocol mass operation
	 *
	 * @param aProtocolMassOperationEO protocol mass operation
	 * @return protocol mass operation
	 */
	BCcProtocolMassOperationEO insertProtocolMassOperation(BCcProtocolMassOperationEO aProtocolMassOperationEO);

	/**
	 * Deletes protocol mass operation
	 *
	 * @param aProtocolMassOperationEO protocol mass operation
	 */
	void deleteProtocolMassOperation(BCcProtocolMassOperationEO aProtocolMassOperationEO);

	/**
	 * Gets protocol mass operation id list
	 *
	 * @param aMarketId the identifier of the market
	 * @param aOperationStateCollection operation state collection
	 * @param aOutdatedModificationDescriptorExist outdated modification descriptors
	 * @param aMinimalProtocolMassOperationId minimal protocol mass operation
	 * @param aRecordCount record count
	 * @return protocol mass operation id list
	 */
	List<BCcDataId> getProtocolMassOperationIdList(
			BCcDataId aMarketId,
			Collection<BCnProtocolMassOperationState> aOperationStateCollection,
			Boolean aOutdatedModificationDescriptorExist,
			BCcDataId aMinimalProtocolMassOperationId,
			Integer aRecordCount);

	/**
	 * Gets protocol mass operation list
	 *
	 * @param aProtocolMassOperationIdList protocol mass operation id list
	 * @return protocol mass operation list
	 */
	List<BCcProtocolMassOperationEO> getProtocolMassOperationList(List<BCcDataId> aProtocolMassOperationIdList);

	/**
	 * Gets the list of transactions connected to the given protocol mass operation
	 *
	 * @param aProtocolMassOperationId the identifier of protocol mass operation id
	 * @return the list of protocol mass operation transactions
	 */
	List<BCcTransactionEO> getProtocolMassOperationTransactionList(BCcDataId aProtocolMassOperationId);

	/**
	 * Inserts protocol mass operation market mandant
	 *
	 * @param aProtocolMassOperationMarketMandantEO protocol mass operation market mandant
	 * @return protocol mass operation market mandant
	 */
	BCcProtocolMassOperationMarketMandantEO insertProtocolMassOperationMarketMandant(
			BCcProtocolMassOperationMarketMandantEO aProtocolMassOperationMarketMandantEO);

	/**
	 * Deletes protocol mass operation market mandant
	 *
	 * @param aProtocolMassOperationMarketMandantEO protocol mass operation market mandant
	 */
	void deleteProtocolMassOperationMarketMandant(BCcProtocolMassOperationMarketMandantEO aProtocolMassOperationMarketMandantEO);

	/**
	 * Gets customer protocol mass creation
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aLockMode lock mode
	 * @return customer protocol mass creation
	 */
	BCcCustomerProtocolMassCreationEO getCustomerProtocolMassCreation(BCcDataId aProtocolMassOperationId, LockMode aLockMode);

	/**
	 * Inserts customer protocol mass creation
	 *
	 * @param aCustomerProtocolMassCreationEO customer protocol mass creation
	 * @return customer protocol mass creation
	 */
	BCcCustomerProtocolMassCreationEO insertCustomerProtocolMassCreation(BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO);

	/**
	 * Deletes customer protocol mass creation
	 *
	 * @param aCustomerProtocolMassCreationEO customer protocol mass creation
	 */
	void deleteCustomerProtocolMassCreation(BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO);

	/**
	 * Gets customer protocol mass creation market mandant
	 *
	 * @param aCustomerProtocolMassCreationMarketMandantId customer protocol mass creation market mandant id
	 * @param aLockMode lock mode
	 * @return customer protocol mass creation market mandant
	 */
	BCcCustomerProtocolMassCreationMarketMandantEO getCustomerProtocolMassCreationMarketMandant(
			BCcDataId aCustomerProtocolMassCreationMarketMandantId,
			LockMode aLockMode);

	/**
	 * Inserts customer protocol mass creation market mandant
	 *
	 * @param aCustomerProtocolMassCreationMarketMandantEO customer protocol mass creation market mandant
	 * @return customer protocol mass creation market mandant
	 */
	BCcCustomerProtocolMassCreationMarketMandantEO insertCustomerProtocolMassCreationMarketMandant(
			BCcCustomerProtocolMassCreationMarketMandantEO aCustomerProtocolMassCreationMarketMandantEO);

	/**
	 * Deletes customer protocol mass creation market mandant
	 *
	 * @param aCustomerProtocolMassCreationMarketMandantEO customer protocol mass creation market mandant
	 */
	void deleteCustomerProtocolMassCreationMarketMandant(BCcCustomerProtocolMassCreationMarketMandantEO aCustomerProtocolMassCreationMarketMandantEO);

	/**
	 * Gets customer protocol mass creation promo code
	 *
	 * @param aCustomerProtocolMassCreationPromoCodeId customer protocol mass creation promo code id
	 * @param aLockMode lock mode
	 * @return customer protocol mass creation promo code
	 */
	BCcCustomerProtocolMassCreationPromoCodeEO getCustomerProtocolMassCreationPromoCode(
			BCcDataId aCustomerProtocolMassCreationPromoCodeId,
			LockMode aLockMode);

	/**
	 * Inserts customer protocol mass creation promo code
	 *
	 * @param aCustomerProtocolMassCreationPromoCodeEO customer protocol mass creation promo code
	 * @return customer protocol mass creation promo code
	 */
	BCcCustomerProtocolMassCreationPromoCodeEO insertCustomerProtocolMassCreationPromoCode(BCcCustomerProtocolMassCreationPromoCodeEO aCustomerProtocolMassCreationPromoCodeEO);

	/**
	 * Deletes customer protocol mass creation promo code
	 *
	 * @param aCustomerProtocolMassCreationPromoCodeEO customer protocol mass creation promo code
	 */
	void deleteCustomerProtocolMassCreationPromoCode(BCcCustomerProtocolMassCreationPromoCodeEO aCustomerProtocolMassCreationPromoCodeEO);

	/**
	 * Gets protocol update mass operation
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aLockMode lock mode
	 * @return protocol update mass operation
	 */
	BCcProtocolUpdateMassModificationEO getProtocolUpdateMassModification(BCcDataId aProtocolMassOperationId, LockMode aLockMode);

	/**
	 * Inserts protocol update mass operation
	 *
	 * @param aProtocolUpdateMassModificationEO protocol update mass operation
	 * @return protocol update mass operation
	 */
	BCcProtocolUpdateMassModificationEO insertProtocolUpdateMassModification(BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO);

	/**
	 * Deletes protocol update mass operation
	 *
	 * @param aProtocolUpdateMassModificationEO protocol update mass operation
	 */
	void deleteProtocolUpdateMassModification(BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO);

	/**
	 * Gets protocol mass modification car model
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aLockMode lock mode
	 * @return protocol mass modification car model
	 */
	BCcProtocolMassModificationCarModelEO getProtocolMassModificationCarModel(
			BCcDataId aProtocolMassModificationCarModelId,
			LockMode aLockMode);

	/**
	 * Inserts protocol mass modification car model
	 *
	 * @param aProtocolMassModificationCarModelEO protocol mass modification car model
	 * @return protocol mass modification car model
	 */
	BCcProtocolMassModificationCarModelEO insertProtocolMassModificationCarModel(BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO);

	/**
	 * Deletes protocol mass modification car model
	 *
	 * @param aProtocolMassModificationCarModelEO protocol mass modification car model
	 */
	void deleteProtocolMassModificationCarModel(BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO);

	/**
	 * Gets protocol mass modification car model item
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return protocol mass modification car model flat item OTO
	 */
	BCiProtocolMassModificationCarModelFlatItemOTO getProtocolMassModificationCarModelFlatItem(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Gets protocol mass modification car model flat item list
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 * @param aDataFilter data filter
	 * @return protocol mass modification car model flat item list
	 */
	List<BCiProtocolMassModificationCarModelFlatItemOTO> getProtocolMassModificationCarModelFlatItemList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets protocol mass modification car model flat item count
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 * @param aDataFilter data filter
	 * @return protocol mass modification car model flat item count
	 */
	Long getProtocolMassModificationCarModelFlatItemCount(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Finds BCcProtocolMassModificationCarModelTransactionEO
	 *
	 * @param aProtocolMassModificationCarModelId id
	 * @param aTransactionId id
	 * @return BCcProtocolMassModificationCarModelTransactionEO
	 */
	BCcProtocolMassModificationCarModelTransactionEO findProtocolMassModificationCarModelTransaction(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Inserts new protocol mass modification car model transaction
	 *
	 * @param aProtocolMassModificationCarModelTransactionEO protocol mass modification car model transaction EO
	 * @return reloaded protocol mass modification car model transaction
	 */
	BCcProtocolMassModificationCarModelTransactionEO insertProtocolMassModificationCarModelTransaction(
			BCcProtocolMassModificationCarModelTransactionEO aProtocolMassModificationCarModelTransactionEO);

	/**
	 * Deletes BCcProtocolMassModificationCarModelTransactionEO
	 *
	 * @param aProtocolMassModificationCarModelTransactionEO eo to delete
	 */
	void deleteProtocolMassModificationCarModelTransaction(BCcProtocolMassModificationCarModelTransactionEO aProtocolMassModificationCarModelTransactionEO);

	/**
	 * Inserts protocol mass modification car model discount reference
	 *
	 * @param aProtocolMassModificationCarModelDiscountReferenceEO protocol mass modification car model discount reference  EO
	 * @return inserted EO
	 */
	BCcProtocolMassModificationCarModelDiscountReferenceEO insertProtocolMassModificationCarModelDiscountReference(
			BCcProtocolMassModificationCarModelDiscountReferenceEO aProtocolMassModificationCarModelDiscountReferenceEO);

	/**
	 * Deletes protocol mass modification car model discount reference
	 *
	 * @param aProtocolMassModificationCarModelDiscountReferenceEO protocol mass modification car model discount reference
	 */
	void deleteProtocolMassModificationCarModelDiscountReference(
			BCcProtocolMassModificationCarModelDiscountReferenceEO aProtocolMassModificationCarModelDiscountReferenceEO);
	
	/**
	 * Gets protocol Mass modification car model transaction list
	 *
	 * @param aProtocolMassOperationId id
	 * @param aTransactionId id
	 * @return protocol Mass modification car model transaction list
	 */
	List<BCcProtocolMassModificationCarModelTransactionEO> getProtocolMassModificationCarModelTransactionList(
			@NotNull BCcDataId aProtocolMassOperationId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Inserts protocol mass modification car model discount reference transaction
	 *
	 * @param aProtocolMassModificationCarModelDiscountReferenceTransactionEO protocol mass modification car model discount reference transaction EO
	 * @return inserted EO
	 */
	BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO insertProtocolMassModificationCarModelDiscountReferenceTransaction(
			BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO aProtocolMassModificationCarModelDiscountReferenceTransactionEO);

	/**
	 * Deletes protocol mass modification car model discount reference transaction
	 *
	 * @param aProtocolMassModificationCarModelDiscountReferenceTransactionEO protocol mass modification car model discount reference transaction
	 */
	void deleteProtocolMassModificationCarModelDiscountReferenceTransaction(
			BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO aProtocolMassModificationCarModelDiscountReferenceTransactionEO);

	/**
	 * Gets list of protocol mass modification car model discount reference transaction
	 *
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @return list of protocol mass modification car model discount reference transaction
	 */
	List<BCcProtocolMassModificationCarModelDiscountReferenceTransactionEO> getProtocolMassModificationCarModelDiscountReferenceTransactionList(
			BCcDataId aProtocolMassModificationCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Gets BCcProtocolModificationDescriptorCarModelEO
	 *
	 * @param aProtocolModificationDescriptorCarModelId id
	 * @param aLockMode lockmode
	 * @return BCcProtocolModificationDescriptorCarModelEO
	 */
	BCcProtocolModificationDescriptorCarModelEO getProtocolModificationDescriptorCarModel(
			BCcDataId aProtocolModificationDescriptorCarModelId,
			LockMode aLockMode);

	/**
	 * inserts BCcProtocolModificationDescriptorCarModelEO
	 *
	 * @param aProtocolModificationDescriptorCarModelEO BCcProtocolModificationDescriptorCarModelEO
	 * @return reloaded BCcProtocolModificationDescriptorCarModelEO
	 */
	BCcProtocolModificationDescriptorCarModelEO insertProtocolModificationDescriptorCarModel(
			BCcProtocolModificationDescriptorCarModelEO aProtocolModificationDescriptorCarModelEO);

	/**
	 * Deletes BCcProtocolModificationDescriptorCarModelEO
	 *
	 * @param aProtocolModificationDescriptorCarModelEO BCcProtocolModificationDescriptorCarModelEO
	 */
	void deleteProtocolModificationDescriptorCarModel(BCcProtocolModificationDescriptorCarModelEO aProtocolModificationDescriptorCarModelEO);

	/**
	 * Gets protocol add leaser mass operation
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aLockMode lock mode
	 * @return protocol add leaser mass operation
	 */
	BCcProtocolAddLeaserMassModificationEO getProtocolAddLeaserMassModification(BCcDataId aProtocolMassOperationId, LockMode aLockMode);

	/**
	 * Inserts protocol add leaser mass operation
	 *
	 * @param aProtocolAddLeaserMassModificationEO protocol add leaser mass operation
	 * @return protocol add leaser mass operation
	 */
	BCcProtocolAddLeaserMassModificationEO insertProtocolAddLeaserMassModification(BCcProtocolAddLeaserMassModificationEO aProtocolAddLeaserMassModificationEO);

	/**
	 * Deletes protocol add leaser mass operation
	 *
	 * @param aProtocolAddLeaserMassModificationEO protocol add leaser mass operation
	 */
	void deleteProtocolAddLeaserMassModification(BCcProtocolAddLeaserMassModificationEO aProtocolAddLeaserMassModificationEO);

	/**
	 * Inserts protocol mass modification leaser
	 *
	 * @param aProtocolMassModificationLeaserEO protocol mass modification leaser
	 * @return protocol mass modification leaser
	 */
	BCcProtocolMassModificationLeaserEO insertProtocolMassModificationLeaser(BCcProtocolMassModificationLeaserEO aProtocolMassModificationLeaserEO);

	/**
	 * Deletes protocol mass modification leaser
	 *
	 * @param aProtocolMassModificationLeaserEO protocol mass modification leaser
	 */
	void deleteProtocolMassModificationLeaser(BCcProtocolMassModificationLeaserEO aProtocolMassModificationLeaserEO);

	/**
	 * Gets protocol validity update mass operation
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aLockMode lock mode
	 * @return protocol validity update mass operation
	 */
	BCcProtocolValidityUpdateMassModificationEO getProtocolValidityUpdateMassModification(
			BCcDataId aProtocolMassOperationId,
			LockMode aLockMode);

	/**
	 * Inserts protocol validity update mass operation
	 *
	 * @param aProtocolValidityUpdateMassModificationEO protocol validity update mass operation
	 * @return protocol validity update mass operation
	 */
	BCcProtocolValidityUpdateMassModificationEO insertProtocolValidityUpdateMassModification(BCcProtocolValidityUpdateMassModificationEO aProtocolValidityUpdateMassModificationEO);

	/**
	 * Deletes protocol validity update mass operation
	 *
	 * @param aProtocolValidityUpdateMassModificationEO protocol validity update mass operation
	 */
	void deleteProtocolValidityUpdateMassModification(BCcProtocolValidityUpdateMassModificationEO aProtocolValidityUpdateMassModificationEO);

	/**
	 * Gets protocol mass operation item list
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolMassOperationStateCollection mass operation state collection
	 * @param aProtocolMassOperationTypeCollection mass operation type collection
	 * @param aDataFilter data filter
	 * @return protocol mass operation item list
	 */
	List<BCiProtocolMassOperationItemOTO> getProtocolMassOperationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolBaseConditionId,
			Collection<BCnProtocolMassOperationState> aProtocolMassOperationStateCollection,
			Collection<BCnProtocolMassOperationType> aProtocolMassOperationTypeCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets protocol mass operation item count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolMassOperationStateCollection mass operation state collection
	 * @param aProtocolMassOperationTypeCollection mass operation type collection
	 * @param aDataFilter data filter
	 * @return protocol mass operation item count
	 */
	Long getProtocolMassOperationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolBaseConditionId,
			Collection<BCnProtocolMassOperationState> aProtocolMassOperationStateCollection,
			Collection<BCnProtocolMassOperationType> aProtocolMassOperationTypeCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return state map
	 */
	Map<BCnProtocolOperationDataConsistencyState, Long> getProtocolDescriptorDataConsistencyStateMap(BCcDataId aProtocolMassOperationId);

	/**
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return state map
	 */
	Map<BCnProtocolOperationExecutionState, Long> getProtocolDescriptorExecutionStateMap(BCcDataId aProtocolMassOperationId);

	/* Protocol creation descriptor */

	/**
	 * Gets protocol creation descriptor
	 *
	 * @param aProtocolCreationDescriptorId protocol creation descriptor id
	 * @param aLockMode lock mode
	 * @return protocol mass operation
	 */
	BCcProtocolCreationDescriptorEO getProtocolCreationDescriptor(BCcDataId aProtocolCreationDescriptorId, LockMode aLockMode);

	/**
	 * Inserts protocol creation descriptor
	 *
	 * @param aProtocolCreationDescriptorEO protocol creation descriptor
	 * @return protocol creation descriptor
	 */
	BCcProtocolCreationDescriptorEO insertProtocolCreationDescriptor(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	/**
	 * Deletes protocol creation descriptor
	 *
	 * @param aProtocolCreationDescriptorEO protocol creation descriptor
	 */
	void deleteProtocolCreationDescriptor(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO);

	/**
	 * Protocol creation descriptor list
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aMarketMandantId market mandant id
	 * @param aCustomerNationalIdent customer national ident
	 * @param aProtocolCreationDescriptorIdCollection protocol creation descriptor id collection
	 * @param aLockMode lock mode
	 * @return protocol creation descriptor list
	 */
	List<BCcProtocolCreationDescriptorEO> getProtocolCreationDescriptorList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aMarketMandantId,
			String aCustomerNationalIdent,
			Collection<BCcDataId> aProtocolCreationDescriptorIdCollection,
			LockMode aLockMode);

	/**
	 * Gets protocol creation descriptor count
	 *
	 * @param aProtocolMassOperationId identifier of the mass operation id
	 * @param aIsOutdated the modification descriptor data is outdated
	 * @param aExcludedProtocolOperationDataConsistencyStateCollection excluded data consistency state collection
	 * @return protocol modification descriptor count
	 */
	Long getProtocolCreationDescriptorCount(
			BCcDataId aProtocolMassOperationId,
			Boolean aIsOutdated,
			Collection<BCnProtocolOperationDataConsistencyState> aExcludedProtocolOperationDataConsistencyStateCollection);

	/**
	 * Gets protocol creation descriptor item list
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aDataFilter the data filter
	 * @return protocol creation descriptor list
	 */
	List<BCiProtocolCreationDescriptorItemOTO> getProtocolCreationDescriptorItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets count of protocol creation descriptor items
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolMassOperationId mass operation ID
	 * @param aDataFilter the data filter
	 * @return number of protocol creation descriptor items
	 */
	Long getProtocolCreationDescriptorItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets protocol operation descriptor item list
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aDataFilter data filter
	 * @return protocol operation descriptor item list
	 */
	List<BCiProtocolOperationDescriptorItemOTO> getProtocolOperationDescriptorItemList(
			BCcDataId aProtocolMassOperationId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets protocol operation descriptor item count
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aDataFilter data filter
	 * @return protocol operation descriptor item count
	 */
	Long getProtocolOperationDescriptorItemCount(BCcDataId aProtocolMassOperationId, BCiDataFilterITO<?> aDataFilter);


	/* Protocol creation descriptor promo code */

	/**
	 * Inserts protocol creation descriptor promo code
	 *
	 * @param aProtocolCreationDescriptorPromoCodeEO protocol creation descriptor promo code
	 * @return protocol creation descriptor promo code
	 */
	BCcProtocolCreationDescriptorPromoCodeEO insertProtocolCreationDescriptorPromoCode(BCcProtocolCreationDescriptorPromoCodeEO aProtocolCreationDescriptorPromoCodeEO);

	/**
	 * Deletes protocol creation descriptor promo code
	 *
	 * @param aProtocolCreationDescriptorPromoCodeEO protocol creation descriptor promo code
	 */
	void deleteProtocolCreationDescriptorPromoCode(BCcProtocolCreationDescriptorPromoCodeEO aProtocolCreationDescriptorPromoCodeEO);

	/* Protocol creation descriptor dealer */

	/**
	 * Inserts protocol creation descriptor dealer
	 *
	 * @param aProtocolCreationDescriptorDealerEO protocol creation descriptor dealer
	 * @return protocol creation descriptor dealer
	 */
	BCcProtocolCreationDescriptorDealerEO insertProtocolCreationDescriptorDealer(BCcProtocolCreationDescriptorDealerEO aProtocolCreationDescriptorDealerEO);

	/**
	 * Deletes protocol creation descriptor dealer
	 *
	 * @param aProtocolCreationDescriptorDealerEO protocol creation descriptor dealer
	 */
	void deleteProtocolCreationDescriptorDealer(BCcProtocolCreationDescriptorDealerEO aProtocolCreationDescriptorDealerEO);

	/* Protocol creation descriptor leaser */

	/**
	 * Inserts protocol creation descriptor leaser
	 *
	 * @param aProtocolCreationDescriptorLeaserEO protocol creation descriptor leaser
	 * @return protocol creation descriptor leaser
	 */
	BCcProtocolCreationDescriptorLeaserEO insertProtocolCreationDescriptorLeaser(BCcProtocolCreationDescriptorLeaserEO aProtocolCreationDescriptorLeaserEO);

	/**
	 * Deletes protocol creation descriptor leaser
	 *
	 * @param aProtocolCreationDescriptorLeaserEO protocol creation descriptor leaser
	 */
	void deleteProtocolCreationDescriptorLeaser(BCcProtocolCreationDescriptorLeaserEO aProtocolCreationDescriptorLeaserEO);

	/* Protocol operation descriptor message */

	/**
	 * Inserts protocol operation descriptor message
	 *
	 * @param aProtocolOperationDescriptorMessageEO protocol operation descriptor message
	 * @return protocol operation descriptor message
	 */
	BCcProtocolOperationDescriptorMessageEO insertProtocolOperationDescriptorMessage(BCcProtocolOperationDescriptorMessageEO aProtocolOperationDescriptorMessageEO);

	/**
	 * Deletes protocol operation descriptor message
	 *
	 * @param aProtocolOperationDescriptorMessageEO protocol operation descriptor message
	 */
	void deleteProtocolOperationDescriptorMessage(BCcProtocolOperationDescriptorMessageEO aProtocolOperationDescriptorMessageEO);

	/* Protocol operation descriptor message parameter */

	/**
	 * Inserts protocol operation descriptor message parameter
	 *
	 * @param aProtocolOperationDescriptorMessageParameterEO protocol operation descriptor message parameter
	 * @return protocol operation descriptor message parameter
	 */
	BCcProtocolOperationDescriptorMessageParameterEO insertProtocolOperationDescriptorMessageParameter(
			BCcProtocolOperationDescriptorMessageParameterEO aProtocolOperationDescriptorMessageParameterEO);

	/**
	 * Deletes protocol operation descriptor message parameter
	 *
	 * @param aProtocolOperationDescriptorMessageParameterEO protocol operation descriptor message parameter
	 */
	void deleteProtocolOperationDescriptorMessageParameter(BCcProtocolOperationDescriptorMessageParameterEO aProtocolOperationDescriptorMessageParameterEO);

	/* Protocol modification descriptor */

	/**
	 * Gets BCcProtocolModificationDescriptorEO
	 *
	 * @param aProtocolModificationDescriptorId id
	 * @param aLockMode lock mode
	 * @return BCcProtocolModificationDescriptorEO
	 */
	BCcProtocolModificationDescriptorEO getProtocolModificationDescriptor(
			BCcDataId aProtocolModificationDescriptorId,
			LockMode aLockMode);

	/**
	 * Finds BCcProtocolModificationDescriptorEO
	 *
	 * @param aProtocolModificationDescriptorId id
	 * @param aLockMode lock mode (optional)
	 * @return BCcProtocolModificationDescriptorEO
	 */
	BCcProtocolModificationDescriptorEO findProtocolModificationDescriptor(BCcDataId aProtocolModificationDescriptorId, LockMode aLockMode);

	/**
	 * Inserts BCcProtocolModificationDescriptorEO
	 *
	 * @param aProtocolModificationDescriptorEO new EO
	 * @return reloaded BCcProtocolModificationDescriptorEO
	 */
	BCcProtocolModificationDescriptorEO insertProtocolModificationDescriptor(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO);

	/**
	 * Deletes BCcProtocolModificationDescriptorEO
	 *
	 * @param aProtocolModificationDescriptorEO eo to delete
	 */
	void deleteProtocolModificationDescriptor(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO);

	/**
	 * Gets protocol modification descriptor eo list
	 *
	 * @param aProtocolModificationDescriptorIdCollection id collection
	 * @return protocol modification descriptor eo list
	 */
	List<BCcProtocolModificationDescriptorEO> getProtocolModificationDescriptorList(
			Collection<BCcDataId> aProtocolModificationDescriptorIdCollection);

	/**
	 * Gets protocol modification descriptor id list
	 *
	 * @param aProtocolMassOperationId identifier of the mass operation id
	 * @param aIsOutdated the modification descriptor data is outdated
	 * @param aMinimalProtocolModificationDescriptorId minimal protocol modification descriptor id
	 * @param aRecordCount record count
	 * @return protocol modification descriptor id list
	 */
	List<BCcDataId> getProtocolModificationDescriptorIdList(
			BCcDataId aProtocolMassOperationId,
			Boolean aIsOutdated,
			BCcDataId aMinimalProtocolModificationDescriptorId,
			Integer aRecordCount);

	/**
	 * Gets protocol modification descriptor count
	 *
	 * @param aProtocolMassOperationId identifier of the mass operation id
	 * @param aIsOutdated the modification descriptor data is outdated
	 * @param aExcludedProtocolOperationDataConsistencyStateCollection excluded data consistency state collection
	 * @return protocol modification descriptor count
	 */
	Long getProtocolModificationDescriptorCount(
			BCcDataId aProtocolMassOperationId,
			Boolean aIsOutdated,
			Collection<BCnProtocolOperationDataConsistencyState> aExcludedProtocolOperationDataConsistencyStateCollection);

	/**
	 * Gets protocol modification descriptor item list
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 * @param aDataFilter data filter
	 * @return protocol modification descriptor item list
	 */
	List<BCiProtocolModificationDescriptorItemOTO> getProtocolModificationDescriptorItemList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets protocol modification descriptor item list
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 * @param aDataFilter data filter
	 * @return protocol modification descriptor id list
	 */
	List<BCcDataId> getProtocolModificationDescriptorIdList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets protocol modification descriptor item count
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 * @param aDataFilter data filter
	 * @return protocol modification descriptor item count
	 */
	Long getProtocolModificationDescriptorItemCount(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/* Protocol Modification Descriptor Transaction */

	/**
	 * finds BCcProtocolModificationDescriptorTransactionEO
	 *
	 * @param aProtocolMassOperationId id
	 * @param aProtocolId id
	 * @param aTransactionId id
	 * @return BCcProtocolModificationDescriptorTransactionEO
	 */
	BCcProtocolModificationDescriptorTransactionEO findProtocolModificationDescriptorTransaction(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId);

	/**
	 * finds BCcProtocolModificationDescriptorTransactionEO
	 *
	 * @param aProtocolModificationDescriptorId id
	 * @param aTransactionId id
	 * @return BCcProtocolModificationDescriptorTransactionEO
	 */
	BCcProtocolModificationDescriptorTransactionEO findProtocolModificationDescriptorTransaction(
			BCcDataId aProtocolModificationDescriptorId,
			BCcDataId aTransactionId);

	/**
	 * inserts BCcProtocolModificationDescriptorTransactionEO
	 *
	 * @param aProtocolModificationDescriptorTransactionEO BCcProtocolModificationDescriptorTransactionEO
	 * @return reloaded BCcProtocolModificationDescriptorTransactionEO
	 */
	BCcProtocolModificationDescriptorTransactionEO insertProtocolModificationDescriptorTransaction(
			BCcProtocolModificationDescriptorTransactionEO aProtocolModificationDescriptorTransactionEO);

	/**
	 * deletes BCcProtocolModificationDescriptorTransactionEO
	 *
	 * @param aProtocolModificationDescriptorTransactionEO BCcProtocolModificationDescriptorTransactionEO
	 */
	void deleteProtocolModificationDescriptorTransaction(
			BCcProtocolModificationDescriptorTransactionEO aProtocolModificationDescriptorTransactionEO);

	/**
	 * Gets list of BCcProtocolModificationDescriptorTransactionEO
	 *
	 * @param aProtocolModificationDescriptorTransactionIdCollection id collection
	 * @return list of BCcProtocolModificationDescriptorTransactionEO
	 */
	List<BCcProtocolModificationDescriptorTransactionEO> getProtocolModificationDescriptorTransactionList(
			Collection<BCcDataId> aProtocolModificationDescriptorTransactionIdCollection);

	/**
	 * Gets list of BCcProtocolModificationDescriptorTransactionEO
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 * @return list of BCcProtocolModificationDescriptorTransactionEO
	 */
	List<BCcProtocolModificationDescriptorTransactionEO> getProtocolModificationDescriptorTransactionList(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId);

	/**
	 * Gets the list of BCcMarketMandantEO identifiers
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @return the list of BCcMarketMandantEO identifiers
	 */
	List<BCcDataId> getProtocolModificationDescriptorMarketMandantIdList(BCcDataId aProtocolMassOperationId);

	/**
	 * Gets the list of BCcCarModelEO identifiers
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @return the list of BCcCarModelEO identifiers
	 */
	List<BCcDataId> getProtocolModificationDescriptorCarModelIdList(
			BCcDataId aProtocolMassOperationId,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange);

	/* Protocol modification descriptor car model */

	/**
	 * Gets list of protocol modification descriptor car model item OTO
	 *
	 * @param aProtocolModificationDescriptorId protocol modificcation descriptor id
	 * @param aDataFilter filter
	 * @return list of protocol modification descriptor car model item OTO
	 */
	List<BCiProtocolModificationDescriptorCarModelItemOTO> getProtocolModificationDescriptorCarModelItemList(
			BCcDataId aProtocolModificationDescriptorId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets total count of protocol modification descriptor car model items
	 *
	 * @param aProtocolModificationDescriptorId protocol modificcation descriptor id
	 * @param aDataFilter filter
	 * @return total count of protocol modification descriptor car model items
	 */
	Long getProtocolModificationDescriptorCarModelItemCount(
			BCcDataId aProtocolModificationDescriptorId,
			BCiDataFilterITO<?> aDataFilter);

	/* Available Protocol Mass Modification Protocol */

	/**
	 * Gets Available Protocol Mass Modification Protocol Id List
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolMassOperationId id
	 * @param aTransactionId transaction id
	 * @param aDataFilter filter
	 * @return Available Protocol Mass Modification Protocol Id List
	 */
	List<BCcDataId> getAvailableProtocolMassModificationProtocolItemIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Available Protocol Mass Modification Protocol Flat Item List
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolMassOperationId id
	 * @param aProtocolId protocol id
	 * @param aTransactionId transaction id
	 * @return Available Protocol Mass Modification Protocol Flat Item List
	 */
	BCiAvailableProtocolMassModificationProtocolFlatItemOTO getAvailableProtocolMassModificationProtocolFlatItem(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolId,
			BCcDataId aTransactionId);

	/**
	 * Gets Available Protocol Mass Modification Protocol Flat Item List
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolMassOperationId id
	 * @param aTransactionId transaction id
	 * @param aDataFilter filter
	 * @return Available Protocol Mass Modification Protocol Flat Item List
	 */
	List<BCiAvailableProtocolMassModificationProtocolFlatItemOTO> getAvailableProtocolMassModificationProtocolFlatItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets Available Protocol Mass Modification Protocol Flat Item Count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aProtocolMassOperationId id
	 * @param aTransactionId transaction id
	 * @param aDataFilter filter
	 * @return Available Protocol Mass Modification Protocol Flat Item Count
	 */
	Long getAvailableProtocolMassModificationProtocolFlatItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/* Protocol authorization */

	/**
	 * Finds protocol authorization
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolAuthorizationType protocol authorization type
	 * @param aProtocolAuthorizationLevel protocol authorization level
	 * @param aProtocolBehavior protocol behavior
	 * @return protocol
	 */
	BCcProtocolAuthorizationEO findProtocolAuthorization(
			BCcDataId aMarketMandantId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior);

	/**
	 * Finds protocol authorization
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aProtocolAuthorizationType protocol authorization type
	 * @param aProtocolAuthorizationLevel protocol authorization level
	 * @param aProtocolBehavior protocol behavior
	 * @return protocol
	 */
	BCcProtocolAuthorizationEO findProtocolAuthorization(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior);

	/**
	 * Gets protocol authorization
	 *
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 * @param aLockMode Lock mode
	 * @return protocol authorization
	 */
	BCcProtocolAuthorizationEO getProtocolAuthorization(BCcDataId aProtocolAuthorizationId, LockMode aLockMode);

	/**
	 * Inserts new protocol authorization
	 *
	 * @param aProtocolAuthorizationEO Protocol authorization EO
	 * @return reloaded protocol authorization
	 */
	BCcProtocolAuthorizationEO insertProtocolAuthorization(BCcProtocolAuthorizationEO aProtocolAuthorizationEO);

	/**
	 * Gets protocol authorization car model list
	 *
	 * @param aProtocolAuthorizationId the identifier of the protocol authorization
	 * @param aCarModelType car model type
	 * @return protocol authorization car model list
	 */
	List<BCcProtocolAuthorizationCarModelEO> getProtocolAuthorizationCarModelList(
			BCcDataId aProtocolAuthorizationId,
			BCnProtocolAuthorizationCarModelType aCarModelType);

	/**
	 * Gets the protocol authorization car model
	 *
	 * @param aProtocolAuthorizationCarModelId the identifier of the protocol authorization car model
	 * @param aLockMode the lock mode
	 * @return the protocol authorization car model
	 */
	BCcProtocolAuthorizationCarModelEO getProtocolAuthorizationCarModel(BCcDataId aProtocolAuthorizationCarModelId, LockMode aLockMode);

	/**
	 * Inserts new protocol authorization car model
	 *
	 * @param aProtocolAuthorizationCarModelEO Protocol authorization car model EO
	 * @return reloaded protocol car model authorization
	 */
	BCcProtocolAuthorizationCarModelEO insertProtocolAuthorizationCarModel(BCcProtocolAuthorizationCarModelEO aProtocolAuthorizationCarModelEO);

	/**
	 * Gets the protocol authorization car model item
	 *
	 * @param aProtocolAuthorizationCarModelId the identifier of the protocol authorization car model
	 * @param aProtocolAuthorizationPromoCodeFieldDefinitionList the promo code field definition list
	 * @param aProtocolAuthorizationCarModelTypeList protocol authorization car model type list
	 * @return the list of the protocol authorization car model item
	 */
	BCiProtocolAuthorizationCarModelFlatItemOTO getProtocolAuthorizationCarModelItem(
			BCcDataId aProtocolAuthorizationCarModelId,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList);

	/**
	 * Gets the list of the protocol authorization car model items
	 *
	 * @param aProtocolAuthorizationId the identifier of the protocol authorization
	 * @param aProtocolBaseConditionReferenceDate reference date
	 * @param aProtocolAuthorizationPromoCodeFieldDefinitionList the promo code field definition list
	 * @param aProtocolAuthorizationCarModelTypeList protocol authorization car model type list
	 * @param aDataFilter the data filter
	 * @return the list of the protocol authorization car model items
	 */
	List<BCiProtocolAuthorizationCarModelFlatItemOTO> getProtocolAuthorizationCarModelItemList(
			BCcDataId aProtocolAuthorizationId,
			Date aProtocolBaseConditionReferenceDate,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the protocol authorization car models
	 *
	 * @param aProtocolAuthorizationId the identifier of the protocol authorization
	 * @param aProtocolBaseConditionReferenceDate reference date
	 * @param aProtocolAuthorizationPromoCodeFieldDefinitionList the promo code field definition list
	 * @param aProtocolAuthorizationCarModelTypeList protocol authorization car model type list
	 * @param aDataFilter the data filter
	 * @return the number of the protocol authorization car models
	 */
	Long getProtocolAuthorizationCarModelItemCount(
			BCcDataId aProtocolAuthorizationId,
			Date aProtocolBaseConditionReferenceDate,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the position of the task in the result set
	 *
	 * @param aProtocolAuthorizationId identifier of the protocol authorization
	 * @param aProtocolAuthorizationCarModelId identifier of the protocol authorization car model
	 * @param aProtocolBaseConditionReferenceDate reference date
	 * @param aProtocolAuthorizationPromoCodeFieldDefinitionList the promo code field definition list
	 * @param aProtocolAuthorizationCarModelTypeList protocol authorization car model type list
	 * @param aDataFilter data filter
	 * @return position of the protocol authorization discount in the result set
	 */
	BCiRecordPositionInResultSetOTO getProtocolAuthorizationCarModelPositionByFilter(
			BCcDataId aProtocolAuthorizationId,
			BCcDataId aProtocolAuthorizationCarModelId,
			Date aProtocolBaseConditionReferenceDate,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Finds the protocol authorization restriction
	 *
	 * @param aProtocolAuthorizationCarModelId the identifier of the protocol authorization car model
	 * @param aPromoCodeId the identifier of the promo code
	 * @param aRestrictionValueType the restriction value type
	 * @return the protocol authorization restriction
	 */
	BCcProtocolAuthorizationRestrictionEO findProtocolAuthorizationRestriction(
			BCcDataId aProtocolAuthorizationCarModelId,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType);

	/**
	 * Gets the protocol authorization restriction
	 *
	 * @param aProtocolAuthorizationRestrictionId the identifier of the protocol authorization restriction
	 * @param aLockMode the lock mode
	 * @return the protocol authorization restriction
	 */
	BCcProtocolAuthorizationRestrictionEO getProtocolAuthorizationRestriction(
			BCcDataId aProtocolAuthorizationRestrictionId,
			LockMode aLockMode);

	/**
	 * Inserts new protocol authorization restriction
	 *
	 * @param aProtocolAuthorizationRestrictionEO Protocol authorization restriction EO
	 * @return reloaded protocol authorization restriction
	 */
	BCcProtocolAuthorizationRestrictionEO insertProtocolAuthorizationRestriction(BCcProtocolAuthorizationRestrictionEO aProtocolAuthorizationRestrictionEO);

	/**
	 * Deletes protocol authorization restriction
	 *
	 * @param aProtocolAuthorizationRestrictionEO Protocol authorization restriction EO
	 */
	void deleteProtocolAuthorizationRestriction(BCcProtocolAuthorizationRestrictionEO aProtocolAuthorizationRestrictionEO);

	/**
	 * Gets the list of the protocol authorization discounts
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aProtocolAuthorizationType protocol authorization type
	 * @param aProtocolAuthorizationLevel the protocol authorization level
	 * @param aProtocolBehavior the protocol behavior
	 * @param aProtocolAuthorizationCarModelType car model type
	 * @param aCarModelId the identifier of the car model
	 * @param aExternalCarLineId the identifier of the external car line
	 * @param aExternalCarUtilizationId the identifier of the external car utilization
	 * @param aPromoCodeId the identifier of teh promo code
	 * @param aRestrictionValueType the restriction value type
	 * @return the list of the protocol authorization discounts
	 */
	List<BCcProtocolAuthorizationRestrictionEO> getProtocolAuthorizationRestrictionList(
			BCcDataId aMarketMandantId,
			BCnProtocolAuthorizationType aProtocolAuthorizationType,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior,
			BCnProtocolAuthorizationCarModelType aProtocolAuthorizationCarModelType,
			BCcDataId aCarModelId,
			BCcDataId aExternalCarLineId,
			BCcDataId aExternalCarUtilizationId,
			BCcDataId aPromoCodeId,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType);

	/**
	 * Gets a list of protocol authorization restrictions
	 *
	 * @param aProtocolAuthorizationId protocol authorization ID
	 * @param aProtocolAuthorizationCarModelType model type
	 * @param aCarModelIdCollection car model ID collection
	 * @param aExternalCarLineAndUtilizationIdCollection external car line and utilization ID collection
	 * @param aPromoCodeIdCollection the promo code ID collection
	 * @param aRestrictionValueType the restriction value type
	 * @return the list of protocol authorization restrictions
	 */
	List<BCcProtocolAuthorizationRestrictionEO> getProtocolAuthorizationRestrictionList(
			BCcDataId aProtocolAuthorizationId,
			BCnProtocolAuthorizationCarModelType aProtocolAuthorizationCarModelType,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<Pair<BCcDataId, BCcDataId>> aExternalCarLineAndUtilizationIdCollection,
			Collection<BCcDataId> aPromoCodeIdCollection,
			BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType);

	/**
	 * Gets the number of protocol authorization restriction cells
	 *
	 * @param aProtocolAuthorizationId the identifier of the protocol authorization
	 * @param aRestrictionValueTypeCollection the restriction value type collection
	 * @param aProtocolAuthorizationStatisticsType the statistics type
	 * @return the number of protocol authorization restriction cells
	 */
	Integer getProtocolAuthorizationRestrictionCount(
			BCcDataId aProtocolAuthorizationId,
			Collection<BCnProtocolAuthorizationRestrictionValueType> aRestrictionValueTypeCollection,
			BCnProtocolAuthorizationStatisticsType aProtocolAuthorizationStatisticsType);

	/**
	 * Inserts new protocol authorization restriction history
	 *
	 * @param aProtocolAuthorizationRestrictionHistoryEO Protocol authorization restriction history EO
	 * @return reloaded protocol authorization restriction history
	 */
	BCcProtocolAuthorizationRestrictionHistoryEO insertProtocolAuthorizationRestrictionHistory(BCcProtocolAuthorizationRestrictionHistoryEO aProtocolAuthorizationRestrictionHistoryEO);

	/**
	 * Get list of currently filtered protocol authorization restriction histories
	 *
	 * @param aProtocolAuthorizationRestrictionId protocol authorization restriction identifier
	 * @param aDataFilter the data filter
	 * @return protocol authorization restriction history list
	 */
	List<BCiProtocolAuthorizationRestrictionHistoryItemOTO> getProtocolAuthorizationRestrictionHistoryItemList(
			BCcDataId aProtocolAuthorizationRestrictionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol authorization restriction histories
	 *
	 * @param aProtocolAuthorizationRestrictionId protocol authorization restriction identifier
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getProtocolAuthorizationRestrictionHistoryItemCount(BCcDataId aProtocolAuthorizationRestrictionId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets inconsistency count
	 *
	 * @param aProtocolAuthorizationLevel protocol authorization level
	 * @param aCarModelIdCollection car model id collection
	 * @param aPromoCodeIdCollection promo code id collection
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @return inconsistency count
	 */
	Long getProtocolAuthorizationInconsistencyCount(
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aPromoCodeIdCollection,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Get list of currently filtered protocol authorization inconsistencies
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter the data filter
	 * @return protocol authorization inconsistency list
	 */
	List<BCiProtocolAuthorizationInconsistencyItemOTO> getProtocolAuthorizationInconsistencyItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol authorization inconsistencies
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getProtocolAuthorizationInconsistencyItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/* Protocol */

	/**
	 * Finds protocol
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolCode protocol code
	 * @return protocol
	 */
	BCcProtocolEO findProtocol(BCcDataId aMarketMandantId, String aProtocolCode);

	/**
	 * Gets protocol
	 *
	 * @param aProtocolId Identifier of the protocol
	 * @param aLockMode Lock mode
	 * @return protocol
	 */
	BCcProtocolEO getProtocol(BCcDataId aProtocolId, LockMode aLockMode);

	/**
	 * Inserts new protocol
	 *
	 * @param aProtocolEO Protocol EO
	 * @return reloaded protocol
	 */
	BCcProtocolEO insertProtocol(BCcProtocolEO aProtocolEO);

	/**
	 * Deletes the protocol
	 *
	 * @param aProtocolEO Protocol EO
	 */
	void deleteProtocol(BCcProtocolEO aProtocolEO);

	/**
	 * Gets protocol list
	 *
	 * @param aProtocolIdCollection protocol id collection
	 * @return protocol list
	 */
	List<BCcProtocolEO> getProtocolList(Collection<BCcDataId> aProtocolIdCollection);

	/**
	 * Gets the list of protocols for given customer and market/mandant context which lie in the specified
	 * time-range and contain at least one specified promo code
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketMandantId Identifier of market mandant
	 * @param aDataOriginTypeCollection data origin collection
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerIdCollection customer id collection
	 * @param aIncludeMasterProtocols include master protocols
	 * @param aLeaserCustomerId leaser customer id
	 * @param aIsConfidential is confidential
	 * @param aDealerIdCollection dealer id collection
	 * @param aDealerIdWithoutProtocolDealerAccess dealer id for which one there is no protocol dealer access record
	 * @param aProtocolDealerAccessType access type
	 * @param aProtocolFinancingTypeCollection financing type
	 * @param aProtocolLeaserTypeCollection the protocol leaser type collection
	 * @param aValidSinceDateRange valid since date range
	 * @param aValidUntilDateRange valid until date range
	 * @param aProtocolCodeCollection protocol code set
	 * @param aScoringGroupId scoring group id
	 * @param aProtocolLevel protocol level
	 * @param aProtocolSalesType protocol sales type
	 * @param aCarModelSetType car model set type
	 * @param aProtocolCarModelExist protocol car model exist
	 * @param aOverlappingPromoCodeExist overlapping promo code exist
	 * @param aPromoCodeIdCollection Collection of promo code identifiers
	 * @param aProtocolTypeIdCollection protocol type id collection
	 * @param aCurrentProfitabilityStudyStateCollection current study state collection
	 * @param aBonusId bonus id
	 * @param aExcludedProtocolIdCollection excluded protocol id collection
	 * @param aExistsInvalidProtocolBaseCondition invalid protocol base condition exists
	 * @param aProtocolStates The list of protocol states. Only these states are considered.
	 * @return the list of protocols
	 */
	List<BCcProtocolEO> getProtocolList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aDataOriginTypeCollection,
			BCcDataId aCustomerId,
			Collection<BCcDataId> aCustomerIdCollection,
			Boolean aIncludeMasterProtocols,
			BCcDataId aLeaserCustomerId,
			Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			BCcDataId aDealerIdWithoutProtocolDealerAccess,
			BCnProtocolDealerAccessType aProtocolDealerAccessType,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			BCcDateRange aValidSinceDateRange,
			BCcDateRange aValidUntilDateRange,
			Collection<String> aProtocolCodeCollection,
			BCcDataId aScoringGroupId,
			BCnProtocolLevel aProtocolLevel,
			BCnProtocolSalesType aProtocolSalesType,
			BCnProtocolCarModelSetType aCarModelSetType,
			Boolean aProtocolCarModelExist,
			Boolean aOverlappingPromoCodeExist,
			Collection<BCcDataId> aPromoCodeIdCollection,
			Collection<BCcDataId> aProtocolTypeIdCollection,
			Collection<BCnProfitabilityStudyState> aCurrentProfitabilityStudyStateCollection,
			BCcDataId aBonusId,
			Collection<BCcDataId> aExcludedProtocolIdCollection,
			Boolean aExistsInvalidProtocolBaseCondition,
			BCnProtocolState... aProtocolStates);

	/**
	 * @param aMarketMandantId Identifier of market mandant
	 * @param aCustomerId Identifier of customer
	 * @param aIncludeMasterProtocols Included master protocols flag
	 * @param aDealerId Identifier of dealer
	 * @param aExternalSystemCode external system code
	 * @param aLastExternalSystemLogStartDate last external system log start date
	 * @param aLastExternalSystemLogEndDate last external system log end date
	 * @param aIsExportRequired is export required
	 * @param aCheckExternalProtocol whether external protocol existence is checked
	 * @param aCheckExternalProtocolCarModel whether external protocol car model existence is checked
	 * @param aCheckExternalProtocolDealerAccess whether external protocol dealer access existence is checked
	 * @param aCheckExternalProtocolLeaser whether external protocol leaser existence is checked
	 * @param aCheckExternalProtocolPromoCode whether external protocol promo code existence is checked
	 * @return the list of protocols
	 */
	List<BCcProtocolEO> getProtocolList(
			BCcDataId aMarketMandantId,
			BCcDataId aCustomerId,
			Boolean aIncludeMasterProtocols,
			BCcDataId aDealerId,
			String aExternalSystemCode,
			Date aLastExternalSystemLogStartDate,
			Date aLastExternalSystemLogEndDate,
			Boolean aIsExportRequired,
			boolean aCheckExternalProtocol,
			boolean aCheckExternalProtocolCarModel,
			boolean aCheckExternalProtocolDealerAccess,
			boolean aCheckExternalProtocolLeaser,
			boolean aCheckExternalProtocolPromoCode);

	/**
	 * Gets protocol id list
	 *
	 * @param aMarketId market id
	 * @param aMarketMandantIdCollection market mandant ids
	 * @param aCustomerCareType customer care type
	 * @param aProtocolStateCollection protocol state collection
	 * @param aExistProtocolCarModelWithInvalidBaseCondition invalid protocol car model exists
	 * @param aMinimalProtocolId min protocol id
	 * @param aRecordCount record count
	 * @return protocol id list
	 */
	List<BCcDataId> getProtocolIdList(
			BCcDataId aMarketId,
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCnCustomerCareType aCustomerCareType,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Boolean aExistProtocolCarModelWithInvalidBaseCondition,
			BCcDataId aMinimalProtocolId,
			Integer aRecordCount);

	/**
	 * Protocol count
	 *
	 * @param aMarketId market id
	 * @param aMarketMandantIdCollection market mandant ids
	 * @param aCustomerCareType customer care type
	 * @param aProtocolStateCollection protocol state collection
	 * @param aCarModelId the car model id
	 * @return protocol count
	 */
	Long getProtocolCount(
			BCcDataId aMarketId,
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCnCustomerCareType aCustomerCareType,
			Collection<BCnProtocolState> aProtocolStateCollection,
			BCcDataId aCarModelId);

	/**
	 * Resolves protocol existence
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @return true if any protocol exist
	 */
	boolean resolveProtocolExist(BCcDataId aMarketId, BCcDataId aMandantId);

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aOwnerUserId owner user id
	 * @param aOwnerAreaType sales area type
	 * @param aIsOpenProtocolState is open protocol state
	 * @param aProtocolResponsibleUserGroupCollection responsible group collection
	 * @return map
	 */
	Map<BCnProtocolResponsibleUserGroup, Integer> getProtocolResponsibleUserGroupMap(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aOwnerUserId,
			BCnOwnerAreaType aOwnerAreaType,
			Boolean aIsOpenProtocolState,
			Collection<BCnProtocolResponsibleUserGroup> aProtocolResponsibleUserGroupCollection);

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aOwnerUserId owner user id
	 * @param aOwnerAreaType sales area type
	 * @param aProtocolStateCollection protocol state list
	 * @param aIsOpenProtocolState is open protocol state
	 * @return map
	 */
	Map<BCnProtocolState, Integer> getProtocolStateMap(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aOwnerUserId,
			BCnOwnerAreaType aOwnerAreaType,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Boolean aIsOpenProtocolState);

	/**
	 * Get list of currently filtered protocols
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential is confidential
	 * @param aDealerIdCollection dealer id collection
	 * @param aProtocolStateCollection the protocol state collection
	 * @param aProtocolFinancingTypeCollection financing type collection
	 * @param aProtocolLeaserTypeCollection the protocol leaser condition
	 * @param aDataFilter data filter
	 * @return customer protocol base condition list
	 */
	List<BCiProtocolItemOTO> getProtocolItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocols
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential is confidential
	 * @param aDealerIdCollection dealer id collection
	 * @param aProtocolStateCollection the protocol state collection
	 * @param aProtocolFinancingTypeCollection financing type collection
	 * @param aProtocolLeaserTypeCollection the protocol leaser condition
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aCustomerId,
			Boolean aIsConfidential,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered protocols
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerIdCollection dealer id collection
	 * @param aProtocolStateCollection the protocol state collection
	 * @param aProtocolFinancingTypeCollection financing type collection
	 * @param aProtocolLeaserTypeCollection the protcool leaser condition
	 * @param aDataFilter data filter
	 * @return customer protocol base condition list
	 */
	List<BCcDataId> getProtocolItemIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aCustomerId,
			Collection<BCcDataId> aDealerIdCollection,
			Collection<BCnProtocolState> aProtocolStateCollection,
			Collection<BCnProtocolFinancingType> aProtocolFinancingTypeCollection,
			Collection<BCnCustomerLeaserType> aProtocolLeaserTypeCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the minimal protocol valid since
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aPromoCodeId Identifier of the promo code
	 * @return the minimal protocol valid since
	 */
	Date getMinimalProtocolValidSince(BCcDataId aMarketMandantId, BCcDataId aPromoCodeId);

	/**
	 * Gets the maximal protocol valid until
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aPromoCodeId Identifier of the promo code
	 * @return the maximal protocol valid until
	 */
	Date getMaximalProtocolValidUntil(BCcDataId aMarketMandantId, BCcDataId aPromoCodeId);

	/**
	 * Finds protocol number sequence for the market mandant.
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aYear year
	 * @return protocol number sequence
	 */
	BCcProtocolNumberSequenceEO findOrCreateProtocolNumberSequence(
			BCcDataId aMarketMandantId,
			Integer aYear);

	/**
	 * Gets protocol number sequence list
	 *
	 * @param aMarketMandantId market mandant id
	 * @return protocol number sequence list
	 */
	List<BCcProtocolNumberSequenceEO> getProtocolNumberSequenceList(BCcDataId aMarketMandantId);


	/* External protocol */

	/**
	 * Gets external protocol
	 *
	 * @param aExternalProtocolId external protocol id
	 * @param aLockMode lock mode
	 * @return external protocol
	 */
	BCcExternalProtocolEO getExternalProtocol(BCcDataId aExternalProtocolId, LockMode aLockMode);

	/**
	 * Finds external protocol for a given protocol ID, market mandant ID and external system code
	 *
	 * @param aProtocolId ID of the protocol
	 * @param aMarketMandantId ID of the market mandant
	 * @param aExternalSystemCode external system code
	 * @return found EO or null
	 */
	BCcExternalProtocolEO findExternalProtocol(BCcDataId aProtocolId, BCcDataId aMarketMandantId, String aExternalSystemCode);

	/**
	 * Finds external protocol
	 *
	 * @param aMarketMandantId ID of the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aExternalDataIdent external data ident
	 * @return found EO or null
	 */
	BCcExternalProtocolEO findExternalProtocol(BCcDataId aMarketMandantId, String aExternalSystemCode, String aExternalDataIdent);

	/**
	 * Inserts external protocol
	 *
	 * @param aExternalProtocolEO external protocol
	 * @return external protocol
	 */
	BCcExternalProtocolEO insertExternalProtocol(BCcExternalProtocolEO aExternalProtocolEO);

	/**
	 * @param aMarketId market id
	 * @param aExternalSystemItemCode external system code
	 * @param aIsExportNeeded is export needed
	 * @return external protocol list
	 */
	List<BCcExternalProtocolEO> getExternalProtocolList(BCcDataId aMarketId, String aExternalSystemItemCode, Boolean aIsExportNeeded);

	/**
	 * Gets external protocol id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external protocol id list
	 */
	List<BCcDataId> getExternalProtocolIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external protocol log
	 *
	 * @param aExternalProtocolLogEO external protocol log EO
	 * @return external protocol log
	 */
	BCcExternalProtocolLogEO insertExternalProtocolLog(BCcExternalProtocolLogEO aExternalProtocolLogEO);

	/**
	 * Deletes external protocol log
	 *
	 * @param aExternalProtocolLogEO external protocol log
	 */
	void deleteExternalProtocolLog(BCcExternalProtocolLogEO aExternalProtocolLogEO);

	/* Protocol - transaction */

	/**
	 * Gets the protocol transaction
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @return the protocol transaction
	 */
	BCcProtocolTransactionEO getProtocolTransaction(BCcDataId aProtocolId, BCcDataId aTransactionId);

	/**
	 * Inserts the protocol transaction
	 *
	 * @param aProtocolTransactionEO the protocol transaction
	 * @return inserted protocol transaction
	 */
	BCcProtocolTransactionEO insertProtocolTransaction(BCcProtocolTransactionEO aProtocolTransactionEO);

	/**
	 * Gets the list of protocol transactions for given protocol
	 *
	 * @param aProtocolId the identifier of protocol
	 * @return the list of protocol transactions
	 */
	List<BCcProtocolTransactionEO> getProtocolTransactionList(BCcDataId aProtocolId);

	/* Protocol history */

	/**
	 * Inserts new protocol history
	 *
	 * @param aProtocolHistoryEO Protocol history EO
	 * @return reloaded protocol history
	 */
	BCcProtocolHistoryEO insertProtocolHistory(BCcProtocolHistoryEO aProtocolHistoryEO);

	/**
	 * Get list of currently filtered protocol histories
	 *
	 * @param aProtocolId protocol identifier
	 * @param aDataFilter data filter
	 * @return protocol history list
	 */
	List<BCiProtocolHistoryItemOTO> getProtocolHistoryItemList(BCcDataId aProtocolId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol histories
	 *
	 * @param aProtocolId protocol identifier
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolHistoryItemCount(BCcDataId aProtocolId, BCiDataFilterITO<?> aDataFilter);

	/* Protocol promo code */

	/**
	 * Gets protocol promo code
	 *
	 * @param aProtocolPromoCodeId the identifier of the protocol promo code
	 * @param aLockMode lock mode
	 * @return protocol promo code
	 */
	BCcProtocolPromoCodeEO getProtocolPromoCode(BCcDataId aProtocolPromoCodeId, LockMode aLockMode);

	/**
	 * Inserts protocol promo code
	 *
	 * @param aProtocolPromoCodeEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolPromoCodeEO insertProtocolPromoCode(BCcProtocolPromoCodeEO aProtocolPromoCodeEO);

	/**
	 * Deletes protocol promo code
	 *
	 * @param aProtocolPromoCodeEO EO to be deleted
	 */
	void deleteProtocolPromoCode(BCcProtocolPromoCodeEO aProtocolPromoCodeEO);

	/* Protocol promo code history */

	/**
	 * Inserts new protocol promoCode history
	 *
	 * @param aProtocolPromoCodeHistoryEO Protocol promo code history EO
	 * @return reloaded protocol promo code history
	 */
	BCcProtocolPromoCodeHistoryEO insertProtocolPromoCodeHistory(BCcProtocolPromoCodeHistoryEO aProtocolPromoCodeHistoryEO);

	/* External protocol promo code */

	/**
	 * Gets external protocolPromoCode
	 *
	 * @param aExternalProtocolPromoCodeId external protocolPromoCode id
	 * @param aLockMode lock mode
	 * @return external protocolPromoCode
	 */
	BCcExternalProtocolPromoCodeEO getExternalProtocolPromoCode(BCcDataId aExternalProtocolPromoCodeId, LockMode aLockMode);

	/**
	 * Inserts external protocolPromoCode
	 *
	 * @param aExternalProtocolPromoCodeEO external protocolPromoCode
	 * @return external protocolPromoCode
	 */
	BCcExternalProtocolPromoCodeEO insertExternalProtocolPromoCode(BCcExternalProtocolPromoCodeEO aExternalProtocolPromoCodeEO);

	/**
	 * Gets external protocolPromoCode id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external protocolPromoCode id list
	 */
	List<BCcDataId> getExternalProtocolPromoCodeIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external protocolPromoCode log
	 *
	 * @param aExternalProtocolPromoCodeLogEO external protocolPromoCode log EO
	 * @return external protocolPromoCode log
	 */
	BCcExternalProtocolPromoCodeLogEO insertExternalProtocolPromoCodeLog(BCcExternalProtocolPromoCodeLogEO aExternalProtocolPromoCodeLogEO);

	/**
	 * Deletes external protocolPromoCode log
	 *
	 * @param aExternalProtocolPromoCodeLogEO external protocolPromoCode log
	 */
	void deleteExternalProtocolPromoCodeLog(BCcExternalProtocolPromoCodeLogEO aExternalProtocolPromoCodeLogEO);

	/* Protocol benefit */

	/**
	 * Gets protocol benefit
	 *
	 * @param aProtocolBenefitId Identifier of the protocol benefit
	 * @param aLockMode Lock mode
	 * @return protocol benefit
	 */
	BCcProtocolBenefitEO getProtocolBenefit(BCcDataId aProtocolBenefitId, LockMode aLockMode);

	/**
	 * Inserts protocol benefit
	 *
	 * @param aProtocolBenefitEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolBenefitEO insertProtocolBenefit(BCcProtocolBenefitEO aProtocolBenefitEO);

	/**
	 * Deletes protocol benefit
	 *
	 * @param aProtocolBenefitEO EO to be deleted
	 */
	void deleteProtocolBenefit(BCcProtocolBenefitEO aProtocolBenefitEO);

	/* Protocol benefit history */

	/**
	 * Inserts protocol benefit history
	 *
	 * @param aProtocolBenefitHistoryEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolBenefitHistoryEO insertProtocolBenefitHistory(BCcProtocolBenefitHistoryEO aProtocolBenefitHistoryEO);

	/* Protocol car model */

	/**
	 * Gets protocol car model
	 *
	 * @param aProtocolCarModelId Identifier of the protocol car model
	 * @param aLockMode Lock mode
	 * @return protocol car model
	 */
	BCcProtocolCarModelEO getProtocolCarModel(BCcDataId aProtocolCarModelId, LockMode aLockMode);

	/**
	 * Inserts new protocol car model
	 *
	 * @param aProtocolCarModelEO Protocol car model EO
	 * @return reloaded protocol car model
	 */
	BCcProtocolCarModelEO insertProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModelEO);

	/**
	 * Deletes the protocol car model
	 *
	 * @param aProtocolCarModelEO Protocol car model EO
	 * @deprecated use core method to "deactivate" protocol car model instead
	 */
	@Deprecated
	void deleteProtocolCarModel(BCcProtocolCarModelEO aProtocolCarModelEO);

	/**
	 * Gets the list of protocol car models which are connected to the same protocol base condition car model
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aProtocolBaseConditionCarModelId the identifier of the protocol base condition car model
	 * @param aIsDeleted The deleted flag
	 * @return the list of protocol car models
	 */
	List<BCcProtocolCarModelEO> getProtocolCarModelList(
			BCcDataId aProtocolId,
			BCcDataId aProtocolBaseConditionCarModelId,
			Boolean aIsDeleted);

	/**
	 * Gets a list of protocol car models
	 *
	 * @param aProtocolId identifier of the protocol
	 * @param aValidSinceStartDate valid since start date
	 * @param aValidSinceEndDate valid since end date
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @param aCarModelId identifier of the car model
	 * @param aCarModelAttributeMap car model attribute map
	 * @param aCarModelVersionCode lcdv code
	 * @param aInvalidProtocolBaseCondition is invalid protocol base condition
	 * @param aIsDeleted The deleted flag
	 * @return the list of protocol car models
	 */
	List<BCcProtocolCarModelEO> getProtocolCarModelList(
			BCcDataId aProtocolId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCcDataId aCarModelId,
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap,
			String aCarModelVersionCode,
			Boolean aInvalidProtocolBaseCondition,
			Boolean aIsDeleted);

	/**
	 * Gets protocol car model list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolStateList protocol state list
	 * @param aProtocolValidSinceDateRange protocol valid since date range
	 * @param aProtocolValidUntilDateRange protocol valid until date range
	 * @param aIsConfidential is confidential
	 * @param aIsDeleted is deleted
	 * @param aLastProtocolCarModelId last protocol car model id
	 * @param aRecordCount record count
	 * @return protocol car model list
	 */
	List<BCcProtocolCarModelEO> getProtocolCarModelList(
			BCcDataId aMarketMandantId,
			Collection<BCnProtocolState> aProtocolStateList,
			BCcDateRange aProtocolValidSinceDateRange,
			BCcDateRange aProtocolValidUntilDateRange,
			Boolean aIsConfidential,
			Boolean aIsDeleted,
			BCcDataId aLastProtocolCarModelId,
			int aRecordCount);

	/**
	 * Gets the protocol car model item
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aProtocolCarModelTransactionId the identifier of the protocol car model transaction
	 * @param aTransactionId the identifier of the transaction
	 * @return protocol car mode item
	 */
	BCiProtocolCarModelFlatItemOTO getProtocolCarModelItem(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aTransactionId);

	/**
	 * Get list of currently filtered protocol car models
	 *
	 * @param aProtocolId Identifier of the protocol
	 * @param aReferenceDate the reference date (valid since <= reference date <= valid until)
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter data filter
	 * @return protocol car model list
	 */
	List<BCiProtocolCarModelFlatItemOTO> getProtocolCarModelItemList(
			BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol car models
	 *
	 * @param aProtocolId Identifier of the protocol
	 * @param aReferenceDate the reference date (valid since <= reference date <= valid until)
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolCarModelItemCount(
			BCcDataId aProtocolId,
			Date aReferenceDate,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);


	/* Protocol car model - transaction */

	/**
	 * Gets the protocol car model transaction
	 *
	 * @param aProtocolCarModelTransactionId the identifier of the protocol car model transaction
	 * @param aLockMode lock mode
	 * @return the protocol car model transaction
	 */
	BCcProtocolCarModelTransactionEO getProtocolCarModelTransaction(BCcDataId aProtocolCarModelTransactionId, LockMode aLockMode);

	/**
	 * Finds the protocol car model transaction
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aTransactionId the identifier of the transaction
	 * @return the protocol car model transaction
	 */
	BCcProtocolCarModelTransactionEO findProtocolCarModelTransaction(BCcDataId aProtocolCarModelId, BCcDataId aTransactionId);

	/**
	 * Finds the protocol car model transaction
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aProtocolBaseConditionCarModelId the identifier of the protocol base condition car model
	 * @param aTransactionId the identifier of the transaction
	 * @return the protocol car model transaction
	 */
	BCcProtocolCarModelTransactionEO findProtocolCarModelTransaction(
			BCcDataId aProtocolId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Inserts protocol car model transaction
	 *
	 * @param aProtocolCarModelTransactionEO protocol car model transaction
	 * @return inserted protocol car model transaction
	 */
	BCcProtocolCarModelTransactionEO insertProtocolCarModelTransaction(BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO);

	/**
	 * Deletes protocol car model transaction
	 *
	 * @param aProtocolCarModelTransactionEO protocol car model transaction
	 */
	void deleteProtocolCarModelTransaction(BCcProtocolCarModelTransactionEO aProtocolCarModelTransactionEO);

	/**
	 * Gets the list of the protocol car model transactions
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @return the list of the protocol car model transactions
	 */
	List<BCcProtocolCarModelTransactionEO> getProtocolCarModelTransactionList(BCcDataId aProtocolCarModelId);

	/**
	 * Gets the list of the protocol car model transactions
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aValidSinceStartDate valid since start date
	 * @param aValidSinceEndDate valid since end date
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @return the list of the protocol car model transactions
	 */
	List<BCcProtocolCarModelTransactionEO> getProtocolCarModelTransactionList(
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate);


	/* External protocol car model */

	/**
	 * Gets external protocolCarModel
	 *
	 * @param aExternalProtocolCarModelId external protocolCarModel id
	 * @param aLockMode lock mode
	 * @return external protocolCarModel
	 */
	BCcExternalProtocolCarModelEO getExternalProtocolCarModel(BCcDataId aExternalProtocolCarModelId, LockMode aLockMode);

	/**
	 * Inserts external protocolCarModel
	 *
	 * @param aExternalProtocolCarModelEO external protocolCarModel
	 * @return external protocolCarModel
	 */
	BCcExternalProtocolCarModelEO insertExternalProtocolCarModel(BCcExternalProtocolCarModelEO aExternalProtocolCarModelEO);

	/**
	 * Gets external protocolCarModel id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aExternalProtocolCarModelType external protocol car model type
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external protocolCarModel id list
	 */
	List<BCcDataId> getExternalProtocolCarModelIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			BCnExternalProtocolCarModelType aExternalProtocolCarModelType,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external protocolCarModel log
	 *
	 * @param aExternalProtocolCarModelLogEO external protocolCarModel log EO
	 * @return external protocolCarModel log
	 */
	BCcExternalProtocolCarModelLogEO insertExternalProtocolCarModelLog(BCcExternalProtocolCarModelLogEO aExternalProtocolCarModelLogEO);

	/**
	 * Deletes external protocolCarModel log
	 *
	 * @param aExternalProtocolCarModelLogEO external protocolCarModel log
	 */
	void deleteExternalProtocolCarModelLog(BCcExternalProtocolCarModelLogEO aExternalProtocolCarModelLogEO);


	/* Protocol car model history */

	/**
	 * Inserts new protocol car model history
	 *
	 * @param aProtocolCarModelHistoryEO Protocol car model history EO
	 * @return reloaded protocol car model history
	 */
	BCcProtocolCarModelHistoryEO insertProtocolCarModelHistory(BCcProtocolCarModelHistoryEO aProtocolCarModelHistoryEO);

	/**
	 * Gets list of protocol car model history EOs with invalid protocol base condition
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aInvalidProtocolBaseCondition invalidProtocolBaseCondition
	 * @return invalid protocol car model history list
	 */
	List<BCcProtocolCarModelHistoryEO> getProtocolCarModelHistoryList(BCcDataId aProtocolId, Boolean aInvalidProtocolBaseCondition);

	/* Protocol car model option */

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @return protocol car model option
	 */
	BCcProtocolCarModelOptionEO findProtocolCarModelOption(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelOptionId);

	/**
	 * Inserts new protocol car model option
	 *
	 * @param aProtocolCarModelOptionEO protocol car model option
	 * @return inserted protocol car model option
	 */
	BCcProtocolCarModelOptionEO insertProtocolCarModelOption(BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO);

	/**
	 * Deletes protocol car model option
	 *
	 * @param aProtocolCarModelOptionEO protocol car model option
	 */
	void deleteProtocolCarModelOption(BCcProtocolCarModelOptionEO aProtocolCarModelOptionEO);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aProtocolCarModelTransactionId the identifier of the protocol car model transaction
	 * @param aCarModelOptionId the identifier of the car model option
	 * @param aTransactionId the identifier of the transaction
	 * @return protocol car model option transaction
	 */
	BCcProtocolCarModelOptionTransactionEO findProtocolCarModelOptionTransaction(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId);

	/**
	 * Gets the list of the protocol car model option transactions
	 *
	 * @param aTransactionId the identifier of the transaction
	 * @param aProtocolCarModelId protocol car model id
	 * @param aProtocolCarModelTransactionId protocol car model transaction id
	 * @return the list of the protocol car model option transactions
	 */
	List<BCcProtocolCarModelOptionTransactionEO> getProtocolCarModelOptionTransactionList(
			BCcDataId aTransactionId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId);

	/**
	 * Inserts new protocol car model option transaction
	 *
	 * @param aProtocolCarModelOptionTransactionEO protocol car model option transaction
	 * @return reloaded protocol car model option transaction
	 */
	BCcProtocolCarModelOptionTransactionEO insertProtocolCarModelOptionTransaction(BCcProtocolCarModelOptionTransactionEO aProtocolCarModelOptionTransactionEO);

	/**
	 * Deletes protocol car model option transaction
	 *
	 * @param aProtocolCarModelOptionTransactionEO protocol car model option transaction
	 */
	void deleteProtocolCarModelOptionTransaction(BCcProtocolCarModelOptionTransactionEO aProtocolCarModelOptionTransactionEO);

	/**
	 * Get currently filtered car model option assignment
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelIdent car model ident
	 * @param aCarModelOptionValidityRange car model option validity range
	 * @param aDefaultProtocolCarModelOptionDiscount default protocol car model option discount
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelOptionId Identifier of the car model option
	 * @return car model option assignment
	 */
	BCiCarModelOptionAssignmentFlatItemOTO getProtocolCarModelOptionAssignmentItem(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionId);

	/**
	 * Get list of currently filtered car model option assignments
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelIdent car model ident
	 * @param aCarModelOptionValidityRange car model option validity range
	 * @param aDefaultProtocolCarModelOptionDiscount default protocol car model option discount
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter data filter
	 * @return car model option assignment
	 */
	List<BCiCarModelOptionAssignmentFlatItemOTO> getProtocolCarModelOptionAssignmentItemList(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car model option assignments
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelIdent car model ident
	 * @param aCarModelOptionValidityRange car model option validity range
	 * @param aDefaultProtocolCarModelOptionDiscount default protocol car model option discount
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolCarModelOptionAssignmentItemCount(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/* Protocol car model version */

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelVersionId the identifier of the car model version
	 * @return protocol car model version
	 */
	BCcProtocolCarModelVersionEO findProtocolCarModelVersion(
			BCcDataId aProtocolCarModelId,
			BCcDataId aCarModelVersionId);

	/**
	 * Inserts new protocol car model version
	 *
	 * @param aProtocolCarModelVersionEO protocol car model version
	 * @return inserted protocol car model version
	 */
	BCcProtocolCarModelVersionEO insertProtocolCarModelVersion(BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO);

	/**
	 * Deletes protocol car model version
	 *
	 * @param aProtocolCarModelVersionEO protocol car model version
	 */
	void deleteProtocolCarModelVersion(BCcProtocolCarModelVersionEO aProtocolCarModelVersionEO);

	/**
	 * Gets protocol car model version list
	 *
	 * @param aProtocolStateList protocol state list
	 * @param aCustomerId customer id
	 * @param aDealerId dealer id
	 * @param aCarModelVersionCode lcdv code
	 * @param aCarLineCode car line code
	 * @param aIncludeMasterProtocols include master protocols
	 * @param aDeleted deleted
	 * @return protocol car model version list
	 */
	List<BCcProtocolCarModelVersionEO> getProtocolCarModelVersionList(
			List<BCnProtocolState> aProtocolStateList,
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			String aCarModelVersionCode,
			String aCarLineCode,
			Boolean aIncludeMasterProtocols,
			Boolean aDeleted);

	/**
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aProtocolCarModelTransactionId the identifier of the protocol car model transaction
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aTransactionId the identifier of the transaction
	 * @return protocol car model version transaction
	 */
	BCcProtocolCarModelVersionTransactionEO findProtocolCarModelVersionTransaction(
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolCarModelTransactionId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId);

	/**
	 * Gets list of the protocol car model version transaction
	 *
	 * @param aTransactionId the identifier of the transaction
	 * @param aProtocolCarModelId protocol car model id
	 * @param aProtocolCarModelTransactionId protocol car model transaction id
	 * @return list of the protocol car model version transaction
	 */
	List<BCcProtocolCarModelVersionTransactionEO> getProtocolCarModelVersionTransactionList(
			BCcDataId aTransactionId, BCcDataId aProtocolCarModelId, BCcDataId aProtocolCarModelTransactionId);

	/**
	 * Inserts new protocol car model version transaction
	 *
	 * @param aProtocolCarModelVersionTransactionEO protocol car model version transaction
	 * @return reloaded protocol car model version transaction
	 */
	BCcProtocolCarModelVersionTransactionEO insertProtocolCarModelVersionTransaction(BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO);

	/**
	 * Deletes protocol car model version transaction
	 *
	 * @param aProtocolCarModelVersionTransactionEO protocol car model version transaction
	 */
	void deleteProtocolCarModelVersionTransaction(BCcProtocolCarModelVersionTransactionEO aProtocolCarModelVersionTransactionEO);

	/**
	 * Get currently filtered car model version assignment
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelIdent car model ident
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionId Identifier of the car model version
	 * @return car model version assignment
	 */
	BCiCarModelVersionAssignmentFlatItemOTO getProtocolCarModelVersionAssignmentItem(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionId);

	/**
	 * Get list of currently filtered car model version assignments
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelIdent car model ident
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter data filter
	 * @return car model version assignment
	 */
	List<BCiCarModelVersionAssignmentFlatItemOTO> getProtocolCarModelVersionAssignmentItemList(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car model version assignments
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelIdent car model ident
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolCarModelVersionAssignmentItemCount(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get summary item
	 *
	 * @param aProtocolCarModelId the identifier of the protocol car model
	 * @param aCarModelIdent car model ident
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter customer data filter
	 * @return summary item
	 */
	BCiCarModelVersionAssignmentFlatItemOTO getProtocolCarModelVersionAssignmentSummaryItem(
			BCcDataId aProtocolCarModelId,
			BCiCarModelIdent aCarModelIdent,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);


	/* Protocol customer subsidiary access */

	/**
	 * Gets protocol customer subsidiary access
	 *
	 * @param aProtocolCustomerSubsidiaryAccessId protocol customer subsidiary access id
	 * @param aLockMode lock mode
	 * @return protocol customer subsidiary access
	 */
	BCcProtocolCustomerSubsidiaryAccessEO getProtocolCustomerSubsidiaryAccess(
			BCcDataId aProtocolCustomerSubsidiaryAccessId,
			LockMode aLockMode);

	/**
	 * Inserts protocol customer subsidiary access
	 *
	 * @param aProtocolCustomerSubsidiaryAccessEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolCustomerSubsidiaryAccessEO insertProtocolCustomerSubsidiaryAccess(
			BCcProtocolCustomerSubsidiaryAccessEO
					aProtocolCustomerSubsidiaryAccessEO);

	/**
	 * Deletes protocol customer subsidiary access
	 *
	 * @param aProtocolCustomerSubsidiaryAccessEO EO to be deleted
	 */
	void deleteProtocolCustomerSubsidiaryAccess(BCcProtocolCustomerSubsidiaryAccessEO aProtocolCustomerSubsidiaryAccessEO);

	/* Protocol dealer access */

	/**
	 * Finds protocol dealer access
	 *
	 * @param aProtocolId protocol id
	 * @param aDealerId dealer id
	 * @return protocol dealer access
	 */
	BCcProtocolDealerAccessEO findProtocolDealerAccess(BCcDataId aProtocolId, BCcDataId aDealerId);

	/**
	 * Gets protocol dealer access
	 *
	 * @param aProtocolDealerAccessId protocol dealer access id
	 * @param aLockMode lock mode
	 * @return protocol dealer access
	 */
	BCcProtocolDealerAccessEO getProtocolDealerAccess(BCcDataId aProtocolDealerAccessId, LockMode aLockMode);

	/**
	 * Inserts protocol dealer access
	 *
	 * @param aProtocolDealerAccessEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolDealerAccessEO insertProtocolDealerAccess(BCcProtocolDealerAccessEO aProtocolDealerAccessEO);

	/**
	 * Deletes protocol dealer access
	 *
	 * @param aProtocolDealerAccessEO EO to be deleted
	 */
	void deleteProtocolDealerAccess(BCcProtocolDealerAccessEO aProtocolDealerAccessEO);

	/**
	 * @param aDealerId the dealer id
	 * @param aIsParticularDealer is particular dealer
	 * @param aIsDeleted is deleted
	 * @param aActiveAt activate at
	 * @param aTerminatedAt terminated at
	 * @param aProtocolDealerAccessType protocol dealer access type
	 * @param aProtocolStateCollection protocol state collection
	 * @return dealer access
	 */
	List<BCcProtocolDealerAccessEO> getProtocolDealerAccessList(
			BCcDataId aDealerId,
			Boolean aIsParticularDealer,
			Boolean aIsDeleted,
			BCcDateRange aActiveAt,
			BCcDateRange aTerminatedAt,
			BCnProtocolDealerAccessType aProtocolDealerAccessType,
			Collection<BCnProtocolState> aProtocolStateCollection);

	/* Protocol dealer access history */

	/**
	 * Inserts new protocol dealer access history
	 *
	 * @param aProtocolDealerAccessHistoryEO protocol dealer access history EO
	 * @return reloaded protocol dealer access history
	 */
	BCcProtocolDealerAccessHistoryEO insertProtocolDealerAccessHistory(BCcProtocolDealerAccessHistoryEO aProtocolDealerAccessHistoryEO);

	/* External protocol dealer access */

	/**
	 * Gets external protocolDealerAccess
	 *
	 * @param aExternalProtocolDealerAccessId external protocolDealerAccess id
	 * @param aLockMode lock mode
	 * @return external protocolDealerAccess
	 */
	BCcExternalProtocolDealerAccessEO getExternalProtocolDealerAccess(BCcDataId aExternalProtocolDealerAccessId, LockMode aLockMode);

	/**
	 * Inserts external protocolDealerAccess
	 *
	 * @param aExternalProtocolDealerAccessEO external protocolDealerAccess
	 * @return external protocolDealerAccess
	 */
	BCcExternalProtocolDealerAccessEO insertExternalProtocolDealerAccess(BCcExternalProtocolDealerAccessEO aExternalProtocolDealerAccessEO);

	/**
	 * Gets external protocolDealerAccess id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external protocolDealerAccess id list
	 */
	List<BCcDataId> getExternalProtocolDealerAccessIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external protocolDealerAccess log
	 *
	 * @param aExternalProtocolDealerAccessLogEO external protocolDealerAccess log EO
	 * @return external protocolDealerAccess log
	 */
	BCcExternalProtocolDealerAccessLogEO insertExternalProtocolDealerAccessLog(
			BCcExternalProtocolDealerAccessLogEO
					aExternalProtocolDealerAccessLogEO);

	/**
	 * Deletes external protocolDealerAccess log
	 *
	 * @param aExternalProtocolDealerAccessLogEO external protocolDealerAccess log
	 */
	void deleteExternalProtocolDealerAccessLog(BCcExternalProtocolDealerAccessLogEO aExternalProtocolDealerAccessLogEO);

	/* Protocol leaser  */

	/**
	 * Gets the protocol leaser
	 *
	 * @param aProtocolLeaserId the identifier of the protocol leaser
	 * @param aLockMode the lock mode
	 * @return the protocol leaser
	 */
	BCcProtocolLeaserEO getProtocolLeaser(BCcDataId aProtocolLeaserId, LockMode aLockMode);

	/**
	 * Finds the protocol leaser
	 *
	 * @param aProtocolId the identifier of the protocol
	 * @param aLeaserCustomerId the identifier of the customer (leaser)
	 * @return the protocol leaser
	 */
	BCcProtocolLeaserEO findProtocolLeaser(BCcDataId aProtocolId, BCcDataId aLeaserCustomerId);

	/**
	 * Inserts protocol leaser
	 *
	 * @param aProtocolLeaserEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolLeaserEO insertProtocolLeaser(BCcProtocolLeaserEO aProtocolLeaserEO);

	/**
	 * Deletes protocol leaser
	 *
	 * @param aProtocolLeaserEO EO to be deleted
	 */
	void deleteProtocolLeaser(BCcProtocolLeaserEO aProtocolLeaserEO);

	/**
	 * Gets protocol leaser list
	 *
	 * @param aCustomerId customer id
	 * @param aLeaserCustomerId the customer id
	 * @param aValidSinceStartDate valid since start date
	 * @param aValidSinceEndDate valid since end date
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @param aIsDeleted is deleted
	 * @return protocol leaser list
	 */
	List<BCcProtocolLeaserEO> getProtocolLeaserList(
			BCcDataId aCustomerId,
			BCcDataId aLeaserCustomerId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Boolean aIsDeleted);

	/**
	 * Gets protocol leaser count
	 *
	 * @param aCustomerId customer id
	 * @param aLeaserCustomerId the customer id
	 * @param aValidSinceStartDate valid since start date
	 * @param aValidSinceEndDate valid since end date
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @param aIsDeleted is deleted
	 * @return protocol leaser count
	 */
	Long getProtocolLeaserCount(
			BCcDataId aCustomerId,
			BCcDataId aLeaserCustomerId,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Boolean aIsDeleted);

	/**
	 * Gets the minimal valid since value from all protocol leaser records for given customer leaser
	 *
	 * @param aCustomerLeaserId the identifier of the customer leaser relation
	 * @return the minimal valid since
	 */
	Date getMinimalProtocolLeaserValidSince(BCcDataId aCustomerLeaserId);

	/**
	 * Gets the maximal valid since value from all protocol leaser records for given customer leaser
	 *
	 * @param aCustomerLeaserId the identifier of the customer leaser relation
	 * @return the maximal valid since
	 */
	Date getMaximalProtocolLeaserValidUntil(BCcDataId aCustomerLeaserId);

	/* Protocol leaser history */

	/**
	 * Inserts new protocol leaser history
	 *
	 * @param aProtocolLeaserHistoryEO protocol leaser history EO
	 * @return reloaded protocol leaser history
	 */
	BCcProtocolLeaserHistoryEO insertProtocolLeaserHistory(BCcProtocolLeaserHistoryEO aProtocolLeaserHistoryEO);

	/* External protocol leaser */

	/**
	 * Gets external protocolLeaser
	 *
	 * @param aExternalProtocolLeaserId external protocolLeaser id
	 * @param aLockMode lock mode
	 * @return external protocolLeaser
	 */
	BCcExternalProtocolLeaserEO getExternalProtocolLeaser(BCcDataId aExternalProtocolLeaserId, LockMode aLockMode);

	/**
	 * Inserts external protocolLeaser
	 *
	 * @param aExternalProtocolLeaserEO external protocolLeaser
	 * @return external protocolLeaser
	 */
	BCcExternalProtocolLeaserEO insertExternalProtocolLeaser(BCcExternalProtocolLeaserEO aExternalProtocolLeaserEO);

	/**
	 * Gets external protocolLeaser id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external protocolLeaser id list
	 */
	List<BCcDataId> getExternalProtocolLeaserIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external protocolLeaser log
	 *
	 * @param aExternalProtocolLeaserLogEO external protocolLeaser log EO
	 * @return external protocolLeaser log
	 */
	BCcExternalProtocolLeaserLogEO insertExternalProtocolLeaserLog(BCcExternalProtocolLeaserLogEO aExternalProtocolLeaserLogEO);

	/**
	 * Deletes external protocolLeaser log
	 *
	 * @param aExternalProtocolLeaserLogEO external protocolLeaser log
	 */
	void deleteExternalProtocolLeaserLog(BCcExternalProtocolLeaserLogEO aExternalProtocolLeaserLogEO);

	/* Protocol request */

	/**
	 * Gets the protocol request
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aLockMode the lock mode
	 * @return the protocol request
	 */
	BCcProtocolRequestEO getProtocolRequest(BCcDataId aProtocolRequestId, LockMode aLockMode);

	/**
	 * Inserts protocol request
	 *
	 * @param aProtocolRequestEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolRequestEO insertProtocolRequest(BCcProtocolRequestEO aProtocolRequestEO);

	/**
	 * Deletes protocol request
	 *
	 * @param aProtocolRequestEO EO to be deleted
	 */
	void deleteProtocolRequest(BCcProtocolRequestEO aProtocolRequestEO);

	/**
	 * Gets the list of protocol requests
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aProtocolId the identifier of the protocol
	 * @param aProtocolStateCollection protocol state collection
	 * @param aProtocolValidSince protocol valid since
	 * @param aProtocolValidUntil protocol valid until
	 * @param aProtocolRequestTypeCollection protocol request type
	 * @param aProtocolRequestStateCollection the list of protocol request states
	 * @param aCurrentProfitabilityStudyStateCollection study state collection
	 * @param aCreatedAtStartDate start created at
	 * @param aCreatedAtEndDate end created at
	 * @param aBonusId bonus id
	 * @return the list of protocol requests
	 */
	List<BCcProtocolRequestEO> getProtocolRequestList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			Collection<BCnProtocolState> aProtocolStateCollection,
			BCcDateRange aProtocolValidSince,
			BCcDateRange aProtocolValidUntil,
			Collection<BCnProtocolRequestType> aProtocolRequestTypeCollection,
			Collection<BCnProtocolRequestState> aProtocolRequestStateCollection,
			Collection<BCnProfitabilityStudyState> aCurrentProfitabilityStudyStateCollection,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			BCcDataId aBonusId);

	/**
	 * Get list of currently filtered protocol requests
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aResponsibleUserCondition responsible user condition
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aIsConfidential is confidential
	 * @param aProtocolLevel protocol level
	 * @param aDealerIdList list of identifiers of the dealer
	 * @param aProtocolRequestTypeList list of protocol request types
	 * @param aDataFilter data filter
	 * @return protocol request condition list
	 */
	List<BCiProtocolRequestItemOTO> getProtocolRequestItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			Boolean aIsConfidential,
			BCnProtocolLevel aProtocolLevel,
			List<BCcDataId> aDealerIdList,
			List<BCnProtocolRequestType> aProtocolRequestTypeList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol requests
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aResponsibleUserCondition responsible user condition
	 * @param aCustomerId Identifier of the customer
	 * @param aProtocolId Identifier of the protocol
	 * @param aIsConfidential is confidential
	 * @param aProtocolLevel protocol level
	 * @param aDealerIdList list of identifiers of the dealer
	 * @param aProtocolRequestTypeList list of protocol request types
	 * @param aDataFilter protocol data filter
	 * @return total count
	 */
	Long getProtocolRequestItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			Boolean aIsConfidential,
			BCnProtocolLevel aProtocolLevel,
			List<BCcDataId> aDealerIdList,
			List<BCnProtocolRequestType> aProtocolRequestTypeList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets protocol request state map
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aOwnerUserId user id
	 * @param aOwnerAreaType sales area type
	 * @param aKamDistrictId kam district id
	 * @param aSalesAreaId sales area id
	 * @param aIsProcessed is processed
	 * @param aProtocolRequestStateCollection protocol request state collection
	 * @param aProtocolRequestTypeCollection protocol request type collection
	 * @return protocol request state map
	 */
	Map<BCnProtocolRequestState, Integer> getProtocolRequestStateMap(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aOwnerUserId,
			BCnOwnerAreaType aOwnerAreaType,
			BCcDataId aKamDistrictId,
			BCcDataId aSalesAreaId,
			Boolean aIsProcessed,
			Collection<BCnProtocolRequestState> aProtocolRequestStateCollection,
			Collection<BCnProtocolRequestType> aProtocolRequestTypeCollection);

	/**
	 * Gets protocol request count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aResponsibleUserCondition responsible user condition
	 * @param aOwnerUserId user id
	 * @param aResponsibleUserId responsible user id
	 * @param aOwnerAreaType sales area type
	 * @param aKamDistrictId kam district id
	 * @param aSalesAreaId sales area id
	 * @param aCreatedAtStartDate created at start date
	 * @param aCreatedAtEndDate created at end date
	 * @param aIsProcessed is processed
	 * @param aProtocolRequestTypeCollection protocol request type collection
	 * @return count
	 */
	Long getProtocolRequestCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCiProtocolRequestResponsibleUserCondition aResponsibleUserCondition,
			BCcDataId aOwnerUserId,
			BCcDataId aResponsibleUserId,
			BCnOwnerAreaType aOwnerAreaType,
			BCcDataId aKamDistrictId,
			BCcDataId aSalesAreaId,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			Boolean aIsProcessed,
			Collection<BCnProtocolRequestType> aProtocolRequestTypeCollection);

	/**
	 * Gets protocol request responsible user list
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsProcessed is request processed
	 * @param aSearchPattern search pattern
	 * @return user list
	 */
	List<BCcUserEO> getProtocolRequestResponsibleUserList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsProcessed,
			String aSearchPattern);


	/* External protocol request */

	/**
	 * Gets external protocolRequest
	 *
	 * @param aExternalProtocolRequestId external protocolRequest id
	 * @param aLockMode lock mode
	 * @return external protocolRequest
	 */
	BCcExternalProtocolRequestEO getExternalProtocolRequest(BCcDataId aExternalProtocolRequestId, LockMode aLockMode);

	/**
	 * Inserts external protocolRequest
	 *
	 * @param aExternalProtocolRequestEO external protocolRequest
	 * @return external protocolRequest
	 */
	BCcExternalProtocolRequestEO insertExternalProtocolRequest(BCcExternalProtocolRequestEO aExternalProtocolRequestEO);

	/**
	 * @param aMarketId market id
	 * @param aExternalSystemItemCode external system code
	 * @param aIsExportNeeded is export needed
	 * @return external protocol list
	 */
	List<BCcExternalProtocolRequestEO> getExternalProtocolRequestList(
			BCcDataId aMarketId,
			String aExternalSystemItemCode,
			Boolean aIsExportNeeded);

	/**
	 * Gets external protocolRequest id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external protocolRequest id list
	 */
	List<BCcDataId> getExternalProtocolRequestIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/**
	 * Inserts external protocolRequest log
	 *
	 * @param aExternalProtocolRequestLogEO external protocolRequest log EO
	 * @return external protocolRequest log
	 */
	BCcExternalProtocolRequestLogEO insertExternalProtocolRequestLog(BCcExternalProtocolRequestLogEO aExternalProtocolRequestLogEO);

	/**
	 * Deletes external protocolRequest log
	 *
	 * @param aExternalProtocolRequestLogEO external protocolRequest log
	 */
	void deleteExternalProtocolRequestLog(BCcExternalProtocolRequestLogEO aExternalProtocolRequestLogEO);

	/* Protocol request solicitation */

	/**
	 * Gets protocol request solicitation
	 *
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aLockMode lock mode
	 * @return protocol request solicitation
	 */
	BCcProtocolRequestSolicitationEO getProtocolRequestSolicitation(BCcDataId aProtocolRequestId, LockMode aLockMode);

	/**
	 * Inserts protocol request solicitation
	 *
	 * @param aProtocolRequestSolicitationEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolRequestSolicitationEO insertProtocolRequestSolicitation(BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO);

	/**
	 * Deletes protocol request solicitation
	 *
	 * @param aProtocolRequestSolicitationEO EO to be deleted
	 */
	void deleteProtocolRequestSolicitation(BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO);

	/**
	 * Gets protocol request solicitation list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aDealerId the dealer id
	 * @param aCustomerId customer id
	 * @param aCustomerNationalIdent customer national ident
	 * @param aProtocolRequestState protocol request state
	 * @param aIsOriginalCarPoolSize original car pool size
	 * @param aCreatedAtStartDate created at start date
	 * @param aCreatedAtEndDate created at end date
	 * @param aOrderByCreateDate order by create date (desc)
	 * @param aRecordCount max record count
	 * @return protocol request solicitation list
	 */
	List<BCcProtocolRequestSolicitationEO> getProtocolRequestSolicitationList(
			BCcDataId aMarketMandantId, BCcDataId aDealerId,
			BCcDataId aCustomerId, String aCustomerNationalIdent,
			BCnProtocolRequestState aProtocolRequestState,
			Boolean aIsOriginalCarPoolSize,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			boolean aOrderByCreateDate,
			Integer aRecordCount);

	/**
	 * Gets the list of transactions connected to the given protocol request
	 *
	 * @param aProtocolRequestId the identifier of protocol request
	 * @return the list of protocol request transactions
	 */
	List<BCcTransactionEO> getProtocolRequestTransactionList(BCcDataId aProtocolRequestId);

	/**
	 * Inserts protocol request promo code
	 *
	 * @param aProtocolRequestPromoCodeEO protocol request promo code
	 * @return inserted protocol request promo code
	 */
	BCcProtocolRequestPromoCodeEO insertProtocolRequestPromoCode(BCcProtocolRequestPromoCodeEO aProtocolRequestPromoCodeEO);

	/**
	 * Deletes protocol request promo code
	 *
	 * @param aProtocolRequestPromoCodeEO protocol request promo code
	 */
	void deleteProtocolRequestPromoCode(BCcProtocolRequestPromoCodeEO aProtocolRequestPromoCodeEO);

	/**
	 * Inserts protocol request benefit
	 *
	 * @param aProtocolRequestBenefitEO protocol request benefit
	 * @return inserted protocol request benefit
	 */
	BCcProtocolRequestBenefitEO insertProtocolRequestBenefit(BCcProtocolRequestBenefitEO aProtocolRequestBenefitEO);

	/**
	 * Deletes protocol request benefit
	 *
	 * @param aProtocolRequestBenefitEO protocol request benefit
	 */
	void deleteProtocolRequestBenefit(BCcProtocolRequestBenefitEO aProtocolRequestBenefitEO);

	/* Protocol request car model */

	/**
	 * Gets protocol request car model EO
	 *
	 * @param aProtocolRequestCarModelId identifier of protocol request car model
	 * @param aLockMode the lock mode
	 * @return protocol request car model
	 */
	BCcProtocolRequestCarModelEO getProtocolRequestCarModel(BCcDataId aProtocolRequestCarModelId, LockMode aLockMode);

	/**
	 * Inserts protocol request car model
	 *
	 * @param aProtocolRequestCarModelEO EO to be inserted
	 * @return reloaded EO
	 */
	BCcProtocolRequestCarModelEO insertProtocolRequestCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO);

	/**
	 * Deletes protocol request car model
	 *
	 * @param aProtocolRequestCarModelEO EO to be deleted
	 */
	void deleteProtocolRequestCarModel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO);

	/**
	 * Gets protocol request car model list
	 *
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolRequestCarModelState protocol request car model state
	 * @param aCarModelVersionCode lcdv code
	 * @return protocol request car model list
	 */
	List<BCcProtocolRequestCarModelEO> getProtocolRequestCarModelList(
			BCcDataId aProtocolRequestId,
			BCnProtocolRequestCarModelState aProtocolRequestCarModelState,
			String aCarModelVersionCode);

	/**
	 * Get list of currently filtered protocol request car models
	 *
	 * @param aProtocolRequestCarModelId Identifier of the protocol request car model
	 * @return protocol request car model
	 */
	BCiProtocolRequestCarModelFlatItemOTO getProtocolRequestCarModelItem(BCcDataId aProtocolRequestCarModelId);

	/**
	 * Get list of currently filtered protocol request car models
	 *
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aDataFilter data filter
	 * @return protocol request car model list
	 */
	List<BCiProtocolRequestCarModelFlatItemOTO> getProtocolRequestCarModelItemList(
			BCcDataId aProtocolRequestId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol request car models
	 *
	 * @param aProtocolRequestId Identifier of the protocol request
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolRequestCarModelItemCount(BCcDataId aProtocolRequestId, BCiDataFilterITO<?> aDataFilter);


	/* Protocol request car model option */

	/**
	 * Get list of currently filtered car model option assignments
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelId car model id
	 * @param aCarModelOptionId identifier of the car model option id
	 * @param aCarModelOptionValidityRange car model option validity range
	 * @param aDefaultProtocolRequestCarModelOptionDiscount default protocol request car model option discount
	 * @param aTransactionId Identifier of the transaction
	 * @return protocol request car model option assignment
	 */
	BCiCarModelOptionAssignmentFlatItemOTO getProtocolRequestCarModelOptionAssignmentItem(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolRequestCarModelOptionDiscount,
			BCcDataId aTransactionId);

	/**
	 * Get list of currently filtered car model option assignments
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelId car model id
	 * @param aCarModelOptionValidityRange car model option validity range
	 * @param aDefaultProtocolRequestCarModelOptionDiscount default protocol request car model option discount
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter data filter
	 * @return car model option assignment
	 */
	List<BCiCarModelOptionAssignmentFlatItemOTO> getProtocolRequestCarModelOptionAssignmentItemList(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolRequestCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car model option assignments
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelId car model id
	 * @param aCarModelOptionValidityRange car model option validity range
	 * @param aDefaultProtocolRequestCarModelOptionDiscount default protocol request car model option discount
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolRequestCarModelOptionAssignmentItemCount(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDateRange aCarModelOptionValidityRange,
			BigDecimal aDefaultProtocolRequestCarModelOptionDiscount,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @return protocol request car model option
	 */
	BCcProtocolRequestCarModelOptionEO findProtocolRequestCarModelOption(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionId);

	/**
	 * Inserts new protocolRequest car model option
	 *
	 * @param aProtocolRequestCarModelOptionEO protocolRequest car model option
	 * @return inserted protocolRequest car model option
	 */
	BCcProtocolRequestCarModelOptionEO insertProtocolRequestCarModelOption(BCcProtocolRequestCarModelOptionEO aProtocolRequestCarModelOptionEO);

	/**
	 * Deletes protocolRequest car model option
	 *
	 * @param aProtocolRequestCarModelOptionEO protocolRequest car model option
	 */
	void deleteProtocolRequestCarModelOption(BCcProtocolRequestCarModelOptionEO aProtocolRequestCarModelOptionEO);

	/**
	 * Gets the list of the protocolRequest car model option transactions
	 *
	 * @param aProtocolRequestCarModelId identifier of the protocolRequest car model
	 * @param aTransactionId the identifier of the transaction
	 * @return the list of the protocolRequest car model option transactions
	 */
	List<BCcProtocolRequestCarModelOptionTransactionEO> getProtocolRequestCarModelOptionTransactionList(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Inserts new protocolRequest car model option transaction
	 *
	 * @param aProtocolRequestCarModelOptionTransactionEO protocolRequest car model option transaction
	 * @return reloaded protocolRequest car model option transaction
	 */
	BCcProtocolRequestCarModelOptionTransactionEO insertProtocolRequestCarModelOptionTransaction(BCcProtocolRequestCarModelOptionTransactionEO aProtocolRequestCarModelOptionTransactionEO);

	/**
	 * Deletes protocolRequest car model option transaction
	 *
	 * @param aProtocolRequestCarModelOptionTransactionEO protocolRequest car model option transaction
	 */
	void deleteProtocolRequestCarModelOptionTransaction(BCcProtocolRequestCarModelOptionTransactionEO aProtocolRequestCarModelOptionTransactionEO);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelOptionId the identifier of the car model option
	 * @param aTransactionId the identifier of the transaction
	 * @return protocol request car model option transaction
	 */
	BCcProtocolRequestCarModelOptionTransactionEO findProtocolRequestCarModelOptionTransaction(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId);

	/* Protocol request car model version */

	/**
	 * Get currently filtered car model version assignment
	 *
	 * @param aCarModelId car model id
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelVersionId Identifier of the car model version
	 * @return car model version assignment
	 */
	BCiCarModelVersionAssignmentFlatItemOTO getProtocolRequestCarModelVersionAssignmentItem(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionId);

	/**
	 * Get list of currently filtered car model version assignments
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelId car model id
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter data filter
	 * @return car model option assignment
	 */
	List<BCiCarModelVersionAssignmentFlatItemOTO> getProtocolRequestCarModelVersionAssignmentItemList(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available car model version assignments
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelId car model id
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter customer data filter
	 * @return total count
	 */
	Long getProtocolRequestCarModelVersionAssignmentItemCount(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get summary item
	 *
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelId car model id
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter customer data filter
	 * @return summary item
	 */
	BCiCarModelVersionAssignmentFlatItemOTO getProtocolRequestCarModelVersionAssignmentSummaryItem(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelVersionId the identifier of the car model version
	 * @return protocol car model version
	 */
	BCcProtocolRequestCarModelVersionEO findProtocolRequestCarModelVersion(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionId);

	/**
	 * Inserts new protocolRequest car model version
	 *
	 * @param aProtocolRequestCarModelVersionEO protocolRequest car model version
	 * @return inserted protocolRequest car model version
	 */
	BCcProtocolRequestCarModelVersionEO insertProtocolRequestCarModelVersion(BCcProtocolRequestCarModelVersionEO aProtocolRequestCarModelVersionEO);

	/**
	 * Deletes protocolRequest car model version
	 *
	 * @param aProtocolRequestCarModelVersionEO protocolRequest car model version
	 */
	void deleteProtocolRequestCarModelVersion(BCcProtocolRequestCarModelVersionEO aProtocolRequestCarModelVersionEO);

	/**
	 * Gets the list of the protocolRequest car model version transactions
	 *
	 * @param aProtocolRequestCarModelId identifier of the protocolRequest car model
	 * @param aTransactionId the identifier of the transaction
	 * @return the list of the protocolRequest car model version transactions
	 */
	List<BCcProtocolRequestCarModelVersionTransactionEO> getProtocolRequestCarModelVersionTransactionList(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aTransactionId);

	/**
	 * Inserts new protocol request car model version transaction
	 *
	 * @param aProtocolRequestCarModelVersionTransactionEO protocol request car model version transaction
	 * @return reloaded protocol request car model version transaction
	 */
	BCcProtocolRequestCarModelVersionTransactionEO insertProtocolRequestCarModelVersionTransaction(
			BCcProtocolRequestCarModelVersionTransactionEO aProtocolRequestCarModelVersionTransactionEO);

	/**
	 * Deletes protocolRequest car model version transaction
	 *
	 * @param aProtocolRequestCarModelVersionTransactionEO protocolRequest car model version transaction
	 */
	void deleteProtocolRequestCarModelVersionTransaction(BCcProtocolRequestCarModelVersionTransactionEO aProtocolRequestCarModelVersionTransactionEO);

	/**
	 * @param aProtocolRequestCarModelId the identifier of the protocol request car model
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aTransactionId the identifier of the transaction
	 * @return protocol request car model version transaction
	 */
	BCcProtocolRequestCarModelVersionTransactionEO findProtocolRequestCarModelVersionTransaction(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId);

	/* Protocol request contact person */

	/**
	 * Inserts protocol request contact person
	 *
	 * @param aProtocolRequestContactPersonEO protocol request contact person
	 * @return protocol request contact person
	 */
	BCcProtocolRequestContactPersonEO insertProtocolRequestContactPerson(BCcProtocolRequestContactPersonEO aProtocolRequestContactPersonEO);

	/* Protocol request dealer person */

	/**
	 * Inserts protocol request dealer person
	 *
	 * @param aProtocolRequestDealerPersonEO protocol request dealer person
	 * @return protocol request dealer person
	 */
	BCcProtocolRequestDealerPersonEO insertProtocolRequestDealerPerson(BCcProtocolRequestDealerPersonEO aProtocolRequestDealerPersonEO);

	/* Protocol request car pool profile */

	/**
	 * Inserts protocol request car pool profile
	 *
	 * @param aProtocolRequestCarPoolProfileEO protocol request car pool profile
	 * @return protocol request car pool profile
	 */
	BCcProtocolRequestCarPoolProfileEO insertProtocolRequestCarPoolProfile(
			BCcProtocolRequestCarPoolProfileEO aProtocolRequestCarPoolProfileEO);

	/* Protocol request car pool  */

	/**
	 * Inserts protocol request car pool
	 *
	 * @param aProtocolRequestCarPoolEO protocol request car pool
	 * @return protocol request car pool
	 */
	BCcProtocolRequestCarPoolEO insertProtocolRequestCarPool(BCcProtocolRequestCarPoolEO aProtocolRequestCarPoolEO);

	/* Protocol request state history */

	/**
	 * Inserts the protocol request state history
	 *
	 * @param aProtocolRequestStateHistoryEO protocol request state history
	 * @return reloaded protocol request state history
	 */
	BCcProtocolRequestStateHistoryEO insertProtocolRequestStateHistory(BCcProtocolRequestStateHistoryEO aProtocolRequestStateHistoryEO);

	/**
	 * Deletes the protocol request car state history
	 *
	 * @param aProtocolRequestStateHistoryEO protocol request state history
	 */
	void deleteProtocolRequestStateHistory(BCcProtocolRequestStateHistoryEO aProtocolRequestStateHistoryEO);
	/* Protocol request solicitation scoring kpi value */

	/**
	 * Inserts protocol request solicitation scoring kpi value
	 *
	 * @param aProtocolRequestSolicitationScoringKpiValueEO protocol request solicitation scoring kpi value
	 * @return protocol solicitation scoring kpi value
	 */
	BCcProtocolRequestSolicitationScoringKpiValueEO insertProtocolRequestSolicitationScoringKpiValue(
			BCcProtocolRequestSolicitationScoringKpiValueEO aProtocolRequestSolicitationScoringKpiValueEO);

	/**
	 * Deletes protocol request solicitation scoring kpi value
	 *
	 * @param aProtocolRequestSolicitationScoringKpiValueEO protocol request solicitation scoring kpi value
	 */
	void deleteProtocolRequestSolicitationScoringKpiValue(BCcProtocolRequestSolicitationScoringKpiValueEO aProtocolRequestSolicitationScoringKpiValueEO);

	/* Protocol solicitation */

	/**
	 * Gets protocol solicitation
	 *
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aLockMode lock mode
	 * @return protocol solicitation
	 */
	BCcProtocolSolicitationEO getProtocolSolicitation(BCcDataId aProtocolSolicitationId, LockMode aLockMode);

	/**
	 * Inserts protocol solicitation
	 *
	 * @param aProtocolSolicitationEO protocol solicitation
	 * @return protocol solicitation
	 */
	BCcProtocolSolicitationEO insertProtocolSolicitation(BCcProtocolSolicitationEO aProtocolSolicitationEO);

	/* Protocol solicitation car model */

	/**
	 * Finds protocol solicitation car model
	 *
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aCarModelId car model id
	 * @return protocol solicitation car model
	 */
	BCcProtocolSolicitationCarModelEO findProtocolSolicitationCarModel(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId);

	/**
	 * Finds protocol solicitation car model
	 *
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @return protocol solicitation car model
	 */
	BCcProtocolSolicitationCarModelEO findProtocolSolicitationOtherCarModels(BCcDataId aProtocolSolicitationId);

	/**
	 * Gets protocol solicitation car model
	 *
	 * @param aProtocolSolicitationCarModelId protocol solicitation car model id
	 * @param aLockMode lock mode
	 * @return protocol solicitation car model
	 */
	BCcProtocolSolicitationCarModelEO getProtocolSolicitationCarModel(BCcDataId aProtocolSolicitationCarModelId, LockMode aLockMode);

	/**
	 * Inserts protocol solicitation car model
	 *
	 * @param aProtocolSolicitationCarModelEO protocol solicitation car model
	 * @return protocol solicitation car model
	 */
	BCcProtocolSolicitationCarModelEO insertProtocolSolicitationCarModel(BCcProtocolSolicitationCarModelEO aProtocolSolicitationCarModelEO);

	/**
	 * Deletes protocol solicitation car model
	 *
	 * @param aProtocolSolicitationCarModelEO protocol solicitation car model
	 */
	void deleteProtocolSolicitationCarModel(BCcProtocolSolicitationCarModelEO aProtocolSolicitationCarModelEO);

	/**
	 * Get list of currently filtered protocol request car models
	 *
	 * @param aProtocolSolicitationId Identifier of the protocol solicitation
	 * @param aDataFilter data filter
	 * @return protocol request car model list
	 */
	List<BCiProtocolSolicitationCarModelFlatItemOTO> getProtocolSolicitationCarModelItemList(
			BCcDataId aProtocolSolicitationId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available protocol request car models
	 *
	 * @param aProtocolSolicitationId Identifier of the protocol solicitation
	 * @param aDataFilter data filter
	 * @return total count
	 */
	Long getProtocolSolicitationCarModelItemCount(BCcDataId aProtocolSolicitationId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets item
	 *
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aCarModelId protocol base condition car model id
	 * @return item
	 */
	BCiProtocolSolicitationCarModelFlatItemOTO getProtocolSolicitationCarModelItem(
			BCcDataId aProtocolSolicitationId,
			BCcDataId aCarModelId);

	/* Protocol solicitation  car pool */

	/**
	 * Gets protocol solicitation car pool
	 *
	 * @param aProtocolSolicitationCarPoolId protocol solicitation car pool id
	 * @param aLockMode lock mode
	 * @return protocol solicitation car pool
	 */
	BCcProtocolSolicitationCarPoolEO getProtocolSolicitationCarPool(BCcDataId aProtocolSolicitationCarPoolId, LockMode aLockMode);

	/**
	 * Inserts protocol solicitation car pool
	 *
	 * @param aProtocolSolicitationCarPoolEO protocol solicitation car pool
	 * @return protocol solicitation car pool
	 */
	BCcProtocolSolicitationCarPoolEO insertProtocolSolicitationCarPool(BCcProtocolSolicitationCarPoolEO aProtocolSolicitationCarPoolEO);

	/**
	 * Deletes protocol soliciation car pool
	 *
	 * @param aProtocolSolicitationCarPoolEO protocol solicitation car pool
	 */
	void deleteProtocolSolicitationCarPool(BCcProtocolSolicitationCarPoolEO aProtocolSolicitationCarPoolEO);


	/* Protocol solicitation document */

	/**
	 * Gets protocol solicitation document
	 *
	 * @param aProtocolSolicitationDocumentId protocol solicitation document id
	 * @param aLockMode lock mode
	 * @return protocol solicitation document
	 */
	BCcProtocolSolicitationDocumentEO getProtocolSolicitationDocument(BCcDataId aProtocolSolicitationDocumentId, LockMode aLockMode);

	/**
	 * Inserts protocol solicitation document
	 *
	 * @param aProtocolSolicitationDocumentEO protocol solicitation document
	 * @return protocol solicitation document
	 */
	BCcProtocolSolicitationDocumentEO insertProtocolSolicitationDocument(BCcProtocolSolicitationDocumentEO aProtocolSolicitationDocumentEO);

	/**
	 * Deletes protocol solicitation car model
	 *
	 * @param aProtocolSolicitationDocumentEO protocol solicitation document
	 */
	void deleteProtocolSolicitationDocument(BCcProtocolSolicitationDocumentEO aProtocolSolicitationDocumentEO);

	/* Protocol solicitation scoring kpi value */

	/**
	 * Inserts protocol solicitation scoring kpi value
	 *
	 * @param aProtocolSolicitationScoringKpiValueEO protocol solicitation scoring kpi value
	 * @return protocol solicitation scoring kpi value
	 */
	BCcProtocolSolicitationScoringKpiValueEO insertProtocolSolicitationScoringKpiValue(BCcProtocolSolicitationScoringKpiValueEO aProtocolSolicitationScoringKpiValueEO);

	/* Protocol solicitation transaction */

	/**
	 * Gets protocol solicitation transaction
	 *
	 * @param aProtocolSolicitationTransactionId protocol solicitation transaction id
	 * @param aLockMode lock mode
	 * @return protocol solicitation transaction
	 */
	BCcProtocolSolicitationTransactionEO getProtocolSolicitationTransaction(BCcDataId aProtocolSolicitationTransactionId, LockMode aLockMode);

	/**
	 * Inserts protocol solicitation transaction
	 *
	 * @param aProtocolSolicitationTransactionEO protocol solicitation transaction
	 * @return protocol solicitation transaction
	 */
	BCcProtocolSolicitationTransactionEO insertProtocolSolicitationTransaction(BCcProtocolSolicitationTransactionEO aProtocolSolicitationTransactionEO);

	/* Protocol solicitation analysis */

	/**
	 * Inserts protocol solicitation analysis kpi
	 *
	 * @param aProtocolSolicitationAnalysisKpiEO protocol solicitation analysis kpi
	 * @return inserted protocol solicitation analysis kpi
	 */
	BCcProtocolSolicitationAnalysisKpiEO insertProtocolSolicitationAnalysisKpi(BCcProtocolSolicitationAnalysisKpiEO aProtocolSolicitationAnalysisKpiEO);

	/**
	 * Deletes protocol solicitation analysis kpi
	 *
	 * @param aProtocolSolicitationAnalysisKpiEO protocol solicitation analysis kpi
	 */
	void deleteProtocolSolicitationAnalysisKpi(BCcProtocolSolicitationAnalysisKpiEO aProtocolSolicitationAnalysisKpiEO);

	/**
	 * Inserts protocol solicitation analysis car model
	 *
	 * @param aProtocolSolicitationAnalysisCarModelEO protocol solicitation analysis car model
	 * @return inserted protocol solicitation analysis car model
	 */
	BCcProtocolSolicitationAnalysisCarModelEO insertProtocolSolicitationAnalysisCarModel(BCcProtocolSolicitationAnalysisCarModelEO aProtocolSolicitationAnalysisCarModelEO);

	/**
	 * Deletes protocol solicitation analysis car model
	 *
	 * @param aProtocolSolicitationAnalysisCarModelEO protocol solicitation analysis car model
	 */
	void deleteProtocolSolicitationAnalysisCarModel(BCcProtocolSolicitationAnalysisCarModelEO aProtocolSolicitationAnalysisCarModelEO);

	/**
	 * Gets protocol solicitation analysis car models
	 *
	 * @param aScoringGroupProtocolBaseConditionId scoring group protocol base condition id
	 * @param aProtocolSolicitationAnalysisDataExist any related data records exists
	 * @return protocol solicitation analysis car model list
	 */
	List<BCcProtocolSolicitationAnalysisCarModelEO> getProtocolSolicitationAnalysisCarModelList(
			BCcDataId aScoringGroupProtocolBaseConditionId,
			Boolean aProtocolSolicitationAnalysisDataExist);

	/**
	 * Inserts protocol solicitation analysis data
	 *
	 * @param aProtocolSolicitationAnalysisDataEO protocol solicitation analysis data
	 * @return inserted protocol solicitation analysis data
	 */
	BCcProtocolSolicitationAnalysisDataEO insertProtocolSolicitationAnalysisData(BCcProtocolSolicitationAnalysisDataEO aProtocolSolicitationAnalysisDataEO);

	/**
	 * Deletes protocol solicitation analysis data
	 *
	 * @param aProtocolSolicitationAnalysisDataEO protocol solicitation analysis data
	 */
	void deleteProtocolSolicitationAnalysisData(BCcProtocolSolicitationAnalysisDataEO aProtocolSolicitationAnalysisDataEO);

	/**
	 * Gets protocol solicitation analysis data list
	 *
	 * @param aProtocolSolicitationAnalysisKpiId protocol solicitation analysis kpi id
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @return protocol solicitation analysis data list
	 */
	List<BCcProtocolSolicitationAnalysisDataEO> getProtocolSolicitationAnalysisDataList(
			BCcDataId aProtocolSolicitationAnalysisKpiId,
			BCcDataId aProtocolBaseConditionId);

	/**
	 * Gets source data for solicitation analysisF
	 *
	 * @param aScouringGroupId scoring group id
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolRequestStateChangedAt protocol request state changed at
	 * @param aProtocolRequestStateCollection protocol request state collection
	 * @return source data list
	 */
	List<BCiProtocolSolicitationAnalysisSourceDataItemOTO> getProtocolSolicitationAnalysisSourceDataItem(
			BCcDataId aScouringGroupId,
			BCcDataId aProtocolBaseConditionId,
			BCcDateRange aProtocolRequestStateChangedAt,
			Collection<BCnProtocolRequestState> aProtocolRequestStateCollection);

	/* Protocol solicitation analysis car model */

	/**
	 * Gets the protocol solicitation analysis car model flat item
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request
	 * @param aScoringGroupCarModelStateCollection scoring group car model state collection
	 * @param aCarModelId the identifier of the car model
	 * @param aFieldDefinitionList the field definition list
	 * @return the protocol solicitation analysis car model flat item
	 */
	BCiProtocolSolicitationAnalysisCarModelFlatItemOTO getProtocolSolicitationAnalysisCarModelFlatItem(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Collection<BCnScoringGroupCarModelState> aScoringGroupCarModelStateCollection,
			BCcDataId aCarModelId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList);

	/**
	 * Gets the list of the protocol authorization car model flat items
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request
	 * @param aScoringGroupCarModelStateCollection scoring group car model state collection
	 * @param aFieldDefinitionList field definition list
	 * @param aDataFilter the data filter
	 * @return the list of the protocol solicitation analysis car model flat items
	 */
	List<BCiProtocolSolicitationAnalysisCarModelFlatItemOTO> getProtocolSolicitationAnalysisCarModelFlatItemList(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Collection<BCnScoringGroupCarModelState> aScoringGroupCarModelStateCollection,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the protocol solicitation analysis car models
	 *
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request
	 * @param aScoringGroupCarModelStateCollection scoring group car model state collection
	 * @param aFieldDefinitionList field definition list
	 * @param aDataFilter the data filter
	 * @return the number of the protocol solicitation analysis car models
	 */
	Long getProtocolSolicitationAnalysisCarModelItemCount(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Collection<BCnScoringGroupCarModelState> aScoringGroupCarModelStateCollection,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aCarModelId the identifier of the car model
	 * @param aFieldDefinitionList field definition list
	 * @return zone manager sales area tree flat item list
	 */
	List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisZoneManagerSalesAreaTreeFlatItemList(
			@NotNull BCcDataId aScoringGroupId,
			@NotNull BCcDataId aCarModelId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList);

	/**
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aCarModelId the identifier of the car model
	 * @param aZoneManagerSalesAreaId the identifier of the zone manager sales area
	 * @param aFieldDefinitionList field definition list
	 * @return dealer sales area tree flat item list
	 */
	List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisDealerSalesAreaTreeFlatItemList(
			@NotNull BCcDataId aScoringGroupId,
			@NotNull BCcDataId aCarModelId,
			@NotNull BCcDataId aZoneManagerSalesAreaId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList);

	/**
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aCarModelId the identifier of the car model
	 * @param aDealerSalesAreaId the identifier of the dealer sales area
	 * @param aFieldDefinitionList field definition list
	 * @return dealer tree flat item list
	 */
	List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisDealerTreeFlatItemList(
			@NotNull BCcDataId aScoringGroupId,
			@NotNull BCcDataId aCarModelId,
			@NotNull BCcDataId aDealerSalesAreaId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList);

	/**
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aCarModelId the identifier of the car model
	 * @param aDealerId the identifier of the dealer
	 * @param aFieldDefinitionList field definition list
	 * @return dealer person tree flat item list
	 */
	List<BCiProtocolSolicitationAnalysisTreeFlatItemOTO> getProtocolSolicitationAnalysisDealerPersonTreeFlatItemList(
			@NotNull BCcDataId aScoringGroupId,
			@NotNull BCcDataId aCarModelId,
			@NotNull BCcDataId aDealerId,
			List<BCiProtocolSolicitationAnalysisScoringLevelFieldDefinition> aFieldDefinitionList);

	/* Profitability study */

	/**
	 * Gets profitability study EO
	 *
	 * @param aProfitabilityStudyId identifier of profitability study
	 * @param aLockMode the lock mode
	 * @return profitability study
	 */
	BCcProfitabilityStudyEO getProfitabilityStudy(BCcDataId aProfitabilityStudyId, LockMode aLockMode);

	/**
	 * Inserts profitability study
	 *
	 * @param aProfitabilityStudyEO profitability study
	 * @return profitability study
	 */
	BCcProfitabilityStudyEO insertProfitabilityStudy(BCcProfitabilityStudyEO aProfitabilityStudyEO);

	/**
	 * Deletes profitability study
	 *
	 * @param aProfitabilityStudyEO study
	 */
	void deleteProfitabilityStudy(BCcProfitabilityStudyEO aProfitabilityStudyEO);

	/**
	 * Gets the list of profitability studies
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aProfitabilityStudyStateCollection the profitability study state filter
	 * @param aExpiredAtStartDate the expiredAt (start date)
	 * @param aExpiredAtEndDate the expiredAt (end date)
	 * @return the list of profitability studies
	 */
	List<BCcProfitabilityStudyEO> getProfitabilityStudyList(
			BCcDataId aMarketMandantId,
			Collection<BCnProfitabilityStudyState> aProfitabilityStudyStateCollection,
			Date aExpiredAtStartDate,
			Date aExpiredAtEndDate);

	/**
	 * Deletes profitability study car model
	 *
	 * @param aProfitabilityStudyCarModelEO profitability study car model
	 * @return inserted EO
	 */
	BCcProfitabilityStudyCarModelEO insertProfitabilityStudyCarModel(BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO);

	/**
	 * Deletes profitability study car model
	 *
	 * @param aProfitabilityStudyCarModelEO profitability study car model
	 */
	void deleteProfitabilityStudyCarModel(BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO);

	/**
	 * Deletes profitability study car model version
	 *
	 * @param aProfitabilityStudyCarModelVersionEO profitability study car model version
	 * @return inserted EO
	 */
	BCcProfitabilityStudyCarModelVersionEO insertProfitabilityStudyCarModelVersion(BCcProfitabilityStudyCarModelVersionEO aProfitabilityStudyCarModelVersionEO);

	/**
	 * Deletes profitability study car model version option
	 *
	 * @param aProfitabilityStudyCarModelVersionOptionEO profitability study car model version option
	 * @return inserted EO
	 */
	BCcProfitabilityStudyCarModelVersionOptionEO insertProfitabilityStudyCarModelVersionOption(BCcProfitabilityStudyCarModelVersionOptionEO aProfitabilityStudyCarModelVersionOptionEO);

	/**
	 * Inserts profitability study message
	 *
	 * @param aProfitabilityStudyMessageEO profitability study message
	 * @return profitability study message
	 */
	BCcProfitabilityStudyMessageEO insertProfitabilityStudyMessage(BCcProfitabilityStudyMessageEO aProfitabilityStudyMessageEO);

	/**
	 * Deletes profitability study message
	 *
	 * @param aProfitabilityStudyMessageEO profitability study message
	 */
	void deleteProfitabilityStudyMessage(BCcProfitabilityStudyMessageEO aProfitabilityStudyMessageEO);

	/**
	 * Inserts profitability study message parameter
	 *
	 * @param aProfitabilityStudyMessageParameterEO profitability study message parameter
	 * @return profitability study message parameter
	 */
	BCcProfitabilityStudyMessageParameterEO insertProfitabilityStudyMessageParameter(BCcProfitabilityStudyMessageParameterEO aProfitabilityStudyMessageParameterEO);

	/**
	 * Deletes profitability study message parameter
	 *
	 * @param aProfitabilityStudyMessageParameterEO profitability study message parameter
	 */
	void deleteProfitabilityStudyMessageParameter(BCcProfitabilityStudyMessageParameterEO aProfitabilityStudyMessageParameterEO);


	/* External opportunity */

	/**
	 * Gets  external opportunity
	 *
	 * @param aExternalOpportunityId Identifier of the external opportunity
	 * @param aLockMode Lock mode
	 * @return external opportunity
	 */
	BCcOpportunityEO getOpportunity(BCcDataId aExternalOpportunityId, LockMode aLockMode);

	/**
	 * @param aOpportunityCode opportunity code
	 * @return opportunity
	 */
	BCcOpportunityEO findOpportunity(
			String aOpportunityCode);

	/**
	 * Inserts new  external opportunity
	 *
	 * @param aOpportunityEO ExternalOpportunity EO
	 * @return reloaded  external opportunity
	 */
	BCcOpportunityEO insertOpportunity(BCcOpportunityEO aOpportunityEO);

	/**
	 * Deletes the  external opportunity
	 *
	 * @param aExternalOpportunityEO external opportunity EO
	 */
	void deleteOpportunity(BCcOpportunityEO aExternalOpportunityEO);

	/**
	 * List of external opportunities
	 *
	 * @param aCustomerId customer id
	 * @param aMarketMandantId market mandant id
	 * @param aProtocolId protocol id
	 * @param aAssignedToProtocol assigned to protocol
	 * @param aMaxProtocolCount max protocol count
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolRequestAssigned protocol request assigned
	 * @param aOpportunityTypeCollection opportunity type collection
	 * @param aOpportunityStateCollection opportunity state collection
	 * @return list of opportunity
	 */
	List<BCcOpportunityEO> getOpportunityList(
			BCcDataId aCustomerId,
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolId,
			Boolean aAssignedToProtocol,
			Integer aMaxProtocolCount,
			BCcDataId aProtocolRequestId,
			Boolean aProtocolRequestAssigned,
			Collection<BCnOpportunityType> aOpportunityTypeCollection,
			Collection<BCnOpportunityState> aOpportunityStateCollection);

	/**
	 * Inserts opportunity protocol
	 *
	 * @param aOpportunityProtocolEO opportunity protocol
	 * @return inserted opportunity protocol
	 */
	BCcOpportunityProtocolEO insertOpportunityProtocol(BCcOpportunityProtocolEO aOpportunityProtocolEO);

	/**
	 * Gets opportunity protocol list
	 *
	 * @param aProtocolId protocol id
	 * @param aOpportunityStateCollection opportunity state collection
	 * @return opportunity protocol list
	 */
	List<BCcOpportunityProtocolEO> getOpportunityProtocolList(
			BCcDataId aProtocolId,
			Collection<BCnOpportunityState> aOpportunityStateCollection);

	/* Supportive methods */

	/**
	 * Gets the list of zip codes from the customer and customer person data
	 *
	 * @param aMarketId The identifier of the mandant
	 * @param aZipCodeEquals Zip code equals
	 * @param aZipCodeBeginsWith Zip code begins with
	 * @param aStartZipCode Zip code start pattern
	 * @param aEndZipCode Zip code end pattern
	 * @return the list of zip codes
	 */
	List<String> getCustomerOrCustomerPersonZipCodeList(
			BCcDataId aMarketId,
			String aZipCodeEquals,
			String aZipCodeBeginsWith,
			String aStartZipCode,
			String aEndZipCode);

}