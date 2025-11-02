package com.bcpraha.prj.sdsc.bl.core.competition.provider.arona2017;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCcSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionIbizaAndArona2017Provider}
 * </p>
 * <p>
 * Description: Sales competition "New Ibiza 2017" provider for evaluation group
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
@Component(BCcSalesCompetitionIbizaAndArona2017Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionIbizaAndArona2017Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionIbizaAndArona2017Provider";
	public static final String COMPETITION_CODE = "SIA2017";

	/**
	 * Constructs {@link BCcSalesCompetitionIbizaAndArona2017Provider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionIbizaAndArona2017Provider(BCcDataId aSaleEvaluationGroupId) {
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
				BCcSalesCompetitionIbizaAndArona2017EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionIbizaAndArona2017EvaluationGroupPrivateProvider.BEAN_NAME);
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionIbizaAndArona2017EvaluationGroupBusinessProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionIbizaAndArona2017EvaluationGroupBusinessProvider.BEAN_NAME);
	}
}
