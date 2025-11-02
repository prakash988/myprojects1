package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionContextDataOTO;

/**
 * <p>
 * Title: {@link BCiSalesRatingOverviewContextDataOTO}
 * </p>
 * <p>
 * Description: Sales rating context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 14:13
 */
@PlTO
public interface BCiSalesRatingOverviewContextDataOTO extends BCiCompetitionContextDataOTO {

	/**
	 * @return only evaluated sales
	 */
	boolean getOnlyEvaluatedSales();

}
