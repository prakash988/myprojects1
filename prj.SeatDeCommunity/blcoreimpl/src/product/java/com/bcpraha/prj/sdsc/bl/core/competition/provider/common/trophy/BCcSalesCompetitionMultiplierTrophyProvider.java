package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCcgdTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcMultiplierTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionMultiplierTrophyProvider}
 * </p>
 * <p>
 * Description: Sales competition multiplier trophy provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2930 $
 * @date 31.1.2011 12:01:33
 */

@Component(BCcSalesCompetitionMultiplierTrophyProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionMultiplierTrophyProvider extends
		BCcSalesCompetitionTrophyProvider<BCcMultiplierTrophyEO> {

	public static final String BEAN_NAME = "salesCompetitionMultiplierTrophyProvider";

	private BigDecimal multiplier;
	private boolean multiplyPoints;
	private boolean multiplyCoins;
	private boolean multiplyLotteryTickets;

	/**
	 * Constructs {@link BCcSalesCompetitionMultiplierTrophyProvider}
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy evaluation group
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionMultiplierTrophyProvider(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		super(aTrophySaleEvaluationGroupId, aConfiguration);
	}

	/**
	 * Gets multiplier
	 *
	 * @return multiplier
	 */
	protected final BigDecimal getMultiplier() {
		return multiplier;
	}

	@Override
	public String resolveNextSalesmanTrophyCondition(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	protected boolean evaluateTrophyValidity(BCcSaleRegistrationEO aSaleRegistrationEO) {

		boolean saleRegistrationValid = resolveIsSaleRegistrationValid(aSaleRegistrationEO);
		return saleRegistrationValid;
	}

	@Override
	protected void appendSalesmanTrophyStatusCustomFields(
			BCiCompetitionScope aCompetitionScope,
			List<BCiTrophyFieldItemOTO> aCustomFieldList) {

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		BCcTrophyStepDefinition trophyStepDefinition = trophyStepList.get(0);

		Integer trophyStepCount = trophyStepDefinition.getCount();
		if (trophyStepCount == null) {
			return;
		}

		Integer count = resolveSalesmanTrophySaleEvaluationCount(aCompetitionScope);
		Integer appliedSalesEvaluationCount;
		if (count == null || trophyStepCount.compareTo(count) > 0) {
			appliedSalesEvaluationCount = 0;
		}
		else {
			appliedSalesEvaluationCount = BCsCommonUtils.subtractIntegers(count, trophyStepCount);
		}

		aCustomFieldList.add(BCsCompetitionProviderUtils.fillTrophyFieldItemOTO(
				new BCcgdTrophyFieldItemOTO(),
				"Davon Fahrzeuge mit doppelter Punktzahl",
				appliedSalesEvaluationCount + " Fahrzeuge"));

	}

	@Override
	protected BCiTrophyFieldItemOTO resolveTrophyAwardField(
			BCiCompetitionScope aCompetitionScope,
			Boolean aFirstField,
			BCcTrophyStepDefinition aTrophyStepDefinition,
			BCnTrophyAwardType aTrophyAwardType) {
		return null;
	}

	@Override
	protected Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> evaluateSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		BCcTrophyStepDefinition trophyStepDefinition = trophyStepList.get(0);

		Integer trophyStepCount = trophyStepDefinition.getCount();
		if (trophyStepCount != null) {
			Integer locCount = resolveSalesmanTrophySaleEvaluationCount(aCompetitionScope);
			if (locCount == null || trophyStepCount.compareTo(locCount) > 0) {
				return Collections.emptyMap();
			}
		}

		Integer pointCount;
		Integer coinCount;
		Integer lotteryTicketCount;

		if (multiplyPoints) {
			pointCount = resolveSalesmanTrophySaleEvaluationPointCount(aCompetitionScope, trophyStepCount);
		}
		else {
			pointCount = null;
		}

		if (multiplyCoins) {
			coinCount = resolveSalesmanTrophySaleEvaluationCoinCount(aCompetitionScope, trophyStepCount);
		}
		else {
			coinCount = null;
		}

		if (multiplyLotteryTickets) {
			lotteryTicketCount = resolveSalesmanTrophySaleEvaluationLotteryTicketCount(aCompetitionScope);
		}
		else {
			lotteryTicketCount = null;
		}

		if ((pointCount == null) && (coinCount == null) && (lotteryTicketCount == null)) {
			return Collections.emptyMap();
		}

		BigDecimal totalPoints = pointCount == null ? null : multiplier.multiply(new BigDecimal(pointCount));
		BigDecimal totalCoins = coinCount == null ? null : multiplier.multiply(new BigDecimal(coinCount));
		BigDecimal totalLotteryTickets = lotteryTicketCount == null ? null : multiplier.multiply(new BigDecimal(lotteryTicketCount));

		Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> trophyEvaluationResultMap = new HashMap<>();

		boolean salesmanTrophyStepAvailable = resolveSalesmanTrophyStepAvailable(trophyStepDefinition, aCompetitionScope, true);
		if (salesmanTrophyStepAvailable) {

			BCiSalesCompetitionTrophyEvaluationResult locResult = new BCcSalesCompetitionTrophyEvaluationResult(
					totalPoints == null ? null : totalPoints.intValue(),
					totalCoins == null ? null : totalCoins.intValue(),
					null,
					null,
					totalLotteryTickets == null ? null : totalLotteryTickets.intValue());

			trophyEvaluationResultMap.put(trophyStepDefinition.getTrophyStepId(), locResult);
		}

		return trophyEvaluationResultMap;
	}

	@Override
	protected Integer resolveRemainingSaleCountForNextSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	protected void updateTrophyAwardType(Set<BCnTrophyAwardType> aTrophyAwardTypeSet, BCcTrophyStepEO aTrophyStepEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiTrophyDAO trophyDAO = daoManager.getTrophyDAO();

		BCcTrophyEO trophyEO = aTrophyStepEO.getTrophy();
		BCcMultiplierTrophyEO multiplierTrophyEO = trophyDAO.getTrophy(BCcMultiplierTrophyEO.class, trophyEO.getTrophyId(), LockMode.NONE);

		if (multiplierTrophyEO.isMultiplyPoints()) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.POINTS);
		}
		if (multiplierTrophyEO.isMultiplyCoins()) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.COINS);
		}
		if (multiplierTrophyEO.isMultiplyLotteryTickets()) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.LOTTERY_TICKETS);
		}
	}

	@Override
	protected void initializeProvider(BCcMultiplierTrophyEO aTrophyEO) {
		multiplier = aTrophyEO.getMultiplier();
		multiplyPoints = aTrophyEO.isMultiplyPoints();
		multiplyCoins = aTrophyEO.isMultiplyCoins();
		multiplyLotteryTickets = aTrophyEO.isMultiplyLotteryTickets();

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		if (trophyStepList.size() > 1) {
			throw new BCxFatalException("There are more then one steps for the multiplier trophy!");
		}
	}

	@Override
	protected Class<BCcMultiplierTrophyEO> getTrophyClass() {
		return BCcMultiplierTrophyEO.class;
	}

}
