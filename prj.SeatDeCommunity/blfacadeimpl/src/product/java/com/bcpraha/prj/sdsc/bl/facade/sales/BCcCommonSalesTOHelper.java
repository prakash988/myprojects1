package com.bcpraha.prj.sdsc.bl.facade.sales;

import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCigdSalesRatingOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;

/**
 * <p>
 * Title: {@link BCcCommonSalesTOHelper}
 * </p>
 * <p>
 * Description: Common sales TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.01.2019 11:48
 */

public abstract class BCcCommonSalesTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSalesRatingOverviewContextDataOTO}
	 *
	 * @param aSalesRatingOverviewContextDataOTO TO to fill
	 * @param aCompetitionEO competition
	 * @param aOnlyEvaluatedSales only evaluated sales
	 * @return filled TO
	 */
	public BCigdSalesRatingOverviewContextDataOTO fillSalesRatingOverviewContextDataOTO(
			BCigdSalesRatingOverviewContextDataOTO aSalesRatingOverviewContextDataOTO,
			BCcCompetitionEO aCompetitionEO,
			boolean aOnlyEvaluatedSales) {

		aSalesRatingOverviewContextDataOTO.setCompetitionId(aCompetitionEO.getCompetitionId());
		aSalesRatingOverviewContextDataOTO.setCompetitionCode(aCompetitionEO.getCompetitionCode());
		aSalesRatingOverviewContextDataOTO.setCompetitionName(aCompetitionEO.getCompetitionName());
		aSalesRatingOverviewContextDataOTO.setOnlyEvaluatedSales(aOnlyEvaluatedSales);

		return aSalesRatingOverviewContextDataOTO;
	}

}
