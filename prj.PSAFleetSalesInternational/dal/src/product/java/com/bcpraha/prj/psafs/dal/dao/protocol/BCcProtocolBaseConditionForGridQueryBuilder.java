package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCcgdProtocolBaseConditionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupProtocolTypeEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol base condition for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/13/2020 1:11 PM
 */
public class BCcProtocolBaseConditionForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolBaseConditionItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgProtocolBaseConditionForGridEOMetadata metadata;
	private BCcgScoringGroupEOMetadata scoringGroupMetadata;
	private BCcgScoringGroupProtocolTypeEOMetadata scoringGroupProtocolTypeMetadata;
	private BCcgScoringGroupProtocolBaseConditionEOMetadata scoringGroupProtocolBaseConditionMetadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcProtocolBaseConditionForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pcfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolBaseConditionForGridEOMetadata(entityAlias);
		scoringGroupMetadata = new BCcgScoringGroupEOMetadata(entityAlias + "_sg");
		scoringGroupProtocolTypeMetadata = new BCcgScoringGroupProtocolTypeEOMetadata(entityAlias + "_sgpt");
		scoringGroupProtocolBaseConditionMetadata = new BCcgScoringGroupProtocolBaseConditionEOMetadata(entityAlias + "_sgpbc");
	}

	@Override
	protected HibernateQuery<BCiProtocolBaseConditionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolBaseConditionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		query.leftJoin(scoringGroupProtocolBaseConditionMetadata).on(scoringGroupProtocolBaseConditionMetadata.protocolBaseCondition.protocolBaseConditionId
				.eq(metadata.protocolBaseConditionId));
		query.leftJoin(scoringGroupProtocolTypeMetadata).on(scoringGroupProtocolTypeMetadata.eq(scoringGroupProtocolBaseConditionMetadata.scoringGroupProtocolType));
		query.leftJoin(scoringGroupMetadata).on(scoringGroupMetadata.eq(scoringGroupProtocolTypeMetadata.scoringGroup));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolBaseConditionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolBaseConditionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolBaseConditionItemOTO> getResultTypeClass() {
		return BCcgdProtocolBaseConditionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(19);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_BASE_CONDITION_ID,
				metadata.protocolBaseConditionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_BASE_CONDITION_CODE,
				metadata.protocolBaseConditionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME,
				metadata.protocolBaseConditionName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.STATE,
				metadata.state);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.MARKET_NAME,
				metadata.marketName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.MANDANT,
				metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.ORIGIN_TYPE, metadata.originType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_TYPE_NAME,
				metadata.protocolTypeName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_LEVEL,
				metadata.protocolLevel);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.SALES_TYPE,
				metadata.protocolSalesType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_BEHAVIOR,
				metadata.protocolBehavior);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CAR_MODEL_SET_CODE, metadata.carModelSetCode);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CAR_MODEL_SET_NAME, metadata.carModelSetName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.DEFAULT_PROMO_CODES,
				metadata.defaultPromoCodes);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.AVAILABLE_PROMO_CODES,
				metadata.availablePromoCodes);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.VALID_SINCE, metadata.validSince);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.VALID_UNTIL, metadata.validUntil);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CHANGED_AT, metadata.changedAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.SCORING_GROUP_NAME,
				scoringGroupMetadata.scoringGroupName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.SCORING_LEVEL,
				scoringGroupProtocolTypeMetadata.scoringLevel);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolBaseConditionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolBaseConditionItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolBaseConditionId.asc());
	}

}
