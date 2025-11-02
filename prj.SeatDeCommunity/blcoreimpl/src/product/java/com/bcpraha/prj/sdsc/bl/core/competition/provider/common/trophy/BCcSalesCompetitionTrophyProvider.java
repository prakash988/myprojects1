package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyBonusType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyConditionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyConditionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyState;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarFuelType;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCcgdTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.bl.core.prize.BCiPrizeCoreService;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcEnhancedTrophySaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyConditionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionTrophyProvider}
 * </p>
 * <p>
 * Description: Sales competition trophy provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2922 $
 * @date 28.1.2011 19:38:24
 */
public abstract class BCcSalesCompetitionTrophyProvider<TrophyEO extends BCcTrophyEO> implements
		BCiSalesCompetitionTrophyProvider {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiPrizeCoreService prizeCoreService;

	private final BCcDataId trophySaleEvaluationGroupId;
	private final BCiSalesCompetitionTrophySaleEvaluationConfiguration configuration;
	private BCcDataId trophyId;
	private Date trophyActiveSince;
	private Date trophyActiveUntil;
	private Date trophyEvaluationStartDate;
	private Date trophyEvaluationEndDate;
	private Date saleRegistrationStartDate;
	private Date saleRegistrationEndDate;
	private Date firstRegistrationStartDate;
	private Date firstRegistrationEndDate;
	private boolean onlyWonTrophyVisible;
	private BCcDataId lotterySaleEvaluationGroupId;
	private BCcDataId salesmanGroupDefinitionId;
	private BCcDataId competitionId;

	private List<BCcTrophyStepDefinition> trophyStepList;
	private Set<BCnTrophyAwardType> trophyAwardTypeSet;
	private BCnTrophyConditionMode trophyConditionMode;
	private Map<BCnTrophyConditionType, List<BCcTrophyCondition>> trophyConditionMap;

	/**
	 * Constructs {@link BCcSalesCompetitionTrophyProvider}
	 *
	 * @param aTrophySaleEvaluationGroupId Trophy sale evaluation group
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionTrophyProvider(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		super();
		trophySaleEvaluationGroupId = aTrophySaleEvaluationGroupId;
		configuration = aConfiguration;
	}

	/**
	 * Initializes sales competition trophy provider
	 */
	@PostConstruct
	protected void initialize() {
		/* Initialize supportive services */
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroupEO = trophyDAO.getTrophySaleEvaluationGroup(
				trophySaleEvaluationGroupId,
				LockMode.NONE);
		trophyActiveSince = trophySaleEvaluationGroupEO.getTrophyActiveSince();
		trophyActiveUntil = trophySaleEvaluationGroupEO.getTrophyActiveUntil();
		trophyEvaluationStartDate = trophySaleEvaluationGroupEO.getTrophyEvaluationStartDate();
		trophyEvaluationEndDate = trophySaleEvaluationGroupEO.getTrophyEvaluationEndDate();
		saleRegistrationStartDate = trophySaleEvaluationGroupEO.getSaleRegistrationStartDate();
		saleRegistrationEndDate = trophySaleEvaluationGroupEO.getSaleRegistrationEndDate();
		firstRegistrationStartDate = trophySaleEvaluationGroupEO.getFirstRegistrationStartDate();
		firstRegistrationEndDate = trophySaleEvaluationGroupEO.getFirstRegistrationEndDate();
		onlyWonTrophyVisible = trophySaleEvaluationGroupEO.isOnlyWonTrophyVisible();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = trophySaleEvaluationGroupEO.getLotterySaleEvaluationGroup();
		if (lotterySaleEvaluationGroupEO == null) {
			lotterySaleEvaluationGroupId = null;
		}
		else {
			if (!BCsObjectUtils.objectsEqual(
					lotterySaleEvaluationGroupEO.getSaleEvaluationGroup(),
					trophySaleEvaluationGroupEO.getSaleEvaluationGroup())) {
				throw new BCxFatalException("The lottery and the trophy belongs to different sale evaluation group!");
			}
			lotterySaleEvaluationGroupId = lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId();
		}

		BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO = trophySaleEvaluationGroupEO.getSalesmanGroupDefinition();
		if (salesmanGroupDefinitionEO == null) {
			salesmanGroupDefinitionId = null;
		}
		else {
			if (!BCsObjectUtils.objectsEqual(
					salesmanGroupDefinitionEO.getSaleEvaluationGroup(),
					trophySaleEvaluationGroupEO.getSaleEvaluationGroup())) {
				throw new BCxFatalException("The salesman group definition and the trophy belogs to different sale evaluation group!");
			}
			salesmanGroupDefinitionId = salesmanGroupDefinitionEO.getSalesmanGroupDefinitionId();
		}

		competitionId = trophySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId();

		BCcTrophyEO trophyEO = trophySaleEvaluationGroupEO.getTrophy();
		trophyId = trophyEO.getTrophyId();

		/* Initialization of trophy steps */
		Collection<BCcTrophyStepEO> trophyStepCollection = trophyEO.getTrophyStepCollection();
		if (trophyStepCollection.isEmpty()) {
			throw new BCxFatalException("There is no trophy step definition for the trophy [" + trophyEO.getTrophyId() + "]!");
		}
		List<BCcTrophyStepDefinition> trophyStepList = new ArrayList<>(trophyStepCollection.size());
		Set<BCnTrophyAwardType> trophyAwardTypeSet = new HashSet<>();
		for (BCcTrophyStepEO trophyStepEO : trophyStepCollection) {
			updateTrophyAwardType(trophyAwardTypeSet, trophyStepEO);
			trophyStepList.add(new BCcTrophyStepDefinition(trophyStepEO));
		}

		/* Initialization of trophy conditions */
		Map<BCnTrophyConditionType, List<BCcTrophyCondition>> trophyConditionMap = new HashMap<>();
		Collection<BCcTrophyConditionEO> trophyConditionCollection = trophyEO.getTrophyConditionCollection();
		for (BCcTrophyConditionEO trophyConditionEO : trophyConditionCollection) {
			BCnTrophyConditionType trophyConditionType = trophyConditionEO.getTrophyConditionType();

			List<BCcTrophyCondition> trophyConditionList = trophyConditionMap.computeIfAbsent(trophyConditionType, k -> new ArrayList<>());

			trophyConditionList.add(new BCcTrophyCondition(trophyConditionEO));
		}

		this.trophyStepList = Collections.unmodifiableList(trophyStepList);
		this.trophyAwardTypeSet = Collections.unmodifiableSet(trophyAwardTypeSet);
		this.trophyConditionMap = Collections.unmodifiableMap(trophyConditionMap);
		trophyConditionMode = trophyEO.getTrophyConditionMode();

		TrophyEO locReloadedTrophyEO = trophyDAO.getTrophy(getTrophyClass(), trophyId, LockMode.NONE);
		initializeProvider(locReloadedTrophyEO);
	}

	@Override
	public final BCcDataId getTrophySaleEvaluationGroupId() {
		return trophySaleEvaluationGroupId;
	}

	/**
	 * @return the trophyEvaluationStartDate
	 */
	protected final Date getTrophyEvaluationStartDate() {
		return trophyEvaluationStartDate;
	}

	/**
	 * @return the trophyEvaluationEndDate
	 */
	protected final Date getTrophyEvaluationEndDate() {
		return trophyEvaluationEndDate;
	}

	/**
	 * @return the saleRegistrationStartDate
	 */
	protected final Date getSaleRegistrationStartDate() {
		return saleRegistrationStartDate;
	}

	/**
	 * @return the saleRegistrationEndDate
	 */
	protected final Date getSaleRegistrationEndDate() {
		return saleRegistrationEndDate;
	}

	/**
	 * @return the firstRegistrationStartDate
	 */
	protected final Date getFirstRegistrationStartDate() {
		return firstRegistrationStartDate;
	}

	/**
	 * @return the firstRegistrationEndDate
	 */
	protected final Date getFirstRegistrationEndDate() {
		return firstRegistrationEndDate;
	}

	/**
	 * @return the onlyWonTrophyVisible
	 */
	protected boolean isOnlyWonTrophyVisible() {
		return onlyWonTrophyVisible;
	}

	/**
	 * @return lotterySaleEvaluationGroupId
	 */
	protected final BCcDataId getLotterySaleEvaluationGroupId() {
		return lotterySaleEvaluationGroupId;
	}

	/**
	 * @return the identifier of the competition
	 */
	protected final BCcDataId getCompetitionId() {
		return competitionId;
	}

	/**
	 * @return the identifier of the trophy
	 */
	protected final BCcDataId getTrophyId() {
		return trophyId;
	}

	/**
	 * Gets list of trophy steps
	 *
	 * @return list of trophy steps
	 */
	protected final List<BCcTrophyStepDefinition> getTrophyStepList() {
		return trophyStepList;
	}

	/**
	 * Indicates whether at least one trophy step defined the points
	 *
	 * @return <code>true</code> if at least one trophy step defined the points; <code>false</code>
	 * 		otherwise
	 */
	protected final boolean isPointsRelatedTrophy() {
		return trophyAwardTypeSet.contains(BCnTrophyAwardType.POINTS);
	}

	/**
	 * Indicates whether at least one trophy step defined the coins
	 *
	 * @return <code>true</code> if at least one trophy step defined the coins; <code>false</code>
	 * 		otherwise
	 */
	protected final boolean isCoinsRelatedTrophy() {
		return trophyAwardTypeSet.contains(BCnTrophyAwardType.COINS);
	}

	/**
	 * Indicates whether at least one trophy step defined the bonus
	 *
	 * @return <code>true</code> if at least one trophy step defined the bonus; <code>false</code>
	 * 		otherwise
	 */
	protected final boolean isBonusRelatedTrophy() {
		return trophyAwardTypeSet.contains(BCnTrophyAwardType.BONUS);
	}

	/**
	 * Indicates whether at least one trophy step defined the present
	 *
	 * @return <code>true</code> if at least one trophy step defined the present; <code>false</code>
	 * 		otherwise
	 */
	protected final boolean isPresentRelatedTrophy() {
		return trophyAwardTypeSet.contains(BCnTrophyAwardType.PRESENT);
	}

	/**
	 * Indicates whether at least one trophy step defined the lottery tickets
	 *
	 * @return <code>true</code> if at least one trophy step defined the lottery tickets;
	 * 		<code>false</code> otherwise
	 */
	protected final boolean isLotteryTicketsRelatedTrophy() {
		return trophyAwardTypeSet.contains(BCnTrophyAwardType.LOTTERY_TICKETS);
	}

	/**
	 * @return the prizeCoreService
	 */
	protected final BCiPrizeCoreService getPrizeCoreService() {
		return prizeCoreService;
	}

	protected final boolean resolveIsTrophyEvaluationActive() {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if ((trophyActiveSince != null) && (currentDate.before(trophyActiveSince))) {
			return false;
		}
		if ((trophyActiveUntil != null) && (currentDate.after(trophyActiveUntil))) {
			return false;
		}

		return true;
	}

	@Override
	public final BCnTrophyValidityState resolveTrophyValidityState(
			BCcDataId aSaleRegistrationId) {

		boolean isTrophyEvaluationActive = resolveIsTrophyEvaluationActive();
		if (!isTrophyEvaluationActive) {
			return BCnTrophyValidityState.INACTIVE;
		}

		/* Initialization of supportive services */
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		/* Resolves sale registration */
		BCcSaleRegistrationEO saleRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);
		boolean active = resolveSalesmanTrophyActivity(saleRegistrationEO.getSalesmanId());
		if (!active) {
			return BCnTrophyValidityState.INVALID;
		}

		boolean isTrophyValid = evaluateTrophyValidity(saleRegistrationEO);
		return isTrophyValid ? BCnTrophyValidityState.VALID : BCnTrophyValidityState.INVALID;
	}

	@Override
	public boolean resolveIsPossibleToDeleteSaleRegistration(BCcDataId aSaleRegistrationId) {

		boolean isTrophyEvaluationActive = resolveIsTrophyEvaluationActive();
		if (isTrophyEvaluationActive) {
			return true;
		}

		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		BCcSaleRegistrationEO saleRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);
		BCcDataId salesmanId = saleRegistrationEO.getSalesmanId();

		List<BCcEnhancedTrophySaleEvaluationEO> enhancedTrophySaleEvaluationList = trophyDAO.getEnhancedTrophySaleEvaluationList(
				getTrophySaleEvaluationGroupId(),
				Set.of(salesmanId));

		return enhancedTrophySaleEvaluationList.isEmpty();
	}

	/**
	 * Evaluates validity of the sale registration for the trophy
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 */
	protected abstract boolean evaluateTrophyValidity(BCcSaleRegistrationEO aSaleRegistrationEO);

	@Override
	public final void updateSalesmanTrophies(BCiCompetitionScope aCompetitionScope, boolean aIsSalesmanParticipating) {

		boolean isTrophyEvaluationActive = resolveIsTrophyEvaluationActive();
		if (!isTrophyEvaluationActive) {
			return;
		}

		/* Initialization of supportive services */
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();


		/* Resolve data */
		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aCompetitionScope.getSalesmanId(), LockMode.NONE);

		List<BCcTrophyEvaluationEO> trophyEvaluationList = trophyDAO.getTrophyEvaluationList(
				trophySaleEvaluationGroupId,
				List.of(aCompetitionScope.getSalesmanId()));

		Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> salesmanTrophyResultMap;
		if (aIsSalesmanParticipating) {
			boolean locActive = resolveSalesmanTrophyActivity(aCompetitionScope.getSalesmanId());
			if (locActive) {
				salesmanTrophyResultMap = evaluateSalesmanTrophy(aCompetitionScope);
			}
			else {
				salesmanTrophyResultMap = Collections.emptyMap();
			}
		}
		else {
			salesmanTrophyResultMap = Collections.emptyMap();
		}

		for (BCcTrophyEvaluationEO trophyEvaluationEO : trophyEvaluationList) {
			BCcDataId locTrophyStepId = trophyEvaluationEO.getTrophyStepId();

			if (salesmanTrophyResultMap.containsKey(locTrophyStepId)) {
				BCiSalesCompetitionTrophyEvaluationResult locTrophyResult = salesmanTrophyResultMap.remove(locTrophyStepId);

				trophyEvaluationEO.setPoints(locTrophyResult.getPoints());
				trophyEvaluationEO.setCoins(locTrophyResult.getCoins());
				trophyEvaluationEO.setBonus(locTrophyResult.getBonus());
				trophyEvaluationEO.setPresentAwarded(locTrophyResult.getPresentAwarded());
				trophyEvaluationEO.setLotteryTickets(locTrophyResult.getLotteryTickets());
			}
			else {
				trophyDAO.deleteTrophyEvaluation(trophyEvaluationEO);
			}
		}

		if (!salesmanTrophyResultMap.isEmpty()) {

			BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroupEO = trophyDAO.getTrophySaleEvaluationGroup(
					trophySaleEvaluationGroupId,
					LockMode.NONE);

			for (Entry<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> salesmanTrophyEvaluationResultEntry : salesmanTrophyResultMap.entrySet()) {
				BCcDataId locTrophyStepId = salesmanTrophyEvaluationResultEntry.getKey();
				BCiSalesCompetitionTrophyEvaluationResult locTrophyEvaluationResult = salesmanTrophyEvaluationResultEntry.getValue();

				BCcTrophyStepEO trophyStepEO = trophyDAO.getTrophyStep(locTrophyStepId, LockMode.NONE);

				BCcTrophyEvaluationEO newTrophyEvaluationEO = new BCcTrophyEvaluationEO();
				newTrophyEvaluationEO.setTrophySaleEvaluationGroup(trophySaleEvaluationGroupEO);
				newTrophyEvaluationEO.setTrophyStep(trophyStepEO);
				newTrophyEvaluationEO.setSalesman(salesmanEO);
				newTrophyEvaluationEO.setPoints(locTrophyEvaluationResult.getPoints());
				newTrophyEvaluationEO.setCoins(locTrophyEvaluationResult.getCoins());
				newTrophyEvaluationEO.setBonus(locTrophyEvaluationResult.getBonus());
				newTrophyEvaluationEO.setPresentAwarded(locTrophyEvaluationResult.getPresentAwarded());
				newTrophyEvaluationEO.setLotteryTickets(locTrophyEvaluationResult.getLotteryTickets());

				trophyDAO.insertTrophyEvaluation(newTrophyEvaluationEO);
			}
		}
	}

	@Override
	public boolean resolveIsSalesmanTrophyAccessible(BCcDataId aSalesmanId) {

		if (aSalesmanId == null || !isOnlyWonTrophyVisible()) {
			return true;
		}

		BCiTrophyDAO trophyDAO = getDaoManager().getTrophyDAO();
		Integer trophyEvaluationCount = trophyDAO.getTrophyEvaluationCount(trophySaleEvaluationGroupId, null, aSalesmanId, null);
		if (trophyEvaluationCount != null && trophyEvaluationCount > 0) {
			return true;
		}

		return false;
	}

	/**
	 * Resolves the condition how to reach next trophy for the salesman.
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @return the condition how to reach next trophy for the salesman
	 */
	@Override
	public String resolveNextSalesmanTrophyCondition(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	public final BCiSalesmanTrophyStatus resolveSalesmanTrophyStatus(
			BCiCompetitionScope aCompetitionScope, BCcDataId aTrophyStepId) {

		/* Initialization of supportive service */
		BCiTrophyDAO trophyDAO = getDaoManager().getTrophyDAO();

		/* Resolve trophy activity for the salesman */
		boolean active = resolveSalesmanTrophyActivity(aCompetitionScope.getSalesmanId());
		List<BCcTrophyEvaluationEO> trophyEvaluationList = trophyDAO.getTrophyEvaluationList(
				trophySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());

		if (!active && trophyEvaluationList.isEmpty()) {
			return new BCcSalesmanTrophyStatus(
					false,
					true,
					false,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					Collections.emptyList(),
					Collections.emptyList());
		}

		BCnTrophyAwardType[] trophyAwardTypes = trophyAwardTypeSet.toArray(new BCnTrophyAwardType[0]);

		BCcTrophyStepEO lastTrophyStepEO = null;
		Integer totalPoints = isPointsRelatedTrophy() ? 0 : null;
		Integer totalCoins = isCoinsRelatedTrophy() ? 0 : null;
		BigDecimal totalBonus = isBonusRelatedTrophy() ? BigDecimal.ZERO : null;
		Integer totalLotteryTickets = isLotteryTicketsRelatedTrophy() ? 0 : null;

		for (BCcTrophyEvaluationEO trophyEvaluationEO : trophyEvaluationList) {

			BCcTrophyStepEO trophyStepEO = trophyEvaluationEO.getTrophyStep();
			if (lastTrophyStepEO == null || lastTrophyStepEO.getSortOrder().compareTo(trophyStepEO.getSortOrder()) < 0) {
				lastTrophyStepEO = trophyStepEO;
			}

			totalPoints = BCsCommonUtils.sumIntegers(totalPoints, trophyEvaluationEO.getPoints());
			totalCoins = BCsCommonUtils.sumIntegers(totalCoins, trophyEvaluationEO.getCoins());
			totalBonus = BCsCommonUtils.sumBigDecimals(totalBonus, trophyEvaluationEO.getBonus());
			totalLotteryTickets = BCsCommonUtils.sumIntegers(totalLotteryTickets, trophyEvaluationEO.getLotteryTickets());
		}

		BCcDataId lastTrophyStepId = lastTrophyStepEO != null ? lastTrophyStepEO.getTrophyStepId() : null;
		List<BCiTrophyFieldItemOTO> salesmanTrophyStatusCustomFieldList = resolveSalesmanTrophyCustomFieldList(aCompetitionScope);
		List<BCiTrophyFieldItemOTO> trophyAwardFieldList = resolveTrophyAwardFieldList(
				aCompetitionScope,
				aTrophyStepId != null ? aTrophyStepId : lastTrophyStepId);

		boolean isTrophyWonBySalesman = isTrophyWonBySalesman(aCompetitionScope);
		boolean visible = resolveSalesmanTrophyVisibility(isTrophyWonBySalesman);
		BCnTrophyState trophyState = resolveTrophyState();

		return new BCcSalesmanTrophyStatus(
				true,
				visible,
				isTrophyWonBySalesman,
				trophyState,
				lastTrophyStepId,
				trophyAwardTypes,
				totalPoints,
				totalCoins,
				totalBonus,
				totalLotteryTickets,
				trophyAwardFieldList,
				salesmanTrophyStatusCustomFieldList);
	}

	/**
	 * Resolves salesman trophy state
	 *
	 * @return salesman trophy state
	 */
	protected BCnTrophyState resolveTrophyState() {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		if (currentDate.after(trophyActiveUntil)) {
			return BCnTrophyState.CLOSED;
		}
		if (currentDate.before(trophyActiveSince)) {
			return BCnTrophyState.COMING_SOON;
		}

		Date newTrophyEvaluationStartDate = BCsDateTimeUtils.add(trophyActiveSince, BCsDateTimeUtils.MILLISECONDS_PER_DAY * 10);

		if (currentDate.before(newTrophyEvaluationStartDate)) {
			return BCnTrophyState.NEW;
		}
		else {
			return BCnTrophyState.RUNNING;
		}
	}

	@Override
	public final void generateTrophyPrizes() {

		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.findPrizeDefinitionByTrophySaleEvaluationGroupId(trophySaleEvaluationGroupId);
		if (prizeDefinitionEO == null) {
			return;
		}

		BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroupEO = trophyDAO.getTrophySaleEvaluationGroup(
				trophySaleEvaluationGroupId,
				LockMode.NONE);
		if (trophySaleEvaluationGroupEO.isPrizeGenerationExecuted()) {
			return;
		}

		List<BCcTrophyEvaluationEO> trophyEvaluationList = trophyDAO.getTrophyEvaluationList(trophySaleEvaluationGroupId, null);

		for (BCcTrophyEvaluationEO trophyEvaluationEO : trophyEvaluationList) {

			Long prizeCount = prizeDAO.getPrizeCount(null, trophyEvaluationEO.getTrophyEvaluationId());
			if (prizeCount > 0) {
				continue;
			}

			prizeCoreService.createWonPrize(
					prizeDefinitionEO.getPrizeDefinitionId(),
					trophyEvaluationEO.getSalesmanId(),
					null,
					trophyEvaluationEO.getTrophyEvaluationId());
		}

		trophySaleEvaluationGroupEO.setPrizeGenerationExecuted(true);
	}

	private List<BCiTrophyFieldItemOTO> resolveSalesmanTrophyCustomFieldList(BCiCompetitionScope aCompetitionScope) {
		List<BCiTrophyFieldItemOTO> salesmanTrophyCustomFieldList = new ArrayList<>();
		appendBasicSalesmanTrophyStatusCustomFieldList(salesmanTrophyCustomFieldList);
		appendSalesmanTrophyStatusCustomFields(aCompetitionScope, salesmanTrophyCustomFieldList);

		return salesmanTrophyCustomFieldList;
	}

	protected void appendBasicSalesmanTrophyStatusCustomFieldList(List<BCiTrophyFieldItemOTO> aCustomFieldList) {

		if (trophyEvaluationStartDate != null || trophyEvaluationEndDate != null) {
			aCustomFieldList.add(createDateIntervalField(
					"Wertungszeitraum",
					trophyEvaluationStartDate,
					trophyEvaluationEndDate));
		}
		if (saleRegistrationStartDate != null || saleRegistrationEndDate != null) {
			aCustomFieldList.add(createDateIntervalField(
					"Registrierungszeitraum",
					saleRegistrationStartDate,
					saleRegistrationEndDate));
		}
		if (firstRegistrationStartDate != null || firstRegistrationEndDate != null) {
			aCustomFieldList.add(createDateIntervalField(
					"Frist Erstzulassung",
					firstRegistrationStartDate,
					firstRegistrationEndDate));
		}

	}

	protected BCiTrophyFieldItemOTO createDateIntervalField(String aLabel, Date aStartDate, Date aEndDate) {

		StringBuilder sb = new StringBuilder();
		if (aStartDate != null) {
			sb.append(BCsCommonUtils.formatShortDate(aStartDate, LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale()));
			if (aEndDate != null) {
				sb.append(" - ");
			}
		}

		if (aEndDate != null) {
			sb.append(BCsCommonUtils.formatShortDate(aEndDate, LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale()));
		}

		return BCsCompetitionProviderUtils.fillTrophyFieldItemOTO(new BCcgdTrophyFieldItemOTO(), aLabel, sb.toString());

	}

	/**
	 * Resolves salesman trophy custom fields
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @param aCustomFieldList custom field list
	 */
	protected void appendSalesmanTrophyStatusCustomFields(
			BCiCompetitionScope aCompetitionScope,
			List<BCiTrophyFieldItemOTO> aCustomFieldList) {
	}

	/**
	 * Resolves the salesman trophy coins field
	 *
	 * @param aCompetitionScope the identifier of the salesman
	 * @return the coins field
	 */
	protected BCiTrophyFieldItemOTO resolveSalesmanTrophyCoinsField(BCiCompetitionScope aCompetitionScope) {

		if (!isCoinsRelatedTrophy()) {
			return null;
		}

		BCiTrophyDAO trophyDAO = getDaoManager().getTrophyDAO();
		Integer coinCount = trophyDAO.resolveTrophyCoins(trophySaleEvaluationGroupId, null, aCompetitionScope.getSalesmanIdSet());
		if (coinCount == null) {
			coinCount = 0;
		}

		return BCsCompetitionProviderUtils.fillTrophyFieldItemOTO(new BCcgdTrophyFieldItemOTO(), "Coins", coinCount.toString());

	}

	private List<BCiTrophyFieldItemOTO> resolveTrophyAwardFieldList(
			BCiCompetitionScope aCompetitionScope,
			BCcDataId aTrophyStepId) {

		if (trophyAwardTypeSet.isEmpty()) {
			return Collections.emptyList();
		}

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		BCcTrophyStepDefinition trophyStepDefinition = trophyStepList.stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getTrophyStepId(), aTrophyStepId))
				.findFirst()
				.orElse(null);

		AtomicBoolean firstField = new AtomicBoolean(true);
		List<BCiTrophyFieldItemOTO> trophyAwardFieldList = trophyAwardTypeSet.stream()
				.sorted()
				.map(e -> resolveTrophyAwardField(aCompetitionScope, firstField.getAndSet(false), trophyStepDefinition, e))
				.filter(Objects::nonNull)
				.collect(Collectors.toList());
		return trophyAwardFieldList;
	}

	protected abstract BCiTrophyFieldItemOTO resolveTrophyAwardField(
			BCiCompetitionScope aCompetitionScope,
			Boolean aFirstField,
			BCcTrophyStepDefinition aTrophyStepDefinition,
			BCnTrophyAwardType aTrophyAwardType);

	/**
	 * Evaluates salesman trophy points, bonus, presents
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @return Map with assigned evaluation result to each step
	 */
	protected abstract Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> evaluateSalesmanTrophy(BCiCompetitionScope aCompetitionScope);

	/**
	 * Resolves whether the sale registration is valid or not
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @return <code>true</code> if the sale registration is valid; <code>false</code> otherwise
	 */
	protected boolean resolveIsSaleRegistrationValid(BCcSaleRegistrationEO aSaleRegistrationEO) {

		Date registrationDate = aSaleRegistrationEO.getRegistrationDate();
		Date sellingDate = aSaleRegistrationEO.getSellingDate();
		if (sellingDate.before(getTrophyEvaluationStartDate())) {
			return false;
		}
		if (sellingDate.after(getTrophyEvaluationEndDate())) {
			return false;
		}

		Date saleRegistrationStartDate = getSaleRegistrationStartDate();
		if (saleRegistrationStartDate != null) {
			if (registrationDate.before(saleRegistrationStartDate)) {
				if (registrationDate.after(sellingDate) || !configuration.isEarlierSaleRegistrationValid()) {
					return false;
				}
			}
		}

		Date saleRegistrationEndDate = getSaleRegistrationEndDate();
		if (saleRegistrationEndDate != null) {
			if (registrationDate.after(saleRegistrationEndDate)) {
				return false;
			}
		}

		Date firstRegistrationDate = aSaleRegistrationEO.getFirstRegistrationDate();
		Date firstRegistrationStartDate = getFirstRegistrationStartDate();
		if (firstRegistrationStartDate != null) {
			if (firstRegistrationDate == null || firstRegistrationDate.before(firstRegistrationStartDate)) {
				return false;
			}
		}

		Date firstRegistrationEndDate = getFirstRegistrationEndDate();
		if (firstRegistrationEndDate != null) {
			if (firstRegistrationDate == null || firstRegistrationDate.after(firstRegistrationEndDate)) {
				return false;
			}
		}

		boolean fulfilled = resolveIsSaleRegistrationTrophyConditionFulfilled(aSaleRegistrationEO);
		if (!fulfilled) {
			return false;
		}

		return true;
	}

	/**
	 * Resolves whether sale registration fulfills the general trophy conditions
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @return <code>true</code> if the general trophy condition is fulfilled
	 */
	protected boolean resolveIsSaleRegistrationTrophyConditionFulfilled(BCcSaleRegistrationEO aSaleRegistrationEO) {

		Boolean fulfilled = evaluateTrophyCondition(BCnTrophyConditionType.CAR_LINE, aSaleRegistrationEO.getCarLineCode());
		boolean conditionApplied = fulfilled != null;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		fulfilled = evaluateTrophyCondition(BCnTrophyConditionType.CAR_MODEL, aSaleRegistrationEO.getCarModelCode());
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		String carModelEquipment = aSaleRegistrationEO.getCarModelEquipment();
		fulfilled = evaluateTrophyCondition(BCnTrophyConditionType.CAR_EQUIPMENT_LINE, carModelEquipment);
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		BCnCarFuelType carFuelType = aSaleRegistrationEO.getCarFuelType();
		String carFuelTypeCode = carFuelType == null ? null : carFuelType.getItemCode();
		fulfilled = evaluateTrophyCondition(BCnTrophyConditionType.CAR_FUEL_TYPE, carFuelTypeCode);
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		String[] carPrCodeList = aSaleRegistrationEO.getCarPrCodeList();
		fulfilled = evaluateTrophyCondition(BCnTrophyConditionType.CAR_PR_CODE, carPrCodeList);
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		String[] carActionCodeList = aSaleRegistrationEO.getCarActionCodeList();
		fulfilled = evaluateTrophyCondition(BCnTrophyConditionType.CAR_ACTION_CODE, carActionCodeList);
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		fulfilled = evaluateTrophyCondition(BCnTrophyConditionType.CUSTOMER_CATEGORY, aSaleRegistrationEO.getCustomerCategoryCode());
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		fulfilled = evaluateTrophyCondition(BCnTrophyConditionType.CUSTOMER_NAME, aSaleRegistrationEO.getCustomerName1());
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		fulfilled = evaluateTrophyCondition(
				BCnTrophyConditionType.IS_CAR_DIRECT_DELIVERY,
				aSaleRegistrationEO.getCarDeliveredDirectly());
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		fulfilled = evaluateTrophyCondition(
				BCnTrophyConditionType.REGISTRATION_TYPE,
				aSaleRegistrationEO.getRegistrationType().getItemCode());
		conditionApplied = fulfilled != null || conditionApplied;
		fulfilled = evaluateTrophyConditionResult(fulfilled);
		if (fulfilled != null) {
			return fulfilled;
		}

		if (conditionApplied) {
			if (BCnTrophyConditionMode.AND.equals(trophyConditionMode)) {
				return true;
			}
			if (BCnTrophyConditionMode.OR.equals(trophyConditionMode)) {
				return false;
			}
			else {
				throw new IllegalArgumentException("Unsupported condition mode!");
			}
		}
		else {
			return true;
		}

	}

	private Boolean evaluateTrophyConditionResult(Boolean aConditionFulfilled) {
		if (aConditionFulfilled == null) {
			return null;
		}

		if (BCnTrophyConditionMode.AND.equals(trophyConditionMode) && !aConditionFulfilled) {
			return false;
		}
		if (BCnTrophyConditionMode.OR.equals(trophyConditionMode) && aConditionFulfilled) {
			return true;
		}

		return null;
	}

	/**
	 * Resolves count of salesman trophy sale evaluations for the salesman
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @return count of salesman trophy sale evaluations for the salesman
	 */
	protected Integer resolveSalesmanTrophySaleEvaluationCount(BCiCompetitionScope aCompetitionScope) {
		/* Initialization of supportive services */
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		Long salesmanTrophySaleEvaluationCount = trophyDAO.getEnhancedTrophySaleEvaluationCount(
				trophySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());
		return salesmanTrophySaleEvaluationCount != null ? salesmanTrophySaleEvaluationCount.intValue() : null;
	}

	/**
	 * Resolves sum of salesman trophy sale evaluation points for the salesman
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @param aIgnoredSaleRegistrationCount Number of ignored sale registrations
	 * @return sum of salesman trophy sale evaluation points for the salesman
	 */
	protected Integer resolveSalesmanTrophySaleEvaluationPointCount(
			BCiCompetitionScope aCompetitionScope,
			Integer aIgnoredSaleRegistrationCount) {
		/* Initialization of supportive services */
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		if (aIgnoredSaleRegistrationCount == null) {
			Integer salesmanTrophySaleEvaluationPointCount = trophyDAO.resolveTrophySaleEvaluationPointCount(
					trophySaleEvaluationGroupId,
					aCompetitionScope.getSalesmanIdSet());
			return salesmanTrophySaleEvaluationPointCount;
		}
		else {
			List<BCcEnhancedTrophySaleEvaluationEO> enhancedTrophySaleEvaluationList = trophyDAO.getEnhancedTrophySaleEvaluationList(
					trophySaleEvaluationGroupId,
					aCompetitionScope.getSalesmanIdSet());
			enhancedTrophySaleEvaluationList.sort(new BCcEnhancedTrophySaleEvaluationComparator(BCcEnhancedTrophySaleEvaluationEO::getMasterSalesman));

			if (enhancedTrophySaleEvaluationList.size() <= aIgnoredSaleRegistrationCount) {
				return null;
			}

			Integer points = null;
			int i = 0;
			for (BCcEnhancedTrophySaleEvaluationEO enhancedTrophySaleEvaluationEO : enhancedTrophySaleEvaluationList) {
				if (i >= aIgnoredSaleRegistrationCount) {
					points = BCsCommonUtils.sumIntegers(points, enhancedTrophySaleEvaluationEO.getPoints());
				}
				i++;
			}

			return points;
		}
	}

	/**
	 * Resolves sum of salesman trophy sale evaluation coins for the salesman
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @param aIgnoredSaleRegistrationCount Number of ignored sale registrations
	 * @return sum of salesman trophy sale evaluation coins for the salesman
	 */
	protected Integer resolveSalesmanTrophySaleEvaluationCoinCount(
			BCiCompetitionScope aCompetitionScope,
			Integer aIgnoredSaleRegistrationCount) {
		/* Initialization of supportive services */
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		if (aIgnoredSaleRegistrationCount == null) {
			Integer locSalesmanTrophySaleEvaluationCoinCount = trophyDAO.resolveTrophySaleEvaluationCoinCount(
					trophySaleEvaluationGroupId,
					aCompetitionScope.getSalesmanIdSet());
			return locSalesmanTrophySaleEvaluationCoinCount;
		}
		else {
			List<BCcEnhancedTrophySaleEvaluationEO> enhancedTrophySaleEvaluationList = trophyDAO.getEnhancedTrophySaleEvaluationList(
					getTrophySaleEvaluationGroupId(),
					aCompetitionScope.getSalesmanIdSet());
			enhancedTrophySaleEvaluationList.sort(new BCcEnhancedTrophySaleEvaluationComparator(BCcEnhancedTrophySaleEvaluationEO::getMasterSalesman));

			if (enhancedTrophySaleEvaluationList.size() <= aIgnoredSaleRegistrationCount) {
				return null;
			}

			Integer coins = null;
			int i = 0;
			for (BCcEnhancedTrophySaleEvaluationEO enhancedTrophySaleEvaluationEO : enhancedTrophySaleEvaluationList) {
				if (i >= aIgnoredSaleRegistrationCount) {
					coins = BCsCommonUtils.sumIntegers(coins, enhancedTrophySaleEvaluationEO.getCoins());
				}
				i++;
			}

			return coins;
		}
	}

	/**
	 * Resolves sum of salesman trophy sale evaluation lottery tickets for the salesman
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @return sum of salesman trophy sale evaluation lottery tickets for the salesman
	 */
	protected Integer resolveSalesmanTrophySaleEvaluationLotteryTicketCount(BCiCompetitionScope aCompetitionScope) {
		/* Initialization of supportive services */
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		Integer salesmanTrophySaleEvaluationLotteryTicketCount;
		if (lotterySaleEvaluationGroupId != null) {
			salesmanTrophySaleEvaluationLotteryTicketCount = trophyDAO.resolveLotterySaleEvaluationLotteryTicketCount(
					lotterySaleEvaluationGroupId,
					trophySaleEvaluationGroupId,
					aCompetitionScope.getSalesmanIdSet());
		}
		else {
			salesmanTrophySaleEvaluationLotteryTicketCount = trophyDAO.resolveTrophySaleEvaluationLotteryTicketCount(
					trophySaleEvaluationGroupId,
					aCompetitionScope.getSalesmanIdSet());
		}

		return salesmanTrophySaleEvaluationLotteryTicketCount;
	}

	/**
	 * Resolves sum of all salesmen trophy evaluation lottery tickets
	 *
	 * @return sum of all salesmen trophy evaluation lottery tickets
	 */
	protected Integer resolveSalesmenTrophyEvaluationLotteryTicketCount() {
		/* Initialization of supportive services */
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		Integer salesmenTrophyEvaluationLotteryTicketCount = trophyDAO.resolveTrophyLotteryTickets(trophySaleEvaluationGroupId);
		if (salesmenTrophyEvaluationLotteryTicketCount == null) {
			salesmenTrophyEvaluationLotteryTicketCount = 0;
		}
		return salesmenTrophyEvaluationLotteryTicketCount;
	}

	/**
	 * Resolves probability of winning the lottery
	 *
	 * @param aLotteryTickets Number of lottery tickets
	 * @param aTotalLotteryTickets Number of total lottery tickets
	 * @param aLotteryPrizes Number of lottery prizes
	 * @return probability of winning the lottery in percentage
	 */
	protected BigDecimal resolveProbabilityOfWinningLottery(Integer aLotteryTickets, Integer aTotalLotteryTickets, Integer aLotteryPrizes) {
		if ((aLotteryTickets == null) || (aLotteryTickets == 0)) {
			return BigDecimal.ZERO;
		}

		BigDecimal totalLotteryTickets = BigDecimal.valueOf(aTotalLotteryTickets.longValue());

		BigDecimal result = new BigDecimal(aTotalLotteryTickets - aLotteryTickets);
		result = result.divide(totalLotteryTickets, 10, RoundingMode.HALF_UP);
		result = result.pow(aLotteryPrizes);
		result = BigDecimal.ONE.subtract(result);
		result = result.multiply(BigDecimal.valueOf(100));

		return result;
	}

	/**
	 * Resolves count of remaining sales to reach next trophy. Can be <code>null</code> it the trophy
	 * is not related to sales
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @return count of remaining sales to reach next trophy
	 */
	protected abstract Integer resolveRemainingSaleCountForNextSalesmanTrophy(BCiCompetitionScope aCompetitionScope);

	/**
	 * Resolves bonus for single trophy step
	 *
	 * @param aTrophyStepDefinition Trophy step definition
	 * @param aLastWonTrophyStep Indicates if the step is the last one which has been won by the
	 * 		salesman
	 * @param aSalesmanSaleEvaluationCount Number of total salesman sale evaluations which are
	 * 		connected with the trophy
	 * @return bonus for signle trophy step
	 */
	protected BigDecimal resolveSalesmanTrophyStepBonus(
			BCcTrophyStepDefinition aTrophyStepDefinition,
			boolean aLastWonTrophyStep,
			Integer aSalesmanSaleEvaluationCount) {

		BCnTrophyBonusType bonusType = aTrophyStepDefinition.getBonusType();
		if (bonusType == null) {
			return null;
		}
		else if (BCnTrophyBonusType.BONUS_PER_TROPHY_STEP.equals(bonusType)) {
			return aTrophyStepDefinition.getBonus();
		}
		else if (BCnTrophyBonusType.BONUS_PER_CAR.equals(bonusType)) {
			if (aTrophyStepDefinition.getBonus() == null) {
				throw new IllegalStateException("The bonus type has been specified but the bonus value is [null]!");
			}
			if (!aLastWonTrophyStep) {
				return BigDecimal.ZERO;
			}

			return aTrophyStepDefinition.getBonus().multiply(new BigDecimal(aSalesmanSaleEvaluationCount));
		}
		else {
			throw new IllegalStateException("Unsupported bonus type [" + bonusType + "]!");
		}
	}

	/**
	 * Resolves whether the present has been awarded
	 *
	 * @param aTrophyStepDefinition Trophy step definition
	 * @return <code>true</code> if the trophy step present has been awarded; otherwise
	 * 		<code>false</code>
	 */
	protected Boolean resolveSalesmanTrophyStepPresentAwarded(BCcTrophyStepDefinition aTrophyStepDefinition) {
		return aTrophyStepDefinition.isPresent() ? Boolean.TRUE : null;
	}

	/**
	 * Resolves lottery tickets for single trophy step
	 *
	 * @param aTrophyStepDefinition Trophy step definition
	 * @param aCompetitionScope Identifier of the salesman
	 * @return number of lottery tickets for single trophy step
	 */
	protected Integer resolveSalesmanTrophyStepLotteryTickets(
			BCcTrophyStepDefinition aTrophyStepDefinition,
			BCiCompetitionScope aCompetitionScope) {
		if (aTrophyStepDefinition.getLotteryPrizes() != null) {
			Integer lotteryTickets = resolveSalesmanTrophySaleEvaluationLotteryTicketCount(aCompetitionScope);
			if (lotteryTickets == null) {
				lotteryTickets = 0;
			}
			return lotteryTickets;
		}
		else {
			return null;
		}
	}

	/**
	 * Resolves if the salesman trophy step is available for the salesman. Some trophies can be
	 * limited
	 *
	 * @param aTrophyStepDefinition Trophy step definition
	 * @param aCompetitionScope competition scope
	 * @param aEvaluateTrophySales Indicates whether trophy sales are evaluated when there are more
	 * 		potential winners
	 * @return <code>true</code> if the trophy step is still available for the salesman;
	 * 		<code>false</code> otherwise
	 */
	protected boolean resolveSalesmanTrophyStepAvailable(
			BCcTrophyStepDefinition aTrophyStepDefinition,
			BCiCompetitionScope aCompetitionScope,
			boolean aEvaluateTrophySales) {

		Integer trophyLimit = aTrophyStepDefinition.getTrophyLimit();
		if (trophyLimit == null) {
			return true;
		}

		/* Initialization of supportive services */
		BCiDaoManager daoManager = getDaoManager();

		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		Integer trophyEvaluationCount = trophyDAO.getTrophyEvaluationCount(
				getTrophySaleEvaluationGroupId(),
				aTrophyStepDefinition.getTrophyStepId(),
				null,
				aCompetitionScope.getSalesmanIdSet());

		if (trophyEvaluationCount.compareTo(trophyLimit) < 0) {
			return true;
		}

		if (aEvaluateTrophySales) {

			List<BCcEnhancedTrophySaleEvaluationEO> enhancedTrophySaleEvaluationList = trophyDAO.getEnhancedTrophySaleEvaluationList(
					getTrophySaleEvaluationGroupId(),
					null);
			enhancedTrophySaleEvaluationList.sort(new BCcEnhancedTrophySaleEvaluationComparator(BCcEnhancedTrophySaleEvaluationEO::getMasterSalesman));

			List<BCcSalesmanLastSaleRegistration> salesmanLastSaleRegistrationList = new ArrayList<>();

			int requiredTrophySaleEvaluationCount = aTrophyStepDefinition.getCount();
			BCcDataId currentSalesmanId = null;
			int currentSalesmanTrophySaleEvaluationCount = 0;
			for (BCcEnhancedTrophySaleEvaluationEO enhancedTrophySaleEvaluationEO : enhancedTrophySaleEvaluationList) {

				if (!BCsObjectUtils.objectsEqual(currentSalesmanId, enhancedTrophySaleEvaluationEO.getMasterSalesmanId())) {
					currentSalesmanId = enhancedTrophySaleEvaluationEO.getMasterSalesmanId();
					currentSalesmanTrophySaleEvaluationCount = 0;
				}

				currentSalesmanTrophySaleEvaluationCount++;

				if (currentSalesmanTrophySaleEvaluationCount == requiredTrophySaleEvaluationCount) {
					salesmanLastSaleRegistrationList.add(new BCcSalesmanLastSaleRegistration(
							enhancedTrophySaleEvaluationEO.getMasterSalesmanId(),
							enhancedTrophySaleEvaluationEO.getRegistrationDate()));
				}
			}

			Collections.sort(salesmanLastSaleRegistrationList);

			int locPosition = 0;
			for (BCcSalesmanLastSaleRegistration salesmanLastSaleRegistration : salesmanLastSaleRegistrationList) {
				locPosition++;
				if (BCsObjectUtils.objectsEqual(salesmanLastSaleRegistration.getSalesmanId(), aCompetitionScope.getSalesmanId())) {
					return locPosition <= trophyLimit;
				}
			}

		}
		return false;
	}

	/**
	 * Resolves whether the trophy is active for the competition or not
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return <code>true</code> if the trophy is active for the salesman; otherwise
	 * 		<code>false</code>
	 */
	protected boolean resolveSalesmanTrophyActivity(BCcDataId aSalesmanId) {

		if (salesmanGroupDefinitionId == null) {
			return true;
		}

		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		BCcSalesmanGroupEO salesmanGroupEO = salesCompetitionDAO.findSalesmanGroup(
				salesmanGroupDefinitionId,
				aSalesmanId);

		return salesmanGroupEO != null;
	}

	/**
	 * Resolves whether the trophy is visible or not
	 *
	 * @param aIsTrophyWonBySalesman indicates whether the trophy has been won by salesman
	 * @return <code>true</code> if the trophy is visible; otherwise <code>false</code>
	 */
	protected boolean resolveSalesmanTrophyVisibility(boolean aIsTrophyWonBySalesman) {

		if (aIsTrophyWonBySalesman || !isOnlyWonTrophyVisible()) {
			return true;
		}

		return false;
	}

	/**
	 * Resolves whether the trophy is won by salesman
	 *
	 * @param aCompetitionScope the competition scope
	 * @return <code>true</code> if the trophy is won; otherwise <code>false</code>
	 */
	protected boolean isTrophyWonBySalesman(BCiCompetitionScope aCompetitionScope) {
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();
		List<BCcTrophyEvaluationEO> trophyEvaluationList = trophyDAO.getTrophyEvaluationList(
				trophySaleEvaluationGroupId,
				aCompetitionScope.getSalesmanIdSet());

		return !trophyEvaluationList.isEmpty();
	}

	/**
	 * Updates trophy award type
	 *
	 * @param aTrophyAwardTypeSet Trophy award type set
	 * @param aTrophyStepEO Trophy step EO
	 */
	protected void updateTrophyAwardType(Set<BCnTrophyAwardType> aTrophyAwardTypeSet, BCcTrophyStepEO aTrophyStepEO) {
		if (aTrophyStepEO.getPoints() != null) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.POINTS);
		}
		if (aTrophyStepEO.getCoins() != null) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.COINS);
		}
		if (aTrophyStepEO.getBonus() != null) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.BONUS);
		}
		if (aTrophyStepEO.getPresentName() != null) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.PRESENT);
		}
		if (aTrophyStepEO.getLotteryPrizes() != null) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.LOTTERY_TICKETS);
		}
	}

	/**
	 * Evaluates the trophy condition for strings
	 *
	 * @param aTrophyConditionType Trophy condition types
	 * @param aValues tested values
	 * @return result
	 */
	protected final Boolean evaluateTrophyCondition(BCnTrophyConditionType aTrophyConditionType, String... aValues) {
		return evaluateTrophyCondition(aTrophyConditionType, String.class, aValues);
	}

	/**
	 * Evaluates the trophy condition for integers
	 *
	 * @param aTrophyConditionType Trophy condition types
	 * @param aValues tested values
	 * @return result
	 */
	protected final Boolean evaluateTrophyCondition(BCnTrophyConditionType aTrophyConditionType, Integer... aValues) {
		return evaluateTrophyCondition(aTrophyConditionType, Integer.class, aValues);
	}

	/**
	 * Evaluates the trophy condition for booleans
	 *
	 * @param aTrophyConditionType Trophy condition types
	 * @param aValues tested values
	 * @return result
	 */
	protected final Boolean evaluateTrophyCondition(BCnTrophyConditionType aTrophyConditionType, Boolean... aValues) {
		return evaluateTrophyCondition(aTrophyConditionType, Boolean.class, aValues);
	}

	/**
	 * Evaluates the trophy condition
	 *
	 * @param aTrophyConditionType Trophy condition type
	 * @param aConditionClass Condition class
	 * @param aValues list of tested values
	 * @return result
	 */
	@SafeVarargs
	private <T> Boolean evaluateTrophyCondition(
			BCnTrophyConditionType aTrophyConditionType,
			Class<T> aConditionClass,
			T... aValues) {

		List<BCcTrophyCondition> locTrophyConditionList = trophyConditionMap.get(aTrophyConditionType);
		if ((locTrophyConditionList == null) || (locTrophyConditionList.isEmpty())) {
			return null;
		}

		Boolean notAllowedConditionFulfilled = null;

		for (BCcTrophyCondition locTrophyCondition : locTrophyConditionList) {
			Object locComparedValue;

			if (aConditionClass.equals(String.class)) {
				locComparedValue = locTrophyCondition.getStringValue();
			}
			else if (aConditionClass.equals(Integer.class)) {
				locComparedValue = locTrophyCondition.getIntegerValue();
			}
			else if (aConditionClass.equals(Boolean.class)) {
				locComparedValue = locTrophyCondition.getLogicalValue();
			}
			else {
				throw new IllegalArgumentException("Unsupported condition class [" + aConditionClass + "]!");
			}

			if (locComparedValue == null) {
				throw new IllegalArgumentException("Trophy condition [" + aTrophyConditionType + "] is not connected to the data type ["
						+ aConditionClass + "]!");
			}

			boolean locMatching = false;
			if (aValues != null) {
				for (T value : aValues) {
					locMatching = compareTrophyConditionValue(locComparedValue, value, aConditionClass);
					if (locMatching) {
						break;
					}
				}
			}

			if (locTrophyCondition.isAllowed()) {
				if (locMatching) {
					return true;
				}
			}
			else {
				notAllowedConditionFulfilled = (notAllowedConditionFulfilled == null ? false : notAllowedConditionFulfilled)
						|| locMatching;
			}
		}

		if (notAllowedConditionFulfilled == null) {
			return false;
		}
		else {
			return !notAllowedConditionFulfilled;
		}
	}

	/**
	 * Compares trophy condition value
	 *
	 * @param aTrophyConditionValue expected value/regular expression
	 * @param aValue value
	 * @param aConditionClass condition class
	 * @param <T> class
	 * @return comparision result
	 */
	protected <T> boolean compareTrophyConditionValue(Object aTrophyConditionValue, T aValue, Class<T> aConditionClass) {
		if (String.class.equals(aConditionClass)) {
			if (!(aTrophyConditionValue instanceof String)) {
				throw new IllegalArgumentException(
						"Invalid trophy condition value class [" + aTrophyConditionValue.getClass() + "], expected [" + aConditionClass + "]!");
			}

			String trophyConditionValue = ((String) aTrophyConditionValue).toUpperCase();
			String value = aValue == null ? null : ((String) aValue).toUpperCase();

			if (trophyConditionValue.contains("*") || trophyConditionValue.contains("?")) {
				String regex = BCsCommonUtils.createRegexFromString(trophyConditionValue);
				return value != null && value.matches(regex);
			}
			return StringUtils.equals(trophyConditionValue, value);
		}
		else {
			return BCsObjectUtils.objectsEqual(aTrophyConditionValue, aValue);
		}
	}

	/**
	 * Initializes provider
	 *
	 * @param aTrophyEO Trophy EO
	 */
	protected abstract void initializeProvider(TrophyEO aTrophyEO);

	/**
	 * Gets trophy class
	 *
	 * @return trophy class
	 */
	protected abstract Class<TrophyEO> getTrophyClass();

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected static class BCcTrophyStepDefinition {

		private final BCcDataId trophyStepId;
		private final Integer count;
		private final BigDecimal percentage;
		private final Integer points;
		private final String pointAwardDescription;
		private final Integer coins;
		private final String coinAwardDescription;
		private final BigDecimal bonus;
		private final String bonusAwardDescription;
		private final BCnTrophyBonusType bonusType;
		private final boolean present;
		private final Integer trophyLimit;
		private final Integer lotteryPrizes;

		/**
		 * Constructs {@link BCcTrophyStepDefinition}
		 *
		 * @param aTrophyStepEO Trophy step EO
		 */
		public BCcTrophyStepDefinition(BCcTrophyStepEO aTrophyStepEO) {
			super();

			trophyStepId = aTrophyStepEO.getTrophyStepId();
			count = aTrophyStepEO.getCount();
			percentage = aTrophyStepEO.getPercentage();
			points = aTrophyStepEO.getPoints();
			pointAwardDescription = aTrophyStepEO.getPointAwardDescription();
			coins = aTrophyStepEO.getCoins();
			coinAwardDescription = aTrophyStepEO.getCoinAwardDescription();
			bonus = aTrophyStepEO.getBonus();
			bonusAwardDescription = aTrophyStepEO.getBonusAwardDescription();
			bonusType = aTrophyStepEO.getBonusType();
			present = aTrophyStepEO.getPresentName() != null;
			lotteryPrizes = aTrophyStepEO.getLotteryPrizes();
			trophyLimit = aTrophyStepEO.getTrophyLimit();
		}

		/**
		 * @return the trophyStepId
		 */
		public BCcDataId getTrophyStepId() {
			return trophyStepId;
		}

		/**
		 * @return the count
		 */
		public Integer getCount() {
			return count;
		}

		/**
		 * @return the percentage
		 */
		public BigDecimal getPercentage() {
			return percentage;
		}

		/**
		 * @return the points
		 */
		public Integer getPoints() {
			return points;
		}

		/**
		 * Gets pointAwardDescription
		 *
		 * @return pointAwardDescription
		 */
		public String getPointAwardDescription() {
			return pointAwardDescription;
		}

		/**
		 * @return the coins
		 */
		public Integer getCoins() {
			return coins;
		}

		/**
		 * Gets coinAwardDescription
		 *
		 * @return coinAwardDescription
		 */
		public String getCoinAwardDescription() {
			return coinAwardDescription;
		}

		/**
		 * @return the bonus
		 */
		public BigDecimal getBonus() {
			return bonus;
		}

		/**
		 * Gets bonusAwardDescription
		 *
		 * @return bonusAwardDescription
		 */
		public String getBonusAwardDescription() {
			return bonusAwardDescription;
		}

		/**
		 * @return the bonusType
		 */
		public BCnTrophyBonusType getBonusType() {
			return bonusType;
		}

		/**
		 * @return the present
		 */
		public boolean isPresent() {
			return present;
		}

		public Integer getLotteryPrizes() {
			return lotteryPrizes;
		}

		/**
		 * @return the trophyLimit
		 */
		public Integer getTrophyLimit() {
			return trophyLimit;
		}

	}

	private static final class BCcEnhancedTrophySaleEvaluationComparator implements Comparator<BCcEnhancedTrophySaleEvaluationEO> {

		private final Function<BCcEnhancedTrophySaleEvaluationEO, BCcSalesmanEO> salesmanExtractor;

		BCcEnhancedTrophySaleEvaluationComparator(Function<BCcEnhancedTrophySaleEvaluationEO, BCcSalesmanEO> aSalesmanExtractor) {
			salesmanExtractor = aSalesmanExtractor;
		}

		@Override
		public int compare(
				BCcEnhancedTrophySaleEvaluationEO aFirstTrophySaleEvaluationEO,
				BCcEnhancedTrophySaleEvaluationEO aSecondTrophySaleEvaluationEO) {

			BCcSalesmanEO firstSalesmanEO = salesmanExtractor.apply(aFirstTrophySaleEvaluationEO);
			BCcSalesmanEO secondSalesmanEO = salesmanExtractor.apply(aSecondTrophySaleEvaluationEO);

			int salesmanComparisionResult = firstSalesmanEO.getSalesmanId().compareTo(secondSalesmanEO.getSalesmanId());

			if (salesmanComparisionResult != 0) {
				return salesmanComparisionResult;
			}

			Date firstRegistrationDate = aFirstTrophySaleEvaluationEO.getRegistrationDate();
			Date secondRegistrationDate = aSecondTrophySaleEvaluationEO.getRegistrationDate();

			return firstRegistrationDate.compareTo(secondRegistrationDate);
		}
	}

	protected static final class BCcTrophySaleRegistrationData {

		private final BCcDataId salesmanId;
		private final String commissionNumber;
		private final Integer commissionYear;
		private final Date registrationDate;

		/**
		 * @param aSalesmanId the salesman id
		 * @param aCommissionNumber commission number
		 * @param aCommissionYear commission year
		 * @param aRegistrationDate sale registration date
		 */
		BCcTrophySaleRegistrationData(
				BCcDataId aSalesmanId,
				String aCommissionNumber,
				Integer aCommissionYear,
				Date aRegistrationDate) {

			salesmanId = aSalesmanId;
			registrationDate = aRegistrationDate;
			commissionNumber = aCommissionNumber;
			commissionYear = aCommissionYear;
		}

		/**
		 * @return the salesmanId
		 */
		public BCcDataId getSalesmanId() {
			return salesmanId;
		}

		/**
		 * @return the commissionNumber
		 */
		public String getCommissionNumber() {
			return commissionNumber;
		}

		/**
		 * @return the commissionYear
		 */
		public Integer getCommissionYear() {
			return commissionYear;
		}

		/**
		 * @return the saleRegistrationDate
		 */
		public Date getRegistrationDate() {
			return registrationDate;
		}
	}

	private static class BCcSalesmanLastSaleRegistration implements Comparable<BCcSalesmanLastSaleRegistration> {

		private final BCcDataId salesmanId;
		private final Date lastSaleRegistrationDate;

		/**
		 * Constructs {@link BCcSalesmanLastSaleRegistration}
		 *
		 * @param aSalesmanId Identifier of the salesman
		 * @param aLastSaleRegistrationDate Last sale registration date
		 */
		BCcSalesmanLastSaleRegistration(BCcDataId aSalesmanId, Date aLastSaleRegistrationDate) {
			super();
			salesmanId = aSalesmanId;
			lastSaleRegistrationDate = aLastSaleRegistrationDate;
		}

		/**
		 * @return the salesmanId
		 */
		public BCcDataId getSalesmanId() {
			return salesmanId;
		}

		/**
		 * @return the lastSaleRegistrationDate
		 */
		public Date getLastSaleRegistrationDate() {
			return lastSaleRegistrationDate;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @see Comparable#compareTo(Object)
		 */
		@Override
		public int compareTo(BCcSalesmanLastSaleRegistration aSalesmanRegistration) {
			return lastSaleRegistrationDate.compareTo(aSalesmanRegistration.getLastSaleRegistrationDate());
		}

	}

	private static class BCcTrophyCondition {

		private final String stringValue;
		private final Integer integerValue;
		private final Boolean logicalValue;
		private final boolean allowed;

		BCcTrophyCondition(BCcTrophyConditionEO aTrophyConditionEO) {
			super();
			stringValue = aTrophyConditionEO.getStringValue();
			integerValue = aTrophyConditionEO.getIntegerValue();
			logicalValue = aTrophyConditionEO.getLogicalValue();
			allowed = aTrophyConditionEO.isAllowed();
		}

		/**
		 * @return the stringValue
		 */
		public String getStringValue() {
			return stringValue;
		}

		/**
		 * @return the integerValue
		 */
		public Integer getIntegerValue() {
			return integerValue;
		}

		/**
		 * @return the logicalValue
		 */
		public Boolean getLogicalValue() {
			return logicalValue;
		}

		/**
		 * @return the allowed
		 */
		public boolean isAllowed() {
			return allowed;
		}

	}

}
