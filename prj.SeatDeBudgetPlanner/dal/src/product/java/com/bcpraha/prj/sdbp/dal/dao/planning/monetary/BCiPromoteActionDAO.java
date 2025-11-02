package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalActionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalApplicationState;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionDocumentItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionVersionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalBankActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalIncentiveActionItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalNadinActionDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionAnalysisItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetActualItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionBudgetPlanItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryApprovalUserRoleEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionExternalActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionApprovalEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSelectionTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionStatisticsItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalBankActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalIncentiveActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalVkfBankActionGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalVkfIncentiveActionEO;

/**
 * <p>
 * Title: {@link BCiPromoteActionDAO}
 * </p>
 * <p>
 * Description: Promote Action DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 26.07.2019 13:21
 */
public interface BCiPromoteActionDAO extends BCiCommonDAO {

	/**
	 * Gets promote action type
	 *
	 * @param aPromoteActionTypeId the identifier of the promote action type
	 * @param aLockMode the lock mode
	 * @return the promote action type
	 */
	BCcPromoteActionTypeEO getPromoteActionType(BCcDataId aPromoteActionTypeId, LockMode aLockMode);

	/**
	 * Gets promote action type budget group
	 *
	 * @param aPromoteActionTypeBudgetGroupId the identifier of the promote action type budget group
	 * @param aLockMode the lock mode
	 * @return promote action type budget group
	 */
	BCcPromoteActionTypeBudgetGroupEO getPromoteActionTypeBudgetGroup(BCcDataId aPromoteActionTypeBudgetGroupId, LockMode aLockMode);

	/**
	 * @param aPromoteActionTypeBudgetGroupIdList promote action type budget group identifiers list
	 * @return promote action type budget group
	 */
	List<BCcPromoteActionTypeBudgetGroupEO> getPromoteActionTypeBudgetGroupList(List<BCcDataId> aPromoteActionTypeBudgetGroupIdList);

	/* promote action */

	/**
	 * Gets promote action according to the promote action identifier
	 *
	 * @param aPromoteActionId Identifier of the promote action
	 * @param aLockMode Lock mode
	 * @return Promote action
	 */
	BCcPromoteActionEO getPromoteAction(BCcDataId aPromoteActionId, LockMode aLockMode);

	/**
	 * Inserts promote action
	 *
	 * @param aPromoteActionEO EO to insert
	 * @return reloaded EO
	 */
	BCcPromoteActionEO insertPromoteAction(BCcPromoteActionEO aPromoteActionEO);

	/**
	 * Deletes promote action
	 *
	 * @param aPromoteActionEO EO to delete
	 */
	void deletePromoteAction(BCcPromoteActionEO aPromoteActionEO);

	/**
	 * Gets list of valid promote actions
	 *
	 * @param aExternalActionTypeCollection external action type collection
	 * @param aVersionStateCollection promote action version state collection
	 * @param aPromoteActionGroupIdCollection the collection of the promote action group ids
	 * @param aCustomerCategoryIdCollection customer category id collection
	 * @param aValidSince the valid since range filter
	 * @param aValidUntil the valid until range filter
	 * @return promote action list
	 */
	List<BCcPromoteActionEO> getPromoteActionList(
			Collection<BCnExternalActionType> aExternalActionTypeCollection,
			Collection<BCnPromoteActionVersionState> aVersionStateCollection,
			Collection<BCcDataId> aPromoteActionGroupIdCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			BCcDateRange aValidSince,
			BCcDateRange aValidUntil);

	/**
	 * Gets promote action analysis item list
	 *
	 * @param aPromoteActionIdCollection promote action id collection
	 * @param aPromoteActionGroupTypeIdCollection promote action group type id collection
	 * @param aDataSourceTypeCollection data source type collection
	 * @param aCustomerCategoryIdCollection customer category id collection
	 * @param aCarModelIdCollection car model id collection
	 * @param aPromoteActionVersionValidSinceDateRange promote action version valid since date range
	 * @param aPromoteActionVersionValidUntilDateRange promote action version valid until date range
	 * @param aPromoteActionVersionState promote action version state
	 * @return promote action analysis item list
	 */
	List<BCcPromoteActionEO> getPromoteActionList(
			Collection<BCcDataId> aPromoteActionIdCollection,
			Collection<BCcDataId> aPromoteActionGroupTypeIdCollection,
			Collection<BCnDataSourceType> aDataSourceTypeCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Collection<BCcDataId> aCarModelIdCollection,
			BCcDateRange aPromoteActionVersionValidSinceDateRange,
			BCcDateRange aPromoteActionVersionValidUntilDateRange,
			BCnPromoteActionVersionState aPromoteActionVersionState);

	/**
	 * Gets promote action list
	 *
	 * @param aPlanningSheetId planning sheet id
	 * @param aBaselineBudgetId baseline budget id
	 * @return promote action list
	 */
	List<BCcPromoteActionEO> getPromoteActionList(BCcDataId aPlanningSheetId, BCcDataId aBaselineBudgetId);

	/**
	 * Gets total count of valid available actions
	 *
	 * @param aVersionStateCollection promote action version state collection
	 * @param aPublishedAt the "published at" range filter
	 * @return promote action list
	 */
	Integer getPromoteActionCount(Collection<BCnPromoteActionVersionState> aVersionStateCollection, BCcDateRange aPublishedAt);

	/* promote action item */

	/**
	 * Gets list of currently filtered promote actions
	 *
	 * @param aPromoteActionTypeIds promote action type identifiers
	 * @param aTransactionId transaction identifier
	 * @param aPromoteActionCarBrand promote action car brand
	 * @param aValidSinceStartDate valid since start date
	 * @param aValidSinceEndDate valid since end date
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @param aDataFilter the data filter
	 * @return promote action list
	 */
	List<BCiPromoteActionItemOTO> getPromoteActionItemList(
			BCcDataId[] aPromoteActionTypeIds,
			BCcDataId aTransactionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets total count of available promote actions
	 *
	 * @param aPromoteActionTypeIds promote action type identifiers
	 * @param aTransactionId transaction identifier
	 * @param aPromoteActionCarBrand promote action car brand
	 * @param aValidSinceStartDate valid since start date
	 * @param aValidSinceEndDate valid since end date
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getPromoteActionItemCount(
			BCcDataId[] aPromoteActionTypeIds,
			BCcDataId aTransactionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets traffic light map
	 *
	 * @param aPromoteActionTypeIds promote action type ids
	 * @param aYear year
	 * @param aMinimalForecastWithPrognosisCarExploitation minimal delta
	 * @param aMaximalForecastWithPrognosisCarExploitation maximal delta
	 * @return map
	 */
	Map<BCnTrafficLight, Integer> getPromoteActionForecastWithPrognosisCarTrafficLightMap(
			BCcDataId[] aPromoteActionTypeIds,
			Integer aYear,
			Integer aMinimalForecastWithPrognosisCarExploitation,
			Integer aMaximalForecastWithPrognosisCarExploitation);

	/**
	 * Gets traffic light map
	 *
	 * @param aPromoteActionTypeIds promote action type ids
	 * @param aYear year
	 * @param aMinimalForecastWithPrognosisDeltaActualAmount minimal delta
	 * @param aMaximalForecastWithPrognosisDeltaActualAmount maximal delta
	 * @return map
	 */
	Map<BCnTrafficLight, Integer> getPromoteActionForecastWithPrognosisAmountTrafficLightMap(
			BCcDataId[] aPromoteActionTypeIds,
			Integer aYear,
			Integer aMinimalForecastWithPrognosisDeltaActualAmount,
			Integer aMaximalForecastWithPrognosisDeltaActualAmount);

	/* Promote action version */

	/**
	 * @param aIsActive the activity flag
	 * @param aIsCarRelated the "car related" flag
	 * @return promote action type group list
	 */
	List<BCcPromoteActionTypeGroupEO> getPromoteActionTypeGroupList(Boolean aIsActive, Boolean aIsCarRelated);

	/**
	 * Gets promote action version according to the promote action version identifier
	 *
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @param aLockMode Lock mode
	 * @return Promote action
	 */
	BCcPromoteActionVersionEO getPromoteActionVersion(BCcDataId aPromoteActionVersionId, LockMode aLockMode);

	/**
	 * Inserts promote action version
	 *
	 * @param aPromoteActionVersionEO EO to insert
	 * @return reloaded EO
	 */
	BCcPromoteActionVersionEO insertPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersionEO);


	/* promote action version item */

	/**
	 * Gets list of currently filtered promote action versions
	 *
	 * @param aPromoteActionTypeIds promote action type identifiers
	 * @param aDataFilter the data filter
	 * @return promote action version list
	 */
	List<BCiPromoteActionVersionItemOTO> getPromoteActionVersionItemList(
			BCcDataId[] aPromoteActionTypeIds,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets total count of available promote action versions
	 *
	 * @param aPromoteActionTypeIds promote action type identifiers
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getPromoteActionVersionItemCount(BCcDataId[] aPromoteActionTypeIds, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Inserts promote action car model
	 *
	 * @param aPromoteActionCarModelEO EO to insert
	 * @return reloaded EO
	 */
	BCcPromoteActionCarModelEO insertPromoteActionCarModel(BCcPromoteActionCarModelEO aPromoteActionCarModelEO);

	/**
	 * Deletes promote action car model
	 *
	 * @param aPromoteActionCarModelEO EO to delete
	 */
	void deletePromoteActionCarModel(BCcPromoteActionCarModelEO aPromoteActionCarModelEO);

	/**
	 * Inserts promote action customer category
	 *
	 * @param aPromoteActionCustomerCategoryEO EO to insert
	 * @return reloaded EO
	 */
	BCcPromoteActionCustomerCategoryEO insertPromoteActionCustomerCategory(BCcPromoteActionCustomerCategoryEO aPromoteActionCustomerCategoryEO);

	/**
	 * Deletes promote action customer category
	 *
	 * @param aPromoteActionCustomerCategoryEO EO to delete
	 */
	void deletePromoteActionCustomerCategory(BCcPromoteActionCustomerCategoryEO aPromoteActionCustomerCategoryEO);

	/**
	 * Inserts promote action external action
	 *
	 * @param aPromoteActionExternalActionEO EO to insert
	 * @return reloaded EO
	 */
	BCcPromoteActionExternalActionEO insertPromoteActionExternalAction(BCcPromoteActionExternalActionEO aPromoteActionExternalActionEO);

	/**
	 * Deletes promote action external action
	 *
	 * @param aPromoteActionExternalActionEO EO to delete
	 */
	void deletePromoteActionExternalAction(BCcPromoteActionExternalActionEO aPromoteActionExternalActionEO);

	/* Promote action section */

	/**
	 * Inserts promote action section
	 *
	 * @param aPromoteActionSectionEO promote action section
	 * @return inserted EO
	 */
	BCcPromoteActionSectionEO insertPromoteActionSection(BCcPromoteActionSectionEO aPromoteActionSectionEO);

	/**
	 * Deletes promote action section
	 *
	 * @param aPromoteActionSectionEO promote action section
	 */
	void deletePromoteActionSection(BCcPromoteActionSectionEO aPromoteActionSectionEO);

	/**
	 * Gets the promote action section count
	 *
	 * @param aPromoteActionSectionType promote action section type
	 * @param aPromoteActionSectionState promote action section state
	 * @param aPromoteActionVersionState promote action version state
	 * @param aPromoteActionApprovalState promote action approval state
	 * @param aUserRole user role
	 * @return the promote action section count
	 */
	Integer getPromoteActionSectionCount(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCnPromoteActionSectionState aPromoteActionSectionState,
			BCnPromoteActionVersionState aPromoteActionVersionState,
			BCnPromoteActionApprovalState aPromoteActionApprovalState,
			BCnUserRole aUserRole);

	/**
	 * Gets promote action section document according to the promote action section document identifier
	 *
	 * @param aPromoteActionSectionDocumentId Identifier of the promote action section document
	 * @param aLockMode Lock mode
	 * @return Promote action section document
	 */
	BCcPromoteActionSectionDocumentEO getPromoteActionSectionDocument(BCcDataId aPromoteActionSectionDocumentId, LockMode aLockMode);

	/**
	 * Inserts the Promote Action Section Document
	 *
	 * @param aPromoteActionSectionDocumentEO Promote action section document for insertion
	 * @return Inserted EO
	 */
	BCcPromoteActionSectionDocumentEO insertPromoteActionSectionDocument(BCcPromoteActionSectionDocumentEO aPromoteActionSectionDocumentEO);

	/**
	 * Deletes the Promote Action Section Document
	 *
	 * @param aPromoteActionSectionDocumentEO Promote action section document for deletion
	 */
	void deletePromoteActionSectionDocument(BCcPromoteActionSectionDocumentEO aPromoteActionSectionDocumentEO);

	/**
	 * Gets a list of promote action section documents
	 *
	 * @param aPromoteActionVersionStateCollection promote action version state collection
	 * @param aExternalActionTypeCollection external action type collection
	 * @param aPromoteActionSectionType promote action section type
	 * @param aPromoteActionSectionDocumentType promote action section document type
	 * @return list of promote action section documents
	 */
	List<BCcPromoteActionSectionDocumentEO> getPromoteActionSectionDocumentList(
			Collection<BCnPromoteActionVersionState> aPromoteActionVersionStateCollection,
			Collection<BCnExternalActionType> aExternalActionTypeCollection,
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCnPromoteActionSectionDocumentType aPromoteActionSectionDocumentType);

	/**
	 * Gets the promote action section approval EO
	 *
	 * @param aPromoteActionSectionApprovalId The identifier of the promote action section approval
	 * @param aLockMode The lock mode
	 * @return the promote action section approval EO
	 */
	BCcPromoteActionSectionApprovalEO getPromoteActionSectionApproval(BCcDataId aPromoteActionSectionApprovalId, LockMode aLockMode);

	/**
	 * Inserts the promote action section approval
	 *
	 * @param aPromoteActionSectionApprovalEO promote action section approval
	 * @return inserted EO
	 */
	BCcPromoteActionSectionApprovalEO insertPromoteActionSectionApproval(BCcPromoteActionSectionApprovalEO aPromoteActionSectionApprovalEO);

	/**
	 * Deletes the promote action section approval
	 *
	 * @param aPromoteActionSectionApprovalEO promote action section approval
	 */
	void deletePromoteActionSectionApproval(BCcPromoteActionSectionApprovalEO aPromoteActionSectionApprovalEO);

	/**
	 * Gets the promote action section approval count
	 *
	 * @param aPromoteActionSectionType promote action section type
	 * @param aPromoteActionSectionState promote action section state
	 * @param aPromoteActionVersionState promote action version state
	 * @param aPromoteActionApprovalState promote action approval state
	 * @param aUserRole user role
	 * @return the promote action section approval count
	 */
	Integer getPromoteActionSectionApprovalCount(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCnPromoteActionSectionState aPromoteActionSectionState,
			BCnPromoteActionVersionState aPromoteActionVersionState,
			BCnPromoteActionApprovalState aPromoteActionApprovalState,
			BCnUserRole aUserRole);

	/* Promote action selection transaction */

	/**
	 * @param aPromoteActionId promote action identifier
	 * @param aTransactionId transaction identifier
	 * @return promote action selection transaction EO
	 */
	BCcPromoteActionSelectionTransactionEO findPromoteActionSelectionTransaction(BCcDataId aPromoteActionId, BCcDataId aTransactionId);

	/**
	 * @param aPromoteActionSelectionTransactionEO promote action selection transaction
	 * @return reloaded promote action selection transaction
	 */
	BCcPromoteActionSelectionTransactionEO insertPromoteActionSelectionTransaction(BCcPromoteActionSelectionTransactionEO aPromoteActionSelectionTransactionEO);

	/**
	 * @param aPromoteActionSelectionTransactionEO promote action selection transaction
	 */
	void deletePromoteActionSelectionTransaction(BCcPromoteActionSelectionTransactionEO aPromoteActionSelectionTransactionEO);

	/**
	 * @param aPromoteActionIdList list of promote action identifiers
	 * @param aTransactionId transaction identifier
	 * @return list of promote action selection transaction EOs
	 */
	List<BCcPromoteActionSelectionTransactionEO> getPromoteActionSelectionTransactionList(
			List<BCcDataId> aPromoteActionIdList, BCcDataId aTransactionId);

	/* promote action budget plan item */

	/**
	 * gets promote action budget plan item
	 *
	 * @param aPromoteActionSectionId promote action section identifier
	 * @param aCarModelId car model identifier or null
	 * @param aCustomerCategoryId customer category identifier or null
	 * @return promote action budget plan item eo
	 */
	BCcPromoteActionBudgetPlanItemEO findPromoteActionBudgetPlanItem(
			BCcDataId aPromoteActionSectionId,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId);

	/**
	 * Inserts promote action budget plan item
	 *
	 * @param aPromoteActionBudgetPlanItemEO promote action budget plan item
	 * @return reloaded EO
	 */
	BCcPromoteActionBudgetPlanItemEO insertPromoteActionBudgetPlanItem(BCcPromoteActionBudgetPlanItemEO aPromoteActionBudgetPlanItemEO);

	/**
	 * Deletes promote action budget plan item
	 *
	 * @param aPromoteActionBudgetPlanItemEO promote action budget plan item
	 */
	void deletePromoteActionBudgetPlanItem(BCcPromoteActionBudgetPlanItemEO aPromoteActionBudgetPlanItemEO);

	/**
	 * Inserts promote action budget actual item
	 *
	 * @param aPromoteActionBudgetActualItemEO promote action budget actual item
	 * @return reloaded EO
	 */
	BCcPromoteActionBudgetActualItemEO insertPromoteActionBudgetActualItem(BCcPromoteActionBudgetActualItemEO aPromoteActionBudgetActualItemEO);

	/**
	 * Deletes promote action budget actual item
	 *
	 * @param aPromoteActionBudgetActualItemEO promote action budget actual item
	 */
	void deletePromoteActionBudgetActualItem(BCcPromoteActionBudgetActualItemEO aPromoteActionBudgetActualItemEO);

	/**
	 * Finds the promote action statistic
	 *
	 * @param aPromoteActionVersionId Identifier of the promote action version
	 * @param aCarBrand the car brand
	 * @param aCarModelId the identifier of the car model
	 * @param aCustomerCategoryId the identifier of the customer category
	 * @return the promote action statistic item
	 */
	BCcPromoteActionStatisticsItemEO findPromoteActionStatistic(
			BCcDataId aPromoteActionVersionId,
			BCnCarBrand aCarBrand,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId);

	/**
	 * Get the value level list for given car models and customer categories
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aCarBrand the car brand
	 * @param aIncludeEmptyCarBrand include empty car brand
	 * @return list of value levels
	 */
	List<BCcPromoteActionStatisticsItemEO> getPromoteActionStatisticList(
			BCcDataId aPromoteActionVersionId,
			BCnCarBrand aCarBrand,
			boolean aIncludeEmptyCarBrand);

	/**
	 * Gets promote action analysis item list
	 *
	 * @param aPromoteActionIdCollection promote action id collection
	 * @param aCarModelIdCollection car model id collection
	 * @param aCustomerCategoryIdCollection customer category id collection
	 * @param aPromoteActionGroupTypeIdCollection promote action group type id collection
	 * @param aDataSourceTypeCollection data source type collection
	 * @param aPromoteActionVersionValidSinceDateRange promote action version valid since date range
	 * @param aPromoteActionVersionValidUntilDateRange promote action version valid until date range
	 * @param aPromoteActionVersionState promote action version state
	 * @return promote action analysis item list
	 */
	List<BCcPromoteActionAnalysisItemEO> getPromoteActionAnalysisItemList(
			Collection<BCcDataId> aPromoteActionIdCollection,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Collection<BCcDataId> aPromoteActionGroupTypeIdCollection,
			Collection<BCnDataSourceType> aDataSourceTypeCollection,
			BCcDateRange aPromoteActionVersionValidSinceDateRange,
			BCcDateRange aPromoteActionVersionValidUntilDateRange,
			BCnPromoteActionVersionState aPromoteActionVersionState);

	/**
	 * Inserts promote action analysis item
	 *
	 * @param aPromoteActionAnalysisItemEO promote action analysis item EO
	 * @return reloaded promote action analysis item
	 */
	BCcPromoteActionAnalysisItemEO insertPromoteActionAnalysisItem(BCcPromoteActionAnalysisItemEO aPromoteActionAnalysisItemEO);

	/**
	 * Deletes promote action analysis item
	 *
	 * @param aPromoteActionAnalysisItemEO promote action analysis item EO
	 */
	void deletePromoteActionAnalysisItem(BCcPromoteActionAnalysisItemEO aPromoteActionAnalysisItemEO);

	/* promote action document */

	/**
	 * Gets the promote action document EO
	 *
	 * @param aPromoteActionDocumentId The identifier of the promote action document
	 * @param aLockMode The lock mode
	 * @return the promote action document EO
	 */
	BCcPromoteActionDocumentEO getPromoteActionDocument(BCcDataId aPromoteActionDocumentId, LockMode aLockMode);

	/**
	 * Inserts promote action document
	 *
	 * @param aPromoteActionDocumentEO EO to insert
	 * @return reloaded EO
	 */
	BCcPromoteActionDocumentEO insertPromoteActionDocument(BCcPromoteActionDocumentEO aPromoteActionDocumentEO);

	/**
	 * Deletes promote action document
	 *
	 * @param aPromoteActionDocumentEO EO to delete
	 */
	void deletePromoteActionDocument(BCcPromoteActionDocumentEO aPromoteActionDocumentEO);

	/* promote action document item */

	/**
	 * Gets promote action item list
	 *
	 * @param aPromoteActionId promote action ID
	 * @param aDataFilter data filter
	 * @return promote action document data list
	 */
	List<BCiPromoteActionDocumentItemOTO> getPromoteActionDocumentItemList(BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the currently filtered  promote actions
	 *
	 * @param aPromoteActionId promote action ID
	 * @param aDataFilter data filter
	 * @return the number of the currently filtered promote action documents
	 */
	Long getPromoteActionDocumentItemCount(BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter);

	/* promote action parameter */

	/**
	 * Gets promote action parameter EO
	 *
	 * @param aPromoteActionParameterId promote action parameter id
	 * @param aLockMode lock mode
	 * @return promote action parameter EO
	 */
	BCcPromoteActionParameterEO getPromoteActionParameter(
			BCcDataId aPromoteActionParameterId,
			LockMode aLockMode);

	/**
	 * Finds promote action parameter id
	 *
	 * @param aPromoteActionSectionType promote action section type
	 * @param aPromoteActionTypeGroupId promote action type group id
	 * @param aPromoteActionTypeId promote action type id
	 * @return promote action parameter id
	 */
	BCcPromoteActionParameterEO findPromoteActionParameter(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCcDataId aPromoteActionTypeGroupId,
			BCcDataId aPromoteActionTypeId);

	/**
	 * Inserts the promote action customer category approval user role
	 *
	 * @param aPromoteActionCustomerCategoryApprovalUserRoleEO the promote action customer category approval user role
	 * @return inserted data
	 */
	BCcPromoteActionCustomerCategoryApprovalUserRoleEO insertPromoteActionCustomerCategoryApprovalUserRoleEO(
			BCcPromoteActionCustomerCategoryApprovalUserRoleEO aPromoteActionCustomerCategoryApprovalUserRoleEO);

	/**
	 * Gets promote action customer category approval user role list
	 *
	 * @param aPromoteActionParameterId promote action parameter id
	 * @param aCustomerCategoryStructureId customer category structure ID
	 * @param aCustomerCategoryIdCollection customer category ID collection
	 * @return promote action customer category approval user role list
	 */
	List<BCcPromoteActionCustomerCategoryApprovalUserRoleEO> getPromoteActionCustomerCategoryApprovalUserRoleList(
			BCcDataId aPromoteActionParameterId,
			BCcDataId aCustomerCategoryStructureId,
			Collection<BCcDataId> aCustomerCategoryIdCollection);

	/* Promote action toc text block */

	/**
	 * Gets promote action toc text block
	 *
	 * @param aPromoteActionTocTextBlockId promote action toc text block id
	 * @param aLockMode lock mode
	 * @return promote action toc text block
	 */
	BCcPromoteActionTocTextBlockEO getPromoteActionTocTextBlock(BCcDataId aPromoteActionTocTextBlockId, LockMode aLockMode);

	/**
	 * Finds promote action toc text block
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTocTextBlockId toc text block id
	 * @return promote action toc text block or null
	 */
	BCcPromoteActionTocTextBlockEO findPromoteActionTocTextBlock(BCcDataId aPromoteActionVersionId, BCcDataId aTocTextBlockId);

	/**
	 * @param aPromoteActionTocTextBlockEO promote action toc text block eo
	 * @return BCcPromoteActionTocTextBlockEO
	 */
	BCcPromoteActionTocTextBlockEO insertPromoteActionTocTextBlock(BCcPromoteActionTocTextBlockEO aPromoteActionTocTextBlockEO);

	/**
	 * Deletes promote action toc text block
	 *
	 * @param aPromoteActionTocTextBlockEO promote action toc text block eo
	 */
	void deletePromoteActionTocTextBlock(BCcPromoteActionTocTextBlockEO aPromoteActionTocTextBlockEO);

	/* External incentive action */

	/**
	 * Inserts external incentive action
	 *
	 * @param aExternalIncentiveActionEO new EO
	 * @return inserted EO
	 */
	BCcExternalIncentiveActionEO insertExternalIncentiveAction(BCcExternalIncentiveActionEO aExternalIncentiveActionEO);

	/**
	 * Deletes external incentive action
	 *
	 * @param aExternalIncentiveActionEO eo to delete
	 */
	void deleteExternalIncentiveAction(BCcExternalIncentiveActionEO aExternalIncentiveActionEO);

	/**
	 * Gets external incentive action item list
	 *
	 * @param aPromoteActionId promote action ID
	 * @param aDataFilter data filter
	 * @return external incentive action data list
	 */
	List<BCiExternalIncentiveActionItemOTO> getExternalIncentiveActionItemList(
			BCcDataId aPromoteActionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the currently filtered external incentive actions
	 *
	 * @param aPromoteActionId promote action ID
	 * @param aDataFilter data filter
	 * @return the number of external incentive actions
	 */
	Long getExternalIncentiveActionItemCount(BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the summary item of the external incentive action
	 *
	 * @param aPromoteActionId promote action Id
	 * @param aDataFilter data filter
	 * @return external incentive action summary item
	 */
	BCiExternalIncentiveActionItemOTO getExternalIncentiveActionSummaryItem(BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter);

	/* External bank action */

	/**
	 * Inserts external bank action
	 *
	 * @param aExternalBankActionEO new EO
	 * @return inserted EO
	 */
	BCcExternalBankActionEO insertExternalBankAction(BCcExternalBankActionEO aExternalBankActionEO);

	/**
	 * Deletes external bank action
	 *
	 * @param aExternalBankActionEO EO to delete
	 */
	void deleteExternalBankAction(BCcExternalBankActionEO aExternalBankActionEO);

	/**
	 * Gets external bank action item list
	 *
	 * @param aPromoteActionId promote action ID
	 * @param aDataFilter data filter
	 * @return external bank action data list
	 */
	List<BCiExternalBankActionItemOTO> getExternalBankActionItemList(
			BCcDataId aPromoteActionId,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the number of the currently filtered external bank actions
	 *
	 * @param aPromoteActionId promote action ID
	 * @param aDataFilter data filter
	 * @return the number of external bank actions
	 */
	Long getExternalBankActionItemCount(BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets the summary item of the external bank action
	 *
	 * @param aPromoteActionId promote action Id
	 * @param aDataFilter data filter
	 * @return external bank action summary item
	 */
	BCiExternalBankActionItemOTO getExternalBankActionSummaryItem(BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter);


	/* External NADIN action */

	/**
	 * Gets external nadin action definition
	 *
	 * @param aExternalNadinActionDefinitionId the external nadin action definition id
	 * @param aLockMode the lock mode
	 * @return external nadin action definition
	 */
	BCcExternalNadinActionDefinitionEO getExternalNadinActionDefinition(BCcDataId aExternalNadinActionDefinitionId, LockMode aLockMode);

	/**
	 * Finds external NADIN action definition
	 *
	 * @param aYear the year
	 * @param aNadinActionCode nadin action code
	 * @return external NADIN action definition
	 */
	BCcExternalNadinActionDefinitionEO findExternalNadinActionDefinition(Integer aYear, String aNadinActionCode);

	/**
	 * Insert external NADIN action definition
	 *
	 * @param aExternalNadinActionDefinitionEO the external nadin action definition
	 * @return the inserted external NADIN action definition
	 */
	BCcExternalNadinActionDefinitionEO insertExternalNadinActionDefinition(BCcExternalNadinActionDefinitionEO aExternalNadinActionDefinitionEO);

	/**
	 * Gets list of external NADIN action definitions
	 *
	 * @param aStartYear the start year
	 * @param aEndYear the end year
	 * @return external NADIN cation definition list
	 */
	List<BCcExternalNadinActionDefinitionEO> getExternalNadinActionDefinitionList(Integer aStartYear, Integer aEndYear);

	/* VKF external actions */

	/**
	 * Gets external VKF incentive action list
	 *
	 * @param aPromoteActionId the identifier of promote action
	 * @return list of vkf incentive actions
	 */
	List<BCcExternalVkfIncentiveActionEO> getExternalVkfIncentiveActionList(BCcDataId aPromoteActionId);

	/**
	 * Gets external vkf incentive application count map
	 *
	 * @param aExternalVkfIncentiveActionIdent ident
	 * @return external vkf incentive application count map
	 */
	Map<BCnExternalApplicationState, Long> getExternalVkfIncentiveApplicationCountMap(Long aExternalVkfIncentiveActionIdent);

	/**
	 * Gets external vkf incentive application amount sum map
	 *
	 * @param aExternalVkfIncentiveActionIdent ident
	 * @return external vkf incentive application amount sum map
	 */
	Map<BCnExternalApplicationState, BigDecimal> getExternalVkfIncentiveApplicationAmountSumMap(Long aExternalVkfIncentiveActionIdent);

	/**
	 * Gets external VKF bank groups list
	 *
	 * @param aPromoteActionId the identifier of promote action
	 * @return list of vkf bank groups actions
	 */
	List<BCcExternalVkfBankActionGroupEO> getExternalVkfBankActionGroupList(BCcDataId aPromoteActionId);

	/**
	 * External vkf bank action statistics
	 *
	 * @param aPromoteActionId the identifier of promote action
	 * @return list of statistics
	 */
	Map<Long, BCiExternalVkfBankActionStatistics> getExternalVkfBankActionStatisticsMap(BCcDataId aPromoteActionId);
}
