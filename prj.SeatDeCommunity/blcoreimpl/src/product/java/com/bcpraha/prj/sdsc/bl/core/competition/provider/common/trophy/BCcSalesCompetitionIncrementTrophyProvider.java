package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcIncrementTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyStepEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionIncrementTrophyProvider}
 * </p>
 * <p>
 * Description: Sales competition increment trophy provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2930 $
 * @date 1.3.2016 10:39:33
 */

@Component(BCcSalesCompetitionIncrementTrophyProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionIncrementTrophyProvider extends BCcSalesCompetitionCarDependentTrophyProvider<BCcIncrementTrophyEO> {

	public static final String BEAN_NAME = "salesCompetitionIncrementTrophyProvider";

	private Integer incrementValue;
	private boolean incrementPoints;
	private boolean incrementCoins;
	private boolean incrementLotteryTickets;

	/**
	 * Constructs {@link BCcSalesCompetitionIncrementTrophyProvider}
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy evaluation group
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionIncrementTrophyProvider(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		super(aTrophySaleEvaluationGroupId, aConfiguration);
	}

	/**
	 * Gets the increment value
	 *
	 * @return the increment value
	 */
	protected final Integer getIncrementValue() {
		return incrementValue;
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

		BCiTrophyFieldItemOTO coinsField = resolveSalesmanTrophyCoinsField(aCompetitionScope);
		if (coinsField != null) {
			aCustomFieldList.add(coinsField);
		}
	}

	@Override
	protected Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> evaluateSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		BCcTrophyStepDefinition trophyStepDefinition = trophyStepList.get(0);

		Integer trophyStepCount = trophyStepDefinition.getCount();

		Integer saleEvaluationCount = resolveSalesmanTrophySaleEvaluationCount(aCompetitionScope);
		if ((saleEvaluationCount == null) || (saleEvaluationCount == 0)) {
			return Collections.emptyMap();
		}

		if (trophyStepCount != null) {
			if (trophyStepCount.compareTo(saleEvaluationCount) > 0) {
				return Collections.emptyMap();
			}
		}

		Integer pointCount;
		Integer coinCount;
		Integer lotteryTicketCount;

		if (incrementPoints) {
			pointCount = saleEvaluationCount * incrementValue;
		}
		else {
			pointCount = null;
		}

		if (incrementCoins) {
			coinCount = saleEvaluationCount * incrementValue;
		}
		else {
			coinCount = null;
		}

		if (incrementLotteryTickets) {
			lotteryTicketCount = saleEvaluationCount * incrementValue;
		}
		else {
			lotteryTicketCount = null;
		}

		if ((pointCount == null) && (coinCount == null) && (lotteryTicketCount == null)) {
			return Collections.emptyMap();
		}

		Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> trophyEvaluationResultMap = new HashMap<>();

		boolean salesmanTrophyStepAvailable = resolveSalesmanTrophyStepAvailable(trophyStepDefinition, aCompetitionScope, true);
		if (salesmanTrophyStepAvailable) {

			BCiSalesCompetitionTrophyEvaluationResult result = new BCcSalesCompetitionTrophyEvaluationResult(pointCount,
					coinCount, null, null, lotteryTicketCount);

			trophyEvaluationResultMap.put(trophyStepDefinition.getTrophyStepId(), result);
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
		BCcIncrementTrophyEO incrementTrophyEO = trophyDAO.getTrophy(BCcIncrementTrophyEO.class, trophyEO.getTrophyId(), LockMode.NONE);

		if (incrementTrophyEO.isIncrementPoints()) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.POINTS);
		}
		if (incrementTrophyEO.isIncrementCoins()) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.COINS);
		}
		if (incrementTrophyEO.isIncrementLotteryTickets()) {
			aTrophyAwardTypeSet.add(BCnTrophyAwardType.LOTTERY_TICKETS);
		}
	}

	@Override
	protected void initializeProvider(BCcIncrementTrophyEO aTrophyEO) {
		incrementValue = aTrophyEO.getIncrementValue();
		incrementPoints = aTrophyEO.isIncrementPoints();
		incrementCoins = aTrophyEO.isIncrementCoins();
		incrementLotteryTickets = aTrophyEO.isIncrementLotteryTickets();

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		if (trophyStepList.size() > 1) {
			throw new BCxFatalException("There are more then one steps for the multiplier trophy!");
		}
	}

	@Override
	protected Class<BCcIncrementTrophyEO> getTrophyClass() {
		return BCcIncrementTrophyEO.class;
	}

}
