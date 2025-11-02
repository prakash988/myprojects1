package com.bcpraha.prj.psafs.dal.dao.system;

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
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCcgdPaymentTermLeadTimeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeRestrictionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeQueryBuilder}
 * </p>
 * <p>
 * Description: Payment term lead time query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.03.2023 13:21
 */
public class BCcPaymentTermLeadTimeQueryBuilder extends BCcQueryBuilder<BCiPaymentTermLeadTimeItemOTO> {

	private BCcgPaymentTermLeadTimeForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcPaymentTermLeadTimeQueryBuilder}.
	 */
	public BCcPaymentTermLeadTimeQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("ptltfg", aQueryBuilderAlias);
		metadata = new BCcgPaymentTermLeadTimeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiPaymentTermLeadTimeItemOTO> createQuery(BCcDataId aBCcDataId) {
		HibernateQuery<BCiPaymentTermLeadTimeItemOTO> query = createDetachedQueryFrom(metadata);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiPaymentTermLeadTimeItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.paymentTermLeadTimeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiPaymentTermLeadTimeItemOTO> getResultTypeClass() {
		return BCcgdPaymentTermLeadTimeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_ID,
				metadata.paymentTermLeadTimeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_CODE,
				metadata.paymentTermLeadTimeCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.LEAD_TIME_IN_DAYS, metadata.leadTimeInDays);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.MARKET_CODES, metadata.marketCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.paymentTermLeadTimeId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiPaymentTermLeadTimeItemOTO> aQuery) {
		aQuery.orderBy(metadata.paymentTermLeadTimeId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>(3);

		filterFieldBuilderMap.put(
				metadata.marketCodes,
				new BCcPaymentTermLeadTimeMarketRestrictionsFieldBuilder(metadata.paymentTermLeadTimeId));

		return filterFieldBuilderMap;
	}

	private static final class BCcPaymentTermLeadTimeMarketRestrictionsFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, BCcDataId> {

		private final BCcgDataIdMetadata paymentTermLeadTimeIdMetadata;

		/**
		 * @param aPaymentTermLeadTimeIdMetadata payment term lead time id metadata
		 */
		private BCcPaymentTermLeadTimeMarketRestrictionsFieldBuilder(BCcgDataIdMetadata aPaymentTermLeadTimeIdMetadata) {
			paymentTermLeadTimeIdMetadata = aPaymentTermLeadTimeIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BCcDataId> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			if (!BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
			}

			BCcDataId value = aRightValue.getValue();
			if (value == null) {
				return null;
			}

			BCcgPaymentTermLeadTimeRestrictionEOMetadata paymentTermLeadTimeRestrictionMetadata = BCcgPaymentTermLeadTimeRestrictionEOMetadata.paymentTermLeadTimeRestriction;
			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(paymentTermLeadTimeRestrictionMetadata);

			subQuery.where(paymentTermLeadTimeRestrictionMetadata.market.marketId.eq(value));
			subQuery.where(paymentTermLeadTimeRestrictionMetadata.paymentTermLeadTime.paymentTermLeadTimeId.eq(paymentTermLeadTimeIdMetadata));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}
	}
}
