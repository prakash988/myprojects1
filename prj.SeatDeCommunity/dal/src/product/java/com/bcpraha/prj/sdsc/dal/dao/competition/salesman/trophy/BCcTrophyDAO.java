package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophySaleEvaluationState;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSaleEvaluationGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotterySaleEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcEnhancedTrophySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcReplicaTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgEnhancedTrophySaleEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgReplicaTrophyStepEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgTrophyEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgTrophySaleEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgTrophySaleEvaluationGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcgSaleRegistrationEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcTrophyDAO}
 * </p>
 * <p>
 * Description: Trophy DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/12/2020 10:55
 */
@Repository
public class BCcTrophyDAO extends BCcCommonDAO implements BCiTrophyDAO {

	@Override
	public <T extends BCcTrophyEO> T getTrophy(Class<T> aTrophyClass, BCcDataId aTrophyId, LockMode aLockMode) {
		T trophyEO = resolveData(aTrophyClass, aTrophyId, aLockMode);
		return trophyEO;
	}

	@Override
	public BCcTrophyStepEO getTrophyStep(BCcDataId aTrophyStepId, LockMode aLockMode) {
		BCcTrophyStepEO trophyStepEO = resolveData(BCcTrophyStepEO.class, aTrophyStepId, aLockMode);
		return trophyStepEO;
	}

	@Override
	public List<BCcReplicaTrophyStepEO> getReplicaTrophyStepList(BCcDataId aReplicaTrophyId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgReplicaTrophyStepEOMetadata metadata = BCcgReplicaTrophyStepEOMetadata.replicaTrophyStep;
		HibernateQuery<BCcReplicaTrophyStepEO> query = createDetachedQueryFrom(metadata);

		if (aSalesmanIdCollection != null) {
			query.where(metadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}
		if (aReplicaTrophyId != null) {
			query.where(metadata.replicaTrophy.trophyId.eq(aReplicaTrophyId));
		}

		List<BCcReplicaTrophyStepEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcTrophySaleEvaluationGroupEO getTrophySaleEvaluationGroup(BCcDataId aTrophySaleEvaluationGroupId, LockMode aLockMode) {
		BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroupEO = resolveData(
				BCcTrophySaleEvaluationGroupEO.class, aTrophySaleEvaluationGroupId, aLockMode);
		return trophySaleEvaluationGroupEO;
	}

	@Override
	public List<BCcTrophySaleEvaluationGroupEO> getTrophySaleEvaluationGroupList(BCcDataId[] aTrophySaleEvaluationGroupIds) {
		BCcgTrophySaleEvaluationGroupEOMetadata metadata = BCcgTrophySaleEvaluationGroupEOMetadata.trophySaleEvaluationGroup;
		HibernateQuery<BCcTrophySaleEvaluationGroupEO> query = createDetachedQueryFrom(metadata);

		if (aTrophySaleEvaluationGroupIds != null) {
			query.where(metadata.trophySaleEvaluationGroupId.in(aTrophySaleEvaluationGroupIds, true));
		}

		List<BCcTrophySaleEvaluationGroupEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcTrophyEvaluationEO getTrophyEvaluation(BCcDataId aTrophyEvaluationId, LockMode aLockMode) {
		BCcTrophyEvaluationEO trophyEvaluationEO = resolveData(BCcTrophyEvaluationEO.class, aTrophyEvaluationId, aLockMode);
		return trophyEvaluationEO;
	}

	@Override
	public BCcTrophyEvaluationEO insertTrophyEvaluation(BCcTrophyEvaluationEO aTrophyEvaluationEO) {
		BCcTrophyEvaluationEO trophyEvaluationEO = insertData(aTrophyEvaluationEO, true);
		return trophyEvaluationEO;
	}

	@Override
	public void deleteTrophyEvaluation(BCcTrophyEvaluationEO aTrophyEvaluationEO) {
		deleteData(aTrophyEvaluationEO);
	}

	@Override
	public List<BCcTrophyEvaluationEO> getTrophyEvaluationList(
			BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {

		BCcgTrophyEvaluationEOMetadata metadata = BCcgTrophyEvaluationEOMetadata.trophyEvaluation;
		HibernateQuery<BCcTrophyEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aTrophySaleEvaluationGroupId != null) {
			query.where(metadata.trophySaleEvaluationGroup.trophySaleEvaluationGroupId.eq(aTrophySaleEvaluationGroupId));
		}
		if (aSalesmanIdCollection != null) {
			query.where(metadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}

		List<BCcTrophyEvaluationEO> trophyEvaluationList = findAll(query);
		return trophyEvaluationList;
	}

	@Override
	public Integer getTrophyEvaluationCount(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCcDataId aTrophyStepId,
			BCcDataId aSalesmanId,
			Collection<BCcDataId> aExcludedSalesmanIdCollection) {

		BCcgTrophyEvaluationEOMetadata metadata = BCcgTrophyEvaluationEOMetadata.trophyEvaluation;
		HibernateQuery<BCcTrophyEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aTrophySaleEvaluationGroupId != null) {
			query.where(metadata.trophySaleEvaluationGroup.trophySaleEvaluationGroupId.eq(aTrophySaleEvaluationGroupId));
		}
		if (aTrophyStepId != null) {
			query.where(metadata.trophyStep.trophyStepId.eq(aTrophyStepId));
		}
		if (aSalesmanId != null) {
			query.where(metadata.salesman.salesmanId.eq(aSalesmanId));
		}
		if (aExcludedSalesmanIdCollection != null) {
			query.where(metadata.salesman.salesmanId.notIn(aExcludedSalesmanIdCollection));
		}

		Long count = getCount(query);
		return count.intValue();
	}

	@Override
	public Integer resolveTrophyCoins(
			BCcDataId aTrophySaleEvaluationGroupId, BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {

		BCcgTrophyEvaluationEOMetadata metadata = BCcgTrophyEvaluationEOMetadata.trophyEvaluation;
		HibernateQuery<BCcTrophyEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aTrophySaleEvaluationGroupId != null) {
			query.where(metadata.trophySaleEvaluationGroup.trophySaleEvaluationGroupId.eq(aTrophySaleEvaluationGroupId));
		}
		if (aLotterySaleEvaluationGroupId != null) {
			query.where(metadata.trophySaleEvaluationGroup.lotterySaleEvaluationGroup.lotterySaleEvaluationGroupId.eq(
					aLotterySaleEvaluationGroupId));
		}
		if (aSalesmanIdCollection != null) {
			query.where(metadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}

		Integer coinCount = findUniqueByQuery(query.select(metadata.coins.sum()), false);
		return coinCount;
	}

	@Override
	public Integer resolveTrophyLotteryTickets(BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgTrophyEvaluationEOMetadata metadata = BCcgTrophyEvaluationEOMetadata.trophyEvaluation;
		HibernateQuery<BCcTrophyEvaluationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.trophySaleEvaluationGroup.lotterySaleEvaluationGroup.lotterySaleEvaluationGroupId.eq(
				aLotterySaleEvaluationGroupId));

		query.where(metadata.salesman.salesmanId.in(aSalesmanIdCollection, false));

		Integer lotteryTicketCount = findUniqueByQuery(query.select(metadata.lotteryTickets.sum()), false);
		return lotteryTicketCount;
	}

	@Override
	public Integer resolveTrophyLotteryTickets(BCcDataId aTrophySaleEvaluationGroupId) {
		BCcgTrophyEvaluationEOMetadata metadata = BCcgTrophyEvaluationEOMetadata.trophyEvaluation;
		HibernateQuery<BCcTrophyEvaluationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.trophySaleEvaluationGroup.trophySaleEvaluationGroupId.eq(aTrophySaleEvaluationGroupId));

		Integer lotteryTicketCount = findUniqueByQuery(query.select(metadata.lotteryTickets.sum()), false);
		return lotteryTicketCount;
	}

	@Override
	public BCcTrophySaleEvaluationEO getTrophySaleEvaluation(BCcDataId aTrophySaleEvaluationId, LockMode aLockMode) {
		BCcTrophySaleEvaluationEO trophySaleEvaluationEO = resolveData(BCcTrophySaleEvaluationEO.class, aTrophySaleEvaluationId, aLockMode);
		return trophySaleEvaluationEO;
	}

	@Override
	public BCcTrophySaleEvaluationEO insertTrophySaleEvaluation(BCcTrophySaleEvaluationEO aTrophySaleEvaluationEO) {
		BCcTrophySaleEvaluationEO trophySaleEvaluationEO = insertData(aTrophySaleEvaluationEO, true);
		return trophySaleEvaluationEO;
	}

	@Override
	public void deleteTrophySaleEvaluation(BCcTrophySaleEvaluationEO aTrophySaleEvaluationEO) {
		deleteData(aTrophySaleEvaluationEO);
	}

	@Override
	public List<BCcTrophySaleEvaluationEO> getTrophySaleEvaluationList(BCcDataId aSaleRegistrationId) {
		BCcgTrophySaleEvaluationEOMetadata metadata = BCcgTrophySaleEvaluationEOMetadata.trophySaleEvaluation;
		HibernateQuery<BCcTrophySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aSaleRegistrationId != null) {
			query.where(metadata.saleEvaluation.saleRegistration.saleRegistrationId.eq(aSaleRegistrationId));
		}

		List<BCcTrophySaleEvaluationEO> trophySaleEvaluationList = findAll(query);
		return trophySaleEvaluationList;
	}

	@Override
	public Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> resolveTrophySaleEvaluationMap(
			BCcDataId aSaleRegistrationId, BCcDataId[] aSalesCompetitionIds) {

		if (aSaleRegistrationId == null) {
			throw new IllegalArgumentException("The sale registration id cant be null");
		}

		List<BCcTrophySaleEvaluationEO> trophySaleEvaluationList = resolveTrophySaleEvaluationList(aSaleRegistrationId, aSalesCompetitionIds);
		if (trophySaleEvaluationList.isEmpty()) {
			return Collections.emptyMap();
		}

		Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> trophySaleEvaluationMap = new HashMap<>();
		for (BCcTrophySaleEvaluationEO trophySaleEvaluationEO : trophySaleEvaluationList) {
			BCcDataId locSaleEvaluationId = trophySaleEvaluationEO.getSaleEvaluationId();

			List<BCcTrophySaleEvaluationEO> list = trophySaleEvaluationMap.computeIfAbsent(locSaleEvaluationId, k -> new ArrayList<>());
			list.add(trophySaleEvaluationEO);
		}

		return trophySaleEvaluationMap;

	}

	private List<BCcTrophySaleEvaluationEO> resolveTrophySaleEvaluationList(
			BCcDataId aSaleRegistrationId, BCcDataId[] aSalesCompetitionIds) {

		BCcgTrophySaleEvaluationEOMetadata metadata = BCcgTrophySaleEvaluationEOMetadata.trophySaleEvaluation;
		HibernateQuery<BCcTrophySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aSaleRegistrationId != null) {
			query.where(metadata.saleEvaluation.saleRegistration.saleRegistrationId.eq(aSaleRegistrationId));
		}

		if (aSalesCompetitionIds != null) {
			BCcgSaleEvaluationGroupEOMetadata salesEvaluationGroupMetadata = BCcgSaleEvaluationGroupEOMetadata.saleEvaluationGroup;
			query.innerJoin(metadata.saleEvaluation.saleEvaluationGroup, salesEvaluationGroupMetadata);
			query.where(salesEvaluationGroupMetadata.salesCompetition.competitionId.in(aSalesCompetitionIds, true));
		}

		List<BCcTrophySaleEvaluationEO> trophySaleEvaluationList = findAll(query);
		return trophySaleEvaluationList;
	}

	@Override
	public Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> getFrozenTrophySaleEvaluationMap(
			String aCommissionNumber, Integer aCommissionYear, BCcDataId aSalesmanId) {

		BCcgTrophySaleEvaluationEOMetadata metadata = BCcgTrophySaleEvaluationEOMetadata.trophySaleEvaluation;
		HibernateQuery<BCcTrophySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.trophySaleEvaluationState.eq(BCnTrophySaleEvaluationState.FROZEN));

		if (aCommissionNumber != null) {
			query.where(metadata.originalCommissionNumber.eq(aCommissionNumber));
		}
		if (aCommissionYear != null) {
			query.where(metadata.originalCommissionYear.eq(aCommissionYear));
		}
		if (aSalesmanId != null) {
			query.where(metadata.salesman.salesmanId.eq(aSalesmanId));
		}

		List<BCcTrophySaleEvaluationEO> trophySaleEvaluationList = findAll(query);

		Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> trophySaleEvaluationMap = trophySaleEvaluationList.stream()
				.collect(Collectors.groupingBy(e -> e.getTrophySaleEvaluationGroup().getTrophySaleEvaluationGroupId(), Collectors.toList()));

		return trophySaleEvaluationMap;
	}

	@Override
	public List<BCcEnhancedTrophySaleEvaluationEO> getEnhancedTrophySaleEvaluationList(
			BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {

		BCcgEnhancedTrophySaleEvaluationEOMetadata metadata = BCcgEnhancedTrophySaleEvaluationEOMetadata.enhancedTrophySaleEvaluation;
		HibernateQuery<BCcEnhancedTrophySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		appendEnhancedTrophySaleEvaluationQuery(query, aTrophySaleEvaluationGroupId, aSalesmanIdCollection, metadata);

		List<BCcEnhancedTrophySaleEvaluationEO> list = findAll(query);
		return list;
	}

	@Override
	public Long getEnhancedTrophySaleEvaluationCount(BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgEnhancedTrophySaleEvaluationEOMetadata metadata = BCcgEnhancedTrophySaleEvaluationEOMetadata.enhancedTrophySaleEvaluation;
		HibernateQuery<BCcEnhancedTrophySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		appendEnhancedTrophySaleEvaluationQuery(query, aTrophySaleEvaluationGroupId, aSalesmanIdCollection, metadata);

		Long count = getCount(query);
		return count;
	}

	@Override
	public Integer resolveTrophySaleEvaluationPointCount(
			BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {

		BCcgEnhancedTrophySaleEvaluationEOMetadata metadata = BCcgEnhancedTrophySaleEvaluationEOMetadata.enhancedTrophySaleEvaluation;
		HibernateQuery<BCcEnhancedTrophySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		appendEnhancedTrophySaleEvaluationQuery(query, aTrophySaleEvaluationGroupId, aSalesmanIdCollection, metadata);

		Integer result = findUniqueByQuery(query.select(metadata.points.sum()), false);
		return result;
	}

	@Override
	public Integer resolveTrophySaleEvaluationCoinCount(BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgEnhancedTrophySaleEvaluationEOMetadata metadata = BCcgEnhancedTrophySaleEvaluationEOMetadata.enhancedTrophySaleEvaluation;
		HibernateQuery<BCcEnhancedTrophySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		appendEnhancedTrophySaleEvaluationQuery(query, aTrophySaleEvaluationGroupId, aSalesmanIdCollection, metadata);

		Integer result = findUniqueByQuery(query.select(metadata.coins.sum()), false);
		return result;
	}

	@Override
	public Integer resolveLotterySaleEvaluationLotteryTicketCount(
			BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {

		BCcgLotterySaleEvaluationEOMetadata lotterySaleEvaluationMetadata = BCcgLotterySaleEvaluationEOMetadata.lotterySaleEvaluation;
		HibernateQuery<BCcLotterySaleEvaluationEO> query = createDetachedQueryFrom(lotterySaleEvaluationMetadata);

		BCcgSaleRegistrationEOMetadata saleRegistrationMetadata = BCcgSaleRegistrationEOMetadata.saleRegistration;
		query.innerJoin(lotterySaleEvaluationMetadata.saleEvaluation.saleRegistration, saleRegistrationMetadata);

		query.where(lotterySaleEvaluationMetadata.lotterySaleEvaluationGroup.lotterySaleEvaluationGroupId.eq(aLotterySaleEvaluationGroupId));
		query.where(saleRegistrationMetadata.salesman.salesmanId.in(aSalesmanIdCollection, false));

		if (aTrophySaleEvaluationGroupId != null) {
			/* For FROZEN state the lottery evaluations are already deleted... */
			BCcgTrophySaleEvaluationEOMetadata trophySaleEvaluationMetadata = BCcgTrophySaleEvaluationEOMetadata.trophySaleEvaluation;
			HibernateQuery<BCcTrophySaleEvaluationEO> subQuery = createDetachedQueryFrom(trophySaleEvaluationMetadata);

			subQuery.select(trophySaleEvaluationMetadata.trophySaleEvaluationId);

			subQuery.where(trophySaleEvaluationMetadata.trophySaleEvaluationGroup.trophySaleEvaluationGroupId.eq(aTrophySaleEvaluationGroupId));
			subQuery.where(trophySaleEvaluationMetadata.saleEvaluation.saleRegistration.saleRegistrationId.eq(saleRegistrationMetadata.saleRegistrationId));

			query.where(subQuery.exists());
		}

		Integer result = findUniqueByQuery(query.select(lotterySaleEvaluationMetadata.lotteryTickets.sum()), false);
		return result;
	}

	@Override
	public Integer resolveTrophySaleEvaluationLotteryTicketCount(
			BCcDataId aTrophySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgEnhancedTrophySaleEvaluationEOMetadata metadata = BCcgEnhancedTrophySaleEvaluationEOMetadata.enhancedTrophySaleEvaluation;
		HibernateQuery<BCcEnhancedTrophySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		appendEnhancedTrophySaleEvaluationQuery(query, aTrophySaleEvaluationGroupId, aSalesmanIdCollection, metadata);

		Integer result = findUniqueByQuery(query.select(metadata.lotteryTickets.sum()), false);
		return result;
	}

	private void appendEnhancedTrophySaleEvaluationQuery(
			HibernateQuery<BCcEnhancedTrophySaleEvaluationEO> aQuery,
			BCcDataId aTrophySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcgEnhancedTrophySaleEvaluationEOMetadata aMetadata) {

		if (aTrophySaleEvaluationGroupId != null) {
			aQuery.where(aMetadata.trophySaleEvaluationGroup.trophySaleEvaluationGroupId.eq(aTrophySaleEvaluationGroupId));
		}

		if (aSalesmanIdCollection != null) {
			aQuery.where(aMetadata.salesmanId.in(aSalesmanIdCollection, false));
		}
	}
}
