package com.bcpraha.prj.sdsc.bl.facade.to.community.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommunityForumTopicStatisticsReportItemOTO}
 * </p>
 * <p>
 * Description: Community forum topic statistics report item OTO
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
 * @date 25. 1. 2017 11:11:19
 */
public interface BCiCommunityForumTopicStatisticsReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return forum topic name
	 */
	String getForumTopicName();

	/**
	 * @return weekly visit count
	 */
	Integer getVisitCount();

	/**
	 * @return total visit count
	 */
	Integer getTotalVisitCount();

	/**
	 * @return article count
	 */
	Integer getArticleCount();

	/**
	 * @return article like count
	 */
	Integer getArticleLikeCount();

}
