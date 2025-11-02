package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelVersionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelTransactionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelVersionForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol base condition car model version for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.04.2022 13:33
 */
public class BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder extends BCcQueryBuilder<BCiCarModelVersionItemOTO> {

	private BCcgProtocolBaseConditionCarModelVersionForGridEOMetadata protocolBaseConditionCarModelMetadata;
	private BCcgCarModelVersionForGridEOMetadata carModelMetadata;
	private BCcgProtocolBaseConditionCarModelTransactionForGridEOMetadata protocolBaseConditionCarModelTransactionForGridEOMetadata;

	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcDataId protocolBaseConditionCarModelTransactionId;
	private final BCcDataId carModelId;

	/**
	 * @param aProtocolBaseConditionCarModelId car model id
	 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
	 * @param aCarModelId car model id
	 */
	public BCcProtocolBaseConditionCarModelVersionForGridQueryBuilder(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			BCcDataId aCarModelId) {
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		protocolBaseConditionCarModelTransactionId = aProtocolBaseConditionCarModelTransactionId;
		carModelId = aCarModelId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		protocolBaseConditionCarModelMetadata = null;
		carModelMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiCarModelVersionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCarModelVersionItemOTO> query;
		if (carModelId != null) {
			if (protocolBaseConditionCarModelId != null) {
				throw new IllegalArgumentException("Car model id can be defined only if protocolBaseConditionCarModelId is null!");
			}
			carModelMetadata = BCcgCarModelVersionForGridEOMetadata.carModelVersionForGrid;
			query = BCsQueryDslFactory.createDetachedQueryFrom(carModelMetadata);
			query.where(carModelMetadata.carModelId.eq(carModelId));

			if (protocolBaseConditionCarModelTransactionId != null) {
				protocolBaseConditionCarModelTransactionForGridEOMetadata = BCcgProtocolBaseConditionCarModelTransactionForGridEOMetadata.protocolBaseConditionCarModelTransactionForGrid;
				query.leftJoin(protocolBaseConditionCarModelTransactionForGridEOMetadata).on(carModelMetadata.carModelId.eq(
						protocolBaseConditionCarModelTransactionForGridEOMetadata.carModelId).and(
						protocolBaseConditionCarModelTransactionForGridEOMetadata.protocolBaseConditionCarModelTransactionId.eq(
								protocolBaseConditionCarModelTransactionId)));
			}
		}
		else {
			if (protocolBaseConditionCarModelId == null) {
				throw new IllegalArgumentException("Protocol base condition car model id can not be null!");
			}

			protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelVersionForGridEOMetadata.protocolBaseConditionCarModelVersionForGrid;
			query = BCsQueryDslFactory.createDetachedQueryFrom(protocolBaseConditionCarModelMetadata);
			query.where(protocolBaseConditionCarModelMetadata.protocolBaseConditionCarModelId.eq(protocolBaseConditionCarModelId));

			if (protocolBaseConditionCarModelTransactionId != null) {
				protocolBaseConditionCarModelTransactionForGridEOMetadata = BCcgProtocolBaseConditionCarModelTransactionForGridEOMetadata.protocolBaseConditionCarModelTransactionForGrid;
				query.leftJoin(protocolBaseConditionCarModelTransactionForGridEOMetadata).on(protocolBaseConditionCarModelMetadata.protocolBaseConditionCarModelId.eq(
						protocolBaseConditionCarModelTransactionForGridEOMetadata.protocolBaseConditionCarModelId).and(
						protocolBaseConditionCarModelTransactionForGridEOMetadata.protocolBaseConditionCarModelTransactionId.eq(
								protocolBaseConditionCarModelTransactionId)));
			}
		}

		BooleanExpression isDefaultExpression = Expressions.asBoolean(createIsDefaultExpression());
		BooleanExpression isDeletedExpression = Expressions.asBoolean(createValueExpression(
				aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.isDeleted,
				aCarModelVersionMetadata -> aCarModelVersionMetadata.isDeleted));

		query.where(isDefaultExpression.eq(true).or(isDeletedExpression.eq(false)));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCarModelVersionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(protocolBaseConditionCarModelMetadata.carModelVersionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCarModelVersionItemOTO> getResultTypeClass() {
		return BCcgdCarModelVersionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		Expression<BCcDataId> carModelVersionIdExpression = createCarModelVersionIdExpression();
		Expression<Boolean> isDefaultExpression = createIsDefaultExpression();

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.DEFAULT_VERSION,
				isDefaultExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_ID,
				carModelVersionIdExpression);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_CODE, createValueExpression(
				aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carModelVersionCode,
				aCarModelVersionMetadata -> aCarModelVersionMetadata.carModelVersionCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_NAME,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carModelVersionName,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carModelVersionName));
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.STATE, createValueExpression(
				aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.state,
				aCarModelVersionMetadata -> aCarModelVersionMetadata.state));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.SIGNIFICANT,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.isSignificant,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.isSignificant));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_LINE_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carLineCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carLineCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_LINE_NAME,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carModelVersionName,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carModelVersionName));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_BODY_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carBodyCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carBodyCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_DESIGN_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carDesignCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carDesignCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_ENGINE_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carEngineCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carEngineCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_GEAR_BOX_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carGearBoxCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carGearBoxCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COUNTRY_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carCountryCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carCountryCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CUSTOMER_SEGMENT_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carCustomerSegmentCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carCustomerSegmentCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_YEAR_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carModelYearCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carModelYearCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_YEAR_VERSION_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carModelYearVersionCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carModelYearVersionCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_UTILIZATION_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carUtilizationCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carUtilizationCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_FUEL_TYPE_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carFuelCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carFuelCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_TAX_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carTaxCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carTaxCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.commercialCarModelCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.commercialCarModelCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.commercialCarModelVersionCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.commercialCarModelVersionCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata ->
								aProtocolBaseConditionCarModelVersionMetadata.logisticCarModelVersionCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.logisticCarModelVersionCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SERIE_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carModelSerieCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carModelSerieCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE,
				createValueExpression(
						aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carModelSpecialSerieCode,
						aCarModelVersionMetadata -> aCarModelVersionMetadata.carModelSpecialSerieCode));

		return fieldProjectionMap;
	}

	private Expression<Boolean> createIsDefaultExpression() {

		if (protocolBaseConditionCarModelTransactionForGridEOMetadata == null) {
			return createValueExpression(
					aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.isDefaultVersion,
					aCarModelVersionMetadata -> aCarModelVersionMetadata.isDefaultVersion);
		}
		Expression<BCcDataId> carModelVersionIdExpression = createCarModelVersionIdExpression();
		return new CaseBuilder()
				.when(protocolBaseConditionCarModelTransactionForGridEOMetadata.defaultCarModelVersionId.eq(carModelVersionIdExpression))
				.then((ComparableExpression<Boolean>) Expressions.asBoolean(true))
				.otherwise(Expressions.asBoolean(false));

	}

	private Expression<BCcDataId> createCarModelVersionIdExpression() {
		return createValueExpression(
				aProtocolBaseConditionCarModelVersionMetadata -> aProtocolBaseConditionCarModelVersionMetadata.carModelVersionId,
				aCarModelVersionMetadata -> aCarModelVersionMetadata.carModelVersionId);
	}

	private <T> Expression<T> createValueExpression(
			Function<BCcgProtocolBaseConditionCarModelVersionForGridEOMetadata, Expression<T>> aProtocolBaseConditionExpressionResolver,
			Function<BCcgCarModelVersionForGridEOMetadata, Expression<T>> aCarModelExpressionResolver) {

		if (protocolBaseConditionCarModelMetadata != null) {
			return aProtocolBaseConditionExpressionResolver.apply(protocolBaseConditionCarModelMetadata);
		}
		return aCarModelExpressionResolver.apply(carModelMetadata);

	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		if (protocolBaseConditionCarModelMetadata != null) {
			return protocolBaseConditionCarModelMetadata.carModelVersionId;
		}
		else {
			return carModelMetadata.carModelVersionId;
		}
	}
}
