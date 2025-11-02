package com.bcpraha.prj.sdbp.dal.dao.budget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.budget.analysis.BCiBudgetAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.budget.baseline.BCiBaselineBudgetItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcgBudgetAnalysisEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcgBudgetAnalysisPromoteActionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcgBudgetAnalysisPromoteActionTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcgBaselineBudgetCustomerCategoryContextEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcgBaselineBudgetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcBudgetDAO}
 * </p>
 * <p>
 * Description: Budget DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2021 18:26
 */
@Repository
public class BCcBudgetDAO extends BCcCommonDAO implements BCiBudgetDAO {

	@Override
	public BCcBaselineBudgetEO getBaselineBudget(BCcDataId aBaselineBudgetId, LockMode aLockMode) {
		BCcBaselineBudgetEO baselineBudgetEO = resolveData(BCcBaselineBudgetEO.class, aBaselineBudgetId, aLockMode);
		return baselineBudgetEO;
	}

	@Override
	public List<BCcBaselineBudgetEO> getBaselineBudgetList(
			BCcDataId aPlanningYearId,
			BCnCarBrand aCarBrand,
			Integer aVersionNumber,
			String aBaselineBudgetName) {

		BCcgBaselineBudgetEOMetadata metadata = BCcgBaselineBudgetEOMetadata.baselineBudget;
		HibernateQuery<BCcBaselineBudgetEO> query = createDetachedQueryFrom(metadata);

		if (aPlanningYearId != null) {
			query.where(metadata.planningYear.planningYearId.eq(aPlanningYearId));
		}
		if (aCarBrand != null) {
			query.where(metadata.carBrand.eq(aCarBrand));
		}
		if (aVersionNumber != null) {
			query.where(metadata.versionNumber.eq(aVersionNumber));
		}
		if (aBaselineBudgetName != null) {
			query.where(metadata.baselineBudgetName.eq(aBaselineBudgetName));
		}

		List<BCcBaselineBudgetEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcBaselineBudgetEO findLatestBaselineBudget(BCcDataId aPlanningYearId, BCnCarBrand aCarBrand, String aBaselineBudgetName) {
		BCcgBaselineBudgetEOMetadata metadata = BCcgBaselineBudgetEOMetadata.baselineBudget;

		HibernateQuery<BCcBaselineBudgetEO> query = createDetachedQueryFrom(metadata);

		query
				.where(
						metadata.planningYear.planningYearId.eq(aPlanningYearId),
						metadata.carBrand.eq(aCarBrand),
						metadata.baselineBudgetName.eq(aBaselineBudgetName))
				.orderBy(metadata.versionNumber.desc())
				.limit(1);

		return findUniqueByQuery(query, false);
	}

	@Override
	public BCcBaselineBudgetEO insertBaselineBudget(BCcBaselineBudgetEO aBaselineBudgetEO) {
		BCcBaselineBudgetEO baselineBudgetEO = insertData(aBaselineBudgetEO, true);
		return baselineBudgetEO;
	}

	@Override
	public void deleteBaselineBudget(BCcBaselineBudgetEO aBaselineBudgetEO) {
		deleteData(aBaselineBudgetEO);
	}

	@Override
	public boolean resolveIsBaselineBudgetReferenced(BCcDataId aBaselineBudgetId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgPromoteActionEOMetadata.promoteAction,
						BCcgBudgetAnalysisEOMetadata.budgetAnalysis,
						BCcgBudgetAnalysisEOMetadata.budgetAnalysis)),
				new ArrayList<>(Arrays.asList(
						BCcgPromoteActionEOMetadata.promoteAction.baselineBudget.baselineBudgetId,
						BCcgBudgetAnalysisEOMetadata.budgetAnalysis.sourceBaselineBudget.baselineBudgetId,
						BCcgBudgetAnalysisEOMetadata.budgetAnalysis.targetBaselineBudget.baselineBudgetId)),
				aBaselineBudgetId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public Integer getBaselineBudgetCount() {
		BCcgBaselineBudgetEOMetadata metadata = BCcgBaselineBudgetEOMetadata.baselineBudget;
		HibernateQuery<BCcBaselineBudgetEO> query = createDetachedQueryFrom(metadata);

		Long count = getCount(query);

		return count == null ? null : count.intValue();
	}

	@Override
	public List<BCiBaselineBudgetItemOTO> getBaselineBudgetItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcBaselineBudgetForGridQueryBuilder queryBuilder = createBaselineBudgetForGridQueryBuilder();
		HibernateQuery<BCiBaselineBudgetItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiBaselineBudgetItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getBaselineBudgetItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcBaselineBudgetForGridQueryBuilder queryBuilder = createBaselineBudgetForGridQueryBuilder();
		HibernateQuery<BCiBaselineBudgetItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	private BCcBaselineBudgetForGridQueryBuilder createBaselineBudgetForGridQueryBuilder() {
		return new BCcBaselineBudgetForGridQueryBuilder();
	}

	@Override
	public BCcBaselineBudgetItemEO insertBaselineBudgetItem(BCcBaselineBudgetItemEO aBaselineBudgetItemEO) {
		BCcBaselineBudgetItemEO baselineBudgetItemEO = insertData(aBaselineBudgetItemEO, true);
		baselineBudgetItemEO.getBaselineBudget().getBaselineBudgetItemCollection().add(baselineBudgetItemEO);
		return baselineBudgetItemEO;
	}

	@Override
	public void deleteBaselineBudgetItem(BCcBaselineBudgetItemEO aBaselineBudgetItemEO) {
		aBaselineBudgetItemEO.getBaselineBudget().getBaselineBudgetItemCollection().remove(aBaselineBudgetItemEO);
		deleteData(aBaselineBudgetItemEO);
	}

	@Override
	public BCcBaselineBudgetCustomerCategoryContextEO findDefaultBaselineBudgetCustomerCategoryContext(
			BCcDataId aPlanningYearId, BCcDataId aCustomerCategoryStructureId) {

		BCcgBaselineBudgetCustomerCategoryContextEOMetadata metadata = BCcgBaselineBudgetCustomerCategoryContextEOMetadata.baselineBudgetCustomerCategoryContext;

		HibernateQuery<BCcBaselineBudgetCustomerCategoryContextEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.planningYear.planningYearId.eq(aPlanningYearId));
		query.where(metadata.customerCategoryStructure.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		query.where(metadata.isDefault.eq(true));

		BCcBaselineBudgetCustomerCategoryContextEO baselineBudgetCustomerCategoryContextEO = findUniqueByQuery(query, false);
		return baselineBudgetCustomerCategoryContextEO;
	}

	@Override
	public BCcBaselineBudgetCustomerCategoryContextEO insertBaselineBudgetCustomerCategoryContext(BCcBaselineBudgetCustomerCategoryContextEO aBaselineBudgetCustomerCategoryContextEO) {
		return insertData(aBaselineBudgetCustomerCategoryContextEO, true);
	}

	@Override
	public List<BCcBaselineBudgetCustomerCategoryContextEO> getBaselineBudgetCustomerCategoryContextList(
			BCcDataId aPlanningYearId,
			BCcDataId aCustomerCategoryStructureId) {

		BCcgBaselineBudgetCustomerCategoryContextEOMetadata metadata = BCcgBaselineBudgetCustomerCategoryContextEOMetadata.baselineBudgetCustomerCategoryContext;

		HibernateQuery<BCcBaselineBudgetCustomerCategoryContextEO> query = createDetachedQueryFrom(metadata);

		if (aPlanningYearId != null) {
			query.where(metadata.planningYear.planningYearId.eq(aPlanningYearId));
		}

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructure.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		}

		query.orderBy(metadata.sortOrder.asc());

		return findAll(query);
	}

	@Override
	public BCcBudgetAnalysisEO getBudgetAnalysis(BCcDataId aBudgetAnalysisId, LockMode aLockMode) {
		BCcBudgetAnalysisEO budgetAnalysisEO = resolveData(BCcBudgetAnalysisEO.class, aBudgetAnalysisId, aLockMode);
		return budgetAnalysisEO;
	}

	@Override
	public BCcBudgetAnalysisEO insertBudgetAnalysis(BCcBudgetAnalysisEO aBudgetAnalysisEO) {
		BCcBudgetAnalysisEO budgetAnalysisEO = insertData(aBudgetAnalysisEO, true);
		return budgetAnalysisEO;
	}

	@Override
	public void deleteBudgetAnalysis(BCcBudgetAnalysisEO aBudgetAnalysisEO) {
		deleteData(aBudgetAnalysisEO);
	}

	@Override
	public Integer getBudgetAnalysisCount(BCcDataId aCreatedByUserId, BCnBudgetAnalysisVisibilityType aBudgetAnalysisVisibilityType) {
		BCcgBudgetAnalysisEOMetadata metadata = BCcgBudgetAnalysisEOMetadata.budgetAnalysis;
		HibernateQuery<BCcBudgetAnalysisEO> query = createDetachedQueryFrom(metadata);

		if (aCreatedByUserId != null) {
			query.where(metadata.createdBy.userId.eq(aCreatedByUserId));
		}

		if (aBudgetAnalysisVisibilityType != null) {
			query.where(metadata.visibilityType.eq(aBudgetAnalysisVisibilityType));
		}

		Long count = getCount(query);

		return count == null ? null : count.intValue();
	}

	@Override
	public List<BCiBudgetAnalysisItemOTO> getBudgetAnalysisItemList(
			BCcDataId aPrivateBudgetAnalysisUserId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcBudgetAnalysisForGridQueryBuilder queryBuilder = createBudgetAnalysisForGridQueryBuilder(aPrivateBudgetAnalysisUserId);
		HibernateQuery<BCiBudgetAnalysisItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiBudgetAnalysisItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getBudgetAnalysisItemCount(
			BCcDataId aPrivateBudgetAnalysisUserId,
			BCiDataFilterITO<?> aDataFilter) {
		BCcBudgetAnalysisForGridQueryBuilder queryBuilder = createBudgetAnalysisForGridQueryBuilder(aPrivateBudgetAnalysisUserId);
		HibernateQuery<BCiBudgetAnalysisItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	private BCcBudgetAnalysisForGridQueryBuilder createBudgetAnalysisForGridQueryBuilder(BCcDataId aPrivateBudgetAnalysisUserId) {
		return new BCcBudgetAnalysisForGridQueryBuilder(aPrivateBudgetAnalysisUserId);
	}

	/* Budget analysis car model */

	@Override
	public BCcBudgetAnalysisCarModelEO insertBudgetAnalysisCarModel(
			BCcBudgetAnalysisCarModelEO aBudgetAnalysisCarModelEO) {

		BCcBudgetAnalysisCarModelEO budgetAnalysisCarModelEO = insertData(
				aBudgetAnalysisCarModelEO,
				true);
		budgetAnalysisCarModelEO.getBudgetAnalysis().getBudgetAnalysisCarModelCollection().add(budgetAnalysisCarModelEO);

		return budgetAnalysisCarModelEO;
	}

	@Override
	public void deleteBudgetAnalysisCarModel(BCcBudgetAnalysisCarModelEO aBudgetAnalysisCarModelEO) {

		aBudgetAnalysisCarModelEO.getBudgetAnalysis().getBudgetAnalysisCarModelCollection().remove(
				aBudgetAnalysisCarModelEO);
		deleteData(aBudgetAnalysisCarModelEO);
	}

	/* Budget analysis customer category */

	@Override
	public BCcBudgetAnalysisCustomerCategoryEO insertBudgetAnalysisCustomerCategory(
			BCcBudgetAnalysisCustomerCategoryEO aBudgetAnalysisCustomerCategoryEO) {

		BCcBudgetAnalysisCustomerCategoryEO budgetAnalysisCustomerCategoryEO = insertData(
				aBudgetAnalysisCustomerCategoryEO,
				true);
		budgetAnalysisCustomerCategoryEO.getBudgetAnalysis().getBudgetAnalysisCustomerCategoryCollection().add(budgetAnalysisCustomerCategoryEO);

		return budgetAnalysisCustomerCategoryEO;
	}

	@Override
	public void deleteBudgetAnalysisCustomerCategory(BCcBudgetAnalysisCustomerCategoryEO aBudgetAnalysisCustomerCategoryEO) {

		aBudgetAnalysisCustomerCategoryEO.getBudgetAnalysis().getBudgetAnalysisCustomerCategoryCollection().remove(
				aBudgetAnalysisCustomerCategoryEO);
		deleteData(aBudgetAnalysisCustomerCategoryEO);
	}

	/* Budget analysis promote action */

	@Override
	public BCcBudgetAnalysisPromoteActionEO insertBudgetAnalysisPromoteAction(BCcBudgetAnalysisPromoteActionEO aBudgetAnalysisPromoteActionEO) {
		BCcBudgetAnalysisPromoteActionEO budgetAnalysisPromoteActionEO = insertData(aBudgetAnalysisPromoteActionEO, true);
		budgetAnalysisPromoteActionEO.getBudgetAnalysis().getBudgetAnalysisPromoteActionCollection().add(budgetAnalysisPromoteActionEO);
		return budgetAnalysisPromoteActionEO;
	}

	@Override
	public void deleteBudgetAnalysisPromoteAction(BCcBudgetAnalysisPromoteActionEO aBudgetAnalysisPromoteActionEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(
						BCcgBudgetAnalysisPromoteActionTransactionEOMetadata.budgetAnalysisPromoteActionTransaction),
				Collections.singletonList(
						BCcgBudgetAnalysisPromoteActionTransactionEOMetadata.budgetAnalysisPromoteActionTransaction.budgetAnalysisPromoteAction.budgetAnalysisPromoteActionId),
				aBudgetAnalysisPromoteActionEO.getBudgetAnalysisPromoteActionId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		aBudgetAnalysisPromoteActionEO.getBudgetAnalysis().getBudgetAnalysisPromoteActionCollection().remove(aBudgetAnalysisPromoteActionEO);
		deleteData(aBudgetAnalysisPromoteActionEO);
	}

	/* Budget analysis promote action type budget group */

	@Override
	public BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO insertBudgetAnalysisPromoteActionTypeBudgetGroup(
			BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO aBudgetAnalysisPromoteActionTypeBudgetGroupEO) {
		BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO budgetAnalysisPromoteActionTypeBudgetGroupEO = insertData(
				aBudgetAnalysisPromoteActionTypeBudgetGroupEO,
				true);

		budgetAnalysisPromoteActionTypeBudgetGroupEO.getBudgetAnalysis().getBudgetAnalysisPromoteActionTypeBudgetGroupCollection().add(
				budgetAnalysisPromoteActionTypeBudgetGroupEO);
		return budgetAnalysisPromoteActionTypeBudgetGroupEO;
	}

	@Override
	public void deleteBudgetAnalysisPromoteActionTypeBudgetGroup(BCcBudgetAnalysisPromoteActionTypeBudgetGroupEO aBudgetAnalysisPromoteActionTypeBudgetGroupEO) {
		aBudgetAnalysisPromoteActionTypeBudgetGroupEO.getBudgetAnalysis().getBudgetAnalysisPromoteActionTypeBudgetGroupCollection().remove(
				aBudgetAnalysisPromoteActionTypeBudgetGroupEO);

		deleteData(aBudgetAnalysisPromoteActionTypeBudgetGroupEO);
	}

	/* Budget analysis promote action transaction */

	@Override
	public BCcBudgetAnalysisPromoteActionTransactionEO getBudgetAnalysisPromoteActionTransaction(
			BCcDataId aPromoteActionId,
			BCcDataId aTransactionId) {

		BCcgBudgetAnalysisPromoteActionTransactionEOMetadata metadata = BCcgBudgetAnalysisPromoteActionTransactionEOMetadata.budgetAnalysisPromoteActionTransaction;
		HibernateQuery<BCcBudgetAnalysisPromoteActionTransactionEO> query = createDetachedQueryFrom(metadata);

		BCcgPromoteActionEOMetadata promoteActionMetadata = BCcgPromoteActionEOMetadata.promoteAction;
		BCcgBudgetAnalysisPromoteActionEOMetadata budgetAnalysisPromoteActionMetadata = BCcgBudgetAnalysisPromoteActionEOMetadata.budgetAnalysisPromoteAction;

		query.leftJoin(metadata.promoteAction, promoteActionMetadata);
		query.leftJoin(metadata.budgetAnalysisPromoteAction, budgetAnalysisPromoteActionMetadata);

		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		query.where(budgetAnalysisPromoteActionMetadata.promoteAction.promoteActionId.eq(aPromoteActionId).or(promoteActionMetadata.promoteActionId.eq(
				aPromoteActionId)));

		return findUniqueByQuery(query, true);
	}

	@Override
	public BCcBudgetAnalysisPromoteActionTransactionEO insertBudgetAnalysisPromoteActionTransaction(
			BCcBudgetAnalysisPromoteActionTransactionEO aBudgetAnalysisPromoteActionTransactionEO) {
		BCcBudgetAnalysisPromoteActionTransactionEO budgetAnalysisPromoteActionTransactionEO = insertData(
				aBudgetAnalysisPromoteActionTransactionEO,
				true);
		return budgetAnalysisPromoteActionTransactionEO;
	}

	@Override
	public void deleteBudgetAnalysisPromoteActionTransaction(BCcBudgetAnalysisPromoteActionTransactionEO aBudgetAnalysisPromoteActionTransactionEO) {
		deleteData(aBudgetAnalysisPromoteActionTransactionEO);
	}

	@Override
	public List<BCcBudgetAnalysisPromoteActionTransactionEO> getBudgetAnalysisPromoteActionTransactionList(BCcDataId aTransactionId) {

		BCcgBudgetAnalysisPromoteActionTransactionEOMetadata metadata = BCcgBudgetAnalysisPromoteActionTransactionEOMetadata.budgetAnalysisPromoteActionTransaction;
		HibernateQuery<BCcBudgetAnalysisPromoteActionTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		return findAll(query);
	}

}
