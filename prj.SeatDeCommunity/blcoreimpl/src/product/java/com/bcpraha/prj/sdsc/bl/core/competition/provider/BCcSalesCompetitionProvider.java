package com.bcpraha.prj.sdsc.bl.core.competition.provider;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.context.ApplicationContext;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSaleRegistrationDeletionStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSaleRegistrationStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcSalesmanCompetitionStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationDeletionStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSalesCompetitionEvaluationGroupProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSalesmanCompetitionStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSalesmanCompetitionStatusDefinition;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils.BCcSalesmanCompetitionStatistics;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotteryPrizeParameterValue;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesmanLotteryStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiSalesmanTrophyStatus;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.common.competition.BCiRankingEvaluationData;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionProvider}
 * </p>
 * <p>
 * Description: Sales competition provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2810 $
 * @date 15.1.2011 23:52:25
 */
public abstract class BCcSalesCompetitionProvider extends BCcSalesmanCompetitionProvider<BCcSalesCompetitionEO> implements
		BCiSalesCompetitionProvider {

	private static final BCnCompetitionType[] SUPPORTED_COMPETITION_TYPES = new BCnCompetitionType[] {
			BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
	};

	private Map<String, String> salesCompetitionEvaluationGroupProviderRegistrationMap;
	private Map<BCcDataId, BCiSalesCompetitionEvaluationGroupProvider> salesCompetitionEvaluationGroupProviderMap;

	private BCcDataId[] rankingDependentCompetitionIds;
	private BCcDataId[] salesRatingComparableCompetitionIds;

	private Integer competitionYear;

	/**
	 * Constructs {@link BCcSalesCompetitionProvider}
	 *
	 * @param aCompetitionId Identifier of the competition
	 */
	public BCcSalesCompetitionProvider(BCcDataId aCompetitionId) {
		super(aCompetitionId);
	}

	@Override
	public boolean resolveIsCompetitionAccessible(BCiSessionUser aSessionUser) {
		boolean competitionAccessible = super.resolveIsCompetitionAccessible(aSessionUser);
		if (!competitionAccessible) {
			return false;
		}

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			if (provider.resolveIsCompetitionEvaluationGroupAccessible(aSessionUser)) {
				return true;
			}
		}

		return false;
	}

	@Override
	public final Map<BCcDataId, BCiSaleRegistrationEvaluationResult> evaluateSaleRegistration(BCcDataId aSaleRegistrationId) {

		if (!resolveIsSaleRegistrationRelevant(aSaleRegistrationId)) {
			return null;
		}

		if (!resolveIsEvaluationActive()) {
			return null;
		}

		Map<BCcDataId, BCiSaleRegistrationEvaluationResult> saleRegistrationEvaluationMap = new HashMap<>(
				salesCompetitionEvaluationGroupProviderMap.size());

		boolean relevantSaleRegistration = false;

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			BCiSaleRegistrationEvaluationResult saleRegistrationEvaluationResult = provider.evaluateSaleRegistration(
					aSaleRegistrationId,
					true,
					true,
					true,
					false);

			if (saleRegistrationEvaluationResult.isRelevantSaleRegistration()) {
				if (relevantSaleRegistration) {
					throw new BCxFatalException("The sale registration [" + aSaleRegistrationId
							+ "] is relevant for more then one evaluation group");
				}

				if (saleRegistrationEvaluationResult.isValidSaleRegistration()) {
					saleRegistrationEvaluationMap.put(provider.getSaleEvaluationGroupId(), saleRegistrationEvaluationResult);
				}
				relevantSaleRegistration = true;
			}
		}

		return saleRegistrationEvaluationMap;
	}

	@Override
	public final BCiSaleRegistrationStatus resolveSaleRegistrationStatus(BCcDataId aSaleRegistrationId) {

		if (!resolveIsSaleRegistrationRelevant(aSaleRegistrationId)) {
			return new BCcSaleRegistrationStatus(false, new String[] {
					"Invalid registration!"
			});
		}

		boolean relevantSaleRegistration = false;
		String[] status = null;
		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			BCiSaleRegistrationEvaluationResult saleRegistrationEvaluationResult = provider.evaluateSaleRegistration(
					aSaleRegistrationId,
					false,
					false,
					false,
					true);
			if (saleRegistrationEvaluationResult.isRelevantSaleRegistration()) {
				if (relevantSaleRegistration) {
					throw new BCxFatalException("The sale registration [" + aSaleRegistrationId + "] is relevant for more then one evaluation group");
				}

				Integer points = saleRegistrationEvaluationResult.getPoints();
				if (!saleRegistrationEvaluationResult.isValidSaleRegistration() || (points == null) || (points == 0)) {
					status = saleRegistrationEvaluationResult.getInvalidSaleRegistrationReasons();
				}
				relevantSaleRegistration = true;
			}
		}

		if (!relevantSaleRegistration) {
			BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
			BCcSaleRegistrationEO saleRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

			if (saleRegistrationEO.getCarType() == null) {
				relevantSaleRegistration = true;
				status = new String[] {
						"Zu dieser Kommissionsnummer wurde aktuell noch kein Fahrzeug gefunden!"
				};
			}
		}

		return new BCcSaleRegistrationStatus(relevantSaleRegistration, status);
	}

	@Override
	public Map<BCcDataId, BCiSaleRegistrationDeletionStatus> resolveSaleRegistrationDeletionStatus(
			BCcDataId aSaleRegistrationId) {

		boolean isSaleRegistrationRelevant = resolveIsSaleRegistrationRelevant(aSaleRegistrationId);
		if (!isSaleRegistrationRelevant) {
			return null;
		}

		boolean isEvaluationActive = resolveIsEvaluationActive();
		Map<BCcDataId, BCiSaleRegistrationDeletionStatus> saleRegistrationDeletionStatusMap = new HashMap<>();

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			BCiSaleRegistrationDeletionStatus saleRegistrationDeletionStatus;

			if (!isEvaluationActive) {
				saleRegistrationDeletionStatus = new BCcSaleRegistrationDeletionStatus(false, null, null);
			}
			else {
				saleRegistrationDeletionStatus = provider.resolveSaleRegistrationDeletionStatus(aSaleRegistrationId);
			}

			if (saleRegistrationDeletionStatus != null) {
				saleRegistrationDeletionStatusMap.put(provider.getSaleEvaluationGroupId(), saleRegistrationDeletionStatus);
			}
		}
		return saleRegistrationDeletionStatusMap;
	}

	/**
	 * Resolves if the sale registration should be even consider by provider or completely ignored
	 *
	 * @param aSaleRegistrationId sale registration
	 * @return true if registration is relevant otherwise false
	 */
	protected boolean resolveIsSaleRegistrationRelevant(BCcDataId aSaleRegistrationId) {
		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
		BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.NONE);

		return resolveIsDepartmentDependentDataValid(salesRegistrationEO);
	}

	@Override
	public final Integer resolveAvailableSaleRegistrationCount() {
		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
		Set<BCiSaleRegistrationValidityRestrictionOTO> saleRegistrationValidityRestrictionSet = resolveSaleRegistrationValidityRestrictionSet();

		Integer availableSaleRegistrationCount = BCsCommonUtils.coalesce(
				saleRegistrationDAO.getAvailableSaleRegistrationCount(saleRegistrationValidityRestrictionSet),
				0L).intValue();

		return availableSaleRegistrationCount;
	}

	/**
	 * Resolves the set of sale registration validity restrictions
	 *
	 * @return the set of sale registration validity restrictions
	 */
	protected Set<BCiSaleRegistrationValidityRestrictionOTO> resolveSaleRegistrationValidityRestrictionSet() {
		Set<BCiSaleRegistrationValidityRestrictionOTO> saleRegistrationValidityRestrictionSet = new HashSet<>();
		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			Set<BCiSaleRegistrationValidityRestrictionOTO> providerSaleRegistrationValidityRestrictionSet = provider.getSaleRegistrationValidityRestrictionSet();
			if (providerSaleRegistrationValidityRestrictionSet != null) {
				saleRegistrationValidityRestrictionSet.addAll(providerSaleRegistrationValidityRestrictionSet);
			}
		}
		return saleRegistrationValidityRestrictionSet;
	}

	@Override
	public final boolean resolveIsCoinsVisible(BCcDataId aSalesmanId) {

		Boolean salesCompetitionCoinsVisible = null;

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			Boolean coinsVisible = provider.resolveIsCoinsVisible(aSalesmanId);
			if (coinsVisible != null) {
				if (aSalesmanId != null) {
					if (salesCompetitionCoinsVisible != null) {
						throw new BCxFatalException("The salesman [" + aSalesmanId + "] is relevant for more then one evaluation group");
					}
				}

				if ((salesCompetitionCoinsVisible == null) || (!salesCompetitionCoinsVisible)) {
					salesCompetitionCoinsVisible = coinsVisible;
				}
			}
		}

		return salesCompetitionCoinsVisible != null && salesCompetitionCoinsVisible;
	}

	@Override
	public boolean resolveIsSalesmanTrophyAccessible(BCcDataId aSalesmanId) {

		Boolean isTrophyAccessible = null;
		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			Boolean trophyAccessible = provider.resolveIsSalesmanTrophyAccessible(aSalesmanId);
			if (trophyAccessible != null) {
				if (aSalesmanId != null && isTrophyAccessible != null) {
					throw new BCxFatalException("The salesman [" + aSalesmanId + "] is relevant for more then one evaluation group");
				}
				isTrophyAccessible = trophyAccessible;
			}
		}

		return Boolean.TRUE.equals(isTrophyAccessible);
	}

	@Override
	public final void evaluateSalesmanTrophies(BCcDataId aSalesmanId) {
		if (!resolveIsEvaluationActive()) {
			return;
		}

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			provider.evaluateSalesmanTrophies(aSalesmanId);
		}
	}

	@Override
	public final void updateSalesmanTrophies(BCcDataId aSalesmanId, BCcDataId aTrophySaleEvaluationGroupId) {
		if (!resolveIsEvaluationActive()) {
			return;
		}
		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForTrophyGroup(aTrophySaleEvaluationGroupId);
		provider.updateSalesmanTrophies(aSalesmanId, aTrophySaleEvaluationGroupId);
	}

	@Override
	public final BCiSalesmanTrophyStatus resolveSalesmanTrophyStatus(
			BCcDataId aSalesmanId,
			BCcDataId aTrophySaleEvaluationGroupId,
			BCcDataId aTrophyStepId) {
		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForTrophyGroup(aTrophySaleEvaluationGroupId);
		return provider.resolveSalesmanTrophyStatus(aSalesmanId, aTrophySaleEvaluationGroupId, aTrophyStepId);
	}

	@Override
	public final String resolveNextSalesmanTrophyCondition(BCcDataId aSalesmanId, BCcDataId aTrophySaleEvaluationGroupId) {
		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForTrophyGroup(aTrophySaleEvaluationGroupId);
		return provider.resolveNextSalesmanTrophyCondition(aSalesmanId, aTrophySaleEvaluationGroupId);
	}

	@Override
	public boolean resolveIsSalesmanLotteryAccessible(BCcDataId aSalesmanId, BCnLotteryType aLotteryType) {

		Boolean isLotteryAccessible = null;
		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			Boolean lotteryAccessible = provider.resolveIsSalesmanLotteryAccessible(aSalesmanId, aLotteryType);

			if (lotteryAccessible != null) {
				if (aSalesmanId != null && isLotteryAccessible != null) {
					throw new BCxFatalException("The salesman [" + aSalesmanId + "] is relevant for more then one evaluation group");
				}
				isLotteryAccessible = lotteryAccessible;
			}
		}

		return Boolean.TRUE.equals(isLotteryAccessible);
	}

	@Override
	public final void evaluateSalesmanLotteries(BCcDataId aSalesmanId) {
		if (!resolveIsEvaluationActive()) {
			return;
		}

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			provider.evaluateSalesmanLotteries(aSalesmanId);
		}
	}

	@Override
	public final void updateSalesmanLottery(BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId) {
		if (!resolveIsEvaluationActive()) {
			return;
		}
		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		provider.updateSalesmanLottery(aSalesmanId, aLotterySaleEvaluationGroupId);
	}

	@Override
	public BCcDataId resolveCurrentLotteryPeriodId(BCcDataId aLotterySaleEvaluationGroupId, Date aReferenceDate) {
		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		return provider.resolveCurrentLotteryPeriodId(aLotterySaleEvaluationGroupId, aReferenceDate);
	}

	@Override
	public final void distributeLotteryPrizes(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aRegenerateNotUsedPrizes) {

		if (!resolveIsPossibleToDistributeLotteryPrizes(aLotteryPeriodId)) {
			return;
		}
		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		provider.distributeLotteryPrizes(aLotterySaleEvaluationGroupId, aLotteryPeriodId, aRegenerateNotUsedPrizes);
	}

	/**
	 * Resolves whether is possible to distribute lottery prizes
	 *
	 * @param aLotteryPeriodId the identifier of the lottery period
	 * @return flag
	 */
	protected boolean resolveIsPossibleToDistributeLotteryPrizes(BCcDataId aLotteryPeriodId) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();
		BCcLotteryPeriodEO lotteryPeriodEO = lotteryDAO.getLotteryPeriod(aLotteryPeriodId, LockMode.NONE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (!currentDate.after(lotteryPeriodEO.getValidUntil())) {
			return true;
		}

		return false;
	}

	@Override
	public final BCcDataId resolveSalesmanLotterySaleEvaluationGroupId(BCcDataId aSalesmanId, BCnLotteryType aLotteryType) {

		BCcDataId lotterySaleEvaluationGroupId = null;

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			BCcDataId providerLotterySaleEvaluationGroupId = provider.resolveSalesmanLotterySaleEvaluationGroupId(aSalesmanId, aLotteryType);
			if (providerLotterySaleEvaluationGroupId != null) {
				if (aSalesmanId == null) {
					return providerLotterySaleEvaluationGroupId;
				}

				if (lotterySaleEvaluationGroupId != null) {
					throw new BCxFatalException("The salesman [" + aSalesmanId + "] is relevant for more then one evaluation group");
				}
				lotterySaleEvaluationGroupId = providerLotterySaleEvaluationGroupId;
			}
		}

		return lotterySaleEvaluationGroupId;
	}

	@Override
	public boolean resolveIsLotteryDrawAvailable(
			BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryPeriodId) {

		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		boolean isLotteryDrawAvailable = provider.resolveIsLotteryDrawAvailable(aSalesmanId, aLotterySaleEvaluationGroupId, aLotteryPeriodId);

		return isLotteryDrawAvailable;
	}

	@Override
	public final BCiSalesmanLotteryStatus resolveSalesmanLotteryStatus(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId) {
		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		BCiSalesmanLotteryStatus locSalesmanLotteryStatus = provider.resolveSalesmanLotteryStatus(
				aSalesmanId,
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId);

		return locSalesmanLotteryStatus;
	}

	@Override
	public Set<BCcDataId> resolveSalesmanWonPrizeCategoryIdSet(
			BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryPeriodId) {

		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		Set<BCcDataId> wonPrizeCategoryIdSet = provider.resolveSalesmanWonPrizeCategoryIdSet(
				aSalesmanId,
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId);

		return wonPrizeCategoryIdSet;
	}

	@Override
	public Integer resolveAvailableLotteryCoinCount(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate) {
		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		Integer availableLotteryCoinCount = provider.resolveAvailableLotteryCoinCount(
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId,
				aReferenceDate);

		return availableLotteryCoinCount;
	}

	@Override
	public Set<BCcDataId> resolveCurrentlyNotAvailableLotterySalesmanIdSet(
			BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryPeriodId, Date aReferenceDate) {

		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		Set<BCcDataId> salesmanIdSet = provider.resolveCurrentlyNotAvailableLotterySalesmanIdSet(
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId,
				aReferenceDate);

		return salesmanIdSet;
	}

	@Override
	public final BCcDataId drawSalesmanLottery(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aUseExtraLotteryTickets) {

		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		BCcDataId locLotteryDrawId = provider.drawSalesmanLottery(
				aSalesmanId,
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId,
				aUseExtraLotteryTickets);

		return locLotteryDrawId;
	}

	@Override
	public final void updateSalesmanLotteryPrize(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId,
			List<BCiLotteryPrizeParameterValue> aLotteryPrizeParameterValueList) {

		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		provider.updateSalesmanLotteryPrize(
				aSalesmanId,
				aLotterySaleEvaluationGroupId,
				aLotteryDrawId,
				aLotteryPrizeId,
				aLotteryPrizeParameterValueList);
	}

	@Override
	public boolean resolveIsLotteryPrizeAvailable(
			BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryDrawId, BCcDataId aLotteryPrizeId) {

		BCiSalesCompetitionEvaluationGroupProvider provider = getProviderForLotteryGroup(aLotterySaleEvaluationGroupId);
		boolean isLotteryPrizeAvailable = provider.resolveIsLotteryPrizeAvailable(
				aSalesmanId,
				aLotterySaleEvaluationGroupId,
				aLotteryDrawId,
				aLotteryPrizeId);

		return isLotteryPrizeAvailable;
	}

	@Override
	public final boolean resolveIsLotteryTicketVisible(BCcDataId aSalesmanId) {
		Boolean locSalesCompetitionLotteryTicketVisible = null;

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			Boolean locLotteryTicketVisible = provider.resolveIsLotteryTicketVisible(aSalesmanId);
			if (locLotteryTicketVisible != null) {
				if (aSalesmanId != null) {
					if (locSalesCompetitionLotteryTicketVisible != null) {
						throw new BCxFatalException("The salesman [" + aSalesmanId + "] is relevant for more then one evaluation group");
					}
				}

				if ((locSalesCompetitionLotteryTicketVisible == null) || (!locSalesCompetitionLotteryTicketVisible)) {
					locSalesCompetitionLotteryTicketVisible = locLotteryTicketVisible;
				}
			}
		}

		return locSalesCompetitionLotteryTicketVisible != null && locSalesCompetitionLotteryTicketVisible;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public final boolean resolvePossibleToAcceptParticipation(BCcDataId aSalesmanId) {
		if (!resolveIsEvaluationActive()) {
			return false;
		}

		boolean possibleToAcceptParticipation = false;
		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			boolean result = provider.resolvePossibleToAcceptParticipation(aSalesmanId);
			if (result) {
				if (possibleToAcceptParticipation) {
					throw new BCxFatalException("The salesman [" + aSalesmanId + "] is relevant for more then one evaluation group");
				}
				possibleToAcceptParticipation = true;
			}
		}

		return possibleToAcceptParticipation;
	}

	@Override
	public final void acceptParticipation(BCcDataId aSalesmanId) {
		if (!resolveIsEvaluationActive()) {
			return;
		}

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			provider.acceptParticipation(aSalesmanId);
		}
	}

	@Override
	public final List<BCcDataId> assignSalesmanToGroups(BCcDataId aSalesmanId) {
		if (!resolveIsEvaluationActive()) {
			return null;
		}

		List<BCcDataId> locSalesmanGroupDefinitionList = new ArrayList<>(salesCompetitionEvaluationGroupProviderMap.size());

		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			BCcDataId locSalesmanGroupDefinitionId = provider.assignSalesmanToGroup(aSalesmanId);
			if (locSalesmanGroupDefinitionId != null) {
				locSalesmanGroupDefinitionList.add(locSalesmanGroupDefinitionId);
			}
		}

		return locSalesmanGroupDefinitionList;
	}

	@Override
	public final BCiSalesmanCompetitionStatus resolveSalesmanCompetitionStatus(BCcDataId aSalesmanId) {
		/* Initialize of supportive services */
		BCiDaoManager daoManager = getDaoManager();

		BCiSalesCompetitionDAO saleCompetitionDAO = daoManager.getSalesCompetitionDAO();

		/* Searching of the salesman status definition */

		BCiSalesmanCompetitionStatusDefinition relevantSalesmanStatusDefinition = null;
		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			BCiSalesmanCompetitionStatusDefinition salesmanStatusDefinition = provider.resolveSalesmanStatusDefinition(aSalesmanId);

			if (salesmanStatusDefinition != null) {
				if (relevantSalesmanStatusDefinition != null) {
					throw new BCxFatalException("There are more relevant salesman status definitions for the salesman [" + aSalesmanId + "]");
				}

				relevantSalesmanStatusDefinition = salesmanStatusDefinition;
			}
		}

		/* Ranking position evaluation */
		BCcDataId competitionId = getCompetitionId();
		Long salesCount = resolveSalesmanCompetitionSalesCountStatistics(aSalesmanId);

		BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO = saleCompetitionDAO.findSalesmanGroupDefinition(
				competitionId,
				aSalesmanId);
		BCcDataId salesmanGroupDefinitionId;
		Integer topSalesmenCount;
		Integer topSalesmenMinPoints;
		if (relevantSalesmanStatusDefinition == null || salesmanGroupDefinitionEO == null) {
			return new BCcSalesmanCompetitionStatus(
					null,
					false,
					salesCount == null ? null : salesCount.intValue(),
					null,
					null,
					null,
					null,
					null);
		}
		else {
			salesmanGroupDefinitionId = salesmanGroupDefinitionEO.getSalesmanGroupDefinitionId();
			topSalesmenCount = salesmanGroupDefinitionEO.getTopSalesmenCount();
			topSalesmenMinPoints = salesmanGroupDefinitionEO.getTopSalesmenMinPoints();
		}

		BCcSalesmanCompetitionStatistics salesmanCompetitionStatistics = resolveSalesmanCompetitionStatistics(
				aSalesmanId,
				salesmanGroupDefinitionId,
				topSalesmenCount);

		Integer position = salesmanCompetitionStatistics.getPosition();
		Integer points = salesmanCompetitionStatistics.getPoints();
		if (points == null) {
			points = 0;
		}
		Integer coins = salesmanCompetitionStatistics.getCoins();

		Integer lastTopSalesmanTotalPoints = salesmanCompetitionStatistics.getLastTopSalesmanTotalPoints();

		Integer remainingPointsToWin;
		if (lastTopSalesmanTotalPoints > points) {
			if (topSalesmenMinPoints > lastTopSalesmanTotalPoints) {
				remainingPointsToWin = BCsCommonUtils.subtractIntegers(topSalesmenMinPoints, points);
			}
			else {
				remainingPointsToWin = BCsCommonUtils.subtractIntegers(lastTopSalesmanTotalPoints, points) + 1;
			}
		}
		else {
			if (points < topSalesmenMinPoints) {
				remainingPointsToWin = BCsCommonUtils.subtractIntegers(topSalesmenMinPoints, points);
			}
			else {
				Integer absolutePosition = salesmanCompetitionStatistics.getAbsolutePosition();
				if (absolutePosition > topSalesmenCount) {
					remainingPointsToWin = 1;
				}
				else {
					remainingPointsToWin = 0;
				}
			}
		}

		Integer remainingCoins = null;
		if (relevantSalesmanStatusDefinition.isCoinsVisible()) {

			BCcDataId lotterySaleEvaluationGroupId = resolveSalesmanLotterySaleEvaluationGroupId(aSalesmanId, BCnLotteryType.SLOT_MACHINE);
			if (lotterySaleEvaluationGroupId != null) {
				BCiSalesmanLotteryStatus salesmanLotteryStatus = resolveSalesmanLotteryStatus(
						aSalesmanId,
						lotterySaleEvaluationGroupId,
						null);
				remainingCoins = salesmanLotteryStatus.getTotalCoins() - salesmanLotteryStatus.getUsedCoins();
			}
			else {
				remainingCoins = coins == null ? 0 : coins;
			}
		}

		return new BCcSalesmanCompetitionStatus(
				position,
				remainingPointsToWin == 0,
				salesCount == null ? 0 : salesCount.intValue(),
				points,
				relevantSalesmanStatusDefinition.isCoinsVisible() ? coins == null ? 0 : coins : null,
				remainingCoins,
				remainingPointsToWin,
				relevantSalesmanStatusDefinition.getRemainingPointsToWinLabel());
	}

	/**
	 * Resolves the salesman competition statistics
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @param aSalesmanGroupDefinitionId the identifier of the salesman group definition
	 * @param aTopSalesmenCount the number of top salesmen
	 * @return the salesman competition statistics
	 */
	protected BCcSalesmanCompetitionStatistics resolveSalesmanCompetitionStatistics(
			BCcDataId aSalesmanId,
			BCcDataId aSalesmanGroupDefinitionId,
			Integer aTopSalesmenCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		List<BCiRankingEvaluationData> rankingEvaluationList = salesCompetitionDAO.getRankingEvaluationList(
				getCompetitionId(),
				aSalesmanGroupDefinitionId);

		BCcSalesmanCompetitionStatistics salesmanCompetitionStatistics = BCsCompetitionProviderUtils.resolveSalesmanCompetitionStatistics(
				aSalesmanId,
				rankingEvaluationList,
				aTopSalesmenCount);

		return salesmanCompetitionStatistics;
	}

	/**
	 * Resolves the number of sales for the salesman competition statistics
	 *
	 * @param aSalesmanId the identifier of teh salesman
	 * @return the number of sales
	 */
	protected Long resolveSalesmanCompetitionSalesCountStatistics(BCcDataId aSalesmanId) {

		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();
		Long saleEvaluationCount = salesCompetitionDAO.getSaleEvaluationCount(
				new BCcDataId[] { getCompetitionId() },
				null, null, null, null,
				null,
				null,
				null,
				aSalesmanId,
				null,
				null,
				null);

		return saleEvaluationCount;
	}

	@Override
	public final Set<BCcDataId> resolveDependentCompetitionTopSalesmen() {
		if ((rankingDependentCompetitionIds == null) || (rankingDependentCompetitionIds.length == 0)) {
			return Collections.emptySet();
		}

		/* Initialize of supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiSalesCompetitionDAO salesmanCompetitionDAO = daoManager.getSalesCompetitionDAO();

		Set<BCcDataId> topSalesmanIdSet = new HashSet<>();
		for (BCcDataId salesCompetitionId : rankingDependentCompetitionIds) {
			List<BCcSalesmanGroupDefinitionEO> locSalesmanGroupDefinitionList = salesmanCompetitionDAO.getSalesmanGroupDefinitionList(
					salesCompetitionId);
			for (BCcSalesmanGroupDefinitionEO salesmanGroupDefinitionEO : locSalesmanGroupDefinitionList) {

				BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

				List<BCiRankingEvaluationData> rankingEvaluationList = salesCompetitionDAO.getRankingEvaluationList(
						salesCompetitionId,
						salesmanGroupDefinitionEO.getSalesmanGroupDefinitionId());

				Integer topSalesmenMinPoints = salesmanGroupDefinitionEO.getTopSalesmenMinPoints();
				Integer topSalesmenCount = salesmanGroupDefinitionEO.getTopSalesmenCount();
				int topSalesmanIndex = 0;

				for (BCiRankingEvaluationData rankingEvaluationData : rankingEvaluationList) {

					if ((rankingEvaluationData.getPoints() == null ? 0 : rankingEvaluationData.getPoints()) < topSalesmenMinPoints) {
						continue;
					}

					if (topSalesmanIndex < topSalesmenCount) {
						BCcDataId salesmanId = rankingEvaluationData.getDataId();
						if (!topSalesmanIdSet.contains(salesmanId)) {
							topSalesmanIdSet.add(salesmanId);
							topSalesmanIndex++;
						}
					}
					else {
						break;
					}
				}
			}
		}

		return topSalesmanIdSet;
	}

	@Override
	public final BCcDataId[] getSalesRatingComparableCompetitionIds() {
		return salesRatingComparableCompetitionIds;
	}

	@Override
	public final Integer getCompetitionYear() {
		return competitionYear;
	}

	@Override
	public void generatePrizes() {
		for (BCiSalesCompetitionEvaluationGroupProvider provider : salesCompetitionEvaluationGroupProviderMap.values()) {
			provider.generatePrizes();
		}
	}

	@Override
	protected BCnCompetitionType[] getSupportedCompetitionTypes() {
		return SUPPORTED_COMPETITION_TYPES;
	}

	/**
	 * Gets array of ranking dependent competition codes
	 *
	 * @return array of ranking dependent competition codes
	 */
	protected abstract String[] getRankingDependentCompetitionCodes();

	/**
	 * Gets array of comparable competitions for sales rating. Can be <code>null</code> - no
	 * competition for comparison
	 *
	 * @return array of comparable competitions for sales rating
	 */
	protected abstract String[] getSalesRatingComparableCompetitionCodes();

	@Override
	protected void initializeProvider(BCcSalesCompetitionEO aCompetitionEO) {
		salesCompetitionEvaluationGroupProviderRegistrationMap = new HashMap<>();

		registerSalesCompetitionEvaluationGroupProviders();
		initializeSalesCompetitionEvaluationGroupProviders(aCompetitionEO);

		String[] rankingDependentCompetitionCodes = getRankingDependentCompetitionCodes();
		rankingDependentCompetitionIds = BCsCompetitionProviderUtils.resolveSalesCompetitionIds(
				getDaoManager(),
				rankingDependentCompetitionCodes,
				getCompetitionId());

		String[] salesRatingComparableCompetitionCodes = getSalesRatingComparableCompetitionCodes();
		salesRatingComparableCompetitionIds = BCsCompetitionProviderUtils.resolveSalesCompetitionIds(
				getDaoManager(),
				salesRatingComparableCompetitionCodes,
				getCompetitionId());

		competitionYear = BCsDateTimeUtils.createYearOfDate(
				aCompetitionEO.getSellingStartDate(),
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);
	}

	/**
	 * Registers sales competition evaluation group providers
	 */
	protected abstract void registerSalesCompetitionEvaluationGroupProviders();

	/**
	 * Registers a sales competition evaluation group provider
	 *
	 * @param aSaleEvaluationGroupCode Sale evaluation group code
	 * @param aBeanName Name of the provider bean
	 */
	protected final void registerSalesCompetitionEvaluationGroupProvider(String aSaleEvaluationGroupCode, String aBeanName) {
		if (salesCompetitionEvaluationGroupProviderRegistrationMap.containsKey(aSaleEvaluationGroupCode)) {
			throw new IllegalArgumentException("There already exists a provider for the sale evaluation group [" + aSaleEvaluationGroupCode
					+ "]!");
		}
		salesCompetitionEvaluationGroupProviderRegistrationMap.put(aSaleEvaluationGroupCode, aBeanName);
	}

	/**
	 * Initializes providers
	 *
	 * @param aSalesCompetitionEO Sales competition EO
	 */
	private void initializeSalesCompetitionEvaluationGroupProviders(BCcSalesCompetitionEO aSalesCompetitionEO) {
		/* Initialize sales competition */

		Collection<BCcSaleEvaluationGroupEO> saleEvaluationGroupCollection = aSalesCompetitionEO.getSaleEvaluationGroupCollection();

		salesCompetitionEvaluationGroupProviderMap = new HashMap<>(
				saleEvaluationGroupCollection.size());
		for (BCcSaleEvaluationGroupEO locSaleEvaluationGroupEO : saleEvaluationGroupCollection) {
			BCiSalesCompetitionEvaluationGroupProvider provider = createProvider(locSaleEvaluationGroupEO);
			salesCompetitionEvaluationGroupProviderMap.put(provider.getSaleEvaluationGroupId(), provider);
		}
	}

	/**
	 * Creates the sales competition provider
	 *
	 * @param aSaleEvaluationGroupEO Sales competition EO
	 * @return Instance of the provider
	 */
	private BCiSalesCompetitionEvaluationGroupProvider createProvider(BCcSaleEvaluationGroupEO aSaleEvaluationGroupEO) {
		/* Initialization of supportive services */
		ApplicationContext applicationContext = BCsApplicationContext.getApplicationContext();

		String beanName = salesCompetitionEvaluationGroupProviderRegistrationMap.get(aSaleEvaluationGroupEO.getSaleEvaluationCode());
		if (beanName == null) {
			throw new BCxFatalException("There is no provider for the sale evaluation group [" + aSaleEvaluationGroupEO.getSaleEvaluationCode()
					+ "]!");
		}

		if (!applicationContext.isPrototype(beanName)) {
			throw new BCxFatalException("The scope of the provider [" + beanName + "] must be [prototype]!");
		}

		BCiSalesCompetitionEvaluationGroupProvider provider = (BCiSalesCompetitionEvaluationGroupProvider) applicationContext.getBean(
				beanName,
				new Object[] {
						aSaleEvaluationGroupEO.getSaleEvaluationGroupId()
				});
		return provider;
	}

	/**
	 * Gets sales competition evaluation group provider for trophy sales evaluation group
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of the trophy sale evaluation group
	 * @return sales competition evaluation group provider
	 */
	private BCiSalesCompetitionEvaluationGroupProvider getProviderForTrophyGroup(BCcDataId aTrophySaleEvaluationGroupId) {
		BCiTrophyDAO trophyDAO = getDaoManager().getTrophyDAO();

		BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroupEO = trophyDAO.getTrophySaleEvaluationGroup(
				aTrophySaleEvaluationGroupId,
				LockMode.NONE);
		BCcSaleEvaluationGroupEO saleEvaluationGroupEO = trophySaleEvaluationGroupEO.getSaleEvaluationGroup();

		BCiSalesCompetitionEvaluationGroupProvider provider = salesCompetitionEvaluationGroupProviderMap.get(saleEvaluationGroupEO.getSaleEvaluationGroupId());
		if (provider == null) {
			throw new BCxFatalException("There is no sales competition evaluation group provider for the sale evaluation group ["
					+ saleEvaluationGroupEO.getSaleEvaluationGroupId() + "]!");
		}
		return provider;
	}

	/**
	 * Gets sales competition evaluation group provider for lottery sales evaluation group
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @return sales competition evaluation group provider
	 */
	private BCiSalesCompetitionEvaluationGroupProvider getProviderForLotteryGroup(BCcDataId aLotterySaleEvaluationGroupId) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				aLotterySaleEvaluationGroupId,
				LockMode.NONE);
		BCcSaleEvaluationGroupEO saleEvaluationGroupEO = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup();

		BCiSalesCompetitionEvaluationGroupProvider provider = salesCompetitionEvaluationGroupProviderMap.get(saleEvaluationGroupEO.getSaleEvaluationGroupId());
		if (provider == null) {
			throw new BCxFatalException("There is no sales competition evaluation group provider for the sale evaluation group ["
					+ saleEvaluationGroupEO.getSaleEvaluationGroupId() + "]!");
		}
		return provider;
	}

	@Override
	protected Class<BCcSalesCompetitionEO> getCompetitionDomainClass() {
		return BCcSalesCompetitionEO.class;
	}

}
