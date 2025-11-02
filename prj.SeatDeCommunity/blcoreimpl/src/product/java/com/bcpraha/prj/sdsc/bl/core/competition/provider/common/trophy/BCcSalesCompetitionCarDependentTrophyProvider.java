package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyAwardType;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCcgdTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.trophy.BCiTrophyFieldItemOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCsCompetitionProviderUtils;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCarDependentTrophyProvider}
 * </p>
 * <p>
 * Description: Sales competition car dependent trophy provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2019 13:39
 */
public abstract class BCcSalesCompetitionCarDependentTrophyProvider<TrophyEO extends BCcTrophyEO>
		extends BCcSalesCompetitionTrophyProvider<TrophyEO> {

	/**
	 * Constructs {@link BCcSalesCompetitionTrophyProvider}
	 *
	 * @param aTrophySaleEvaluationGroupId Trophy sale evaluation group
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionCarDependentTrophyProvider(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		super(aTrophySaleEvaluationGroupId, aConfiguration);
	}

	@Override
	protected BCiTrophyFieldItemOTO resolveTrophyAwardField(
			BCiCompetitionScope aCompetitionScope,
			Boolean aFirstField,
			BCcTrophyStepDefinition aTrophyStepDefinition,
			BCnTrophyAwardType aTrophyAwardType) {

		String label = null;
		if (Boolean.TRUE.equals(aFirstField)) {
			Integer saleEvaluationCount = resolveSalesmanTrophySaleEvaluationCount(aCompetitionScope);
			label = BCsCommonUtils.coalesce(saleEvaluationCount, 0) + " Fahrzeuge gewertet";
		}

		String value = null;
		if (aTrophyStepDefinition != null) {
			switch (aTrophyAwardType) {
			case POINTS:
				value = aTrophyStepDefinition.getPointAwardDescription();
				break;
			case COINS:
				value = aTrophyStepDefinition.getCoinAwardDescription();
				break;
			case BONUS:
				value = aTrophyStepDefinition.getBonusAwardDescription();
				break;
			default:
				throw new IllegalStateException("Unsupported award type!");
			}
		}

		return BCsCompetitionProviderUtils.fillTrophyFieldItemOTO(new BCcgdTrophyFieldItemOTO(), label, value);
	}
}
