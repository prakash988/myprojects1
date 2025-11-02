package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcCarTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>Title: {@link BCcSalesCompetitionCarTrophyProvider}</p>
 * <p>Description: Sales competition car trophy provider</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 31.1.2011 12:01:33
 */

@Component(BCcSalesCompetitionCarTrophyProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCarTrophyProvider extends BCcSalesCompetitionCarDependentTrophyProvider<BCcCarTrophyEO> {

	public static final String BEAN_NAME = "salesCompetitionCarTrophyProvider";

	/**
	 * Constructs {@link BCcSalesCompetitionCarTrophyProvider}
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy evaluation group
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionCarTrophyProvider(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		super(aTrophySaleEvaluationGroupId, aConfiguration);
	}

	@Override
	public String resolveNextSalesmanTrophyCondition(BCiCompetitionScope aCompetitionScope) {
		Integer difference = resolveRemainingSaleCountForNextSalesmanTrophy(aCompetitionScope);
		if (difference == null) {
			return null;
		}
		else if (difference == 1) {
			return "1 AUTO";
		}
		else {
			return difference + " AUTOS";
		}
	}

	@Override
	protected boolean evaluateTrophyValidity(BCcSaleRegistrationEO aSaleRegistrationEO) {

		boolean saleRegistrationValid = resolveIsSaleRegistrationValid(aSaleRegistrationEO);
		return saleRegistrationValid;
	}

	@Override
	protected Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> evaluateSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {
		Integer count = resolveSalesmanTrophySaleEvaluationCount(aCompetitionScope);
		if (count == null) {
			return Collections.emptyMap();
		}

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();

		Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> trophyEvaluationResultMap = new HashMap<>();

		boolean lastWonTrophyStepFound = false;
		for (int i = trophyStepList.size() - 1; i >= 0; i--) {
			BCcTrophyStepDefinition trophyStepDefinition = trophyStepList.get(i);

			Integer trophyStepCount = trophyStepDefinition.getCount();
			if (trophyStepCount != null) {
				if (trophyStepCount.compareTo(count) <= 0) {
					boolean salesmanTrophyStepAvailable = resolveSalesmanTrophyStepAvailable(trophyStepDefinition, aCompetitionScope, true);
					if (salesmanTrophyStepAvailable) {

						boolean lastWonTrophyStep;
						if (!lastWonTrophyStepFound) {
							lastWonTrophyStep = true;
							lastWonTrophyStepFound = true;
						}
						else {
							lastWonTrophyStep = false;
						}

						BigDecimal bonus = resolveSalesmanTrophyStepBonus(trophyStepDefinition, lastWonTrophyStep, count);
						Boolean presentAwarded = resolveSalesmanTrophyStepPresentAwarded(trophyStepDefinition);
						Integer lotteryTickets = resolveSalesmanTrophyStepLotteryTickets(trophyStepDefinition, aCompetitionScope);

						BCiSalesCompetitionTrophyEvaluationResult locResult = new BCcSalesCompetitionTrophyEvaluationResult(
								trophyStepDefinition.getPoints(),
								trophyStepDefinition.getCoins(),
								bonus,
								presentAwarded,
								lotteryTickets);

						trophyEvaluationResultMap.put(trophyStepDefinition.getTrophyStepId(), locResult);
					}
				}
			}
		}

		return trophyEvaluationResultMap;
	}

	@Override
	protected Integer resolveRemainingSaleCountForNextSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {
		Integer count = resolveSalesmanTrophySaleEvaluationCount(aCompetitionScope);
		if (count == null) {
			count = 0;
		}

		List<BCcTrophyStepDefinition> trophyStepList = getTrophyStepList();
		for (BCcTrophyStepDefinition trophyStepDefinition : trophyStepList) {
			Integer trophyStepCount = trophyStepDefinition.getCount();
			if (count.compareTo(trophyStepCount) < 0) {
				int locDifference = trophyStepCount - count;
				return locDifference;
			}
		}

		return null;
	}

	@Override
	protected void initializeProvider(BCcCarTrophyEO aTrophyEO) {

	}

	@Override
	protected Class<BCcCarTrophyEO> getTrophyClass() {
		return BCcCarTrophyEO.class;
	}

}
