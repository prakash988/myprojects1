package com.bcpraha.prj.sdbp.dal.dao.budget;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.budget.baseline.BCcgdBaselineBudgetItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.budget.baseline.BCiBaselineBudgetItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcgBaselineBudgetForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Baseline budget for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>B
 *
 * @author roman.kunovsky
 * @date 30.01.2021 21:22
 */
public class BCcBaselineBudgetForGridQueryBuilder extends BCcQueryBuilder<BCiBaselineBudgetItemOTO> {

	private BCcgBaselineBudgetForGridEOMetadata metadata;

	/**
	 *
	 */
	public BCcBaselineBudgetForGridQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("bffg", aQueryBuilderAlias);
		metadata = new BCcgBaselineBudgetForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiBaselineBudgetItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiBaselineBudgetItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiBaselineBudgetItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.baselineBudgetId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiBaselineBudgetItemOTO> getResultTypeClass() {
		return BCcgdBaselineBudgetItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(25);

		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.BASELINE_BUDGET_ID,
				metadata.baselineBudgetId);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.YEAR,
				metadata.year);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.CAR_BRAND,
				metadata.carBrand);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.BASELINE_BUDGET_NAME,
				metadata.baselineBudgetName);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.VERSION_NUMBER,
				metadata.versionNumber);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.DESCRIPTION,
				metadata.description);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.BUDGET_BASELINE_BASELINE_BUDGET_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.baselineBudgetId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiBaselineBudgetItemOTO> aQuery) {
		aQuery.orderBy(metadata.baselineBudgetId.asc());
	}

}
