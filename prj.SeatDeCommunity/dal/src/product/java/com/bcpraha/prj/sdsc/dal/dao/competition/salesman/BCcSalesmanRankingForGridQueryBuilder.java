package com.bcpraha.prj.sdsc.dal.dao.competition.salesman;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCcgdSalesmanRankingFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingFlatItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking.BCcgSalesmanRankingForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSalesmanRankingForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Salesman ranking for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.12.2018 9:56
 */
public class BCcSalesmanRankingForGridQueryBuilder extends BCcCommonQueryBuilder<BCiSalesmanRankingFlatItemOTO> {

	private final BCcDataId competitionId;
	private final BCcDataId salesmanGroupDefinitionId;

	private BCcgSalesmanRankingForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcSalesmanRankingForGridQueryBuilder}.
	 *
	 * @param aCompetitionId identifier of the competition
	 * @param aSalesmanGroupDefinitionId identifier of the salesman group definition
	 */
	public BCcSalesmanRankingForGridQueryBuilder(BCcDataId aCompetitionId, BCcDataId aSalesmanGroupDefinitionId) {
		super();
		competitionId = aCompetitionId;
		salesmanGroupDefinitionId = aSalesmanGroupDefinitionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("srfg", aQueryBuilderAlias);
		metadata = new BCcgSalesmanRankingForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiSalesmanRankingFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSalesmanRankingFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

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
			HibernateQuery<BCiSalesmanRankingFlatItemOTO> aQuery, BCcDataId aItemId) {

		if (salesmanGroupDefinitionId == null) {
			throw new IllegalArgumentException("salesman group definition cant be null!");
		}
		aQuery.where(metadata.salesmanId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSalesmanRankingFlatItemOTO> getResultTypeClass() {
		return BCcgdSalesmanRankingFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(17);

		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.POSITION, metadata.position);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.SALES_COUNT, metadata.salesCount);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.SALES_POINTS, metadata.salesPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.TROPHY_POINTS, metadata.trophyPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.TOTAL_POINTS, metadata.totalPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.TOTAL_COINS, metadata.totalCoins);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.SALESMAN_ID, metadata.salesmanId);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.MEMBER_ID, metadata.memberId);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.FIRST_NAME, metadata.firstName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.LAST_NAME, metadata.lastName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.USER_STATE, metadata.userState);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.SALESMAN_STATUS, metadata.salesmanStatus);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.REGION_NAME, metadata.regionName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.DISTRICT_NAME, metadata.districtName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.DEALER_NUMBER, metadata.dealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.DEALER_NAME, metadata.dealerName);
		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_FLAT_ITEM_OTO.AGREEMENT_ACCEPTED,
				metadata.isAgreementAccepted);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.salesmanId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSalesmanRankingFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.salesmanGroupDefinitionId.asc());
		aQuery.orderBy(metadata.salesmanId.asc());
	}

	/**
	 * @return salesmanRankingForGridEOMetadata
	 */
	public BCcgSalesmanRankingForGridEOMetadata getSalesmanRankingForGridMetadata() {
		return metadata;
	}

}
