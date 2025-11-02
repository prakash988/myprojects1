package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.cupra;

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
 * Title: {@link BCcSalesCompetitionCupraClub2023Provider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionCupraClub2023Provider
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
@Component(BCcSalesCompetitionCupraClub2023Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraClub2023Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraClub2023Provider";
	public static final String COMPETITION_CODE = "CC2023";

	/**
	 * Constructs {@link BCcSalesCompetitionCupraClub2023Provider}
	 *
	 * @param aCompetitionId the identifier of the competition
	 */
	public BCcSalesCompetitionCupraClub2023Provider(BCcDataId aCompetitionId) {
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
				BCcSalesCompetitionCupraClub2023EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionCupraClub2023EvaluationGroupPrivateProvider.BEAN_NAME);
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionCupraClub2023EvaluationGroupBusinessProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionCupraClub2023EvaluationGroupBusinessProvider.BEAN_NAME);
	}
}
