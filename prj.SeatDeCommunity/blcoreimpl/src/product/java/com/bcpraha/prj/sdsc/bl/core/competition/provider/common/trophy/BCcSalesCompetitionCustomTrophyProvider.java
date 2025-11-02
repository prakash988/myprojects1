package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.util.Collections;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcCustomTrophyEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>Title: {@link BCcSalesCompetitionCustomTrophyProvider}</p>
 * <p>Description: Sales competition custom trophy provider</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 31.1.2011 12:01:33
 */

public abstract class BCcSalesCompetitionCustomTrophyProvider extends BCcSalesCompetitionTrophyProvider<BCcCustomTrophyEO> {

	/**
	 * Constructs {@link BCcSalesCompetitionCustomTrophyProvider}
	 *
	 * @param aTrophySaleEvaluationGroupId Identifier of trophy evaluation group
	 * @param aConfiguration Trophy sale evaluation configuration
	 */
	public BCcSalesCompetitionCustomTrophyProvider(
			BCcDataId aTrophySaleEvaluationGroupId,
			BCiSalesCompetitionTrophySaleEvaluationConfiguration aConfiguration) {
		super(aTrophySaleEvaluationGroupId, aConfiguration);
	}

	@Override
	public final String resolveNextSalesmanTrophyCondition(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	protected boolean evaluateTrophyValidity(BCcSaleRegistrationEO aSaleRegistrationEO) {
		return false;
	}

	@Override
	protected Map<BCcDataId, BCiSalesCompetitionTrophyEvaluationResult> evaluateSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {
		return Collections.emptyMap();
	}

	@Override
	protected Integer resolveSalesmanTrophySaleEvaluationCount(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	protected Integer resolveRemainingSaleCountForNextSalesmanTrophy(BCiCompetitionScope aCompetitionScope) {
		return null;
	}

	@Override
	protected void initializeProvider(BCcCustomTrophyEO aTrophyEO) {
	}

	@Override
	protected Class<BCcCustomTrophyEO> getTrophyClass() {
		return BCcCustomTrophyEO.class;
	}

}
