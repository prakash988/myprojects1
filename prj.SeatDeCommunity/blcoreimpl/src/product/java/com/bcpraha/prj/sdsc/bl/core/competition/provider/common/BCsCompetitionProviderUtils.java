package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleBrand;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCigdTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCigdSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.dal.common.competition.BCiRankingEvaluationData;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDealerPartnershipEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerSalesTargetEO;

/**
 * <p>
 * Title: {@link BCsCompetitionProviderUtils}
 * </p>
 * <p>
 * Description: Competition provider utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 24.8.2011 21:45:47
 */
public final class BCsCompetitionProviderUtils {

	/**
	 * Constructs {@link BCsCompetitionProviderUtils}
	 */
	private BCsCompetitionProviderUtils() {
		super();
	}

	/**
	 * Resolves array of sales competition identifiers
	 *
	 * @param aDaoManager Dao manager
	 * @param aCompetitionCodes Array of competition codes
	 * @param aExcludedCompetitionId Identifier of the sales competition which is excluded
	 * @return array of competition identifiers
	 */
	public static BCcDataId[] resolveSalesCompetitionIds(
			BCiDaoManager aDaoManager,
			String[] aCompetitionCodes,
			BCcDataId aExcludedCompetitionId) {
		if (aCompetitionCodes == null) {
			return null;
		}

		BCiCompetitionDAO competitionDAO = aDaoManager.getCompetitionDAO();

		BCcDataId[] competitionIds = new BCcDataId[aCompetitionCodes.length];
		for (int i = 0; i < aCompetitionCodes.length; i++) {
			BCcSalesCompetitionEO salesCompetitionEO = competitionDAO.findCompetition(BCcSalesCompetitionEO.class, aCompetitionCodes[i]);
			if (salesCompetitionEO == null) {
				throw new BCxFatalException("Sales competition [" + aCompetitionCodes[i] + "] was not found!");
			}
			if (BCsObjectUtils.objectsEqual(aExcludedCompetitionId, salesCompetitionEO.getCompetitionId())) {
				throw new BCxFatalException("Sales competition [" + aCompetitionCodes[i]
						+ "] can not be used as the dependent/comparable competition!");
			}

			competitionIds[i] = salesCompetitionEO.getCompetitionId();
		}

		return competitionIds;
	}

	/**
	 * Resolves whether the dealer is in the group of the salesman dealer
	 *
	 * @param aSalesmanDealerEO The salesman dealer
	 * @param aDealerEO the dealer
	 * @param aYear the year
	 * @return <code>true</code> if the dealers are in the group
	 */
	public static boolean resolveIsDealerGroup(BCcDealerEO aSalesmanDealerEO, BCcDealerEO aDealerEO, Integer aYear) {

		if (BCsObjectUtils.objectsEqual(aSalesmanDealerEO.getDealerId(), aDealerEO.getDealerId())) {
			return true;
		}

		if (BCsObjectUtils.objectsEqual(aSalesmanDealerEO.getParentDealerId(), aDealerEO.getDealerId())) {
			return true;
		}

		Collection<BCcDealerPartnershipEO> salesmanDealerPartnershipCollection = aSalesmanDealerEO.getDealerPartnershipCollection();
		Collection<BCcDealerPartnershipEO> saleDealerPartnershipCollection = aDealerEO.getDealerPartnershipCollection();

		for (BCcDealerPartnershipEO dealerPartnershipEO : saleDealerPartnershipCollection) {
			if (!BCsObjectUtils.objectsEqual(dealerPartnershipEO.getYear(), aYear)) {
				continue;
			}

			if (salesmanDealerPartnershipCollection.contains(dealerPartnershipEO)) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Resolves groupped dealer id set
	 *
	 * @param aDealerEO the dealer EO
	 * @param aYear the year
	 * @return the dealer ids of groupped dealers
	 */
	public static Set<String> resolveGroupedDealerNumberSet(BCcDealerEO aDealerEO, Integer aYear) {

		Collection<BCcDealerPartnershipEO> dealerPartnershipCollection = aDealerEO.getDealerPartnershipCollection();

		Set<String> dealerNumberSet = Stream.concat(
						Stream.of(aDealerEO, aDealerEO.getParentDealer())
								.filter(Objects::nonNull),
						dealerPartnershipCollection.stream()
								.filter(e -> BCsObjectUtils.objectsEqual(e.getYear(), aYear))
								.flatMap(e -> e.getDealerCollection().stream()))
				.map(BCcDealerEO::getDealerNumber)
				.collect(Collectors.toSet());

		return dealerNumberSet;
	}

	/**
	 * Resolves annual sales target for the dealer
	 *
	 * @param aDealerEO Dealer EO
	 * @param aSaleBrand sales brand
	 * @param aYear Year
	 * @param aUsePreviousYear Indicates whether previous year is used when the current year has been
	 * 		not defined yet
	 * @return Annual sales target for the dealer
	 */
	public static Integer resolveDealerAnnualSalesTarget(
			BCcDealerEO aDealerEO,
			BCnSaleBrand aSaleBrand, Integer aYear,
			boolean aUsePreviousYear) {

		BCcExternalGsDealerEO externalDealerEO = aDealerEO.getExternalDealer();
		if (externalDealerEO == null) {
			return null;
		}

		Collection<BCcExternalGsDealerSalesTargetEO> dealerSalesTargetCollection = externalDealerEO.getDealerSalesTargetCollection();
		Map<BCnSaleBrand, Integer> currentYearMap = new HashMap<>();
		Map<BCnSaleBrand, Integer> previousYearMap = new HashMap<>();

		for (BCcExternalGsDealerSalesTargetEO locDealerSalesTargetEO : dealerSalesTargetCollection) {
			Integer locYear = locDealerSalesTargetEO.getYear();
			BCnSaleBrand saleBrand = locDealerSalesTargetEO.getSaleBrand();
			if (BCsObjectUtils.objectsEqual(locYear, aYear)) {
				if (locDealerSalesTargetEO.getAnnualSalesTarget() != null) {
					if (BCsObjectUtils.objectsEqual(aSaleBrand, saleBrand)) {
						return locDealerSalesTargetEO.getAnnualSalesTarget();
					}
					currentYearMap.put(saleBrand, locDealerSalesTargetEO.getAnnualSalesTarget());
				}
			}

			if (BCsObjectUtils.objectsEqual(locYear, aYear - 1)) {
				previousYearMap.put(saleBrand, locDealerSalesTargetEO.getAnnualSalesTarget());
			}
		}

		Integer currentYearSalesTarget = resolveDealerAnnualSalesTarget(currentYearMap, aSaleBrand);
		if (currentYearSalesTarget != null) {
			return currentYearSalesTarget;
		}

		if (aUsePreviousYear) {
			Integer previousYearSalesTarget = resolveDealerAnnualSalesTarget(previousYearMap, aSaleBrand);
			return previousYearSalesTarget;
		}

		return null;
	}

	private static Integer resolveDealerAnnualSalesTarget(Map<BCnSaleBrand, Integer> aSaleBrandAnnualTargetMap, BCnSaleBrand aSaleBrand) {
		Integer dealerAnnualSalesTarget = aSaleBrandAnnualTargetMap.get(aSaleBrand);
		if (dealerAnnualSalesTarget != null || !BCnSaleBrand.SEAT_AND_CUPRA.equals(aSaleBrand)) {
			return dealerAnnualSalesTarget;
		}

		Integer seatSalesTarget = aSaleBrandAnnualTargetMap.get(BCnSaleBrand.SEAT);
		Integer cupraSalesTarget = aSaleBrandAnnualTargetMap.get(BCnSaleBrand.CUPRA);
		if (seatSalesTarget != null || cupraSalesTarget != null) {
			return BCsCommonUtils.sumIntegers(seatSalesTarget, cupraSalesTarget);
		}

		return null;
	}

	/**
	 * Resolves statistics for the salesman
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aRankingEvaluationData list of ranking evaluation data
	 * @param aTopSalesmenCount Number of top salesmen
	 * @return The statistics for the salesman
	 */
	public static BCcSalesmanCompetitionStatistics resolveSalesmanCompetitionStatistics(
			BCcDataId aSalesmanId,
			List<BCiRankingEvaluationData> aRankingEvaluationData,
			int aTopSalesmenCount) {

		Integer position = null;
		Integer absolutePosition = null;
		Integer points = null;
		Integer coins = null;

		int lastTopSalesmanTotalPoints = -1;
		int i = 0;

		for (BCiRankingEvaluationData rankingEvaluationData : aRankingEvaluationData) {

			if (i + 1 == aTopSalesmenCount) {
				lastTopSalesmanTotalPoints = rankingEvaluationData.getPoints();
			}

			if (BCsObjectUtils.objectsEqual(aSalesmanId, rankingEvaluationData.getDataId())) {
				position = rankingEvaluationData.getPosition();
				absolutePosition = i + 1;
				points = rankingEvaluationData.getPoints();
				coins = rankingEvaluationData.getCoins();
				break;
			}

			i++;
		}

		return new BCcSalesmanCompetitionStatistics(position, absolutePosition, points, coins, lastTopSalesmanTotalPoints);
	}

	/**
	 * Fills {@link BCiSaleRegistrationValidityRestrictionOTO}
	 *
	 * @param aSaleRegistrationValidityRestrictionOTO OTO to fill
	 * @param aSellingStartDate the selling start date
	 * @param aSellingEndDate the selling end date
	 * @param aCarBrand car brand
	 * @param aCustomerCategoryCodeSet the customer category code set
	 * @param aCarLineCodeSet the car line code set
	 * @param aExcludedCarLineCodeSet the excluded car line code set
	 * @param aRequiredPrCodeSet the required pr codes set
	 * @param aInvalidCustomerNameSet invalid customer name set
	 * @return the filled OTO
	 */
	public static BCigdSaleRegistrationValidityRestrictionOTO fillSaleRegistrationValidityRestrictionOTO(
			BCigdSaleRegistrationValidityRestrictionOTO aSaleRegistrationValidityRestrictionOTO,
			Date aSellingStartDate,
			Date aSellingEndDate,
			BCnCarBrand aCarBrand,
			Set<String> aCustomerCategoryCodeSet,
			Set<String> aCarLineCodeSet,
			Set<String> aExcludedCarLineCodeSet,
			Set<String> aRequiredPrCodeSet,
			Set<String> aInvalidCustomerNameSet) {

		aSaleRegistrationValidityRestrictionOTO.setSellingStartDate(aSellingStartDate);
		aSaleRegistrationValidityRestrictionOTO.setSellingEndDate(aSellingEndDate);
		aSaleRegistrationValidityRestrictionOTO.setCarBrand(aCarBrand);
		aSaleRegistrationValidityRestrictionOTO.setCustomerCategoryCodeSet(aCustomerCategoryCodeSet);
		aSaleRegistrationValidityRestrictionOTO.setCarLineCodeSet(aCarLineCodeSet);
		aSaleRegistrationValidityRestrictionOTO.setExcludedCarLineCodeSet(aExcludedCarLineCodeSet);
		aSaleRegistrationValidityRestrictionOTO.setRequiredPrCodeSet(aRequiredPrCodeSet);
		aSaleRegistrationValidityRestrictionOTO.setInvalidCustomerNameSet(aInvalidCustomerNameSet);

		return aSaleRegistrationValidityRestrictionOTO;
	}

	/**
	 * Fills {@link BCiTrophyFieldItemOTO}
	 *
	 * @param aTrophyFieldItemOTO TO to fill
	 * @param aLabel label
	 * @param aValue value
	 * @return Filled TO
	 */
	public static BCigdTrophyFieldItemOTO fillTrophyFieldItemOTO(BCigdTrophyFieldItemOTO aTrophyFieldItemOTO, String aLabel, String aValue) {
		aTrophyFieldItemOTO.setLabel(aLabel);
		aTrophyFieldItemOTO.setValue(aValue);

		return aTrophyFieldItemOTO;
	}

	public static class BCcSalesmanCompetitionStatistics {

		private final Integer position;
		private final Integer absolutePosition;
		private final Integer fPoints;
		private final Integer fCoins;
		private final Integer fLastTopSalesmanTotalPoints;

		/**
		 * Constructs {@link BCcSalesmanCompetitionStatistics}
		 *
		 * @param aPosition Position
		 * @param aAbsolutePosition the absolute position
		 * @param aPoints Number of points
		 * @param aCoins Number of coins
		 * @param aLastTopSalesmanTotalPoints Number of points of the last salesman from the top X
		 */
		public BCcSalesmanCompetitionStatistics(
				Integer aPosition,
				Integer aAbsolutePosition,
				Integer aPoints,
				Integer aCoins,
				Integer aLastTopSalesmanTotalPoints) {
			super();
			position = aPosition;
			absolutePosition = aAbsolutePosition;
			fPoints = aPoints;
			fCoins = aCoins;
			fLastTopSalesmanTotalPoints = aLastTopSalesmanTotalPoints;
		}

		/**
		 * @return the position
		 */
		public Integer getPosition() {
			return position;
		}

		/**
		 * @return the absolute position
		 */
		public Integer getAbsolutePosition() {
			return absolutePosition;
		}

		/**
		 * @return the points
		 */
		public Integer getPoints() {
			return fPoints;
		}

		/**
		 * @return the coins
		 */
		public Integer getCoins() {
			return fCoins;
		}

		/**
		 * Gets the number of points of the last salesman from top X
		 *
		 * @return the number of points of the last salesman from top X
		 */
		public Integer getLastTopSalesmanTotalPoints() {
			return fLastTopSalesmanTotalPoints;
		}

	}

}
