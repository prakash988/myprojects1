package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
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
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCigdPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCcgdExternalBankActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCcgdExternalIncentiveActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalBankActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalIncentiveActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCigdExternalBankActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCigdExternalIncentiveActionItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalNadinActionDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgExternalNadinActionDefinitionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgValueLevelEOMetadata;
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
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionAnalysisItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionBudgetPlanItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionCustomerCategoryApprovalUserRoleEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionCustomerCategoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionForGridEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionParameterEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionSectionApprovalEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionSectionDocumentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionSectionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionSelectionTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionStatisticsItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionTocTextBlockEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionTypeBudgetGroupEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionTypeEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionTypeGroupEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionVersionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalBankActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalIncentiveActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalVkfBankActionGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcExternalVkfIncentiveActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalBankActionForGridEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalIncentiveActionForGridEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalVkfApplicationEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalVkfBankActionGroupEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalVkfBankSubventionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalVkfIncentiveActionEOMetadata;
import com.querydsl.core.ResultTransformer;
import com.querydsl.core.group.Group;
import com.querydsl.core.group.GroupBy;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPromoteActionDAO}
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
@Repository
public class BCcPromoteActionDAO extends BCcCommonDAO implements BCiPromoteActionDAO {

	@Override
	public BCcPromoteActionTypeEO getPromoteActionType(BCcDataId aPromoteActionTypeId, LockMode aLockMode) {
		return resolveData(BCcPromoteActionTypeEO.class, aPromoteActionTypeId, aLockMode);
	}

	@Override
	public BCcPromoteActionTypeBudgetGroupEO getPromoteActionTypeBudgetGroup(BCcDataId aPromoteActionTypeBudgetGroupId, LockMode aLockMode) {
		BCcPromoteActionTypeBudgetGroupEO promoteActionTypeBudgetGroupEO = resolveData(
				BCcPromoteActionTypeBudgetGroupEO.class,
				aPromoteActionTypeBudgetGroupId,
				aLockMode);
		return promoteActionTypeBudgetGroupEO;
	}

	@Override
	public List<BCcPromoteActionTypeBudgetGroupEO> getPromoteActionTypeBudgetGroupList(List<BCcDataId> aPromoteActionTypeBudgetGroupIdList) {
		BCcgPromoteActionTypeBudgetGroupEOMetadata metadata = BCcgPromoteActionTypeBudgetGroupEOMetadata.promoteActionTypeBudgetGroup;
		HibernateQuery<BCcPromoteActionTypeBudgetGroupEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionTypeBudgetGroupIdList != null) {
			query.where(metadata.promoteActionTypeBudgetGroupId.in(aPromoteActionTypeBudgetGroupIdList, false));
		}

		List<BCcPromoteActionTypeBudgetGroupEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcPromoteActionEO getPromoteAction(BCcDataId aPromoteActionId, LockMode aLockMode) {
		BCcPromoteActionEO promoteActionEO = resolveData(BCcPromoteActionEO.class, aPromoteActionId, aLockMode);
		return promoteActionEO;
	}

	@Override
	public BCcPromoteActionEO insertPromoteAction(BCcPromoteActionEO aPromoteActionEO) {
		BCcPromoteActionEO promoteActionEO = insertData(aPromoteActionEO, true);
		return promoteActionEO;
	}

	@Override
	public void deletePromoteAction(BCcPromoteActionEO aPromoteActionEO) {
		deleteData(aPromoteActionEO);
	}

	@Override
	public List<BCcPromoteActionEO> getPromoteActionList(
			Collection<BCnExternalActionType> aExternalActionTypeCollection,
			Collection<BCnPromoteActionVersionState> aVersionStateCollection,
			Collection<BCcDataId> aPromoteActionGroupIdCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			BCcDateRange aValidSince,
			BCcDateRange aValidUntil) {

		BCcgPromoteActionEOMetadata promoteActionMetadata = BCcgPromoteActionEOMetadata.promoteAction;
		HibernateQuery<BCcPromoteActionEO> query = createDetachedQueryFrom(promoteActionMetadata);

		if (aExternalActionTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					promoteActionMetadata.promoteActionType.externalActionType,
					aExternalActionTypeCollection,
					false));
		}

		if (aPromoteActionGroupIdCollection != null) {
			query.where(promoteActionMetadata.promoteActionType.promoteActionTypeGroup.promoteActionTypeGroupId.in(
					aPromoteActionGroupIdCollection,
					false));
		}

		if (aCustomerCategoryIdCollection != null) {

			BCcgPromoteActionCustomerCategoryEOMetadata promoteActionCustomerCategoryMetadata = BCcgPromoteActionCustomerCategoryEOMetadata.promoteActionCustomerCategory;
			HibernateQuery<BCcPromoteActionCarModelEO> customerCategorySubQuery = createDetachedQueryFrom(promoteActionCustomerCategoryMetadata);

			customerCategorySubQuery.where(promoteActionCustomerCategoryMetadata.customerCategory.customerCategoryId.in(
							aCustomerCategoryIdCollection))
					.where(promoteActionCustomerCategoryMetadata.promoteActionVersion.eq(promoteActionMetadata.currentPromoteActionVersion));

			query.where(customerCategorySubQuery.exists());
		}

		if (aVersionStateCollection != null || aValidSince != null || aValidUntil != null) {

			BCcgPromoteActionVersionEOMetadata promoteActionVersionMetadata = BCcgPromoteActionVersionEOMetadata.promoteActionVersion;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(promoteActionVersionMetadata);

			if (aVersionStateCollection != null) {
				subQuery.where(BCsQueryPredicateUtils.createInPredicate(
						promoteActionVersionMetadata.promoteActionVersionState,
						aVersionStateCollection,
						false));
			}
			if (aValidSince != null) {
				subQuery.where(promoteActionVersionMetadata.validSince.between(aValidSince));
			}
			if (aValidUntil != null) {
				subQuery.where(promoteActionVersionMetadata.validUntil.between(aValidUntil));
			}

			subQuery.where(promoteActionMetadata.promoteActionId.eq(promoteActionVersionMetadata.promoteAction.promoteActionId));

			subQuery.select(promoteActionVersionMetadata.promoteActionVersionId);
			query.where(subQuery.exists());
		}

		List<BCcPromoteActionEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcPromoteActionEO> getPromoteActionList(
			Collection<BCcDataId> aPromoteActionIdCollection,
			Collection<BCcDataId> aPromoteActionGroupTypeIdCollection,
			Collection<BCnDataSourceType> aDataSourceTypeCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Collection<BCcDataId> aCarModelIdCollection,
			BCcDateRange aPromoteActionVersionValidSinceDateRange,
			BCcDateRange aPromoteActionVersionValidUntilDateRange,
			BCnPromoteActionVersionState aPromoteActionVersionState) {

		BCcgPromoteActionEOMetadata metadata = BCcgPromoteActionEOMetadata.promoteAction;
		HibernateQuery<BCcPromoteActionEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionIdCollection != null) {
			query.where(metadata.promoteActionId.in(aPromoteActionIdCollection));
		}

		if (aPromoteActionGroupTypeIdCollection != null) {
			BCcgPromoteActionTypeEOMetadata promoteActionTypeMetadata = BCcgPromoteActionTypeEOMetadata.promoteActionType;
			query.join(metadata.promoteActionType, promoteActionTypeMetadata);

			query.where(promoteActionTypeMetadata.promoteActionTypeGroup.promoteActionTypeGroupId.in(
					aPromoteActionGroupTypeIdCollection,
					false));
		}

		if (aDataSourceTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.dataSourceType, aDataSourceTypeCollection, false));
		}

		if (aCustomerCategoryIdCollection != null) {

			BCcgPromoteActionCustomerCategoryEOMetadata promoteActionCustomerCategoryMetadata = BCcgPromoteActionCustomerCategoryEOMetadata.promoteActionCustomerCategory;
			HibernateQuery<BCcPromoteActionCarModelEO> customerCategorySubQuery = createDetachedQueryFrom(promoteActionCustomerCategoryMetadata);

			customerCategorySubQuery.where(promoteActionCustomerCategoryMetadata.customerCategory.customerCategoryId.in(
							aCustomerCategoryIdCollection))
					.where(promoteActionCustomerCategoryMetadata.promoteActionVersion.eq(metadata.currentPromoteActionVersion));

			query.where(customerCategorySubQuery.exists());
		}

		if (aCarModelIdCollection != null) {

			BCcgPromoteActionCarModelEOMetadata promoteActionCarModelMetadata = BCcgPromoteActionCarModelEOMetadata.promoteActionCarModel;
			HibernateQuery<BCcPromoteActionCarModelEO> carModelSubQuery = createDetachedQueryFrom(promoteActionCarModelMetadata);

			carModelSubQuery.where(promoteActionCarModelMetadata.carModel.carModelId.in(aCarModelIdCollection))
					.where(promoteActionCarModelMetadata.promoteActionVersion.eq(metadata.currentPromoteActionVersion));

			query.where(carModelSubQuery.exists());
		}

		if (aPromoteActionVersionValidSinceDateRange != null) {
			query.where(metadata.currentPromoteActionVersion.validSince.between(aPromoteActionVersionValidSinceDateRange));
		}

		if (aPromoteActionVersionValidUntilDateRange != null) {
			query.where(metadata.currentPromoteActionVersion.validUntil.between(aPromoteActionVersionValidUntilDateRange));
		}

		if (aPromoteActionVersionState != null) {
			query.where(metadata.currentPromoteActionVersion.promoteActionVersionState.eq(aPromoteActionVersionState));
		}

		List<BCcPromoteActionEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcPromoteActionEO> getPromoteActionList(
			BCcDataId aPlanningSheetId,
			BCcDataId aBaselineBudgetId) {

		BCcgPromoteActionEOMetadata metadata = BCcgPromoteActionEOMetadata.promoteAction;
		HibernateQuery<BCcPromoteActionEO> query = createDetachedQueryFrom(metadata);

		if (aPlanningSheetId != null) {
			query.where(metadata.currentPromoteActionVersion.volumePlanningSheet.planningSheetId.eq(aPlanningSheetId));
		}

		if (aBaselineBudgetId != null) {
			query.where(metadata.baselineBudget.baselineBudgetId.eq(aBaselineBudgetId));
		}

		List<BCcPromoteActionEO> result = findAll(query);
		return result;
	}

	@Override
	public Integer getPromoteActionCount(Collection<BCnPromoteActionVersionState> aVersionStateCollection, BCcDateRange aPublishedAt) {
		BCcgPromoteActionEOMetadata promoteActionMetadata = BCcgPromoteActionEOMetadata.promoteAction;
		HibernateQuery<BCcPromoteActionEO> query = createDetachedQueryFrom(promoteActionMetadata);

		if (aVersionStateCollection != null || aPublishedAt != null) {

			BCcgPromoteActionVersionEOMetadata promoteActionVersionMetadata = BCcgPromoteActionVersionEOMetadata.promoteActionVersion;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(promoteActionVersionMetadata);

			if (aVersionStateCollection != null) {
				subQuery.where(BCsQueryPredicateUtils.createInPredicate(
						promoteActionVersionMetadata.promoteActionVersionState,
						aVersionStateCollection,
						false));
			}
			if (aPublishedAt != null) {
				subQuery.where(promoteActionVersionMetadata.publishedAt.between(aPublishedAt));
			}

			subQuery.where(promoteActionMetadata.promoteActionId.eq(promoteActionVersionMetadata.promoteAction.promoteActionId));

			subQuery.select(promoteActionVersionMetadata.promoteActionVersionId);
			query.where(subQuery.exists());
		}

		Long count = getCount(query);

		return count == null ? null : count.intValue();
	}

	@Override
	public List<BCiPromoteActionItemOTO> getPromoteActionItemList(
			BCcDataId[] aPromoteActionTypeIds,
			BCcDataId aTransactionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCiDataFilterITO<?> aDataFilter) {

		BCcPromoteActionForGridQueryBuilder queryBuilder = createPromoteActionForGridQueryBuilder(
				aPromoteActionTypeIds,
				aPromoteActionCarBrand,
				aValidSinceStartDate,
				aValidSinceEndDate,
				aValidUntilStartDate,
				aValidUntilEndDate);
		HibernateQuery<BCiPromoteActionItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiPromoteActionItemOTO> list = findAll(query, aDataFilter);

		resolveSelectedPromoteActionList(list, aTransactionId);

		return list;
	}

	/**
	 * Resolves the list of "promote actions" in the transaction
	 *
	 * @param aSelectedPromoteActionList the list of promote action items
	 * @param aTransactionId the identifier of the transaction
	 */
	private void resolveSelectedPromoteActionList(
			List<? extends BCiPromoteActionItemOTO> aSelectedPromoteActionList,
			BCcDataId aTransactionId) {

		if (aTransactionId == null || aSelectedPromoteActionList.isEmpty()) {
			return;
		}

		Map<BCcDataId, ? extends BCiPromoteActionItemOTO> selectedPromoteActionMap = aSelectedPromoteActionList.stream()
				.filter(item -> item.getPromoteActionId() != null)
				.collect(Collectors.toMap(BCiPromoteActionItemOTO::getPromoteActionId, item -> item));

		Set<BCcDataId> promoteActionIdSet = selectedPromoteActionMap.keySet();

		if (promoteActionIdSet.isEmpty()) {
			return;
		}

		BCcgPromoteActionSelectionTransactionEOMetadata promoteActionSectionTransactionMetadata = BCcgPromoteActionSelectionTransactionEOMetadata.promoteActionSelectionTransaction;
		HibernateQuery<BCcPromoteActionSelectionTransactionEO> query = BCsQueryDslFactory.createDetachedQueryFrom(
				promoteActionSectionTransactionMetadata);

		query.where(promoteActionSectionTransactionMetadata.transaction.transactionId.eq(aTransactionId));
		query.where(promoteActionSectionTransactionMetadata.promoteAction.promoteActionId.in(promoteActionIdSet, false));

		List<BCcPromoteActionSelectionTransactionEO> promoteActionSelectionList = findAll(query);

		for (BCcPromoteActionSelectionTransactionEO promoteActionSelectionTransactionEO : promoteActionSelectionList) {

			BCcPromoteActionEO promoteActionEO = promoteActionSelectionTransactionEO.getPromoteAction();

			BCiPromoteActionItemOTO promoteActionItemOTO = selectedPromoteActionMap.get(promoteActionEO.getPromoteActionId());

			((BCigdPromoteActionItemOTO) promoteActionItemOTO).setIsSelected(true);
		}

	}

	@Override
	public Long getPromoteActionItemCount(
			BCcDataId[] aPromoteActionTypeIds,
			BCcDataId aTransactionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			BCiDataFilterITO<?> aDataFilter) {
		BCcPromoteActionForGridQueryBuilder queryBuilder = createPromoteActionForGridQueryBuilder(
				aPromoteActionTypeIds,
				aPromoteActionCarBrand,
				aValidSinceStartDate,
				aValidSinceEndDate,
				aValidUntilStartDate,
				aValidUntilEndDate);
		HibernateQuery<BCiPromoteActionItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	@Override
	public Map<BCnTrafficLight, Integer> getPromoteActionForecastWithPrognosisCarTrafficLightMap(
			BCcDataId[] aPromoteActionTypeIds,
			Integer aYear,
			Integer aMinimalForecastWithPrognosisCarExploitation,
			Integer aMaximalForecastWithPrognosisCarExploitation) {

		BCcPromoteActionForGridQueryBuilder queryBuilder = createPromoteActionForGridQueryBuilder(
				aPromoteActionTypeIds,
				null,
				null,
				null,
				null,
				null);
		HibernateQuery<?> query = queryBuilder.buildQuery(null, null, false, false);
		BCcgPromoteActionForGridEOMetadata metadata = queryBuilder.getMetadata();

		if (aMinimalForecastWithPrognosisCarExploitation != null) {
			query.where(metadata.forecastWithPrognosisCarExploitation.goe(aMinimalForecastWithPrognosisCarExploitation));
		}
		if (aMaximalForecastWithPrognosisCarExploitation != null) {
			query.where(metadata.forecastWithPrognosisCarExploitation.loe(aMaximalForecastWithPrognosisCarExploitation));
		}
		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}

		query.groupBy(metadata.forecastWithPrognosisCarTrafficLight);

		Map<BCnTrafficLight, Integer> trafficLightMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.forecastWithPrognosisCarTrafficLight).as(metadata.promoteActionId.count().intValue()));
		return trafficLightMap;
	}

	@Override
	public Map<BCnTrafficLight, Integer> getPromoteActionForecastWithPrognosisAmountTrafficLightMap(
			BCcDataId[] aPromoteActionTypeIds, Integer aYear,
			Integer aMinimalForecastWithPrognosisDeltaActualAmount,
			Integer aMaximalForecastWithPrognosisDeltaActualAmount) {

		BCcPromoteActionForGridQueryBuilder queryBuilder = createPromoteActionForGridQueryBuilder(
				aPromoteActionTypeIds,
				null,
				null,
				null,
				null,
				null);
		HibernateQuery<?> query = queryBuilder.buildQuery(null, null, false, false);
		BCcgPromoteActionForGridEOMetadata metadata = queryBuilder.getMetadata();

		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}
		if (aMinimalForecastWithPrognosisDeltaActualAmount != null) {
			query.where(metadata.forecastWithPrognosisDeltaActualAmount.goe(aMinimalForecastWithPrognosisDeltaActualAmount));
		}
		if (aMaximalForecastWithPrognosisDeltaActualAmount != null) {
			query.where(metadata.forecastWithPrognosisDeltaActualAmount.loe(aMaximalForecastWithPrognosisDeltaActualAmount));
		}

		query.groupBy(metadata.forecastWithPrognosisAmountTrafficLight);

		Map<BCnTrafficLight, Integer> trafficLightMap = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.forecastWithPrognosisAmountTrafficLight).as(metadata.promoteActionId.count().intValue()));
		return trafficLightMap;

	}

	private BCcPromoteActionForGridQueryBuilder createPromoteActionForGridQueryBuilder(
			BCcDataId[] aPromoteActionTypeIds,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate) {
		return new BCcPromoteActionForGridQueryBuilder(
				aPromoteActionTypeIds,
				aPromoteActionCarBrand,
				aValidSinceStartDate,
				aValidSinceEndDate,
				aValidUntilStartDate,
				aValidUntilEndDate);
	}

	@Override
	public List<BCcPromoteActionTypeGroupEO> getPromoteActionTypeGroupList(Boolean aIsActive, Boolean aIsCarRelated) {
		BCcgPromoteActionTypeGroupEOMetadata metadata = BCcgPromoteActionTypeGroupEOMetadata.promoteActionTypeGroup;
		HibernateQuery<BCcPromoteActionTypeGroupEO> query = createDetachedQueryFrom(metadata);

		if (aIsActive != null) {

			BCcgPromoteActionTypeEOMetadata promoteActionTypeMetadata = BCcgPromoteActionTypeEOMetadata.promoteActionType;

			HibernateQuery<BCcPromoteActionTypeEO> subQuery = createDetachedQueryFrom(promoteActionTypeMetadata);
			subQuery.where(promoteActionTypeMetadata.promoteActionTypeGroup.eq(metadata));
			subQuery.where(promoteActionTypeMetadata.active.eq(true));

			if (aIsActive) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		if (aIsCarRelated != null) {
			query.where(metadata.isCarRelated.eq(aIsCarRelated));
		}

		List<BCcPromoteActionTypeGroupEO> result = findAll(query);
		return result;
	}

	/* Promote action version*/

	@Override
	public BCcPromoteActionVersionEO getPromoteActionVersion(BCcDataId aPromoteActionVersionId, LockMode aLockMode) {
		BCcPromoteActionVersionEO promoteActionVersionEO = resolveData(BCcPromoteActionVersionEO.class, aPromoteActionVersionId, aLockMode);
		return promoteActionVersionEO;
	}

	@Override
	public BCcPromoteActionVersionEO insertPromoteActionVersion(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		BCcPromoteActionVersionEO promoteActionVersionEO = insertData(aPromoteActionVersionEO, true);
		promoteActionVersionEO.getPromoteAction().getPromoteActionVersionCollection().add(promoteActionVersionEO);
		return promoteActionVersionEO;
	}

	@Override
	public List<BCiPromoteActionVersionItemOTO> getPromoteActionVersionItemList(
			BCcDataId[] aPromoteActionTypeIds, BCiDataFilterITO<?> aDataFilter) {

		BCcPromoteActionVersionForGridQueryBuilder queryBuilder = createPromoteActionVersionForGridQueryBuilder(aPromoteActionTypeIds);
		HibernateQuery<BCiPromoteActionVersionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiPromoteActionVersionItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getPromoteActionVersionItemCount(
			BCcDataId[] aPromoteActionTypeIds, BCiDataFilterITO<?> aDataFilter) {
		BCcPromoteActionVersionForGridQueryBuilder queryBuilder = createPromoteActionVersionForGridQueryBuilder(aPromoteActionTypeIds);
		HibernateQuery<BCiPromoteActionVersionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	private BCcPromoteActionVersionForGridQueryBuilder createPromoteActionVersionForGridQueryBuilder(BCcDataId[] aPromoteActionTypeIds) {
		return new BCcPromoteActionVersionForGridQueryBuilder(aPromoteActionTypeIds);
	}

	@Override
	public BCcPromoteActionCarModelEO insertPromoteActionCarModel(BCcPromoteActionCarModelEO aPromoteActionCarModelEO) {
		BCcPromoteActionCarModelEO promoteActionCarModelEO = insertData(aPromoteActionCarModelEO, true);
		promoteActionCarModelEO.getPromoteActionVersion().getPromoteActionCarModelCollection().add(promoteActionCarModelEO);
		return promoteActionCarModelEO;
	}

	@Override
	public void deletePromoteActionCarModel(BCcPromoteActionCarModelEO aPromoteActionCarModelEO) {
		BCcPromoteActionVersionEO promoteActionVersionEO = aPromoteActionCarModelEO.getPromoteActionVersion();
		promoteActionVersionEO.getPromoteActionCarModelCollection().remove(aPromoteActionCarModelEO);
		deleteData(aPromoteActionCarModelEO);
	}

	@Override
	public BCcPromoteActionCustomerCategoryEO insertPromoteActionCustomerCategory(BCcPromoteActionCustomerCategoryEO aPromoteActionCustomerCategoryEO) {
		BCcPromoteActionCustomerCategoryEO promoteActionCustomerCategoryEO = insertData(aPromoteActionCustomerCategoryEO, true);
		promoteActionCustomerCategoryEO.getPromoteActionVersion().getPromoteActionCustomerCategoryCollection().add(
				promoteActionCustomerCategoryEO);
		return promoteActionCustomerCategoryEO;
	}

	@Override
	public void deletePromoteActionCustomerCategory(BCcPromoteActionCustomerCategoryEO aPromoteActionCustomerCategoryEO) {
		BCcPromoteActionVersionEO promoteActionVersionEO = aPromoteActionCustomerCategoryEO.getPromoteActionVersion();
		promoteActionVersionEO.getPromoteActionCustomerCategoryCollection().remove(aPromoteActionCustomerCategoryEO);
		deleteData(aPromoteActionCustomerCategoryEO);
	}

	@Override
	public BCcPromoteActionExternalActionEO insertPromoteActionExternalAction(BCcPromoteActionExternalActionEO aPromoteActionExternalActionEO) {
		BCcPromoteActionExternalActionEO promoteActionExternalActionEO = insertData(aPromoteActionExternalActionEO, true);
		promoteActionExternalActionEO.getPromoteActionVersion().getPromoteActionExternalActionCollection().add(promoteActionExternalActionEO);
		return promoteActionExternalActionEO;
	}

	@Override
	public void deletePromoteActionExternalAction(BCcPromoteActionExternalActionEO aPromoteActionExternalActionEO) {
		BCcPromoteActionVersionEO promoteActionVersionEO = aPromoteActionExternalActionEO.getPromoteActionVersion();
		promoteActionVersionEO.getPromoteActionExternalActionCollection().remove(aPromoteActionExternalActionEO);
		deleteData(aPromoteActionExternalActionEO);
	}

	@Override
	public BCcPromoteActionSectionEO insertPromoteActionSection(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		BCcPromoteActionSectionEO promoteActionSectionEO = insertData(aPromoteActionSectionEO, true);
		promoteActionSectionEO.getPromoteActionVersion().getPromoteActionSectionCollection().add(promoteActionSectionEO);
		return promoteActionSectionEO;
	}

	@Override
	public void deletePromoteActionSection(BCcPromoteActionSectionEO aPromoteActionSectionEO) {
		aPromoteActionSectionEO.getPromoteActionVersion().getPromoteActionSectionCollection().remove(aPromoteActionSectionEO);
		deleteData(aPromoteActionSectionEO);
	}

	@Override
	public Integer getPromoteActionSectionCount(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCnPromoteActionSectionState aPromoteActionSectionState,
			BCnPromoteActionVersionState aPromoteActionVersionState,
			BCnPromoteActionApprovalState aPromoteActionApprovalState,
			BCnUserRole aUserRole) {

		BCcgPromoteActionSectionEOMetadata metadata = BCcgPromoteActionSectionEOMetadata.promoteActionSection;
		HibernateQuery<BCcPromoteActionSectionEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionSectionType != null) {
			query.where(metadata.promoteActionSectionType.eq(aPromoteActionSectionType));
		}
		if (aPromoteActionSectionState != null) {
			query.where(metadata.promoteActionSectionState.eq(aPromoteActionSectionState));
		}
		if (aPromoteActionVersionState != null) {
			query.where(metadata.promoteActionVersion.promoteActionVersionState.eq(aPromoteActionVersionState));
		}

		if (aPromoteActionApprovalState != null || aUserRole != null) {
			BCcgPromoteActionSectionApprovalEOMetadata approvalMetadata = BCcgPromoteActionSectionApprovalEOMetadata.promoteActionSectionApproval;
			HibernateQuery<BCcPromoteActionSectionApprovalEO> subQuery = createDetachedQueryFrom(approvalMetadata);

			subQuery.where(approvalMetadata.promoteActionSection.promoteActionSectionId.eq(metadata.promoteActionSectionId));

			if (aPromoteActionApprovalState != null) {
				subQuery.where(approvalMetadata.approvalState.eq(aPromoteActionApprovalState));
			}
			if (aUserRole != null) {
				subQuery.where(approvalMetadata.userRoleDefinition.userRole.eq(aUserRole));
			}

			query.where(subQuery.exists());
		}

		Long count = getCount(query);

		return count == null ? null : count.intValue();
	}

	@Override
	public BCcPromoteActionSectionDocumentEO getPromoteActionSectionDocument(
			BCcDataId aPromoteActionSectionDocumentId, LockMode aLockMode) {
		BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = resolveData(
				BCcPromoteActionSectionDocumentEO.class,
				aPromoteActionSectionDocumentId,
				aLockMode);
		return promoteActionSectionDocumentEO;
	}

	@Override
	public BCcPromoteActionSectionDocumentEO insertPromoteActionSectionDocument(BCcPromoteActionSectionDocumentEO aPromoteActionSectionDocumentEO) {

		BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = insertData(aPromoteActionSectionDocumentEO, true);
		aPromoteActionSectionDocumentEO.getPromoteActionSection().getPromoteActionSectionDocumentCollection().add(
				aPromoteActionSectionDocumentEO);
		return promoteActionSectionDocumentEO;
	}

	@Override
	public void deletePromoteActionSectionDocument(BCcPromoteActionSectionDocumentEO aPromoteActionSectionDocumentEO) {

		aPromoteActionSectionDocumentEO.getPromoteActionSection().getPromoteActionSectionDocumentCollection().remove(
				aPromoteActionSectionDocumentEO);
		deleteData(aPromoteActionSectionDocumentEO);
	}

	@Override
	public List<BCcPromoteActionSectionDocumentEO> getPromoteActionSectionDocumentList(
			Collection<BCnPromoteActionVersionState> aPromoteActionVersionStateCollection,
			Collection<BCnExternalActionType> aExternalActionTypeCollection,
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCnPromoteActionSectionDocumentType aPromoteActionSectionDocumentType) {

		BCcgPromoteActionSectionDocumentEOMetadata metadata = BCcgPromoteActionSectionDocumentEOMetadata.promoteActionSectionDocument;
		HibernateQuery<BCcPromoteActionSectionDocumentEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionVersionStateCollection != null || aExternalActionTypeCollection != null || aPromoteActionSectionType != null) {
			BCcgPromoteActionSectionEOMetadata promoteActionSectionMetadata = BCcgPromoteActionSectionEOMetadata.promoteActionSection;
			query.join(metadata.promoteActionSection, promoteActionSectionMetadata);

			BCcgPromoteActionVersionEOMetadata promoteActionVersionMetadata = BCcgPromoteActionVersionEOMetadata.promoteActionVersion;
			query.join(promoteActionSectionMetadata.promoteActionVersion, promoteActionVersionMetadata);

			if (aPromoteActionVersionStateCollection != null) {
				query.where(BCsQueryPredicateUtils.createInPredicate(
						promoteActionVersionMetadata.promoteActionVersionState,
						aPromoteActionVersionStateCollection,
						false));
			}

			if (aExternalActionTypeCollection != null) {

				BCcgPromoteActionEOMetadata promoteActionMetadata = BCcgPromoteActionEOMetadata.promoteAction;
				query.leftJoin(promoteActionVersionMetadata.promoteAction, promoteActionMetadata);

				query.where(BCsQueryPredicateUtils.createInPredicate(
						promoteActionMetadata.promoteActionType.externalActionType,
						aExternalActionTypeCollection,
						false));
			}

			if (aPromoteActionSectionType != null) {
				query.where(promoteActionSectionMetadata.promoteActionSectionType.eq(aPromoteActionSectionType));
			}
		}

		if (aPromoteActionSectionDocumentType != null) {
			query.where(metadata.documentType.eq(aPromoteActionSectionDocumentType));
		}

		List<BCcPromoteActionSectionDocumentEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcPromoteActionSectionApprovalEO getPromoteActionSectionApproval(BCcDataId aPromoteActionSectionApprovalId, LockMode aLockMode) {

		BCcPromoteActionSectionApprovalEO promoteActionSectionApprovalEO = resolveData(
				BCcPromoteActionSectionApprovalEO.class,
				aPromoteActionSectionApprovalId,
				aLockMode);
		return promoteActionSectionApprovalEO;
	}

	@Override
	public BCcPromoteActionSectionApprovalEO insertPromoteActionSectionApproval(BCcPromoteActionSectionApprovalEO aPromoteActionSectionApprovalEO) {
		BCcPromoteActionSectionApprovalEO promoteActionSectionApprovalEO = insertData(aPromoteActionSectionApprovalEO, true);
		promoteActionSectionApprovalEO.getPromoteActionSection().getPromoteActionSectionApprovalCollection().add(
				promoteActionSectionApprovalEO);
		return promoteActionSectionApprovalEO;
	}

	@Override
	public void deletePromoteActionSectionApproval(BCcPromoteActionSectionApprovalEO aPromoteActionSectionApprovalEO) {
		aPromoteActionSectionApprovalEO.getPromoteActionSection().getPromoteActionSectionApprovalCollection().remove(
				aPromoteActionSectionApprovalEO);
		deleteData(aPromoteActionSectionApprovalEO);
	}

	@Override
	public Integer getPromoteActionSectionApprovalCount(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCnPromoteActionSectionState aPromoteActionSectionState,
			BCnPromoteActionVersionState aPromoteActionVersionState,
			BCnPromoteActionApprovalState aPromoteActionApprovalState,
			BCnUserRole aUserRole) {

		BCcgPromoteActionSectionApprovalEOMetadata metadata = BCcgPromoteActionSectionApprovalEOMetadata.promoteActionSectionApproval;
		HibernateQuery<BCcPromoteActionBudgetPlanItemEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionSectionType != null) {
			query.where(metadata.promoteActionSection.promoteActionSectionType.eq(aPromoteActionSectionType));
		}
		if (aPromoteActionSectionState != null) {
			query.where(metadata.promoteActionSection.promoteActionSectionState.eq(aPromoteActionSectionState));
		}
		if (aPromoteActionVersionState != null) {
			query.where(metadata.promoteActionSection.promoteActionVersion.promoteActionVersionState.eq(aPromoteActionVersionState));
		}
		if (aPromoteActionApprovalState != null) {
			query.where(metadata.approvalState.eq(aPromoteActionApprovalState));
		}
		if (aUserRole != null) {
			query.where(metadata.userRoleDefinition.userRole.eq(aUserRole));
		}

		Long count = getCount(query);

		return count == null ? null : count.intValue();
	}

	@Override
	public BCcPromoteActionSelectionTransactionEO findPromoteActionSelectionTransaction(
			BCcDataId aPromoteActionId,
			BCcDataId aTransactionId) {

		BCcgPromoteActionSelectionTransactionEOMetadata metadata = BCcgPromoteActionSelectionTransactionEOMetadata.promoteActionSelectionTransaction;
		HibernateQuery<BCcPromoteActionSelectionTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.promoteAction.promoteActionId.eq(aPromoteActionId));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		return findUniqueByQuery(query, false);
	}

	@Override
	public BCcPromoteActionSelectionTransactionEO insertPromoteActionSelectionTransaction(BCcPromoteActionSelectionTransactionEO aPromoteActionSelectionTransactionEO) {
		BCcPromoteActionSelectionTransactionEO promoteActionSectionTransactionEO = insertData(aPromoteActionSelectionTransactionEO, true);

		return promoteActionSectionTransactionEO;
	}

	@Override
	public void deletePromoteActionSelectionTransaction(BCcPromoteActionSelectionTransactionEO aPromoteActionSelectionTransactionEO) {
		deleteData(aPromoteActionSelectionTransactionEO);
	}

	@Override
	public List<BCcPromoteActionSelectionTransactionEO> getPromoteActionSelectionTransactionList(
			List<BCcDataId> aPromoteActionIdList, BCcDataId aTransactionId) {
		BCcgPromoteActionSelectionTransactionEOMetadata metadata = BCcgPromoteActionSelectionTransactionEOMetadata.promoteActionSelectionTransaction;
		HibernateQuery<BCcPromoteActionSelectionTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionIdList != null) {
			query.where(metadata.promoteAction.promoteActionId.in(aPromoteActionIdList, false));
		}

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		return findAll(query);
	}

	@Override
	public BCcPromoteActionBudgetPlanItemEO findPromoteActionBudgetPlanItem(
			BCcDataId aPromoteActionSectionId,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId) {

		BCcgPromoteActionBudgetPlanItemEOMetadata metadata = BCcgPromoteActionBudgetPlanItemEOMetadata.promoteActionBudgetPlanItem;
		HibernateQuery<BCcPromoteActionBudgetPlanItemEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.promoteActionSection.promoteActionSectionId.eq(aPromoteActionSectionId));

		query.where(metadata.valueLevel.carModel.carModelId.eqOrNull(aCarModelId));
		query.where(metadata.valueLevel.customerCategory.customerCategoryId.eqOrNull(aCustomerCategoryId));

		BCcPromoteActionBudgetPlanItemEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcPromoteActionBudgetPlanItemEO insertPromoteActionBudgetPlanItem(BCcPromoteActionBudgetPlanItemEO aPromoteActionBudgetPlanItemEO) {
		BCcPromoteActionBudgetPlanItemEO promoteActionBudgetPlanItemEO = insertData(aPromoteActionBudgetPlanItemEO, true);
		promoteActionBudgetPlanItemEO.getPromoteActionSection().getPromoteActionBudgetPlanItemCollection().add(promoteActionBudgetPlanItemEO);
		return promoteActionBudgetPlanItemEO;
	}

	@Override
	public void deletePromoteActionBudgetPlanItem(BCcPromoteActionBudgetPlanItemEO aPromoteActionBudgetPlanItemEO) {
		aPromoteActionBudgetPlanItemEO.getPromoteActionSection().getPromoteActionBudgetPlanItemCollection().remove(
				aPromoteActionBudgetPlanItemEO);
		deleteData(aPromoteActionBudgetPlanItemEO);
	}

	@Override
	public BCcPromoteActionBudgetActualItemEO insertPromoteActionBudgetActualItem(BCcPromoteActionBudgetActualItemEO aPromoteActionBudgetActualItemEO) {
		BCcPromoteActionBudgetActualItemEO promoteActionBudgetActualItemEO = insertData(aPromoteActionBudgetActualItemEO, true);
		promoteActionBudgetActualItemEO.getPromoteActionSection().getPromoteActionBudgetActualItemCollection().add(
				promoteActionBudgetActualItemEO);
		return promoteActionBudgetActualItemEO;
	}

	@Override
	public void deletePromoteActionBudgetActualItem(BCcPromoteActionBudgetActualItemEO aPromoteActionBudgetActualItemEO) {
		aPromoteActionBudgetActualItemEO.getPromoteActionSection().getPromoteActionBudgetActualItemCollection().remove(
				aPromoteActionBudgetActualItemEO);
		deleteData(aPromoteActionBudgetActualItemEO);
	}

	@Override
	public BCcPromoteActionStatisticsItemEO findPromoteActionStatistic(
			BCcDataId aPromoteActionVersionId,
			BCnCarBrand aCarBrand,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId) {

		BCcgPromoteActionStatisticsItemEOMetadata metadata = BCcgPromoteActionStatisticsItemEOMetadata.promoteActionStatisticsItem;
		HibernateQuery<BCcPromoteActionStatisticsItemEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionVersionId != null) {
			query.where(metadata.promoteActionVersionId.eq(aPromoteActionVersionId));
		}

		if (aCarBrand != null) {
			query.where(metadata.carBrand.eq(aCarBrand));
		}
		else {
			query.where(metadata.carBrand.isNull());
		}

		if (aCarModelId != null) {
			query.where(metadata.carModel.carModelId.eq(aCarModelId));
		}
		else {
			query.where(metadata.carModel.isNull());
		}

		if (aCustomerCategoryId != null) {
			query.where(metadata.customerCategory.customerCategoryId.eq(aCustomerCategoryId));
		}
		else {
			query.where(metadata.customerCategory.isNull());
		}

		return findUniqueByQuery(query, false);
	}

	@Override
	public List<BCcPromoteActionStatisticsItemEO> getPromoteActionStatisticList(
			BCcDataId aPromoteActionVersionId,
			BCnCarBrand aCarBrand,
			boolean aIncludeEmptyCarBrand) {

		BCcgPromoteActionStatisticsItemEOMetadata metadata = BCcgPromoteActionStatisticsItemEOMetadata.promoteActionStatisticsItem;
		HibernateQuery<BCcPromoteActionStatisticsItemEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionVersionId != null) {
			query.where(metadata.promoteActionVersionId.eq(aPromoteActionVersionId));
		}

		if (aCarBrand != null) {
			BooleanExpression brandExpression = metadata.carBrand.eq(aCarBrand);
			if (aIncludeEmptyCarBrand) {
				brandExpression = brandExpression.or(metadata.carBrand.isNull());
			}

			query.where(brandExpression);
		}
		else if (!aIncludeEmptyCarBrand) {
			query.where(metadata.carBrand.isNotNull());
		}

		List<BCcPromoteActionStatisticsItemEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcPromoteActionAnalysisItemEO> getPromoteActionAnalysisItemList(
			Collection<BCcDataId> aPromoteActionIdCollection,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Collection<BCcDataId> aPromoteActionGroupTypeIdCollection,
			Collection<BCnDataSourceType> aDataSourceTypeCollection,
			BCcDateRange aPromoteActionVersionValidSinceDateRange,
			BCcDateRange aPromoteActionVersionValidUntilDateRange,
			BCnPromoteActionVersionState aPromoteActionVersionState) {

		BCcgPromoteActionAnalysisItemEOMetadata metadata = BCcgPromoteActionAnalysisItemEOMetadata.promoteActionAnalysisItem;
		HibernateQuery<BCcPromoteActionAnalysisItemEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionIdCollection != null || aPromoteActionGroupTypeIdCollection != null || aDataSourceTypeCollection != null
				|| aPromoteActionVersionValidSinceDateRange != null || aPromoteActionVersionValidUntilDateRange != null
				|| aPromoteActionVersionState != null) {
			BCcgPromoteActionSectionEOMetadata promoteActionSectionMetadata = BCcgPromoteActionSectionEOMetadata.promoteActionSection;
			query.join(metadata.promoteActionSection, promoteActionSectionMetadata);

			BCcgPromoteActionVersionEOMetadata promoteActionVersionMetadata = BCcgPromoteActionVersionEOMetadata.promoteActionVersion;
			query.join(promoteActionSectionMetadata.promoteActionVersion, promoteActionVersionMetadata);

			BCcgPromoteActionEOMetadata promoteActionMetadata = BCcgPromoteActionEOMetadata.promoteAction;
			query.join(promoteActionVersionMetadata.promoteAction, promoteActionMetadata);

			if (aPromoteActionIdCollection != null) {
				query.where(promoteActionMetadata.promoteActionId.in(aPromoteActionIdCollection));
			}

			if (aPromoteActionGroupTypeIdCollection != null) {
				BCcgPromoteActionTypeEOMetadata promoteActionTypeMetadata = BCcgPromoteActionTypeEOMetadata.promoteActionType;
				query.join(promoteActionMetadata.promoteActionType, promoteActionTypeMetadata);

				query.where(promoteActionTypeMetadata.promoteActionTypeGroup.promoteActionTypeGroupId.in(
						aPromoteActionGroupTypeIdCollection,
						false));
			}

			if (aDataSourceTypeCollection != null) {
				query.where(BCsQueryPredicateUtils.createInPredicate(promoteActionMetadata.dataSourceType, aDataSourceTypeCollection, false));
			}

			if (aPromoteActionVersionValidSinceDateRange != null) {
				query.where(promoteActionVersionMetadata.validSince.between(aPromoteActionVersionValidSinceDateRange));
			}

			if (aPromoteActionVersionValidUntilDateRange != null) {
				query.where(promoteActionVersionMetadata.validUntil.between(aPromoteActionVersionValidUntilDateRange));
			}

			if (aPromoteActionVersionState != null) {
				query.where(promoteActionVersionMetadata.promoteActionVersionState.eq(aPromoteActionVersionState));
			}
		}

		if (aCarModelIdCollection != null || aCustomerCategoryIdCollection != null) {

			BCcgValueLevelEOMetadata valueLevelMetadata = BCcgValueLevelEOMetadata.valueLevel;
			query.join(metadata.valueLevel, valueLevelMetadata);

			if (aCarModelIdCollection != null) {
				query.where(valueLevelMetadata.carModel.carModelId.in(aCarModelIdCollection, false));
			}

			if (aCustomerCategoryIdCollection != null) {
				query.where(valueLevelMetadata.customerCategory.customerCategoryId.in(aCustomerCategoryIdCollection, false));
			}

		}

		List<BCcPromoteActionAnalysisItemEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcPromoteActionAnalysisItemEO insertPromoteActionAnalysisItem(BCcPromoteActionAnalysisItemEO aPromoteActionAnalysisItemEO) {
		BCcPromoteActionAnalysisItemEO promoteActionAnalysisItemEO = insertData(aPromoteActionAnalysisItemEO, true);
		promoteActionAnalysisItemEO.getPromoteActionSection().getPromoteActionAnalysisItemCollection().add(promoteActionAnalysisItemEO);
		return promoteActionAnalysisItemEO;
	}

	@Override
	public void deletePromoteActionAnalysisItem(BCcPromoteActionAnalysisItemEO aPromoteActionAnalysisItemEO) {
		BCcPromoteActionSectionEO promoteActionSectionEO = aPromoteActionAnalysisItemEO.getPromoteActionSection();
		promoteActionSectionEO.getPromoteActionAnalysisItemCollection().remove(aPromoteActionAnalysisItemEO);
		deleteData(aPromoteActionAnalysisItemEO);

	}

	@Override
	public BCcPromoteActionDocumentEO getPromoteActionDocument(BCcDataId aPromoteActionDocumentId, LockMode aLockMode) {
		BCcPromoteActionDocumentEO promoteActionDocumentEO = resolveData(BCcPromoteActionDocumentEO.class, aPromoteActionDocumentId, aLockMode);
		return promoteActionDocumentEO;
	}

	@Override
	public BCcPromoteActionDocumentEO insertPromoteActionDocument(BCcPromoteActionDocumentEO aPromoteActionDocumentEO) {
		BCcPromoteActionDocumentEO promoteActionDocumentEO = insertData(aPromoteActionDocumentEO, true);
		promoteActionDocumentEO.getPromoteActionVersion().getPromoteActionDocumentCollection().add(promoteActionDocumentEO);
		return promoteActionDocumentEO;
	}

	@Override
	public void deletePromoteActionDocument(BCcPromoteActionDocumentEO aPromoteActionDocumentEO) {
		BCcPromoteActionVersionEO promoteActionVersionEO = aPromoteActionDocumentEO.getPromoteActionVersion();
		promoteActionVersionEO.getPromoteActionDocumentCollection().remove(aPromoteActionDocumentEO);
		deleteData(aPromoteActionDocumentEO);
	}

	@Override
	public List<BCiPromoteActionDocumentItemOTO> getPromoteActionDocumentItemList(
			BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCcPromoteActionDocumentForGridQueryBuilder queryBuilder = createPromoteActionDocumentForGridQueryBuilder(aPromoteActionId);
		HibernateQuery<BCiPromoteActionDocumentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiPromoteActionDocumentItemOTO> recordList = findAll(query, aDataFilter);
		return recordList;
	}

	@Override
	public Long getPromoteActionDocumentItemCount(BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {
		BCcPromoteActionDocumentForGridQueryBuilder queryBuilder = createPromoteActionDocumentForGridQueryBuilder(aPromoteActionId);
		HibernateQuery<BCiPromoteActionDocumentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);

		return count;
	}

	private BCcPromoteActionDocumentForGridQueryBuilder createPromoteActionDocumentForGridQueryBuilder(BCcDataId aPromoteActionId) {
		return new BCcPromoteActionDocumentForGridQueryBuilder(aPromoteActionId);
	}

	@Override
	public BCcPromoteActionParameterEO getPromoteActionParameter(BCcDataId aPromoteActionParameterId, LockMode aLockMode) {
		BCcPromoteActionParameterEO promoteActionParameterEO = resolveData(
				BCcPromoteActionParameterEO.class,
				aPromoteActionParameterId,
				aLockMode);
		return promoteActionParameterEO;
	}

	@Override
	public BCcPromoteActionParameterEO findPromoteActionParameter(
			BCnPromoteActionSectionType aPromoteActionSectionType,
			BCcDataId aPromoteActionTypeGroupId,
			BCcDataId aPromoteActionTypeId) {

		BCcgPromoteActionParameterEOMetadata metadata = BCcgPromoteActionParameterEOMetadata.promoteActionParameter;
		HibernateQuery<BCcPromoteActionParameterEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionSectionType != null) {
			query.where(metadata.promoteActionSectionType.eq(aPromoteActionSectionType));
		}
		else {
			query.where(metadata.promoteActionSectionType.isNull());
		}

		query.where(metadata.promoteActionTypeGroup.promoteActionTypeGroupId.eqOrNull(aPromoteActionTypeGroupId));
		query.where(metadata.promoteActionType.promoteActionTypeId.eqOrNull(aPromoteActionTypeId));

		BCcPromoteActionParameterEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcPromoteActionCustomerCategoryApprovalUserRoleEO insertPromoteActionCustomerCategoryApprovalUserRoleEO(
			BCcPromoteActionCustomerCategoryApprovalUserRoleEO aPromoteActionCustomerCategoryApprovalUserRoleEO) {
		BCcPromoteActionCustomerCategoryApprovalUserRoleEO promoteActionCustomerCategoryApprovalUserRoleEO = insertData(
				aPromoteActionCustomerCategoryApprovalUserRoleEO,
				true);

		return promoteActionCustomerCategoryApprovalUserRoleEO;
	}

	@Override
	public List<BCcPromoteActionCustomerCategoryApprovalUserRoleEO> getPromoteActionCustomerCategoryApprovalUserRoleList(
			BCcDataId aPromoteActionParameterId, BCcDataId aCustomerCategoryStructureId, Collection<BCcDataId> aCustomerCategoryIdCollection) {

		BCcgPromoteActionCustomerCategoryApprovalUserRoleEOMetadata metadata = BCcgPromoteActionCustomerCategoryApprovalUserRoleEOMetadata.promoteActionCustomerCategoryApprovalUserRole;
		HibernateQuery<BCcPromoteActionCustomerCategoryApprovalUserRoleEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionParameterId != null) {
			query.where(metadata.promoteActionParameter.promoteActionParameterId.eq(aPromoteActionParameterId));
		}

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructureItem.customerCategoryStructure.customerCategoryStructureId.eq(
					aCustomerCategoryStructureId));
		}

		if (aCustomerCategoryIdCollection != null) {
			query.where(metadata.customerCategoryStructureItem.customerCategory.customerCategoryId.in(aCustomerCategoryIdCollection));
		}

		List<BCcPromoteActionCustomerCategoryApprovalUserRoleEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcPromoteActionTocTextBlockEO getPromoteActionTocTextBlock(BCcDataId aPromoteActionTocTextBlockId, LockMode aLockMode) {
		return resolveData(BCcPromoteActionTocTextBlockEO.class, aPromoteActionTocTextBlockId, aLockMode);
	}

	@Override
	public BCcPromoteActionTocTextBlockEO findPromoteActionTocTextBlock(BCcDataId aPromoteActionVersionId, BCcDataId aTocTextBlockId) {
		BCcgPromoteActionTocTextBlockEOMetadata metadata = BCcgPromoteActionTocTextBlockEOMetadata.promoteActionTocTextBlock;

		BCcPromoteActionTocTextBlockEO result = findUniqueByPredicates(
				metadata,
				false,
				metadata.promoteActionVersion.promoteActionVersionId.eq(aPromoteActionVersionId),
				metadata.tocTextBlock.tocTextBlockId.eq(aTocTextBlockId));
		return result;
	}

	@Override
	public BCcPromoteActionTocTextBlockEO insertPromoteActionTocTextBlock(BCcPromoteActionTocTextBlockEO aPromoteActionTocTextBlockEO) {
		BCcPromoteActionTocTextBlockEO promoteActionTocTextBlockEO = insertData(aPromoteActionTocTextBlockEO, true);
		promoteActionTocTextBlockEO.getPromoteActionVersion().getPromoteActionTocTextBlockCollection().add(promoteActionTocTextBlockEO);
		return promoteActionTocTextBlockEO;
	}

	@Override
	public void deletePromoteActionTocTextBlock(BCcPromoteActionTocTextBlockEO aPromoteActionTocTextBlockEO) {
		aPromoteActionTocTextBlockEO.getPromoteActionVersion().getPromoteActionTocTextBlockCollection().remove(aPromoteActionTocTextBlockEO);
		deleteData(aPromoteActionTocTextBlockEO);
	}

	@Override
	public BCcExternalIncentiveActionEO insertExternalIncentiveAction(BCcExternalIncentiveActionEO aExternalIncentiveActionEO) {
		BCcExternalIncentiveActionEO externalIncentiveActionEO = insertData(aExternalIncentiveActionEO, true);
		externalIncentiveActionEO.getPromoteAction().getExternalIncentiveActionCollection().add(externalIncentiveActionEO);
		return externalIncentiveActionEO;
	}

	@Override
	public void deleteExternalIncentiveAction(BCcExternalIncentiveActionEO aExternalIncentiveActionEO) {
		aExternalIncentiveActionEO.getPromoteAction().getExternalIncentiveActionCollection().remove(aExternalIncentiveActionEO);
		deleteData(aExternalIncentiveActionEO);
	}

	@Override
	public List<BCiExternalIncentiveActionItemOTO> getExternalIncentiveActionItemList(
			BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalIncentiveActionForGridQueryBuilder queryBuilder = createExternalIncentiveActionForGridQueryBuilder(aPromoteActionId);
		HibernateQuery<BCiExternalIncentiveActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiExternalIncentiveActionItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getExternalIncentiveActionItemCount(BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalIncentiveActionForGridQueryBuilder queryBuilder = createExternalIncentiveActionForGridQueryBuilder(aPromoteActionId);
		HibernateQuery<BCiExternalIncentiveActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	@Override
	public BCiExternalIncentiveActionItemOTO getExternalIncentiveActionSummaryItem(
			BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalIncentiveActionForGridQueryBuilder queryBuilder = createExternalIncentiveActionForGridQueryBuilder(aPromoteActionId);
		HibernateQuery<BCiExternalIncentiveActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		BCcgExternalIncentiveActionForGridEOMetadata metadata = queryBuilder.getMetadata();
		ResultTransformer<Map<BCcDataId, Group>> groupingTransformer = GroupBy.groupBy(metadata.promoteActionId)
				.as(
						GroupBy.sum(metadata.newApplicationCount),
						GroupBy.sum(metadata.newApplicationAmount),
						GroupBy.sum(metadata.exportedApplicationCount),
						GroupBy.sum(metadata.exportedApplicationAmount),
						GroupBy.sum(metadata.bookedApplicationCount),
						GroupBy.sum(metadata.bookedApplicationAmount),
						GroupBy.sum(metadata.declinedApplicationCount),
						GroupBy.sum(metadata.declinedApplicationAmount));

		Map<BCcDataId, Group> queryResult = findTransformedByQuery(query, groupingTransformer);
		Group summaryGroup = queryResult.get(aPromoteActionId);

		Integer newApplicationCount = summaryGroup == null ? 0 : summaryGroup.getOne(metadata.newApplicationCount);
		BigDecimal newApplicationAmount = summaryGroup == null ? BigDecimal.ZERO : summaryGroup.getOne(metadata.newApplicationAmount);
		Integer exportedApplicationCount = summaryGroup == null ? 0 : summaryGroup.getOne(metadata.exportedApplicationCount);
		BigDecimal exportedApplicationAmount = summaryGroup == null ? BigDecimal.ZERO : summaryGroup.getOne(metadata.exportedApplicationAmount);
		Integer bookedApplicationCount = summaryGroup == null ? 0 : summaryGroup.getOne(metadata.bookedApplicationCount);
		BigDecimal bookedApplicationAmount = summaryGroup == null ? BigDecimal.ZERO : summaryGroup.getOne(metadata.bookedApplicationAmount);
		Integer declinedApplicationCount = summaryGroup == null ? 0 : summaryGroup.getOne(metadata.declinedApplicationCount);
		BigDecimal declinedApplicationAmount = summaryGroup == null ? BigDecimal.ZERO : summaryGroup.getOne(metadata.declinedApplicationAmount);

		BCigdExternalIncentiveActionItemOTO externalIncentiveActionSummaryItemOTO = new BCcgdExternalIncentiveActionItemOTO();
		externalIncentiveActionSummaryItemOTO.setExternalIncentiveActionId(null);
		externalIncentiveActionSummaryItemOTO.setYear(null);
		externalIncentiveActionSummaryItemOTO.setActionCode(null);
		externalIncentiveActionSummaryItemOTO.setActionName(null);
		externalIncentiveActionSummaryItemOTO.setValidSince(null);
		externalIncentiveActionSummaryItemOTO.setValidUntil(null);
		externalIncentiveActionSummaryItemOTO.setActionState(null);
		externalIncentiveActionSummaryItemOTO.setAccountName(null);
		externalIncentiveActionSummaryItemOTO.setBudgetName(null);
		externalIncentiveActionSummaryItemOTO.setNewApplicationCount(newApplicationCount);
		externalIncentiveActionSummaryItemOTO.setNewApplicationAmount(newApplicationAmount);
		externalIncentiveActionSummaryItemOTO.setExportedApplicationCount(exportedApplicationCount);
		externalIncentiveActionSummaryItemOTO.setExportedApplicationAmount(exportedApplicationAmount);
		externalIncentiveActionSummaryItemOTO.setBookedApplicationCount(bookedApplicationCount);
		externalIncentiveActionSummaryItemOTO.setBookedApplicationAmount(bookedApplicationAmount);
		externalIncentiveActionSummaryItemOTO.setDeclinedApplicationCount(declinedApplicationCount);
		externalIncentiveActionSummaryItemOTO.setDeclinedApplicationAmount(declinedApplicationAmount);

		return externalIncentiveActionSummaryItemOTO;
	}

	private BCcExternalIncentiveActionForGridQueryBuilder createExternalIncentiveActionForGridQueryBuilder(BCcDataId aPromoteActionId) {
		return new BCcExternalIncentiveActionForGridQueryBuilder(aPromoteActionId);
	}

	@Override
	public BCcExternalBankActionEO insertExternalBankAction(BCcExternalBankActionEO aExternalBankActionEO) {
		BCcExternalBankActionEO externalBankActionEO = insertData(aExternalBankActionEO, true);
		externalBankActionEO.getPromoteAction().getExternalBankActionCollection().add(externalBankActionEO);

		return externalBankActionEO;
	}

	@Override
	public void deleteExternalBankAction(BCcExternalBankActionEO aExternalBankActionEO) {
		aExternalBankActionEO.getPromoteAction().getExternalBankActionCollection().remove(aExternalBankActionEO);
		deleteData(aExternalBankActionEO);
	}

	@Override
	public List<BCiExternalBankActionItemOTO> getExternalBankActionItemList(
			BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalBankActionForGridQueryBuilder queryBuilder = createExternalBankActionForGridQueryBuilder(aPromoteActionId);
		HibernateQuery<BCiExternalBankActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiExternalBankActionItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getExternalBankActionItemCount(
			BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalBankActionForGridQueryBuilder queryBuilder = createExternalBankActionForGridQueryBuilder(aPromoteActionId);
		HibernateQuery<BCiExternalBankActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);

		return count;
	}

	@Override
	public BCiExternalBankActionItemOTO getExternalBankActionSummaryItem(
			BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalBankActionForGridQueryBuilder queryBuilder = createExternalBankActionForGridQueryBuilder(aPromoteActionId);
		HibernateQuery<BCiExternalBankActionItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		BCcgExternalBankActionForGridEOMetadata metadata = queryBuilder.getMetadata();
		ResultTransformer<Map<BCcDataId, Group>> groupingTransformer = GroupBy.groupBy(metadata.promoteActionId)
				.as(GroupBy.sum(metadata.carCount), GroupBy.sum(metadata.amount));

		Map<BCcDataId, Group> queryResult = findTransformedByQuery(query, groupingTransformer);
		Group summaryGroup = queryResult.get(aPromoteActionId);

		Integer carCount = summaryGroup == null ? 0 : summaryGroup.getOne(metadata.carCount);
		BigDecimal amount = summaryGroup == null ? BigDecimal.ZERO : summaryGroup.getOne(metadata.amount);

		BCigdExternalBankActionItemOTO externalBankActionSummaryItemOTO = new BCcgdExternalBankActionItemOTO();
		externalBankActionSummaryItemOTO.setExternalBankActionId(null);
		externalBankActionSummaryItemOTO.setActionName(null);
		externalBankActionSummaryItemOTO.setValidSince(null);
		externalBankActionSummaryItemOTO.setValidUntil(null);
		externalBankActionSummaryItemOTO.setResponsibleUserRoleName(null);
		externalBankActionSummaryItemOTO.setInvoiceRecipientUserRoleName(null);
		externalBankActionSummaryItemOTO.setInvoiceIssuerName(null);
		externalBankActionSummaryItemOTO.setCreatedByUserName(null);
		externalBankActionSummaryItemOTO.setCreatedAt(null);
		externalBankActionSummaryItemOTO.setCarCount(carCount);
		externalBankActionSummaryItemOTO.setAmount(amount);

		return externalBankActionSummaryItemOTO;
	}

	private BCcExternalBankActionForGridQueryBuilder createExternalBankActionForGridQueryBuilder(BCcDataId aPromoteActionId) {
		return new BCcExternalBankActionForGridQueryBuilder(aPromoteActionId);
	}

	@Override
	public BCcExternalNadinActionDefinitionEO getExternalNadinActionDefinition(
			BCcDataId aExternalNadinActionDefinitionId, LockMode aLockMode) {

		BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO = resolveData(
				BCcExternalNadinActionDefinitionEO.class,
				aExternalNadinActionDefinitionId,
				aLockMode);
		return externalNadinActionDefinitionEO;
	}

	@Override
	public BCcExternalNadinActionDefinitionEO findExternalNadinActionDefinition(Integer aYear, String aNadinActionCode) {

		BCcgExternalNadinActionDefinitionEOMetadata metadata = BCcgExternalNadinActionDefinitionEOMetadata.externalNadinActionDefinition;
		HibernateQuery<BCcExternalNadinActionDefinitionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.year.eq(aYear));
		query.where(metadata.nadinActionCode.eq(aNadinActionCode));

		BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO = findUniqueByQuery(query, false);
		return externalNadinActionDefinitionEO;
	}

	@Override
	public BCcExternalNadinActionDefinitionEO insertExternalNadinActionDefinition(BCcExternalNadinActionDefinitionEO aExternalNadinActionDefinitionEO) {
		BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO = insertData(aExternalNadinActionDefinitionEO, true);
		return externalNadinActionDefinitionEO;
	}

	@Override
	public List<BCcExternalNadinActionDefinitionEO> getExternalNadinActionDefinitionList(Integer aStartYear, Integer aEndYear) {

		BCcgExternalNadinActionDefinitionEOMetadata metadata = BCcgExternalNadinActionDefinitionEOMetadata.externalNadinActionDefinition;
		HibernateQuery<BCcExternalNadinActionDefinitionEO> query = createDetachedQueryFrom(metadata);

		if (aStartYear != null) {
			query.where(metadata.year.goe(aStartYear));
		}

		if (aEndYear != null) {
			query.where(metadata.year.loe(aEndYear));
		}

		List<BCcExternalNadinActionDefinitionEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcExternalVkfIncentiveActionEO> getExternalVkfIncentiveActionList(BCcDataId aPromoteActionId) {
		BCcgExternalVkfIncentiveActionEOMetadata metadata = BCcgExternalVkfIncentiveActionEOMetadata.externalVkfIncentiveAction;
		HibernateQuery<BCcExternalVkfIncentiveActionEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionId != null) {
			query.where(metadata.promoteAction.promoteActionId.eq(aPromoteActionId));
		}

		List<BCcExternalVkfIncentiveActionEO> result = findAll(query);
		return result;
	}

	@Override
	public Map<BCnExternalApplicationState, Long> getExternalVkfIncentiveApplicationCountMap(
			Long aExternalVkfIncentiveActionIdent) {

		BCcgExternalVkfApplicationEOMetadata metadata = BCcgExternalVkfApplicationEOMetadata.externalVkfApplication;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aExternalVkfIncentiveActionIdent != null) {
			query.where(metadata.externalVkfIncentiveAction.vkfIncentiveActionIdent.eq(aExternalVkfIncentiveActionIdent));
		}

		query.groupBy(metadata.applicationState);
		Map<BCnExternalApplicationState, Long> result = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.applicationState).as(metadata.vkfApplicationIdent.count()));
		return result;
	}

	@Override
	public Map<BCnExternalApplicationState, BigDecimal> getExternalVkfIncentiveApplicationAmountSumMap(
			Long aExternalVkfIncentiveActionIdent) {

		BCcgExternalVkfApplicationEOMetadata metadata = BCcgExternalVkfApplicationEOMetadata.externalVkfApplication;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aExternalVkfIncentiveActionIdent != null) {
			query.where(metadata.externalVkfIncentiveAction.vkfIncentiveActionIdent.eq(aExternalVkfIncentiveActionIdent));
		}

		query.groupBy(metadata.applicationState);
		Map<BCnExternalApplicationState, BigDecimal> result = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.applicationState).as(metadata.amount.sum()));
		return result;
	}

	@Override
	public List<BCcExternalVkfBankActionGroupEO> getExternalVkfBankActionGroupList(BCcDataId aPromoteActionId) {

		BCcgExternalVkfBankActionGroupEOMetadata metadata = BCcgExternalVkfBankActionGroupEOMetadata.externalVkfBankActionGroup;
		HibernateQuery<BCcExternalVkfBankActionGroupEO> query = createDetachedQueryFrom(metadata);

		if (aPromoteActionId != null) {
			query.where(metadata.promoteAction.promoteActionId.eq(aPromoteActionId));
		}

		List<BCcExternalVkfBankActionGroupEO> result = findAll(query);
		return result;
	}

	@Override
	public Map<Long, BCiExternalVkfBankActionStatistics> getExternalVkfBankActionStatisticsMap(BCcDataId aPromoteActionId) {

		BCcgExternalVkfBankSubventionEOMetadata metadata = BCcgExternalVkfBankSubventionEOMetadata.externalVkfBankSubvention;
		HibernateQuery<BCiExternalVkfBankActionStatistics> query = createDetachedQueryFrom(metadata);

		query.select(metadata.externalVkfBankActionGroup.vkfBankActionGroupIdent, metadata.amount.sum());

		if (aPromoteActionId != null) {
			query.where(metadata.externalVkfBankActionGroup.promoteAction.promoteActionId.eq(aPromoteActionId));
		}

		query.groupBy(metadata.externalVkfBankActionGroup.vkfBankActionGroupIdent);

		Map<Long, BCiExternalVkfBankActionStatistics> result = findTransformedByQuery(
				query,
				(GroupBy.groupBy(metadata.externalVkfBankActionGroup.vkfBankActionGroupIdent)
						.as(Projections.constructor(
								BCcExternalVkfBankActionStatistics.class,
								metadata.externalVkfBankActionGroup.vkfBankActionGroupIdent,
								metadata.vkfBankSubventionIdent.count(),
								metadata.amount.sum()))));
		return result;

	}

}
