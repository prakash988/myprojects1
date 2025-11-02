package com.bcpraha.prj.sdsc.bl.facade.to.community.report;

import java.util.List;

/**
 * <p>
 * Title: {@link BCiCommunityForumTopicArticleStatisticsReportItemOTO}
 * </p>
 * <p>
 * Description: Community forum topic article statistics report item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2017 14:14
 */
public interface BCiCommunityForumTopicArticleStatisticsReportItemOTO extends BCiCommunityForumTopicStatisticsReportItemOTO {

	/**
	 * @return article list
	 */
	List<BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO> getArticleList();

}
