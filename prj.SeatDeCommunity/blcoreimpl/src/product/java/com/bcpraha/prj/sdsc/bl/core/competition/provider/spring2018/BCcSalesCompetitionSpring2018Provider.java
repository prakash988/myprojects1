package com.bcpraha.prj.sdsc.bl.core.competition.provider.spring2018;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCcSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSpring2018Provider}
 * </p>
 * <p>
 * Description: Sales competition "Spring 2018" provider for evaluation group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 13. 4. 2017 16:16:43
 */
@Component(BCcSalesCompetitionSpring2018Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionSpring2018Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionSpring2018Provider";
	public static final String COMPETITION_CODE = "SS2018";

	/**
	 * Constructs {@link BCcSalesCompetitionSpring2018Provider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionSpring2018Provider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	public List<BCnCompetitionFeature> getCompetitionFeatureList() {
		List<BCnCompetitionFeature> competitionFeatureList = super.getCompetitionFeatureList();
		if (competitionFeatureList.isEmpty()) {
			competitionFeatureList = new ArrayList<>();
		}
		competitionFeatureList.add(BCnCompetitionFeature.INTRODUCTION);
		competitionFeatureList.add(BCnCompetitionFeature.LIVE_TICKER);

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
				BCcSalesCompetitionSpring2018EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionSpring2018EvaluationGroupPrivateProvider.BEAN_NAME);
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionSpring2018EvaluationGroupBusinessProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionSpring2018EvaluationGroupBusinessProvider.BEAN_NAME);
	}
}
