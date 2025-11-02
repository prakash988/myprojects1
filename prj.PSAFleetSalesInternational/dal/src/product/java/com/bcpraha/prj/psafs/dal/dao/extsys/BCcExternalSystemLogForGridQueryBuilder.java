package com.bcpraha.prj.psafs.dal.dao.extsys;

import static com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory.createDetachedQueryFrom;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCcgdExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcExternalSystemLogForGridQueryBuilder}
 * </p>
 * <p>
 * Description: external system log for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/28/2020 11:04 AM
 */
public class BCcExternalSystemLogForGridQueryBuilder extends BCcQueryBuilder<BCiExternalSystemLogItemOTO> {

	private BCcgExternalSystemLogForGridEOMetadata metadata;
	private BCcgExternalSystemLogEOMetadata externalSystemLogMetadata;

	private final BCiMarketMandantCondition marketMandantCondition;

	private final Expression<String> marketNamesExpression;

	private final Expression<String> mandantsExpression;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcExternalSystemLogForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;

		marketNamesExpression = Expressions.asString(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.MARKET_NAMES);
		mandantsExpression = Expressions.asString(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.MANDANTS);
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String externalSystemLogForGridAlias = resolveEntityAlias("eslfgqb", aQueryBuilderAlias);
		String externalSystemLogAlias = resolveEntityAlias("eslqb", aQueryBuilderAlias);

		metadata = new BCcgExternalSystemLogForGridEOMetadata(externalSystemLogForGridAlias);
		externalSystemLogMetadata = new BCcgExternalSystemLogEOMetadata(externalSystemLogAlias);
	}

	@Override
	protected HibernateQuery<BCiExternalSystemLogItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiExternalSystemLogItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.innerJoin(externalSystemLogMetadata).on(metadata.externalSystemLogId.eq(externalSystemLogMetadata.externalSystemLogId));

		if (marketMandantCondition != null) {

			HibernateQuery<?> externalSystemLogItemWithContextQuery = createExternalSystemLogItemWithContextQuery(externalSystemLogMetadata);
			HibernateQuery<?> externalSystemLogItemWithoutContextQuery = createExternalSystemLogItemWithoutContextQuery(externalSystemLogMetadata);

			query.where(externalSystemLogItemWithoutContextQuery.notExists().or(externalSystemLogItemWithContextQuery.exists()));
		}

		return query;
	}

	private HibernateQuery<?> createExternalSystemLogItemWithoutContextQuery(BCcgExternalSystemLogEOMetadata aExternalSystemLogMetadata) {
		BCcgExternalSystemLogItemEOMetadata metadata = BCcgExternalSystemLogItemEOMetadata.externalSystemLogItem;
		HibernateQuery<BCcDataId> noMarketMandantSubQuery = createDetachedQueryFrom(metadata);

		noMarketMandantSubQuery.where(metadata.market.isNotNull());
		noMarketMandantSubQuery.where(metadata.externalSystemLog.eq(aExternalSystemLogMetadata));

		return noMarketMandantSubQuery.select(metadata.externalSystemLogItemId);
	}

	private HibernateQuery<?> createExternalSystemLogItemWithContextQuery(BCcgExternalSystemLogEOMetadata aExternalSystemLogMetadata) {
		BCcgExternalSystemLogItemEOMetadata metadata = BCcgExternalSystemLogItemEOMetadata.externalSystemLogItem;
		HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(metadata);

		subQuery.where(metadata.externalSystemLog.eq(aExternalSystemLogMetadata));

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		BCcgMarketEOMetadata marketMetadata = BCcgMarketEOMetadata.market;
		BCcgMarketEOMetadata marketMetadata2 = new BCcgMarketEOMetadata("market2");
		BCcgMandantEOMetadata mandantMetadata = BCcgMandantEOMetadata.bCcMandantEO1;

		subQuery.leftJoin(metadata.market, marketMetadata);

		subQuery.leftJoin(metadata.marketMandant, marketMandantMetadata);
		subQuery.leftJoin(marketMandantMetadata.mandant, mandantMetadata);
		subQuery.leftJoin(marketMandantMetadata.market, marketMetadata2);

		Predicate marketMandantPredicate = BCsCommonDaoUtils.createMarketMandantPredicate(
				marketMandantCondition,
				marketMetadata2.marketId,
				mandantMetadata.mandantId,
				marketMandantMetadata.marketMandantId);
		Predicate marketConditionPredicate = BCsCommonDaoUtils.createMarketConditionPredicate(
				marketMandantCondition,
				marketMetadata.marketId);

		BooleanBuilder booleanBuilder = new BooleanBuilder();
		booleanBuilder.or(marketMandantMetadata.isNotNull().and(marketMandantPredicate));
		booleanBuilder.or(marketMetadata.isNotNull().and(marketConditionPredicate));

		subQuery.where(booleanBuilder.getValue());
		return subQuery.select(metadata.externalSystemLogItemId);
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiExternalSystemLogItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.externalSystemLogId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiExternalSystemLogItemOTO> getResultTypeClass() {
		return BCcgdExternalSystemLogItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(10);

		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.EXTERNAL_SYSTEM_LOG_ID, metadata.externalSystemLogId);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.MARKET_NAMES, marketNamesExpression);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.MANDANTS, mandantsExpression);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.EXTERNAL_SYSTEM_ID, metadata.externalSystemId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.EXTERNAL_SYSTEM_CODE, metadata.externalSystem.externalSystemCode);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.OPERATION_TYPE, metadata.operationType);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.STARTED_AT, externalSystemLogMetadata.startedAt);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_BY_USER_NAME, metadata.performedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PERFORMED_AT, metadata.performedAt);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.PROCESSED_RECORD_COUNT, metadata.processedRecordCount);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.DOCUMENT_ID, metadata.documentId);
		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.externalSystemLogId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiExternalSystemLogItemOTO> aQuery) {
		aQuery.orderBy(metadata.performedAt.asc());
		aQuery.orderBy(metadata.externalSystemLogId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {
		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>(2);

		filterFieldBuilderMap.put(
				marketNamesExpression,
				new BCcMarketNameFilterFieldBuilder(metadata.externalSystemLogId));

		filterFieldBuilderMap.put(
				mandantsExpression,
				new BCcMandantFilterFieldBuilder(metadata.externalSystemLogId));

		return filterFieldBuilderMap;
	}

	private static final class BCcMarketNameFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, String> {

		private final BCcgDataIdMetadata externalSystemLogId;

		private BCcMarketNameFilterFieldBuilder(BCcgDataIdMetadata aExternalSystemLogId) {
			externalSystemLogId = aExternalSystemLogId;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<String> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgExternalSystemLogEOMetadata externalSystemLogMetadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
			HibernateQuery<BCcExternalSystemLogEO> subQuery1 = createDetachedQueryFrom(externalSystemLogMetadata);

			BCcgMarketEOMetadata marketMetadata = BCcgMarketEOMetadata.market;

			subQuery1.leftJoin(externalSystemLogMetadata.market, marketMetadata);

			subQuery1.where(externalSystemLogMetadata.externalSystemLogId.eq(externalSystemLogId));
			subQuery1.where(BCsCommonDaoUtils.createComparisonPredicate(
					marketMetadata.marketName,
					aRightValue.getValue(),
					aComparisonOperator,
					aIsCaseInsensitive));

			BCcgExternalSystemLogItemEOMetadata externalSystemLogItemMetadata = BCcgExternalSystemLogItemEOMetadata.externalSystemLogItem;
			HibernateQuery<BCcExternalSystemLogItemEO> subQuery2 = createDetachedQueryFrom(externalSystemLogItemMetadata);

			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			BCcgMarketEOMetadata market2Metadata = new BCcgMarketEOMetadata("market2");
			BCcgMarketEOMetadata market3Metadata = new BCcgMarketEOMetadata("market3");

			subQuery2.leftJoin(externalSystemLogItemMetadata.market, market2Metadata);
			subQuery2.leftJoin(externalSystemLogItemMetadata.marketMandant, marketMandantMetadata);
			subQuery2.leftJoin(marketMandantMetadata.market, market3Metadata);

			subQuery2.where(externalSystemLogItemMetadata.externalSystemLog.externalSystemLogId.eq(externalSystemLogId));

			if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {

				BooleanBuilder subQuery2Disjunction = new BooleanBuilder();
				subQuery2Disjunction.or(market2Metadata.marketName.isNotNull());
				subQuery2Disjunction.or(market3Metadata.marketName.isNotNull());

				subQuery2.where(subQuery2Disjunction.getValue());

				BooleanBuilder subQueryConjunction = new BooleanBuilder();
				subQueryConjunction.and(subQuery1.exists());
				subQueryConjunction.and(subQuery2.notExists());

				return aIsNegation ? subQueryConjunction.not().getValue() : subQueryConjunction.getValue();
			}

			BooleanBuilder subQuery2Disjunction = new BooleanBuilder();
			subQuery2Disjunction.or(BCsCommonDaoUtils.createComparisonPredicate(
					market2Metadata.marketName,
					aRightValue.getValue(),
					aComparisonOperator,
					aIsCaseInsensitive));
			subQuery2Disjunction.or(BCsCommonDaoUtils.createComparisonPredicate(
					market3Metadata.marketName,
					aRightValue.getValue(),
					aComparisonOperator,
					aIsCaseInsensitive));

			subQuery2.where(subQuery2Disjunction.getValue());

			BooleanBuilder subQueryDisjunction = new BooleanBuilder();
			subQueryDisjunction.or(subQuery1.exists());
			subQueryDisjunction.or(subQuery2.exists());

			return aIsNegation ? subQueryDisjunction.not().getValue() : subQueryDisjunction.getValue();
		}
	}

	private static final class BCcMandantFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, Object> {

		private final BCcgDataIdMetadata externalSystemLogId;

		private BCcMandantFilterFieldBuilder(BCcgDataIdMetadata aExternalSystemLogId) {
			externalSystemLogId = aExternalSystemLogId;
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

			BCcgExternalSystemLogEOMetadata externalSystemLogMetadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
			HibernateQuery<BCcExternalSystemLogEO> subQuery1 = createDetachedQueryFrom(externalSystemLogMetadata);

			subQuery1.where(externalSystemLogMetadata.externalSystemLogId.eq(externalSystemLogId));
			subQuery1.where(externalSystemLogMetadata.mandant.mandant.eq(mandant));

			BCcgExternalSystemLogItemEOMetadata externalSystemLogItemMetadata = BCcgExternalSystemLogItemEOMetadata.externalSystemLogItem;
			HibernateQuery<BCcExternalSystemLogItemEO> subQuery2 = createDetachedQueryFrom(externalSystemLogItemMetadata);

			subQuery2.where(externalSystemLogItemMetadata.externalSystemLog.externalSystemLogId.eq(externalSystemLogId));
			subQuery2.where(externalSystemLogItemMetadata.marketMandant.mandant.mandant.eq(mandant));

			BooleanBuilder subQueryDisjunction = new BooleanBuilder();
			subQueryDisjunction.or(subQuery1.exists());
			subQueryDisjunction.or(subQuery2.exists());

			return aIsNegation ? subQueryDisjunction.not().getValue() : subQueryDisjunction.getValue();
		}

	}

}
