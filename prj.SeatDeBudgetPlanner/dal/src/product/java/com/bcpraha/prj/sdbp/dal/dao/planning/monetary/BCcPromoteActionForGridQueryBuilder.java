package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCcgdPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonSelectionFilterFieldBuilder;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionForGridEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionSelectionTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPromoteActionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Promote action for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 26.07.2019 13:22
 */
public class BCcPromoteActionForGridQueryBuilder extends BCcQueryBuilder<BCiPromoteActionItemOTO> {

	private final BCcDataId[] promoteActionTypeIds;
	private final BCnPromoteActionCarBrand promoteActionCarBrand;
	private final Date validSinceStartDate;
	private final Date validSinceEndDate;
	private final Date validUntilStartDate;
	private final Date validUntilEndDate;
	private BCcgPromoteActionForGridEOMetadata metadata;
	private final BooleanExpression isSelectedMetadata;

	/**
	 * @param aPromoteActionTypeIds promote action types
	 * @param aPromoteActionCarBrand promote action car brand
	 * @param aValidSinceStartDate valid since start date
	 * @param aValidSinceEndDate valid since end date
	 * @param aValidUntilStartDate valid until start date
	 * @param aValidUntilEndDate valid until end date
	 */
	public BCcPromoteActionForGridQueryBuilder(
			BCcDataId[] aPromoteActionTypeIds,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			Date aValidSinceStartDate,
			Date aValidSinceEndDate,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate) {
		promoteActionTypeIds = aPromoteActionTypeIds;
		isSelectedMetadata = Expressions.asBoolean(false);
		validSinceStartDate = aValidSinceStartDate;
		validSinceEndDate = aValidSinceEndDate;
		validUntilStartDate = aValidUntilStartDate;
		validUntilEndDate = aValidUntilEndDate;
		promoteActionCarBrand = aPromoteActionCarBrand;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("pafg", aQueryBuilderAlias);
		metadata = new BCcgPromoteActionForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiPromoteActionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiPromoteActionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (promoteActionTypeIds != null) {
			query.where(metadata.promoteActionTypeId.in(promoteActionTypeIds, false));
		}

		if (promoteActionCarBrand != null) {
			query.where(metadata.promoteActionCarBrand.eq(promoteActionCarBrand));
		}

		if (validSinceStartDate != null || validSinceEndDate != null) {
			query.where(metadata.validSince.between(validSinceStartDate, validSinceEndDate));
		}

		if (validUntilStartDate != null || validUntilEndDate != null) {
			query.where(metadata.validUntil.between(validUntilStartDate, validUntilEndDate));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiPromoteActionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.promoteActionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiPromoteActionItemOTO> getResultTypeClass() {
		return BCcgdPromoteActionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(25);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_ID,
				metadata.promoteActionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CURRENT_PROMOTE_ACTION_VERSION_ID,
				metadata.currentPromoteActionVersionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.IS_SELECTED,
				isSelectedMetadata);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_CODE,
				metadata.promoteActionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_NAME,
				metadata.promoteActionName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.YEAR,
				metadata.year);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_TYPE_ID,
				metadata.promoteActionTypeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_TYPE_GROUP_NAME,
				metadata.promoteActionTypeGroupName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_TYPE_NAME,
				metadata.promoteActionTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.DATA_SOURCE_TYPE,
				metadata.dataSourceType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.SALES_TYPE,
				metadata.salesType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.VERSION_NUMBER,
				metadata.versionNumber);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
				metadata.promoteActionVersionState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PUBLISHED_VERSION_NUMBER,
				metadata.publishedVersionNumber);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PUBLISHED_AT,
				metadata.publishedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_NAME,
				metadata.customerCategoryStructureName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CAR_MODEL_CODES,
				metadata.carModelCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CUSTOMER_CATEGORY_CODES,
				metadata.customerCategoryCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.EXTERNAL_ACTION_NAMES,
				metadata.externalActionNames);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PLANNED_AMOUNT,
				metadata.plannedAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.ACTUAL_AMOUNT,
				metadata.actualAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PLANNED_BUDGET,
				metadata.plannedBudget);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.ACTUAL_BUDGET,
				metadata.actualBudget);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_PLANNED_CAR_COUNT,
				metadata.forecastWithPrognosisPlannedCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_ACTUAL_CAR_COUNT,
				metadata.forecastWithPrognosisActualCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_CAR_EXPLOITATION,
				metadata.forecastWithPrognosisCarExploitation);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_DELTA_ACTUAL_CAR_COUNT,
				metadata.forecastWithPrognosisDeltaActualCarCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_CAR_TRAFFIC_LIGHT,
				metadata.forecastWithPrognosisCarTrafficLight);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_PLANNED_BUDGET,
				metadata.forecastWithPrognosisPlannedBudget);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_ACTUAL_AMOUNT,
				metadata.forecastWithPrognosisActualAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_AMOUNT_EXPLOITATION,
				metadata.forecastWithPrognosisAmountExploitation);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_DELTA_ACTUAL_AMOUNT,
				metadata.forecastWithPrognosisDeltaActualAmount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_AMOUNT_TRAFFIC_LIGHT,
				metadata.forecastWithPrognosisAmountTrafficLight);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.promoteActionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiPromoteActionItemOTO> aQuery) {
		aQuery.orderBy(metadata.promoteActionId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>(3);

		filterFieldBuilderMap.put(
				metadata.customerCategoryCodes,
				new BCcPromoteActionCustomerCategoryCodesFieldBuilder(metadata.currentPromoteActionVersionId));
		filterFieldBuilderMap.put(
				metadata.carModelCodes,
				new BCcPromoteActionCarModelCodesFieldBuilder(metadata.currentPromoteActionVersionId));
		filterFieldBuilderMap.put(
				isSelectedMetadata,
				new BCcPromoteActionSelectionFieldBuilder(metadata.promoteActionId, aTransactionId));

		return filterFieldBuilderMap;
	}

	/**
	 * @return metadata
	 */
	public BCcgPromoteActionForGridEOMetadata getMetadata() {
		return metadata;
	}

	private static final class BCcPromoteActionSelectionFieldBuilder extends BCcCommonSelectionFilterFieldBuilder<BCcDataId> {

		private final BCcgDataIdMetadata promoteActionIdMetadata;

		/**
		 * @param aPromoteActionIdMetadata promote action metadata
		 * @param aTransactionId the identifier of the transaction
		 */
		private BCcPromoteActionSelectionFieldBuilder(
				BCcgDataIdMetadata aPromoteActionIdMetadata,
				BCcDataId aTransactionId) {
			super(aTransactionId);
			promoteActionIdMetadata = aPromoteActionIdMetadata;
		}

		@Override
		protected HibernateQuery<BCcDataId> createTransactionQuery(BCcDataId aTransactionId) {
			BCcgPromoteActionSelectionTransactionEOMetadata promoteActionSelectionTransactionMetadata =
					BCcgPromoteActionSelectionTransactionEOMetadata.promoteActionSelectionTransaction;
			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(promoteActionSelectionTransactionMetadata);

			subQuery.select(promoteActionSelectionTransactionMetadata.promoteActionSelectionTransactionId);

			subQuery.where(promoteActionSelectionTransactionMetadata.transaction.transactionId.eq(aTransactionId));
			subQuery.where(promoteActionSelectionTransactionMetadata.promoteAction.promoteActionId.eq(promoteActionIdMetadata));

			return subQuery;
		}

	}
}
