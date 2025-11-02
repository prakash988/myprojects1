package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCcgdProtocolBaseConditionCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCnQueryBuilderTransactionMode;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelTransactionForGridEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol Base Condition Car Model For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30.03.2022 11:01
 */
public class BCcProtocolBaseConditionCarModelForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolBaseConditionCarModelFlatItemOTO> {

	private final BCcDataId protocolBaseConditionId;
	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcDataId protocolBaseConditionCarModelTransactionId;
	private final BCnQueryBuilderTransactionMode queryBuilderMode;

	private BCcgProtocolBaseConditionCarModelForGridEOMetadata metadata;
	private BCcgProtocolBaseConditionCarModelTransactionForGridEOMetadata transactionMetadata;

	/**
	 * @param aProtocolBaseConditionId Identifier of the protocol base condition
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model
	 * @param aProtocolBaseConditionCarModelTransactionId protocol base condition car model transaction id
	 * @param aQueryBuilderMode query builder mode
	 */
	public BCcProtocolBaseConditionCarModelForGridQueryBuilder(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionCarModelTransactionId,
			BCnQueryBuilderTransactionMode aQueryBuilderMode) {
		protocolBaseConditionId = aProtocolBaseConditionId;
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		protocolBaseConditionCarModelTransactionId = aProtocolBaseConditionCarModelTransactionId;
		queryBuilderMode = aQueryBuilderMode;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pbccmfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolBaseConditionCarModelForGridEOMetadata(entityAlias);
		transactionMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiProtocolBaseConditionCarModelFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolBaseConditionCarModelFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(
				metadata);

		if (protocolBaseConditionCarModelId != null) {
			query.where(metadata.protocolBaseConditionCarModelId.eq(protocolBaseConditionCarModelId));
		}

		if (aTransactionId == null) {
			if (!BCnQueryBuilderTransactionMode.NO_TRANSACTION.equals(queryBuilderMode)) {
				throw new IllegalArgumentException("Invalid builder mode!");
			}

			if (protocolBaseConditionCarModelTransactionId != null) {
				throw new IllegalArgumentException("protocolBaseConditionCarModelTransactionId must be null!");
			}

			if (protocolBaseConditionId != null) {
				query.where(metadata.protocolBaseConditionId.eq(protocolBaseConditionId));
			}
		}
		else {
			if (!BCnQueryBuilderTransactionMode.EXISTING_RECORDS.equals(queryBuilderMode)
					&& !BCnQueryBuilderTransactionMode.NEW_RECORDS.equals(queryBuilderMode)) {
				throw new IllegalArgumentException("Invalid builder mode!");
			}

			transactionMetadata = BCcgProtocolBaseConditionCarModelTransactionForGridEOMetadata.protocolBaseConditionCarModelTransactionForGrid;

			if (BCnQueryBuilderTransactionMode.EXISTING_RECORDS.equals(queryBuilderMode)) {
				query.leftJoin(transactionMetadata)
						.on(metadata.protocolBaseConditionCarModelId.eq(transactionMetadata.protocolBaseConditionCarModelId)
								.and(transactionMetadata.transactionId.eq(aTransactionId)));

			}
			else { // queryBuilderMode == NEW_RECORDS
				query.rightJoin(transactionMetadata).on(transactionMetadata.transactionId.eq(aTransactionId).and(metadata.isNull()));
				query.where(transactionMetadata.protocolBaseConditionCarModelId.isNull());
			}

			if (protocolBaseConditionCarModelTransactionId != null) {
				query.where(transactionMetadata.protocolBaseConditionCarModelTransactionId.eq(protocolBaseConditionCarModelTransactionId));
			}

			BooleanBuilder transactionBooleanBuilder = new BooleanBuilder();

			transactionBooleanBuilder.or(transactionMetadata.isNull());
			transactionBooleanBuilder.orAllOf(
					transactionMetadata.transactionId.eq(aTransactionId),
					transactionMetadata.isDeleted.eq(false));
			query.where(transactionBooleanBuilder);

			if (protocolBaseConditionId != null) {
				query.where(new Coalesce<BCcDataId>(
						transactionMetadata.protocolBaseConditionId,
						metadata.protocolBaseConditionId).getValue().eq(protocolBaseConditionId));
			}

		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolBaseConditionCarModelFlatItemOTO> aQuery, BCcDataId aItemId) {
		throw new IllegalStateException(
				"Given the full join on two tables, single item predicate is handled in the constructor and createQuery method.");
	}

	@Override
	protected Class<? extends BCiProtocolBaseConditionCarModelFlatItemOTO> getResultTypeClass() {
		return BCcgdProtocolBaseConditionCarModelFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(12);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID,
				metadata.protocolBaseConditionCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_TRANSACTION_ID,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.protocolBaseConditionCarModelTransactionId,
						BCsCommonDaoUtils.createNullExpression(BCcDataId.class)));

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_ID,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.carModelId, metadata.carModelId));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.carModelCode, metadata.carModelCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.carModelName, metadata.carModelName));

		/* Discount */
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DISCOUNT,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.defaultDiscount, metadata.defaultDiscount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DEFAULT_DISCOUNT,
				metadata.defaultDiscount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DEFAULT_DISCOUNT,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.defaultDiscount, metadata.defaultDiscount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DISCOUNT_CHANGE_DATE,
				metadata.changeDate);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DEALER_REST_MARGIN,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.defaultDealerRestMargin, metadata.defaultDealerRestMargin));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DEFAULT_DEALER_REST_MARGIN,
				metadata.defaultDealerRestMargin);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DEFAULT_DEALER_REST_MARGIN,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.defaultDealerRestMargin, metadata.defaultDealerRestMargin));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DEALER_REST_MARGIN_CHANGE_DATE,
				metadata.changeDate);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DEALER_REST_MARGIN_AMOUNT,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.defaultDealerRestMarginAmount,
						metadata.defaultDealerRestMarginAmount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DEFAULT_DEALER_REST_MARGIN_AMOUNT,
				metadata.defaultDealerRestMargin);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DEFAULT_DEALER_REST_MARGIN_AMOUNT,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.defaultDealerRestMarginAmount,
						metadata.defaultDealerRestMarginAmount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_DEALER_REST_MARGIN_AMOUNT_CHANGE_DATE,
				metadata.changeDate);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_CAR_MODEL_VERSION_ID,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.defaultCarModelVersionId,
						metadata.defaultCarModelVersionId));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_CAR_MODEL_VERSION_CODE,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.defaultCarModelVersionCode,
						metadata.defaultCarModelVersionCode));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.DEFAULT_CAR_MODEL_VERSION_NAME,
				createValueExpression(
						aTransactionalMetadata -> aTransactionalMetadata.defaultCarModelVersionName,
						metadata.defaultCarModelVersionName));

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.CHANGE_DATE,
				metadata.changeDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.SORT_ORDER,
				metadata.carModelSortOrder);

		return fieldProjectionMap;
	}

	private <T> Expression<T> createValueExpression(
			Function<BCcgProtocolBaseConditionCarModelTransactionForGridEOMetadata, Expression<T>> aTransactionValueExpressionResolver,
			Expression<T> aExpression) {

		if (transactionMetadata == null) {
			return aExpression;
		}

		Expression<T> transactionValueExpression = aTransactionValueExpressionResolver.apply(transactionMetadata);
		return new CaseBuilder()
				.when(transactionMetadata.isNotNull())
				.then(transactionValueExpression)
				.otherwise(aExpression);

	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolBaseConditionCarModelId;
	}

	/**
	 * @return default sort (should be same as default order)
	 */
	public static BCiGridConfigSortITO getDefaultSort() {
		BCcgdGridConfigSortITO sortITO = new BCcgdGridConfigSortITO();
		sortITO.setName(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID);
		sortITO.setType(BCnSortType.ASC);
		return sortITO;
	}

}
