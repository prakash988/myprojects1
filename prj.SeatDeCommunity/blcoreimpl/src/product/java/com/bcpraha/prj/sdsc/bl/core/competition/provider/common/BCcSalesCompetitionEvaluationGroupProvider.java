package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSaleEvaluationType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyType;
import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotteryPrizeParameterValue;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotterySaleEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesCompetitionLotteryProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesmanLotteryStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCcSalesCompetitionAgreementTrophyProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCcSalesCompetitionCarTrophyProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCcSalesCompetitionDefaultCustomTrophyProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCcSalesCompetitionIncrementTrophyProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCcSalesCompetitionMultiplierTrophyProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCcSalesCompetitionReplicaTrophyProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCcSalesCompetitionTrophySaleEvaluationConfiguration;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCcTrophySaleEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiSalesCompetitionTrophyProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiSalesCompetitionTrophySaleEvaluationConfiguration;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiSalesmanTrophyStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiTrophySaleEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCnTrophyValidityState;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleForceValidationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanParticipationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcCustomTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcDealerAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupItemEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionEvaluationGroupProvider}
 * </p>
 * <p>
 * Description: Sales competition evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2862 $
 * @date 16.1.2011 17:46:38
 */
public abstract class BCcSalesCompetitionEvaluationGroupProvider implements BCiSalesCompetitionEvaluationGroupProvider {

	private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	private final BCcDataId saleEvaluationGroupId;
	private BCcDataId competitionId;
	private BCcDataId departmentId;
	private BCnSaleBrand saleBrand;

	private BCnCompetitionGroupType competitionGroupType;

	private BCnSaleEvaluationType saleEvaluationType;

	private Date salesmanRegistrationStartDate;
	private Date salesmanRegistrationEndDate;

	private Date globalSaleRegistrationStartDate;
	private Date globalSaleRegistrationEndDate;

	private Date globalSellingStartDate;
	private Date globalSellingEndDate;

	private Date globalSaleReportingStartDate;
	private Date globalSaleReportingEndDate;

	private Integer salesCompetitionYear;

	private List<BCcSalesmanGroupDefinition> salesmanGroupDefinitionList;
	private List<BCcSaleEvaluationPeriod> saleEvaluationPeriodList;
	private Map<BCcDataId, BCiSalesCompetitionTrophyProvider> salesCompetitionTrophyProviderMap;
	private Map<String, String> salesCompetitionLotteryProviderRegistrationMap;
	private Map<BCcDataId, BCiSalesCompetitionLotteryProvider> salesCompetitionLotteryProviderMap;

	/**
	 * Constructs {@link BCcSalesCompetitionEvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId Identifier of sale evaluation group
	 */
	public BCcSalesCompetitionEvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super();
		saleEvaluationGroupId = aSaleEvaluationGroupId;
	}

	/**
	 * Initializes sales competition evaluation group provider
	 */
	@PostConstruct
	protected void initialize() {
		initializeProvider();
	}

	@Override
	public final BCcDataId getSaleEvaluationGroupId() {
		return saleEvaluationGroupId;
	}

	/**
	 * Gets identifier of the competition
	 *
	 * @return identifier of the competition
	 */
	protected final BCcDataId getCompetitionId() {
		return competitionId;
	}

	/**
	 * @return the departmentId
	 */
	protected final BCcDataId getDepartmentId() {
		return departmentId;
	}

	/**
	 * Gets sale evaluation type
	 *
	 * @return sale evaluation type
	 */
	protected final BCnSaleEvaluationType getSaleEvaluationType() {
		return saleEvaluationType;
	}

	/**
	 * Gets salesman registration start date
	 *
	 * @return salesman registration start date
	 */
	protected final Date getSalesmanRegistrationStartDate() {
		return salesmanRegistrationStartDate;
	}

	/**
	 * Gets salesman registration end date
	 *
	 * @return salesman registration end date
	 */
	protected final Date getSalesmanRegistrationEndDate() {
		return salesmanRegistrationEndDate;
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
	 * Gets global selling start date
	 *
	 * @return global selling start date
	 */
	protected final Date getGlobalSellingStartDate() {
		return globalSellingStartDate;
	}

	/**
	 * Gets global selling end date
	 *
	 * @return global selling end date
	 */
	protected final Date getGlobalSellingEndDate() {
		return globalSellingEndDate;
	}

	/**
	 * Gets global sale reporting start date
	 *
	 * @return global sale reporting start date
	 */
	protected final Date getGlobalSaleReportingStartDate() {
		return globalSaleReportingStartDate;
	}

	/**
	 * Gets global sale reporting end date
	 *
	 * @return global sale reporting end date
	 */
	protected final Date getGlobalSaleReportingEndDate() {
		return globalSaleReportingEndDate;
	}

	/**
	 * Gets the label for the competition status field "remaining points to win"
	 *
	 * @return the label
	 */
	protected String getRemainingPointsToWinLabel() {
		return "Zum TOP Verkäufer fehlen";
	}

	/**
	 * Finds sale evaluation period
	 *
	 * @return sale evaluation period or <code>null</code> if the period was not found
	 */
	protected final List<BCcSaleEvaluationPeriod> findSaleEvaluationPeriods(Date aSaleRegistrationDate) {
		if (aSaleRegistrationDate == null) {
			return Collections.emptyList();
		}

		List<BCcSaleEvaluationPeriod> salesEvaluationPeriodList = new ArrayList<>();

		for (BCcSaleEvaluationPeriod saleEvaluationPeriod : saleEvaluationPeriodList) {
			if (saleEvaluationPeriod.getSaleRegistrationStartDate().after(aSaleRegistrationDate)) {
				continue;
			}
			if (saleEvaluationPeriod.getSaleRegistrationEndDate().before(aSaleRegistrationDate)) {
				continue;
			}
			salesEvaluationPeriodList.add(saleEvaluationPeriod);
		}

		return salesEvaluationPeriodList;
	}

	/**
	 * Gets the year of the sales competition
	 *
	 * @return the year of the sales competition
	 */
	protected final Integer getSalesCompetitionYear() {
		return salesCompetitionYear;
	}

	/**
	 * @return sales brand
	 */
	protected final BCnSaleBrand getSaleBrand() {
		return saleBrand;
	}

	/**
	 * Gets list with salesman group definitions
	 *
	 * @return list with salesman group definitions
	 */
	protected final List<BCcSalesmanGroupDefinition> getSalesmanGroupDefinitionList() {
		return salesmanGroupDefinitionList;
	}

	/**
	 * Gets the array of required user roles. <code>Null</code> or empty array represents no
	 * restriction.
	 *
	 * @return the array of required user roles
	 */
	protected abstract BCnUserRole[] getRequiredUserRoles();

	/**
	 * Indicates whether the "coins" are supported for the sale evaluation group
	 *
	 * @return <code>true</code> if the "coins" are supported; otherwise <code>false</code>
	 */
	protected abstract boolean isCoinsSupported();

	/**
	 * Indicates whether the "coins" are visible for the sale evaluation group
	 *
	 * @return <code>true</code> if the "coins" are visible; otherwise <code>false</code>
	 */
	protected abstract boolean isCoinsVisible();

	/**
	 * Indicates whether the lottery is supported for the sale evaluation group
	 *
	 * @return <code>true</code> if the lottery is supported; otherwise <code>false</code>
	 */
	protected abstract boolean isLotterySupported();

	/**
	 * Indicates whether the lottery tickets are visible for the sale evaluation group
	 *
	 * @return <code>true</code> if the lottery tickets are visible; otherwise <code>false</code>
	 */
	protected abstract boolean isLotteryTicketVisible();

	/**
	 * Indicates whether the sale registration where selling date is greater than the date of
	 * registration is valid
	 *
	 * @return <code>true</code> if the condition is fulfilled; otherwise <code>false</code>
	 */
	protected abstract boolean isEarlierSaleRegistrationValid();

	/**
	 * @return the map with all trophy providers
	 */
	protected final Map<BCcDataId, BCiSalesCompetitionTrophyProvider> getSalesCompetitionTrophyProviderMap() {
		return salesCompetitionTrophyProviderMap;
	}

	/**
	 * @return the map with all lottery providers
	 */
	protected final Map<BCcDataId, BCiSalesCompetitionLotteryProvider> getSalesCompetitionLotteryProviderMap() {
		return salesCompetitionLotteryProviderMap;
	}

	@Override
	public boolean resolveIsCompetitionEvaluationGroupAccessible(BCiSessionUser aSessionUser) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		if (BCnUserRole.ADMINISTRATOR.equals(userRole) || BCnUserRole.ANALYST.equals(userRole)
				|| BCnUserRole.SALES_COMPETITION_STAFF.equals(userRole) || BCnUserRole.REGIONAL_REPRESENTATIVE.equals(userRole)
				|| BCnUserRole.DISTRICT_MANAGER.equals(userRole) || BCnUserRole.SERVICE_PROVIDER.equals(userRole)
				|| BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(userRole)) {
			return true;
		}
		else if (BCnUserRole.PRIVATE_SALESMAN.equals(userRole)) {
			if (BCnSaleEvaluationType.ALL.equals(saleEvaluationType) || BCnSaleEvaluationType.PRIVATE.equals(saleEvaluationType)
					|| BCnSaleEvaluationType.USED_CARS.equals(saleEvaluationType)) {
				return true;
			}
		}
		else if (BCnUserRole.BUSINESS_SALESMAN.equals(userRole)) {
			if (BCnSaleEvaluationType.ALL.equals(saleEvaluationType) || BCnSaleEvaluationType.BUSINESS.equals(saleEvaluationType)
					|| BCnSaleEvaluationType.USED_CARS.equals(saleEvaluationType)) {
				return true;
			}
		}
		else if (BCnUserRole.USED_CARS_SALESMAN.equals(userRole)) {
			if (BCnSaleEvaluationType.USED_CARS.equals(saleEvaluationType)) {
				return true;
			}
		}

		return false;
	}

	@Override
	public final BCiSaleRegistrationEvaluationResult evaluateSaleRegistration(
			BCcDataId aSaleRegistrationId,
			boolean aEvaluateTrophies,
			boolean aEvaluateLotteries,
			boolean aEvaluateDuels,
			boolean aResolveInvalidSaleRegistrationReasons) {

		/* Initialization of supportive services */
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		/* Resolves the data */
		BCcSaleRegistrationEO saleRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

		/* Is sale registration relevant for the sale evaluation group? */
		boolean saleRegistrationRelevant = resolveIsSaleRegistrationRelevant(saleRegistrationEO);
		if (!saleRegistrationRelevant) {
			return new BCcSaleRegistrationEvaluationResult(false, false, null, null, null, null, null, null);
		}

		/* Is sale registration valid for the sale evaluation group? */

		List<String> invalidSaleRegistrationReasonList;
		if (aResolveInvalidSaleRegistrationReasons) {
			invalidSaleRegistrationReasonList = new ArrayList<>();
		}
		else {
			invalidSaleRegistrationReasonList = null;
		}

		boolean saleRegistrationValid = resolveIsSaleRegistrationValid(saleRegistrationEO, invalidSaleRegistrationReasonList);
		if (!saleRegistrationValid) {
			boolean isSaleForciblyValid = resolveIsSaleForciblyValid(saleRegistrationEO);
			if (!isSaleForciblyValid) {
				String[] invalidSaleRegistrationReasons = invalidSaleRegistrationReasonList == null ? null
						: invalidSaleRegistrationReasonList.toArray(new String[0]);
				return new BCcSaleRegistrationEvaluationResult(true, false, invalidSaleRegistrationReasons, null, null, null, null, null);
			}
			else {
				/* in feature we might still return invalid reasons... */
				invalidSaleRegistrationReasonList = null;
			}
		}

		/* ... calculate the points */

		Integer saleRegistrationPoints = calculateSaleRegistrationPoints(saleRegistrationEO, invalidSaleRegistrationReasonList);
		Integer saleRegistrationCoins = calculateSaleRegistrationCoins(saleRegistrationEO);
		Integer saleRegistrationLotteryTickets = calculateSaleRegistrationLotteryTickets(saleRegistrationEO);
		String[] invalidSaleRegistrationReasons = invalidSaleRegistrationReasonList == null ? null
				: invalidSaleRegistrationReasonList.toArray(new String[0]);

		Map<BCcDataId, BCiTrophySaleEvaluationResult> trophySaleEvaluationMap;

		if (aEvaluateTrophies
				&& (((saleRegistrationPoints != null) && (saleRegistrationPoints > 0))
				|| ((saleRegistrationCoins != null) && (saleRegistrationCoins > 0))
				|| ((saleRegistrationLotteryTickets != null) && (saleRegistrationLotteryTickets > 0)))) {
			trophySaleEvaluationMap = new HashMap<>(salesCompetitionTrophyProviderMap.size());

			for (BCiSalesCompetitionTrophyProvider provider : salesCompetitionTrophyProviderMap.values()) {

				BCnTrophyValidityState trophyValidityState = provider.resolveTrophyValidityState(aSaleRegistrationId);
				if (BCnTrophyValidityState.VALID.equals(trophyValidityState) || BCnTrophyValidityState.INACTIVE.equals(trophyValidityState)) {
					trophySaleEvaluationMap.put(provider.getTrophySaleEvaluationGroupId(), new BCcTrophySaleEvaluationResult(
							BCnTrophyValidityState.VALID.equals(trophyValidityState),
							saleRegistrationPoints,
							saleRegistrationCoins,
							saleRegistrationLotteryTickets));
				}
			}
		}
		else {
			trophySaleEvaluationMap = Collections.emptyMap();
		}

		Map<BCcDataId, BCiLotterySaleEvaluationResult> lotterySaleEvaluationMap;
		if (aEvaluateLotteries) {
			lotterySaleEvaluationMap = new HashMap<>(salesCompetitionLotteryProviderMap.size());

			for (BCiSalesCompetitionLotteryProvider provider : salesCompetitionLotteryProviderMap.values()) {
				BCiLotterySaleEvaluationResult lotterySaleEvaluationResult = provider.evaluateSaleRegistration(
						aSaleRegistrationId,
						saleRegistrationPoints,
						saleRegistrationCoins);
				if (lotterySaleEvaluationResult != null) {
					lotterySaleEvaluationMap.put(provider.getLotterySaleEvaluationGroupId(), lotterySaleEvaluationResult);
				}
			}
		}
		else {
			lotterySaleEvaluationMap = Collections.emptyMap();
		}

		return new BCcSaleRegistrationEvaluationResult(
				true,
				true,
				invalidSaleRegistrationReasons,
				saleRegistrationPoints,
				saleRegistrationCoins,
				saleRegistrationLotteryTickets,
				trophySaleEvaluationMap,
				lotterySaleEvaluationMap);
	}

	@Override
	public BCiSaleRegistrationDeletionStatus resolveSaleRegistrationDeletionStatus(BCcDataId aSaleRegistrationId) {

		Map<BCcDataId, Boolean> trophySaleEvaluationDeletionPossibilityMap = new HashMap<>();
		for (BCiSalesCompetitionTrophyProvider provider : salesCompetitionTrophyProviderMap.values()) {
			boolean isPossibleToDeleteSaleRegistration = provider.resolveIsPossibleToDeleteSaleRegistration(aSaleRegistrationId);
			trophySaleEvaluationDeletionPossibilityMap.put(provider.getTrophySaleEvaluationGroupId(), isPossibleToDeleteSaleRegistration);
		}

		Map<BCcDataId, Boolean> lotterySaleEvaluationDeletionPossibilityMap = new HashMap<>();
		for (BCiSalesCompetitionLotteryProvider provider : salesCompetitionLotteryProviderMap.values()) {
			boolean isPossibleToDeleteSaleRegistration = provider.resolveIsPossibleToDeleteSaleRegistration(aSaleRegistrationId);
			lotterySaleEvaluationDeletionPossibilityMap.put(provider.getLotterySaleEvaluationGroupId(), isPossibleToDeleteSaleRegistration);
		}

		BCcSaleRegistrationDeletionStatus saleRegistrationDeletionStatus = new BCcSaleRegistrationDeletionStatus(
				true,
				trophySaleEvaluationDeletionPossibilityMap,
				lotterySaleEvaluationDeletionPossibilityMap);
		return saleRegistrationDeletionStatus;
	}

	/* Coins */

	@Override
	public final Boolean resolveIsCoinsVisible(BCcDataId aSalesmanId) {

		if (aSalesmanId == null) {
			return isCoinsSupported() && isCoinsVisible();
		}

		/* Initialization of supportive services */
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		/* Resolves the data */
		BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(aSalesmanId);
		if (salesmanEO == null) {
			return null;
		}

		/* Is sale registration relevant for the sale evaluation group? */
		boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
		if (!salesmanRelevant) {
			return null;
		}

		return isCoinsSupported() && isCoinsVisible();
	}

	/* Trophies */

	@Override
	public Boolean resolveIsSalesmanTrophyAccessible(BCcDataId aSalesmanId) {

		if (aSalesmanId != null) {
			BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
			BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

			boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
			if (!salesmanRelevant) {
				return null;
			}
		}

		boolean accessibleTrophyExist = salesCompetitionTrophyProviderMap.values().stream()
				.anyMatch(e -> e.resolveIsSalesmanTrophyAccessible(aSalesmanId));

		return accessibleTrophyExist;
	}

	@Override
	public final void evaluateSalesmanTrophies(BCcDataId aSalesmanId) {
		/* Initialization of supportive services */
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		/* Resolves the data */
		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

		/* Is sale registration relevant for the sale evaluation group? */
		boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
		if (!salesmanRelevant) {
			return;
		}

		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);
		boolean isSalesmanParticipating = resolveIsSalesmanParticipating(competitionScope.getSalesmanId());

		for (BCiSalesCompetitionTrophyProvider provider : salesCompetitionTrophyProviderMap.values()) {
			provider.updateSalesmanTrophies(competitionScope, isSalesmanParticipating);
		}
	}

	@Override
	public final void updateSalesmanTrophies(BCcDataId aSalesmanId, BCcDataId aTrophySaleEvaluationGroupId) {
		BCiSalesCompetitionTrophyProvider trophyProvider = getTrophyProvider(aTrophySaleEvaluationGroupId);

		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);
		boolean isSalesmanParticipating = resolveIsSalesmanParticipating(competitionScope.getSalesmanId());

		trophyProvider.updateSalesmanTrophies(competitionScope, isSalesmanParticipating);
	}

	@Override
	public final BCiSalesmanTrophyStatus resolveSalesmanTrophyStatus(
			BCcDataId aSalesmanId,
			BCcDataId aTrophySaleEvaluationGroupId,
			BCcDataId aTrophyStepId) {

		BCiSalesCompetitionTrophyProvider trophyProvider = getTrophyProvider(aTrophySaleEvaluationGroupId);
		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);

		return trophyProvider.resolveSalesmanTrophyStatus(competitionScope, aTrophyStepId);
	}

	@Override
	public final String resolveNextSalesmanTrophyCondition(BCcDataId aSalesmanId, BCcDataId aTrophySaleEvaluationGroupId) {

		BCiSalesCompetitionTrophyProvider trophyProvider = getTrophyProvider(aTrophySaleEvaluationGroupId);
		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);
		return trophyProvider.resolveNextSalesmanTrophyCondition(competitionScope);
	}

	/* Lotteries */

	@Override
	public Boolean resolveIsSalesmanLotteryAccessible(BCcDataId aSalesmanId, BCnLotteryType aLotteryType) {

		if (aSalesmanId != null) {
			BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
			BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

			boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
			if (!salesmanRelevant) {
				return null;
			}
		}

		BCiSalesCompetitionLotteryProvider lotteryProvider = resolveLotteryProvider(aLotteryType);
		if (lotteryProvider == null) {
			return null;
		}

		boolean isLotteryAccessible = lotteryProvider.resolveIsLotteryAccessible();
		return isLotteryAccessible;
	}

	@Override
	public final void evaluateSalesmanLotteries(BCcDataId aSalesmanId) {
		/* Initialization of supportive services */
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		/* Resolves the data */
		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

		/* Is sale registration relevant for the sale evaluation group? */
		boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
		if (!salesmanRelevant) {
			return;
		}

		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);
		boolean salesmanParticipating = resolveIsSalesmanParticipating(aSalesmanId);

		for (BCiSalesCompetitionLotteryProvider provider : salesCompetitionLotteryProviderMap.values()) {
			provider.updateSalesmanLottery(competitionScope, salesmanParticipating);
		}
	}

	@Override
	public final void updateSalesmanLottery(BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId) {
		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);

		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);
		boolean salesmanParticipating = resolveIsSalesmanParticipating(aSalesmanId);

		lotteryProvider.updateSalesmanLottery(competitionScope, salesmanParticipating);
	}

	@Override
	public BCcDataId resolveCurrentLotteryPeriodId(BCcDataId aLotterySaleEvaluationGroupId, Date aReferenceDate) {
		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		return lotteryProvider.resolveCurrentLotteryPeriodId(aReferenceDate);
	}

	@Override
	public final void distributeLotteryPrizes(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aRegenerateNotUsedPrizes) {
		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		lotteryProvider.distributeLotteryPrizes(aLotteryPeriodId, aRegenerateNotUsedPrizes);
	}

	@Override
	public final BCcDataId resolveSalesmanLotterySaleEvaluationGroupId(BCcDataId aSalesmanId, BCnLotteryType aLotteryType) {

		/* Initialization of supportive services */
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		/* Resolves the data */
		BCcSalesmanEO salesmanEO = aSalesmanId != null ? salesmanDAO.findSalesman(aSalesmanId) : null;

		if (salesmanEO != null) {
			/* Is sale registration relevant for the sale evaluation group? */
			boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
			if (!salesmanRelevant) {
				return null;
			}
		}

		BCiSalesCompetitionLotteryProvider lotteryProvider = resolveLotteryProvider(aLotteryType);
		return lotteryProvider != null ? lotteryProvider.getLotterySaleEvaluationGroupId() : null;
	}

	private BCiSalesCompetitionLotteryProvider resolveLotteryProvider(BCnLotteryType aLotteryType) {

		BCiSalesCompetitionLotteryProvider provider = null;
		for (BCiSalesCompetitionLotteryProvider lotteryProvider : salesCompetitionLotteryProviderMap.values()) {
			if (BCsObjectUtils.objectsEqual(aLotteryType, lotteryProvider.getLotteryType())) {
				BCcDataId lotterySaleEvaluationGroupId = lotteryProvider.getLotterySaleEvaluationGroupId();
				if (provider != null && !BCsObjectUtils.objectsEqual(lotterySaleEvaluationGroupId, provider.getLotterySaleEvaluationGroupId())) {
					throw new BCxFatalException("A lottery sales evaluation group  [" + lotterySaleEvaluationGroupId
							+ "] has been already found! Only one lottery [" + aLotteryType + "] can be relevant for the salesman!");
				}
				provider = lotteryProvider;
			}

		}
		return provider;
	}

	@Override
	public boolean resolveIsLotteryDrawAvailable(
			BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryPeriodId) {

		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		boolean isLotteryDrawAvailable = lotteryProvider.resolveIsLotteryDrawAvailable(aSalesmanId, aLotteryPeriodId);

		return isLotteryDrawAvailable;
	}

	@Override
	public final BCiSalesmanLotteryStatus resolveSalesmanLotteryStatus(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId) {

		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);

		BCiSalesmanLotteryStatus salesmanLotteryStatus = lotteryProvider.resolveSalesmanLotteryStatus(competitionScope, aLotteryPeriodId);

		return salesmanLotteryStatus;
	}

	@Override
	public Set<BCcDataId> resolveSalesmanWonPrizeCategoryIdSet(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId) {

		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);

		Set<BCcDataId> wonPrizeCategoryIdSet = lotteryProvider.resolveSalesmanWonPrizeCategories(competitionScope, aLotteryPeriodId);

		return wonPrizeCategoryIdSet;
	}

	@Override
	public Integer resolveAvailableLotteryCoinCount(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate) {

		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		Integer availableCoinCount = lotteryProvider.resolveAvailableLotteryCoinCount(
				aLotteryPeriodId,
				aReferenceDate,
				this::resolveCompetitionScope);

		return availableCoinCount;
	}

	@Override
	public Set<BCcDataId> resolveCurrentlyNotAvailableLotterySalesmanIdSet(
			BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryPeriodId, Date aReferenceDate) {

		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);

		Set<BCcDataId> salesmanIdSet = lotteryProvider.resolveCurrentlyNotAvailableLotterySalesmanIdSet(
				aLotteryPeriodId,
				aReferenceDate,
				this::resolveCompetitionScope);

		return salesmanIdSet;
	}

	@Override
	public final BCcDataId drawSalesmanLottery(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aUseExtraLotteryTickets) {
		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);

		BCcDataId lotteryDrawId = lotteryProvider.drawSalesmanLottery(competitionScope, aLotteryPeriodId, aUseExtraLotteryTickets);

		return lotteryDrawId;
	}

	@Override
	public final void updateSalesmanLotteryPrize(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId,
			List<BCiLotteryPrizeParameterValue> aLotteryPrizeParameterValueList) {

		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);

		lotteryProvider.updateSalesmanLotteryPrize(competitionScope, aLotteryDrawId, aLotteryPrizeId, aLotteryPrizeParameterValueList);
	}

	@Override
	public boolean resolveIsLotteryPrizeAvailable(
			BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryDrawId, BCcDataId aLotteryPrizeId) {

		BCiSalesCompetitionLotteryProvider lotteryProvider = getLotteryProvider(aLotterySaleEvaluationGroupId);
		BCiCompetitionScope competitionScope = resolveCompetitionScope(aSalesmanId);

		boolean isLotteryPrizeAvailable = lotteryProvider.resolveIsLotteryPrizeAvailable(competitionScope, aLotteryDrawId, aLotteryPrizeId);
		return isLotteryPrizeAvailable;
	}

	@Override
	public final Boolean resolveIsLotteryTicketVisible(BCcDataId aSalesmanId) {
		if (aSalesmanId == null) {
			return isLotterySupported() && isLotteryTicketVisible();
		}

		/* Initialization of supportive services */
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		/* Resolves the data */
		BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(aSalesmanId);
		if (salesmanEO == null) {
			return null;
		}

		/* Is sale registration relevant for the sale evaluation group? */
		boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
		if (!salesmanRelevant) {
			return null;
		}

		return isLotterySupported() && isLotteryTicketVisible();
	}

	/* Salesman group / status */

	@Override
	public final boolean resolvePossibleToAcceptParticipation(BCcDataId aSalesmanId) {

		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		/* Resolves the data */
		BCcSalesmanEO salesmanEO = aSalesmanId != null ? salesmanDAO.findSalesman(aSalesmanId) : null;
		if (salesmanEO == null) {
			return false;
		}

		/* Is the salesman relevant for the sale evaluation group? */
		boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
		if (!salesmanRelevant) {
			return false;
		}

		BCcSalesmanParticipationEO salesmanParticipationEO = salesCompetitionDAO.findSalesmanParticipation(competitionId, aSalesmanId);

		boolean possibleToAcceptParticipation = resolvePossibleToAcceptParticipation(salesmanParticipationEO);
		return possibleToAcceptParticipation;
	}

	/**
	 * Resolves whether there is possible to accept competition participation
	 *
	 * @param aSalesmanParticipationEO The salesman participation
	 * @return <code>true</code> if the acceptation is possible or not
	 */
	protected boolean resolvePossibleToAcceptParticipation(BCcSalesmanParticipationEO aSalesmanParticipationEO) {
		return false;
	}

	@Override
	public final void acceptParticipation(BCcDataId aSalesmanId) {

		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		/* Resolves the data */
		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

		/* Is the salesman relevant for the sale evaluation group? */
		boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
		if (!salesmanRelevant) {
			return;
		}

		BCcSalesmanParticipationEO salesmanParticipationEO = salesCompetitionDAO.findSalesmanParticipation(competitionId, aSalesmanId);

		if (salesmanParticipationEO == null) {

			BCcSalesCompetitionEO salesCompetitionEO = competitionDAO.getCompetition(BCcSalesCompetitionEO.class, competitionId, LockMode.NONE);

			BCcUserEO locUserEO = salesmanEO.getUser();

			salesmanParticipationEO = new BCcSalesmanParticipationEO();
			salesmanParticipationEO.setSalesCompetition(salesCompetitionEO);
			salesmanParticipationEO.setSalesman(salesmanEO);
			salesmanParticipationEO.setSalesmanType(salesmanEO.getSalesmanType());
			salesmanParticipationEO.setCanceled(false);
			salesmanParticipationEO.setActive(locUserEO.isActive());

			salesCompetitionDAO.insertSalesmanParticipation(salesmanParticipationEO);

			acceptParticipation(salesmanParticipationEO);
		}
	}

	/**
	 * Accepts participation
	 *
	 * @param aSalesmanParticipationEO The salesman participation
	 */
	protected void acceptParticipation(BCcSalesmanParticipationEO aSalesmanParticipationEO) {

	}

	@Override
	public final BCcDataId assignSalesmanToGroup(BCcDataId aSalesmanId) {
		/* Initialization of supportive services */
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		BCcSalesmanParticipationEO salesmanParticipationEO = salesCompetitionDAO.findSalesmanParticipation(
				competitionId,
				aSalesmanId);
		boolean salesmanActive;
		if (salesmanParticipationEO != null) {
			salesmanActive = salesmanParticipationEO.isActive();
		}
		else {
			BCcUserEO userEO = systemDAO.getUser(aSalesmanId, LockMode.NONE);
			salesmanActive = userEO.isActive();
		}

		if (salesmanActive) {
			BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
			BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

			boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
			if (!salesmanRelevant) {
				return null;
			}

			BCcDataId salesmanGroupDefinitionId = resolveSalesmanGroupDefinition(salesmanEO);
			return salesmanGroupDefinitionId;
		}
		else {
			return null;
		}
	}

	@Override
	public final BCiSalesmanCompetitionStatusDefinition resolveSalesmanStatusDefinition(BCcDataId aSalesmanId) {
		if (aSalesmanId == null) {
			return null;
		}

		/* Initialization of supportive services */
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		/* Resolves the data */
		BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(aSalesmanId);
		if (salesmanEO == null) {
			return null;
		}

		/* Is sale registration relevant for the sale evaluation group? */
		boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
		if (!salesmanRelevant) {
			return null;
		}

		return new BCcSalesmanCompetitionStatusDefinition(isCoinsVisible(), getRemainingPointsToWinLabel());
	}

	@Override
	public final void generatePrizes() {
		for (BCiSalesCompetitionTrophyProvider provider : salesCompetitionTrophyProviderMap.values()) {
			provider.generateTrophyPrizes();
		}
	}

	/**
	 * Resolves the scope for which the competition is evaluated (salesman / account group)
	 *
	 * @param aSalesmanId the salesman id
	 * @return scope
	 */
	protected final BCiCompetitionScope resolveCompetitionScope(BCcDataId aSalesmanId) {

		Set<BCcDataId> salesmanIdSet = systemCoreService.resolveGroupedSalesmanIdSet(getDepartmentId(), aSalesmanId);
		BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();

		BCcSalesmanEO masterSalesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);

		Set<BCcDataId> validSalesmanIdSet = salesmanIdSet.stream().filter(e -> {
			BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(e, LockMode.NONE);
			return resolveAreSalesmanCompatible(masterSalesmanEO, salesmanEO);
		}).collect(Collectors.toSet());

		if (!validSalesmanIdSet.contains(aSalesmanId)) {
			throw new IllegalStateException("The [" + aSalesmanId + "] is not valid for this provider!");
		}

		return new BCcCompetitionScope(aSalesmanId, validSalesmanIdSet);

	}

	/**
	 * Resolves whether the sale registration is relevant for the sale evaluation group
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @return <code>true</code> when the sale registration is relevant; otherwise <code>false</code>
	 */
	protected boolean resolveIsSaleRegistrationRelevant(BCcSaleRegistrationEO aSaleRegistrationEO) {
		boolean saleEvaluationTypeValid = resolveIsSaleEvaluationTypeValid(aSaleRegistrationEO);
		return saleEvaluationTypeValid;
	}

	/**
	 * Resolves whether the salesman is relevant for the sale evaluation group
	 *
	 * @param aSalesmanEO Salesman EO
	 * @return <code>true</code> when the salesman is relevant; otherwise <code>false</code>
	 */
	protected final boolean resolveIsSalesmanRelevant(BCcSalesmanEO aSalesmanEO) {

		boolean salesmanTypeValid = resolveIsSalesmanTypeValid(aSalesmanEO);
		if (!salesmanTypeValid) {
			return false;
		}

		BCnUserRole[] requiredUserRoles = getRequiredUserRoles();
		if ((requiredUserRoles == null) || (requiredUserRoles.length == 0)) {
			return true;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcUserEO userEO = aSalesmanEO.getUser();

		if (!userEO.isActive()) {

			BCcUserAccountGroupEO userAccountGroupEO = systemDAO.findUserAccountGroup(getDepartmentId(), userEO.getUserId());
			if (userAccountGroupEO != null) {
				BCcUserAccountGroupItemEO userAccountGroupItemEO = userAccountGroupEO.getMasterUserAccountGroupItem();
				BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(userAccountGroupItemEO.getUser().getUserId());
				if (salesmanEO != null && !BCsObjectUtils.objectsEqual(aSalesmanEO, salesmanEO)) {
					return resolveIsSalesmanRelevant(salesmanEO);
				}
			}
		}

		BCcDealerEO dealerEO = aSalesmanEO.getDealer();
		BCcDealerAgreementEO dealerActiveAgreementEO = participationDAO.findDealerActiveAgreement(
				departmentId,
				competitionGroupType,
				dealerEO.getDealerId());
		if (dealerActiveAgreementEO == null) {
			return false;
		}

		boolean isSalesmanDealerRelevant = resolveIsSalesmanDealerRelevant(dealerEO);
		if (!isSalesmanDealerRelevant) {
			return false;
		}

		Integer portalUserId = userEO.getPortalUserId();
		List<BCnUserRole> userRoleCollection = systemDAO.getExternalUserRoleList(portalUserId, requiredUserRoles);

		boolean accepted = resolveRequiredUserRolesAccepted(userRoleCollection, requiredUserRoles);
		return accepted;
	}

	/**
	 * Resolves if the salesman of given dealer can participate
	 *
	 * @param aDealerEO dealer salesman dealer
	 * @return <code>true</code> if the dealer is accepted; otherwise <code>false</code>
	 */
	protected boolean resolveIsSalesmanDealerRelevant(BCcDealerEO aDealerEO) {
		return true;
	}

	/**
	 * Resolves whether the required user roles are accepted or not
	 *
	 * @param aUserRoleCollection the user role collection
	 * @param aRequiredUserRoles array of required user roles
	 * @return <code>true</code> if the user roles are accepted; otherwise <code>false</code>
	 */
	protected boolean resolveRequiredUserRolesAccepted(Collection<BCnUserRole> aUserRoleCollection, BCnUserRole[] aRequiredUserRoles) {
		boolean salesmanUserRoleRequired = false;
		boolean salesmanUserRoleFound = false;
		for (BCnUserRole userRole : aRequiredUserRoles) {
			if (BCnUserRole.PRIVATE_SALESMAN.equals(userRole) || BCnUserRole.BUSINESS_SALESMAN.equals(userRole)) {
				salesmanUserRoleRequired = true;
				if (aUserRoleCollection.contains(userRole)) {
					salesmanUserRoleFound = true;
				}
			}
			else {
				if (!aUserRoleCollection.contains(userRole)) {
					return false;
				}
			}
		}

		return !salesmanUserRoleRequired || salesmanUserRoleFound;
	}

	/**
	 * Resolves whether both salesman are compatible and thus can safely interchanged for the competition evaluation
	 *
	 * @param aSalesmanEO the original salesman
	 * @param aOtherSalesmanEO the new salesman
	 * @return <code>true</code> if the salesman are compatible  otherwise <code>false</code>
	 */
	protected boolean resolveAreSalesmanCompatible(BCcSalesmanEO aSalesmanEO, BCcSalesmanEO aOtherSalesmanEO) {
		return BCsObjectUtils.objectsEqual(aSalesmanEO.getSalesmanType(), aOtherSalesmanEO.getSalesmanType());
	}

	/**
	 * Resolves whether the sale registration is valid for the sale evaluation group
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the sale registration is valid; otherwise <code>false</code>
	 */
	protected boolean resolveIsSaleRegistrationValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		boolean isSaleRegistrationStateValid = resolveIsSaleRegistrationStateValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (!isSaleRegistrationStateValid) {
			return false;
		}

		boolean locSaleRegistrationCanceled = resolveIsSaleRegistrationCanceled(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (locSaleRegistrationCanceled && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean locSalesmanParticipationCanceled = resolveIsSalesmanParticipationCanceled(
				aSaleRegistrationEO.getSalesman(),
				aInvalidSaleRegistrationReasonList);
		if (locSalesmanParticipationCanceled && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean locSaleRegistrationDateValid = resolveIsSaleRegistrationDateValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (!locSaleRegistrationDateValid && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean locSellingDateValid = resolveIsSellingDateValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (!locSellingDateValid && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean locSaleReportingDateValid = resolveIsSaleReportingDateValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (!locSaleReportingDateValid && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean locSaleDealerValid = resolveIsSaleDealerValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (!locSaleDealerValid && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean locCarModelValid = resolveIsCarModelValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (!locCarModelValid && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean locCustomerCategoryValid = resolveIsCustomerCategoryValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (!locCustomerCategoryValid && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean locCustomerValid = resolveIsCustomerValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
		if (!locCustomerValid && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		boolean customerCategoryCustomerNameCombinationValid = resolveIsCustomerCategoryCustomerNameCombinationValid(
				aSaleRegistrationEO,
				aInvalidSaleRegistrationReasonList);
		if (!customerCategoryCustomerNameCombinationValid && (aInvalidSaleRegistrationReasonList == null)) {
			return false;
		}

		return !locSaleRegistrationCanceled && !locSalesmanParticipationCanceled && locSaleRegistrationDateValid && locSellingDateValid
				&& locSaleReportingDateValid && locSaleDealerValid && locCarModelValid && locCustomerCategoryValid && locCustomerValid
				&& customerCategoryCustomerNameCombinationValid;
	}

	/**
	 * @param aSaleRegistrationEO sale registration EO
	 * @return true if evalu
	 */
	protected final boolean resolveIsSaleForciblyValid(BCcSaleRegistrationEO aSaleRegistrationEO) {

		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();
		BCcSaleForceValidationEO saleForceValidationEO = salesCompetitionDAO.findSaleForceValidation(
				aSaleRegistrationEO.getSaleRegistrationId(),
				getCompetitionId());
		return saleForceValidationEO != null;

	}

	/**
	 * Calculates sale registration points
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return Calculated sale registration points
	 */
	protected abstract Integer calculateSaleRegistrationPoints(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList);

	/**
	 * Calculates sale registration coins
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @return Calculated sale registration coins
	 */
	protected Integer calculateSaleRegistrationCoins(BCcSaleRegistrationEO aSaleRegistrationEO) {

		if (isCoinsSupported()) {
			return 1;
		}
		else {
			return null;
		}
	}

	/**
	 * Calculates sale registration lottery tickets
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @return Calculated sale registration lottery tickets
	 */
	protected Integer calculateSaleRegistrationLotteryTickets(BCcSaleRegistrationEO aSaleRegistrationEO) {

		if (isLotterySupported()) {
			return 1;
		}
		else {
			return null;
		}
	}

	/**
	 * Resolves whether sale evaluation type is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @return <code>true</code> when the sale evaluation type is valid; otherwise <code>false</code>
	 */
	protected boolean resolveIsSaleEvaluationTypeValid(BCcSaleRegistrationEO aSaleRegistrationEO) {

		BCnCarType carType = aSaleRegistrationEO.getCarType();
		if (carType == null) {
			return false;
		}

		BCcSalesmanEO salesmanEO = aSaleRegistrationEO.getSalesman();

		boolean salesmanRelevant = resolveIsSalesmanRelevant(salesmanEO);
		if (!salesmanRelevant) {
			return false;
		}

		BCnSalesmanType salesmanType = resolveSalesmanType(salesmanEO);

		BCnSaleEvaluationType saleEvaluationType = getSaleEvaluationType();
		if (BCnSaleEvaluationType.ALL.equals(saleEvaluationType)) {
			return BCnCarType.NEW_CAR.equals(carType)
					&& (BCnSalesmanType.PRIVATE.equals(salesmanType) || BCnSalesmanType.BUSINESS.equals(salesmanType));
		}
		else if (BCnSaleEvaluationType.PRIVATE.equals(saleEvaluationType)) {
			return BCnCarType.NEW_CAR.equals(carType) && BCnSalesmanType.PRIVATE.equals(salesmanType);
		}
		else if (BCnSaleEvaluationType.BUSINESS.equals(saleEvaluationType)) {
			return BCnCarType.NEW_CAR.equals(carType) && BCnSalesmanType.BUSINESS.equals(salesmanType);
		}
		else if (BCnSaleEvaluationType.USED_CARS.equals(saleEvaluationType)) {
			return BCnCarType.USED_CAR.equals(carType);
		}
		else {
			throw new IllegalStateException("Unknown sale evaluation type [" + saleEvaluationType + "]!");
		}
	}

	/**
	 * Resolves whether salesman type is valid
	 *
	 * @param aSalesmanEO Salesman EO
	 * @return <code>true</code> when the salesman type is valid; otherwise <code>false</code>
	 */
	protected boolean resolveIsSalesmanTypeValid(BCcSalesmanEO aSalesmanEO) {

		BCnSalesmanType salesmanType = resolveSalesmanType(aSalesmanEO);

		BCnSaleEvaluationType saleEvaluationType = getSaleEvaluationType();
		if (BCnSaleEvaluationType.ALL.equals(saleEvaluationType)) {
			return BCnSalesmanType.PRIVATE.equals(salesmanType) || BCnSalesmanType.BUSINESS.equals(salesmanType);
		}
		else if (BCnSaleEvaluationType.PRIVATE.equals(saleEvaluationType)) {
			return BCnSalesmanType.PRIVATE.equals(salesmanType);
		}
		else if (BCnSaleEvaluationType.BUSINESS.equals(saleEvaluationType)) {
			return BCnSalesmanType.BUSINESS.equals(salesmanType);
		}
		else if (BCnSaleEvaluationType.USED_CARS.equals(saleEvaluationType)) {
			return true;
		}
		else {
			throw new IllegalStateException("Unknown sale evaluation type [" + saleEvaluationType + "]!");
		}
	}

	/**
	 * Validates sale registration state
	 *
	 * @param aSaleRegistrationEO the sale registration
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the sale registration is valid otherwise
	 * 		<code>false</code>
	 */
	protected final boolean resolveIsSaleRegistrationStateValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		BCnSaleRegistrationState registrationState = aSaleRegistrationEO.getRegistrationState();
		if (!BCnSaleRegistrationState.VALID.equals(registrationState)) {
			appendInvalidSaleRegistrationStateReason(
					aInvalidSaleRegistrationReasonList,
					aSaleRegistrationEO.getCommissionNumber(),
					aSaleRegistrationEO.getCommissionYear());
			return false;
		}
		return true;
	}

	/**
	 * Append invalid sale registration reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aCommissionNumber Commission number
	 * @param aCommissionYear Commission year
	 */
	protected void appendInvalidSaleRegistrationStateReason(
			List<String> aInvalidSaleRegistrationReasonList,
			String aCommissionNumber,
			Integer aCommissionYear) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Der erfasste Verkauf (Kom.Nr. "
				+ (aCommissionNumber == null ? "N/A" : aCommissionNumber) + " Kommissionsjahr "
				+ (aCommissionYear == null ? "N/A" : aCommissionYear) + ") ist nicht valide. Andere Verkäufernummer in NADIN.");
	}

	/**
	 * Resolves whether sale registration has been canceled
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the sale registration date has been canceled; otherwise
	 * 		<code>false</code>
	 */
	protected boolean resolveIsSaleRegistrationCanceled(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {
		boolean locCanceled = aSaleRegistrationEO.isCanceled();
		if (locCanceled) {
			appendSaleRegistrationCanceledReason(
					aInvalidSaleRegistrationReasonList,
					aSaleRegistrationEO.getCommissionNumber(),
					aSaleRegistrationEO.getCommissionYear());
			return true;
		}

		return false;
	}

	/**
	 * Append sale registration canceled reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aCommissionNumber Commission number
	 * @param aCommissionYear Commission year
	 */
	protected void appendSaleRegistrationCanceledReason(
			List<String> aInvalidSaleRegistrationReasonList,
			String aCommissionNumber,
			Integer aCommissionYear) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("The sale registration (commission number: "
				+ (aCommissionNumber == null ? "N/A" : aCommissionNumber) + ", commission year: "
				+ (aCommissionYear == null ? "N/A" : aCommissionYear) + ") has been canceled!");
	}

	/**
	 * Resolves whether sale registration date is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the sale registration date is valid; otherwise
	 * 		<code>false</code>
	 */
	protected boolean resolveIsSaleRegistrationDateValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		Date registrationDate = aSaleRegistrationEO.getRegistrationDate();
		Date sellingDate = aSaleRegistrationEO.getSellingDate();

		if (registrationDate == null) {
			appendInvalidSaleRegistrationDateReason(
					aInvalidSaleRegistrationReasonList,
					null,
					getGlobalSaleRegistrationStartDate(),
					getGlobalSaleRegistrationEndDate());
			return false;
		}

		if (sellingDate != null) {
			if (registrationDate.after(sellingDate) || !isEarlierSaleRegistrationValid()) {
				if (registrationDate.before(getGlobalSaleRegistrationStartDate())) {
					appendInvalidSaleRegistrationDateReason(
							aInvalidSaleRegistrationReasonList,
							registrationDate,
							getGlobalSaleRegistrationStartDate(),
							getGlobalSaleRegistrationEndDate());
					return false;
				}
			}
		}

		if (registrationDate.after(getGlobalSaleRegistrationEndDate())) {
			appendInvalidSaleRegistrationDateReason(
					aInvalidSaleRegistrationReasonList,
					registrationDate,
					getGlobalSaleRegistrationStartDate(),
					getGlobalSaleRegistrationEndDate());
			return false;
		}

		return true;
	}

	/**
	 * Append invalid sale registration date reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSaleRegistrationDate Sale registration date
	 * @param aSaleRegistrationStartDate Sale registration start date
	 * @param aSaleRegistrationEndDate Sale registration end date
	 */
	protected void appendInvalidSaleRegistrationDateReason(
			List<String> aInvalidSaleRegistrationReasonList,
			Date aSaleRegistrationDate,
			Date aSaleRegistrationStartDate,
			Date aSaleRegistrationEndDate) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Die Meldung des Fahrzeugs ("
				+ (aSaleRegistrationDate == null ? "leer" : dateFormat.format(aSaleRegistrationDate)) + ") liegt nicht im Aktionszeitraum ("
				+ dateFormat.format(aSaleRegistrationStartDate) + " - " + dateFormat.format(aSaleRegistrationEndDate) + ")!");
	}

	/**
	 * Append invalid sale registration date reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSaleRegistrationDate Sale registration date
	 * @param aSellingDate Selling date
	 * @param aMaximalSaleRegistrationDelayInDays the maximal delay in days between selling date and
	 * 		the sale registration date
	 */
	protected void appendInvalidSaleRegistrationDateReason(
			List<String> aInvalidSaleRegistrationReasonList,
			Date aSaleRegistrationDate,
			Date aSellingDate,
			Integer aMaximalSaleRegistrationDelayInDays) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Das Fahrzeug wurde nicht innerhalb von " + aMaximalSaleRegistrationDelayInDays
				+ " Tagen ab Kundenvertragsdatum (" + dateFormat.format(aSellingDate) + ") gemeldet (" + dateFormat.format(aSaleRegistrationDate)
				+ ").");
	}

	/**
	 * Resolves whether selling date is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the selling date is valid; otherwise <code>false</code>
	 */
	protected boolean resolveIsSellingDateValid(BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {
		Date sellingDate = aSaleRegistrationEO.getSellingDate();
		if (sellingDate == null) {
			appendInvalidSellingDateReason(
					aInvalidSaleRegistrationReasonList,
					null,
					getGlobalSellingStartDate(),
					getGlobalSellingEndDate(),
					true);
			return false;
		}

		if (sellingDate.before(getGlobalSellingStartDate())) {
			appendInvalidSellingDateReason(
					aInvalidSaleRegistrationReasonList,
					sellingDate,
					getGlobalSellingStartDate(),
					getGlobalSellingEndDate(),
					true);
			return false;
		}

		if (sellingDate.after(getGlobalSellingEndDate())) {
			appendInvalidSellingDateReason(
					aInvalidSaleRegistrationReasonList,
					sellingDate,
					getGlobalSellingStartDate(),
					getGlobalSellingEndDate(),
					true);
			return false;
		}

		Date locSaleRegistrationDate = aSaleRegistrationEO.getRegistrationDate();
		if (locSaleRegistrationDate.after(sellingDate)) {
			/*
			 * If the sales registration date is after the selling date then there are checked the
			 * evaluation periods
			 */

			boolean saleEvaluationPeriodValid = resolveIsSaleEvaluationPeriodValid(aSaleRegistrationEO, aInvalidSaleRegistrationReasonList);
			if (!saleEvaluationPeriodValid) {
				return false;
			}
		}

		BCcSalesmanEO locSalesmanEO = aSaleRegistrationEO.getSalesman();
		Date locFirstRegistrationDate = locSalesmanEO.getCreateDate();
		if (locFirstRegistrationDate == null) {
			locFirstRegistrationDate = getSalesmanRegistrationEndDate();
		}

		if (locFirstRegistrationDate.after(getSalesmanRegistrationEndDate())) {
			Date locFirstPossibleSellingDate = BCsDateTimeUtils.resolveStartOfMonth(
					locFirstRegistrationDate,
					BCsCommonConsts.DEFAULT_TIME_ZONE,
					BCsCommonConsts.DEFAULT_LOCALE);

			if (sellingDate.before(locFirstPossibleSellingDate)) {
				appendInvalidSellingDateReason(aInvalidSaleRegistrationReasonList, sellingDate, locFirstPossibleSellingDate);
				return false;
			}
		}

		return true;
	}

	protected boolean resolveIsSaleEvaluationPeriodValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {

		Date locSaleRegistrationDate = aSaleRegistrationEO.getRegistrationDate();
		Date locSellingDate = aSaleRegistrationEO.getSellingDate();

		/*
		 * If the sales registration date is after the selling date then there are checked the
		 * evaluation periods
		 */
		List<BCcSaleEvaluationPeriod> locSaleEvaluationPeriodList = findSaleEvaluationPeriods(locSaleRegistrationDate);
		if (locSaleEvaluationPeriodList.isEmpty()) {
			boolean locSaleRegistrationDateValid = resolveIsSaleRegistrationDateValid(aSaleRegistrationEO, null);
			if (locSaleRegistrationDateValid) {
				appendInvalidSellingDateReason(aInvalidSaleRegistrationReasonList, locSaleRegistrationDate);
			}
			return false;
		}
		else {
			boolean locSellingDateValid = false;
			List<String> locInvalidSellingDateReasonList = new ArrayList<>();

			for (BCcSaleEvaluationPeriod locSaleEvaluationPeriod : locSaleEvaluationPeriodList) {
				if (locSellingDate.before(locSaleEvaluationPeriod.getSellingStartDate())) {
					appendInvalidSellingDateReason(
							locInvalidSellingDateReasonList,
							locSellingDate,
							locSaleEvaluationPeriod.getSellingStartDate(),
							locSaleEvaluationPeriod.getSellingEndDate(),
							false);
				}
				else if (locSellingDate.after(locSaleEvaluationPeriod.getSellingEndDate())) {
					appendInvalidSellingDateReason(
							locInvalidSellingDateReasonList,
							locSellingDate,
							locSaleEvaluationPeriod.getSellingStartDate(),
							locSaleEvaluationPeriod.getSellingEndDate(),
							false);
				}
				else {
					Integer maximalSaleRegistrationDelayInDays = locSaleEvaluationPeriod.getMaximalSaleRegistrationDelayInDays();
					if (maximalSaleRegistrationDelayInDays != null) {
						Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
						calendar.setTime(locSellingDate);
						calendar.add(Calendar.DAY_OF_MONTH, maximalSaleRegistrationDelayInDays);
						BCsDateTimeUtils.resolveEndOfDay(calendar);

						Date maximalSaleRegistrationDate = calendar.getTime();
						if (locSaleRegistrationDate == null || locSaleRegistrationDate.after(maximalSaleRegistrationDate)) {
							appendInvalidSaleRegistrationDateReason(
									aInvalidSaleRegistrationReasonList,
									locSaleRegistrationDate,
									locSellingDate,
									maximalSaleRegistrationDelayInDays);
						}
						else {
							locSellingDateValid = true;
						}
					}
					else {
						locSellingDateValid = true;
					}
				}
			}

			if (!locSellingDateValid) {
				if (aInvalidSaleRegistrationReasonList != null) {
					aInvalidSaleRegistrationReasonList.addAll(locInvalidSellingDateReasonList);
				}
				return false;
			}
		}

		return true;
	}

	/**
	 * Append invalid selling date reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSellingDate Selling date
	 * @param aSellingStartDate Selling start date
	 * @param aSellingEndDate Selling end date
	 */
	protected void appendInvalidSellingDateReason(
			List<String> aInvalidSaleRegistrationReasonList,
			Date aSellingDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			boolean aGlobalPeriod) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Das Kundenvertragsdatum des Fahrzeugs ("
				+ (aSellingDate == null ? "leer" : dateFormat.format(aSellingDate)) + ") liegt außerhalb "
				+ (aGlobalPeriod ? "Aktionszeitraums" : "Bewertungszeitraum") + " (" + dateFormat.format(aSellingStartDate) + " - "
				+ dateFormat.format(aSellingEndDate) + ")!");
	}

	/**
	 * Append invalid selling date reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSaleRegistrationDate Sale registration date
	 */
	protected void appendInvalidSellingDateReason(List<String> aInvalidSaleRegistrationReasonList, Date aSaleRegistrationDate) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("There has been found no sale evaluation period for the sale registration date ("
				+ (aSaleRegistrationDate == null ? "leer" : dateFormat.format(aSaleRegistrationDate)) + ")!");
	}

	/**
	 * Append invalid selling date reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSellingDate Selling date
	 * @param aFirstPossibleSellingDate The first possible selling date
	 */
	protected void appendInvalidSellingDateReason(
			List<String> aInvalidSaleRegistrationReasonList,
			Date aSellingDate,
			Date aFirstPossibleSellingDate) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Verkäufer war zum Zeitpunkt des Verkaufs"
				+ (aSellingDate == null ? " " : (" (" + dateFormat.format(aSellingDate) + ") ")) + "noch nicht registriert.");
	}

	/**
	 * Resolves whether sale reporting date is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the sale reporting date is valid; otherwise <code>false</code>
	 */
	protected boolean resolveIsSaleReportingDateValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {
		Date globalSaleReportingStartDate = getGlobalSaleReportingStartDate();
		Date globalSaleReportingEndDate = getGlobalSaleReportingEndDate();

		if (globalSaleReportingStartDate == null && globalSaleReportingEndDate == null) {
			return true;
		}

		Date saleReportingDate = aSaleRegistrationEO.getSaleReportingDate();
		if (saleReportingDate == null) {
			appendInvalidSaleReportingDateReason(
					aInvalidSaleRegistrationReasonList,
					null,
					globalSaleReportingStartDate,
					globalSaleReportingEndDate,
					true);
			return false;
		}

		if (saleReportingDate.before(getGlobalSaleReportingStartDate())) {
			appendInvalidSaleReportingDateReason(
					aInvalidSaleRegistrationReasonList,
					saleReportingDate,
					globalSaleReportingStartDate,
					globalSaleReportingEndDate,
					true);
			return false;
		}

		if (saleReportingDate.after(getGlobalSaleReportingEndDate())) {
			appendInvalidSaleReportingDateReason(
					aInvalidSaleRegistrationReasonList,
					saleReportingDate,
					globalSaleReportingStartDate,
					globalSaleReportingEndDate,
					true);
			return false;
		}

		Date saleRegistrationDate = aSaleRegistrationEO.getRegistrationDate();
		if (saleRegistrationDate.after(saleReportingDate)) {
			/*
			 * If the sales registration date is after the selling date then there are checked the
			 * evaluation periods
			 */
			List<BCcSaleEvaluationPeriod> saleEvaluationPeriodList = findSaleEvaluationPeriods(saleRegistrationDate);
			if (saleEvaluationPeriodList.isEmpty()) {
				boolean saleRegistrationDateValid = resolveIsSaleRegistrationDateValid(aSaleRegistrationEO, null);
				if (saleRegistrationDateValid) {
					appendInvalidSaleReportingDateReason(aInvalidSaleRegistrationReasonList, saleRegistrationDate);
				}
				return false;
			}
			else {
				boolean saleReportingDateValid = false;
				List<String> invalidSaleReportingDateReasonList = new ArrayList<>();

				for (BCcSaleEvaluationPeriod locSaleEvaluationPeriod : saleEvaluationPeriodList) {
					if (saleReportingDate.before(locSaleEvaluationPeriod.getSaleReportingStartDate())) {
						appendInvalidSaleReportingDateReason(
								invalidSaleReportingDateReasonList,
								saleReportingDate,
								locSaleEvaluationPeriod.getSaleReportingStartDate(),
								locSaleEvaluationPeriod.getSaleReportingEndDate(),
								false);
					}
					else if (saleReportingDate.after(locSaleEvaluationPeriod.getSaleReportingEndDate())) {
						appendInvalidSaleReportingDateReason(
								invalidSaleReportingDateReasonList,
								saleReportingDate,
								locSaleEvaluationPeriod.getSaleReportingStartDate(),
								locSaleEvaluationPeriod.getSaleReportingEndDate(),
								false);
					}
					else {
						saleReportingDateValid = true;
					}
				}

				if (!saleReportingDateValid) {
					if (aInvalidSaleRegistrationReasonList != null) {
						aInvalidSaleRegistrationReasonList.addAll(invalidSaleReportingDateReasonList);
					}
					return false;
				}
			}
		}

		BCcSalesmanEO salesmanEO = aSaleRegistrationEO.getSalesman();
		Date firstRegistrationDate = salesmanEO.getCreateDate();
		if (firstRegistrationDate == null) {
			firstRegistrationDate = getSalesmanRegistrationEndDate();
		}

		if (firstRegistrationDate.after(getSalesmanRegistrationEndDate())) {
			Date firstPossibleSaleReportingDate = BCsDateTimeUtils.resolveStartOfMonth(
					firstRegistrationDate,
					BCsCommonConsts.DEFAULT_TIME_ZONE,
					BCsCommonConsts.DEFAULT_LOCALE);

			if (saleReportingDate.before(firstPossibleSaleReportingDate)) {
				appendInvalidSaleReportingDateReason(aInvalidSaleRegistrationReasonList, saleReportingDate, firstPossibleSaleReportingDate);
				return false;
			}
		}

		return true;
	}

	/**
	 * Append invalid sale reporting date reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSaleReportingDate Selling date
	 * @param aSaleReportingStartDate Selling start date
	 * @param aSaleReportingEndDate Selling end date
	 */
	protected void appendInvalidSaleReportingDateReason(
			List<String> aInvalidSaleRegistrationReasonList,
			Date aSaleReportingDate,
			Date aSaleReportingStartDate,
			Date aSaleReportingEndDate,
			boolean aGlobalPeriod) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Das AK-Zulassungs-Datum ("
				+ (aSaleReportingDate == null ? "leer" : dateFormat.format(aSaleReportingDate)) + ") liegt außerhalb des Zeitraums der "
				+ (aGlobalPeriod ? "Aktion" : "Wertung") + " (" + dateFormat.format(aSaleReportingStartDate) + " - "
				+ dateFormat.format(aSaleReportingEndDate) + ")!");
	}

	/**
	 * Append invalid sale reporting date reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSaleRegistrationDate Sale registration date
	 */
	protected void appendInvalidSaleReportingDateReason(List<String> aInvalidSaleRegistrationReasonList, Date aSaleRegistrationDate) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("There has been found no sale evaluation period for the sale registration date ("
				+ (aSaleRegistrationDate == null ? "leer" : dateFormat.format(aSaleRegistrationDate)) + ")!");
	}

	/**
	 * Append invalid sale reporting date reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSaleReportingDate Sale reporting date
	 * @param aFirstPossibleSaleReportingDate The first possible sale reporting date
	 */
	protected void appendInvalidSaleReportingDateReason(
			List<String> aInvalidSaleRegistrationReasonList,
			Date aSaleReportingDate,
			Date aFirstPossibleSaleReportingDate) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Verkäufer war zum Zeitpunkt der AK-Meldung"
				+ (aSaleReportingDate == null ? " " : (" (" + dateFormat.format(aSaleReportingDate) + ") ")) + "noch nicht registriert.");
	}

	/**
	 * Resolves whether the sale dealer is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the sale dealer is valid; <code>false</code>
	 */
	protected boolean resolveIsSaleDealerValid(BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {
		BCcSalesmanEO locSalesmanEO = aSaleRegistrationEO.getSalesman();
		BCcDealerEO locSalesmanDealerEO = locSalesmanEO.getDealer();

		BCcDealerEO locSaleDealerEO = aSaleRegistrationEO.getSaleDealer();
		if (locSaleDealerEO == null) {
			appendInvalidSaleDealerReason(aInvalidSaleRegistrationReasonList, locSalesmanDealerEO.getDealerNumber(), null);
			return false;
		}
		// locSalesmanDealerEO/locSaleDealerEO compatibility is checked by the registration state
		return true;
	}

	/**
	 * Append invalid sale dealer reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aSalesmanDealerNumber Salesman dealer number
	 * @param aSaleDealerNumber Dealer number connected with the sale
	 */
	protected void appendInvalidSaleDealerReason(
			List<String> aInvalidSaleRegistrationReasonList,
			String aSalesmanDealerNumber,
			String aSaleDealerNumber) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Das Fahrzeug (Händlernummer: " + aSaleDealerNumber + ") ist nicht Ihrer Händlernummer ("
				+ aSalesmanDealerNumber + ") zugeordnet!");
	}

	/**
	 * Resolves whether the sale dealer is valid
	 *
	 * @param aSalesmanEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the sale dealer is valid; <code>false</code>
	 */
	protected boolean resolveIsSalesmanParticipationCanceled(BCcSalesmanEO aSalesmanEO, List<String> aInvalidSaleRegistrationReasonList) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		BCcSalesmanParticipationEO salesmanParticipationEO = salesCompetitionDAO.findSalesmanParticipation(
				getCompetitionId(),
				aSalesmanEO.getSalesmanId());
		if (salesmanParticipationEO == null) {
			return false;
		}

		if (!salesmanParticipationEO.isActive()) {
			appendSalesmanDeactivatedReason(aInvalidSaleRegistrationReasonList);
			return true;
		}

		if (salesmanParticipationEO.isCanceled()) {
			appendSalesmanParticipationCanceledReason(aInvalidSaleRegistrationReasonList);
			return true;
		}

		return false;
	}

	/**
	 * Append salesman deactivated reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 */
	protected void appendSalesmanDeactivatedReason(List<String> aInvalidSaleRegistrationReasonList) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("The salesman has been deactivated!");
	}

	/**
	 * Append salesman participation canceled reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 */
	protected void appendSalesmanParticipationCanceledReason(List<String> aInvalidSaleRegistrationReasonList) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("The salesman has been removed from the competition!");
	}

	/**
	 * Resolves whether the car model is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the car model is valid; <code>false</code>
	 */
	protected boolean resolveIsCarModelValid(BCcSaleRegistrationEO aSaleRegistrationEO, List<String> aInvalidSaleRegistrationReasonList) {
		return true;
	}

	/**
	 * Append invalid car model reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aCarModelCode Car model code
	 */
	protected void appendInvalidCarModelReason(List<String> aInvalidSaleRegistrationReasonList, String aCarModelCode) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Ungültiger Modellcode (" + aCarModelCode + ")!");
	}

	/**
	 * Append invalid car model reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aCarBrand car brand
	 */
	protected void appendInvalidCarModelBrandReason(List<String> aInvalidSaleRegistrationReasonList, BCnCarBrand aCarBrand) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}
		String carBrand;
		if (aCarBrand != null) {
			carBrand = BCsLocalizator.getText(aCarBrand.getLocalizationKey());
		}
		else {
			carBrand = "null";
		}

		aInvalidSaleRegistrationReasonList.add("Ungültige Marke (" + carBrand + ")!");
	}

	/**
	 * Resolves whether the customer category is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the customer category is valid; <code>false</code>
	 */
	protected abstract boolean resolveIsCustomerCategoryValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList);

	/**
	 * Append invalid customer category reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aCustomerCategoryCode Customer category code
	 */
	protected void appendInvalidCustomerCategoryReason(List<String> aInvalidSaleRegistrationReasonList, String aCustomerCategoryCode) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Keine gültige Kundenkategorie (" + aCustomerCategoryCode + ")!");
	}

	/**
	 * Resolves whether the customer category code is among tested patterns
	 *
	 * @param aStartPatterns Array of start patterns
	 * @param aCustomerCategoryCode Tested customer category code
	 * @return <code>true</code> whether the customer category is valid; otherwise <code>false</code>
	 */
	protected boolean resolveIsCustomCategoryCodeValidByPattern(String[] aStartPatterns, String aCustomerCategoryCode) {
		if (aCustomerCategoryCode == null) {
			return false;
		}

		String locTestValue = aCustomerCategoryCode.toUpperCase();

		for (String locStartPattern : aStartPatterns) {
			if (locTestValue.startsWith(locStartPattern)) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Resolves whether the customer is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the customer is valid; <code>false</code>
	 */
	protected boolean resolveIsCustomerCategoryCustomerNameCombinationValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {
		return true;
	}

	/**
	 * Append invalid customer reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aCustomerName Customer name
	 * @param aMaximalCarCount maximal car count
	 */
	protected void appendInvalidCustomerCategoryCustomerNameCombinationReason(
			List<String> aInvalidSaleRegistrationReasonList,
			String aCustomerCategoryCode,
			String aCustomerName,
			Integer aMaximalCarCount) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add(
				"Für den mit diesem Fahrzeug verknüpften Kunden wurden die maximal zulässingen " + aMaximalCarCount + " Verkäufe der Kategorie "
						+ aCustomerCategoryCode + " bereits gewertet.");

	}

	/**
	 * Resolves whether the customer is valid
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList List with invalid sale registration reasons
	 * @return <code>true</code> when the customer is valid; <code>false</code>
	 */
	protected boolean resolveIsCustomerValid(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {
		return true;
	}

	/**
	 * Append invalid customer reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @param aCustomerName Customer name
	 */
	protected void appendInvalidCustomerReason(List<String> aInvalidSaleRegistrationReasonList, String aCustomerName) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("Kein gültiger Kunde (" + aCustomerName + ")!");
	}

	/**
	 * Resolves sales registration points
	 *
	 * @param aSaleRegistrationEO Sale registration EO
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 * @return sales registration points
	 */
	protected Integer resolveSaleRegistrationPoints(
			BCcSaleRegistrationEO aSaleRegistrationEO,
			List<String> aInvalidSaleRegistrationReasonList) {
		BigDecimal upe = aSaleRegistrationEO.getUpe();
		if (upe == null) {
			appendUnknownUpeReason(aInvalidSaleRegistrationReasonList);
			return 0;
		}

		int points = upe.intValue() / 1000;
		return points;
	}

	/**
	 * Append invalid customer category reason
	 *
	 * @param aInvalidSaleRegistrationReasonList Invalid sale registration reason list
	 */
	protected void appendUnknownUpeReason(List<String> aInvalidSaleRegistrationReasonList) {
		if (aInvalidSaleRegistrationReasonList == null) {
			return;
		}

		aInvalidSaleRegistrationReasonList.add("UPE konnte bislang nicht ermittelt werden!");
	}

	/**
	 * Resolves salesman type for the competition
	 *
	 * @param aSalesmanEO Salesman EO
	 * @return salesman type for the competition
	 */
	protected BCnSalesmanType resolveSalesmanType(BCcSalesmanEO aSalesmanEO) {
		/* Initialization of the supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiSalesCompetitionDAO salesmanParticipationDAO = daoManager.getSalesCompetitionDAO();

		BCcSalesmanParticipationEO salesmanParticipationEO = salesmanParticipationDAO.findSalesmanParticipation(
				competitionId,
				aSalesmanEO.getSalesmanId());
		if (salesmanParticipationEO != null) {
			return salesmanParticipationEO.getSalesmanType();
		}

		return aSalesmanEO.getSalesmanType();
	}

	/**
	 * Resolves the salesman group definition
	 *
	 * @param aSalesmanEO Salesman EO
	 * @return identifier of the salesman group definition or <code>null</code> if there is no one
	 */
	protected BCcDataId resolveSalesmanGroupDefinition(BCcSalesmanEO aSalesmanEO) {

		BCnSalesmanType locSalesmanType = resolveSalesmanType(aSalesmanEO);

		Integer locSalesmanAnnualSalesTarget = null;
		boolean locSalesmanAnnualSalesTargetEvaluated = false;

		BCcDataId locSalesmanGroupDefinitionId = null;

		List<BCcSalesmanGroupDefinition> locSalesmanGroupDefinitionList = getSalesmanGroupDefinitionList();
		for (BCcSalesmanGroupDefinition locSalesmanGroupDefinition : locSalesmanGroupDefinitionList) {
			BCnSalesmanType locGroupSalesmanType = locSalesmanGroupDefinition.getSalesmanType();
			Integer locMinSalesTarget = locSalesmanGroupDefinition.getMinSalesTarget();
			Integer locMaxSalesTarget = locSalesmanGroupDefinition.getMaxSalesTarget();

			if (!BCsObjectUtils.objectsEqual(locSalesmanType, locGroupSalesmanType)) {
				if (locGroupSalesmanType != null) {
					continue;
				}
			}

			if ((locMinSalesTarget != null) && (locMaxSalesTarget != null)) {
				if (!locSalesmanAnnualSalesTargetEvaluated) {
					locSalesmanAnnualSalesTarget = resolveSalesmanAnnualSalesTarget(aSalesmanEO, getSaleBrand(), getSalesCompetitionYear(), true);
					locSalesmanAnnualSalesTargetEvaluated = true;
				}

				if (locSalesmanAnnualSalesTarget == null) {
					continue;
				}

				if (locSalesmanAnnualSalesTarget.compareTo(locMinSalesTarget) < 0) {
					continue;
				}

				if (locSalesmanAnnualSalesTarget.compareTo(locMaxSalesTarget) > 0) {
					continue;
				}
			}

			if (locSalesmanGroupDefinitionId != null) {
				throw new BCxFatalException("The salesman group definition [" + locSalesmanGroupDefinitionId
						+ "] is already assigned for the salesman [" + aSalesmanEO.getSalesmanId() + "] ");
			}
			locSalesmanGroupDefinitionId = locSalesmanGroupDefinition.getSalesmanGroupDefinitionId();
		}

		return locSalesmanGroupDefinitionId;
	}

	/**
	 * Resolves annual sales target for the salesman
	 *
	 * @param aSalesmanEO Salesman EO
	 * @param aSaleBrand sales brand
	 * @param aYear Year
	 * @param aUsePreviousYear Indicates whether previous year is used when the current year has been
	 * 		not defined yet
	 * @return Annual sales target for the salesman
	 */
	protected Integer resolveSalesmanAnnualSalesTarget(
			BCcSalesmanEO aSalesmanEO,
			BCnSaleBrand aSaleBrand,
			Integer aYear,
			boolean aUsePreviousYear) {

		BCcDealerEO locDealerEO = aSalesmanEO.getDealer();

		Integer locAnnualSalesTarget = BCsCompetitionProviderUtils.resolveDealerAnnualSalesTarget(
				locDealerEO,
				aSaleBrand,
				aYear,
				aUsePreviousYear);
		if (locAnnualSalesTarget != null) {
			return locAnnualSalesTarget;
		}

		BCcDealerEO locParentDealerEO = locDealerEO.getParentDealer();
		if (locParentDealerEO != null) {
			locAnnualSalesTarget = BCsCompetitionProviderUtils.resolveDealerAnnualSalesTarget(
					locParentDealerEO,
					aSaleBrand,
					aYear,
					aUsePreviousYear);
		}

		return locAnnualSalesTarget;
	}

	/**
	 * Resolves whether the salesman is participating in the competition
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @return <code>true</code> if the salesman is participating in the competition
	 */
	protected final boolean resolveIsSalesmanParticipating(BCcDataId aSalesmanId) {

		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		BCcSalesmanParticipationEO salesmanParticipationEO = salesCompetitionDAO.findSalesmanParticipation(getCompetitionId(), aSalesmanId);
		BCcSalesmanEO salesmanEO;
		if (salesmanParticipationEO == null) {
			salesmanEO = salesmanDAO.getSalesman(aSalesmanId, LockMode.NONE);
		}
		else {
			salesmanEO = salesmanParticipationEO.getSalesman();
		}

		boolean salesmanParticipating = resolveIsSalesmanParticipating(salesmanEO, salesmanParticipationEO);
		return salesmanParticipating;
	}

	/**
	 * Resolves whether the salesman is participating in the competition
	 *
	 * @param aSalesmanEO the salesman EO
	 * @param aSalesmanParticipationEO the salesman participation EO
	 * @return <code>true</code> if the salesman is participating in the competition
	 */
	protected boolean resolveIsSalesmanParticipating(BCcSalesmanEO aSalesmanEO, BCcSalesmanParticipationEO aSalesmanParticipationEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = aSalesmanEO.getUser();
		BCcUserAccountGroupEO userAccountGroupEO = systemDAO.findUserAccountGroup(getDepartmentId(), userEO.getUserId());

		if (userAccountGroupEO != null && !BCsObjectUtils.objectsEqual(userEO, userAccountGroupEO.getMasterUserAccountGroupItem().getUser())) {
			return false;
		}
		else if (aSalesmanParticipationEO == null) {
			return userEO.isActive();
		}
		else {
			return aSalesmanParticipationEO.isActive() && !aSalesmanParticipationEO.isCanceled();
		}
	}

	/**
	 * Initializes provider
	 */
	protected void initializeProvider() {
		/* Initialization of supportive services */
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcSaleEvaluationGroupEO saleEvaluationGroupEO = salesCompetitionDAO.getSaleEvaluationGroup(saleEvaluationGroupId, LockMode.NONE);
		BCcSalesCompetitionEO salesCompetitionEO = saleEvaluationGroupEO.getSalesCompetition();

		competitionId = salesCompetitionEO.getCompetitionId();
		departmentId = salesCompetitionEO.getDepartmentId();
		saleEvaluationType = saleEvaluationGroupEO.getSaleEvaluationType();
		saleBrand = saleEvaluationGroupEO.getSaleBrand();
		competitionGroupType = salesCompetitionEO.getCompetitionType().getCompetitionGroupType();

		salesmanRegistrationStartDate = saleEvaluationGroupEO.getSalesmanRegistrationStartDate();
		if (salesmanRegistrationStartDate == null) {
			salesmanRegistrationStartDate = salesCompetitionEO.getSalesmanRegistrationStartDate();
		}

		salesmanRegistrationEndDate = saleEvaluationGroupEO.getSalesmanRegistrationEndDate();
		if (salesmanRegistrationEndDate == null) {
			salesmanRegistrationEndDate = salesCompetitionEO.getSalesmanRegistrationEndDate();
		}

		globalSaleRegistrationStartDate = salesCompetitionEO.getSaleRegistrationStartDate();
		globalSaleRegistrationEndDate = salesCompetitionEO.getSaleRegistrationEndDate();

		globalSellingStartDate = salesCompetitionEO.getSellingStartDate();
		globalSellingEndDate = salesCompetitionEO.getSellingEndDate();

		globalSaleReportingStartDate = salesCompetitionEO.getSaleReportingStartDate();
		globalSaleReportingEndDate = salesCompetitionEO.getSaleReportingEndDate();

		boolean saleReportingDateSupported;
		if ((globalSaleReportingStartDate != null) && (globalSaleReportingEndDate != null)) {
			saleReportingDateSupported = true;
		}
		else if ((globalSaleReportingStartDate == null) && (globalSaleReportingEndDate == null)) {
			saleReportingDateSupported = false;
		}
		else {
			throw new BCxFatalException("Invalid sale reporting date definition!");
		}

		List<BCcSaleEvaluationPeriod> tmpSaleEvaluationPeriodList = new ArrayList<>();
		Collection<BCcSaleEvaluationPeriodEO> saleEvaluationPeriodCollection = saleEvaluationGroupEO.getSaleEvaluationPeriodCollection();
		if (saleEvaluationPeriodCollection.isEmpty()) {
			tmpSaleEvaluationPeriodList.add(new BCcSaleEvaluationPeriod(
					salesCompetitionEO.getSaleRegistrationStartDate(),
					salesCompetitionEO.getSaleRegistrationEndDate(),
					salesCompetitionEO.getSellingStartDate(),
					salesCompetitionEO.getSellingEndDate(),
					salesCompetitionEO.getSaleReportingStartDate(),
					salesCompetitionEO.getSaleReportingEndDate(),
					null));
		}
		else {
			boolean saleRegistrationStartDateFound = false;
			boolean saleRegistrationEndDateFound = false;
			boolean sellingStartDateFound = false;
			boolean sellingEndDateFound = false;
			boolean saleReportingStartDateFound = false;
			boolean saleReportingEndDateFound = false;

			for (BCcSaleEvaluationPeriodEO saleEvaluationPeriodEO : saleEvaluationPeriodCollection) {
				if (saleEvaluationPeriodEO.getSaleRegistrationStartDate().before(salesCompetitionEO.getSaleRegistrationStartDate())) {
					throw new BCxFatalException("Invalid sale evaluation period definition! Sale registration start date ["
							+ saleEvaluationPeriodEO.getSaleRegistrationStartDate() + "] is before ["
							+ salesCompetitionEO.getSaleRegistrationStartDate() + "]");
				}
				if (saleEvaluationPeriodEO.getSaleRegistrationEndDate().after(salesCompetitionEO.getSaleRegistrationEndDate())) {
					throw new BCxFatalException("Invalid sale evaluation period definition! Sale registration end date ["
							+ saleEvaluationPeriodEO.getSaleRegistrationEndDate() + "] is after ["
							+ salesCompetitionEO.getSaleRegistrationEndDate() + "]");
				}
				if (saleEvaluationPeriodEO.getSellingStartDate().before(salesCompetitionEO.getSellingStartDate())) {
					throw new BCxFatalException("Invalid sale evaluation period definition! Selling start date ["
							+ saleEvaluationPeriodEO.getSellingStartDate() + "] is before [" + salesCompetitionEO.getSellingStartDate() + "]");
				}
				if (saleEvaluationPeriodEO.getSellingEndDate().after(salesCompetitionEO.getSellingEndDate())) {
					throw new BCxFatalException("Invalid sale evaluation period definition! Selling end date ["
							+ saleEvaluationPeriodEO.getSellingEndDate() + "] is after [" + salesCompetitionEO.getSellingEndDate() + "]");
				}

				if ((saleReportingDateSupported && (saleEvaluationPeriodEO.getSaleReportingStartDate() == null))
						|| (!saleReportingDateSupported && (saleEvaluationPeriodEO.getSaleReportingStartDate() != null))) {
					throw new BCxFatalException("Invalid sale evaluation period definition! Sale reporting start date is not defined properly!");
				}

				if ((saleReportingDateSupported && (saleEvaluationPeriodEO.getSaleReportingEndDate() == null))
						|| (!saleReportingDateSupported && (saleEvaluationPeriodEO.getSaleReportingEndDate() != null))) {
					throw new BCxFatalException("Invalid sale evaluation period definition! Sale reporting start date is not defined properly!");
				}

				if ((saleEvaluationPeriodEO.getSaleReportingStartDate() != null) && (salesCompetitionEO.getSaleReportingStartDate() != null)) {
					if (saleEvaluationPeriodEO.getSaleReportingStartDate().before(salesCompetitionEO.getSaleReportingStartDate())) {
						throw new BCxFatalException("Invalid sale evaluation period definition! Sale reporting start date ["
								+ saleEvaluationPeriodEO.getSaleReportingStartDate() + "] is before ["
								+ salesCompetitionEO.getSaleReportingStartDate() + "]");
					}
				}
				if ((saleEvaluationPeriodEO.getSaleReportingStartDate() != null) && (salesCompetitionEO.getSaleReportingStartDate() != null)) {
					if (saleEvaluationPeriodEO.getSaleReportingEndDate().after(salesCompetitionEO.getSaleReportingEndDate())) {
						throw new BCxFatalException("Invalid sale evaluation period definition! Sale reporting end date ["
								+ saleEvaluationPeriodEO.getSellingEndDate() + "] is after [" + salesCompetitionEO.getSellingEndDate() + "]");
					}
				}

				if (saleEvaluationPeriodEO.getSaleRegistrationStartDate().equals(salesCompetitionEO.getSaleRegistrationStartDate())) {
					saleRegistrationStartDateFound = true;
				}
				if (saleEvaluationPeriodEO.getSaleRegistrationEndDate().equals(salesCompetitionEO.getSaleRegistrationEndDate())) {
					saleRegistrationEndDateFound = true;
				}
				if (saleEvaluationPeriodEO.getSellingStartDate().equals(salesCompetitionEO.getSellingStartDate())) {
					sellingStartDateFound = true;
				}
				if (saleEvaluationPeriodEO.getSellingEndDate().equals(salesCompetitionEO.getSellingEndDate())) {
					sellingEndDateFound = true;
				}
				if (saleReportingDateSupported) {
					if (saleEvaluationPeriodEO.getSaleReportingStartDate().equals(salesCompetitionEO.getSaleReportingStartDate())) {
						saleReportingStartDateFound = true;
					}
					if (saleEvaluationPeriodEO.getSaleReportingEndDate().equals(salesCompetitionEO.getSaleReportingEndDate())) {
						saleReportingEndDateFound = true;
					}
				}
				else {
					saleReportingStartDateFound = true;
					saleReportingEndDateFound = true;
				}

				tmpSaleEvaluationPeriodList.add(new BCcSaleEvaluationPeriod(
						saleEvaluationPeriodEO.getSaleRegistrationStartDate(),
						saleEvaluationPeriodEO.getSaleRegistrationEndDate(),
						saleEvaluationPeriodEO.getSellingStartDate(),
						saleEvaluationPeriodEO.getSellingEndDate(),
						saleEvaluationPeriodEO.getSaleReportingStartDate(),
						saleEvaluationPeriodEO.getSaleReportingEndDate(),
						saleEvaluationPeriodEO.getMaximalSaleRegistrationDelayInDays()));
			}

			if (!saleRegistrationStartDateFound) {
				throw new BCxFatalException("Invalid sale registration period definition! Sale registration start date ["
						+ salesCompetitionEO.getSaleRegistrationStartDate() + "] was not found in the period definition");
			}
			if (!saleRegistrationEndDateFound) {
				throw new BCxFatalException("Invalid sale registration period definition! Sale registration end date ["
						+ salesCompetitionEO.getSaleRegistrationEndDate() + "] was not found in the period definition");
			}
			if (!sellingStartDateFound) {
				throw new BCxFatalException("Invalid sale registration period definition! Selling start date ["
						+ salesCompetitionEO.getSellingStartDate() + "] was not found in the period definition");
			}
			if (!sellingEndDateFound) {
				throw new BCxFatalException("Invalid sale registration period definition! Selling end date ["
						+ salesCompetitionEO.getSellingEndDate() + "] was not found in the period definition");
			}
			if (!saleReportingStartDateFound) {
				throw new BCxFatalException("Invalid sale registration period definition! Sale reporting start date ["
						+ salesCompetitionEO.getSaleReportingStartDate() + "] was not found in the period definition");
			}
			if (!saleReportingEndDateFound) {
				throw new BCxFatalException("Invalid sale registration period definition! Sale reporting end date ["
						+ salesCompetitionEO.getSaleReportingEndDate() + "] was not found in the period definition");
			}
		}

		saleEvaluationPeriodList = Collections.unmodifiableList(tmpSaleEvaluationPeriodList);

		salesCompetitionYear = BCsDateTimeUtils.createYearOfDate(
				salesCompetitionEO.getSaleRegistrationStartDate(),
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);

		/* Initialization of salesman group definitions */
		Collection<BCcSalesmanGroupDefinitionEO> salesmanGroupDefinitionCollection = saleEvaluationGroupEO.getSalesmanGroupDefinitionCollection();

		List<BCcSalesmanGroupDefinition> tmpSalesmanGroupDefinitionList = new ArrayList<>(
				salesmanGroupDefinitionCollection.size());
		for (BCcSalesmanGroupDefinitionEO locSalesmanGroupDefinitionEO : salesmanGroupDefinitionCollection) {
			tmpSalesmanGroupDefinitionList.add(new BCcSalesmanGroupDefinition(
					locSalesmanGroupDefinitionEO.getSalesmanGroupDefinitionId(),
					locSalesmanGroupDefinitionEO.getSalesmanType(),
					locSalesmanGroupDefinitionEO.getMinSalesTarget(),
					locSalesmanGroupDefinitionEO.getMaxSalesTarget()));
		}

		salesmanGroupDefinitionList = Collections.unmodifiableList(tmpSalesmanGroupDefinitionList);

		/* Initialization of trophy providers */

		Collection<BCcTrophySaleEvaluationGroupEO> trophySaleEvaluationGroupCollection = saleEvaluationGroupEO.getTrophySaleEvaluationGroupCollection();

		Map<BCcDataId, BCiSalesCompetitionTrophyProvider> tmpSalesCompetitionTrophyProviderMap = new HashMap<>(
				trophySaleEvaluationGroupCollection.size());

		BCiSalesCompetitionTrophySaleEvaluationConfiguration configuration = new BCcSalesCompetitionTrophySaleEvaluationConfiguration(
				isEarlierSaleRegistrationValid());

		for (BCcTrophySaleEvaluationGroupEO locTrophySaleEvaluationGroupEO : trophySaleEvaluationGroupCollection) {
			BCiSalesCompetitionTrophyProvider provider = createTrophyProvider(locTrophySaleEvaluationGroupEO, configuration);
			tmpSalesCompetitionTrophyProviderMap.put(provider.getTrophySaleEvaluationGroupId(), provider);
		}

		salesCompetitionTrophyProviderMap = Collections.unmodifiableMap(tmpSalesCompetitionTrophyProviderMap);

		/* Initialization of lottery providers */
		salesCompetitionLotteryProviderRegistrationMap = new HashMap<>();
		registerSalesCompetitionLotteryProviders();
		initializeSalesCompetitionLotteryProviders(saleEvaluationGroupEO);
	}

	/**
	 * Creates the sales competition trophy provider
	 *
	 * @param aTrophySaleEvaluationGroupEO Trophy sales competition group EO
	 * @param aConfiguration Trophy sales evaluation configuration
	 * @return Instance of the provider
	 */
	private BCiSalesCompetitionTrophyProvider createTrophyProvider(
			BCcTrophySaleEvaluationGroupEO aTrophySaleEvaluationGroupEO,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		/* Initialization of supportive services */
		ApplicationContext applicationContext = BCsApplicationContext.getApplicationContext();

		BCcTrophyEO trophyEO = aTrophySaleEvaluationGroupEO.getTrophy();

		String beanName = resolveSalesCompetitionTrophyProviderBeanName(trophyEO);
		if (beanName == null) {
			throw new BCxFatalException("There is no provider for the trophy sale evaluation group ["
					+ aTrophySaleEvaluationGroupEO.getTrophySaleEvaluationGroupId() + "]!");
		}

		if (!applicationContext.isPrototype(beanName)) {
			throw new BCxFatalException("The scope of the provider [" + beanName + "] must be [prototype]!");
		}

		BCiSalesCompetitionTrophyProvider provider = (BCiSalesCompetitionTrophyProvider) applicationContext.getBean(
				beanName,
				new Object[] {
						aTrophySaleEvaluationGroupEO.getTrophySaleEvaluationGroupId(), aConfiguration
				});
		return provider;
	}

	/**
	 * Gets sales competition trophy provider
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy sale evaluation group
	 * @return sales competition trophy provider
	 */
	private BCiSalesCompetitionTrophyProvider getTrophyProvider(BCcDataId aTrophySaleEvaluationGroupId) {
		BCiSalesCompetitionTrophyProvider provider = salesCompetitionTrophyProviderMap.get(aTrophySaleEvaluationGroupId);
		if (provider == null) {
			throw new BCxFatalException("There is no sales competition trophy provider for the trophy sale evaluation group ["
					+ aTrophySaleEvaluationGroupId + "]!");
		}
		return provider;
	}

	/**
	 * Resolves bean name of sales competition provider
	 *
	 * @param aTrophyEO Trophy EO
	 * @return Bean name
	 */
	protected String resolveSalesCompetitionTrophyProviderBeanName(BCcTrophyEO aTrophyEO) {
		String trophyCode = aTrophyEO.getTrophyCode();
		if (trophyCode != null) {
			return trophyCode;
		}

		BCnTrophyType trophyType = aTrophyEO.getTrophyType();
		if (BCnTrophyType.CAR.equals(trophyType)) {
			return BCcSalesCompetitionCarTrophyProvider.BEAN_NAME;
		}
		else if (BCnTrophyType.MULTIPLIER.equals(trophyType)) {
			return BCcSalesCompetitionMultiplierTrophyProvider.BEAN_NAME;
		}
		else if (BCnTrophyType.INCREMENT.equals(trophyType)) {
			return BCcSalesCompetitionIncrementTrophyProvider.BEAN_NAME;
		}
		else if (BCnTrophyType.AGREEMENT.equals(trophyType)) {
			return BCcSalesCompetitionAgreementTrophyProvider.BEAN_NAME;
		}
		else if (BCnTrophyType.REPLICA.equals(trophyType)) {
			return BCcSalesCompetitionReplicaTrophyProvider.BEAN_NAME;
		}
		else if (BCnTrophyType.CUSTOM.equals(trophyType)) {
			BCiTrophyDAO trophyDAO = getDaoManager().getTrophyDAO();
			BCcCustomTrophyEO customTrophyEO = trophyDAO.getTrophy(BCcCustomTrophyEO.class, aTrophyEO.getTrophyId(), LockMode.NONE);

			String customTrophyCode = customTrophyEO.getCustomTrophyCode();
			return resolveSalesCompetitionCustomTrophyProviderBeanName(customTrophyCode);
		}
		else {
			return null;
		}
	}

	/**
	 * Resolves custom trophy provider bean name
	 *
	 * @param aCustomTrophyCode Custom trophy code
	 * @return custom trophy provider bean name
	 */
	protected String resolveSalesCompetitionCustomTrophyProviderBeanName(String aCustomTrophyCode) {
		/* HPTASK roman.kunovsky 29. 8. 2017 17:00:59 */
		return BCcSalesCompetitionDefaultCustomTrophyProvider.BEAN_NAME;
	}

	/**
	 * Registers sales competition lottery providers
	 */
	protected void registerSalesCompetitionLotteryProviders() {
		/* Nothing to do */
	}

	/**
	 * Registers a sales competition lottery provider
	 *
	 * @param aLotteryCode Lottery code
	 * @param aBeanName Name of the provider bean
	 */
	protected final void registerSalesCompetitionLotteryProvider(String aLotteryCode, String aBeanName) {
		if (salesCompetitionLotteryProviderRegistrationMap.containsKey(aLotteryCode)) {
			throw new IllegalArgumentException("There already exists a provider for the lottery [" + aLotteryCode + "]!");
		}
		salesCompetitionLotteryProviderRegistrationMap.put(aLotteryCode, aBeanName);
	}

	/**
	 * Initializes lottery providers
	 *
	 * @param aSaleEvaluationGroupEO Sale evaluation group EO
	 */
	private void initializeSalesCompetitionLotteryProviders(BCcSaleEvaluationGroupEO aSaleEvaluationGroupEO) {

		Collection<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupCollection = aSaleEvaluationGroupEO.getLotterySaleEvaluationGroupCollection();

		Map<BCcDataId, BCiSalesCompetitionLotteryProvider> tmpSalesCompetitionLotteryProviderMap = new HashMap<>(
				lotterySaleEvaluationGroupCollection.size());
		for (BCcLotterySaleEvaluationGroupEO locLotterySaleEvaluationGroupEO : lotterySaleEvaluationGroupCollection) {
			BCiSalesCompetitionLotteryProvider provider = createLotteryProvider(locLotterySaleEvaluationGroupEO);
			tmpSalesCompetitionLotteryProviderMap.put(provider.getLotterySaleEvaluationGroupId(), provider);
		}

		salesCompetitionLotteryProviderMap = Collections.unmodifiableMap(tmpSalesCompetitionLotteryProviderMap);
	}

	/**
	 * Creates the sales competition lottery provider
	 *
	 * @param aLotterySaleEvaluationGroupEO Lottery sales competition group EO
	 * @return Instance of the lottery provider
	 */
	private BCiSalesCompetitionLotteryProvider createLotteryProvider(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroupEO) {
		/* Initialization of supportive services */
		ApplicationContext applicationContext = BCsApplicationContext.getApplicationContext();

		BCcLotteryEO lotteryEO = aLotterySaleEvaluationGroupEO.getLottery();

		String beanName = salesCompetitionLotteryProviderRegistrationMap.get(lotteryEO.getLotteryCode());
		if (beanName == null) {
			throw new BCxFatalException("There is no provider for the lottery [" + lotteryEO.getLotteryCode() + "]!");
		}

		if (!applicationContext.isPrototype(beanName)) {
			throw new BCxFatalException("The scope of the provider [" + beanName + "] must be [prototype]!");
		}

		BCiSalesCompetitionLotteryProvider provider = (BCiSalesCompetitionLotteryProvider) applicationContext.getBean(
				beanName,
				new Object[] {
						aLotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId()
				});
		return provider;
	}

	/**
	 * Gets sales competition lottery provider
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of lottery sale evaluation group
	 * @return sales competition lottery provider
	 */
	private BCiSalesCompetitionLotteryProvider getLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
		BCiSalesCompetitionLotteryProvider provider = salesCompetitionLotteryProviderMap.get(aLotterySaleEvaluationGroupId);
		if (provider == null) {
			throw new BCxFatalException("There is no sales competition lottery provider for the lottery sale evaluation group ["
					+ aLotterySaleEvaluationGroupId + "]!");
		}
		return provider;
	}

	/* Supportive services */

	/**
	 * Gets DAO support
	 *
	 * @return DAO support
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected static class BCcSalesmanGroupDefinition {

		private final BCcDataId salesmanGroupDefinitionId;
		private final BCnSalesmanType salesmanType;
		private final Integer minSalesTarget;
		private final Integer maxSalesTarget;

		/**
		 * Constructs {@link BCcSalesmanGroupDefinition}
		 *
		 * @param aSalesmanGroupDefinitionId Identifier of salesman group definition
		 * @param aSalesmanType Salesman type
		 * @param aMinSalesTarget Min sales target
		 * @param aMaxSalesTarget Max sales target
		 */
		public BCcSalesmanGroupDefinition(
				BCcDataId aSalesmanGroupDefinitionId,
				BCnSalesmanType aSalesmanType,
				Integer aMinSalesTarget,
				Integer aMaxSalesTarget) {
			super();
			salesmanGroupDefinitionId = aSalesmanGroupDefinitionId;
			salesmanType = aSalesmanType;
			minSalesTarget = aMinSalesTarget;
			maxSalesTarget = aMaxSalesTarget;
		}

		/**
		 * @return the salesmanGroupDefinitionId
		 */
		public BCcDataId getSalesmanGroupDefinitionId() {
			return salesmanGroupDefinitionId;
		}

		/**
		 * @return the salesmanType
		 */
		public BCnSalesmanType getSalesmanType() {
			return salesmanType;
		}

		/**
		 * @return the minSalesTarget
		 */
		public Integer getMinSalesTarget() {
			return minSalesTarget;
		}

		/**
		 * @return the maxSalesTarget
		 */
		public Integer getMaxSalesTarget() {
			return maxSalesTarget;
		}

	}

	protected static class BCcSaleEvaluationPeriod {

		private final Date saleRegistrationStartDate;
		private final Date saleRegistrationEndDate;

		private final Date sellingStartDate;
		private final Date sellingEndDate;

		private final Date saleReportingStartDate;
		private final Date saleReportingEndDate;

		private final Integer maximalSaleRegistrationDelayInDays;

		/**
		 * Constructs {@link BCcSaleEvaluationPeriod}
		 *
		 * @param aSaleRegistrationStartDate Sale registration start date
		 * @param aSaleRegistrationEndDate Sale registration end date
		 * @param aSellingStartDate Selling start date
		 * @param aSellingEndDate Selling end date
		 * @param aSaleReportingStartDate the sale reporting start date
		 * @param aSaleReportingEndDate the sale reporting end date
		 * @param aMaximalSaleRegistrationDelayInDays the maximal number of days between selling date
		 * 		are sale registration date
		 */
		public BCcSaleEvaluationPeriod(
				Date aSaleRegistrationStartDate,
				Date aSaleRegistrationEndDate,
				Date aSellingStartDate,
				Date aSellingEndDate,
				Date aSaleReportingStartDate,
				Date aSaleReportingEndDate,
				Integer aMaximalSaleRegistrationDelayInDays) {
			super();
			saleRegistrationStartDate = aSaleRegistrationStartDate;
			saleRegistrationEndDate = aSaleRegistrationEndDate;
			sellingStartDate = aSellingStartDate;
			sellingEndDate = aSellingEndDate;
			saleReportingStartDate = aSaleReportingStartDate;
			saleReportingEndDate = aSaleReportingEndDate;
			maximalSaleRegistrationDelayInDays = aMaximalSaleRegistrationDelayInDays;
		}

		/**
		 * @return the saleRegistrationStartDate
		 */
		public Date getSaleRegistrationStartDate() {
			return saleRegistrationStartDate;
		}

		/**
		 * @return the saleRegistrationEndDate
		 */
		public Date getSaleRegistrationEndDate() {
			return saleRegistrationEndDate;
		}

		/**
		 * @return the sellingStartDate
		 */
		public Date getSellingStartDate() {
			return sellingStartDate;
		}

		/**
		 * @return the sellingEndDate
		 */
		public Date getSellingEndDate() {
			return sellingEndDate;
		}

		/**
		 * @return the saleReportingStartDate
		 */
		public Date getSaleReportingStartDate() {
			return saleReportingStartDate;
		}

		/**
		 * @return the saleReportingEndDate
		 */
		public Date getSaleReportingEndDate() {
			return saleReportingEndDate;
		}

		/**
		 * @return the maximalSaleRegistrationDelayInDays
		 */
		public Integer getMaximalSaleRegistrationDelayInDays() {
			return maximalSaleRegistrationDelayInDays;
		}

	}

}
