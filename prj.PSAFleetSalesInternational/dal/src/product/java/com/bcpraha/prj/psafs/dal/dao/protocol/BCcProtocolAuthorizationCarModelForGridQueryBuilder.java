package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.tuple.Pair;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolAuthorizationPromoCodeFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCcgdProtocolAuthorizationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationCarModelForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationRestrictionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: the protocol authorization car model for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14.10.2021 20:39:00
 */
public class BCcProtocolAuthorizationCarModelForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolAuthorizationCarModelFlatItemOTO> {

	private final BCcDataId protocolAuthorizationId;
	private final Date protocolBaseConditionReferenceDate;
	private final List<BCnProtocolAuthorizationCarModelType> protocolAuthorizationCarModelTypeList;
	private final Map<String, Expression<?>> protocolAuthorizationPromoCodeFieldProjectionMap;
	private final Map<Expression<?>, Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> protocolAuthorizationPromoCodeDefinitionMap;

	private BCcgProtocolAuthorizationCarModelForGridEOMetadata metadata;

	/**
	 * @param aProtocolAuthorizationId Identifier of the protocol authorization
	 * @param aProtocolBaseConditionReferenceDate reference date
	 * @param aProtocolAuthorizationPromoCodeFieldDefinitionList protocol authorization promo code field definition list
	 * @param aProtocolAuthorizationCarModelTypeList protocol authorization car model type list
	 */
	public BCcProtocolAuthorizationCarModelForGridQueryBuilder(
			BCcDataId aProtocolAuthorizationId,
			Date aProtocolBaseConditionReferenceDate,
			List<BCiProtocolAuthorizationPromoCodeFieldDefinition> aProtocolAuthorizationPromoCodeFieldDefinitionList,
			List<BCnProtocolAuthorizationCarModelType> aProtocolAuthorizationCarModelTypeList) {
		protocolAuthorizationId = aProtocolAuthorizationId;
		protocolBaseConditionReferenceDate = aProtocolBaseConditionReferenceDate;
		protocolAuthorizationCarModelTypeList = aProtocolAuthorizationCarModelTypeList;

		protocolAuthorizationPromoCodeFieldProjectionMap = new HashMap<>();
		protocolAuthorizationPromoCodeDefinitionMap = new HashMap<>();

		if (aProtocolAuthorizationPromoCodeFieldDefinitionList != null) {
			for (BCiProtocolAuthorizationPromoCodeFieldDefinition fieldDefinition : aProtocolAuthorizationPromoCodeFieldDefinitionList) {
				String fieldAlias = fieldDefinition.getFieldIdent();
				Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType> promoCodeDefinition = Pair.of(
						fieldDefinition.getPromoCodeId(),
						fieldDefinition.getRestrictionValueType());

				StringExpression expression = Expressions.asString(fieldAlias);

				protocolAuthorizationPromoCodeFieldProjectionMap.put(fieldAlias, expression);
				protocolAuthorizationPromoCodeDefinitionMap.put(expression, promoCodeDefinition);
			}
		}
	}

	/**
	 * @return metadata
	 */
	public BCcgProtocolAuthorizationCarModelForGridEOMetadata getMetadata() {
		return metadata;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pacmfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolAuthorizationCarModelForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolAuthorizationCarModelFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolAuthorizationCarModelFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolAuthorizationId != null) {
			query.where(metadata.protocolAuthorizationId.eq(protocolAuthorizationId));
		}

		if (protocolAuthorizationCarModelTypeList != null && !protocolAuthorizationCarModelTypeList.isEmpty()) {
			query.where(metadata.carModelType.in(protocolAuthorizationCarModelTypeList));
		}

		if (protocolBaseConditionReferenceDate != null) {

			BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
			HibernateQuery<Object> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(protocolBaseConditionCarModelMetadata);

// Tender protocols are not supported
//				BCcgProtocolAuthorizationEOMetadata protocolAuthorizationMetadata = BCcgProtocolAuthorizationEOMetadata.protocolAuthorization;
//			query.join(protocolAuthorizationMetadata).on(metadata.protocolAuthorizationCarModelId.eq(protocolAuthorizationMetadata.protocolAuthorizationId));
//			BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
//			subQuery.join(protocolBaseConditionCarModelMetadata.carModel, carModelMetadata);
//
//			BooleanBuilder builder = new BooleanBuilder();
//			builder.or(metadata.carModelId.isNotNull().and(metadata.carModelId.eq(protocolBaseConditionCarModelMetadata.carModel.carModelId)));
//			builder.or(metadata.carModelId.isNull()
//					.and(metadata.carUtilizationCode.eq(carModelMetadata.calculatedCarModelAttributeConditions.utilizationTypeCondition))
//					.and(carModelMetadata.calculatedCarModelAttributeConditions.isUtilizationTypeConditionIncluded.eq(true))
//					.and(metadata.carLineCode.eq(carModelMetadata.calculatedCarModelAttributeConditions.carLineCode))
//					.and(carModelMetadata.marketMandant.eq(protocolAuthorizationMetadata.marketMandant)));
//			subQuery.where(builder);

			subQuery.where(metadata.carModelId.isNotNull().and(metadata.carModelId.eq(protocolBaseConditionCarModelMetadata.carModel.carModelId)));

			subQuery.where(protocolBaseConditionCarModelMetadata.protocolBaseCondition.validSince.loe(protocolBaseConditionReferenceDate));
			subQuery.where(protocolBaseConditionCarModelMetadata.protocolBaseCondition.validUntil.goe(protocolBaseConditionReferenceDate));

			query.where(subQuery.exists());
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolAuthorizationCarModelFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolAuthorizationCarModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolAuthorizationCarModelFlatItemOTO> getResultTypeClass() {
		return BCcgdProtocolAuthorizationCarModelFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID,
				metadata.protocolAuthorizationCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE,
				metadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				metadata.carModelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_LINE_NAME,
				metadata.carLineName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_LINE_CODE,
				metadata.carLineCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_UTILIZATION,
				metadata.carUtilizationCode);

		fieldProjectionMap.putAll(protocolAuthorizationPromoCodeFieldProjectionMap);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolAuthorizationCarModelId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolAuthorizationCarModelFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolAuthorizationCarModelId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		for (Map.Entry<Expression<?>, Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> promoCodeDefinitionEntry : protocolAuthorizationPromoCodeDefinitionMap.entrySet()) {

			Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType> promoCodeDefinition = promoCodeDefinitionEntry.getValue();

			filterFieldBuilderMap.put(
					promoCodeDefinitionEntry.getKey(),
					new BCcProtocolAuthorizationRestrictionFilterFieldBuilder(
							promoCodeDefinition.getLeft(),
							promoCodeDefinition.getRight(),
							metadata));
		}

		return filterFieldBuilderMap;
	}

	private static final class BCcProtocolAuthorizationRestrictionFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, BigDecimal> {

		private final BCcDataId promoCodeId;
		private final BCnProtocolAuthorizationRestrictionValueType restrictionValueType;

		private final BCcgProtocolAuthorizationCarModelForGridEOMetadata protocolAuthorizationCarModelForGridEOMetadata;

		/**
		 * @param aPromoCodeId the identifier of the promo code
		 * @param aRestrictionValueType the restriction value type
		 * @param aProtocolAuthorizationCarModelForGridEOMetadata entity metadata
		 */
		private BCcProtocolAuthorizationRestrictionFilterFieldBuilder(
				BCcDataId aPromoCodeId,
				BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType,
				BCcgProtocolAuthorizationCarModelForGridEOMetadata aProtocolAuthorizationCarModelForGridEOMetadata) {
			promoCodeId = aPromoCodeId;
			restrictionValueType = aRestrictionValueType;

			protocolAuthorizationCarModelForGridEOMetadata = aProtocolAuthorizationCarModelForGridEOMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BigDecimal> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgProtocolAuthorizationRestrictionEOMetadata metadata = BCcgProtocolAuthorizationRestrictionEOMetadata.protocolAuthorizationRestriction;

			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

			query.select(metadata.protocolAuthorizationRestrictionId);

			query.where(metadata.promoCode.promoCodeId.eq(promoCodeId));
			query.where(metadata.restrictionValueType.eq(restrictionValueType));
			query.where(metadata.protocolAuthorizationCarModel.protocolAuthorizationCarModelId.eq(protocolAuthorizationCarModelForGridEOMetadata.protocolAuthorizationCarModelId));

			query.where(BCsCommonDaoUtils.createComparisonPredicate(metadata.restrictionValue, aRightValue.getValue(), aComparisonOperator));

			Predicate result;
			if (aIsNegation) {
				result = query.notExists();
			}
			else {
				result = query.exists();
			}

			return result;
		}
	}

}
