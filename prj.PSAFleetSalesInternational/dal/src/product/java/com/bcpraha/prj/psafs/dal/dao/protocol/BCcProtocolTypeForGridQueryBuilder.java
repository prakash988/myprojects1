package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.type.BCcgdProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.type.BCiProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTypeForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolTypeForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol type for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/15/2020 09:42 AM
 */
public class BCcProtocolTypeForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolTypeItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgProtocolTypeForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcProtocolTypeForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("ptfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolTypeForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolTypeItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolTypeItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolTypeItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolTypeId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolTypeItemOTO> getResultTypeClass() {
		return BCcgdProtocolTypeItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(11);

		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_TYPE_ID, metadata.protocolTypeId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_TYPE_CODE, metadata.protocolTypeCode);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_TYPE_NAME, metadata.protocolTypeName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_LEVEL, metadata.protocolLevel);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.SALES_TYPE, metadata.protocolSalesType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.ORIGIN_TYPE, metadata.originType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_TYPE_STATE, metadata.state);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.BUYBACK_TYPE, metadata.protocolBuybackType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_BEHAVIOR, metadata.protocolBehavior);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolTypeId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolTypeItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolTypeId.asc());
	}
}
