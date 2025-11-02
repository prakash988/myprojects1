package com.bcpraha.prj.sdsc.bl.facade.to.community.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO}
 * </p>
 * <p>
 * Description: Community forum topic article detail statistics report item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2017 15:22
 */
public interface BCiCommunityForumTopicArticleDetailStatisticsReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return article title
	 */
	String getArticleTitle();

	/**
	 * @return article like count
	 */
	Integer getArticleLikeCount();

}
