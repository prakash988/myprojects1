package com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery;

import ext.java.lang.IntegerMetadata;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSaleEvaluationGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcExtraLotteryTicketDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcExtraLotteryTicketEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawStrategyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionOptionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterValueEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryRestrictionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgExtraLotteryTicketEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryDrawEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryDrawStrategyEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeCategoryEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryPrizeParameterValueEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotteryRestrictionEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotterySaleEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcgLotterySaleEvaluationGroupEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcgTrophySaleEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcgSaleRegistrationEOMetadata;
import com.querydsl.core.Tuple;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcLotteryDAO}
 * </p>
 * <p>
 * Description: Lottery DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29/12/2020 19:48
 */
@Repository
public class BCcLotteryDAO extends BCcCommonDAO implements BCiLotteryDAO {

	@Override
	public boolean resolveLotteryExist(BCcDataId aCompetitionId, BCnLotteryType aLotteryType) {
		BCcgLotterySaleEvaluationGroupEOMetadata metadata = BCcgLotterySaleEvaluationGroupEOMetadata.lotterySaleEvaluationGroup;
		HibernateQuery<BCcLotterySaleEvaluationGroupEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.saleEvaluationGroup.salesCompetition.competitionId.eq(aCompetitionId));

		if (aLotteryType != null) {
			query.where(metadata.lottery.lotteryType.eq(aLotteryType));
		}

		Long count = getCount(query);
		return count.intValue() > 0;
	}

	@Override
	public BCcLotterySaleEvaluationGroupEO getLotterySaleEvaluationGroup(BCcDataId aLotterySaleEvaluationGroupId, LockMode aLockMode) {
		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = resolveData(
				BCcLotterySaleEvaluationGroupEO.class, aLotterySaleEvaluationGroupId, aLockMode);
		return lotterySaleEvaluationGroupEO;
	}

	@Override
	public List<BCcLotterySaleEvaluationGroupEO> getLotterySaleEvaluationGroupList(BCcDataId[] aLotterySaleEvaluationGroupIds) {
		BCcgLotterySaleEvaluationGroupEOMetadata metadata = BCcgLotterySaleEvaluationGroupEOMetadata.lotterySaleEvaluationGroup;
		HibernateQuery<BCcLotterySaleEvaluationGroupEO> query = createDetachedQueryFrom(metadata);

		if (aLotterySaleEvaluationGroupIds != null) {
			query.where(metadata.lotterySaleEvaluationGroupId.in(aLotterySaleEvaluationGroupIds, true));
		}

		List<BCcLotterySaleEvaluationGroupEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcLotterySaleEvaluationEO getLotterySaleEvaluation(BCcDataId aLotterySaleEvaluationId, LockMode aLockMode) {
		BCcLotterySaleEvaluationEO lotterySaleEvaluationEO = resolveData(BCcLotterySaleEvaluationEO.class, aLotterySaleEvaluationId, aLockMode);
		return lotterySaleEvaluationEO;
	}

	@Override
	public BCcLotterySaleEvaluationEO insertLotterySaleEvaluation(BCcLotterySaleEvaluationEO aLotterySaleEvaluationEO) {
		BCcLotterySaleEvaluationEO lotterySaleEvaluationEO = insertData(aLotterySaleEvaluationEO, true);
		return lotterySaleEvaluationEO;
	}

	@Override
	public void deleteLotterySaleEvaluation(BCcLotterySaleEvaluationEO aLotterySaleEvaluationEO) {
		deleteData(aLotterySaleEvaluationEO);
	}

	@Override
	public List<BCcLotterySaleEvaluationEO> getLotterySaleEvaluationList(BCcDataId aSaleRegistrationId) {
		BCcgLotterySaleEvaluationEOMetadata metadata = BCcgLotterySaleEvaluationEOMetadata.lotterySaleEvaluation;
		HibernateQuery<BCcLotterySaleEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aSaleRegistrationId != null) {
			query.where(metadata.saleEvaluation.saleRegistration.saleRegistrationId.eq(aSaleRegistrationId));
		}

		List<BCcLotterySaleEvaluationEO> lotterySaleEvaluationList = findAll(query);
		return lotterySaleEvaluationList;
	}

	@Override
	public Map<BCcDataId, List<BCcLotterySaleEvaluationEO>> resolveLotterySaleEvaluationMap(
			BCcDataId aSaleRegistrationId, BCcDataId[] aSalesCompetitionIds) {

		List<BCcLotterySaleEvaluationEO> lotterySaleEvaluationList = resolveLotterySaleEvaluationList(
				aSaleRegistrationId, aSalesCompetitionIds);
		if (lotterySaleEvaluationList.isEmpty()) {
			return Collections.emptyMap();
		}

		Map<BCcDataId, List<BCcLotterySaleEvaluationEO>> lotterySaleEvaluationMap = new HashMap<>();
		for (BCcLotterySaleEvaluationEO lotterySaleEvaluationEO : lotterySaleEvaluationList) {
			BCcDataId saleEvaluationId = lotterySaleEvaluationEO.getSaleEvaluationId();

			List<BCcLotterySaleEvaluationEO> list = lotterySaleEvaluationMap.computeIfAbsent(saleEvaluationId, k -> new ArrayList<>());
			list.add(lotterySaleEvaluationEO);
		}

		return lotterySaleEvaluationMap;
	}

	private List<BCcLotterySaleEvaluationEO> resolveLotterySaleEvaluationList(
			BCcDataId aSaleRegistrationId, BCcDataId[] aSalesCompetitionIds) {

		BCcgLotterySaleEvaluationEOMetadata lotterySaleEvaluationMetadata = BCcgLotterySaleEvaluationEOMetadata.lotterySaleEvaluation;
		HibernateQuery<BCcLotterySaleEvaluationEO> query = createDetachedQueryFrom(lotterySaleEvaluationMetadata);

		if (aSaleRegistrationId != null) {
			query.where(lotterySaleEvaluationMetadata.saleEvaluation.saleRegistration.saleRegistrationId.eq(aSaleRegistrationId));
		}

		if (aSalesCompetitionIds != null) {
			BCcgSaleEvaluationGroupEOMetadata saleEvaluationGroupMetadata = BCcgSaleEvaluationGroupEOMetadata.saleEvaluationGroup;
			query.innerJoin(lotterySaleEvaluationMetadata.saleEvaluation.saleEvaluationGroup, saleEvaluationGroupMetadata);

			query.where(saleEvaluationGroupMetadata.salesCompetition.competitionId.in(aSalesCompetitionIds, true));
		}

		List<BCcLotterySaleEvaluationEO> lotterySaleEvaluationList = findAll(query);
		return lotterySaleEvaluationList;
	}

	@Override
	public Integer resolveLotterySaleEvaluationCoinCount(
			BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgLotterySaleEvaluationEOMetadata lotterySaleEvaluationMetadata = BCcgLotterySaleEvaluationEOMetadata.lotterySaleEvaluation;

		Integer coinCount = resolveLotterySaleEvaluationPropertyCount(
				aLotterySaleEvaluationGroupId,
				null,
				aSalesmanIdCollection,
				lotterySaleEvaluationMetadata,
				lotterySaleEvaluationMetadata.coins);

		return coinCount;
	}

	@Override
	public Integer resolveLotterySaleEvaluationLotteryTicketCount(
			BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgLotterySaleEvaluationEOMetadata lotterySaleEvaluationMetadata = BCcgLotterySaleEvaluationEOMetadata.lotterySaleEvaluation;

		Integer lotteryTicketCount = resolveLotterySaleEvaluationPropertyCount(
				aLotterySaleEvaluationGroupId,
				null,
				aSalesmanIdCollection,
				lotterySaleEvaluationMetadata,
				lotterySaleEvaluationMetadata.lotteryTickets);

		return lotteryTicketCount;
	}

	/**
	 * Resolves the lottery sale evaluation property count
	 *
	 * @param aLotterySaleEvaluationGroupId the identifier of the lottery sale evaluation group
	 * @param aTrophySaleEvaluationGroupId the identifier of the trophy sale evaluation group
	 * @param aSalesmanIdCollection the identifier of the salesman
	 * @param aLotterySaleEvaluationFieldMetadata the field metadata
	 * @return count
	 */
	private Integer resolveLotterySaleEvaluationPropertyCount(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aTrophySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcgLotterySaleEvaluationEOMetadata aLotterySaleEvaluationMetadata,
			IntegerMetadata aLotterySaleEvaluationFieldMetadata) {

		HibernateQuery<BCcLotterySaleEvaluationEO> query = createDetachedQueryFrom(aLotterySaleEvaluationMetadata);

		BCcgSaleRegistrationEOMetadata saleRegistrationMetadata = BCcgSaleRegistrationEOMetadata.saleRegistration;
		query.innerJoin(aLotterySaleEvaluationMetadata.saleEvaluation.saleRegistration, saleRegistrationMetadata);

		query.where(aLotterySaleEvaluationMetadata.lotterySaleEvaluationGroup.lotterySaleEvaluationGroupId.eq(aLotterySaleEvaluationGroupId));

		if (aSalesmanIdCollection != null) {
			query.where(saleRegistrationMetadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}

		if (aTrophySaleEvaluationGroupId != null) {
			BCcgTrophySaleEvaluationEOMetadata trophySaleEvaluationMetadata = BCcgTrophySaleEvaluationEOMetadata.trophySaleEvaluation;
			HibernateQuery<BCcTrophySaleEvaluationEO> subQuery = createDetachedQueryFrom(trophySaleEvaluationMetadata);

			subQuery.select(trophySaleEvaluationMetadata.trophySaleEvaluationId);

			subQuery.where(trophySaleEvaluationMetadata.trophySaleEvaluationGroup.trophySaleEvaluationGroupId.eq(aTrophySaleEvaluationGroupId));
			subQuery.where(
					trophySaleEvaluationMetadata.saleEvaluation.saleRegistration.saleRegistrationId.eq(saleRegistrationMetadata.saleRegistrationId));

			query.where(subQuery.exists());
		}

		Integer value = findUniqueByQuery(query.select(aLotterySaleEvaluationFieldMetadata.sum()), false);
		return value;
	}

	@Override
	public BCcLotteryEO getLottery(BCcDataId aLotteryId, LockMode aLockMode) {
		BCcLotteryEO lotteryEO = resolveData(BCcLotteryEO.class, aLotteryId, aLockMode);
		return lotteryEO;
	}

	@Override
	public BCcLotteryPeriodEO getLotteryPeriod(BCcDataId aLotteryPeriodId, LockMode aLockMode) {
		BCcLotteryPeriodEO lotteryPeriodEO = resolveData(BCcLotteryPeriodEO.class, aLotteryPeriodId, aLockMode);
		return lotteryPeriodEO;
	}

	@Override
	public BCcLotteryPeriodEO insertLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriodEO) {
		BCcLotteryPeriodEO lotteryPeriodEO = insertData(aLotteryPeriodEO, false);
		lotteryPeriodEO.getLottery().getLotteryPeriodCollection().add(lotteryPeriodEO);
		return lotteryPeriodEO;
	}

	@Override
	public void deleteLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriodEO) {
		deleteLotteryDraws(aLotteryPeriodEO.getLotteryPeriodId(), null);
		deleteLotteryRestrictions(aLotteryPeriodEO.getLotteryPeriodId(), null);

		aLotteryPeriodEO.getLottery().getLotteryPeriodCollection().remove(aLotteryPeriodEO);
		deleteData(aLotteryPeriodEO);
	}

	@Override
	public BCcLotteryEvaluationEO findLotteryEvaluation(BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aSalesmanId) {
		BCcgLotteryEvaluationEOMetadata metadata = BCcgLotteryEvaluationEOMetadata.lotteryEvaluation;
		HibernateQuery<BCcLotteryEvaluationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.lotterySaleEvaluationGroup.lotterySaleEvaluationGroupId.eq(aLotterySaleEvaluationGroupId));
		query.where(metadata.salesman.salesmanId.eq(aSalesmanId));

		BCcLotteryEvaluationEO lotteryEvaluationEO = findUniqueByQuery(query, false);
		return lotteryEvaluationEO;
	}

	@Override
	public BCcLotteryEvaluationEO insertLotteryEvaluation(BCcLotteryEvaluationEO aLotteryEvaluationEO) {
		BCcLotteryEvaluationEO lotteryEvaluationEO = insertData(aLotteryEvaluationEO, true);
		return lotteryEvaluationEO;
	}

	@Override
	public void deleteLotteryEvaluation(BCcLotteryEvaluationEO aLotteryEvaluationEO) {
		deleteData(aLotteryEvaluationEO);
	}

	@Override
	public List<BCcLotteryEvaluationEO> getLotteryEvaluationList(
			BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {

		BCcgLotteryEvaluationEOMetadata metadata = BCcgLotteryEvaluationEOMetadata.lotteryEvaluation;
		HibernateQuery<BCcLotteryEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aLotterySaleEvaluationGroupId != null) {
			query.where(metadata.lotterySaleEvaluationGroup.lotterySaleEvaluationGroupId.eq(aLotterySaleEvaluationGroupId));
		}
		if (aSalesmanIdCollection != null) {
			query.where(metadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}

		List<BCcLotteryEvaluationEO> list = findAll(query);
		return list;
	}

	@Override
	public Integer resolveLotteryEvaluationCoinCount(BCcDataId aLotteryId, Collection<BCcDataId> aExcludedSalesmanIdCollection) {
		BCcgLotteryEvaluationEOMetadata metadata = BCcgLotteryEvaluationEOMetadata.lotteryEvaluation;
		HibernateQuery<BCcLotteryEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryId != null) {
			query.where(metadata.lotterySaleEvaluationGroup.lottery.lotteryId.eq(aLotteryId));
		}
		if (aExcludedSalesmanIdCollection != null && !aExcludedSalesmanIdCollection.isEmpty()) {
			query.where(metadata.salesman.salesmanId.notIn(aExcludedSalesmanIdCollection));
		}

		Integer value = findUniqueByQuery(query.select(metadata.coins.sum()), false);
		return value;
	}

	@Override
	public Map<BCcDataId, Integer> resolveSalesmanLotteryEvaluationCoinCountMap(BCcDataId aLotteryId) {
		BCcgLotteryEvaluationEOMetadata metadata = BCcgLotteryEvaluationEOMetadata.lotteryEvaluation;
		HibernateQuery<BCcLotteryEvaluationEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryId != null) {
			query.where(metadata.lotterySaleEvaluationGroup.lottery.lotteryId.eq(aLotteryId));
		}

		Map<BCcDataId, Integer> map = getAsKeyValueProjection(query, metadata.salesman.salesmanId, metadata.coins.sum());

		return map;
	}

	@Override
	public <T extends BCcExtraLotteryTicketDefinitionEO> T getExtraLotteryTicketDefinition(
			Class<T> aExtraLotteryTicketDefinitionClass, BCcDataId aExtraLotteryTicketDefinitionId, LockMode aLockMode) {

		T extraLotteryTicketDefinitionEO = resolveData(aExtraLotteryTicketDefinitionClass, aExtraLotteryTicketDefinitionId, aLockMode);
		return extraLotteryTicketDefinitionEO;
	}

	@Override
	public BCcExtraLotteryTicketEvaluationEO findExtraLotteryTicketEvaluation(
			BCcDataId aExtraLotteryTicketDefinitionId, BCcDataId aSalesmanId) {

		BCcgExtraLotteryTicketEvaluationEOMetadata metadata = BCcgExtraLotteryTicketEvaluationEOMetadata.extraLotteryTicketEvaluation;
		HibernateQuery<BCcExtraLotteryTicketEvaluationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.extraLotteryTicketDefinition.extraLotteryTicketDefinitionId.eq(aExtraLotteryTicketDefinitionId));
		query.where(metadata.salesman.salesmanId.eq(aSalesmanId));

		BCcExtraLotteryTicketEvaluationEO extraLotteryTicketEvaluationEO = findUniqueByQuery(query, false);
		return extraLotteryTicketEvaluationEO;
	}

	@Override
	public BCcExtraLotteryTicketEvaluationEO insertExtraLotteryTicketEvaluation(
			BCcExtraLotteryTicketEvaluationEO aExtraLotteryTicketEvaluationEO) {

		BCcExtraLotteryTicketEvaluationEO extraLotteryTicketEvaluationEO = insertData(aExtraLotteryTicketEvaluationEO, true);
		return extraLotteryTicketEvaluationEO;
	}

	@Override
	public Integer resolveExtraCoinCount(BCcDataId aExtraLotteryTicketDefinitionId, BCcDataId aSalesmanId) {
		BCcgExtraLotteryTicketEvaluationEOMetadata metadata = BCcgExtraLotteryTicketEvaluationEOMetadata.extraLotteryTicketEvaluation;
		HibernateQuery<BCcExtraLotteryTicketEvaluationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.extraLotteryTicketDefinition.extraLotteryTicketDefinitionId.eq(aExtraLotteryTicketDefinitionId));
		query.where(metadata.salesman.salesmanId.eq(aSalesmanId));

		Integer result = findUniqueByQuery(query.select(metadata.coins.sum()), false);
		return result;
	}

	@Override
	public Integer resolveExtraCoinTotalCount(BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgExtraLotteryTicketEvaluationEOMetadata metadata = BCcgExtraLotteryTicketEvaluationEOMetadata.extraLotteryTicketEvaluation;

		Integer coinCount = resolveExtraLotteryTicketTotalPropertyCount(
				aLotterySaleEvaluationGroupId,
				aSalesmanIdCollection,
				metadata,
				metadata.coins);
		return coinCount;
	}

	@Override
	public Integer resolveExtraLotteryTicketTotalCount(BCcDataId aLotterySaleEvaluationGroupId, Collection<BCcDataId> aSalesmanIdCollection) {
		BCcgExtraLotteryTicketEvaluationEOMetadata metadata = BCcgExtraLotteryTicketEvaluationEOMetadata.extraLotteryTicketEvaluation;
		Integer lotteryTicketCount = resolveExtraLotteryTicketTotalPropertyCount(
				aLotterySaleEvaluationGroupId,
				aSalesmanIdCollection,
				metadata,
				metadata.lotteryTickets);
		return lotteryTicketCount;
	}

	/**
	 * Resolves the extra lottery ticket total property count
	 *
	 * @param aLotterySaleEvaluationGroupId the identifier of the lottery sale evaluation group
	 * @param aSalesmanIdCollection the collection of the salesman identifiers
	 * @param aExtraLotteryTicketEvaluationFieldMetadata the field metadata
	 * @return count
	 */
	private Integer resolveExtraLotteryTicketTotalPropertyCount(
			BCcDataId aLotterySaleEvaluationGroupId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcgExtraLotteryTicketEvaluationEOMetadata aExtraLotteryTicketEvaluationMetadata,
			IntegerMetadata aExtraLotteryTicketEvaluationFieldMetadata) {


		HibernateQuery<BCcExtraLotteryTicketEvaluationEO> query = createDetachedQueryFrom(aExtraLotteryTicketEvaluationMetadata);

		query.where(aExtraLotteryTicketEvaluationMetadata.extraLotteryTicketDefinition.lotterySaleEvaluationGroup.lotterySaleEvaluationGroupId.eq(
				aLotterySaleEvaluationGroupId));
		query.where(aExtraLotteryTicketEvaluationMetadata.salesman.salesmanId.in(aSalesmanIdCollection, false));

		Integer result = findUniqueByQuery(query.select(aExtraLotteryTicketEvaluationFieldMetadata.sum()), false);
		return result;
	}

	@Override
	public BCcLotteryDrawEO getLotteryDraw(BCcDataId aLotteryDrawId, LockMode aLockMode) {
		BCcLotteryDrawEO lotteryDrawEO = resolveData(BCcLotteryDrawEO.class, aLotteryDrawId, aLockMode);
		return lotteryDrawEO;
	}

	@Override
	public BCcLotteryDrawEO insertLotteryDraw(BCcLotteryDrawEO aLotteryDrawEO) {
		BCcLotteryDrawEO lotteryDrawEO = insertData(aLotteryDrawEO, true);
		return lotteryDrawEO;
	}

	@Override
	public void deleteLotteryDraw(BCcLotteryDrawEO aLotteryDrawEO) {
		deleteData(aLotteryDrawEO);
	}

	@Override
	public List<BCcLotteryDrawEO> resolveLotteryDrawList(
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCcDataId aLotteryPrizeId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates,
			boolean aOrderByDrawDate,
			Integer aStartIndex,
			Integer aRecordCount) {

		HibernateQuery<BCcLotteryDrawEO> query = createLotteryDrawQuery(
				aLotteryPeriodId, aLotteryPrizeCategoryId, aLotteryPrizeId, aSalesmanIdCollection, aDrawStates, null, null);
		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;

		if (aOrderByDrawDate) {
			query.orderBy(metadata.drawDate.asc());
		}
		else {
			query.orderBy(metadata.sortOrder.asc());
		}

		List<BCcLotteryDrawEO> locLotteryDrawList = findAll(query, aStartIndex, aRecordCount);
		return locLotteryDrawList;
	}

	@Override
	public Long getLotteryDrawCount(
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCcDataId aLotteryPrizeId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates,
			Date aStartDrawDate,
			Date aEndDrawDate) {

		HibernateQuery<BCcLotteryDrawEO> query = createLotteryDrawQuery(
				aLotteryPeriodId, aLotteryPrizeCategoryId, aLotteryPrizeId, aSalesmanIdCollection, aDrawStates, aStartDrawDate, aEndDrawDate);

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCcDataId> getLotteryDrawSalesmanIdList(
			BCcDataId aLotteryPeriodId, Boolean aNoPrize, BCnLotteryDrawState[] aDrawStates, Date aDrawStartDate, Date aDrawEndDate) {

		HibernateQuery<BCcLotteryDrawEO> query = createLotteryDrawQuery(
				aLotteryPeriodId, null, null, null, aDrawStates, aDrawStartDate, aDrawEndDate);
		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;

		if (aNoPrize != null) {
			query.where(metadata.noPrize.eq(aNoPrize));
		}

		List<BCcDataId> recordList = findAll(query.select(metadata.salesman.salesmanId).distinct());
		return recordList;
	}

	private HibernateQuery<BCcLotteryDrawEO> createLotteryDrawQuery(
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCcDataId aLotteryPrizeId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates,
			Date aStartDrawDate,
			Date aEndDrawDate) {

		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		addLotteryDrawQuery(query, metadata, aLotteryPeriodId, aSalesmanIdCollection, aDrawStates, aStartDrawDate, aEndDrawDate);

		if (aLotteryPrizeCategoryId != null) {
			query.where(metadata.lotteryPrizeCategory.lotteryPrizeCategoryId.eq(aLotteryPrizeCategoryId));
		}
		if (aLotteryPrizeId != null) {
			query.where(metadata.lotteryPrize.lotteryPrizeId.eq(aLotteryPrizeId));
		}

		return query;
	}

	@Override
	public Integer getUsedCoinCount(
			BCcDataId aLotteryId, Collection<BCcDataId> aExcludedSalesmanIdCollection, Date aDrawStartDate, Date aDrawEndDate) {

		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryId != null) {
			query.where(metadata.lotteryPeriod.lottery.lotteryId.eq(aLotteryId));
		}
		if (aExcludedSalesmanIdCollection != null) {
			query.where(metadata.salesman.salesmanId.in(aExcludedSalesmanIdCollection, true).not());
		}
		if (aDrawStartDate != null && aDrawEndDate != null) {
			query.where(metadata.drawDate.between(aDrawStartDate, aDrawEndDate));
		}

		Integer value = findUniqueByQuery(query.select(metadata.usedCoins.sum()), false);
		return value;
	}

	@Override
	public Map<Boolean, Integer> resolveUsedCoinCountMap(
			BCcDataId aLotteryId, Collection<BCcDataId> aSalesmanIdCollection, Date aStartDrawDate, Date aEndDrawDate) {

		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		appendLotteryDrawConditions(query, metadata, aLotteryId, aSalesmanIdCollection, aStartDrawDate, aEndDrawDate);

		Map<Boolean, Integer> usedCoinCountMap = buildCountMap(query.select(metadata.usedCoins.sum(), metadata.usedExtraCoins.sum()));

		return usedCoinCountMap;
	}

	@Override
	public Map<BCcDataId, Integer> resolveSalesmanUsedCoinCountMap(BCcDataId aLotteryId) {
		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryId != null) {
			query.where(metadata.lotteryPeriod.lottery.lotteryId.eq(aLotteryId));
		}

		Map<BCcDataId, Integer> map = getAsKeyValueProjection(query, metadata.salesman.salesmanId, metadata.usedCoins.sum());
		return map;
	}

	@Override
	public Map<Boolean, Integer> resolveUsedLotteryTicketCountMap(
			BCcDataId aLotteryId, Collection<BCcDataId> aSalesmanIdCollection, Date aStartDrawDate, Date aEndDrawDate) {

		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		appendLotteryDrawConditions(query, metadata, aLotteryId, aSalesmanIdCollection, aStartDrawDate, aEndDrawDate);

		Map<Boolean, Integer> usedLotteryTicketCountMap = buildCountMap(query.select(metadata.usedLotteryTickets.sum(), metadata.usedExtraLotteryTickets.sum()));

		return usedLotteryTicketCountMap;
	}

	private void appendLotteryDrawConditions(
			HibernateQuery<BCcLotteryDrawEO> aQuery,
			BCcgLotteryDrawEOMetadata aLotteryDrawMetadata,
			BCcDataId aLotteryId,
			Collection<BCcDataId> aSalesmanIdCollection,
			Date aStartDrawDate,
			Date aEndDrawDate) {

		aQuery.where(aLotteryDrawMetadata.lotteryPeriod.lottery.lotteryId.eq(aLotteryId));

		if (aSalesmanIdCollection != null) {
			aQuery.where(aLotteryDrawMetadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}

		if (aStartDrawDate != null) {
			aQuery.where(aLotteryDrawMetadata.drawDate.goe(aStartDrawDate));
		}
		if (aEndDrawDate != null) {
			aQuery.where(aLotteryDrawMetadata.drawDate.loe(aEndDrawDate));
		}
	}

	private Map<Boolean, Integer> buildCountMap(HibernateQuery<Tuple> aSumPairQuery) {
		Tuple recordTuple = findUniqueByQuery(aSumPairQuery, false);

		Map<Boolean, Integer> countMap = new HashMap<>();
		Integer recordsCount = recordTuple.get(0, Integer.class);
		Integer extraRecordsCount = recordTuple.get(1, Integer.class);

		countMap.put(false, recordsCount);
		countMap.put(true, extraRecordsCount);

		return countMap;
	}

	@Override
	public Integer resolveLastLotteryDrawSortOrder(BCcDataId aLotteryPeriodId) {
		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(aLotteryPeriodId));

		Integer lastSortOrder = findUniqueByQuery(query.select(metadata.sortOrder.max()), false);
		return lastSortOrder;
	}

	@Override
	public BCcLotteryDrawStrategyEO findLotteryDrawStrategy(BCcDataId aLotteryId, BCcDataId aSalesmanId) {
		BCcgLotteryDrawStrategyEOMetadata metadata = BCcgLotteryDrawStrategyEOMetadata.lotteryDrawStrategy;
		HibernateQuery<BCcLotteryDrawStrategyEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.lottery.lotteryId.eq(aLotteryId));
		query.where(metadata.salesman.salesmanId.eq(aSalesmanId));

		BCcLotteryDrawStrategyEO lotteryDrawStrategyEO = findUniqueByQuery(query, false);
		return lotteryDrawStrategyEO;
	}

	@Override
	public BCcLotteryPrizeCategoryEO getLotteryPrizeCategory(BCcDataId aLotteryPrizeCategoryId, LockMode aLockMode) {
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = resolveData(BCcLotteryPrizeCategoryEO.class, aLotteryPrizeCategoryId, aLockMode);
		return lotteryPrizeCategoryEO;
	}

	@Override
	public BCcLotteryPrizeCategoryEO insertLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO) {
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = insertData(aLotteryPrizeCategoryEO, true);
		lotteryPrizeCategoryEO.getLotteryPeriod().getLotteryPrizeCategoryCollection().add(lotteryPrizeCategoryEO);

		return lotteryPrizeCategoryEO;
	}

	@Override
	public void deleteLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO) {
		deleteLotteryDraws(null, aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId());
		deleteLotteryRestrictions(null, aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId());

		aLotteryPrizeCategoryEO.getLotteryPeriod().getLotteryPrizeCategoryCollection().remove(aLotteryPrizeCategoryEO);
		deleteData(aLotteryPrizeCategoryEO);
	}

	@Override
	public List<BCcLotteryPrizeCategoryEO> getLotteryPrizeCategoryList(
			Boolean aIsExtraDrawPrize, Collection<BCcDataId> aSalesmanIdCollection) {

		BCcgLotteryPrizeCategoryEOMetadata lotteryPrizeCategoryMetadata = BCcgLotteryPrizeCategoryEOMetadata.lotteryPrizeCategory;
		HibernateQuery<BCcLotteryPrizeCategoryEO> query = createDetachedQueryFrom(lotteryPrizeCategoryMetadata);

		if (aIsExtraDrawPrize != null) {
			query.where(lotteryPrizeCategoryMetadata.isExtraDrawPrize.eq(aIsExtraDrawPrize));
		}

		if (aSalesmanIdCollection != null) {
			BCcgLotteryDrawEOMetadata lotteryDrawMetadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
			HibernateQuery<BCcLotteryDrawEO> subQuery = createDetachedQueryFrom(lotteryDrawMetadata);

			subQuery.where(lotteryDrawMetadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
			subQuery.where(lotteryDrawMetadata.lotteryPrizeCategory.lotteryPrizeCategoryId.eq(
					lotteryPrizeCategoryMetadata.lotteryPrizeCategoryId));

			subQuery.select(lotteryDrawMetadata.lotteryDrawId);

			query.where(subQuery.exists());
		}

		List<BCcLotteryPrizeCategoryEO> list = findAll(query);
		return list;
	}

	@Override
	public Map<BCcDataId, Integer> resolveLotteryPrizeCategoryCountMap(
			BCcDataId aLotteryPeriodId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnSalesmanType aSalesmanType,
			BCnLotteryDrawState[] aDrawStates,
			Date aDrawStartDate,
			Date aDrawEndDate,
			Boolean aExtraDrawPrize) {

		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(aLotteryPeriodId));
		if (aSalesmanIdCollection != null) {
			query.where(metadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}
		if (aSalesmanType != null) {
			query.where(metadata.salesman.salesmanType.eq(aSalesmanType));
		}

		if (aDrawStates != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.drawState, aDrawStates, true));
		}
		if (aDrawStartDate != null || aDrawEndDate != null) {
			query.where(metadata.drawDate.between(aDrawStartDate, aDrawEndDate));
		}
		if (aExtraDrawPrize != null) {
			query.where(metadata.lotteryPrizeCategory.isExtraDrawPrize.eq(aExtraDrawPrize));
		}

		Map<BCcDataId, Integer> lotteryPrizeCategoryCountMap = getAsKeyValueProjection(
				query,
				metadata.lotteryPrizeCategory.lotteryPrizeCategoryId,
				metadata.lotteryPrizeCategory.lotteryPrizeCategoryId.count().intValue());

		return lotteryPrizeCategoryCountMap;
	}

	@Override
	public BCcLotteryPrizeEO getLotteryPrize(BCcDataId aLotteryPrizeId, LockMode aLockMode) {
		BCcLotteryPrizeEO lotteryPrizeEO = resolveData(BCcLotteryPrizeEO.class, aLotteryPrizeId, aLockMode);
		return lotteryPrizeEO;
	}

	@Override
	public BCcLotteryPrizeEO insertLotteryPrize(BCcLotteryPrizeEO aLotteryPrizeEO) {
		BCcLotteryPrizeEO lotteryPrizeEO = insertData(aLotteryPrizeEO, true);
		lotteryPrizeEO.getLotteryPrizeCategory().getLotteryPrizeCollection().add(lotteryPrizeEO);
		return lotteryPrizeEO;
	}

	@Override
	public Integer resolveLotteryNoPrizeCount(
			BCcDataId aLotteryPeriodId, Collection<BCcDataId> aSalesmanIdCollection, BCnLotteryDrawState[] aDrawStates) {

		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		addLotteryDrawQuery(query, metadata, aLotteryPeriodId, aSalesmanIdCollection, aDrawStates, null, null);
		query.where(metadata.noPrize.eq(true));

		Long count = getCount(query);
		return count.intValue();
	}

	@Override
	public Integer resolveLotteryWonPrizeCount(
			BCcDataId aLotteryPeriodId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates,
			Date aDrawStartDate,
			Date aDrawEndDate,
			Boolean aExtraDrawPrize) {

		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		addLotteryDrawQuery(query, metadata, aLotteryPeriodId, aSalesmanIdCollection, aDrawStates, aDrawStartDate, aDrawEndDate);
		query.where(metadata.noPrize.isFalse());

		if (aExtraDrawPrize != null) {
			query.where(metadata.lotteryPrizeCategory.isExtraDrawPrize.eq(aExtraDrawPrize));
		}

		Long count = getCount(query);
		return count.intValue();
	}

	private void addLotteryDrawQuery(
			HibernateQuery<BCcLotteryDrawEO> aQuery,
			BCcgLotteryDrawEOMetadata aMetadata,
			BCcDataId aLotteryPeriodId,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCnLotteryDrawState[] aDrawStates,
			Date aDrawStartDate,
			Date aDrawEndDate) {

		if (aLotteryPeriodId != null) {
			aQuery.where(aMetadata.lotteryPeriod.lotteryPeriodId.eq(aLotteryPeriodId));
		}
		if (aSalesmanIdCollection != null) {
			aQuery.where(aMetadata.salesman.salesmanId.in(aSalesmanIdCollection, false));
		}
		if (aDrawStates != null) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aMetadata.drawState, aDrawStates, true));
		}
		if (aDrawStartDate != null || aDrawEndDate != null) {
			aQuery.where(aMetadata.drawDate.between(aDrawStartDate, aDrawEndDate));
		}
	}

	@Override
	public Map<BCcDataId, Integer> resolveLotteryPrizeCountMap(
			BCcDataId aLotteryPeriodId, BCcDataId aLotteryPrizeCategoryId, BCcDataId aSalesmanId, BCnLotteryDrawState[] aDrawStates) {

		BCcgLotteryDrawEOMetadata metadata = BCcgLotteryDrawEOMetadata.lotteryDraw;
		HibernateQuery<BCcLotteryDrawEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(aLotteryPeriodId));
		if (aLotteryPrizeCategoryId != null) {
			query.where(metadata.lotteryPrizeCategory.lotteryPrizeCategoryId.eq(aLotteryPrizeCategoryId));
		}
		if (aSalesmanId != null) {
			query.where(metadata.salesman.salesmanId.eq(aSalesmanId));
		}
		if (aDrawStates != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.drawState, aDrawStates, true));
		}

		Map<BCcDataId, Integer> lotteryPrizeCountMap = getAsKeyValueProjection(
				query, metadata.lotteryPrize.lotteryPrizeId, metadata.lotteryPrize.lotteryPrizeId.count().intValue());
		return lotteryPrizeCountMap;
	}

	@Override
	public Integer getLotteryPrizeTotalCount(BCcDataId aLotteryPeriodId) {
		BCcgLotteryPrizeCategoryEOMetadata metadata = BCcgLotteryPrizeCategoryEOMetadata.lotteryPrizeCategory;
		HibernateQuery<BCcLotteryPrizeCategoryEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryPeriodId != null) {
			query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(aLotteryPeriodId));
		}

		Integer value = findUniqueByQuery(query.select(metadata.prizeTotalCount.sum()), false);
		return value;
	}

	@Override
	public BCcLotteryPrizeParameterDefinitionEO getLotteryPrizeParameterDefinition(
			BCcDataId aLotteryPrizeParameterDefinitionId, LockMode aLockMode) {

		BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionOptionEO = resolveData(
				BCcLotteryPrizeParameterDefinitionEO.class, aLotteryPrizeParameterDefinitionId, aLockMode);

		return lotteryPrizeParameterDefinitionOptionEO;
	}

	@Override
	public BCcLotteryPrizeParameterDefinitionEO insertLotteryPrizeParameterDefinition(
			BCcLotteryPrizeParameterDefinitionEO aLotteryPrizeParameterDefinitionEO) {

		BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = insertData(aLotteryPrizeParameterDefinitionEO, true);
		lotteryPrizeParameterDefinitionEO.getLotteryPrize().getLotteryPrizeParameterDefinitionCollection().add(
				lotteryPrizeParameterDefinitionEO);

		return lotteryPrizeParameterDefinitionEO;
	}

	@Override
	public void deleteLotteryPrizeParameterDefinition(BCcLotteryPrizeParameterDefinitionEO aLotteryPrizeParameterDefinitionEO) {
		aLotteryPrizeParameterDefinitionEO.getLotteryPrize().getLotteryPrizeParameterDefinitionCollection().remove(
				aLotteryPrizeParameterDefinitionEO);
		deleteData(aLotteryPrizeParameterDefinitionEO);
	}

	@Override
	public boolean resolveIsLotteryPrizeParameterDefinitionReferenced(BCcDataId aLotteryPrizeParameterDefinitionId) {
		BCcgLotteryPrizeParameterValueEOMetadata metadata = BCcgLotteryPrizeParameterValueEOMetadata.lotteryPrizeParameterValue;

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				metadata,
				metadata.lotteryPrizeParameterDefinition.lotteryPrizeParameterDefinitionId,
				aLotteryPrizeParameterDefinitionId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcLotteryPrizeParameterDefinitionOptionEO getLotteryPrizeParameterDefinitionOption(
			BCcDataId aLotteryPrizeParameterDefinitionOptionId, LockMode aLockMode) {

		BCcLotteryPrizeParameterDefinitionOptionEO lotteryPrizeParameterDefinitionOptionEO = resolveData(
				BCcLotteryPrizeParameterDefinitionOptionEO.class, aLotteryPrizeParameterDefinitionOptionId, aLockMode);

		return lotteryPrizeParameterDefinitionOptionEO;
	}

	@Override
	public BCcLotteryPrizeParameterDefinitionOptionEO insertLotteryPrizeParameterDefinitionOption(
			BCcLotteryPrizeParameterDefinitionOptionEO aLotteryPrizeParameterDefinitionOptionEO) {

		BCcLotteryPrizeParameterDefinitionOptionEO lotteryPrizeParameterDefinitionOptionEO = insertData(
				aLotteryPrizeParameterDefinitionOptionEO, true);
		lotteryPrizeParameterDefinitionOptionEO.getLotteryPrizeParameterDefinition().getLotteryPrizeParameterDefinitionOptionCollection().add(
				lotteryPrizeParameterDefinitionOptionEO);

		return lotteryPrizeParameterDefinitionOptionEO;
	}

	@Override
	public void deleteLotteryPrizeParameterDefinitionOption(
			BCcLotteryPrizeParameterDefinitionOptionEO aLotteryPrizeParameterDefinitionOptionEO) {

		aLotteryPrizeParameterDefinitionOptionEO.getLotteryPrizeParameterDefinition().getLotteryPrizeParameterDefinitionOptionCollection()
				.remove(aLotteryPrizeParameterDefinitionOptionEO);
		deleteData(aLotteryPrizeParameterDefinitionOptionEO);
	}

	@Override
	public BCcLotteryPrizeParameterValueEO insertLotteryPrizeParameterValue(BCcLotteryPrizeParameterValueEO aLotteryPrizeParameterValueEO) {
		BCcLotteryPrizeParameterValueEO lotteryPrizeParameterValueEO = insertData(aLotteryPrizeParameterValueEO, true);
		lotteryPrizeParameterValueEO.getLotteryDraw().getLotteryPrizeParameterValueCollection().add(lotteryPrizeParameterValueEO);

		return lotteryPrizeParameterValueEO;
	}

	@Override
	public void deleteLotteryPrizeParameterValue(BCcLotteryPrizeParameterValueEO aLotteryPrizeParameterValueEO) {
		aLotteryPrizeParameterValueEO.getLotteryDraw().getLotteryPrizeParameterValueCollection().remove(aLotteryPrizeParameterValueEO);
		deleteData(aLotteryPrizeParameterValueEO);
	}

	@Override
	public BCcLotteryRestrictionEO getLotteryRestriction(BCcDataId aLotteryRestrictionId, LockMode aLockMode) {
		BCcLotteryRestrictionEO lotteryRestrictionEO = resolveData(BCcLotteryRestrictionEO.class, aLotteryRestrictionId, aLockMode);

		return lotteryRestrictionEO;
	}

	@Override
	public BCcLotteryRestrictionEO insertLotteryRestriction(BCcLotteryRestrictionEO aLotteryRestrictionEO) {
		BCcLotteryRestrictionEO lotteryRestrictionEO = insertData(aLotteryRestrictionEO, true);

		return lotteryRestrictionEO;
	}

	@Override
	public void deleteLotteryRestriction(BCcLotteryRestrictionEO aLotteryRestrictionEO) {
		deleteData(aLotteryRestrictionEO);
	}

	@Override
	public List<BCcLotteryRestrictionEO> getLotteryRestrictionList(
			BCcDataId aLotteryId,
			BCcDataId aSalesmanId,
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCnLotteryRestrictionType aLotteryRestrictionType,
			BCnLotteryRestrictionMode aLotteryRestrictionMode) {

		BCcgLotteryRestrictionEOMetadata metadata = BCcgLotteryRestrictionEOMetadata.lotteryRestriction;
		HibernateQuery<BCcLotteryRestrictionEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryId != null) {
			query.where(metadata.lottery.lotteryId.eq(aLotteryId));
		}
		if (aSalesmanId != null) {
			query.where(metadata.salesman.salesmanId.eq(aSalesmanId));
		}
		if (aLotteryPeriodId != null) {
			query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(aLotteryPeriodId));
		}
		if (aLotteryPrizeCategoryId != null) {
			query.where(metadata.lotteryPrizeCategory.lotteryPrizeCategoryId.eq(aLotteryPrizeCategoryId));
		}
		if (aLotteryRestrictionType != null) {
			query.where(metadata.restrictionType.eq(aLotteryRestrictionType));
		}
		if (aLotteryRestrictionMode != null) {
			query.where(metadata.restrictionMode.eq(aLotteryRestrictionMode));
		}

		List<BCcLotteryRestrictionEO> list = findAll(query);
		return list;
	}

	private void deleteLotteryDraws(BCcDataId aLotteryPeriodId, BCcDataId aLotteryPrizeCategoryId) {
		List<BCcLotteryDrawEO> lotteryDrawList = resolveLotteryDrawList(
				aLotteryPeriodId,
				aLotteryPrizeCategoryId,
				null,
				null,
				null,
				false,
				null,
				null);

		for (BCcLotteryDrawEO lotteryDrawEO : lotteryDrawList) {
			deleteLotteryDraw(lotteryDrawEO);
		}
	}

	private void deleteLotteryRestrictions(BCcDataId aLotteryPeriodId, BCcDataId aLotteryPrizeCategoryId) {
		BCcgLotteryRestrictionEOMetadata metadata = BCcgLotteryRestrictionEOMetadata.lotteryRestriction;
		HibernateQuery<BCcLotteryRestrictionEO> query = createDetachedQueryFrom(metadata);

		if (aLotteryPeriodId != null) {
			query.where(metadata.lotteryPeriod.lotteryPeriodId.eq(aLotteryPeriodId));
		}
		if (aLotteryPrizeCategoryId != null) {
			query.where(metadata.lotteryPrizeCategory.lotteryPrizeCategoryId.eq(aLotteryPrizeCategoryId));
		}

		List<BCcLotteryRestrictionEO> list = findAll(query);
		for (BCcLotteryRestrictionEO lotteryRestrictionEO : list) {
			deleteLotteryRestriction(lotteryRestrictionEO);
		}
	}
}