package com.bcpraha.prj.sdsc.bl.facade.to.community.report;

import java.math.BigDecimal;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO}
 * </p>
 * <p>
 * Description: Community sale registration competition statistics report item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.08.2017 12:49
 */
public interface BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return competition name
	 */
	String getCompetitionName();

	/**
	 * @return sale registration count
	 */
	Long getSaleRegistrationCount();

	/**
	 * @return salesman count
	 */
	Long getSalesmanCount();

	/**
	 * @return available sale registration count
	 */
	Integer getAvailableSaleRegistrationCount();

	/**
	 * @return sale registration percentage
	 */
	BigDecimal getSaleRegistrationPercentage();

	/**
	 * @return car line code count map
	 */
	Map<String, Long> getCarLineCodeCountMap();

	/**
	 * @return customer category code count map
	 */
	Map<String, Long> getCustomerCategoryCodeCountMap();

}
