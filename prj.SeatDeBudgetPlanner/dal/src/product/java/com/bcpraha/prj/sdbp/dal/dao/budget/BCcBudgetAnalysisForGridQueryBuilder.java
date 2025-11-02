package com.bcpraha.prj.sdbp.dal.dao.budget;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.to.budget.analysis.BCcgdBudgetAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.budget.analysis.BCiBudgetAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcgBudgetAnalysisForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Budget analysis for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.03.2021 11:27
 */
public class BCcBudgetAnalysisForGridQueryBuilder extends BCcQueryBuilder<BCiBudgetAnalysisItemOTO> {

	private final BCcDataId privateBudgetAnalysisUserId;
	private BCcgBudgetAnalysisForGridEOMetadata metadata;

	/**
	 * @param aPrivateBudgetAnalysisUserId user id
	 */
	public BCcBudgetAnalysisForGridQueryBuilder(BCcDataId aPrivateBudgetAnalysisUserId) {
		privateBudgetAnalysisUserId = aPrivateBudgetAnalysisUserId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("bafg", aQueryBuilderAlias);
		metadata = new BCcgBudgetAnalysisForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiBudgetAnalysisItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiBudgetAnalysisItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (privateBudgetAnalysisUserId != null) {
			query.where(metadata.visibilityType.ne(BCnBudgetAnalysisVisibilityType.PRIVATE)
					.or(metadata.createdByUserId.eq(privateBudgetAnalysisUserId)));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiBudgetAnalysisItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.budgetAnalysisId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiBudgetAnalysisItemOTO> getResultTypeClass() {
		return BCcgdBudgetAnalysisItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(0);

		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.BUDGET_ANALYSIS_ID,
				metadata.budgetAnalysisId);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.YEAR,
				metadata.year);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.CAR_BRAND,
				metadata.carBrand);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.BUDGET_ANALYSIS_TYPE,
				metadata.budgetAnalysisType);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.BUDGET_ANALYSIS_NAME,
				metadata.budgetAnalysisName);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.VISIBILITY_TYPE,
				metadata.visibilityType);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.budgetAnalysisId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiBudgetAnalysisItemOTO> aQuery) {
		aQuery.orderBy(metadata.budgetAnalysisId.asc());
	}

}
