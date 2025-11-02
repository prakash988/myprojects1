package com.bcpraha.prj.sdsc.bl.facade.community.forum;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiForumTestParameter}
 * </p>
 * <p>
 * Description: Forum test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17.10.2016 22:09:48
 */
public interface BCiForumTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets forum identifier
	 *
	 * @return forum identifier
	 */
	BCcDataId getForumId();

	/**
	 * @return the expected number of forums
	 */
	Integer getExpectedForumCount();

	/**
	 * @return the expected number of favourite forum topics
	 */
	Integer getExpectedFavouriteForumTopicCount();

	/**
	 * Gets forum category identifier
	 *
	 * @return forum category identifier
	 */
	BCcDataId getForumCategoryId();

	/**
	 * @return the expected number of forum categories
	 */
	Integer getExpectedForumCategoryCount();

	/**
	 * @return the expected number of topics for the forum category
	 */
	Integer getExpectedForumCategoryTopicCount();

	/**
	 * @return the expected number of articles for the forum category
	 */
	Integer getExpectedForumCategoryArticleCount();

	/**
	 * @return the expected last article for the forum category
	 */
	BCcDataId getExpectedForumCategoryLastArticleId();

	/**
	 * Gets forum topic identifier
	 *
	 * @return forum topic identifier
	 */
	BCcDataId getForumTopicId();

	/**
	 * @return the expected number of articles for the forum topic
	 */
	Integer getExpectedForumTopicArticleCount();

	/**
	 * @return the expected number of articles/responses for the forum topic
	 */
	Integer getExpectedForumTopicResponseCount();

	/**
	 * @return the expected number of visits for the forum topic
	 */
	Integer getExpectedForumTopicVisitCount();

	/**
	 * @return the expected last article for the forum topic
	 */
	BCcDataId getExpectedForumTopicLastArticleId();

	/**
	 * @return the identifier of the article
	 */
	BCcDataId getArticleId();

	// Search parameters

	/**
	 * @return search pattern
	 */
	String getSearchPattern();

	/**
	 * @return expected search result count
	 */
	Integer getExpectedSearchResultCount();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedForumWidgetList();

	/**
	 * @return expected exceptions
	 */
	BCiForumExpectedExceptions getExpectedExceptions();

}
