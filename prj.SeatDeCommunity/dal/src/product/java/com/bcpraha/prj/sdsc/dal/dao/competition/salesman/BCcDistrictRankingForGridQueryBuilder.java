package com.bcpraha.prj.sdsc.dal.dao.competition.salesman;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCcgdDistrictRankingItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiDistrictRankingItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking.BCcgDistrictRankingForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcDistrictRankingForGridQueryBuilder}
 * </p>
 * <p>
 * Description: District ranking for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 20.11.2023 8:49
 */
public class BCcDistrictRankingForGridQueryBuilder extends BCcCommonQueryBuilder<BCiDistrictRankingItemOTO> {

	private final BCcDataId competitionId;
	private final BCcDataId salesmanGroupDefinitionId;

	private BCcgDistrictRankingForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcDistrictRankingForGridQueryBuilder}.
	 *
	 * @param aCompetitionId identifier of the competition
	 * @param aSalesmanGroupDefinitionId identifier of the salesman group definition
	 */
	public BCcDistrictRankingForGridQueryBuilder(BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId) {
		super();
		competitionId = aCompetitionId;
		salesmanGroupDefinitionId = aSalesmanGroupDefinitionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("drfg", aQueryBuilderAlias);
		metadata = new BCcgDistrictRankingForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiDistrictRankingItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiDistrictRankingItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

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
			HibernateQuery<BCiDistrictRankingItemOTO> aQuery, BCcDataId aItemId) {

		if (salesmanGroupDefinitionId == null) {
			throw new IllegalArgumentException("salesman group definition cant be null!");
		}
		aQuery.where(metadata.districtId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiDistrictRankingItemOTO> getResultTypeClass() {
		return BCcgdDistrictRankingItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(10);

		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.POSITION, metadata.position);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.SALES_COUNT, metadata.salesCount);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.SALES_POINTS, metadata.salesPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.TROPHY_POINTS, metadata.trophyPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.TOTAL_POINTS, metadata.totalPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.TOTAL_COINS, metadata.totalCoins);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.DISTRICT_ID, metadata.districtId);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.DISTRICT_NAME, metadata.districtName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.REGION_NAME, metadata.regionName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_DISTRICT_RANKING_ITEM_OTO.SALESMEN_COUNT, metadata.salesmanCount);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.districtId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiDistrictRankingItemOTO> aQuery) {
		aQuery.orderBy(metadata.salesmanGroupDefinitionId.asc());
		aQuery.orderBy(metadata.districtId.asc());
	}

}
