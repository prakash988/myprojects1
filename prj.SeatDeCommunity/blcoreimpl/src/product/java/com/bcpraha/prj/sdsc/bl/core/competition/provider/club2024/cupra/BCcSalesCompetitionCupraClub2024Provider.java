package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.cupra;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCcSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.cupra.BCcSalesCompetitionCupraClub2023Provider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraClub2024Provider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionCupraClub2024Provider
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
@Component(BCcSalesCompetitionCupraClub2024Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraClub2024Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraClub2024Provider";
	public static final String COMPETITION_CODE = "CC2024";

	/**
	 * Constructs {@link BCcSalesCompetitionCupraClub2024Provider}
	 *
	 * @param aCompetitionId the identifier of the competition
	 */
	public BCcSalesCompetitionCupraClub2024Provider(BCcDataId aCompetitionId) {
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
		return new String[] { BCcSalesCompetitionCupraClub2023Provider.COMPETITION_CODE };
	}

	@Override
	protected void registerSalesCompetitionEvaluationGroupProviders() {
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionCupraClub2024EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionCupraClub2024EvaluationGroupPrivateProvider.BEAN_NAME);
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionCupraClub2024EvaluationGroupBusinessProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionCupraClub2024EvaluationGroupBusinessProvider.BEAN_NAME);
	}
}
