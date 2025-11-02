package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCcgdScoringKpiValueItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringKpiValueItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringKpiEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringKpiValueEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgScoringKpiVersionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcScoringKpiValueForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Scoring Kpi For Grid QueryBuilder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 11-08-2023 13:53
 */
public class BCcScoringKpiValueForGridQueryBuilder extends BCcQueryBuilder<BCiScoringKpiValueItemOTO> {

	private BCcgScoringKpiEOMetadata scoringKpiMetadata;
	private BCcgScoringKpiValueEOMetadata metadata;

	private final BCiMarketCondition marketCondition;

	/**
	 * @param aMarketCondition MarketCondition
	 */
	public BCcScoringKpiValueForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("skv", aQueryBuilderAlias);
		metadata = new BCcgScoringKpiValueEOMetadata(entityAlias);
		scoringKpiMetadata = BCcgScoringKpiEOMetadata.scoringKpi;
	}

	@Override
	protected HibernateQuery<BCiScoringKpiValueItemOTO> createQuery(BCcDataId aTransactionId) {

		HibernateQuery<BCiScoringKpiValueItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCcgScoringKpiVersionEOMetadata scoringKpiVersionEOMetadata = BCcgScoringKpiVersionEOMetadata.scoringKpiVersion;
		query.join(metadata.scoringKpiVersion, scoringKpiVersionEOMetadata);

		query.join(scoringKpiVersionEOMetadata.scoringKpi, scoringKpiMetadata)
				.on(scoringKpiMetadata.currentScoringKpiVersion.eq(scoringKpiVersionEOMetadata));

		BCsCommonDaoUtils.appendMarketCondition(query, marketCondition, scoringKpiMetadata.market.marketId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiScoringKpiValueItemOTO> aQuery, BCcDataId aScoringKpiValueId) {
		aQuery.where(metadata.scoringKpiValueId.eq(aScoringKpiValueId));
	}

	@Override
	protected Class<? extends BCiScoringKpiValueItemOTO> getResultTypeClass() {
		return BCcgdScoringKpiValueItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.SCORING_KPI_ID, scoringKpiMetadata.scoringKpiId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.SCORING_KPI_VALUE_ID,
				metadata.scoringKpiValueId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.SCORING_KPI_TYPE,
				scoringKpiMetadata.scoringKpiType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.MARKET_NAME, scoringKpiMetadata.market.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.POINTS, metadata.points);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.VOLUME_FROM, metadata.volumeFrom);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.VOLUME_TO, metadata.volumeTo);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.scoringKpiValueId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiScoringKpiValueItemOTO> aQuery) {
		aQuery.orderBy(metadata.scoringKpiValueId.asc());
	}

}
