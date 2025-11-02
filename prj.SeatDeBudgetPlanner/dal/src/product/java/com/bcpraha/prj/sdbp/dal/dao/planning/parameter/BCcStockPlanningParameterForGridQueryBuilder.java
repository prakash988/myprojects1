package com.bcpraha.prj.sdbp.dal.dao.planning.parameter;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCcgdStockPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiStockPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgEffectiveCustomerCategoryStructureEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgStockPlanningParameterCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgStockPlanningParameterCustomerCategoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgStockPlanningParameterForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcStockPlanningParameterForGridQueryBuilder}
 * </p>
 * <p>
 * Description: stock planning parameter fro grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/19/2021 10:56 AM
 */
public class BCcStockPlanningParameterForGridQueryBuilder extends BCcQueryBuilder<BCiStockPlanningParameterItemOTO> {

	private BCcgStockPlanningParameterForGridEOMetadata metadata;

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("sppfg", aQueryBuilderAlias);
		metadata = new BCcgStockPlanningParameterForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiStockPlanningParameterItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiStockPlanningParameterItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiStockPlanningParameterItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.stockPlanningParameterId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiStockPlanningParameterItemOTO> getResultTypeClass() {
		return BCcgdStockPlanningParameterItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(15);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.STOCK_PLANNING_PARAMETER_ID,
				metadata.stockPlanningParameterId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.STOCK_PLANNING_PARAMETER_CODE,
				metadata.stockPlanningParameterCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CAR_MODEL_CODES,
				metadata.carModelCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CUSTOMER_CATEGORY_CODES,
				metadata.customerCategoryCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.STOCK_IN_DAYS,
				metadata.stockInDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.ACTIVE,
				metadata.active);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.IN_EFFECT,
				metadata.isInEffect);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.stockPlanningParameterId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiStockPlanningParameterItemOTO> aQuery) {
		aQuery.orderBy(metadata.stockPlanningParameterId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();
		filterFieldBuilderMap.put(metadata.carModelCodes, new BCcCarModelCodesFieldBuilder(metadata.stockPlanningParameterId));
		filterFieldBuilderMap.put(metadata.customerCategoryCodes, new BCcCustomerCategoryCodesFieldBuilder(metadata.stockPlanningParameterId));

		return filterFieldBuilderMap;
	}

	private static final class BCcCarModelCodesFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<String>, String> {

		private final BCcgDataIdMetadata stockPlanningParameterIdMetadata;

		/**
		 * @param aStockPlanningParameterIdMetadata stock planning parameter id metadata
		 */
		private BCcCarModelCodesFieldBuilder(BCcgDataIdMetadata aStockPlanningParameterIdMetadata) {
			stockPlanningParameterIdMetadata = aStockPlanningParameterIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<String> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			if (!BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
			}

			String value = aRightValue.getValue();
			if (value == null) {
				return null;
			}

			BCcgStockPlanningParameterCarModelEOMetadata stockPlanningParameterCarModelMetadata = BCcgStockPlanningParameterCarModelEOMetadata.stockPlanningParameterCarModel;

			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(stockPlanningParameterCarModelMetadata);
			subQuery.select(stockPlanningParameterCarModelMetadata.stockPlanningParameterCarModelId);

			BCsCommonUtils.decodeCarModelCode(
					value,
					(carBrand) -> subQuery.where(stockPlanningParameterCarModelMetadata.carModel.carBrand.eq(carBrand)),
					(carModelCode) -> subQuery.where(stockPlanningParameterCarModelMetadata.carModel.carModelCode.eq(carModelCode)));

			subQuery.where(stockPlanningParameterCarModelMetadata.stockPlanningParameter.stockPlanningParameterId.eq(
					stockPlanningParameterIdMetadata));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}

	}

	private static final class BCcCustomerCategoryCodesFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<String>, String> {

		private final BCcgDataIdMetadata stockPlanningParameterIdMetadata;

		/**
		 * @param aStockPlanningParameterIdMetadata stock planning parameter id metadata
		 */
		private BCcCustomerCategoryCodesFieldBuilder(BCcgDataIdMetadata aStockPlanningParameterIdMetadata) {
			stockPlanningParameterIdMetadata = aStockPlanningParameterIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<String> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			if (!BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
			}

			String value = aRightValue.getValue();
			if (value == null) {
				return null;
			}

			BCcgStockPlanningParameterCustomerCategoryEOMetadata stockPlanningParameterCustomerCategoryMetadata = BCcgStockPlanningParameterCustomerCategoryEOMetadata.stockPlanningParameterCustomerCategory;
			BCcgEffectiveCustomerCategoryStructureEOMetadata effectiveCustomerCategoryStructureMetadata = BCcgEffectiveCustomerCategoryStructureEOMetadata.effectiveCustomerCategoryStructure;

			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQuery();
			subQuery.from(stockPlanningParameterCustomerCategoryMetadata, effectiveCustomerCategoryStructureMetadata);

			subQuery.where(effectiveCustomerCategoryStructureMetadata.customerCategoryName.eq(value));
			subQuery.where(effectiveCustomerCategoryStructureMetadata.customerCategoryId.eq(stockPlanningParameterCustomerCategoryMetadata.customerCategory.customerCategoryId));

			subQuery.where(stockPlanningParameterCustomerCategoryMetadata.stockPlanningParameter.stockPlanningParameterId.eq(stockPlanningParameterIdMetadata));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}
	}
}
