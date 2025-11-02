package com.bcpraha.prj.sdsc.bl.core.competition.provider;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophySaleEvaluationState;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.arona2017.BCcSalesCompetitionIbizaAndArona2017Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2017.BCcSalesCompetitionClub2017Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2018.BCcSalesCompetitionClub2018Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2019.BCcSalesCompetitionClub2019Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2020.BCcSalesCompetitionClub2020Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2021.BCcSalesCompetitionClub2021Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2022.BCcSalesCompetitionClub2022Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.cupra.BCcSalesCompetitionCupraClub2023Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.seat.BCcSalesCompetitionSeatClub2023Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.cupra.BCcSalesCompetitionCupraClub2024Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.seat.BCcSalesCompetitionSeatClub2024Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationDeletionStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotterySaleEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiTrophySaleEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.cupra2019.BCcSalesCompetitionCupra2019Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.cupra2024.BCcSalesCompetitionCupra2024Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.ibiza2017.BCcSalesCompetitionNewIbiza2017Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.racing2022.BCcSalesCompetitionCupraRacingExperience2022Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.racing2023.BCcSalesCompetitionCupraRacingExperience2023Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.snow2019.BCcSalesCompetitionSnowExperience2019Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.spring2018.BCcSalesCompetitionSpring2018Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.summit2022.BCcSalesCompetitionCupraSummit2022Provider;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleForceValidationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcCompetitionProviders}
 * </p>
 * <p>
 * Description: Competition providers
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2957 $
 * @date 15.1.2011 23:45:03
 */
@Service
public class BCcCompetitionProviders implements BCiCompetitionProviders {

	@Autowired
	private BCiDaoManager daoManager;

	private final Map<String, String> competitionProviderRegistrationMap;

	private Map<BCcDataId, BCiCompetitionProvider> competitionIdMap;
	private Map<String, BCiCompetitionProvider> competitionCodeMap;

	/**
	 * Constructs {@link BCcCompetitionProviders}
	 */
	public BCcCompetitionProviders() {
		super();
		competitionProviderRegistrationMap = new HashMap<>();
		registerProviders();
	}

	@Override
	public final synchronized <T extends BCiCompetitionProvider> T getProvider(BCcDataId aCompetitionId) {
		if (isNotInitialized()) {
			initializeProviders();
		}

		BCiCompetitionProvider provider = competitionIdMap.get(aCompetitionId);
		if (provider == null) {
			BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

			BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);
			provider = initializeProvider(competitionEO, competitionIdMap, competitionCodeMap);
		}

		try {
			@SuppressWarnings("unchecked")
			T competitionProvider = (T) provider;
			return competitionProvider;
		}
		catch (ClassCastException ex) {
			throw new IllegalStateException("No provider has been found for the competition [" + aCompetitionId + "]!", ex);
		}
	}

	@Override
	public final synchronized <T extends BCiCompetitionProvider> T getProvider(String aCompetitionCode) {
		if (isNotInitialized()) {
			initializeProviders();
		}

		BCiCompetitionProvider provider = competitionCodeMap.get(aCompetitionCode);
		if (provider == null) {

			BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

			BCcCompetitionEO competitionEO = competitionDAO.findCompetition(aCompetitionCode);
			if (competitionEO == null) {
				throw new IllegalStateException("No provider has been found for the competition [" + aCompetitionCode + "]!");
			}

			provider = initializeProvider(competitionEO, competitionIdMap, competitionCodeMap);
		}

		try {
			@SuppressWarnings("unchecked")
			T competitionProvider = (T) provider;
			return competitionProvider;
		}
		catch (ClassCastException ex) {
			throw new IllegalStateException("No provider has been found for the competition [" + aCompetitionCode + "]!");
		}

	}

	@Override
	public final <T extends BCiCompetitionProvider> List<T> getProviderList(
			Class<T> aProviderClass,
			Boolean aEvaluable,
			BCnCompetitionFeature... aCompetitionFeatures) {

		List<T> providerList = resolveProviderList(aProviderClass, aEvaluable, aCompetitionFeatures);
		return providerList;
	}

	@Override
	public final BCnCompetitionGroupType resolveSupportedCompetitionGroupType(BCiSessionUser aSessionUser) {
		BCnApplicationModule applicationModule = aSessionUser.getCurrentApplicationModule();

		if (BCnApplicationModule.SALESMAN.equals(applicationModule)) {
			return BCnCompetitionGroupType.SALESMAN_COMPETITION;
		}
		else if (BCnApplicationModule.DEALER.equals(applicationModule)) {
			return BCnCompetitionGroupType.DEALER_COMPETITION;
		}
		else if (BCnApplicationModule.COMMUNITY.equals(applicationModule)) {
			return null;
		}
		else if (BCnApplicationModule.JOB.equals(applicationModule)) {
			return null;
		}
		else {
			throw new IllegalStateException("Unknown application module [" + applicationModule + "]!");
		}
	}

	/* Sales competition */

	@Override
	public final void evaluateSaleRegistration(
			BCcDataId aSaleRegistrationId,
			boolean aForceUpdateSalesmanTrophies,
			boolean aForceUpdateSalesmanLotteries) {
		/* Initialization of supportive services */
		List<BCiSalesCompetitionProvider> providerList = resolveProviderList(BCiSalesCompetitionProvider.class, null);

		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		/* Resolves sale registration */
		BCcSaleRegistrationEO saleRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

		/* Analysis of all providers */
		Map<BCcDataId, BCiSaleRegistrationEvaluationResult> saleRegistrationEvaluationGroupMap = new HashMap<>();
		Map<BCcDataId, BCiSaleRegistrationDeletionStatus> saleRegistrationDeletionStatusGroupMap = new HashMap<>();
		Set<BCcDataId> salesCompetitionIdSet = new HashSet<>();

		for (BCiSalesCompetitionProvider provider : providerList) {
			Map<BCcDataId, BCiSaleRegistrationEvaluationResult> saleRegistrationEvaluationMap = provider.evaluateSaleRegistration(
					aSaleRegistrationId);
			if (saleRegistrationEvaluationMap != null) {
				salesCompetitionIdSet.add(provider.getCompetitionId());
				saleRegistrationEvaluationGroupMap.putAll(saleRegistrationEvaluationMap);

				/* We need the deletion status only for competitions (salesCompetitionIdSet) that will be examined. Other evaluations will not be deleted anyway...  */
				Map<BCcDataId, BCiSaleRegistrationDeletionStatus> saleRegistrationDeletionStatusMap = provider.resolveSaleRegistrationDeletionStatus(
						aSaleRegistrationId);
				if (saleRegistrationDeletionStatusMap != null) {
					saleRegistrationDeletionStatusGroupMap.putAll(saleRegistrationDeletionStatusMap);
				}
			}
		}

		updateSaleEvaluations(
				saleRegistrationEO,
				salesCompetitionIdSet,
				saleRegistrationEvaluationGroupMap,
				saleRegistrationDeletionStatusGroupMap,
				aForceUpdateSalesmanTrophies,
				aForceUpdateSalesmanLotteries);
	}

	private void updateSaleEvaluations(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			Set<BCcDataId> aSalesCompetitionIdSet,
			Map<BCcDataId, BCiSaleRegistrationEvaluationResult> aSaleRegistrationEvaluationGroupMap,
			Map<BCcDataId, BCiSaleRegistrationDeletionStatus> aSaleRegistrationDeletionStatusGroupMap,
			boolean aForceUpdateSalesmanTrophies,
			boolean aForceUpdateSalesmanLotteries) {

		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		/* If there are any active sales competitions ... */
		if (aSalesCompetitionIdSet.isEmpty()) {
			return;
		}

		BCcDataId salesmanId = aSaleRegistrationEO.getSalesmanId();
		BCcDataId saleRegistrationId = aSaleRegistrationEO.getSaleRegistrationId();

		BCcDataId[] salesCompetitionIds = aSalesCompetitionIdSet.toArray(new BCcDataId[0]);

		Set<BCcDataId> updateTrophySaleEvaluationGroupIdSet = new HashSet<>();
		Set<BCcDataId> updateLotterySaleEvaluationGroupIdSet = new HashSet<>();

		/* Resolves all sale evaluation records for the sale registration and the sales competitions */
		List<BCcSaleEvaluationEO> saleEvaluationList = salesCompetitionDAO.getSaleEvaluationList(
				saleRegistrationId,
				salesCompetitionIds);

		/*
		 * Resolves all trophy sale evaluation records for the sale registration and the sales
		 * competitions
		 */
		Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> trophySaleEvaluationMap = trophyDAO.resolveTrophySaleEvaluationMap(
				saleRegistrationId,
				salesCompetitionIds);

		/*
		 * Resolves all lottery sale evaluation records for the sale registration and the sales
		 * competitions
		 */
		Map<BCcDataId, List<BCcLotterySaleEvaluationEO>> lotterySaleEvaluationMap = lotteryDAO.resolveLotterySaleEvaluationMap(
				saleRegistrationId,
				salesCompetitionIds);

		BCcSaleEvaluationDataCache saleRegistrationEvaluationDataCache = new BCcSaleEvaluationDataCache(
				() -> trophyDAO.getFrozenTrophySaleEvaluationMap(
						aSaleRegistrationEO.getCommissionNumber(),
						aSaleRegistrationEO.getCommissionYear(),
						aSaleRegistrationEO.getSalesmanId()));

		for (BCcSaleEvaluationEO saleEvaluationEO : saleEvaluationList) {

			boolean deleteSaleEvaluation;
			if (aSaleRegistrationEvaluationGroupMap.containsKey(saleEvaluationEO.getSaleEvaluationGroupId())) {
				BCiSaleRegistrationEvaluationResult saleRegistrationEvaluationResult = aSaleRegistrationEvaluationGroupMap.remove(saleEvaluationEO.getSaleEvaluationGroupId());
				if (saleRegistrationEvaluationResult != null) {
					Integer points = saleRegistrationEvaluationResult.getPoints();
					Integer coins = saleRegistrationEvaluationResult.getCoins();
					Integer lotteryTickets = saleRegistrationEvaluationResult.getLotteryTickets();

					if ((!BCsObjectUtils.objectsEqual(saleEvaluationEO.getPoints(), points))
							|| (!BCsObjectUtils.objectsEqual(saleEvaluationEO.getCoins(), coins))
							|| (!BCsObjectUtils.objectsEqual(saleEvaluationEO.getLotteryTickets(), lotteryTickets))) {
						saleEvaluationEO.setPoints(points);
						saleEvaluationEO.setCoins(coins);
						saleEvaluationEO.setLotteryTickets(lotteryTickets);
					}

					/* Trophy evaluation */

					List<BCcTrophySaleEvaluationEO> trophySaleEvaluationList = trophySaleEvaluationMap.remove(saleEvaluationEO.getSaleEvaluationId());
					updateTrophySaleEvaluations(
							saleEvaluationEO,
							saleRegistrationEvaluationResult.getTrophySaleEvaluationMap(),
							trophySaleEvaluationList,
							aSaleRegistrationDeletionStatusGroupMap,
							updateTrophySaleEvaluationGroupIdSet,
							saleRegistrationEvaluationDataCache,
							aForceUpdateSalesmanTrophies);

					/* Lottery evaluation */

					List<BCcLotterySaleEvaluationEO> lotterySaleEvaluationList = lotterySaleEvaluationMap.remove(saleEvaluationEO.getSaleEvaluationId());
					updateLotterySaleEvaluations(
							saleEvaluationEO,
							saleRegistrationEvaluationResult.getLotterySaleEvaluationMap(),
							lotterySaleEvaluationList,
							updateLotterySaleEvaluationGroupIdSet,
							aForceUpdateSalesmanLotteries);

					deleteSaleEvaluation = false;
				}
				else {
					deleteSaleEvaluation = true;
				}
			}
			else {
				deleteSaleEvaluation = true;
			}

			if (deleteSaleEvaluation) {
				List<BCcTrophySaleEvaluationEO> trophySaleEvaluationList = trophySaleEvaluationMap.remove(saleEvaluationEO.getSaleEvaluationId());
				if (trophySaleEvaluationList != null) {
					for (BCcTrophySaleEvaluationEO trophySaleEvaluationEO : trophySaleEvaluationList) {
						BCcDataId trophySaleEvaluationGroupId = trophySaleEvaluationEO.getTrophySaleEvaluationGroupId();
						boolean trophySaleEvaluationDeleted = deleteTrophySaleEvaluation(
								trophySaleEvaluationEO,
								aSaleRegistrationDeletionStatusGroupMap);

						if (trophySaleEvaluationDeleted) {
							updateTrophySaleEvaluationGroupIdSet.add(trophySaleEvaluationGroupId);
						}
					}
				}

				List<BCcLotterySaleEvaluationEO> lotterySaleEvaluationList = lotterySaleEvaluationMap.remove(saleEvaluationEO.getSaleEvaluationId());
				if (lotterySaleEvaluationList != null) {
					for (BCcLotterySaleEvaluationEO lotterySaleEvaluationEO : lotterySaleEvaluationList) {
						BCcDataId lotterySaleEvaluationGroupId = lotterySaleEvaluationEO.getLotterySaleEvaluationGroupId();
						boolean lotteryEvaluationDeleted = deleteLotterySaleEvaluation(
								lotterySaleEvaluationEO,
								aSaleRegistrationDeletionStatusGroupMap);

						if (lotteryEvaluationDeleted) {
							updateLotterySaleEvaluationGroupIdSet.add(lotterySaleEvaluationGroupId);
						}
					}
				}

				deleteSaleEvaluation(saleEvaluationEO, aSaleRegistrationDeletionStatusGroupMap);
			}

		}

		if (!trophySaleEvaluationMap.isEmpty()) {
			throw new BCxFatalException("There are still pending trophy sale evaluations!");
		}
		if (!lotterySaleEvaluationMap.isEmpty()) {
			throw new BCxFatalException("There are still pending lottery sale evaluations!");
		}

		for (Map.Entry<BCcDataId, BCiSaleRegistrationEvaluationResult> saleRegistrationEvaluationGroupEntry : aSaleRegistrationEvaluationGroupMap.entrySet()) {
			BCcDataId locSaleEvaluationGroupId = saleRegistrationEvaluationGroupEntry.getKey();
			BCiSaleRegistrationEvaluationResult saleRegistrationEvaluationResult = saleRegistrationEvaluationGroupEntry.getValue();
			if (saleRegistrationEvaluationResult != null) {
				Integer points = saleRegistrationEvaluationResult.getPoints();
				Integer coins = saleRegistrationEvaluationResult.getCoins();
				Integer lotteryTickets = saleRegistrationEvaluationResult.getLotteryTickets();

				BCcSaleEvaluationGroupEO saleEvaluationGroupEO = salesCompetitionDAO.getSaleEvaluationGroup(
						locSaleEvaluationGroupId,
						LockMode.NONE);

				BCcSaleEvaluationEO newSaleEvaluationEO = new BCcSaleEvaluationEO();
				newSaleEvaluationEO.setSaleEvaluationGroup(saleEvaluationGroupEO);
				newSaleEvaluationEO.setSaleRegistration(aSaleRegistrationEO);
				newSaleEvaluationEO.setPresaleRegistration(null);
				newSaleEvaluationEO.setPoints(points);
				newSaleEvaluationEO.setCoins(coins);
				newSaleEvaluationEO.setLotteryTickets(lotteryTickets);
				newSaleEvaluationEO.setCanceled(false);

				salesCompetitionDAO.insertSaleEvaluation(newSaleEvaluationEO);

				Map<BCcDataId, BCiTrophySaleEvaluationResult> trophySaleEvaluationResultMap = saleRegistrationEvaluationResult.getTrophySaleEvaluationMap();
				updateTrophySaleEvaluations(
						newSaleEvaluationEO,
						trophySaleEvaluationResultMap,
						null,
						aSaleRegistrationDeletionStatusGroupMap,
						updateTrophySaleEvaluationGroupIdSet,
						saleRegistrationEvaluationDataCache,
						aForceUpdateSalesmanTrophies);

				Map<BCcDataId, BCiLotterySaleEvaluationResult> lotterySaleEvaluationResultMap = saleRegistrationEvaluationResult.getLotterySaleEvaluationMap();
				updateLotterySaleEvaluations(
						newSaleEvaluationEO,
						lotterySaleEvaluationResultMap,
						null,
						updateLotterySaleEvaluationGroupIdSet,
						aForceUpdateSalesmanLotteries);
			}
		}

		if (!updateTrophySaleEvaluationGroupIdSet.isEmpty()) {
			BCcDataId[] locTrophySaleEvaluationGroupIds = updateTrophySaleEvaluationGroupIdSet.toArray(new BCcDataId[0]);

			List<BCcTrophySaleEvaluationGroupEO> trophySaleEvaluationGroupList = trophyDAO.getTrophySaleEvaluationGroupList(
					locTrophySaleEvaluationGroupIds);
			for (BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroupEO : trophySaleEvaluationGroupList) {
				BCcSaleEvaluationGroupEO saleEvaluationGroupEO = trophySaleEvaluationGroupEO.getSaleEvaluationGroup();
				BCcDataId salesCompetitionId = saleEvaluationGroupEO.getSalesCompetitionId();

				BCiSalesCompetitionProvider provider = (BCiSalesCompetitionProvider) competitionIdMap.get(salesCompetitionId);
				if (provider == null) {
					throw new BCxFatalException("There is no sales competition provider for the sales competition [" + salesCompetitionId + "]!");
				}
				provider.updateSalesmanTrophies(salesmanId, trophySaleEvaluationGroupEO.getTrophySaleEvaluationGroupId());
			}
		}

		if (!updateLotterySaleEvaluationGroupIdSet.isEmpty()) {
			BCcDataId[] lotterySaleEvaluationGroupIds = updateLotterySaleEvaluationGroupIdSet.toArray(new BCcDataId[0]);

			List<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupList = lotteryDAO.getLotterySaleEvaluationGroupList(
					lotterySaleEvaluationGroupIds);
			for (BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO : lotterySaleEvaluationGroupList) {
				BCcSaleEvaluationGroupEO saleEvaluationGroupEO = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup();
				BCcDataId salesCompetitionId = saleEvaluationGroupEO.getSalesCompetitionId();

				BCiSalesCompetitionProvider provider = (BCiSalesCompetitionProvider) competitionIdMap.get(salesCompetitionId);
				if (provider == null) {
					throw new BCxFatalException("There is no sales competition provider for the sales competition [" + salesCompetitionId + "]!");
				}
				provider.updateSalesmanLottery(salesmanId, lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId());
			}
		}

	}

	private void updateTrophySaleEvaluations(
			BCcSaleEvaluationEO aSaleEvaluationEO,
			Map<BCcDataId, BCiTrophySaleEvaluationResult> aTrophySaleEvaluationResultMap,
			List<BCcTrophySaleEvaluationEO> aTrophySaleEvaluationList,
			Map<BCcDataId, BCiSaleRegistrationDeletionStatus> aSaleRegistrationDeletionStatusGroupMap,
			Set<BCcDataId> aUpdateTrophySaleEvaluationGroupIdSet,
			BCcSaleEvaluationDataCache aSaleRegistrationEvaluationDataCache,
			boolean aForceUpdateSalesmanTrophies) {

		Map<BCcDataId, BCiTrophySaleEvaluationResult> trophySaleEvaluationResultMap;
		if (aTrophySaleEvaluationResultMap == null) {
			trophySaleEvaluationResultMap = new HashMap<>();
		}
		else {
			trophySaleEvaluationResultMap = new HashMap<>(aTrophySaleEvaluationResultMap);
		}

		if (aTrophySaleEvaluationList != null) {
			for (BCcTrophySaleEvaluationEO trophySaleEvaluationEO : aTrophySaleEvaluationList) {
				BCcDataId trophySaleEvaluationGroupId = trophySaleEvaluationEO.getTrophySaleEvaluationGroupId();

				BCiTrophySaleEvaluationResult trophySaleEvaluationResult = trophySaleEvaluationResultMap.remove(trophySaleEvaluationGroupId);
				if (trophySaleEvaluationResult != null) {
					if (!trophySaleEvaluationResult.isEvaluationActive()) {
						continue;
					}

					if (!BCsObjectUtils.objectsEqual(trophySaleEvaluationEO.getPoints(), trophySaleEvaluationResult.getPoints())
							|| !BCsObjectUtils.objectsEqual(trophySaleEvaluationEO.getCoins(), trophySaleEvaluationResult.getCoins())
							|| !BCsObjectUtils.objectsEqual(
							trophySaleEvaluationEO.getLotteryTickets(),
							trophySaleEvaluationResult.getLotteryTickets())) {

						trophySaleEvaluationEO.setPoints(trophySaleEvaluationResult.getPoints());
						trophySaleEvaluationEO.setCoins(trophySaleEvaluationResult.getCoins());
						trophySaleEvaluationEO.setLotteryTickets(trophySaleEvaluationResult.getLotteryTickets());

						aUpdateTrophySaleEvaluationGroupIdSet.add(trophySaleEvaluationGroupId);
					}
					else {
						if (aForceUpdateSalesmanTrophies) {
							aUpdateTrophySaleEvaluationGroupIdSet.add(trophySaleEvaluationGroupId);
						}
					}
				}
				else {
					boolean trophySaleEvaluationDeleted = deleteTrophySaleEvaluation(
							trophySaleEvaluationEO,
							aSaleRegistrationDeletionStatusGroupMap);
					if (trophySaleEvaluationDeleted) {
						aUpdateTrophySaleEvaluationGroupIdSet.add(trophySaleEvaluationGroupId);
					}
				}
			}
		}

		if (trophySaleEvaluationResultMap.isEmpty()) {
			return;
		}

		Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> frozenTrophySaleEvaluationMap = aSaleRegistrationEvaluationDataCache.getFrozenTrophyEvaluationMap();

		trophySaleEvaluationResultMap.forEach((aTrophySaleEvaluationGroupId, aTrophySaleEvaluationResult) -> {

			if (!aTrophySaleEvaluationResult.isEvaluationActive()) {
				return;
			}

			List<BCcTrophySaleEvaluationEO> trophySaleEvaluationList = frozenTrophySaleEvaluationMap.getOrDefault(
					aTrophySaleEvaluationGroupId,
					Collections.emptyList());
			for (BCcTrophySaleEvaluationEO trophySaleEvaluationEO : trophySaleEvaluationList) {
				deleteTrophySaleEvaluation(trophySaleEvaluationEO, aSaleRegistrationDeletionStatusGroupMap);
			}

			insertTrophySaleEvaluation(aTrophySaleEvaluationGroupId, aTrophySaleEvaluationResult, aSaleEvaluationEO);
			aUpdateTrophySaleEvaluationGroupIdSet.add(aTrophySaleEvaluationGroupId);
		});

	}

	private void updateLotterySaleEvaluations(
			BCcSaleEvaluationEO aSaleEvaluationEO,
			Map<BCcDataId, BCiLotterySaleEvaluationResult> aLotterySaleEvaluationResultMap,
			List<BCcLotterySaleEvaluationEO> aLotterySaleEvaluationList,
			Set<BCcDataId> aUpdateLotterySaleEvaluationGroupIdSet,
			boolean aForceUpdateSalesmanLotteries) {

		Map<BCcDataId, BCiLotterySaleEvaluationResult> lotterySaleEvaluationResultMap;
		if (aLotterySaleEvaluationResultMap == null) {
			lotterySaleEvaluationResultMap = Collections.emptyMap();
		}
		else {
			lotterySaleEvaluationResultMap = new HashMap<>(aLotterySaleEvaluationResultMap);
		}

		if (aLotterySaleEvaluationList != null) {
			for (BCcLotterySaleEvaluationEO lotterySaleEvaluationEO : aLotterySaleEvaluationList) {
				BCcDataId lotterySaleEvaluationGroupId = lotterySaleEvaluationEO.getLotterySaleEvaluationGroupId();

				if (lotterySaleEvaluationResultMap.containsKey(lotterySaleEvaluationGroupId)) {
					BCiLotterySaleEvaluationResult lotterySaleEvaluationResult = lotterySaleEvaluationResultMap.remove(
							lotterySaleEvaluationGroupId);
					if (!BCsObjectUtils.objectsEqual(lotterySaleEvaluationEO.getCoins(), lotterySaleEvaluationResult.getCoins())
							|| !BCsObjectUtils.objectsEqual(
							lotterySaleEvaluationEO.getLotteryTickets(),
							lotterySaleEvaluationResult.getLotteryTickets())) {

						lotterySaleEvaluationEO.setCoins(lotterySaleEvaluationResult.getCoins());
						lotterySaleEvaluationEO.setLotteryTickets(lotterySaleEvaluationResult.getLotteryTickets());

						aUpdateLotterySaleEvaluationGroupIdSet.add(lotterySaleEvaluationGroupId);
					}
					else {
						if (aForceUpdateSalesmanLotteries) {
							aUpdateLotterySaleEvaluationGroupIdSet.add(lotterySaleEvaluationGroupId);
						}
					}
				}
				else {
					aUpdateLotterySaleEvaluationGroupIdSet.add(lotterySaleEvaluationGroupId);
				}
			}
		}

		lotterySaleEvaluationResultMap.forEach((aLotterySaleEvaluationGroupId, aLotterySaleEvaluationResult) -> {
			insertLotterySaleEvaluation(aLotterySaleEvaluationGroupId, aLotterySaleEvaluationResult, aSaleEvaluationEO);
			aUpdateLotterySaleEvaluationGroupIdSet.add(aLotterySaleEvaluationGroupId);
		});

	}

	private void insertTrophySaleEvaluation(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiTrophySaleEvaluationResult aTrophySaleEvaluationResult,
			BCcSaleEvaluationEO aSaleEvaluationEO) {

		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroupEO = trophyDAO.getTrophySaleEvaluationGroup(
				aTrophySaleEvaluationGroupId,
				LockMode.NONE);

		BCcTrophySaleEvaluationEO newTrophySaleEvaluationEO = new BCcTrophySaleEvaluationEO();
		newTrophySaleEvaluationEO.setSaleEvaluation(aSaleEvaluationEO);
		newTrophySaleEvaluationEO.setSalesman(null);
		newTrophySaleEvaluationEO.setOriginalCommissionNumber(null);
		newTrophySaleEvaluationEO.setOriginalCommissionYear(null);
		newTrophySaleEvaluationEO.setOriginalRegistrationDate(null);
		newTrophySaleEvaluationEO.setTrophySaleEvaluationState(BCnTrophySaleEvaluationState.ACTIVE);
		newTrophySaleEvaluationEO.setTrophySaleEvaluationGroup(trophySaleEvaluationGroupEO);
		newTrophySaleEvaluationEO.setPoints(aTrophySaleEvaluationResult.getPoints());
		newTrophySaleEvaluationEO.setCoins(aTrophySaleEvaluationResult.getCoins());
		newTrophySaleEvaluationEO.setLotteryTickets(aTrophySaleEvaluationResult.getLotteryTickets());

		trophyDAO.insertTrophySaleEvaluation(newTrophySaleEvaluationEO);
	}

	private void insertLotterySaleEvaluation(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCiLotterySaleEvaluationResult aLotterySaleEvaluationResult,
			BCcSaleEvaluationEO aSaleEvaluationEO) {

		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				aLotterySaleEvaluationGroupId,
				LockMode.NONE);

		BCcLotterySaleEvaluationEO newLotterySaleEvaluationEO = new BCcLotterySaleEvaluationEO();
		newLotterySaleEvaluationEO.setSaleEvaluation(aSaleEvaluationEO);
		newLotterySaleEvaluationEO.setLotterySaleEvaluationGroup(lotterySaleEvaluationGroupEO);
		newLotterySaleEvaluationEO.setCoins(aLotterySaleEvaluationResult.getCoins());
		newLotterySaleEvaluationEO.setLotteryTickets(aLotterySaleEvaluationResult.getLotteryTickets());

		lotteryDAO.insertLotterySaleEvaluation(newLotterySaleEvaluationEO);

	}

	@Override
	public void deleteSaleRegistration(BCcDataId aSaleRegistrationId) {

		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		List<BCcSaleEvaluationEO> saleEvaluationList = salesCompetitionDAO.getSaleEvaluationList(aSaleRegistrationId, null);
		Set<BCcDataId> competitionIdSet = saleEvaluationList.stream()
				.map(BCcSaleEvaluationEO::getSaleEvaluationGroup)
				.map(BCcSaleEvaluationGroupEO::getSalesCompetitionId)
				.collect(Collectors.toSet());

		List<BCiSalesCompetitionProvider> providerList = resolveProviderList(BCiSalesCompetitionProvider.class, null);

		Map<BCcDataId, BCiSaleRegistrationDeletionStatus> deletionStatus = new HashMap<>();
		for (BCiSalesCompetitionProvider provider : providerList) {
			boolean evaluationExist = competitionIdSet.contains(provider.getCompetitionId());
			if (evaluationExist) {
				Map<BCcDataId, BCiSaleRegistrationDeletionStatus> saleRegistrationDeletionStatusMap = provider.resolveSaleRegistrationDeletionStatus(
						aSaleRegistrationId);

				if (saleRegistrationDeletionStatusMap != null) {
					deletionStatus.putAll(saleRegistrationDeletionStatusMap);
				}
			}
		}

		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

		boolean evaluationDeleted = false;
		List<BCcTrophySaleEvaluationEO> trophySaleEvaluationList = trophyDAO.getTrophySaleEvaluationList(salesRegistrationEO.getSaleRegistrationId());
		for (BCcTrophySaleEvaluationEO trophySaleEvaluationEO : trophySaleEvaluationList) {
			evaluationDeleted = deleteTrophySaleEvaluation(trophySaleEvaluationEO, deletionStatus) || evaluationDeleted;
		}

		List<BCcLotterySaleEvaluationEO> lotterySaleEvaluationList = lotteryDAO.getLotterySaleEvaluationList(salesRegistrationEO.getSaleRegistrationId());
		for (BCcLotterySaleEvaluationEO lotterySaleEvaluationEO : lotterySaleEvaluationList) {
			evaluationDeleted = deleteLotterySaleEvaluation(lotterySaleEvaluationEO, deletionStatus) || evaluationDeleted;
		}

		for (BCcSaleEvaluationEO saleEvaluationEO : saleEvaluationList) {
			evaluationDeleted = deleteSaleEvaluation(saleEvaluationEO, deletionStatus) || evaluationDeleted;
		}

		List<BCcSaleForceValidationEO> saleForceValidationList = salesCompetitionDAO.getSaleForceValidationList(aSaleRegistrationId);
		for (BCcSaleForceValidationEO saleForceValidationEO : saleForceValidationList) {
			salesCompetitionDAO.deleteSaleForceValidation(saleForceValidationEO);
		}

		saleRegistrationDAO.deleteSaleRegistration(salesRegistrationEO);
		saleRegistrationDAO.flush();

		if (evaluationDeleted) {
			evaluateSalesmanTrophies(salesRegistrationEO.getSalesmanId());
			evaluateSalesmanLotteries(salesRegistrationEO.getSalesmanId());
		}

	}

	private boolean deleteSaleEvaluation(
			BCcSaleEvaluationEO aSaleEvaluationEO,
			Map<BCcDataId, BCiSaleRegistrationDeletionStatus> aSaleRegistrationDeletionStatusMap) {

		boolean isPossibleToDeleteSaleEvaluation = resolveIsPossibleToDeleteSaleEvaluation(
				aSaleEvaluationEO.getSaleEvaluationGroupId(),
				null,
				null,
				aSaleRegistrationDeletionStatusMap);

		if (!isPossibleToDeleteSaleEvaluation) {
			throw new IllegalStateException("It is not possible to delete sale evaluation!");
		}

		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		salesCompetitionDAO.deleteSaleEvaluation(aSaleEvaluationEO);

		return true;

	}

	private boolean deleteTrophySaleEvaluation(
			BCcTrophySaleEvaluationEO aTrophySaleEvaluationEO,
			Map<BCcDataId, BCiSaleRegistrationDeletionStatus> aSaleRegistrationDeletionStatusMap) {

		BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroupEO = aTrophySaleEvaluationEO.getTrophySaleEvaluationGroup();
		BCcSaleEvaluationGroupEO saleEvaluationGroupEO = trophySaleEvaluationGroupEO.getSaleEvaluationGroup();

		boolean isPossibleToDeleteTrophySaleEvaluation = resolveIsPossibleToDeleteSaleEvaluation(
				saleEvaluationGroupEO.getSaleEvaluationGroupId(),
				trophySaleEvaluationGroupEO.getTrophySaleEvaluationGroupId(),
				null,
				aSaleRegistrationDeletionStatusMap);

		boolean evaluationDeleted;
		if (isPossibleToDeleteTrophySaleEvaluation) {
			BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();
			trophyDAO.deleteTrophySaleEvaluation(aTrophySaleEvaluationEO);

			evaluationDeleted = true;
		}
		else {
			if (!BCnTrophySaleEvaluationState.FROZEN.equals(aTrophySaleEvaluationEO.getTrophySaleEvaluationState())) {
				BCcSaleRegistrationEO saleRegistrationEO = aTrophySaleEvaluationEO.getSaleEvaluation().getSaleRegistration();

				aTrophySaleEvaluationEO.setSaleEvaluation(null);
				aTrophySaleEvaluationEO.setSalesman(saleRegistrationEO.getSalesman());
				aTrophySaleEvaluationEO.setOriginalCommissionNumber(saleRegistrationEO.getCommissionNumber());
				aTrophySaleEvaluationEO.setOriginalCommissionYear(saleRegistrationEO.getCommissionYear());
				aTrophySaleEvaluationEO.setOriginalRegistrationDate(saleRegistrationEO.getRegistrationDate());
				aTrophySaleEvaluationEO.setTrophySaleEvaluationState(BCnTrophySaleEvaluationState.FROZEN);
			}
			else {
				throw new IllegalStateException(
						"The trophy evaluation [" + aTrophySaleEvaluationEO.getTrophySaleEvaluationId() + "] is already frozen!");
			}
			evaluationDeleted = false;
		}

		return evaluationDeleted;
	}

	private boolean deleteLotterySaleEvaluation(
			BCcLotterySaleEvaluationEO aLotterySaleEvaluationEO,
			Map<BCcDataId, BCiSaleRegistrationDeletionStatus> aSaleRegistrationDeletionStatusMap) {

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = aLotterySaleEvaluationEO.getLotterySaleEvaluationGroup();
		BCcSaleEvaluationGroupEO saleEvaluationGroupEO = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup();

		boolean isPossibleToDeleteLotterySaleEvaluation = resolveIsPossibleToDeleteSaleEvaluation(
				saleEvaluationGroupEO.getSaleEvaluationGroupId(),
				null,
				lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId(),
				aSaleRegistrationDeletionStatusMap);

		if (!isPossibleToDeleteLotterySaleEvaluation) {
			throw new IllegalStateException("It is not possible to delete lottery sale evaluation!");
		}

		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		lotteryDAO.deleteLotterySaleEvaluation(aLotterySaleEvaluationEO);

		return true;
	}

	private boolean resolveIsPossibleToDeleteSaleEvaluation(
			BCcDataId aSaleEvaluationGroupId,
			BCcDataId aTrophyEvaluationGroupId,
			BCcDataId aLotteryEvaluationGroupId,
			Map<BCcDataId, BCiSaleRegistrationDeletionStatus> aSaleRegistrationDeletionStatusMap) {

		if (aSaleRegistrationDeletionStatusMap == null) {
			return true;
		}

		BCiSaleRegistrationDeletionStatus saleRegistrationDeletionStatus = aSaleRegistrationDeletionStatusMap.get(aSaleEvaluationGroupId);
		if (saleRegistrationDeletionStatus == null) {
			return true;
		}

		if (!saleRegistrationDeletionStatus.isPossibleToDeleteSaleRegistration()) {
			return false;
		}

		if (aTrophyEvaluationGroupId != null) {
			Map<BCcDataId, Boolean> trophySaleEvaluationDeletionPossibilityMap = saleRegistrationDeletionStatus.getTrophySaleEvaluationDeletionPossibilityMap();
			if (trophySaleEvaluationDeletionPossibilityMap == null) {
				return true;
			}

			Boolean isPossibleToDeleteTrophySaleEvaluation = trophySaleEvaluationDeletionPossibilityMap.get(aTrophyEvaluationGroupId);
			if (Boolean.FALSE.equals(isPossibleToDeleteTrophySaleEvaluation)) {
				return false;
			}
		}

		if (aLotteryEvaluationGroupId != null) {
			Map<BCcDataId, Boolean> lotterySaleEvaluationDeletionPossibilityMap = saleRegistrationDeletionStatus.getLotterySaleEvaluationDeletionPossibilityMap();
			if (lotterySaleEvaluationDeletionPossibilityMap == null) {
				return true;
			}

			Boolean isPossibleToDeleteLotterySaleEvaluation = lotterySaleEvaluationDeletionPossibilityMap.get(aLotteryEvaluationGroupId);
			if (Boolean.FALSE.equals(isPossibleToDeleteLotterySaleEvaluation)) {
				return false;
			}
		}

		return true;
	}

	@Override
	public final void evaluateSalesmanTrophies(BCcDataId aSalesmanId) {
		/* Initialization of supportive services */
		List<BCiSalesCompetitionProvider> providerList = resolveProviderList(BCiSalesCompetitionProvider.class, null);

		for (BCiSalesCompetitionProvider provider : providerList) {
			provider.evaluateSalesmanTrophies(aSalesmanId);
		}
	}

	@Override
	public final void evaluateSalesmanLotteries(BCcDataId aSalesmanId) {
		/* Initialization of supportive services */
		List<BCiSalesCompetitionProvider> providerList = resolveProviderList(BCiSalesCompetitionProvider.class, null);

		for (BCiSalesCompetitionProvider provider : providerList) {
			provider.evaluateSalesmanLotteries(aSalesmanId);
		}
	}

	@Override
	public final void assignSalesmanToGroups(BCcDataId aSalesmanId) {
		/* Initialization of supportive services */
		List<BCiSalesCompetitionProvider> providerList =
				resolveProviderList(BCiSalesCompetitionProvider.class, null);

		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

		/* Analysis of all providers */
		List<BCcDataId> salesCompetitionSalesmanGroupDefinitionList = new ArrayList<>();
		Set<BCcDataId> salesCompetitionIdSet = new HashSet<>();

		for (BCiSalesCompetitionProvider provider : providerList) {
			List<BCcDataId> salesmanGroupDefinitionList =
					provider.assignSalesmanToGroups(aSalesmanId);
			if (salesmanGroupDefinitionList != null) {
				salesCompetitionIdSet.add(provider.getCompetitionId());
				salesCompetitionSalesmanGroupDefinitionList.addAll(salesmanGroupDefinitionList);
			}
		}

		if (!salesCompetitionIdSet.isEmpty()) {
			BCcDataId[] salesCompetitionIds = salesCompetitionIdSet.toArray(new BCcDataId[0]);

			List<BCcSalesmanGroupEO> salesmanGroupList = salesCompetitionDAO.getSalesmanGroupList(
					null,
					List.of(aSalesmanId),
					salesCompetitionIds);
			for (BCcSalesmanGroupEO salesmanGroupEO : salesmanGroupList) {
				if (!salesCompetitionSalesmanGroupDefinitionList.remove(salesmanGroupEO.getSalesmanGroupDefinitionId())) {
					salesCompetitionDAO.deleteSalesmanGroup(salesmanGroupEO);
				}
			}

			for (BCcDataId salesmanGroupDefinitionId : salesCompetitionSalesmanGroupDefinitionList) {
				BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO = salesCompetitionDAO.getSalesmanGroupDefinition(
						salesmanGroupDefinitionId,
						LockMode.NONE);

				BCcSalesmanGroupEO newSalesmanGroupEO = new BCcSalesmanGroupEO();
				newSalesmanGroupEO.setSalesmanGroupDefinition(salesmanGroupDefinitionEO);
				newSalesmanGroupEO.setSalesman(salesmanEO);

				salesCompetitionDAO.insertSalesmanGroup(newSalesmanGroupEO);
			}
		}

	}

	@Override
	public final synchronized void invalidate() {
		competitionIdMap = null;
		competitionCodeMap = null;
	}

	/**
	 * Resolve the list of providers
	 *
	 * @param aProviderClass The provider class
	 * @param aEvaluable Indicates "is evaluable" filter
	 * @param aCompetitionFeatures The array of competition features
	 * @return Array of all available providers
	 */
	@SuppressWarnings("unchecked")
	private synchronized <T extends BCiCompetitionProvider> List<T> resolveProviderList(
			Class<T> aProviderClass,
			Boolean aEvaluable,
			BCnCompetitionFeature... aCompetitionFeatures) {
		if (isNotInitialized()) {
			initializeProviders();
		}

		List<BCnCompetitionFeature> requiredCompetitionFeatureList = null;
		if ((aCompetitionFeatures != null) && (aCompetitionFeatures.length > 0)) {
			requiredCompetitionFeatureList = Arrays.asList(aCompetitionFeatures);
		}

		Collection<BCiCompetitionProvider> providerCollection = competitionIdMap.values();

		List<T> providerList = new ArrayList<>(providerCollection.size());

		for (BCiCompetitionProvider provider : providerCollection) {
			if (!aProviderClass.isAssignableFrom(provider.getClass())) {
				continue;
			}

			if (aEvaluable != null) {
				boolean evaluationActive = provider.resolveIsEvaluationActive();
				if (evaluationActive != aEvaluable) {
					continue;
				}
			}

			if (requiredCompetitionFeatureList != null) {
				List<BCnCompetitionFeature> competitionFeatureList = provider.getCompetitionFeatureList();
				if (!competitionFeatureList.containsAll(requiredCompetitionFeatureList)) {
					continue;
				}
			}

			providerList.add((T) provider);
		}

		return providerList;
	}

	/**
	 * Registers providers
	 */
	protected void registerProviders() {
		registerProvider(BCcSalesCompetitionClub2017Provider.COMPETITION_CODE, BCcSalesCompetitionClub2017Provider.BEAN_NAME);
		registerProvider(BCcSalesCompetitionNewIbiza2017Provider.COMPETITION_CODE, BCcSalesCompetitionNewIbiza2017Provider.BEAN_NAME);
		registerProvider(BCcSalesCompetitionIbizaAndArona2017Provider.COMPETITION_CODE, BCcSalesCompetitionIbizaAndArona2017Provider.BEAN_NAME);

		/* 2018 */
		registerProvider(BCcSalesCompetitionClub2018Provider.COMPETITION_CODE, BCcSalesCompetitionClub2018Provider.BEAN_NAME);
		registerProvider(BCcSalesCompetitionSpring2018Provider.COMPETITION_CODE, BCcSalesCompetitionSpring2018Provider.BEAN_NAME);

		/* 2019 */
		registerProvider(BCcSalesCompetitionClub2019Provider.COMPETITION_CODE, BCcSalesCompetitionClub2019Provider.BEAN_NAME);
		registerProvider(BCcSalesCompetitionCupra2019Provider.COMPETITION_CODE, BCcSalesCompetitionCupra2019Provider.BEAN_NAME);
		registerProvider(
				BCcSalesCompetitionSnowExperience2019Provider.COMPETITION_CODE,
				BCcSalesCompetitionSnowExperience2019Provider.BEAN_NAME);

		/* 2020 */
		registerProvider(BCcSalesCompetitionClub2020Provider.COMPETITION_CODE, BCcSalesCompetitionClub2020Provider.BEAN_NAME);

		/* 2021 */
		registerProvider(BCcSalesCompetitionClub2021Provider.COMPETITION_CODE, BCcSalesCompetitionClub2021Provider.BEAN_NAME);

		/* 2022 */
		registerProvider(
				BCcSalesCompetitionCupraSummit2022Provider.COMPETITION_CODE,
				BCcSalesCompetitionCupraSummit2022Provider.BEAN_NAME);
		registerProvider(
				BCcSalesCompetitionCupraRacingExperience2022Provider.COMPETITION_CODE,
				BCcSalesCompetitionCupraRacingExperience2022Provider.BEAN_NAME);
		registerProvider(BCcSalesCompetitionClub2022Provider.COMPETITION_CODE, BCcSalesCompetitionClub2022Provider.BEAN_NAME);

		/* 2023 */
		registerProvider(
				BCcSalesCompetitionSeatClub2023Provider.COMPETITION_CODE,
				BCcSalesCompetitionSeatClub2023Provider.BEAN_NAME);
		registerProvider(
				BCcSalesCompetitionCupraClub2023Provider.COMPETITION_CODE,
				BCcSalesCompetitionCupraClub2023Provider.BEAN_NAME);
		registerProvider(
				BCcSalesCompetitionCupraRacingExperience2023Provider.COMPETITION_CODE,
				BCcSalesCompetitionCupraRacingExperience2023Provider.BEAN_NAME);

		/* 2024 */
		registerProvider(
				BCcSalesCompetitionSeatClub2024Provider.COMPETITION_CODE,
				BCcSalesCompetitionSeatClub2024Provider.BEAN_NAME);
		registerProvider(
				BCcSalesCompetitionCupraClub2024Provider.COMPETITION_CODE,
				BCcSalesCompetitionCupraClub2024Provider.BEAN_NAME);
		registerProvider(
				BCcSalesCompetitionCupra2024Provider.COMPETITION_CODE,
				BCcSalesCompetitionCupra2024Provider.BEAN_NAME);
	}

	/**
	 * Registers a competition provider
	 *
	 * @param aCompetitionCode Competition code
	 * @param aBeanName Name of the provider bean
	 */
	protected final void registerProvider(String aCompetitionCode, String aBeanName) {
		if (competitionProviderRegistrationMap.containsKey(aCompetitionCode)) {
			throw new IllegalArgumentException("There already exists a provider for the sales competition [" + aCompetitionCode + "]!");
		}
		competitionProviderRegistrationMap.put(aCompetitionCode, aBeanName);
	}

	/**
	 * Indicates whether the providers have been initialized or not
	 *
	 * @return <code>true</code> if the providers haven't been initialized yet; <code>false</code> otherwise
	 */
	private boolean isNotInitialized() {
		return competitionIdMap == null;
	}

	/**
	 * Initializes providers
	 */
	private void initializeProviders() {
		invalidate();

		/* Initialization of supportive services */
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);

		Map<BCcDataId, BCiCompetitionProvider> tmpCompetitionIdMap = new HashMap<>(competitionList.size());
		Map<String, BCiCompetitionProvider> tmpCompetitionCodeMap = new HashMap<>(competitionList.size());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		for (BCcCompetitionEO competitionEO : competitionList) {
			Date displayEndDate = competitionEO.getDisplayUntil();
			Date evaluationEndDate = competitionEO.getEvaluationUntil();

			if (currentDate.after(displayEndDate) && currentDate.after(evaluationEndDate)) {
				continue;
			}

			initializeProvider(competitionEO, tmpCompetitionIdMap, tmpCompetitionCodeMap);
		}

		competitionIdMap = tmpCompetitionIdMap;
		competitionCodeMap = tmpCompetitionCodeMap;
	}

	/**
	 * Initializes the provider for the competition
	 *
	 * @param aCompetitionEO the competition
	 * @param aCompetitionIdMap the competition provider map
	 * @param aCompetitionCodeMap the competition provider map
	 * @return the provider for the competition
	 */
	private synchronized BCiCompetitionProvider initializeProvider(
			BCcCompetitionEO aCompetitionEO,
			Map<BCcDataId, BCiCompetitionProvider> aCompetitionIdMap,
			Map<String, BCiCompetitionProvider> aCompetitionCodeMap) {

		BCiCompetitionProvider provider = createProvider(aCompetitionEO);

		aCompetitionIdMap.put(aCompetitionEO.getCompetitionId(), provider);
		aCompetitionCodeMap.put(aCompetitionEO.getCompetitionCode(), provider);

		return provider;
	}

	/**
	 * Creates the competition provider
	 *
	 * @param aCompetitionEO Competition EO
	 * @return Instance of the provider
	 */
	private BCiCompetitionProvider createProvider(BCcCompetitionEO aCompetitionEO) {
		/* Initialization of supportive services */
		ApplicationContext applicationContext = BCsApplicationContext.getApplicationContext();

		String beanName = competitionProviderRegistrationMap.get(aCompetitionEO.getCompetitionCode());
		if (beanName == null) {
			throw new BCxFatalException("There is no provider for the competition [" + aCompetitionEO.getCompetitionCode() + "]!");
		}

		if (!applicationContext.isPrototype(beanName)) {
			throw new BCxFatalException("The scope of the provider [" + beanName + "] must be [prototype]!");
		}

		BCiCompetitionProvider provider = (BCiCompetitionProvider) applicationContext.getBean(beanName, new Object[] {
				aCompetitionEO.getCompetitionId()
		});
		return provider;
	}

	private static class BCcSaleEvaluationDataCache {

		private final Supplier<Map<BCcDataId, List<BCcTrophySaleEvaluationEO>>> frozenTrophyEvaluationResolver;
		private Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> frozenTrophyEvaluationMap = null;

		/**
		 * @param aFrozenTrophyEvaluationResolver frozen trophy evaluation resolver
		 */
		BCcSaleEvaluationDataCache(Supplier<Map<BCcDataId, List<BCcTrophySaleEvaluationEO>>> aFrozenTrophyEvaluationResolver) {
			frozenTrophyEvaluationResolver = aFrozenTrophyEvaluationResolver;
		}

		/**
		 * @return the frozenTrophyEvaluationMap
		 */
		public Map<BCcDataId, List<BCcTrophySaleEvaluationEO>> getFrozenTrophyEvaluationMap() {
			if (frozenTrophyEvaluationMap == null) {
				frozenTrophyEvaluationMap = frozenTrophyEvaluationResolver.get();
			}

			return frozenTrophyEvaluationMap;
		}
	}

}
