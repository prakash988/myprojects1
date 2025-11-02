package com.bcpraha.prj.sdsc.bl.core.competition.provider.racing2022;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCcSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraRacingExperience2022Provider}
 * </p>
 * <p>
 * Description: sales competition racing experience experience 2022 provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/5/2022 1:39 PM
 */
@Component(BCcSalesCompetitionCupraRacingExperience2022Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraRacingExperience2022Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraRacingExperience2022Provider";
	public static final String COMPETITION_CODE = "SCR2022";

	/**
	 * Constructs {@link BCcSalesCompetitionCupraRacingExperience2022Provider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupraRacingExperience2022Provider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	public List<BCnCompetitionFeature> getCompetitionFeatureList() {
		List<BCnCompetitionFeature> competitionFeatureList = super.getCompetitionFeatureList();
		if (competitionFeatureList.isEmpty()) {
			competitionFeatureList = new ArrayList<>();
		}
		competitionFeatureList.add(BCnCompetitionFeature.INFORMATION);

		return competitionFeatureList;
	}

	@Override
	protected String[] getRankingDependentCompetitionCodes() {
		return null;
	}

	@Override
	protected String[] getSalesRatingComparableCompetitionCodes() {
		return null;
	}

	@Override
	protected void registerSalesCompetitionEvaluationGroupProviders() {
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionCupraRacingExperience2022EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionCupraRacingExperience2022EvaluationGroupPrivateProvider.BEAN_NAME);
	}
}
