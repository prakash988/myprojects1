package com.bcpraha.prj.sdsc.bl.facade.to.community.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommunitySalesmanStatisticsReportDataOTO}
 * </p>
 * <p>
 * Description: Community salesman statistics report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.01.2017 20:51
 */
public interface BCiCommunitySalesmanStatisticsReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return available salesman count
	 */
	Long getAvailableSalesmanCount();

	/**
	 * @return salesman count
	 */
	Long getSalesmanCount();

	/**
	 * @return private salesman count
	 */
	Long getPrivateSalesmanCount();

	/**
	 * @return business salesman count
	 */
	Long getBusinessSalesmanCount();

	/**
	 * @return new salesman count
	 */
	Long getNewSalesmanCount();

	/**
	 * @return member daily login count list
	 */
	List<Long> getMemberDailyLoginCount();

	/**
	 * @return forum topic visit count
	 */
	Long getForumTopicVisitCount();

	/**
	 * @return member article count
	 */
	Integer getMemberArticleCount();

	/**
	 * @return internal user article count
	 */
	Integer getInternalUserArticleCount();
}
