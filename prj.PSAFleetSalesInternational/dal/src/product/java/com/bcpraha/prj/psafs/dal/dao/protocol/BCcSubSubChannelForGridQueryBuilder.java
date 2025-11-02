package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.channel.BCcgdSubSubChannelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.channel.BCiSubSubChannelItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgSubSubChannelForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSubSubChannelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: sub sub channel for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 15:50
 */
public class BCcSubSubChannelForGridQueryBuilder extends BCcQueryBuilder<BCiSubSubChannelItemOTO> {

	private final BCiMarketCondition marketCondition;
	private BCcgSubSubChannelForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcSubSubChannelForGridQueryBuilder}
	 *
	 * @param aMarketCondition market condition
	 */
	public BCcSubSubChannelForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("sscfg", aQueryBuilderAlias);
		metadata = new BCcgSubSubChannelForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiSubSubChannelItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSubSubChannelItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(
				query,
				marketCondition,
				metadata.marketId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSubSubChannelItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.subSubChannelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSubSubChannelItemOTO> getResultTypeClass() {
		return BCcgdSubSubChannelItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(16);

		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.SUB_SUB_CHANNEL_ID, metadata.subSubChannelId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.SUB_SUB_CHANNEL_CODE, metadata.subSubChannelCode);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.SUB_SUB_CHANNEL_NAME, metadata.subSubChannelName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.VALID_SINCE, metadata.validSince);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.VALID_UNTIL, metadata.validUntil);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.subSubChannelId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSubSubChannelItemOTO> aQuery) {
		aQuery.orderBy(metadata.subSubChannelId.asc());
	}
}
