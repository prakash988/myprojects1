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
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCcgdTransportPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiTransportPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgTransportPlanningParameterCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgTransportPlanningParameterForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcTransportPlanningParameterForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Transport planning parameter for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2021 9:56
 */
public class BCcTransportPlanningParameterForGridQueryBuilder extends BCcQueryBuilder<BCiTransportPlanningParameterItemOTO> {

	private BCcgTransportPlanningParameterForGridEOMetadata metadata;

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("tppfg", aQueryBuilderAlias);
		metadata = new BCcgTransportPlanningParameterForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiTransportPlanningParameterItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiTransportPlanningParameterItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiTransportPlanningParameterItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.transportPlanningParameterId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiTransportPlanningParameterItemOTO> getResultTypeClass() {
		return BCcgdTransportPlanningParameterItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(15);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSPORT_PLANNING_PARAMETER_ID,
				metadata.transportPlanningParameterId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSPORT_PLANNING_PARAMETER_CODE,
				metadata.transportPlanningParameterCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CAR_MODEL_CODES,
				metadata.carModelCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSSHIP_POINT_NAME,
				metadata.transshipPointName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.VALID_SINCE,
				metadata.validSince);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.VALID_UNTIL,
				metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSIT_IN_DAYS,
				metadata.transitInDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSSHIP_IN_DAYS,
				metadata.transshipInDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.TRANSIT_TO_DEALER_IN_DAYS,
				metadata.transitToDealerInDays);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.ACTIVE,
				metadata.active);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.IN_EFFECT,
				metadata.isInEffect);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CREATED_AT,
				metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.transportPlanningParameterId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiTransportPlanningParameterItemOTO> aQuery) {
		aQuery.orderBy(metadata.transportPlanningParameterId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();
		filterFieldBuilderMap.put(metadata.carModelCodes, new BCcCarModelCodesFieldBuilder(metadata.transportPlanningParameterId));

		return filterFieldBuilderMap;
	}

	private static final class BCcCarModelCodesFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<String>, String> {

		private final BCcgDataIdMetadata transportPlanningParameterIdMetadata;

		/**
		 * @param aTransportPlanningParameterIdMetadata promote action version id metadata
		 */
		BCcCarModelCodesFieldBuilder(BCcgDataIdMetadata aTransportPlanningParameterIdMetadata) {
			transportPlanningParameterIdMetadata = aTransportPlanningParameterIdMetadata;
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

			BCcgTransportPlanningParameterCarModelEOMetadata transportPlanningParameterCarModelMetadata = BCcgTransportPlanningParameterCarModelEOMetadata.transportPlanningParameterCarModel;

			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(transportPlanningParameterCarModelMetadata);
			subQuery.select(transportPlanningParameterCarModelMetadata.transportPlanningParameterCarModelId);

			BCsCommonUtils.decodeCarModelCode(
					value,
					(carBrand) -> subQuery.where(transportPlanningParameterCarModelMetadata.carModel.carBrand.eq(carBrand)),
					(carModelCode) -> subQuery.where(transportPlanningParameterCarModelMetadata.carModel.carModelCode.eq(carModelCode)));

			subQuery.where(transportPlanningParameterCarModelMetadata.transportPlanningParameter.transportPlanningParameterId.eq(
					transportPlanningParameterIdMetadata));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}

	}
}
