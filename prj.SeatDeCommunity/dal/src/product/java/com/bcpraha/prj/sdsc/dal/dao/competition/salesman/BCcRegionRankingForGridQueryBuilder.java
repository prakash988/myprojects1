package com.bcpraha.prj.sdsc.dal.dao.competition.salesman;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCcgdRegionRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiRegionRankingItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking.BCcgRegionRankingForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcRegionRankingForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Region ranking for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 20.11.2023 8:50
 */
public class BCcRegionRankingForGridQueryBuilder extends BCcCommonQueryBuilder<BCiRegionRankingItemOTO> {

	private final BCcDataId competitionId;
	private final BCcDataId salesmanGroupDefinitionId;

	private BCcgRegionRankingForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcRegionRankingForGridQueryBuilder}.
	 *
	 * @param aCompetitionId identifier of the competition
	 * @param aSalesmanGroupDefinitionId identifier of the salesman group definition
	 */
	public BCcRegionRankingForGridQueryBuilder(BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId) {
		super();
		competitionId = aCompetitionId;
		salesmanGroupDefinitionId = aSalesmanGroupDefinitionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("rrfg", aQueryBuilderAlias);
		metadata = new BCcgRegionRankingForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiRegionRankingItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiRegionRankingItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (competitionId != null) {
			query.where(metadata.competitionId.eq(competitionId));
		}

		if (salesmanGroupDefinitionId != null) {
			query.where(metadata.salesmanGroupDefinitionId.eq(salesmanGroupDefinitionId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiRegionRankingItemOTO> aQuery, BCcDataId aItemId) {

		if (salesmanGroupDefinitionId == null) {
			throw new IllegalArgumentException("salesman group definition cant be null!");
		}
		aQuery.where(metadata.regionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiRegionRankingItemOTO> getResultTypeClass() {
		return BCcgdRegionRankingItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.POSITION, metadata.position);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.SALES_COUNT, metadata.salesCount);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.SALES_POINTS, metadata.salesPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.TROPHY_POINTS, metadata.trophyPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.TOTAL_POINTS, metadata.totalPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.TOTAL_COINS, metadata.totalCoins);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.REGION_ID, metadata.regionId);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.REGION_NAME, metadata.regionName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_REGION_RANKING_ITEM_OTO.SALESMEN_COUNT, metadata.salesmanCount);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.regionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiRegionRankingItemOTO> aQuery) {
		aQuery.orderBy(metadata.salesmanGroupDefinitionId.asc());
		aQuery.orderBy(metadata.regionId.asc());
	}
}
