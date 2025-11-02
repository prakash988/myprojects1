package com.bcpraha.prj.psafs.dal.dao.finance;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationGroupType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.document.BCiFinancialApprovalDocumentTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.request.BCiFinancialApprovalRequestTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.tooltip.BCiFinancialApprovalTooltipItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.user.BCiFinancialApprovalUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiAvailableFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.request.BCiFinancialApprovalRequestItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.BCiFinancialApprovalTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRuleVersionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEmailNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestMessageEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalStateHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTooltipEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeAuthorizationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO}
 * </p>
 * <p>
 * Description: Finance DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.04.2022 12:36
 */
public interface BCiFinanceDAO extends BCiCommonDAO {

	/* Financial Approval */

	/**
	 * Gets financial approval
	 *
	 * @param aFinancialApprovalId Identifier of the financial approval
	 * @param aLockMode Lock mode
	 * @return financial approval
	 */
	BCcFinancialApprovalEO getFinancialApproval(BCcDataId aFinancialApprovalId, LockMode aLockMode);

	/**
	 * Inserts new financial approval
	 *
	 * @param aFinancialApprovalEO Financial Approval EO
	 * @return reloaded financial approval
	 */
	BCcFinancialApprovalEO insertFinancialApproval(BCcFinancialApprovalEO aFinancialApprovalEO);

	/**
	 * Deletes the financial approval
	 *
	 * @param aFinancialApprovalEO Financial Approval EO
	 */
	void deleteFinancialApproval(BCcFinancialApprovalEO aFinancialApprovalEO);

	/**
	 * @param aMarketMandantIdCollection market mandant id collection
	 * @param aProtocolId protocol id
	 * @param aEffectiveProtocolId effective protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aFinancialApprovalStateCollection finance approval state
	 * @param aFinancialApprovalAuthorizationGroupState financial approval authorization state of a ranking group
	 * @param aValidationStartedDateRange validation started date range
	 * @param aPendingOpinionAuthorizationExists pending opinion authorization exists
	 * @param aStringProperty string property
	 * @return list of financial approvals
	 */
	List<BCcFinancialApprovalEO> getFinancialApprovalList(
			Collection<BCcDataId> aMarketMandantIdCollection,
			BCcDataId aProtocolId,
			BCcDataId aEffectiveProtocolId,
			BCcDataId aProtocolRequestId,
			Collection<BCnFinancialApprovalState> aFinancialApprovalStateCollection,
			BCnFinancialApprovalAuthorizationState aFinancialApprovalAuthorizationGroupState,
			BCcDateRange aValidationStartedDateRange,
			Boolean aPendingOpinionAuthorizationExists,
			Pair<BCnFinancialApprovalPropertyType, String> aStringProperty);

	/**
	 * Gets financial approval Item List
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aFinancialApprovalAuthorizationGroupIdCollection financial approval authorization group id collection
	 * @param aDataFilter data filter
	 * @return financial approval item list
	 */
	List<BCiFinancialApprovalItemOTO> getFinancialApprovalItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval id list
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aFinancialApprovalAuthorizationGroupIdCollection financial approval authorization group id collection
	 * @param aIsConfidential is confidential
	 * @param aDataFilter data filter
	 * @return financial approval id list
	 */
	List<BCcDataId> getFinancialApprovalIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			Boolean aIsConfidential,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval id list
	 *
	 * @param aMinimalFinancialApprovalId min id
	 * @param aRecordCount record count
	 * @return financial approval id
	 */
	List<BCcDataId> getFinancialApprovalIdList(BCcDataId aMinimalFinancialApprovalId, Integer aRecordCount);

	/**
	 * Resolves existence of financial approval
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @return true if any FA exists
	 */
	boolean resolveFinancialApprovalExist(BCcDataId aMarketId, BCcDataId aMandantId);

	/**
	 * Gets financial approval Item Count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aFinancialApprovalAuthorizationGroupIdCollection financial approval authorization group id collection
	 * @param aDataFilter data filter
	 * @return financial approval item count
	 */
	Long getFinancialApprovalItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Finds bonus number sequence for the market mandant.
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aYear year
	 * @return Financial Approval number sequence
	 */
	BCcFinancialApprovalNumberSequenceEO findOrCreateFinancialApprovalNumberSequence(
			BCcDataId aMarketMandantId,
			Integer aYear);

	/* Available financial approval */

	/**
	 * Gets available financial approval item list
	 *
	 * @param aCustomerId id
	 * @param aProtocolId id
	 * @param aMandantId id
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential
	 * @param aDataFilter data filter
	 * @return available financial approval item list
	 */
	List<BCiAvailableFinancialApprovalItemOTO> getAvailableFinancialApprovalItemList(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aMandantId,
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets available financial approval item count
	 *
	 * @param aCustomerId id
	 * @param aProtocolId id
	 * @param aMarketMandantId id
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential
	 * @param aDataFilter data filter
	 * @return available financial approval item count
	 */
	Long getAvailableFinancialApprovalItemCount(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aMarketMandantId,
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential, BCiDataFilterITO<?> aDataFilter);

	/* External financial approval */

	/**
	 * Gets external financialApproval
	 *
	 * @param aExternalFinancialApprovalId external financial approval id
	 * @param aLockMode lock mode
	 * @return external financialApproval
	 */
	BCcExternalFinancialApprovalEO getExternalFinancialApproval(BCcDataId aExternalFinancialApprovalId, LockMode aLockMode);

	/**
	 * Inserts external financialApproval
	 *
	 * @param aExternalFinancialApprovalEO external financial approval
	 * @return external financialApproval
	 */
	BCcExternalFinancialApprovalEO insertExternalFinancialApproval(BCcExternalFinancialApprovalEO aExternalFinancialApprovalEO);

	/**
	 * Gets external financialApproval id list
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external financialApproval id list
	 */
	List<BCcDataId> getExternalFinancialApprovalIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/* External financialApproval log */

	/**
	 * Inserts external financialApproval log
	 *
	 * @param aExternalFinancialApprovalLogEO external financialApproval log EO
	 * @return external financialApproval log
	 */
	BCcExternalFinancialApprovalLogEO insertExternalFinancialApprovalLog(BCcExternalFinancialApprovalLogEO aExternalFinancialApprovalLogEO);

	/**
	 * Deletes external financialApproval log
	 *
	 * @param aExternalFinancialApprovalLogEO external financialApproval log
	 */
	void deleteExternalFinancialApprovalLog(BCcExternalFinancialApprovalLogEO aExternalFinancialApprovalLogEO);

	/* Financial approval authorization */

	/**
	 * Gets financial approval authorization
	 *
	 * @param aFinancialApprovalAuthorizationId Identifier of the financial approval authorization
	 * @param aLockMode Lock mode
	 * @return financial approval authorization
	 */
	BCcFinancialApprovalAuthorizationEO getFinancialApprovalAuthorization(BCcDataId aFinancialApprovalAuthorizationId, LockMode aLockMode);

	/**
	 * Insert financial approval authorization eo.
	 *
	 * @param aFinancialApprovalAuthorizationEO financial approval authorization eo
	 * @return reloaded financial approval authorization eo
	 */
	BCcFinancialApprovalAuthorizationEO insertFinancialApprovalAuthorization(BCcFinancialApprovalAuthorizationEO aFinancialApprovalAuthorizationEO);

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aFinancialApprovalAuthorizationGroupId identifier of the financial approval authorization group
	 * @param aUserRole user role
	 * @param aFinancialApprovalStateCollection financial approval state collection
	 * @param aFinancialApprovalAuthorizationStateCollection financial approval authorization state collection
	 * @return authorization count
	 */
	Long getFinancialApprovalAuthorizationCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			BCnUserRole aUserRole,
			Collection<BCnFinancialApprovalState> aFinancialApprovalStateCollection,
			Collection<BCnFinancialApprovalAuthorizationState> aFinancialApprovalAuthorizationStateCollection);

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aIsConfidential is confidential
	 * @param aUserRole user role
	 * @param aFinancialApprovalStateCollection financial approval state collection
	 * @param aFinancialApprovalAuthorizationStateCollection financial approval authorization state collection
	 * @return authorization list
	 */
	List<BCcFinancialApprovalAuthorizationEO> getFinancialApprovalAuthorizationList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Boolean aIsConfidential,
			BCnUserRole aUserRole,
			Collection<BCnFinancialApprovalState> aFinancialApprovalStateCollection,
			Collection<BCnFinancialApprovalAuthorizationState> aFinancialApprovalAuthorizationStateCollection);

	/**
	 * Gets financial approval authorization Item List
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aDataFilter data filter
	 * @return financial approval authorization item list
	 */
	List<BCiFinancialApprovalAuthorizationFlatItemOTO> getFinancialApprovalAuthorizationItemList(
			BCcDataId aFinancialApprovalId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval authorization Item Count
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aDataFilter data filter
	 * @return financial approval authorization item count
	 */
	Long getFinancialApprovalAuthorizationItemCount(
			BCcDataId aFinancialApprovalId,
			BCiDataFilterITO<?> aDataFilter);

	/* Financial Approval Authorization Ranking Group */

	/**
	 * Gets the financial approval authorization ranking group
	 *
	 * @param aFinancialAuthorizationRankingGroupId the identifier of the financial approval authorization ranking group
	 * @param aLockMode the lock mode
	 * @return the financial approval authorization ranking group
	 */
	BCcFinancialApprovalAuthorizationRankingGroupEO getFinancialApprovalAuthorizationRankingGroup(
			BCcDataId aFinancialAuthorizationRankingGroupId,
			LockMode aLockMode);

	/**
	 * Insert financial approval authorization ranking group eo.
	 *
	 * @param aFinancialApprovalAuthorizationRankingGroupEO financial approval authorization ranking group eo
	 * @return reloaded financial approval authorization ranking group eo
	 */
	BCcFinancialApprovalAuthorizationRankingGroupEO insertFinancialApprovalAuthorizationRankingGroup(
			BCcFinancialApprovalAuthorizationRankingGroupEO aFinancialApprovalAuthorizationRankingGroupEO);

	/**
	 * @param aFinancialApprovalState financial approval state
	 * @param aFinancialApprovalAuthorizationGroupState financial approval authorization state of a ranking group
	 * @param aValidationStartedDateRange validation started date range
	 * @param aNotificationSentAtDateRange notification sent at date range
	 * @param aNotificationSentAtIsNull notification sent at is null
	 * @return list of financial approval authorization ranking group ids
	 */
	List<BCcDataId> getFinancialApprovalAuthorizationRankingGroupIdList(
			BCnFinancialApprovalState aFinancialApprovalState,
			BCnFinancialApprovalAuthorizationState aFinancialApprovalAuthorizationGroupState,
			BCcDateRange aValidationStartedDateRange,
			BCcDateRange aNotificationSentAtDateRange,
			Boolean aNotificationSentAtIsNull);

	/* Financial Approval Request */

	/**
	 * Inserts financial approval request
	 *
	 * @param aFinancialApprovalRequestEO financial approval request EO
	 * @return reloaded financial approval request
	 */
	BCcFinancialApprovalRequestEO insertFinancialApprovalRequest(BCcFinancialApprovalRequestEO aFinancialApprovalRequestEO);

	/**
	 * Gets the financial approval request
	 *
	 * @param aFinancialApprovalRequestId the identifier of the financial approval request
	 * @param aLockMode the lock mode
	 * @return the financial approval request
	 */
	BCcFinancialApprovalRequestEO getFinancialApprovalRequest(BCcDataId aFinancialApprovalRequestId, LockMode aLockMode);

	/**
	 * Gets financial approval request Item List
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aFinancialApprovalAuthorizationGroupIdCollection financial approval authorization group id collection
	 * @param aDataFilter data filter
	 * @return financial approval request item list
	 */
	List<BCiFinancialApprovalRequestItemOTO> getFinancialApprovalRequestItemList(
			BCcDataId aFinancialApprovalId,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval request Item Count
	 *
	 * @param aFinancialApprovalId identifier of the financial approval
	 * @param aFinancialApprovalAuthorizationGroupIdCollection financial approval authorization group id collection
	 * @param aDataFilter data filter
	 * @return financial approval request item count
	 */
	Long getFinancialApprovalRequestItemCount(
			BCcDataId aFinancialApprovalId,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			BCiDataFilterITO<?> aDataFilter);

	/* Financial approval request type */

	/**
	 * Gets the financial approval request type
	 *
	 * @param aFinancialApprovalRequestTypeId the identifier of the financial approval request type
	 * @param aLockMode the lock mode
	 * @return the financial approval request type
	 */
	BCcFinancialApprovalRequestTypeEO getFinancialApprovalRequestType(BCcDataId aFinancialApprovalRequestTypeId, LockMode aLockMode);

	/**
	 * Inserts financial approval request type EO
	 *
	 * @param aFinancialApprovalRequestTypeEO EO to insert
	 * @return reloaded EO
	 */
	BCcFinancialApprovalRequestTypeEO insertFinancialApprovalRequestType(BCcFinancialApprovalRequestTypeEO aFinancialApprovalRequestTypeEO);

	/**
	 * Deletes financial approval request type EO
	 *
	 * @param aFinancialApprovalRequestTypeEO financial approval request type EO to delete
	 */
	void deleteFinancialApprovalRequestType(BCcFinancialApprovalRequestTypeEO aFinancialApprovalRequestTypeEO);

	/**
	 * Resolves if the financial approval request type is referenced or not.
	 *
	 * @param aFinancialApprovalRequestTypeId teh identifier of the financial approval request type
	 * @return <code>true</code> if the financial approval request type is referenced
	 */
	boolean resolveIsFinancialApprovalRequestTypeReferenced(BCcDataId aFinancialApprovalRequestTypeId);

	/**
	 * Gets a financial approval request type list
	 *
	 * @param aFinancialApprovalRequestTypeName financial approval request type name
	 * @return list of financial approval request types
	 */
	List<BCcFinancialApprovalRequestTypeEO> getFinancialApprovalRequestTypeList(String aFinancialApprovalRequestTypeName);

	/**
	 * Gets financial approval request type item list
	 *
	 * @param aDataFilter data filter
	 * @return financial approval request type item list
	 */
	List<BCiFinancialApprovalRequestTypeItemOTO> getFinancialApprovalRequestTypeItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval request type item count
	 *
	 * @param aDataFilter data filter
	 * @return financial approval request type item count
	 */
	Long getFinancialApprovalRequestTypeItemCount(BCiDataFilterITO<?> aDataFilter);

	/* Financial approval request authorization group */

	/**
	 * Inserts financial approval request authorization group
	 *
	 * @param aFinancialApprovalRequestAuthorizationGroupEO financial approval request authorization group EO
	 * @return reloaded financial approval request authorization group
	 */
	BCcFinancialApprovalRequestAuthorizationGroupEO insertFinancialApprovalRequestAuthorizationGroup(
			BCcFinancialApprovalRequestAuthorizationGroupEO aFinancialApprovalRequestAuthorizationGroupEO);

	/**
	 * Gets financial approval request authorization group
	 *
	 * @param aFinancialApprovalRequestAuthorizationGroupId financial approval request authorization group id
	 * @param aLockMode lock mode
	 * @return financial approval request authorization group
	 */
	BCcFinancialApprovalRequestAuthorizationGroupEO getFinancialApprovalRequestAuthorizationGroup(
			BCcDataId aFinancialApprovalRequestAuthorizationGroupId,
			LockMode aLockMode);


	/* Financial approval request message */

	/**
	 * Inserts financial approval request message
	 *
	 * @param aFinancialApprovalRequestMessageEO financial approval request message EO
	 * @return reloaded financial approval request message
	 */
	BCcFinancialApprovalRequestMessageEO insertFinancialApprovalRequestMessage(BCcFinancialApprovalRequestMessageEO aFinancialApprovalRequestMessageEO);

	/**
	 * Gets financial approval request message document
	 *
	 * @param aFinancialApprovalRequestMessageDocumentId financial approval request message document id
	 * @param aLockMode lock mode
	 * @return financial approval request message document
	 */
	BCcFinancialApprovalRequestMessageDocumentEO getFinancialApprovalRequestMessageDocument(
			BCcDataId aFinancialApprovalRequestMessageDocumentId,
			LockMode aLockMode);

	/**
	 * Inserts financial approval request message document
	 *
	 * @param aFinancialApprovalRequestMessageDocumentEO financial approval request message document EO
	 * @return reloaded financial approval request message document
	 */
	BCcFinancialApprovalRequestMessageDocumentEO insertFinancialApprovalRequestMessageDocument(BCcFinancialApprovalRequestMessageDocumentEO aFinancialApprovalRequestMessageDocumentEO);

	/* Financial approval authorization group */

	/**
	 * Gets financial approval authorization group
	 *
	 * @param aFinancialApprovalAuthorizationGroupId financial approval authorization group id
	 * @param aLockMode lock mode
	 * @return financial approval authorization group
	 */
	BCcFinancialApprovalAuthorizationGroupEO getFinancialApprovalAuthorizationGroup(
			BCcDataId aFinancialApprovalAuthorizationGroupId,
			LockMode aLockMode);

	/**
	 * Finds financialApprovalAuthorizationGroupEO or null
	 *
	 * @param aFinancialApprovalId financial approval id
	 * @param aUserRole user role
	 * @return financialApprovalAuthorizationGroupEO or null
	 */
	BCcFinancialApprovalAuthorizationGroupEO findFinancialApprovalUserRoleDependantAuthorizationGroup(
			BCcDataId aFinancialApprovalId,
			BCnUserRole aUserRole);

	/**
	 * Finds financialApprovalAuthorizationGroupEO or null
	 *
	 * @return financialApprovalAuthorizationGroupEO or null
	 */
	BCcFinancialApprovalAuthorizationGroupEO findFinancialApprovalCreatorAuthorizationGroup();

	/**
	 * @param aFinancialApprovalAuthorizationGroupIdCollection financial approval authorization group id list
	 * @param aExcludedFinancialApprovalAuthorizationGroupIdCollection excluded financial approval authorization group id collection
	 * @param aAuthorizationGroupType financial approval authorization group type
	 * @param aAuthorizationLevel financial approval authorization level
	 * @param aUserRole user role
	 * @param aFinancialApprovalId financial approval id
	 * @param aSearchPattern search pattern
	 * @return financial approval authorization group list
	 */
	List<BCcFinancialApprovalAuthorizationGroupEO> getFinancialApprovalAuthorizationGroupList(
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			Collection<BCcDataId> aExcludedFinancialApprovalAuthorizationGroupIdCollection,
			BCnFinancialApprovalAuthorizationGroupType aAuthorizationGroupType,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCnUserRole aUserRole,
			BCcDataId aFinancialApprovalId,
			String aSearchPattern);

	/* Financial Approval Customer Category */

	/**
	 * Gets the financial approval customer category
	 *
	 * @param aFinancialApprovalCustomerCategoryId the identifier of the financial approval customer category
	 * @param aLockMode the lock mode
	 * @return the financial approval customer category
	 */
	BCcFinancialApprovalCustomerCategoryEO getFinancialApprovalCustomerCategory(
			BCcDataId aFinancialApprovalCustomerCategoryId,
			LockMode aLockMode);

	/**
	 * @param aCustomerBusinessTypeId customer business type id
	 * @param aCustomerBusinessTypeIdCollection customer business type ids
	 * @return financial approval customer category list
	 */
	List<BCcFinancialApprovalCustomerCategoryEO> getFinancialApprovalCustomerCategoryList(
			BCcDataId aCustomerBusinessTypeId,
			Collection<BCcDataId> aCustomerBusinessTypeIdCollection);

	/* Financial Approval Car Segment */

	/**
	 * Gets the financial approval car segment
	 *
	 * @param aFinancialApprovalCarSegmentId the identifier of the financial approval car segment
	 * @param aLockMode the lock mode
	 * @return the financial approval car segment
	 */
	BCcFinancialApprovalCarSegmentEO getFinancialApprovalCarSegment(BCcDataId aFinancialApprovalCarSegmentId, LockMode aLockMode);

	/**
	 * @param aCarUtilizationTypeCollection car utilization type list
	 * @param aIsDefault the default car segment filter
	 * @return financial approval car segment list
	 */
	List<BCcFinancialApprovalCarSegmentEO> getFinancialApprovalCarSegmentList(
			Collection<BCnCarUtilizationType> aCarUtilizationTypeCollection,
			Boolean aIsDefault);

	/* Financial Approval Document */

	/**
	 * Gets financial approval document
	 *
	 * @param aFinancialApprovalDocumentId financial approval document id
	 * @param aLockMode lock mode
	 * @return financial approval document
	 */
	BCcFinancialApprovalDocumentEO getFinancialApprovalDocument(BCcDataId aFinancialApprovalDocumentId, LockMode aLockMode);

	/**
	 * Inserts the financial approval document
	 *
	 * @param aFinancialApprovalDocumentEO Financial Approval DocumentEO
	 * @return reloaded Financial Approval DocumentEO
	 */
	BCcFinancialApprovalDocumentEO insertFinancialApprovalDocument(BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO);

	/**
	 * Deletes the financial approval document
	 *
	 * @param aFinancialApprovalDocumentEO Financial Approval DocumentEO
	 */
	void deleteFinancialApprovalDocument(BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO);

	/* External financial approval document */

	/**
	 * Gets external financialApprovalDocument
	 *
	 * @param aExternalFinancialApprovalDocumentId external financial approval document id
	 * @param aLockMode lock mode
	 * @return external financialApprovalDocument
	 */
	BCcExternalFinancialApprovalDocumentEO getExternalFinancialApprovalDocument(
			BCcDataId aExternalFinancialApprovalDocumentId,
			LockMode aLockMode);

	/**
	 * Inserts external financialApprovalDocument
	 *
	 * @param aExternalFinancialApprovalDocumentEO external financial approval document
	 * @return external financialApprovalDocument
	 */
	BCcExternalFinancialApprovalDocumentEO insertExternalFinancialApprovalDocument(BCcExternalFinancialApprovalDocumentEO aExternalFinancialApprovalDocumentEO);

	/**
	 * Gets external financial approval document id list
	 *
	 * @param aMarketMandantIdCollection the market mandant
	 * @param aExternalSystemCode external system code
	 * @param aIsExportRequired is export required
	 * @param aLastExternalSystemLogId last external system log
	 * @return external financialApprovalDocument id list
	 */
	List<BCcDataId> getExternalFinancialApprovalDocumentIdList(
			Collection<BCcDataId> aMarketMandantIdCollection,
			String aExternalSystemCode,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId);

	/* External financialApprovalDocument log */

	/**
	 * Inserts external financial approval document log
	 *
	 * @param aExternalFinancialApprovalDocumentLogEO external financial approval document log EO
	 * @return external financialApprovalDocument log
	 */
	BCcExternalFinancialApprovalDocumentLogEO insertExternalFinancialApprovalDocumentLog(BCcExternalFinancialApprovalDocumentLogEO aExternalFinancialApprovalDocumentLogEO);

	/**
	 * Deletes external financialApprovalDocument log
	 *
	 * @param aExternalFinancialApprovalDocumentLogEO external financial approval document log
	 */
	void deleteExternalFinancialApprovalDocumentLog(BCcExternalFinancialApprovalDocumentLogEO aExternalFinancialApprovalDocumentLogEO);

	/* Financial Approval Document Type */

	/**
	 * Gets the financial approval document type
	 *
	 * @param aFinancialApprovalDocumentTypeId the identifier of the financial approval document type
	 * @param aLockMode lock mode
	 * @return the financial approval document type
	 */
	BCcFinancialApprovalDocumentTypeEO getFinancialApprovalDocumentType(BCcDataId aFinancialApprovalDocumentTypeId, LockMode aLockMode);

	/**
	 * Gets deal sheet financial approval document type
	 *
	 * @return deal sheet financial approval document type
	 */
	BCcFinancialApprovalDocumentTypeEO getDealSheetFinancialApprovalDocumentType();

	/**
	 * Inserts financial approval document type
	 *
	 * @param aFinancialApprovalDocumentTypeEO financial approval document type EO
	 * @return reloaded financial approval document type
	 */
	BCcFinancialApprovalDocumentTypeEO insertFinancialApprovalDocumentType(
			BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentTypeEO);

	/**
	 * Deletes financial approval document type
	 *
	 * @param aFinancialApprovalDocumentTypeEO financial approval document type EO
	 */
	void deleteFinancialApprovalDocumentType(BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentTypeEO);

	/**
	 * Resolves whether financial approval document type is referenced
	 *
	 * @param aFinancialApprovalDocumentTypeId financial approval document type id
	 * @return is financial approval document type referenced
	 */
	boolean resolveIsFinancialApprovalDocumentTypeReferenced(BCcDataId aFinancialApprovalDocumentTypeId);

	/**
	 * @param aDocumentTypeName document type name
	 * @return financial approval document type list
	 */
	List<BCcFinancialApprovalDocumentTypeEO> getFinancialApprovalDocumentTypeList(String aDocumentTypeName);

	/**
	 * Gets financial approval document type item list
	 *
	 * @param aDataFilter data filter
	 * @return financial approval document type item list
	 */
	List<BCiFinancialApprovalDocumentTypeItemOTO> getFinancialApprovalDocumentTypeItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval document type item count
	 *
	 * @param aDataFilter data filter
	 * @return financial approval document type item count
	 */
	Long getFinancialApprovalDocumentTypeItemCount(BCiDataFilterITO<?> aDataFilter);

	/* Financial approval type */

	/**
	 * Gets financial approval type
	 *
	 * @param aFinancialApprovalTypeId Identifier of the financial approval type
	 * @param aLockMode Lock mode
	 * @return financial approval type
	 */
	BCcFinancialApprovalTypeEO getFinancialApprovalType(BCcDataId aFinancialApprovalTypeId, LockMode aLockMode);

	/**
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aFinancialApprovalCustomerCategoryId financial approval customer category id
	 * @param aCarUtilizationType car utilization type list
	 * @return financial approval type EO or null
	 */
	BCcFinancialApprovalTypeEO findActiveFinancialApprovalType(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType);

	/**
	 * Inserts financial approval type
	 *
	 * @param aFinancialApprovalTypeEO financial approval type
	 * @return financial approval type
	 */
	BCcFinancialApprovalTypeEO insertFinancialApprovalType(BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO);

	/**
	 * Deletes financial approval type
	 *
	 * @param aFinancialApprovalTypeEO financial approval type
	 */
	void deleteFinancialApprovalType(BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO);

	/**
	 * Gets financial approval type list
	 *
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aFinancialApprovalCustomerCategoryIdCollection financial approval customer category id list
	 * @param aCarUtilizationType car utilization type list
	 * @param aFinancialApprovalTypeName financial approval type name
	 * @param aFinancialApprovalTypeState financial approval type state
	 * @return financial approval type list
	 */
	List<BCcFinancialApprovalTypeEO> getFinancialApprovalTypeList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Collection<BCcDataId> aFinancialApprovalCustomerCategoryIdCollection,
			BCnFinancialApprovalTypeCarUtilizationType aCarUtilizationType,
			String aFinancialApprovalTypeName,
			BCnFinancialApprovalTypeState aFinancialApprovalTypeState);

	/**
	 * Gets financial approval type Item List
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return financial approval type item list
	 */
	List<BCiFinancialApprovalTypeItemOTO> getFinancialApprovalTypeItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval type Item Count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return financial approval type item count
	 */
	Long getFinancialApprovalTypeItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter);

	/* Financial approval type customer category */

	/**
	 * Inserts financial approval type customer category
	 *
	 * @param aFinancialApprovalTypeCustomerCategoryEO financial approval type customer category
	 * @return financial approval type customer category
	 */
	BCcFinancialApprovalTypeCustomerCategoryEO insertFinancialApprovalTypeCustomerCategory(BCcFinancialApprovalTypeCustomerCategoryEO aFinancialApprovalTypeCustomerCategoryEO);

	/**
	 * Deletes financial approval type customer category
	 *
	 * @param aFinancialApprovalTypeCustomerCategoryEO financial approval type customer category
	 */
	void deleteFinancialApprovalTypeCustomerCategory(BCcFinancialApprovalTypeCustomerCategoryEO aFinancialApprovalTypeCustomerCategoryEO);

	/* Financial approval type version */

	/**
	 * Gets financial approval type version
	 *
	 * @param aFinancialApprovalTypeVersionId financial approval type version id
	 * @param aLockMode lock mode
	 * @return financial approval type version
	 */
	BCcFinancialApprovalTypeVersionEO getFinancialApprovalTypeVersion(BCcDataId aFinancialApprovalTypeVersionId, LockMode aLockMode);

	/**
	 * Inserts financial approval type version
	 *
	 * @param aFinancialApprovalTypeVersionEO financial approval type version
	 * @return financial approval type version
	 */
	BCcFinancialApprovalTypeVersionEO insertFinancialApprovalTypeVersion(BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersionEO);

	/**
	 * Deletes financial approval type version
	 *
	 * @param aFinancialApprovalTypeVersionEO financial approval type version
	 */
	void deleteFinancialApprovalTypeVersion(BCcFinancialApprovalTypeVersionEO aFinancialApprovalTypeVersionEO);

	/**
	 * Gets financial approval type version list
	 *
	 * @param aOriginalFinancialApprovalTypeVersionIdCollection original version ids
	 * @param aFinancialApprovalTypeStateCollection sate collection
	 * @return financial approval type version list
	 */
	List<BCcFinancialApprovalTypeVersionEO> getFinancialApprovalTypeVersionList(
			Collection<BCcDataId> aOriginalFinancialApprovalTypeVersionIdCollection,
			Collection<BCnFinancialApprovalTypeState> aFinancialApprovalTypeStateCollection);

	/**
	 * Resolve if version is used
	 *
	 * @param aFinancialApprovalTypeVersionId financial approval type version id
	 * @return version is used flag
	 */
	boolean resolveIsFinancialApprovalTypeVersionReferenced(BCcDataId aFinancialApprovalTypeVersionId);

	/* Financial approval type authorization */

	/**
	 * Gets financial approval type authorization
	 *
	 * @param aFinancialApprovalTypeAuthorizationId Identifier of the financial approval type authorization
	 * @param aLockMode Lock mode
	 * @return financial approval type authorization
	 */
	BCcFinancialApprovalTypeAuthorizationEO getFinancialApprovalTypeAuthorization(
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			LockMode aLockMode);

	/**
	 * Inserts financial approval type authorization
	 *
	 * @param aFinancialApprovalTypeAuthorizationEO financial approval type authorization
	 * @return financial approval type authorization
	 */
	BCcFinancialApprovalTypeAuthorizationEO insertFinancialApprovalTypeAuthorization(BCcFinancialApprovalTypeAuthorizationEO aFinancialApprovalTypeAuthorizationEO);

	/**
	 * Deletes financial approval type authorization
	 *
	 * @param aFinancialApprovalTypeAuthorizationEO financial approval type authorization
	 */
	void deleteFinancialApprovalTypeAuthorization(BCcFinancialApprovalTypeAuthorizationEO aFinancialApprovalTypeAuthorizationEO);

	/**
	 * Gets financial approval type authorization item
	 *
	 * @param aFinancialApprovalTypeId financial approval type id
	 * @param aFinancialApprovalTypeAuthorizationId authorization id
	 * @param aFinancialApprovalTypeAuthorizationTransactionId authorization transaction id
	 * @param aTransactionId transaction id
	 * @return authorization item OTO
	 */
	BCiFinancialApprovalTypeAuthorizationFlatItemOTO getFinancialApprovalTypeAuthorizationItem(
			BCcDataId aFinancialApprovalTypeId, BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aFinancialApprovalTypeAuthorizationTransactionId,
			BCcDataId aTransactionId);

	/**
	 * Gets financial approval type authorization item List
	 *
	 * @param aFinancialApprovalTypeId financial approval type ID
	 * @param aAuthorizationLevel authorization level
	 * @param aTransactionId transaction ID
	 * @param aDataFilter data filter
	 * @return financial approval type authorization item list
	 */
	List<BCiFinancialApprovalTypeAuthorizationFlatItemOTO> getFinancialApprovalTypeAuthorizationItemList(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval type authorization item Count
	 *
	 * @param aFinancialApprovalTypeId financial approval type ID
	 * @param aAuthorizationLevel authorization level
	 * @param aTransactionId transaction ID
	 * @param aDataFilter data filter
	 * @return financial approval type authorization item count
	 */
	Long getFinancialApprovalTypeAuthorizationItemCount(
			BCcDataId aFinancialApprovalTypeId,
			BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter);

	/* Financial approval type authorization transaction */

	/**
	 * Gets financial approval type authorization transaction
	 *
	 * @param aFinancialApprovalTypeAuthorizationTransactionalId Identifier of the financial approval type authorization transaction
	 * @param aLockMode lock mode
	 * @return financial approval type authorization transaction
	 */
	BCcFinancialApprovalTypeAuthorizationTransactionEO getFinancialApprovalTypeAuthorizationTransaction(
			BCcDataId aFinancialApprovalTypeAuthorizationTransactionalId,
			LockMode aLockMode);

	/**
	 * Financial financial approval type authorization transaction
	 *
	 * @param aFinancialApprovalTypeAuthorizationId Identifier of the financial approval type authorization
	 * @param aTransactionalId Identifier of the transaction
	 * @return financial approval type authorization transaction
	 */
	BCcFinancialApprovalTypeAuthorizationTransactionEO findFinancialApprovalTypeAuthorizationTransaction(
			BCcDataId aFinancialApprovalTypeAuthorizationId,
			BCcDataId aTransactionalId);

	/**
	 * Inserts financial approval type authorization transaction EO
	 *
	 * @param aFinancialApprovalTypeAuthorizationTransactionEO EO to insert
	 * @return inserted EO
	 */
	BCcFinancialApprovalTypeAuthorizationTransactionEO insertFinancialApprovalTypeAuthorizationTransaction(
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO);

	/**
	 * Deletes financial approval type authorization transaction
	 *
	 * @param aFinancialApprovalTypeAuthorizationTransactionEO EO to delete
	 */
	void deleteFinancialApprovalTypeAuthorizationTransaction(
			BCcFinancialApprovalTypeAuthorizationTransactionEO aFinancialApprovalTypeAuthorizationTransactionEO);

	/**
	 * Gets financial approval type authorization transaction list
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @return financial approval type authorization transaction list
	 */
	List<BCcFinancialApprovalTypeAuthorizationTransactionEO> getFinancialApprovalTypeAuthorizationTransactionList(BCcDataId aTransactionId);

	/**
	 * Inserts financial approval type authorization market restriction
	 *
	 * @param aFinancialApprovalTypeAuthorizationMarketRestrictionEO financial approval type authorization market restriction
	 * @return financial approval type authorization market restriction
	 */
	BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO insertFinancialApprovalTypeAuthorizationMarketRestriction(
			BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO aFinancialApprovalTypeAuthorizationMarketRestrictionEO);

	/**
	 * Deletes financial approval type authorization market restriction
	 *
	 * @param aFinancialApprovalTypeAuthorizationMarketRestrictionEO financial approval type authorization market restriction
	 */
	void deleteFinancialApprovalTypeAuthorizationMarketRestriction(BCcFinancialApprovalTypeAuthorizationMarketRestrictionEO aFinancialApprovalTypeAuthorizationMarketRestrictionEO);

	/**
	 * Inserts financial approval type authorization restriction
	 *
	 * @param aFinancialApprovalTypeAuthorizationRestrictionEO financial approval type authorization restriction
	 * @return financial approval type authorization restriction
	 */
	BCcFinancialApprovalTypeAuthorizationRestrictionEO insertFinancialApprovalTypeAuthorizationRestriction(
			BCcFinancialApprovalTypeAuthorizationRestrictionEO aFinancialApprovalTypeAuthorizationRestrictionEO);

	/**
	 * Deletes financial approval type authorization restriction
	 *
	 * @param aFinancialApprovalTypeAuthorizationRestrictionEO financial approval type authorization restriction
	 */
	void deleteFinancialApprovalTypeAuthorizationRestriction(BCcFinancialApprovalTypeAuthorizationRestrictionEO aFinancialApprovalTypeAuthorizationRestrictionEO);

	/* Financial approval authorization rule */

	/**
	 * Gets financial approval authorization rule
	 *
	 * @param aFinancialApprovalAuthorizationRuleId Identifier of the financial approval authorization rule
	 * @param aLockMode lock mode
	 * @return financial approval authorization rule
	 */
	BCcFinancialApprovalAuthorizationRuleEO getFinancialApprovalAuthorizationRule(
			BCcDataId aFinancialApprovalAuthorizationRuleId,
			LockMode aLockMode);

	/**
	 * Gets financial approval authorization rule
	 *
	 * @param aFinancialApprovalAuthorizationRuleEO the financial approval authorization rule ID
	 * @return financial approval authorization rule
	 */
	BCcFinancialApprovalAuthorizationRuleEO insertFinancialApprovalAuthorizationRule(
			BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRuleEO);

	/**
	 * Deletes the financial approval authorization rule
	 *
	 * @param aFinancialApprovalAuthorizationRuleEO Financial Approval authorization rule EO
	 */
	void deleteFinancialApprovalAuthorizationRule(BCcFinancialApprovalAuthorizationRuleEO aFinancialApprovalAuthorizationRuleEO);

	/**
	 * Resolve if the financial approval authorization rule is referenced
	 *
	 * @param aFinancialApprovalAuthorizationRuleId financial approval authorization rule id
	 * @return the referenced flag
	 */
	boolean resolveIsFinancialApprovalAuthorizationRuleReferenced(BCcDataId aFinancialApprovalAuthorizationRuleId);

	/**
	 * Gets financial approval authorization rule list
	 *
	 * @param aFinancialApprovalRuleName rule name
	 * @return financial approval authorization rule list
	 */
	List<BCcFinancialApprovalAuthorizationRuleEO> getFinancialApprovalAuthorizationRuleList(String aFinancialApprovalRuleName);

	/**
	 * Gets the list of the financial approval authorization rule items
	 *
	 * @param aMarketCondition the market condition
	 * @param aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList the mandant field definition list
	 * @param aDataFilter the data filter
	 * @return the list of the financial approval authorization rule items
	 */
	List<BCiFinancialApprovalAuthorizationRuleFlatItemOTO> getFinancialApprovalAuthorizationRuleItemList(
			BCiMarketCondition aMarketCondition,
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the financial approval authorization rules
	 *
	 * @param aMarketCondition the market condition
	 * @param aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList the mandant field definition list
	 * @param aDataFilter the data filter
	 * @return the number of the financial approval authorization rules
	 */
	Long getFinancialApprovalAuthorizationRuleItemCount(
			BCiMarketCondition aMarketCondition,
			List<BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition> aFinancialApprovalRuleAuthorizationMandantFieldDefinitionList,
			BCiDataFilterITO<?> aDataFilter);

	/* Financial Approval Authorization Rule Version */

	/**
	 * Gets financial approval authorization rule version
	 *
	 * @param aFinancialApprovalAuthorizationRuleVersionId Identifier of the financial approval authorization rule version
	 * @param aLockMode lock mode
	 * @return financial approval authorization rule version
	 */
	BCcFinancialApprovalAuthorizationRuleVersionEO getFinancialApprovalAuthorizationRuleVersion(
			BCcDataId aFinancialApprovalAuthorizationRuleVersionId,
			LockMode aLockMode);

	/**
	 * Inserts rule version
	 *
	 * @param aFinancialApprovalAuthorizationRuleVersionEO rule version
	 * @return rule version
	 */
	BCcFinancialApprovalAuthorizationRuleVersionEO insertFinancialApprovalAuthorizationRuleVersion(
			BCcFinancialApprovalAuthorizationRuleVersionEO aFinancialApprovalAuthorizationRuleVersionEO);

	/**
	 * Gets financial approval authorization rule version list
	 *
	 * @param aFinancialApprovalCustomerCategoryId financial approval customer category id
	 * @param aFinancialApprovalFinancingTypeCollection financing type collection
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 * @param aCarUtilizationTypeCollection car utilization type
	 * @param aAuthorizationRuleState financial approval authorization rule state
	 * @param aIsCurrentVersion is current version
	 * @return financial approval authorization rule version list
	 */
	List<BCcFinancialApprovalAuthorizationRuleVersionEO> getFinancialApprovalAuthorizationRuleVersionList(
			BCcDataId aFinancialApprovalCustomerCategoryId,
			Set<BCnFinancialApprovalFinancingType> aFinancialApprovalFinancingTypeCollection,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Collection<BCnCarUtilizationType> aCarUtilizationTypeCollection,
			BCnFinancialApprovalAuthorizationRuleState aAuthorizationRuleState,
			Boolean aIsCurrentVersion);

	/**
	 * Gets financial approval authorization rule version list
	 *
	 * @param aRuleType rule type
	 * @param aFinancialApprovalCustomerCategoryId financial approval deal type id
	 * @param aFinancialApprovalFinancingTypeCollection financing type collection
	 * @param aMarketIdCollection market ids
	 * @param aPassengerMandantIdCollection mandant ids
	 * @param aCommercialMandantIdCollection mandant ids
	 * @param aAuthorizationRuleState authorization rule state
	 * @param aIsCurrentVersion is current version
	 * @return financial approval authorization rule version list
	 */
	List<BCcFinancialApprovalAuthorizationRuleVersionEO> getFinancialApprovalAuthorizationRuleVersionList(
			BCnFinancialApprovalAuthorizationRuleType aRuleType,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			Collection<BCnFinancialApprovalFinancingType> aFinancialApprovalFinancingTypeCollection,
			Collection<BCcDataId> aMarketIdCollection,
			Collection<BCcDataId> aPassengerMandantIdCollection,
			Collection<BCcDataId> aCommercialMandantIdCollection,
			BCnFinancialApprovalAuthorizationRuleState aAuthorizationRuleState,
			Boolean aIsCurrentVersion);

	/* Financial Approval Authorization Rule Restriction */

	/**
	 * Inserts rule market restriction
	 *
	 * @param aFinancialApprovalAuthorizationRuleMarketRestrictionEO rule market restriction
	 * @return rule market restriction
	 */
	BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO insertFinancialApprovalAuthorizationRuleMarketRestriction(
			BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO aFinancialApprovalAuthorizationRuleMarketRestrictionEO);

	/**
	 * Deletes rule market restriction
	 *
	 * @param aFinancialApprovalAuthorizationRuleMarketRestrictionEO rule market restriction
	 */
	void deleteFinancialApprovalAuthorizationRuleMarketRestriction(BCcFinancialApprovalAuthorizationRuleMarketRestrictionEO aFinancialApprovalAuthorizationRuleMarketRestrictionEO);

	/**
	 * Gets financial approval authorization rule mandant restriction
	 *
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionId Identifier of the financial approval authorization rule mandant restriction
	 * @param aLockMode lock mode
	 * @return financial approval authorization rule mandant restriction
	 */
	BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO getFinancialApprovalAuthorizationRuleMandantRestriction(
			BCcDataId aFinancialApprovalAuthorizationRuleMandantRestrictionId,
			LockMode aLockMode);

	/**
	 * Inserts rule mandant restriction
	 *
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionEO rule mandant restriction
	 * @return rule mandant restriction
	 */
	BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO insertFinancialApprovalAuthorizationRuleMandantRestriction(
			BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO aFinancialApprovalAuthorizationRuleMandantRestrictionEO);

	/**
	 * Deletes rule mandant restriction
	 *
	 * @param aFinancialApprovalAuthorizationRuleMandantRestrictionEO rule mandant restriction
	 */
	void deleteFinancialApprovalAuthorizationRuleMandantRestriction(BCcFinancialApprovalAuthorizationRuleMandantRestrictionEO aFinancialApprovalAuthorizationRuleMandantRestrictionEO);

	/**
	 * Inserts rule restriction
	 *
	 * @param aFinancialApprovalAuthorizationRuleRestrictionEO rule restriction
	 * @return rule restriction
	 */
	BCcFinancialApprovalAuthorizationRuleRestrictionEO insertFinancialApprovalAuthorizationRuleRestriction(
			BCcFinancialApprovalAuthorizationRuleRestrictionEO aFinancialApprovalAuthorizationRuleRestrictionEO);

	/**
	 * Deletes rule restriction
	 *
	 * @param aFinancialApprovalAuthorizationRuleRestrictionEO rule restriction
	 */
	void deleteFinancialApprovalAuthorizationRuleRestriction(BCcFinancialApprovalAuthorizationRuleRestrictionEO aFinancialApprovalAuthorizationRuleRestrictionEO);

	/* Financial Approval Authorization Rule Relation */

	/**
	 * Inserts the financial approval authorization rule relation
	 *
	 * @param aFinancialApprovalAuthorizationRuleRelationEO Financial Approval Authorization Rule RelationEO
	 * @return reloaded Financial Approval Authorization Rule RelationEO
	 */
	BCcFinancialApprovalAuthorizationRuleRelationEO insertFinancialApprovalAuthorizationRuleRelation(
			BCcFinancialApprovalAuthorizationRuleRelationEO aFinancialApprovalAuthorizationRuleRelationEO);

	/**
	 * Deletes the financial approval authorization rule relation
	 *
	 * @param aFinancialApprovalAuthorizationRuleRelationEO Financial Approval Authorization Rule RelationEO
	 */
	void deleteFinancialApprovalAuthorizationRuleRelation(BCcFinancialApprovalAuthorizationRuleRelationEO aFinancialApprovalAuthorizationRuleRelationEO);

	/**
	 * Inserts the financial approval car segment relation
	 *
	 * @param aFinancialApprovalCarSegmentRelationEO Financial Approval Car Segment RelationEO
	 * @return reloaded Financial Approval Car Segment RelationEO
	 */
	BCcFinancialApprovalCarSegmentRelationEO insertFinancialApprovalCarSegmentRelation(BCcFinancialApprovalCarSegmentRelationEO aFinancialApprovalCarSegmentRelationEO);

	/**
	 * Deletes the financial approval car segment relation
	 *
	 * @param aFinancialApprovalCarSegmentRelationEO Financial Approval Car Segment RelationEO
	 */
	void deleteFinancialApprovalCarSegmentRelation(BCcFinancialApprovalCarSegmentRelationEO aFinancialApprovalCarSegmentRelationEO);

	/* Finance approval state history */

	/**
	 * Inserts the financial approval state history
	 *
	 * @param aFinancialApprovalStateHistoryEO Financial Approval state history
	 * @return reloaded Financial Approval state history
	 */
	BCcFinancialApprovalStateHistoryEO insertFinancialApprovalStateHistory(BCcFinancialApprovalStateHistoryEO aFinancialApprovalStateHistoryEO);

	/**
	 * Deletes the financial approval car state history
	 *
	 * @param aFinancialApprovalStateHistoryEO Financial Approval state history
	 */
	void deleteFinancialApprovalStateHistory(BCcFinancialApprovalStateHistoryEO aFinancialApprovalStateHistoryEO);

	/* Financial approval user */

	/**
	 * Gets financial approval user item list
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aUserRoleCollection the user role collection
	 * @param aDataFilter data filter
	 * @return financial approval user item list
	 */
	List<BCiFinancialApprovalUserItemOTO> getFinancialApprovalUserItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnUserRole> aUserRoleCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval user item count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aUserRoleCollection the user role collection
	 * @param aDataFilter data filter
	 * @return financial approval user item count
	 */
	Long getFinancialApprovalUserItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnUserRole> aUserRoleCollection,
			BCiDataFilterITO<?> aDataFilter);

	/* Financial approval type authorization user */

	/**
	 * Gets financial approval type authorization user item List
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketIdCollection included market id collection
	 * @param aUserRoleCollection user role collection
	 * @param aDataFilter data filter
	 * @return financial approval type authorization user item list
	 */
	List<BCiFinancialApprovalTypeAuthorizationUserItemOTO> getFinancialApprovalTypeAuthorizationUserItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aMarketIdCollection,
			Collection<BCnUserRole> aUserRoleCollection,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval type authorization user item Count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aMarketIdCollection included market id collection
	 * @param aUserRoleCollection user role collection
	 * @param aDataFilter data filter
	 * @return financial approval type authorization user item count
	 */
	Long getFinancialApprovalTypeAuthorizationUserItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCcDataId> aMarketIdCollection,
			Collection<BCnUserRole> aUserRoleCollection,
			BCiDataFilterITO<?> aDataFilter);

	/* Financial approval email notification */

	/**
	 * Gets the financial approval email notification
	 *
	 * @param aFinancialApprovalEmailNotificationId the identifier of the financial approval email notification
	 * @param aLockMode the lock mode
	 * @return the financial approval email notification
	 */
	BCcFinancialApprovalEmailNotificationEO getFinancialApprovalEmailNotification(
			BCcDataId aFinancialApprovalEmailNotificationId,
			LockMode aLockMode);

	/**
	 * Inserts financial approval email notification EO
	 *
	 * @param aFinancialApprovalEmailNotificationEO EO to insert
	 * @return reloaded EO
	 */
	BCcFinancialApprovalEmailNotificationEO insertFinancialApprovalEmailNotification(BCcFinancialApprovalEmailNotificationEO aFinancialApprovalEmailNotificationEO);

	/**
	 * Deletes financial approval email notification EO
	 *
	 * @param aFinancialApprovalEmailNotificationEO financial approval email notification EO to delete
	 */
	void deleteFinancialApprovalEmailNotification(BCcFinancialApprovalEmailNotificationEO aFinancialApprovalEmailNotificationEO);

	/**
	 * Gets list of the the financial approval email notifications
	 *
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aFinancialApprovalCustomerCategoryId the identifier of the financial approval customer category
	 * @param aIsBuyback is buyback
	 * @param aIsF2m is f2m
	 * @param aIsConfidential is confidential
	 * @param aFinancialApprovalAuthorizationGroupIdCollection collection of the identifiers of the financial approval authorization group
	 * @param aFinancialApprovalCarSegmentIdCollection collection of the identifiers of the financial approval car segments
	 * @return the financial approval email notifications list
	 */
	List<BCcFinancialApprovalEmailNotificationEO> getFinancialApprovalEmailNotificationList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			Boolean aIsBuyback,
			Boolean aIsF2m,
			Boolean aIsConfidential,
			Collection<BCcDataId> aFinancialApprovalAuthorizationGroupIdCollection,
			Collection<BCcDataId> aFinancialApprovalCarSegmentIdCollection);

	/**
	 * Gets financial approval email notification item list
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return financial approval email notification item list
	 */
	List<BCiFinancialApprovalEmailNotificationItemOTO> getFinancialApprovalEmailNotificationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval email notification item count
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDataFilter data filter
	 * @return financial approval email notification item count
	 */
	Long getFinancialApprovalEmailNotificationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);


	/* Financial approval notification */

	/**
	 * Inserts new financial approval notification
	 *
	 * @param aFinancialApprovalNotificationEO Financial Approval Notification EO
	 * @return reloaded financial approval notification
	 */
	BCcFinancialApprovalNotificationEO insertFinancialApprovalNotification(BCcFinancialApprovalNotificationEO aFinancialApprovalNotificationEO);

	/* Financial Approval Tooltip*/

	/**
	 * Gets the financial approval tooltip
	 *
	 * @param aFinancialApprovalTooltipId the identifier of the financial approval tooltip
	 * @param aLockMode the lock mode
	 * @return the financial approval tooltip
	 */
	BCcFinancialApprovalTooltipEO getFinancialApprovalTooltip(BCcDataId aFinancialApprovalTooltipId, LockMode aLockMode);

	/**
	 * Inserts financial approval tooltip EO
	 *
	 * @param aFinancialApprovalTooltipEO EO to insert
	 * @return reloaded EO
	 */
	BCcFinancialApprovalTooltipEO insertFinancialApprovalTooltip(BCcFinancialApprovalTooltipEO aFinancialApprovalTooltipEO);

	/**
	 * Deletes financial approval tooltip EO
	 *
	 * @param aFinancialApprovalTooltipEO financial approval tooltip EO to delete
	 */
	void deleteFinancialApprovalTooltip(BCcFinancialApprovalTooltipEO aFinancialApprovalTooltipEO);

	/**
	 * Gets a financial approval tooltip list
	 *
	 * @param aFinancialApprovalFieldType financial approval field type
	 * @return list of financial approval tooltips
	 */
	List<BCcFinancialApprovalTooltipEO> getFinancialApprovalTooltipList(BCnFinancialApprovalFieldType aFinancialApprovalFieldType);

	/**
	 * Gets financial approval tooltip item list
	 *
	 * @param aDataFilter data filter
	 * @return financial approval tooltip item list
	 */
	List<BCiFinancialApprovalTooltipItemOTO> getFinancialApprovalTooltipItemList(BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets financial approval tooltip item count
	 *
	 * @param aDataFilter data filter
	 * @return financial approval tooltip item count
	 */
	Long getFinancialApprovalTooltipItemCount(BCiDataFilterITO<?> aDataFilter);

}
