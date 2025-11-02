package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2018;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCcSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionClub2018Provider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2018" provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 21. 12. 2016 13:54:11
 */
@Component(BCcSalesCompetitionClub2018Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionClub2018Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionClub2018Provider";
	public static final String COMPETITION_CODE = "C2018";

	/**
	 * Constructs {@link BCcSalesCompetitionClub2018Provider}
	 *
	 * @param aCompetitionId the identifier of the competition
	 */
	public BCcSalesCompetitionClub2018Provider(BCcDataId aCompetitionId) {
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
		return null;
	}

	@Override
	protected void registerSalesCompetitionEvaluationGroupProviders() {
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionClub2018EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionClub2018EvaluationGroupPrivateProvider.BEAN_NAME);
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionClub2018EvaluationGroupBusinessProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionClub2018EvaluationGroupBusinessProvider.BEAN_NAME);
	}

}
