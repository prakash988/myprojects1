package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.seat;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCcSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2022.BCcSalesCompetitionClub2022Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSeatClub2023Provider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionSeatClub2023Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 18.01.2023 16:02
 */
@Component(BCcSalesCompetitionSeatClub2023Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionSeatClub2023Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionSeatClub2023Provider";
	public static final String COMPETITION_CODE = "CS2023";

	/**
	 * Constructs {@link BCcSalesCompetitionSeatClub2023Provider}
	 *
	 * @param aCompetitionId the identifier of the competition
	 */
	public BCcSalesCompetitionSeatClub2023Provider(BCcDataId aCompetitionId) {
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
		return new String[] { BCcSalesCompetitionClub2022Provider.COMPETITION_CODE };
	}

	@Override
	protected void registerSalesCompetitionEvaluationGroupProviders() {
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionSeatClub2023EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionSeatClub2023EvaluationGroupPrivateProvider.BEAN_NAME);
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionSeatClub2023EvaluationGroupBusinessProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionSeatClub2023EvaluationGroupBusinessProvider.BEAN_NAME);
	}
}
