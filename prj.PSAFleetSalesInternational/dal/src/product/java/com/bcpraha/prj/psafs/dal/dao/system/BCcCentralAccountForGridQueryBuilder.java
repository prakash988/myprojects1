package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount.BCcgdCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount.BCiCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgCentralAccountForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgCentralAccountProtocolSalesTypeEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCentralAccountForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Central account for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 09.07.2024 14:53
 */
public class BCcCentralAccountForGridQueryBuilder extends BCcQueryBuilder<BCiCentralAccountItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgCentralAccountForGridEOMetadata metadata;

	private final Expression<String> centralAccountSalesTypeExpression;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcCentralAccountForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;

		centralAccountSalesTypeExpression = Expressions.asString(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.PROTOCOL_SALES_TYPES);
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("cafgqb", aQueryBuilderAlias);
		metadata = new BCcgCentralAccountForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCentralAccountItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCentralAccountItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCentralAccountItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.centralAccountId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCentralAccountItemOTO> getResultTypeClass() {
		return BCcgdCentralAccountItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(10);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.CENTRAL_ACCOUNT_ID, metadata.centralAccountId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.RRDI_NUMBER, metadata.rrdiNumber);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.WEBDAC_NUMBER, metadata.webdacNumber);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.ACCOUNT_NAME, metadata.accountName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.ACTOR_TYPE, metadata.actorType);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.CITY, metadata.city);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.ZIP, metadata.zip);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CENTRALACCOUNT_CENTRAL_ACCOUNT_ITEM_OTO.PROTOCOL_SALES_TYPES,
				centralAccountSalesTypeExpression);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.centralAccountId;
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {
		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				centralAccountSalesTypeExpression,
				new BCcProtocolSalesTypeFilterFieldBuilder(metadata.centralAccountId));

		return filterFieldBuilderMap;
	}

	private static final class BCcProtocolSalesTypeFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<String>, Object> {

		private final BCcgDataIdMetadata centralAccountIdMetadata;

		/**
		 * @param aCentralAccountIdMetadata central account id metadata
		 */
		public BCcProtocolSalesTypeFilterFieldBuilder(BCcgDataIdMetadata aCentralAccountIdMetadata) {
			centralAccountIdMetadata = aCentralAccountIdMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<String> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Object> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCnProtocolSalesType protocolSalesType;
			Object value = aRightValue.getValue();
			if (value instanceof String) {
				protocolSalesType = BCnProtocolSalesType.valueOf((String)value);
			} else if (value instanceof BCnProtocolSalesType) {
				protocolSalesType = (BCnProtocolSalesType) value;
			} else {
				throw new IllegalArgumentException(String.format("The value is of unexpected type! %s", value));
			}

			BCcgCentralAccountProtocolSalesTypeEOMetadata protocolSalesTypeMetadata = BCcgCentralAccountProtocolSalesTypeEOMetadata.centralAccountProtocolSalesType;

			HibernateQuery<BCcDataId> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(protocolSalesTypeMetadata);
			subQuery.where(protocolSalesTypeMetadata.centralAccount.centralAccountId.eq(centralAccountIdMetadata));

			if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				subQuery.where(protocolSalesTypeMetadata.protocolSalesType.eq(protocolSalesType));
			} else {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}

			return aIsNegation ? subQuery.notExists() : subQuery.exists();
		}
	}

}
