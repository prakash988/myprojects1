package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCustomActionPostProcessingType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnExtraLotteryTicketType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcCompetitionCustomActionResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionCustomActionResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.bl.core.prize.BCiPrizeCoreService;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSpinningWheelDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcExtraCustomLotteryTicketDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcExtraLotteryTicketDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcExtraLotteryTicketEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcExtraRankingLotteryTicketDefinitionEO;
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
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionLotteryProvider}
 * </p>
 * <p>
 * Description: Sales competition lottery provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 15.9.2012 15:02:24
 */
public abstract class BCcSalesCompetitionLotteryProvider implements BCiSalesCompetitionLotteryProvider {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiPrizeCoreService prizeCoreService;

	private final BCcDataId lotterySaleEvaluationGroupId;
	private BCnLotteryType lotteryType;
	private BCcDataId lotteryId;

	private Date globalSaleRegistrationStartDate;
	private Date globalSaleRegistrationEndDate;

	private List<BCcExtraLotteryTicketDefinition> extraLotteryTicketDefinitionList;

	private Map<String, String> lotteryDrawStrategyRegistrationMap;
	private Map<String, BCiSalesCompetitionLotteryDrawStrategy> lotteryDrawStrategyMap;
	private final Random random = new Random();

	/**
	 * Constructs {@link BCcSalesCompetitionLotteryProvider}
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
		super();
		lotterySaleEvaluationGroupId = aLotterySaleEvaluationGroupId;
	}

	/**
	 * Initializes sales competition lottery provider
	 */
	@PostConstruct
	protected void initialize() {

		/* Initialize supportive services */
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				lotterySaleEvaluationGroupId,
				LockMode.NONE);

		BCcLotteryEO lotteryEO = lotterySaleEvaluationGroupEO.getLottery();
		lotteryId = lotteryEO.getLotteryId();
		lotteryType = lotteryEO.getLotteryType();

		/* Lottery validation */
		validateLottery(lotteryEO);

		/* Initialization of sales competition data */
		BCcSaleEvaluationGroupEO saleEvaluationGroupEO = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup();
		BCcSalesCompetitionEO salesCompetitionEO = saleEvaluationGroupEO.getSalesCompetition();

		globalSaleRegistrationStartDate = salesCompetitionEO.getSaleRegistrationStartDate();
		globalSaleRegistrationEndDate = salesCompetitionEO.getSaleRegistrationEndDate();

		/* Initialization of extra lottery ticket definitions */
		Collection<BCcExtraLotteryTicketDefinitionEO> extraLotteryTicketDefinitionCollection = lotterySaleEvaluationGroupEO.getExtraLotteryTicketDefinitionCollection();

		List<BCcExtraLotteryTicketDefinition> tmpExtraLotteryTicketDefinitionList = new ArrayList<>(
				extraLotteryTicketDefinitionCollection.size());
		for (BCcExtraLotteryTicketDefinitionEO extraLotteryTicketDefinitionEO : extraLotteryTicketDefinitionCollection) {
			BCnExtraLotteryTicketType extraLotteryTicketType = extraLotteryTicketDefinitionEO.getExtraLotteryTicketType();
			BCcExtraLotteryTicketDefinition extraLotteryTicketDefinition;
			if (BCnExtraLotteryTicketType.RANKING.equals(extraLotteryTicketType)) {
				BCcExtraRankingLotteryTicketDefinitionEO extraRankingLotteryTicketDefinitionEO = lotteryDAO.getExtraLotteryTicketDefinition(
						BCcExtraRankingLotteryTicketDefinitionEO.class,
						extraLotteryTicketDefinitionEO.getExtraLotteryTicketDefinitionId(),
						LockMode.NONE);
				extraLotteryTicketDefinition = new BCcExtraRankingLotteryTicketDefinition(extraRankingLotteryTicketDefinitionEO);
			}
			else if (BCnExtraLotteryTicketType.CUSTOM.equals(extraLotteryTicketType)) {
				BCcExtraCustomLotteryTicketDefinitionEO extraCustomLotteryTicketDefinitionEO =
						lotteryDAO.getExtraLotteryTicketDefinition(
								BCcExtraCustomLotteryTicketDefinitionEO.class,
								extraLotteryTicketDefinitionEO.getExtraLotteryTicketDefinitionId(),
								LockMode.NONE);
				extraLotteryTicketDefinition = new
						BCcExtraCustomLotteryTicketDefinition(extraCustomLotteryTicketDefinitionEO);
			}
			else {
				throw new BCxFatalException("Unknown extra lottery ticket type [" + extraLotteryTicketType
						+ "]!");
			}

			tmpExtraLotteryTicketDefinitionList.add(extraLotteryTicketDefinition);
		}
		extraLotteryTicketDefinitionList = Collections.unmodifiableList(tmpExtraLotteryTicketDefinitionList);

		/* Initialization of lottery draw strategies */
		lotteryDrawStrategyRegistrationMap = new HashMap<>();
		registerLotteryDrawStrategies();
		initializeLotteryDrawStrategies(lotterySaleEvaluationGroupEO);

		initializeProvider(lotterySaleEvaluationGroupEO);
	}

	@Override
	public final BCcDataId getLotterySaleEvaluationGroupId() {
		return lotterySaleEvaluationGroupId;
	}

	@Override
	public final BCnLotteryType getLotteryType() {
		return lotteryType;
	}

	/**
	 * @return the identifier of the lottery
	 */
	protected final BCcDataId getLotteryId() {
		return lotteryId;
	}

	/**
	 * Gets global sale registration start date
	 *
	 * @return global sale registration start date
	 */
	protected final Date getGlobalSaleRegistrationStartDate() {
		return globalSaleRegistrationStartDate;
	}

	/**
	 * Gets global sale registration end date
	 *
	 * @return global sale registration end date
	 */
	protected final Date getGlobalSaleRegistrationEndDate() {
		return globalSaleRegistrationEndDate;
	}

	/**
	 * @return the list of extra lottery ticket definitions
	 */
	protected final List<BCcExtraLotteryTicketDefinition> getExtraLotteryTicketDefinitionList() {
		return extraLotteryTicketDefinitionList;
	}

	/**
	 * @return the code for the default lottery draw strategy
	 */
	protected abstract String getDefaultLotteryDrawStrategyCode();

	@Override
	public final BCiLotterySaleEvaluationResult evaluateSaleRegistration(
			BCcDataId aSaleRegistrationId,
			Integer aSaleRegistrationPoints,
			Integer aSaleRegistrationCoins) {

		/* Initialization of supportive services */
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		/* Resolves sale registration */
		BCcSaleRegistrationEO saleRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

		boolean saleRegistrationValid = evaluateLotteryValidity(saleRegistrationEO);
		if (!saleRegistrationValid) {
			return null;
		}

		Integer coins = resolveCoins(saleRegistrationEO, aSaleRegistrationCoins);
		Integer lotteryTickets = resolveLotteryTickets(saleRegistrationEO);

		if ((coins == null || coins < 1) && (lotteryTickets == null || lotteryTickets < 1)) {
			return null;
		}

		return new BCcLotterySaleEvaluationResult(coins, lotteryTickets);
	}

	@Override
	public boolean resolveIsPossibleToDeleteSaleRegistration(BCcDataId aSaleRegistrationId) {
		/* the false value is not supported! */
		return true;
	}

	/**
	 * Evaluates validity of the sale registration for the lottery
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 */
	protected abstract boolean evaluateLotteryValidity(BCcSaleRegistrationEO aSaleRegistrationEO);

	/**
	 * Resolves number of coins
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aSaleRegistrationCoins sale registration coins
	 * @return number of coins
	 */
	protected Integer resolveCoins(BCcSaleRegistrationEO aSaleRegistrationEO, Integer aSaleRegistrationCoins) {
		return BCsCommonUtils.coalesce(aSaleRegistrationCoins, 0);
	}

	/**
	 * Resolves number of lottery tickets
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @return number of lottery tickets
	 */
	protected abstract Integer resolveLotteryTickets(BCcSaleRegistrationEO aSaleRegistrationEO);

	@Override
	public final void updateSalesmanLottery(
			BCiCompetitionScope aCompetitionScope,
			boolean aIsSalesmanParticipating) {
		/* Initialization of supportive services */
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		/* Resolve data */
		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aCompetitionScope.getSalesmanId(), LockMode.NONE);

		BCcLotteryEvaluationEO lotteryEvaluationEO = lotteryDAO.findLotteryEvaluation(
				lotterySaleEvaluationGroupId,
				salesmanEO.getSalesmanId());

		BCiSalesCompetitionLotteryEvaluationResult salesmanLotteryEvaluationResult;
		if (aIsSalesmanParticipating) {
			salesmanLotteryEvaluationResult = evaluateSalesmanLottery(aCompetitionScope);
		}
		else {
			salesmanLotteryEvaluationResult = null;
		}

		if (lotteryEvaluationEO != null) {
			if (salesmanLotteryEvaluationResult != null) {
				if (!BCsObjectUtils.objectsEqual(
						salesmanLotteryEvaluationResult.getCoins(),
						lotteryEvaluationEO.getCoins(),
						true)) {
					lotteryEvaluationEO.setCoins(salesmanLotteryEvaluationResult.getCoins());
				}

				if (!BCsObjectUtils.objectsEqual(
						salesmanLotteryEvaluationResult.getExtraCoins(),
						lotteryEvaluationEO.getExtraCoins(),
						true)) {
					lotteryEvaluationEO.setExtraCoins(salesmanLotteryEvaluationResult.getExtraCoins());
				}

				if (!BCsObjectUtils.objectsEqual(
						salesmanLotteryEvaluationResult.getLotteryTickets(),
						lotteryEvaluationEO.getLotteryTickets(),
						true)) {
					lotteryEvaluationEO.setLotteryTickets(salesmanLotteryEvaluationResult.getLotteryTickets());
				}

				if (!BCsObjectUtils.objectsEqual(
						salesmanLotteryEvaluationResult.getExtraLotteryTickets(),
						lotteryEvaluationEO.getExtraLotteryTickets(),
						true)) {
					lotteryEvaluationEO.setExtraLotteryTickets(salesmanLotteryEvaluationResult.getExtraLotteryTickets());
				}

			}
			else {
				lotteryDAO.deleteLotteryEvaluation(lotteryEvaluationEO);
			}
		}
		else {
			if (salesmanLotteryEvaluationResult != null) {
				BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
						lotterySaleEvaluationGroupId,
						LockMode.NONE);

				BCcLotteryEvaluationEO newLotteryEvaluationEO = new BCcLotteryEvaluationEO();
				newLotteryEvaluationEO.setLotterySaleEvaluationGroup(lotterySaleEvaluationGroupEO);
				newLotteryEvaluationEO.setSalesman(salesmanEO);
				newLotteryEvaluationEO.setCoins(salesmanLotteryEvaluationResult.getCoins());
				newLotteryEvaluationEO.setExtraCoins(salesmanLotteryEvaluationResult.getExtraCoins());
				newLotteryEvaluationEO.setLotteryTickets(salesmanLotteryEvaluationResult.getLotteryTickets());
				newLotteryEvaluationEO.setExtraLotteryTickets(salesmanLotteryEvaluationResult.getExtraLotteryTickets());

				lotteryDAO.insertLotteryEvaluation(newLotteryEvaluationEO);
			}
		}
	}

	/**
	 * Evaluates salesman lottery
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @return evaluation result
	 */
	protected BCiSalesCompetitionLotteryEvaluationResult evaluateSalesmanLottery(BCiCompetitionScope aCompetitionScope) {

		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		Integer saleCoins = lotteryDAO.resolveLotterySaleEvaluationCoinCount(
				lotterySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());
		Integer trophyCoins = trophyDAO.resolveTrophyCoins(null, lotterySaleEvaluationGroupId, aCompetitionScope.getSalesmanIdSet());
		Integer coins = BCsCommonUtils.sumIntegers(saleCoins, trophyCoins);

		Integer extraCoins = lotteryDAO.resolveExtraCoinTotalCount(
				lotterySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());

		Integer saleLotteryTickets = lotteryDAO.resolveLotterySaleEvaluationLotteryTicketCount(
				lotterySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());
		Integer trophyLotteryTickets = trophyDAO.resolveTrophyLotteryTickets(
				lotterySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());
		Integer lotteryTickets = BCsCommonUtils.sumIntegers(saleLotteryTickets, trophyLotteryTickets);

		Integer extraLotteryTickets = lotteryDAO.resolveExtraLotteryTicketTotalCount(
				lotterySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());

		if ((coins == null) && (extraCoins == null) && (lotteryTickets == null) && (extraLotteryTickets == null)) {
			return null;
		}

		return new BCcSalesCompetitionLotteryEvaluationResult(
				coins == null ? 0 : coins,
				extraCoins == null ? 0 : extraCoins,
				lotteryTickets == null ? 0 : lotteryTickets,
				extraLotteryTickets == null ? 0 : extraLotteryTickets);
	}

	@Override
	public boolean resolveIsLotteryAccessible() {
		BCcDataId lotteryPeriodId = resolveCurrentLotteryPeriodId(null, false);
		return lotteryPeriodId != null;
	}

	@Override
	public BCcDataId resolveCurrentLotteryPeriodId(Date aReferenceDate) {

		BCcDataId lotteryPeriodId = resolveCurrentLotteryPeriodId(aReferenceDate, true);
		return lotteryPeriodId;
	}

	private BCcDataId resolveCurrentLotteryPeriodId(Date aReferenceDate, boolean aThrowException) {

		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(lotteryId, LockMode.NONE);

		BCcLotteryPeriodEO lotteryPeriodEO;

		List<BCcLotteryPeriodEO> lotteryPeriodList = resolveValidLotteryPeriodList(lotteryEO);

		if (lotteryPeriodList.size() == 1) {
			lotteryPeriodEO = lotteryPeriodList.stream().findFirst().orElse(null);
		}
		else {
			Date referenceDate = aReferenceDate == null ? BCsDateTimeUtils.createCurrentDate() : aReferenceDate;
			lotteryPeriodEO = lotteryPeriodList.stream()
					.filter((aLotteryPeriodEO) -> aLotteryPeriodEO.getValidUntil().after(referenceDate))
					.min(Comparator.comparing(BCcLotteryPeriodEO::getValidSince))
					.orElse(null);
			if (lotteryPeriodEO == null) {
				lotteryPeriodEO = lotteryPeriodList.stream()
						.max(Comparator.comparing(BCcLotteryPeriodEO::getValidSince))
						.orElse(null);
			}
		}

		if (lotteryPeriodEO == null) {
			if (aThrowException) {
				throw new IllegalStateException("No current lottery period was found for the lottery [" + lotteryId + "]!");
			}
			return null;
		}

		return lotteryPeriodEO.getLotteryPeriodId();
	}

	private List<BCcLotteryPeriodEO> resolveValidLotteryPeriodList(BCcLotteryEO aLotteryEO) {

		Collection<BCcLotteryPeriodEO> lotteryPeriodCollection = aLotteryEO.getLotteryPeriodCollection();

		if (BCnLotteryType.SLOT_MACHINE.equals(lotteryType)) {
			BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
			List<BCcLotteryPeriodEO> lotteryPeriodList = lotteryPeriodCollection.stream()
					.filter(e -> {
						BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(e.getLotteryPeriodId(), LockMode.NONE);
						return BCnSlotMachinePeriodState.PUBLISHED.equals(slotMachinePeriodEO.getSlotMachinePeriodState());
					})
					.collect(Collectors.toList());

			return lotteryPeriodList;
		}
		else if (BCnLotteryType.SPINNING_WHEEL.equals(lotteryType)) {
			BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();
			List<BCcLotteryPeriodEO> lotteryPeriodList = lotteryPeriodCollection.stream()
					.filter(e -> {
						BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(e.getLotteryPeriodId(), LockMode.NONE);
						return BCnSpinningWheelPeriodState.PUBLISHED.equals(spinningWheelPeriodEO.getSpinningWheelPeriodState());
					})
					.collect(Collectors.toList());
			return lotteryPeriodList;
		}
		else {
			return new ArrayList<>(lotteryPeriodCollection);
		}
	}

	@Override
	public final void distributeLotteryPrizes(BCcDataId aLotteryPeriodId, boolean aRegenerateNotUsedPrizes) {

		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryPeriodEO lotteryPeriodEO = resolveLotteryPeriod(aLotteryPeriodId, LockMode.PESSIMISTIC_WRITE);
		BCcDataId lotteryPeriodId = lotteryPeriodEO.getLotteryPeriodId();

		Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = lotteryPeriodEO.getLotteryPrizeCategoryCollection();

		if (aRegenerateNotUsedPrizes) {
			List<BCcLotteryDrawEO> lotteryDrawList = lotteryDAO.resolveLotteryDrawList(
					lotteryPeriodId,
					null,
					null,
					null,
					new BCnLotteryDrawState[] {
							BCnLotteryDrawState.FREE
					},
					false,
					null,
					null);

			for (BCcLotteryDrawEO lotteryDrawEO : lotteryDrawList) {
				lotteryDAO.deleteLotteryDraw(lotteryDrawEO);
			}
			lotteryDAO.flush();
		}

		Map<BCcDataId, Integer> usedLotteryPrizeCategoryCountMap = lotteryDAO.resolveLotteryPrizeCategoryCountMap(
				lotteryPeriodId,
				null,
				null,
				null,
				null,
				null,
				null);
		Integer usedLotteryNoPrizeCount = lotteryDAO.resolveLotteryNoPrizeCount(lotteryPeriodId, null, null);

		/* Calculate total number of free draws */
		int totalCount = 0;
		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : lotteryPrizeCategoryCollection) {
			Integer usedPrizeCount = usedLotteryPrizeCategoryCountMap.get(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId());
			Integer difference = BCsCommonUtils.subtractIntegers(lotteryPrizeCategoryEO.getPrizeTotalCount(), usedPrizeCount);
			if (difference > 0) {
				totalCount = totalCount + difference;
			}
		}
		Integer difference = BCsCommonUtils.subtractIntegers(lotteryPeriodEO.getNoPrizeCount(), usedLotteryNoPrizeCount);
		if (difference > 0) {
			totalCount = totalCount + difference;
		}

		/* Initialization of lottery prize category mapping */
		BCcLotteryPrizeCategoryEO[] lotteryPrizeCategoryMapping = new BCcLotteryPrizeCategoryEO[totalCount];

		shuffleLotteryPrizeCategories(
				lotteryPeriodEO,
				lotteryPrizeCategoryMapping,
				usedLotteryPrizeCategoryCountMap,
				usedLotteryNoPrizeCount);

		insertLotteryDraws(lotteryPeriodEO, lotteryPrizeCategoryMapping);
	}

	/**
	 * Distributes the lottery prizes (categories) among all available draws
	 *
	 * @param aLotteryPeriodEO Lottery period EO
	 * @param aLotteryPrizeCategoryMapping Array for lottery prize/category mapping
	 * @param aUsedLotteryPrizeCategoryCountMap Map with number of already assigned lottery
	 * 		prizes/categories
	 * @param aUsedLotteryNoPrizeCount Number of used "no prizes"
	 */
	protected void shuffleLotteryPrizeCategories(
			BCcLotteryPeriodEO aLotteryPeriodEO,
			BCcLotteryPrizeCategoryEO[] aLotteryPrizeCategoryMapping,
			Map<BCcDataId, Integer> aUsedLotteryPrizeCategoryCountMap,
			Integer aUsedLotteryNoPrizeCount) {

		Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = aLotteryPeriodEO.getLotteryPrizeCategoryCollection();

		int totalCount = aLotteryPrizeCategoryMapping.length;

		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : lotteryPrizeCategoryCollection) {
			Integer usedPrizeCount = aUsedLotteryPrizeCategoryCountMap.get(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId());
			Integer difference = BCsCommonUtils.subtractIntegers(lotteryPrizeCategoryEO.getPrizeTotalCount(), usedPrizeCount);

			int prizeCategoryCount = difference == null ? 0 : difference;

			if (prizeCategoryCount > 0) {
				double step = (double) totalCount / (prizeCategoryCount + 1);
				int threshold = (int) (15 * step / 100);
				if (threshold == 0) {
					threshold = 1;
				}

				for (int i = 1; i <= prizeCategoryCount; i++) {
					int attempt = 0;

					boolean finished = false;
					do {
						int index = resolveLotteryPrizeCategoryIndex(i, step, threshold, totalCount, random);

						if (aLotteryPrizeCategoryMapping[index] == null) {
							boolean indexValid = resolveIsLotteryPrizeCategoryIndexValid(aLotteryPeriodEO, index, aLotteryPrizeCategoryMapping);
							if (indexValid) {
								aLotteryPrizeCategoryMapping[index] = lotteryPrizeCategoryEO;
								finished = true;
							}
						}

						if (!finished) {
							attempt++;

							if (attempt > 1000) {
								throw new BCxFatalException("Lottery prizes distribution has failed!");
							}

							if (attempt > 10) {
								int shift;
								if (random.nextInt(2) % 2 == 0) {
									shift = 1;
								}
								else {
									shift = -1;
								}

								while (!finished && (index + shift >= 0) && (index + shift < totalCount)) {
									index = index + shift;

									if (aLotteryPrizeCategoryMapping[index] == null) {
										boolean indexValid = resolveIsLotteryPrizeCategoryIndexValid(
												aLotteryPeriodEO,
												index,
												aLotteryPrizeCategoryMapping);
										if (indexValid) {
											aLotteryPrizeCategoryMapping[index] = lotteryPrizeCategoryEO;
											finished = true;
										}
									}
								}
							}
						}
					}
					while (!finished);
				}
			}
		}
	}

	private int resolveLotteryPrizeCategoryIndex(int aPosition, double aStep, int aThreshold, int aTotalCount, Random aRandom) {

		int index = (int) (aPosition * aStep);
		int shift;

		if (aThreshold == 0) {
			shift = 0;
		}
		else {
			shift = aRandom.nextInt(aThreshold);
			if (aRandom.nextInt(2) % 2 == 0) {
				shift = -1 * shift;
			}
		}

		index = index + shift;
		if (index < 0) {
			index = 0;
		}
		if (index >= aTotalCount) {
			index = aTotalCount - 1;
		}

		return index;
	}

	/**
	 * Resolves whether new index can be used or not
	 *
	 * @param aLotteryPeriodEO the lottery period
	 * @param aNewIndex New index
	 * @param aLotteryPrizeCategoryMapping Current lottery prize category mapping
	 * @return <code>true</code> if the index is valid; otherwise <code>false</code>
	 */
	protected boolean resolveIsLotteryPrizeCategoryIndexValid(
			BCcLotteryPeriodEO aLotteryPeriodEO,
			int aNewIndex,
			BCcLotteryPrizeCategoryEO[] aLotteryPrizeCategoryMapping) {

		int count = aLotteryPrizeCategoryMapping.length;

		boolean conditionFullFiled = true;
		if (aNewIndex > 0) {
			if (aLotteryPrizeCategoryMapping[aNewIndex - 1] != null) {
				conditionFullFiled = false;
			}
		}
		if (aNewIndex < count - 1) {
			if (aLotteryPrizeCategoryMapping[aNewIndex + 1] != null) {
				conditionFullFiled = false;
			}
		}

		return conditionFullFiled;
	}

	/**
	 * Inserts new lottery draws
	 *
	 * @param aLotteryPeriodEO Lottery period EO
	 * @param aLotteryPrizeCategoryMapping Mapping of lottery prize categories
	 */
	private void insertLotteryDraws(BCcLotteryPeriodEO aLotteryPeriodEO, BCcLotteryPrizeCategoryEO[] aLotteryPrizeCategoryMapping) {

		/* Initialization of supportive services */
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		Integer lastSortOrder = lotteryDAO.resolveLastLotteryDrawSortOrder(aLotteryPeriodEO.getLotteryPeriodId());

		int sortOrder = lastSortOrder == null ? 0 : lastSortOrder;

		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : aLotteryPrizeCategoryMapping) {
			sortOrder = sortOrder + 10;

			BCcLotteryDrawEO newLotteryDrawEO = new BCcLotteryDrawEO();
			newLotteryDrawEO.setLotteryPeriod(aLotteryPeriodEO);
			newLotteryDrawEO.setLotteryPrizeCategory(lotteryPrizeCategoryEO);
			newLotteryDrawEO.setLotteryPrize(null);
			newLotteryDrawEO.setNoPrize(lotteryPrizeCategoryEO == null);
			newLotteryDrawEO.setDrawState(BCnLotteryDrawState.FREE);
			newLotteryDrawEO.setDrawDate(null);
			newLotteryDrawEO.setSalesman(null);
			newLotteryDrawEO.setUsedCoins(null);
			newLotteryDrawEO.setUsedExtraCoins(null);
			newLotteryDrawEO.setUsedLotteryTickets(null);
			newLotteryDrawEO.setUsedExtraLotteryTickets(null);
			newLotteryDrawEO.setSortOrder(sortOrder);

			lotteryDAO.insertLotteryDraw(newLotteryDrawEO);
		}
	}

	@Override
	public boolean resolveIsLotteryDrawAvailable(
			BCcDataId aSalesmanId, BCcDataId aLotteryPeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		Integer lotteryNoPrizeCount = lotteryDAO.resolveLotteryNoPrizeCount(aLotteryPeriodId, null, new BCnLotteryDrawState[] {
				BCnLotteryDrawState.FREE
		});

		if (lotteryNoPrizeCount != null && lotteryNoPrizeCount > 0) {
			return true;
		}

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);
		BCiSalesCompetitionLotteryDrawStrategy salesCompetitionLotteryDrawStrategy = resolveLotteryStrategy(salesmanEO.getSalesmanId());

		Map<BCcDataId, Integer> lotteryPrizeCategoryCountMap = lotteryDAO.resolveLotteryPrizeCategoryCountMap(
				aLotteryPeriodId,
				null,
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.FREE
				},
				null,
				null,
				false);
		Map<BCcDataId, Integer> wonLotteryPrizeCategoryCountMap = lotteryDAO.resolveLotteryPrizeCategoryCountMap(
				aLotteryPeriodId,
				null,
				salesmanEO.getSalesmanType(),
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				},
				null,
				null,
				false);

		boolean availablePrizeCategoryExist = lotteryPrizeCategoryCountMap.entrySet().stream().anyMatch(e -> {

			Integer freePrizeCategoryCount = e.getValue();
			if (freePrizeCategoryCount == null || freePrizeCategoryCount < 1) {
				return false;
			}

			Integer wonPrizeCategoryCount = wonLotteryPrizeCategoryCountMap.get(e.getKey());
			if (wonPrizeCategoryCount == null || wonPrizeCategoryCount < 1) {
				return true;
			}

			Integer maxWonPrizeCountForSalesmanType = salesCompetitionLotteryDrawStrategy.resolveMaxWonPrizeCountForSalesmanType(
					e.getKey(),
					salesmanEO.getSalesmanType());

			if (maxWonPrizeCountForSalesmanType != null && maxWonPrizeCountForSalesmanType.compareTo(wonPrizeCategoryCount) > 0) {
				return true;
			}

			return false;
		});

		return availablePrizeCategoryExist;
	}

	@Override
	public final BCiSalesmanLotteryStatus resolveSalesmanLotteryStatus(BCiCompetitionScope aCompetitionScope, BCcDataId aLotteryPeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		List<BCcLotteryEvaluationEO> lotteryEvaluationList = lotteryDAO.getLotteryEvaluationList(
				lotterySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());

		Integer totalCoins = 0;
		Integer totalExtraCoins = 0;
		Integer totalLotteryTickets = 0;
		Integer totalExtraLotteryTickets = 0;

		for (BCcLotteryEvaluationEO lotteryEvaluationEO : lotteryEvaluationList) {
			totalCoins = BCsCommonUtils.sumIntegers(totalCoins, lotteryEvaluationEO.getCoins());
			totalExtraCoins = BCsCommonUtils.sumIntegers(totalExtraCoins, lotteryEvaluationEO.getExtraCoins());
			totalLotteryTickets = BCsCommonUtils.sumIntegers(totalLotteryTickets, lotteryEvaluationEO.getLotteryTickets());
			totalExtraLotteryTickets = BCsCommonUtils.sumIntegers(totalExtraLotteryTickets, lotteryEvaluationEO.getExtraLotteryTickets());
		}

		Map<Boolean, Integer> usedCoinCountMap = lotteryDAO.resolveUsedCoinCountMap(
				lotteryId,
				aCompetitionScope.getSalesmanIdSet(),
				null,
				null);
		Map<Boolean, Integer> usedLotteryTicketCountMap = lotteryDAO.resolveUsedLotteryTicketCountMap(
				lotteryId,
				aCompetitionScope.getSalesmanIdSet(),
				null,
				null);

		Integer usedCoins = usedCoinCountMap.get(false);
		Integer usedExtraCoins = usedCoinCountMap.get(true);
		Integer usedLotteryTickets = usedLotteryTicketCountMap.get(false);
		Integer locUsedExtraLotteryTickets = usedLotteryTicketCountMap.get(true);

		Integer freeCoins = BCsCommonUtils.subtractIntegers(totalCoins, usedCoins);
		Integer freeExtraCoins = BCsCommonUtils.subtractIntegers(totalExtraCoins, usedExtraCoins);
		Integer freeLotteryTickets = BCsCommonUtils.subtractIntegers(totalLotteryTickets, usedLotteryTickets);
		Integer freeExtraLotteryTickets = BCsCommonUtils.subtractIntegers(totalExtraLotteryTickets, locUsedExtraLotteryTickets);

		Map<Boolean, Integer> salesmanLotteryDrawAttemptCountMap = resolveSalesmanLotteryDrawAttemptCountMap(
				aCompetitionScope,
				aLotteryPeriodId,
				freeCoins,
				freeExtraCoins,
				freeLotteryTickets,
				freeExtraLotteryTickets);

		Integer lotteryDrawAttempts = salesmanLotteryDrawAttemptCountMap.get(false);
		Integer lotteryDrawExtraAttempts = salesmanLotteryDrawAttemptCountMap.get(true);

		BCiSalesmanLotteryStatus salesmanLotteryStatus = new BCcSalesmanLotteryStatus(
				totalCoins == null ? 0 : totalCoins,
				totalExtraCoins == null ? 0 : totalExtraCoins,
				usedCoins == null ? 0 : usedCoins,
				usedExtraCoins == null ? 0 : usedExtraCoins,
				totalLotteryTickets == null ? 0 : totalLotteryTickets,
				totalExtraLotteryTickets == null ? 0 : totalExtraLotteryTickets,
				usedLotteryTickets == null ? 0 : usedLotteryTickets,
				locUsedExtraLotteryTickets == null ? 0 : locUsedExtraLotteryTickets,
				lotteryDrawAttempts == null ? 0 : lotteryDrawAttempts,
				lotteryDrawExtraAttempts == null ? 0 : lotteryDrawExtraAttempts);

		return salesmanLotteryStatus;

	}

	@Override
	public Set<BCcDataId> resolveSalesmanWonPrizeCategories(BCiCompetitionScope aCompetitionScope, BCcDataId aLotteryPeriodId) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		List<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryList = lotteryDAO.getLotteryPrizeCategoryList(
				false,
				aCompetitionScope.getSalesmanIdSet());

		Set<BCcDataId> prizeCategoryIdSet = lotteryPrizeCategoryList.stream()
				.map(BCcLotteryPrizeCategoryEO::getLotteryPrizeCategoryId)
				.collect(Collectors.toSet());

		return prizeCategoryIdSet;
	}

	/**
	 * Resolves number of free attempts in lottery draw for the salesman
	 *
	 * @param aCompetitionScope The competition scope
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aFreeCoins number of free coins
	 * @param aFreeExtraCoins number of free extra coins
	 * @param aFreeLotteryTickets Number of free lottery tickets
	 * @param aFreeExtraLotteryTickets Number of free extra lottery tickets
	 * @return number of free attempts in lottery draw
	 */
	protected abstract Map<Boolean, Integer> resolveSalesmanLotteryDrawAttemptCountMap(
			BCiCompetitionScope aCompetitionScope,
			BCcDataId aLotteryPeriodId,
			Integer aFreeCoins,
			Integer aFreeExtraCoins,
			Integer aFreeLotteryTickets,
			Integer aFreeExtraLotteryTickets);

	/**
	 * Resolves whether the salesman has won all possible prizes
	 *
	 * @param aSalesmanIdCollection the identifier of the salesman
	 * @param aLotteryPeriodId the identifier of the lottery period
	 * @param aReferenceDate reference date
	 * @return <code>true</code> if all possible lottery prizes have been won
	 */
	protected boolean resolveSalesmanLotteryPrizesAlreadyWon(
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryPeriodEO lotteryPeriodEO = lotteryDAO.getLotteryPeriod(aLotteryPeriodId, LockMode.NONE);

		Map<BCcDataId, Integer> lotteryPrizeCategoryCountMap = lotteryDAO.resolveLotteryPrizeCategoryCountMap(
				aLotteryPeriodId,
				aSalesmanIdCollection,
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				},
				null,
				aReferenceDate,
				false);
		Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = lotteryPeriodEO.getLotteryPrizeCategoryCollection();
		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : lotteryPrizeCategoryCollection) {
			Integer salesmanPossibleWins = lotteryPrizeCategoryEO.getSalesmanPossibleWins();

			Integer salesmanWonPrizeCount = lotteryPrizeCategoryCountMap.get(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId());
			if (salesmanWonPrizeCount == null) {
				return false;
			}
			if (salesmanWonPrizeCount.compareTo(salesmanPossibleWins) < 0) {
				return false;
			}
		}

		return true;
	}

	@Override
	public final BCcDataId drawSalesmanLottery(
			BCiCompetitionScope aCompetitionScope,
			BCcDataId aLotteryPeriodId,
			boolean aUseExtraLotteryTickets) {

		/* Initialization of supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryPeriodEO lotteryPeriodEO = resolveLotteryPeriod(aLotteryPeriodId, LockMode.PESSIMISTIC_WRITE);

		deleteExpiredLotteryDraws(lotteryPeriodEO);

		BCiSalesmanLotteryStatus salesmanLotteryStatus = resolveSalesmanLotteryStatus(aCompetitionScope, aLotteryPeriodId);

		/* Check whether there are enough lottery tickets */
		Integer attempts = aUseExtraLotteryTickets ? salesmanLotteryStatus.getLotteryDrawExtraAttempts()
				: salesmanLotteryStatus.getLotteryDrawAttempts();
		if (attempts < 1) {
			throw new BCxFatalException("There is not enough lottery draw attempts!");
		}

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aCompetitionScope.getSalesmanId(), LockMode.NONE);

		BCcLotteryDrawEO lotteryDrawEO;
		do {
			lotteryDrawEO = findNextFreeLotteryDraw(lotteryPeriodEO, aCompetitionScope, salesmanLotteryStatus);
			if (lotteryDrawEO == null) {
				throw new BCxFatalException("There is no free lottery draw!");
			}
			lotteryDrawEO = lotteryDAO.getLotteryDraw(lotteryDrawEO.getLotteryDrawId(), LockMode.PESSIMISTIC_WRITE);
		}
		while (!BCnLotteryDrawState.FREE.equals(lotteryDrawEO.getDrawState()));

		BCcLotteryPrizeEO lotteryPrizeEO;
		BCnLotteryDrawState drawState;
		Integer usedCoins;
		Integer usedExtraCoins;
		Integer usedLotteryTickets;
		Integer usedExtraLotteryTickets;

		if (lotteryDrawEO.isNoPrize()) {
			lotteryPrizeEO = null;
			drawState = BCnLotteryDrawState.DRAWN;
		}
		else {
			lotteryPrizeEO = assignSalesmanLotteryPrize(lotteryDrawEO, salesmanEO);
			drawState = lotteryPrizeEO == null ? BCnLotteryDrawState.RESERVED : BCnLotteryDrawState.DRAWN;
		}

		if (aUseExtraLotteryTickets) {
			usedCoins = 0;
			usedLotteryTickets = 0;
			usedExtraCoins = resolveUsedCoins(salesmanEO, lotteryPeriodEO, true);
			usedExtraLotteryTickets = resolveUsedLotteryTickets(salesmanEO, lotteryPeriodEO, true);
		}
		else {
			usedCoins = resolveUsedCoins(salesmanEO, lotteryPeriodEO, false);
			usedLotteryTickets = resolveUsedLotteryTickets(salesmanEO, lotteryPeriodEO, false);
			usedExtraCoins = 0;
			usedExtraLotteryTickets = 0;
		}

		lotteryDrawEO.setLotteryPrize(lotteryPrizeEO);
		lotteryDrawEO.setDrawDate(BCsDateTimeUtils.createCurrentDate());
		lotteryDrawEO.setDrawState(drawState);
		lotteryDrawEO.setSalesman(salesmanEO);
		lotteryDrawEO.setUsedCoins(usedCoins);
		lotteryDrawEO.setUsedExtraCoins(usedExtraCoins);
		lotteryDrawEO.setUsedLotteryTickets(usedLotteryTickets);
		lotteryDrawEO.setUsedExtraLotteryTickets(usedExtraLotteryTickets);

		if (lotteryPrizeEO != null) {
			notifySalesmanLotteryPrizeAssigned(aCompetitionScope, lotteryDrawEO);
		}

		return lotteryDrawEO.getLotteryDrawId();
	}

	/**
	 * Finds next free lottery draw record for the salesman
	 *
	 * @param aLotteryPeriodEO the lottery period
	 * @param aCompetitionScope competition scope
	 * @param aSalesmanLotteryStatus salesman lottery status
	 * @return next free lottery draw record or <code>null</code> if no free lottery draw is available
	 */
	protected BCcLotteryDrawEO findNextFreeLotteryDraw(
			BCcLotteryPeriodEO aLotteryPeriodEO,
			BCiCompetitionScope aCompetitionScope,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCiSalesCompetitionLotteryDrawStrategy lotteryDrawStrategy = resolveLotteryStrategy(aCompetitionScope.getSalesmanId());

		BCcDataId lotteryDrawId = lotteryDrawStrategy.findNextFreeLotteryDraw(
				aLotteryPeriodEO.getLotteryPeriodId(),
				aCompetitionScope,
				aSalesmanLotteryStatus
		);
		if (lotteryDrawId == null) {
			return null;
		}
		else {
			BCcLotteryDrawEO lotteryDrawEO = lotteryDAO.getLotteryDraw(lotteryDrawId, LockMode.NONE);
			return lotteryDrawEO;
		}
	}

	protected BCiSalesCompetitionLotteryDrawStrategy resolveLotteryStrategy(BCcDataId aSalesmanId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryDrawStrategyEO lotteryDrawStrategyEO = lotteryDAO.findLotteryDrawStrategy(lotteryId, aSalesmanId);

		String lotteryDrawStrategyCode;
		if (lotteryDrawStrategyEO == null) {
			lotteryDrawStrategyCode = getDefaultLotteryDrawStrategyCode();
		}
		else {
			lotteryDrawStrategyCode = lotteryDrawStrategyEO.getLotteryDrawStrategyCode();
		}

		BCiSalesCompetitionLotteryDrawStrategy lotteryDrawStrategy = getLotteryDrawStrategy(lotteryDrawStrategyCode);
		return lotteryDrawStrategy;
	}

	/**
	 * Assigns the lottery prize for the lottery draw and the salesman
	 *
	 * @param aLotteryDrawEO the lottery draw EO
	 * @return selected lottery prize or <code>null</code> if the prize can't be automatically
	 * 		selected
	 */
	protected abstract BCcLotteryPrizeEO assignSalesmanLotteryPrize(
			BCcLotteryDrawEO aLotteryDrawEO,
			BCcSalesmanEO aSalesmanEO);

	/**
	 * Resolves number of coins which are used for the lottery draw
	 *
	 * @param aSalesmanEO Salesman EO
	 * @param aLotteryPeriodEO Lottery period EO
	 * @param aUseExtraCoins Indicates whether standard or extra coins are used
	 * @return number of coins
	 */
	protected abstract Integer resolveUsedCoins(BCcSalesmanEO aSalesmanEO, BCcLotteryPeriodEO aLotteryPeriodEO, boolean aUseExtraCoins);

	/**
	 * Resolves number of lottery tickets which are used for the lottery draw
	 *
	 * @param aSalesmanEO Salesman EO
	 * @param aLotteryPeriodEO Lottery period EO
	 * @param aUseExtraLotteryTickets Indicates whether standard or extra lottery tickets are used
	 * @return number of lottery tickets
	 */
	protected abstract Integer resolveUsedLotteryTickets(
			BCcSalesmanEO aSalesmanEO,
			BCcLotteryPeriodEO aLotteryPeriodEO,
			boolean aUseExtraLotteryTickets);

	/**
	 * It deletes the expired lottery draws
	 */
	private void deleteExpiredLotteryDraws(BCcLotteryPeriodEO aLotteryPeriodEO) {
		/* Initialize supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		List<BCcLotteryDrawEO> lotteryDrawList = lotteryDAO.resolveLotteryDrawList(
				aLotteryPeriodEO.getLotteryPeriodId(),
				null,
				null,
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED
				},
				false,
				null,
				null);

		long currentTimeMillis = System.currentTimeMillis();

		for (BCcLotteryDrawEO lotteryDrawEO : lotteryDrawList) {
			lotteryDrawEO = lotteryDAO.getLotteryDraw(lotteryDrawEO.getLotteryDrawId(), LockMode.PESSIMISTIC_WRITE);

			BCnLotteryDrawState drawState = lotteryDrawEO.getDrawState();
			Date drawDate = lotteryDrawEO.getDrawDate();
			if ((BCnLotteryDrawState.RESERVED.equals(drawState))
					&& (currentTimeMillis - drawDate.getTime() > BCsDateTimeUtils.MILLISECONDS_PER_HOUR)) {

				lotteryDrawEO.setDrawDate(null);
				lotteryDrawEO.setDrawState(BCnLotteryDrawState.FREE);
				lotteryDrawEO.setSalesman(null);
				lotteryDrawEO.setUsedCoins(null);
				lotteryDrawEO.setUsedExtraCoins(null);
				lotteryDrawEO.setUsedLotteryTickets(null);
				lotteryDrawEO.setUsedExtraLotteryTickets(null);
			}
		}
	}

	@Override
	public final void updateSalesmanLotteryPrize(
			BCiCompetitionScope aCompetitionScope,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId,
			List<BCiLotteryPrizeParameterValue> aPrizeParameterValueList) {

		/* Initialization of supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(lotteryId, LockMode.PESSIMISTIC_WRITE);

		BCcLotteryDrawEO lotteryDrawEO = lotteryDAO.getLotteryDraw(aLotteryDrawId, LockMode.PESSIMISTIC_WRITE);
		BCcLotteryPeriodEO lotteryPeriodEO = lotteryDrawEO.getLotteryPeriod();
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDrawEO.getLotteryPrizeCategory();

		BCcLotteryPrizeEO lotteryPrizeEO = lotteryDAO.getLotteryPrize(aLotteryPrizeId, LockMode.NONE);

		/* Validation */
		if (!BCsObjectUtils.objectsEqual(lotteryPeriodEO.getLottery(), lotteryEO)) {
			throw new IllegalArgumentException("The lottery draw [" + aLotteryDrawId + "] is connected to the different lottery ["
					+ lotteryEO.getLotteryId() + "]!");
		}
		if (!BCsObjectUtils.objectsEqual(lotteryDrawEO.getSalesmanId(), aCompetitionScope.getSalesmanId())) {
			throw new IllegalArgumentException(
					"The lottery draw [" + aLotteryDrawId + "] is connected to the different salesman [" + aCompetitionScope.getSalesmanId()
							+ "]!");
		}
		if (!BCnLotteryDrawState.RESERVED.equals(lotteryDrawEO.getDrawState())) {
			throw new IllegalArgumentException("The lottery draw [" + aLotteryDrawId + "] is in the state [" + lotteryDrawEO.getDrawState()
					+ "]!");
		}
		if (!BCsObjectUtils.objectsEqual(lotteryPrizeCategoryEO, lotteryPrizeEO.getLotteryPrizeCategory())) {
			throw new IllegalArgumentException("The lottery prize [" + aLotteryPrizeId + "] does not correspond with lottery prize category ["
					+ lotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "]!");
		}

		boolean isLotteryPrizeAvailable = resolveIsLotteryPrizeAvailable(aCompetitionScope, lotteryDrawEO, lotteryPrizeEO);
		if (!isLotteryPrizeAvailable) {
			throw new IllegalStateException(
					"The lottery draw [" + aLotteryDrawId + "] is no longer available for salesman [" + aCompetitionScope.getSalesmanId() + "]!");
		}

		/* Resolves lottery prize comment from the optional parameter */
		List<BCiLotteryPrizeParameterValue> prizeParameterValueList = aPrizeParameterValueList;
		if (prizeParameterValueList == null) {
			prizeParameterValueList = Collections.emptyList();
		}

		Map<BCcDataId, BCcLotteryPrizeParameterDefinitionEO> lotteryPrizeParameterDefinitionMap = lotteryPrizeEO.getLotteryPrizeParameterDefinitionCollection().stream().collect(
				Collectors.toMap(
						BCcLotteryPrizeParameterDefinitionEO::getLotteryPrizeParameterDefinitionId,
						e -> e));

		for (BCiLotteryPrizeParameterValue lotteryPrizeParameterValue : prizeParameterValueList) {

			BCcDataId lotteryPrizeParameterDefinitionId = lotteryPrizeParameterValue.getLotteryPrizeParameterDefinitionId();
			BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = lotteryPrizeParameterDefinitionId != null
					? lotteryPrizeParameterDefinitionMap.remove(lotteryPrizeParameterDefinitionId)
					: null;

			if (lotteryPrizeParameterDefinitionEO == null) {
				throw new IllegalArgumentException("Invalid lottery prize parameter definition !");
			}

			BCcLotteryPrizeParameterValueEO lotteryPrizeParameterValueEO = new BCcLotteryPrizeParameterValueEO();
			lotteryPrizeParameterValueEO.setLotteryDraw(lotteryDrawEO);
			lotteryPrizeParameterValueEO.setLotteryPrizeParameterDefinition(lotteryPrizeParameterDefinitionEO);

			updateLotteryPrizeParameterValue(
					lotteryPrizeParameterValueEO,
					lotteryPrizeParameterDefinitionEO.getParameterType(),
					lotteryPrizeParameterValue);

			lotteryDAO.insertLotteryPrizeParameterValue(lotteryPrizeParameterValueEO);
		}

		BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = lotteryPrizeParameterDefinitionMap.values()
				.stream()
				.filter(BCcLotteryPrizeParameterDefinitionEO::isMandatory)
				.findAny()
				.orElse(null);
		if (lotteryPrizeParameterDefinitionEO != null) {
			throw new IllegalArgumentException(
					"Not all mandatory parameter have been set [" + lotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionId());
		}

		String lotteryPrizeComment = resolveLotteryPrizeComment(lotteryPrizeEO, prizeParameterValueList);

		/* Updates lottery prize */
		lotteryDrawEO.setDrawState(BCnLotteryDrawState.DRAWN);
		lotteryDrawEO.setLotteryPrize(lotteryPrizeEO);
		lotteryDrawEO.setLotteryPrizeComment(lotteryPrizeComment);

		/* Notifies that the salesman lottery prize has been assigned */
		notifySalesmanLotteryPrizeAssigned(aCompetitionScope, lotteryDrawEO);
	}

	@Override
	public boolean resolveIsLotteryPrizeAvailable(
			BCiCompetitionScope aCompetitionScope, BCcDataId aLotteryDrawId, BCcDataId aLotteryPrizeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryDrawEO lotteryDrawEO = lotteryDAO.getLotteryDraw(aLotteryDrawId, LockMode.NONE);
		BCcLotteryPrizeEO lotteryPrizeEO = lotteryDAO.getLotteryPrize(aLotteryPrizeId, LockMode.NONE);

		return resolveIsLotteryPrizeAvailable(aCompetitionScope, lotteryDrawEO, lotteryPrizeEO);

	}

	private boolean resolveIsLotteryPrizeAvailable(
			BCiCompetitionScope aCompetitionScope,
			BCcLotteryDrawEO aLotteryDrawEO,
			BCcLotteryPrizeEO aLotteryPrizeEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aLotteryDrawEO.getLotteryPrizeCategory();
		BCcLotteryPeriodEO lotteryPeriodEO = aLotteryDrawEO.getLotteryPeriod();
		BCcDataId lotteryPeriodId = lotteryPeriodEO.getLotteryPeriodId();

		Map<BCcDataId, Integer> wonLotteryPrizeMap = lotteryDAO.resolveLotteryPrizeCountMap(
				lotteryPeriodId,
				lotteryPrizeCategoryEO.getLotteryPrizeCategoryId(),
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				});
		Map<BCcDataId, Integer> wonSalesmanLotteryPrizeMap = lotteryDAO.resolveLotteryPrizeCountMap(
				lotteryPeriodId,
				lotteryPrizeCategoryEO.getLotteryPrizeCategoryId(),
				aCompetitionScope.getSalesmanId(),
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				});

		BCcDataId lotteryPrizeId = aLotteryPrizeEO.getLotteryPrizeId();
		Integer prizeCount = aLotteryPrizeEO.getPrizeCount();
		Integer salesmanPossibleWins = aLotteryPrizeEO.getSalesmanPossibleWins();

		int totalWonPrizeCount = 0;
		Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = lotteryPrizeCategoryEO.getLotteryPrizeCollection();
		for (BCcLotteryPrizeEO locLotteryPrizeEO : lotteryPrizeCollection) {
			Integer wonPrizeCount = wonSalesmanLotteryPrizeMap.get(locLotteryPrizeEO.getLotteryPrizeId());
			if (wonPrizeCount != null) {
				totalWonPrizeCount = totalWonPrizeCount + wonPrizeCount;
			}
		}

		boolean salesmanPrizeCategoryAvailable = (lotteryPrizeCategoryEO.getSalesmanPossibleWins() == null)
				|| (totalWonPrizeCount < lotteryPrizeCategoryEO.getSalesmanPossibleWins());

		Integer wonPrizeCount = wonLotteryPrizeMap.get(lotteryPrizeId);
		if (wonPrizeCount == null) {
			wonPrizeCount = 0;
		}
		Integer salesmanWonPrizeCount = wonSalesmanLotteryPrizeMap.get(lotteryPrizeId);
		if (salesmanWonPrizeCount == null) {
			salesmanWonPrizeCount = 0;
		}

		boolean outOfStock = !((prizeCount == null) || (wonPrizeCount.compareTo(prizeCount) < 0));
		boolean locSalesmanPrizeAvailable = ((salesmanPossibleWins == null) || (salesmanWonPrizeCount.compareTo(salesmanPossibleWins) < 0));
		boolean available = !outOfStock && salesmanPrizeCategoryAvailable && locSalesmanPrizeAvailable;

		return available;

	}

	/**
	 * Resolves lottery prize comment
	 *
	 * @param aLotteryPrizeEO Lottery prize EO
	 * @param aLotteryPrizeParameterValueList Map with optional parameters
	 * @return lottery prize comment
	 */
	protected abstract String resolveLotteryPrizeComment(
			BCcLotteryPrizeEO aLotteryPrizeEO,
			List<BCiLotteryPrizeParameterValue> aLotteryPrizeParameterValueList);

	/**
	 * Updates lottery prize parameter value
	 *
	 * @param aLotteryPrizeParameterValueEO lottery prize parameter value
	 * @param aLotteryPrizeParameterType parameter type
	 * @param aLotteryPrizeParameterValue lottery prize parameter value
	 */
	private void updateLotteryPrizeParameterValue(
			BCcLotteryPrizeParameterValueEO aLotteryPrizeParameterValueEO,
			BCnLotteryPrizeParameterType aLotteryPrizeParameterType,
			BCiLotteryPrizeParameterValue aLotteryPrizeParameterValue) {

		if (BCnLotteryPrizeParameterType.OPTION.equals(aLotteryPrizeParameterType)) {
			if (aLotteryPrizeParameterValue.getLotteryPrizeParameterDefinitionOptionId() == null) {
				throw new IllegalArgumentException("Invalid lottery prize parameter ! Lottery prize parameter definition option id cant be null!");
			}

			BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

			BCcLotteryPrizeParameterDefinitionOptionEO lotteryPrizeParameterDefinitionOptionEO = lotteryDAO.getLotteryPrizeParameterDefinitionOption(
					aLotteryPrizeParameterValue.getLotteryPrizeParameterDefinitionOptionId(),
					LockMode.NONE);

			if (!BCsObjectUtils.objectsEqual(
					lotteryPrizeParameterDefinitionOptionEO.getLotteryPrizeParameterDefinition().getLotteryPrizeParameterDefinitionId(),
					aLotteryPrizeParameterValue.getLotteryPrizeParameterDefinitionId())) {
				throw new IllegalArgumentException("Invalid lottery prize parameter option definition ["
						+ lotteryPrizeParameterDefinitionOptionEO.getLotteryPrizeParameterDefinitionOptionId() + "]");
			}

			aLotteryPrizeParameterValueEO.setValue(null);
			aLotteryPrizeParameterValueEO.setLotteryPrizeParameterDefinitionOption(lotteryPrizeParameterDefinitionOptionEO);
		}
		else if (BCnLotteryPrizeParameterType.EDIT.equals(aLotteryPrizeParameterType)) {
			if (aLotteryPrizeParameterValue.getLotteryPrizeParameterDefinitionOptionId() != null) {
				throw new IllegalArgumentException(
						"Invalid lottery prize parameter ! Lottery prize parameter definition option id have to be null!");
			}

			aLotteryPrizeParameterValueEO.setValue(aLotteryPrizeParameterValue.getValue());
			aLotteryPrizeParameterValueEO.setLotteryPrizeParameterDefinitionOption(null);
		}
		else {
			throw new IllegalArgumentException("Unsupported lottery prize parameter [" + aLotteryPrizeParameterValue + "]");
		}

	}

	/**
	 * Notifies that the salesman lottery prize has been updated
	 *
	 * @param aCompetitionScope competition scope
	 * @param aLotteryDrawEO Lottery draw EO
	 */
	protected abstract void notifySalesmanLotteryPrizeAssigned(
			BCiCompetitionScope aCompetitionScope,
			BCcLotteryDrawEO aLotteryDrawEO);

	/**
	 * Performs salesman extra lottery ticket custom action
	 *
	 * @param aCompetitionScope Salesman EO
	 * @param aExtraLotteryTicketDefinition Extra lottery ticket definition
	 * @param aEvaluationComment Evaluation comment
	 * @param aResultMessage Result message
	 * @param aPostProcessingType Post processing type
	 * @param aMoreEvaluationsAllowed Indicates whether more evaluation records are allowed or whether
	 * 		there has to be only one record for salesman and the definition
	 * @param aForceUpdateSalesmanTrophies Indicates whether the salesman trophies have to be updated
	 * 		or not
	 * @return custom action result if the action was found and executed; <code>null</code> otherwise
	 */
	protected BCiCompetitionCustomActionResult performSalesmanExtraLotteryTicketCustomAction(
			BCiCompetitionScope aCompetitionScope,
			BCcExtraLotteryTicketDefinition aExtraLotteryTicketDefinition,
			String aEvaluationComment,
			String aResultMessage,
			BCnCustomActionPostProcessingType aPostProcessingType,
			boolean aMoreEvaluationsAllowed,
			boolean aForceUpdateSalesmanTrophies) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		BCcExtraLotteryTicketEvaluationEO extraLotteryTicketEvaluationEO;
		if (aMoreEvaluationsAllowed) {
			extraLotteryTicketEvaluationEO = null;
		}
		else {
			extraLotteryTicketEvaluationEO = lotteryDAO.findExtraLotteryTicketEvaluation(
					aExtraLotteryTicketDefinition.getExtraLotteryTicketDefinitionId(),
					aCompetitionScope.getSalesmanId());
		}

		if (extraLotteryTicketEvaluationEO == null) {
			BCcExtraLotteryTicketDefinitionEO extraLotteryTicketDefinitionEO = lotteryDAO.getExtraLotteryTicketDefinition(
					BCcExtraLotteryTicketDefinitionEO.class,
					aExtraLotteryTicketDefinition.getExtraLotteryTicketDefinitionId(),
					LockMode.NONE);
			BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aCompetitionScope.getSalesmanId(), LockMode.NONE);

			extraLotteryTicketEvaluationEO = new BCcExtraLotteryTicketEvaluationEO();
			extraLotteryTicketEvaluationEO.setExtraLotteryTicketDefinition(extraLotteryTicketDefinitionEO);
			extraLotteryTicketEvaluationEO.setSalesman(salesmanEO);
			extraLotteryTicketEvaluationEO.setCoins(aExtraLotteryTicketDefinition.getCoins());
			extraLotteryTicketEvaluationEO.setLotteryTickets(aExtraLotteryTicketDefinition.getLotteryTickets());
			extraLotteryTicketEvaluationEO.setEvaluationComment(aEvaluationComment);

			lotteryDAO.insertExtraLotteryTicketEvaluation(extraLotteryTicketEvaluationEO);
		}
		else {
			if (!BCsObjectUtils.objectsEqual(
					extraLotteryTicketEvaluationEO.getLotteryTickets(),
					aExtraLotteryTicketDefinition.getLotteryTickets())
					|| !BCsObjectUtils.objectsEqual(
					extraLotteryTicketEvaluationEO.getCoins(),
					aExtraLotteryTicketDefinition.getCoins())) {
				throw new BCxFatalException("Invalid extra lottery ticket evaluation for the definition ["
						+ aExtraLotteryTicketDefinition.getExtraLotteryTicketDefinitionId() + "] and salesman [" + aCompetitionScope.getSalesmanId()
						+ "]!");
			}
		}

		updateSalesmanLottery(aCompetitionScope, true);

		return new BCcCompetitionCustomActionResult(
				BCnMessageType.INFO,
				aResultMessage == null ? "" : aResultMessage,
				aPostProcessingType,
				aForceUpdateSalesmanTrophies);
	}

	/**
	 * Resolves the lottery period
	 *
	 * @param aLotteryPeriodId the identifier of the lottery period
	 * @param aLockMode the lock mode
	 * @return the lottery period
	 */
	protected BCcLotteryPeriodEO resolveLotteryPeriod(BCcDataId aLotteryPeriodId, LockMode aLockMode) {

		BCcDataId lotteryPeriodId;
		if (aLotteryPeriodId == null) {
			lotteryPeriodId = resolveCurrentLotteryPeriodId(null);
		}
		else {
			lotteryPeriodId = aLotteryPeriodId;
		}

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();
		BCcLotteryPeriodEO lotteryPeriodEO = lotteryDAO.getLotteryPeriod(lotteryPeriodId, aLockMode);

		BCcLotteryEO lotteryEO = lotteryPeriodEO.getLottery();
		if (!BCsObjectUtils.objectsEqual(lotteryEO.getLotteryId(), lotteryId)) {
			throw new IllegalArgumentException("Invalid lottery period [" + lotteryPeriodId + "] for the lottery [" + lotteryId + "]");
		}

		return lotteryPeriodEO;
	}

	/**
	 * Validates lottery setting
	 *
	 * @param aLotteryEO Lottery EO
	 */
	protected void validateLottery(BCcLotteryEO aLotteryEO) {

		Collection<BCcLotteryPeriodEO> lotteryPeriodCollection = aLotteryEO.getLotteryPeriodCollection();

		for (BCcLotteryPeriodEO lotteryPeriodEO : lotteryPeriodCollection) {
			validateLotteryPeriod(lotteryPeriodEO);
		}
	}

	/**
	 * Validates lottery period setting
	 *
	 * @param aLotteryPeriodEO Lottery period EO
	 */
	protected void validateLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriodEO) {

		Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = aLotteryPeriodEO.getLotteryPrizeCategoryCollection();
		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : lotteryPrizeCategoryCollection) {
			validateLotteryPrizeCategory(lotteryPrizeCategoryEO);
		}
	}

	/**
	 * Validates lottery prize category setting
	 *
	 * @param aLotteryPrizeCategoryEO Lottery prize category EO
	 */
	protected void validateLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO) {
		Integer prizeTotalCount = aLotteryPrizeCategoryEO.getPrizeTotalCount();

		boolean unlimitedPrizeCount = false;
		Integer validatedPrizeTotalCount = 0;

		Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = aLotteryPrizeCategoryEO.getLotteryPrizeCollection();
		for (BCcLotteryPrizeEO lotteryPrizeEO : lotteryPrizeCollection) {
			Integer prizeCount = lotteryPrizeEO.getPrizeCount();
			if (prizeCount == null) {
				unlimitedPrizeCount = true;
			}
			else {
				validatedPrizeTotalCount = BCsCommonUtils.sumIntegers(validatedPrizeTotalCount, prizeCount);
			}

			validateLotteryPrize(lotteryPrizeEO);
		}

		if (unlimitedPrizeCount) {
			return;
		}

		if (validatedPrizeTotalCount.compareTo(prizeTotalCount) < 0) {
			throw new BCxFatalException("The total number (" + prizeTotalCount + ") of prizes for the prize category ["
					+ aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "] is greater then the sum (" + validatedPrizeTotalCount
					+ ") of particular prizes within this prize category!");
		}
	}

	/**
	 * Validates lottery prize setting
	 *
	 * @param aLotteryPrizeEO Lottery prize EO
	 */
	protected void validateLotteryPrize(BCcLotteryPrizeEO aLotteryPrizeEO) {
		/* HPTASK validate the lottery prize parameter definitions */
	}

	/**
	 * Initializes provider
	 *
	 * @param aLotterySaleEvaluationGroupEO Lottery sale evaluation group EO
	 */
	protected void initializeProvider(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroupEO) {
		/* Nothing to do */
	}

	/**
	 * Registers lottery draw strategies
	 */
	protected void registerLotteryDrawStrategies() {
		/* Nothing to do */
	}

	/**
	 * Registers the lottery draw strategy
	 *
	 * @param aLotteryDrawStrategyCode Lottery code
	 * @param aBeanName Name of the bean
	 */
	protected final void registerLotteryDrawStrategy(String aLotteryDrawStrategyCode, String aBeanName) {
		if (lotteryDrawStrategyRegistrationMap.containsKey(aLotteryDrawStrategyCode)) {
			throw new IllegalArgumentException("There already exists a draw strategy for the lottery [" + aLotteryDrawStrategyCode + "]!");
		}
		lotteryDrawStrategyRegistrationMap.put(aLotteryDrawStrategyCode, aBeanName);
	}

	/**
	 * Initializes lottery draw strategies
	 *
	 * @param aLotterySaleEvaluationGroupEO Lottery sale evaluation group EO
	 */
	private void initializeLotteryDrawStrategies(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroupEO) {

		Map<String, BCiSalesCompetitionLotteryDrawStrategy> tmpLotteryDrawStrategyMap = new HashMap<>(
				lotteryDrawStrategyRegistrationMap.size());
		for (String lotteryDrawStrategyCode : lotteryDrawStrategyRegistrationMap.keySet()) {
			BCiSalesCompetitionLotteryDrawStrategy strategy = createLotteryDrawStrategy(aLotterySaleEvaluationGroupEO, lotteryDrawStrategyCode);
			tmpLotteryDrawStrategyMap.put(lotteryDrawStrategyCode, strategy);
		}

		lotteryDrawStrategyMap = Collections.unmodifiableMap(tmpLotteryDrawStrategyMap);
	}

	/**
	 * Creates the sales competition lottery provider
	 *
	 * @param aLotterySaleEvaluationGroupEO Lottery sale evaluation group EO
	 * @return Instance of the lottery provider
	 */
	private BCiSalesCompetitionLotteryDrawStrategy createLotteryDrawStrategy(
			BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroupEO,
			String aLotteryDrawStrategyCode) {
		/* Initialization of supportive services */
		ApplicationContext applicationContext = BCsApplicationContext.getApplicationContext();

		String beanName = lotteryDrawStrategyRegistrationMap.get(aLotteryDrawStrategyCode);
		if (beanName == null) {
			throw new BCxFatalException("There is no lottery draw strategy [" + aLotteryDrawStrategyCode + "]!");
		}

		if (!applicationContext.isPrototype(beanName)) {
			throw new BCxFatalException("The scope of the lottery draw strategy [" + beanName + "] must be [prototype]!");
		}

		BCiSalesCompetitionLotteryDrawStrategy strategy = (BCiSalesCompetitionLotteryDrawStrategy) applicationContext.getBean(
				beanName,
				new Object[] {
						aLotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId()
				});
		return strategy;
	}

	/**
	 * Gets sales competition lottery draw strategy
	 *
	 * @param aLotteryDrawStrategyCode The code of the lottery draw strategy
	 * @return sales competition lottery draw strategy
	 */
	private BCiSalesCompetitionLotteryDrawStrategy getLotteryDrawStrategy(String aLotteryDrawStrategyCode) {
		BCiSalesCompetitionLotteryDrawStrategy strategy = lotteryDrawStrategyMap.get(aLotteryDrawStrategyCode);
		if (strategy == null) {
			throw new BCxFatalException("There is no sales competition lottery draw strategy [" + aLotteryDrawStrategyCode + "]!");
		}
		return strategy;
	}

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * Gets prizeCoreService
	 *
	 * @return prizeCoreService
	 */
	protected final BCiPrizeCoreService getPrizeCoreService() {
		return prizeCoreService;
	}

	protected abstract static class BCcExtraLotteryTicketDefinition {

		private final BCcDataId extraLotteryTicketDefinitionId;
		private final BCnExtraLotteryTicketType extraLotteryTicketType;
		private final Integer coins;
		private final Integer lotteryTickets;

		/**
		 * Constructs {@link BCcExtraLotteryTicketDefinition}
		 *
		 * @param aExtraLotteryTicketDefinitionId Identifier of extra lottery ticket definition
		 * @param aExtraLotteryTicketType Extra lottery ticket type
		 * @param aCoins Number of coins
		 * @param aLotteryTickets Number of lottery tickets
		 */
		public BCcExtraLotteryTicketDefinition(
				BCcDataId aExtraLotteryTicketDefinitionId,
				BCnExtraLotteryTicketType aExtraLotteryTicketType,
				Integer aCoins,
				Integer aLotteryTickets) {
			super();
			extraLotteryTicketDefinitionId = aExtraLotteryTicketDefinitionId;
			extraLotteryTicketType = aExtraLotteryTicketType;
			coins = aCoins;
			lotteryTickets = aLotteryTickets;
		}

		/**
		 * @return the extraLotteryTicketDefinitionId
		 */
		public BCcDataId getExtraLotteryTicketDefinitionId() {
			return extraLotteryTicketDefinitionId;
		}

		/**
		 * @return the extraLotteryTicketType
		 */
		public BCnExtraLotteryTicketType getExtraLotteryTicketType() {
			return extraLotteryTicketType;
		}

		/**
		 * @return the coins
		 */
		public Integer getCoins() {
			return coins;
		}

		/**
		 * @return the lotteryTickets
		 */
		public Integer getLotteryTickets() {
			return lotteryTickets;
		}

	}

	protected static class BCcExtraRankingLotteryTicketDefinition extends BCcExtraLotteryTicketDefinition {

		private final Integer fTopSalesmenCount;

		/**
		 * Constructs {@link BCcExtraRankingLotteryTicketDefinition}
		 *
		 * @param aExtraRankingLotteryTicketDefinitionEO Extra ranking lottery ticket definition EO
		 */
		public BCcExtraRankingLotteryTicketDefinition(
				BCcExtraRankingLotteryTicketDefinitionEO aExtraRankingLotteryTicketDefinitionEO) {
			super(
					aExtraRankingLotteryTicketDefinitionEO.getExtraLotteryTicketDefinitionId(),
					BCnExtraLotteryTicketType.RANKING,
					aExtraRankingLotteryTicketDefinitionEO.getCoins(),
					aExtraRankingLotteryTicketDefinitionEO.getLotteryTickets());
			fTopSalesmenCount = aExtraRankingLotteryTicketDefinitionEO.getTopSalesmenCount();
		}

		/**
		 * @return the topSalesmenCount
		 */
		public Integer getTopSalesmenCount() {
			return fTopSalesmenCount;
		}

	}

	protected static class BCcExtraCustomLotteryTicketDefinition extends BCcExtraLotteryTicketDefinition {

		private final String fExtraLotteryTicketCode;

		/**
		 * Constructs {@link BCcExtraCustomLotteryTicketDefinition}
		 *
		 * @param aExtraCustomLotteryTicketDefinitionEO Extra custom lottery ticket definition EO
		 */
		public BCcExtraCustomLotteryTicketDefinition(
				BCcExtraCustomLotteryTicketDefinitionEO aExtraCustomLotteryTicketDefinitionEO) {
			super(
					aExtraCustomLotteryTicketDefinitionEO.getExtraLotteryTicketDefinitionId(),
					BCnExtraLotteryTicketType.CUSTOM,
					aExtraCustomLotteryTicketDefinitionEO.getCoins(),
					aExtraCustomLotteryTicketDefinitionEO.getLotteryTickets());
			fExtraLotteryTicketCode = aExtraCustomLotteryTicketDefinitionEO.getCustomExtraLotteryTicketCode();
		}

		/**
		 * @return the extraLotteryTicketCode
		 */
		public String getExtraLotteryTicketCode() {
			return fExtraLotteryTicketCode;
		}

	}

}
