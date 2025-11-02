package com.bcpraha.prj.psafs.dal.dao.protocol;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationGroupType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCcgdProtocolMassOperationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassOperationItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionPromoCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassOperationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassOperationForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassOperationMarketMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol mass operation for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.06.2023 10:32
 */
public class BCcProtocolMassOperationForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolMassOperationItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final BCcDataId protocolBaseConditionId;
	private final Collection<BCnProtocolMassOperationState> protocolMassOperationStateCollection;
	private final Collection<BCnProtocolMassOperationType> protocolMassOperationTypeCollection;
	private BCcgProtocolMassOperationForGridEOMetadata metadata;

	private final Expression<String> mandantsExpression;
	private final Expression<BCnProtocolMassOperationGroupType> operationGroupTypeExpression;
	private final Expression<String> promoCodesExpression;

	/**
	 * Constructs {@link BCcProtocolMassOperationForGridQueryBuilder}
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolMassOperationStateCollection mass operation state collection
	 * @param aProtocolMassOperationTypeCollection mass operation type collection
	 */
	public BCcProtocolMassOperationForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aProtocolBaseConditionId,
			Collection<BCnProtocolMassOperationState> aProtocolMassOperationStateCollection,
			Collection<BCnProtocolMassOperationType> aProtocolMassOperationTypeCollection) {

		marketMandantCondition = aMarketMandantCondition;
		protocolBaseConditionId = aProtocolBaseConditionId;
		protocolMassOperationStateCollection = aProtocolMassOperationStateCollection;
		protocolMassOperationTypeCollection = aProtocolMassOperationTypeCollection;

		mandantsExpression = Expressions.asString(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.MANDANTS);
		operationGroupTypeExpression = BCsCommonDaoUtils.createNullExpression(BCnProtocolMassOperationGroupType.class);
		promoCodesExpression = Expressions.asString(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROMO_CODES);
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pmofgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolMassOperationForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolMassOperationItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolMassOperationItemOTO> query = createDetachedQueryFrom(metadata);

		if (protocolBaseConditionId != null) {
			query.where(metadata.protocolBaseConditionId.eq(protocolBaseConditionId));
		}
		if (protocolMassOperationStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.operationState, protocolMassOperationStateCollection, false));
		}
		if (protocolMassOperationTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.operationType, protocolMassOperationTypeCollection, false));
		}

		if (marketMandantCondition != null) {

			Predicate protocolMassOperationBaseConditionMarketMandantPredicate = createProtocolMassOperationBaseConditionMarketMandantPredicate(
					metadata.protocolMassOperationId,
					e -> BCsCommonDaoUtils.createMarketMandantPredicate(
							marketMandantCondition,
							e.market.marketId,
							e.mandant.mandantId,
							e.marketMandantId));

			BooleanBuilder predicate = new BooleanBuilder();
			predicate.or(protocolMassOperationBaseConditionMarketMandantPredicate);
			predicate.or(metadata.protocolBaseConditionId.isNull()).and(BCsCommonDaoUtils.createMarketConditionPredicate(
					marketMandantCondition,
					metadata.marketId));

			query.where(predicate);
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolMassOperationItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolMassOperationId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolMassOperationItemOTO> getResultTypeClass() {
		return BCcgdProtocolMassOperationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(20);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_MASS_OPERATION_ID,
				metadata.protocolMassOperationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.MANDANTS,
				mandantsExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_GROUP_TYPE,
				operationGroupTypeExpression);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_TYPE, metadata.operationType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROMO_CODES,
				promoCodesExpression);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_BASE_CONDITION_ID,
				metadata.protocolBaseConditionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME,
				metadata.protocolBaseConditionName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_NAME, metadata.operationName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_STATE, metadata.operationState);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_STATE_CHANGED_BY_USER_NAME,
				metadata.operationStateChangedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_STATE_CHANGE_AT,
				metadata.operationStateChangedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_COUNT,
				metadata.protocolCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_WITH_ERRORS_COUNT,
				metadata.protocolWithErrorsCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_WITH_WARNINGS_COUNT,
				metadata.protocolWithWarningsCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_WITH_EXECUTION_ERROR_COUNT,
				metadata.protocolWithExecutionErrorCount);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.DOCUMENT_ID, metadata.documentId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.CHANGED_AT, metadata.changedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.EXECUTED_BY_USER_NAME,
				metadata.executedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.EXECUTED_AT,
				metadata.executedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolMassOperationId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolMassOperationItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolMassOperationId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>(3);

		filterFieldBuilderMap.put(mandantsExpression, new BCcMandantFilterFieldBuilder(metadata.protocolMassOperationId));
		filterFieldBuilderMap.put(operationGroupTypeExpression, new BCcOperationGroupTypeFilterFieldBuilder(metadata));
		filterFieldBuilderMap.put(promoCodesExpression, new BCcPromoCodeFilterFieldBuilder(metadata.protocolMassOperationId));

		return filterFieldBuilderMap;
	}

	private static Predicate createProtocolMassOperationBaseConditionMarketMandantPredicate(
			BCcgDataIdMetadata aProtocolMassOperationIdMetadata,
			Function<BCcgMarketMandantEOMetadata, Predicate> aMarketMandantPredicate) {

		BCcgProtocolMassOperationEOMetadata protocolMassOperationMetadata = BCcgProtocolMassOperationEOMetadata.protocolMassOperation;
		HibernateQuery<BCcDataId> protocolMassOperationSubQuery = createDetachedQueryFrom(protocolMassOperationMetadata);

		BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
		protocolMassOperationSubQuery.join(protocolMassOperationMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		protocolMassOperationSubQuery.join(protocolBaseConditionMetadata.protocolType.marketMandant, marketMandantMetadata);

		protocolMassOperationSubQuery.select(protocolMassOperationMetadata.protocolMassOperationId);

		protocolMassOperationSubQuery.where(protocolMassOperationMetadata.protocolMassOperationId.eq(aProtocolMassOperationIdMetadata));
		protocolMassOperationSubQuery.where(aMarketMandantPredicate.apply(marketMandantMetadata));

		return protocolMassOperationSubQuery.exists();
	}

	private static Predicate createProtocolMassOperationMarketMandantPredicate(
			BCcgDataIdMetadata aProtocolMassOperationIdMetadata,
			Function<BCcgMarketMandantEOMetadata, Predicate> aMarketMandantPredicate) {

		Predicate protocolMassOperationBaseConditionPredicate = createProtocolMassOperationBaseConditionMarketMandantPredicate(
				aProtocolMassOperationIdMetadata,
				aMarketMandantPredicate);

		BCcgProtocolMassOperationMarketMandantEOMetadata protocolMassOperationMarketMandantMetadata = BCcgProtocolMassOperationMarketMandantEOMetadata.protocolMassOperationMarketMandant;
		HibernateQuery<BCcDataId> protocolMassOperationMarketMandantSubQuery = createDetachedQueryFrom(
				protocolMassOperationMarketMandantMetadata);

		BCcgMarketMandantEOMetadata marketMandant2Metadata = new BCcgMarketMandantEOMetadata("marketMandant2");
		protocolMassOperationMarketMandantSubQuery.join(protocolMassOperationMarketMandantMetadata.marketMandant, marketMandant2Metadata);

		protocolMassOperationMarketMandantSubQuery.select(protocolMassOperationMarketMandantMetadata.protocolMassOperationMarketMandantId);

		protocolMassOperationMarketMandantSubQuery.where(protocolMassOperationMarketMandantMetadata.protocolMassOperation.protocolMassOperationId.eq(
				aProtocolMassOperationIdMetadata));
		protocolMassOperationMarketMandantSubQuery.where(aMarketMandantPredicate.apply(marketMandant2Metadata));

		BooleanBuilder marketMandantDisjunction = new BooleanBuilder();
		marketMandantDisjunction.or(protocolMassOperationBaseConditionPredicate);
		marketMandantDisjunction.or(protocolMassOperationMarketMandantSubQuery.exists());

		return marketMandantDisjunction.getValue();
	}

	private static final class BCcMandantFilterFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<?>, Object> {

		private final BCcgDataIdMetadata protocolMassOperationId;

		public BCcMandantFilterFieldBuilder(BCcgDataIdMetadata aProtocolMassOperationId) {
			protocolMassOperationId = aProtocolMassOperationId;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Object> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			if (!BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}

			Object value = aRightValue.getValue();
			BCnMandant mandant;
			if (value instanceof BCnMandant) {
				mandant = (BCnMandant) value;
			}
			else if (value instanceof String) {
				mandant = BCnMandant.valueOf((String) value);
			}
			else {
				throw new IllegalArgumentException(
						"Unsupported type of the value [" + (value == null ? "null" : value.getClass().getSimpleName()) + "]");
			}

			Predicate marketMandantPredicate = createProtocolMassOperationMarketMandantPredicate(
					protocolMassOperationId,
					e -> e.mandant.mandant.eq(mandant));

			return aIsNegation ? marketMandantPredicate.not() : marketMandantPredicate;
		}

	}

	private static final class BCcOperationGroupTypeFilterFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<?>, Object> {

		private final BCcgProtocolMassOperationForGridEOMetadata metadata;

		private BCcOperationGroupTypeFilterFieldBuilder(BCcgProtocolMassOperationForGridEOMetadata aMetadata) {
			metadata = aMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Object> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			if (!BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}

			Object value = aRightValue.getValue();
			BCnProtocolMassOperationGroupType operationGroupType;
			if (value instanceof BCnProtocolMassOperationGroupType) {
				operationGroupType = (BCnProtocolMassOperationGroupType) value;
			}
			else if (value instanceof String) {
				operationGroupType = BCnProtocolMassOperationGroupType.valueOf((String) value);
			}
			else {
				throw new IllegalArgumentException(
						"Unsupported type of the value [" + (value == null ? "null" : value.getClass().getSimpleName()) + "]");
			}

			List<BCnProtocolMassOperationType> operationTypeList = BCnProtocolMassOperationType.getOperationTypeList(operationGroupType);

			Predicate predicate = BCsQueryPredicateUtils.createInPredicate(
					metadata.operationType,
					operationTypeList,
					false);

			return aIsNegation ? predicate.not() : predicate;
		}
	}

	private static final class BCcPromoCodeFilterFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<?>, String> {

		private final BCcgDataIdMetadata protocolMassOperationId;

		public BCcPromoCodeFilterFieldBuilder(BCcgDataIdMetadata aProtocolMassOperationId) {
			protocolMassOperationId = aProtocolMassOperationId;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<String> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgProtocolMassOperationEOMetadata protocolMassOperationMetadata = BCcgProtocolMassOperationEOMetadata.protocolMassOperation;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(protocolMassOperationMetadata);

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			subQuery.join(protocolMassOperationMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

			BCcgProtocolBaseConditionPromoCodeEOMetadata protocolBaseConditionPromoCodeMetadata = BCcgProtocolBaseConditionPromoCodeEOMetadata.protocolBaseConditionPromoCode;
			subQuery.join(protocolBaseConditionMetadata.protocolBaseConditionPromoCodeCollection, protocolBaseConditionPromoCodeMetadata);

			subQuery.select(protocolMassOperationMetadata.protocolMassOperationId);

			subQuery.where(protocolMassOperationMetadata.protocolMassOperationId.eq(protocolMassOperationId));
			subQuery.where(BCsCommonDaoUtils.createComparisonPredicate(
					protocolBaseConditionPromoCodeMetadata.promoCode.promoCode,
					aRightValue.getValue(),
					aComparisonOperator,
					aIsCaseInsensitive));

			return aIsNegation ? subQuery.exists().not() : subQuery.exists();
		}
	}
}
