package com.bcpraha.prj.sdsc.dal.dao.competition.salesman;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCcgdSalesmanRankingReportItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiSalesmanRankingReportItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking.BCcgSalesmanRankingForGridEOMetadata;
import com.mchange.v1.util.UnexpectedException;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSalesmanRankingReportQueryBuilder}
 * </p>
 * <p>
 * Description: Salesman ranking report query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 20.11.2023 8:52
 */
public class BCcSalesmanRankingReportQueryBuilder extends BCcCommonQueryBuilder<BCiSalesmanRankingReportItemOTO> {

	private final BCcDataId competitionId;

	private BCcgSalesmanRankingForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcSalesmanRankingReportQueryBuilder}.
	 *
	 * @param aCompetitionId identifier of the competition
	 */
	public BCcSalesmanRankingReportQueryBuilder(BCcDataId aCompetitionId) {
		super();
		competitionId = aCompetitionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("srfg", aQueryBuilderAlias);
		metadata = new BCcgSalesmanRankingForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiSalesmanRankingReportItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSalesmanRankingReportItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (competitionId != null) {
			query.where(metadata.competitionId.eq(competitionId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<BCiSalesmanRankingReportItemOTO> aQuery, BCcDataId aItemId) {
		throw new UnexpectedException("Don't call addSingleItemPredicate in class BCcSalesmanRankingReportQueryBuilder!");
	}

	@Override
	protected Class<? extends BCiSalesmanRankingReportItemOTO> getResultTypeClass() {
		return BCcgdSalesmanRankingReportItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(18);

		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.POSITION, metadata.position);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.PORTAL_USER_ID, metadata.portalUserId);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.FIRST_NAME, metadata.firstName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.LAST_NAME, metadata.lastName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.SALESMAN_STATUS, metadata.salesmanStatus);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.DEALER_NUMBER, metadata.dealerNumber);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.DEALER_NAME, metadata.dealerName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.IS_A_DEALER, metadata.isADealer);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.ZIP, metadata.dealerZip);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.CITY, metadata.dealerCity);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.STREET, metadata.dealerStreet);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.REGION_NAME, metadata.regionName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.DISTRICT_NAME, metadata.districtName);
		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.RANKING_GROUP_NAME,
				metadata.salesmanGroupName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.SALES_COUNT, metadata.salesCount);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.SALES_POINTS, metadata.salesPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.TROPHY_POINTS, metadata.trophyPoints);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_RANKING_SALESMAN_RANKING_REPORT_ITEM_OTO.TOTAL_POINTS, metadata.totalPoints);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.salesmanId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSalesmanRankingReportItemOTO> aQuery) {
		aQuery.orderBy(metadata.salesmanGroupDefinitionId.asc());
		aQuery.orderBy(metadata.position.asc());
		aQuery.orderBy(metadata.salesmanId.asc());
	}

}
