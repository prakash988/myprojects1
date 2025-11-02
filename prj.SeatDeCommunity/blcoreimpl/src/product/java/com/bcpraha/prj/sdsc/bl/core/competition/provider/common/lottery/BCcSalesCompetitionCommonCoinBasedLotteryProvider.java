package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnExtraLotteryTicketType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.bl.core.prize.BCiPrizeCoreService;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryRestrictionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCiCoinBasedLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCommonCoinBasedLotteryProvider}
 * </p>
 * <p>
 * Description: Sales competition coin based lottery provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2017 16:51
 */
public abstract class BCcSalesCompetitionCommonCoinBasedLotteryProvider<T extends BCiCoinBasedLotteryPeriodEO>
		extends BCcSalesCompetitionLotteryProvider {

	private BCcExtraLotteryTicketDefinition extraDrawPrizeDefinition;

	/**
	 * Constructs (@link BCcSalesCompetitionCoinBasedLotteryProvider)
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionCommonCoinBasedLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	/**
	 * @return extra draw prize action code
	 */
	protected Set<String> getSupportedExtraDrawPrizeActionCodeSet() {
		return Collections.emptySet();
	}

	@Override
	protected final Integer resolveLotteryTickets(BCcSaleRegistrationEO aSaleRegistrationEO) {
		return 0;
	}

	protected abstract T resolveCoinBasedLotteryPeriod(BCcDataId aLotteryPeriodId);

	/**
	 * Resolves whether new index can be used or not
	 *
	 * @param aNewIndex New index
	 * @param aLotteryPrizeCategoryMapping Current lottery prize category mapping
	 * @return <code>true</code> if the index is valid; otherwise <code>false</code>
	 */
	@Override
	protected boolean resolveIsLotteryPrizeCategoryIndexValid(
			BCcLotteryPeriodEO aLotteryPeriodEO,
			int aNewIndex,
			BCcLotteryPrizeCategoryEO[] aLotteryPrizeCategoryMapping) {
		int count = aLotteryPrizeCategoryMapping.length;

		boolean conditionFullFiled = true;
		if (aNewIndex > 0) {
			BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aLotteryPrizeCategoryMapping[aNewIndex - 1];

			if (lotteryPrizeCategoryEO != null) {
				conditionFullFiled = false;
			}
		}
		if (aNewIndex < count - 1) {
			BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aLotteryPrizeCategoryMapping[aNewIndex + 1];

			if ((lotteryPrizeCategoryEO != null) && (!lotteryPrizeCategoryEO.isExtraDrawPrize())) {
				conditionFullFiled = false;
			}
		}

		return conditionFullFiled;
	}

	@Override
	public Integer resolveAvailableLotteryCoinCount(
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate,
			Function<BCcDataId, BCiCompetitionScope> aCompetitionScopeResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		Set<BCcDataId> excludedSalesmanId = resolveCurrentlyNotAvailableLotterySalesmanIdSet(
				aLotteryPeriodId,
				aReferenceDate,
				aCompetitionScopeResolver);

		Integer coinsTotal = lotteryDAO.resolveLotteryEvaluationCoinCount(getLotteryId(), excludedSalesmanId);
		Integer usedCoinCount = lotteryDAO.getUsedCoinCount(getLotteryId(), excludedSalesmanId, null, aReferenceDate);

		Integer availableCoins = BCsCommonUtils.subtractIntegers(coinsTotal, usedCoinCount);

		return availableCoins;
	}

	@Override
	public Set<BCcDataId> resolveCurrentlyNotAvailableLotterySalesmanIdSet(
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate,
			Function<BCcDataId, BCiCompetitionScope> aCompetitionScopeResolver) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		Set<BCcDataId> excludedSalesmanId = Stream.concat(
				/* Winners*/
				lotteryDAO.getLotteryDrawSalesmanIdList(
								aLotteryPeriodId,
								false,
								new BCnLotteryDrawState[] {
										BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
								}, null,
								aReferenceDate
						).stream().filter(e -> resolveSalesmanLotteryPrizesAlreadyWon(
								Set.of(e),
								aLotteryPeriodId, aReferenceDate))
						.flatMap(e -> {
							BCiCompetitionScope competitionScope = aCompetitionScopeResolver.apply(e);
							return competitionScope.getSalesmanIdSet().stream();
						}),

				/* Restricted salesman */

				lotteryDAO.getLotteryRestrictionList(
								getLotteryId(),
								null,
								null,
								null,
								null,
								BCnLotteryRestrictionMode.NO_PLAYING).stream()
						.filter(e -> isRestrictionActive(aLotteryPeriodId, e))
						.map(BCcLotteryRestrictionEO::getSalesmanId)

		).collect(Collectors.toSet());

		return excludedSalesmanId;

	}

	@Override
	protected Map<Boolean, Integer> resolveSalesmanLotteryDrawAttemptCountMap(
			BCiCompetitionScope aCompetitionScope,
			BCcDataId aLotteryPeriodId,
			Integer aFreeCoins,
			Integer aFreeExtraCoins,
			Integer aFreeLotteryTickets,
			Integer aFreeExtraLotteryTickets) {

		if (aLotteryPeriodId == null) {
			return Collections.emptyMap();
		}

		/* Check if all prizes has been won by the salesman */

		boolean salesmanRestricted = resolveIsSalesmanAccessRestricted(aCompetitionScope.getSalesmanId(), aLotteryPeriodId);
		boolean salesmanLotteryPrizesAlreadyWon = resolveSalesmanLotteryPrizesAlreadyWon(
				aCompetitionScope.getSalesmanIdSet(),
				aLotteryPeriodId,
				null);

		int attempts;
		int extraAttempts;

		if (salesmanRestricted || salesmanLotteryPrizesAlreadyWon) {
			attempts = 0;
			extraAttempts = 0;
		}
		else {
			T coinBasedLotteryPeriodEO = resolveCoinBasedLotteryPeriod(aLotteryPeriodId);

			int freeCoins = aFreeCoins == null ? 0 : aFreeCoins;
			int freeExtraCoins = aFreeExtraCoins == null ? 0 : aFreeExtraCoins;

			attempts = freeCoins / coinBasedLotteryPeriodEO.getCoinsPerAttempt();
			extraAttempts = freeExtraCoins / coinBasedLotteryPeriodEO.getExtraCoinsPerExtraAttempt();
		}

		Integer maxAttempts = resolveLotteryMaximalAttempts(aCompetitionScope.getSalesmanIdSet(), aLotteryPeriodId);

		attempts = BCsCommonUtils.getMinimalValue(attempts, maxAttempts);
		extraAttempts = BCsCommonUtils.getMinimalValue(extraAttempts, maxAttempts);

		Map<Boolean, Integer> salesmanLotteryDrawAttemptCountMap = new HashMap<>();
		salesmanLotteryDrawAttemptCountMap.put(false, attempts);
		salesmanLotteryDrawAttemptCountMap.put(true, extraAttempts);

		return salesmanLotteryDrawAttemptCountMap;
	}

	protected Integer resolveLotteryMaximalAttempts(Collection<BCcDataId> aSalesmanIdCollection, BCcDataId aLotteryPeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		T coinBasedLotteryPeriodEO = resolveCoinBasedLotteryPeriod(aLotteryPeriodId);

		Integer maximalDrawsPerDay = coinBasedLotteryPeriodEO.getMaximalDrawsPerDay();

		if (maximalDrawsPerDay == null || maximalDrawsPerDay < 1) {
			return null;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		Date startDate = BCsDateTimeUtils.getStartOfDay(calendar);
		Date endDate = BCsDateTimeUtils.getEndOfDay(calendar);

		Integer lotteryDrawCount = BCsCommonUtils.coalesce(lotteryDAO.getLotteryDrawCount(
				aLotteryPeriodId,
				null,
				null,
				aSalesmanIdCollection,
				null,
				startDate,
				endDate), 0L).intValue();

		Integer maxAttempts = BCsCommonUtils.subtractIntegers(maximalDrawsPerDay, lotteryDrawCount);

		return maxAttempts < 0 ? 0 : maxAttempts;

	}

	protected boolean resolveIsSalesmanAccessRestricted(BCcDataId aSalesmanId, BCcDataId aLotteryPeriodId) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		List<BCcLotteryRestrictionEO> lotteryRestrictionList = lotteryDAO.getLotteryRestrictionList(
				getLotteryId(),
				aSalesmanId,
				null,
				null,
				null,
				BCnLotteryRestrictionMode.NO_PLAYING);
		for (BCcLotteryRestrictionEO lotteryRestrictionEO : lotteryRestrictionList) {
			boolean restrictionActive = isRestrictionActive(aLotteryPeriodId, lotteryRestrictionEO);
			if (restrictionActive) {
				return true;
			}

		}

		return false;
	}

	private boolean isRestrictionActive(BCcDataId aLotteryPeriodId, BCcLotteryRestrictionEO aLotteryRestrictionEO) {
		BCnLotteryRestrictionType restrictionType = aLotteryRestrictionEO.getRestrictionType();
		if (BCnLotteryRestrictionType.LOTTERY.equals(restrictionType)) {
			return true;
		}
		else if (BCnLotteryRestrictionType.LOTTERY_PERIOD.equals(restrictionType)) {
			if (BCsObjectUtils.objectsEqual(aLotteryRestrictionEO.getLotteryPeriod().getLotteryPeriodId(), aLotteryPeriodId)) {
				return true;
			}
		}
		else {
			throw new IllegalStateException("Unsupported lottery restriction type [" + restrictionType + "]!");
		}

		return false;
	}

	/**
	 * Resolves whether the salesman has won all possible prizes
	 *
	 * @param aSalesmanIdCollection the identifier of the salesman
	 * @param aLotteryPeriodId the identifier of the lottery period
	 * @param aReferenceDate reference date
	 * @return <code>true</code> if all possible lottery prizes have been won
	 */
	@Override
	protected boolean resolveSalesmanLotteryPrizesAlreadyWon(
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate) {

		BCiDaoManager daoManager = getDaoManager();
		T coinBasedLotteryPeriodEO = resolveCoinBasedLotteryPeriod(aLotteryPeriodId);

		Integer maximalWonPrizes = coinBasedLotteryPeriodEO.getMaximalWonPrizes();
		if (maximalWonPrizes != null) {
			BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
			Integer wonPrizeCount = lotteryDAO.resolveLotteryWonPrizeCount(
					aLotteryPeriodId,
					aSalesmanIdCollection,
					new BCnLotteryDrawState[] {
							BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
					},
					null,
					aReferenceDate,
					false);

			if (wonPrizeCount != null && maximalWonPrizes.compareTo(wonPrizeCount) <= 0) {
				return true;
			}
		}

		boolean salesmanLotteryPrizesAlreadyWon = super.resolveSalesmanLotteryPrizesAlreadyWon(
				aSalesmanIdCollection,
				aLotteryPeriodId,
				aReferenceDate);
		return salesmanLotteryPrizesAlreadyWon;
	}

	@Override
	protected BCcLotteryPrizeEO assignSalesmanLotteryPrize(BCcLotteryDrawEO aLotteryDrawEO, BCcSalesmanEO aSalesmanEO) {
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aLotteryDrawEO.getLotteryPrizeCategory();
		if (lotteryPrizeCategoryEO == null || lotteryPrizeCategoryEO.isExtraDrawPrize()) {
			return null;
		}

		Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = lotteryPrizeCategoryEO.getLotteryPrizeCollection();
		if (lotteryPrizeCollection.size() == 1) {
			BCcLotteryPrizeEO lotteryPrizeEO = lotteryPrizeCollection.stream()
					.findFirst()
					.orElseThrow(() -> new IllegalStateException("The lottery prize has not been assigned!"));

			Collection<BCcLotteryPrizeParameterDefinitionEO> lotteryPrizeParameterDefinitionCollection = lotteryPrizeEO.getLotteryPrizeParameterDefinitionCollection();
			if (!lotteryPrizeParameterDefinitionCollection.isEmpty()) {
				return null;
			}

			return lotteryPrizeEO;
		}
		else {
			return null;
		}
	}

	@Override
	protected Integer resolveUsedCoins(BCcSalesmanEO aSalesmanEO, BCcLotteryPeriodEO aLotteryPeriodEO, boolean aUseExtraCoins) {

		T coinBasedLotteryPeriodEO = resolveCoinBasedLotteryPeriod(aLotteryPeriodEO.getLotteryPeriodId());

		if (aUseExtraCoins) {
			return coinBasedLotteryPeriodEO.getExtraCoinsPerExtraAttempt();
		}
		else {
			return coinBasedLotteryPeriodEO.getCoinsPerAttempt();
		}
	}

	@Override
	protected final Integer resolveUsedLotteryTickets(
			BCcSalesmanEO aSalesmanEO,
			BCcLotteryPeriodEO aLotteryPeriodEO,
			boolean aUseExtraLotteryTickets) {
		return 0;
	}

	@Override
	protected String resolveLotteryPrizeComment(
			BCcLotteryPrizeEO aLotteryPrizeEO,
			List<BCiLotteryPrizeParameterValue> aLotteryPrizeParameterValueList) {

		return null;
	}

	@Override
	protected void notifySalesmanLotteryPrizeAssigned(
			BCiCompetitionScope aCompetitionScope,
			BCcLotteryDrawEO aLotteryDrawEO) {

		if (!BCsObjectUtils.objectsEqual(aCompetitionScope.getSalesmanId(), aLotteryDrawEO.getSalesmanId())) {
			throw new IllegalArgumentException("Invalid lottery draw for the competition scope!");
		}

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aLotteryDrawEO.getLotteryPrizeCategory();
		if (lotteryPrizeCategoryEO.isExtraDrawPrize()) {
			if (extraDrawPrizeDefinition == null) {
				throw new IllegalStateException("The extra draw prize definition is missing!");
			}
			performSalesmanExtraLotteryTicketCustomAction(aCompetitionScope, extraDrawPrizeDefinition, null, null, null, true, false);
		}

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
		BCcLotteryPrizeEO lotteryPrizeEO = aLotteryDrawEO.getLotteryPrize();

		BCcPrizeDefinitionEO prizeDefinitionEO = prizeDAO.findPrizeDefinitionByLotteryPrize(lotteryPrizeEO.getLotteryPrizeId());
		if (prizeDefinitionEO != null) {
			BCiPrizeCoreService prizeCoreService = getPrizeCoreService();
			prizeCoreService.createWonPrize(
					prizeDefinitionEO.getPrizeDefinitionId(),
					aLotteryDrawEO.getSalesmanId(),
					aLotteryDrawEO.getLotteryDrawId(),
					null);
		}

	}

	@Override
	protected void initializeProvider(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroupEO) {
		super.initializeProvider(aLotterySaleEvaluationGroupEO);

		Set<String> extraDrawPrizeActionCodeSet = getSupportedExtraDrawPrizeActionCodeSet();
		if ((extraDrawPrizeActionCodeSet != null) && (!extraDrawPrizeActionCodeSet.isEmpty())) {
			List<BCcExtraLotteryTicketDefinition> extraLotteryTicketDefinitionList = getExtraLotteryTicketDefinitionList();
			List<BCcExtraLotteryTicketDefinition> extraDrawPrizeDefinitionList = extraLotteryTicketDefinitionList.stream()
					.filter(e -> (BCnExtraLotteryTicketType.CUSTOM.equals(e.getExtraLotteryTicketType())
							&& (extraDrawPrizeActionCodeSet.contains(((BCcExtraCustomLotteryTicketDefinition) e).getExtraLotteryTicketCode())))).collect(
							Collectors.toList());
			if (extraDrawPrizeDefinitionList.size() > 1) {
				throw new IllegalStateException("There are more than one extra draw prize action");
			}
			extraDrawPrizeDefinition = extraDrawPrizeDefinitionList.stream()
					.findFirst()
					.orElseThrow(() -> new IllegalStateException("The extra draw prize action wasn't found!"));
		}
	}
}
