package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2022;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCcSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2021.BCcSalesCompetitionClub2021Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionClub2022Provider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2022" provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.08.2022 13:32
 */
@Component(BCcSalesCompetitionClub2022Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionClub2022Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionClub2022Provider";
	public static final String COMPETITION_CODE = "C2022";

	/**
	 * Constructs {@link BCcSalesCompetitionClub2022Provider}
	 *
	 * @param aCompetitionId the identifier of the competition
	 */
	public BCcSalesCompetitionClub2022Provider(BCcDataId aCompetitionId) {
		super(aCompetitionId);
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
		return new String[] { BCcSalesCompetitionClub2021Provider.COMPETITION_CODE };
	}

	@Override
	protected void registerSalesCompetitionEvaluationGroupProviders() {
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionClub2022EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionClub2022EvaluationGroupPrivateProvider.BEAN_NAME);
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionClub2022EvaluationGroupBusinessProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionClub2022EvaluationGroupBusinessProvider.BEAN_NAME);
	}
}
