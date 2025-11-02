package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSalesRatingOverviewItemOTO}
 * </p>
 * <p>
 * Description: Sales rating overview item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 11:13
 */
@PlTO
public interface BCiSalesRatingOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * @return evaluation period
	 */
	String getEvaluationPeriod();

	/**
	 * @return current sale count
	 */
	Integer getCurrentSaleCount();

	/**
	 * @return compared sale count
	 */
	Integer getComparedSaleCount();

}
