package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCcgdScoringGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringGroupForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcScoringGroupForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Scoring group for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.07.2023 14:52
 */
public class BCcScoringGroupForGridQueryBuilder extends BCcQueryBuilder<BCiScoringGroupItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private BCcgScoringGroupForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcScoringGroupForGridQueryBuilder}
	 *
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcScoringGroupForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("sgfg", aQueryBuilderAlias);
		metadata = new BCcgScoringGroupForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiScoringGroupItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiScoringGroupItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				metadata.marketId,
				metadata.mandantId,
				metadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiScoringGroupItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.scoringGroupId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiScoringGroupItemOTO> getResultTypeClass() {
		return BCcgdScoringGroupItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(17);

		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.SCORING_GROUP_ID, metadata.scoringGroupId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.SCORING_GROUP_CODE, metadata.scoringGroupCode);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.SCORING_GROUP_NAME, metadata.scoringGroupName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CAR_MODEL_SET_CODE, metadata.carModelSetCode);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CAR_MODEL_SET_NAME, metadata.carModelSetName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.VALID_SINCE, metadata.validSince);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.VALID_UNTIL, metadata.validUntil);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.STATE, metadata.state);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.PROTOCOL_TYPE_COUNT, metadata.protocolTypeCount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.AUTOMATIC_SCORING_ALLOWED,
				metadata.isAutomaticScoringAllowed);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.DEFAULT_PROTOCOL_VALIDITY_TYPE,
				metadata.defaultProtocolValidityType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.scoringGroupId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiScoringGroupItemOTO> aQuery) {
		aQuery.orderBy(metadata.scoringGroupId.asc());
	}
}
