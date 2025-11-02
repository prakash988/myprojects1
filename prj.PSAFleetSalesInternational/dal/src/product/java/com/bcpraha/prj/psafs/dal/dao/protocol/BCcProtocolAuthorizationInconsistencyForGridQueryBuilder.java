package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCcgdProtocolAuthorizationInconsistencyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationInconsistencyForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationInconsistencyForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol authorization inconsistency for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/3/2021 11:05 AM
 */
public class BCcProtocolAuthorizationInconsistencyForGridQueryBuilder
		extends BCcQueryBuilder<BCiProtocolAuthorizationInconsistencyItemOTO> {

	private BCcgProtocolAuthorizationInconsistencyForGridEOMetadata metadata;
	private final BCiMarketMandantCondition marketMandantCondition;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcProtocolAuthorizationInconsistencyForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("paifg", aQueryBuilderAlias);
		metadata = new BCcgProtocolAuthorizationInconsistencyForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolAuthorizationInconsistencyItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolAuthorizationInconsistencyItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolAuthorizationInconsistencyItemOTO> aQuery, BCcDataId aItemId) {
		throw new UnsupportedOperationException("Method addSingleItemPredicate not supported.");
	}

	@Override
	protected Class<? extends BCiProtocolAuthorizationInconsistencyItemOTO> getResultTypeClass() {
		return BCcgdProtocolAuthorizationInconsistencyItemOTO.class;
	}

	/**
	 * @return the query builder metadata
	 */
	public BCcgProtocolAuthorizationInconsistencyForGridEOMetadata getMetadata() {
		return metadata;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(13);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_AUTHORIZATION_INCONSISTENCY_IDENT,
				metadata.protocolAuthorizationInconsistencyIdent);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.MANDANT,
				metadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_AUTHORIZATION_ID,
				metadata.protocolAuthorizationId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_AUTHORIZATION_LEVEL,
				metadata.protocolAuthorizationLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.CAR_MODEL_ID,
				metadata.carModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.CAR_MODEL_CODE,
				metadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.CAR_MODEL_NAME,
				metadata.carModelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROMO_CODE,
				metadata.promoCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.DISCOUNT_BY_PROTOCOL_BASE_CONDITION,
				metadata.discountByProtocolBaseCondition);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME,
				metadata.protocolBaseConditionName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROTOCOL_AUTHORIZATION_RESTRICTION_ID,
				metadata.protocolAuthorizationRestrictionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.DISCOUNT_BY_PROTOCOL_AUTHORIZATION,
				metadata.discountByProtocolAuthorization);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		throw new UnsupportedOperationException("Method getIdentProjection not supported.");
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolAuthorizationInconsistencyItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolAuthorizationInconsistencyIdent.asc());
	}

}
