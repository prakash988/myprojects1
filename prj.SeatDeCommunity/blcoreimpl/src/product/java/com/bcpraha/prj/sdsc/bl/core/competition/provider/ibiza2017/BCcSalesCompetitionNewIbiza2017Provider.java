package com.bcpraha.prj.sdsc.bl.core.competition.provider.ibiza2017;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCcSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionNewIbiza2017Provider}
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
@Component(BCcSalesCompetitionNewIbiza2017Provider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionNewIbiza2017Provider extends BCcSalesCompetitionProvider {

	public static final String BEAN_NAME = "salesCompetitionNewIbiza2017Provider";
	public static final String COMPETITION_CODE = "SNI2017";

	/**
	 * Constructs {@link BCcSalesCompetitionNewIbiza2017Provider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionNewIbiza2017Provider(BCcDataId aSaleEvaluationGroupId) {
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
				BCcSalesCompetitionNewIbiza2017EvaluationGroupPrivateProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionNewIbiza2017EvaluationGroupPrivateProvider.BEAN_NAME);
		registerSalesCompetitionEvaluationGroupProvider(
				BCcSalesCompetitionNewIbiza2017EvaluationGroupBusinessProvider.SALE_EVALUATION_GROUP_CODE,
				BCcSalesCompetitionNewIbiza2017EvaluationGroupBusinessProvider.BEAN_NAME);
	}
}
