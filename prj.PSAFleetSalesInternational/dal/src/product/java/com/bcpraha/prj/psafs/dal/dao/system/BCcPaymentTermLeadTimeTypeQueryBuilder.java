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
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCcgdPaymentTermLeadTimeTypeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeTypeForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeTypeRestrictionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeTypeQueryBuilder}
 * </p>
 * <p>
 * Description: Payment term lead time query builder type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.03.2023 13:38
 */
public class BCcPaymentTermLeadTimeTypeQueryBuilder extends BCcQueryBuilder<BCiPaymentTermLeadTimeTypeFlatItemOTO> {

	private BCcgPaymentTermLeadTimeTypeForGridEOMetadata metadata;

	private StringExpression paymentTermLeadTimeTypeName;

	/**
	 * Constructs {@link BCcPaymentTermLeadTimeTypeQueryBuilder}.
	 */
	public BCcPaymentTermLeadTimeTypeQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("ptlttfg", aQueryBuilderAlias);
		metadata = new BCcgPaymentTermLeadTimeTypeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiPaymentTermLeadTimeTypeFlatItemOTO> createQuery(BCcDataId aBCcDataId) {
		HibernateQuery<BCiPaymentTermLeadTimeTypeFlatItemOTO> query = createDetachedQueryFrom(metadata);

		paymentTermLeadTimeTypeName = BCsCommonDaoUtils.createLocalizedValueExpression(
				query,
				metadata.resourceKeyId,
				"qb3",
				metadata.paymentTermLeadTimeTypeName);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiPaymentTermLeadTimeTypeFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.paymentTermLeadTimeTypeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiPaymentTermLeadTimeTypeFlatItemOTO> getResultTypeClass() {
		return BCcgdPaymentTermLeadTimeTypeFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_ID,
				metadata.paymentTermLeadTimeTypeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_CODE,
				metadata.paymentTermLeadTimeTypeCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME,
				metadata.paymentTermLeadTimeTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.LOCALIZED_PAYMENT_TERM_LEAD_TIME_TYPE_NAME,
				paymentTermLeadTimeTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.RESOURCE_KEY_ID,
				metadata.resourceKeyId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.MARKET_CODES, metadata.marketCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.paymentTermLeadTimeTypeId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiPaymentTermLeadTimeTypeFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.paymentTermLeadTimeTypeId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>(3);

		filterFieldBuilderMap.put(
				metadata.marketCodes,
				new BCcPaymentTermLeadTimeTypeMarketRestrictionsFieldBuilder(metadata.paymentTermLeadTimeTypeId));
		filterFieldBuilderMap.put(
				paymentTermLeadTimeTypeName,
				new BCcPaymentTermLeadTimeTypeNameFilterFieldBuilder(metadata.paymentTermLeadTimeTypeId));

		return filterFieldBuilderMap;
	}

	private static final class BCcPaymentTermLeadTimeTypeMarketRestrictionsFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<String>, BCcDataId> {

		private final BCcgDataIdMetadata paymentTermLeadTimeTypeIdMetadata;

		/**
		 * @param aPaymentTermLeadTimeTypeIdMetadata payment term lead time type id metadata
		 */
		private BCcPaymentTermLeadTimeTypeMarketRestrictionsFieldBuilder(BCcgDataIdMetadata aPaymentTermLeadTimeTypeIdMetadata) {
			paymentTermLeadTimeTypeIdMetadata = aPaymentTermLeadTimeTypeIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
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

			BCcgPaymentTermLeadTimeTypeRestrictionEOMetadata paymentTermLeadTimeTypeRestrictionMetadata = BCcgPaymentTermLeadTimeTypeRestrictionEOMetadata.paymentTermLeadTimeTypeRestriction;
			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(paymentTermLeadTimeTypeRestrictionMetadata);

			subQuery.where(paymentTermLeadTimeTypeRestrictionMetadata.market.marketId.eq(value));
			subQuery.where(paymentTermLeadTimeTypeRestrictionMetadata.paymentTermLeadTimeType.paymentTermLeadTimeTypeId.eq(
					paymentTermLeadTimeTypeIdMetadata));

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}
	}
}
