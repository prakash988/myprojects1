package com.bcpraha.prj.sdsc.dal.dao.competition;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcgCompetitionEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcgCompetitionOverviewEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotterySaleEvaluationGroupEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCompetitionDAO}
 * </p>
 * <p>
 * Description: Salesman competition DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.08.2017 15:53
 */
@Repository
public class BCcCompetitionDAO extends BCcCommonDAO implements BCiCompetitionDAO {

	@Override
	public BCcCompetitionEO getCompetition(BCcDataId aCompetitionId, LockMode aLockMode) {
		BCcCompetitionEO competitionEO = resolveData(BCcCompetitionEO.class, aCompetitionId, aLockMode);
		return competitionEO;
	}

	@Override
	public <T extends BCcCompetitionEO> T getCompetition(Class<T> aCompetitionClass, BCcDataId aCompetitionId, LockMode aLockMode) {
		T competitionEO = resolveData(aCompetitionClass, aCompetitionId, aLockMode);
		return competitionEO;
	}

	@Override
	public BCcCompetitionEO findCompetition(String aCompetitionCode) {
		BCcgCompetitionEOMetadata competitionMetadata = BCcgCompetitionEOMetadata.competition;
		HibernateQuery<BCcCompetitionEO> query = createDetachedQueryFrom(competitionMetadata);

		query.where(competitionMetadata.competitionCode.eq(aCompetitionCode));

		BCcCompetitionEO competitionEO = findUniqueByQuery(query, false);
		return competitionEO;
	}

	@Override
	public <T extends BCcCompetitionEO> T findCompetition(Class<T> aCompetitionClass, String aCompetitionCode) {
		BCcgCompetitionEOMetadata competitionMetadata = BCcgCompetitionEOMetadata.competition;
		HibernateQuery<T> query = createDetachedQueryFrom(competitionMetadata);

		query.where(competitionMetadata.competitionCode.eq(aCompetitionCode));

		T competitionEO = findUniqueByQuery(query, false);
		return competitionEO;
	}

	@Override
	public List<BCcCompetitionEO> getCompetitionList(
			BCcDataId aDepartmentId, Date aEvaluationSinceStartDate,
			Date aEvaluationSinceEndDate,
			Date aEvaluationUntilStartDate,
			Date aEvaluationUntilEndDate,
			Date aDisplaySinceStartDate,
			Date aDisplaySinceEndDate,
			Date aDisplayUntilStartDate,
			Date aDisplayUntilEndDate,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCnCompetitionType aCompetitionType,
			BCnLotteryType aLotteryType,
			Collection<BCcDataId> aExcluededCompetitionIdCollection) {

		BCcgCompetitionEOMetadata competitionMetadata = BCcgCompetitionEOMetadata.competition;
		HibernateQuery<BCcCompetitionEO> query = createDetachedQueryFrom(competitionMetadata);

		appendCompetitionQuery(
				query,
				competitionMetadata,
				aDepartmentId,
				aEvaluationSinceStartDate,
				aEvaluationSinceEndDate,
				aEvaluationUntilStartDate,
				aEvaluationUntilEndDate,
				aDisplaySinceStartDate,
				aDisplaySinceEndDate,
				aDisplayUntilStartDate,
				aDisplayUntilEndDate,
				aCompetitionGroupType,
				aCompetitionType,
				aLotteryType);

		if (aExcluededCompetitionIdCollection != null && !aExcluededCompetitionIdCollection.isEmpty()) {
			query.where(competitionMetadata.competitionId.notIn(aExcluededCompetitionIdCollection));
		}

		List<BCcCompetitionEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public List<BCcCompetitionOverviewEO> getCompetitionOverviewList(
			BCcDataId aDepartmentId, Date aDisplaySinceStartDate,
			Date aDisplaySinceEndDate,
			Date aDisplayUntilStartDate,
			Date aDisplayUntilEndDate,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCnCompetitionType aCompetitionType) {

		BCcgCompetitionOverviewEOMetadata competitionOverviewMetadata = BCcgCompetitionOverviewEOMetadata.competitionOverview;
		HibernateQuery<BCcCompetitionOverviewEO> query = createDetachedQueryFrom(competitionOverviewMetadata);

		appendCompetitionQuery(
				query,
				competitionOverviewMetadata.competition,
				aDepartmentId,
				null,
				null,
				null,
				null,
				aDisplaySinceStartDate,
				aDisplaySinceEndDate,
				aDisplayUntilStartDate,
				aDisplayUntilEndDate,
				aCompetitionGroupType,
				aCompetitionType,
				null);

		List<BCcCompetitionOverviewEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public BCcCompetitionOverviewEO getCompetitionOverview(BCcDataId aCompetitionOverviewId, LockMode aLockMode) {
		BCcCompetitionOverviewEO competitionOverviewEO = resolveData(BCcCompetitionOverviewEO.class, aCompetitionOverviewId, aLockMode);
		return competitionOverviewEO;
	}

	private void appendCompetitionQuery(
			HibernateQuery<?> aQuery,
			BCcgCompetitionEOMetadata aCompetitionMetadata,
			BCcDataId aDepartmentId,
			Date aEvaluationSinceStartDate,
			Date aEvaluationSinceEndDate,
			Date aEvaluationUntilStartDate,
			Date aEvaluationUntilEndDate,
			Date aDisplaySinceStartDate,
			Date aDisplaySinceEndDate,
			Date aDisplayUntilStartDate,
			Date aDisplayUntilEndDate,
			BCnCompetitionGroupType aCompetitionGroupType,
			BCnCompetitionType aCompetitionType,
			BCnLotteryType aLotteryType) {

		if (aDepartmentId != null) {
			aQuery.where(aCompetitionMetadata.department.departmentId.eq(aDepartmentId));
		}
		if (aEvaluationSinceStartDate != null || aEvaluationSinceEndDate != null) {
			aQuery.where(aCompetitionMetadata.evaluationSince.between(aEvaluationSinceStartDate, aEvaluationSinceEndDate));
		}

		if (aEvaluationUntilStartDate != null || aEvaluationUntilEndDate != null) {
			aQuery.where(aCompetitionMetadata.evaluationUntil.between(aEvaluationUntilStartDate, aEvaluationUntilEndDate));
		}
		if (aDisplaySinceStartDate != null || aDisplaySinceEndDate != null) {
			aQuery.where(aCompetitionMetadata.displaySince.between(aDisplaySinceStartDate, aDisplaySinceEndDate));
		}
		if (aDisplayUntilStartDate != null || aDisplayUntilEndDate != null) {
			aQuery.where(aCompetitionMetadata.displayUntil.between(aDisplayUntilStartDate, aDisplayUntilEndDate));
		}

		if (aCompetitionGroupType != null) {
			BCnCompetitionType[] locCompetitionTypes = BCnCompetitionType.findItems(aCompetitionGroupType);
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aCompetitionMetadata.competitionType, locCompetitionTypes, false));
		}

		if (aCompetitionType != null) {
			aQuery.where(aCompetitionMetadata.competitionType.eq(aCompetitionType));
		}

		if (aLotteryType != null) {
			BCcgLotterySaleEvaluationGroupEOMetadata lotterySaleEvaluationGroupMetadata =
					BCcgLotterySaleEvaluationGroupEOMetadata.lotterySaleEvaluationGroup;

			HibernateQuery<BCcLotterySaleEvaluationGroupEO> subQuery = createDetachedQueryFrom(lotterySaleEvaluationGroupMetadata);

			subQuery.where(lotterySaleEvaluationGroupMetadata.lottery.lotteryType.eq(aLotteryType));
			subQuery.where(lotterySaleEvaluationGroupMetadata.saleEvaluationGroup.salesCompetition.competitionId.eq(aCompetitionMetadata.competitionId));

			subQuery.select(lotterySaleEvaluationGroupMetadata.lotterySaleEvaluationGroupId);

			aQuery.where(subQuery.exists());
		}
	}

}
