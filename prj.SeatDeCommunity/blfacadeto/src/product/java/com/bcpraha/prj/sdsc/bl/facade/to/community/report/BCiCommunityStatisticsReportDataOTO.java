package com.bcpraha.prj.sdsc.bl.facade.to.community.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommunityStatisticsReportDataOTO}
 * </p>
 * <p>
 * Description: Community statistics report data OTO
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
 * @date 25. 1. 2017 11:09:44
 */
public interface BCiCommunityStatisticsReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return start date
	 */
	Date getStartDate();

	/**
	 * @return end date
	 */
	Date getEndDate();

	/**
	 * @return forum topic report item list
	 */
	List<BCiCommunityForumTopicStatisticsReportItemOTO> getForumTopicReportItemList();

	/**
	 * @return forum topic article list
	 */
	List<BCiCommunityForumTopicArticleStatisticsReportItemOTO> getForumTopicArticleItemList();

	/**
	 * @return salesman statistics report data
	 */
	BCiCommunitySalesmanStatisticsReportDataOTO getSalesmanStatisticsReportData();

	/**
	 * @return sale registration competition report item list
	 */
	List<BCiCommunitySaleRegistrationCompetitionStatisticsReportItemOTO> getSaleRegistrationCompetitionReportItemList();

}
