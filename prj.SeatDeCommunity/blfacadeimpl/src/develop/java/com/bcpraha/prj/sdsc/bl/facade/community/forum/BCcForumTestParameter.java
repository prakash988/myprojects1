package com.bcpraha.prj.sdsc.bl.facade.community.forum;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcForumTestParameter}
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
 * @date 17. 10. 2016 22:10:03
 */
public class BCcForumTestParameter extends BCcCommonTestParameter implements BCiForumTestParameter {

	private final BCcDataId forumId;
	private final Integer expectedForumCount;
	private final Integer expectedFavouriteForumTopicCount;

	private final BCcDataId forumCategoryId;
	private final Integer expectedForumCategoryCount;
	private final Integer expectedForumCategoryTopicCount;
	private final Integer expectedForumCategoryArticleCount;
	private final BCcDataId expectedForumCategoryLastArticleId;

	private final BCcDataId forumTopicId;
	private final Integer expectedForumTopicArticleCount;
	private final Integer expectedForumTopicResponseCount;
	private final Integer expectedForumTopicVisitCount;
	private final BCcDataId expectedForumTopicLastArticleId;

	private final BCcDataId articleId;

	private final String searchPattern;
	private final Integer expectedSearchResultCount;

	private final List<BCnWidgetType> expectedForumWidgetList;

	private final BCiForumExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcForumTestParameter}
	 *  @param aUserTestParameter user test parameter
	 * @param aForumId identifier of the forum
	 * @param aExpectedForumCount the expected number of the forums
	 * @param aExpectedFavouriteForumTopicCount the expected number of the favourite forum topics
	 * @param aForumCategoryId the identifier of the forum category
	 * @param aExpectedForumCategoryCount expected forum category count
	 * @param aExpectedForumCategoryTopicCount the expected number of the topics for the forum category
	 * @param aExpectedForumCategoryArticleCount the expected number of the articles for the forum category
	 * @param aExpectedForumCategoryLastArticleId the expected last article for the forum category
	 * @param aForumTopicId the identifier of the forum topic
	 * @param aExpectedForumTopicArticleCount the expected number of the articles for the forum topic
	 * @param aExpectedForumTopicResponseCount the expected number of the articles/responses for the forum topic
	 * @param aExpectedForumTopicVisitCount the expected number of the visits for the forum topic
	 * @param aExpectedForumTopicLastArticleId the expected last article for the forum topic
	 * @param aArticleId the identifier of the article
	 * @param aSearchPattern search pattern
	 * @param aExpectedSearchResultCount expected search result count
	 * @param aExpectedForumWidgetList expected widget list.
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcForumTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aForumId,
			Integer aExpectedForumCount,
			Integer aExpectedFavouriteForumTopicCount,
			BCcDataId aForumCategoryId,
			Integer aExpectedForumCategoryCount,
			Integer aExpectedForumCategoryTopicCount,
			Integer aExpectedForumCategoryArticleCount,
			BCcDataId aExpectedForumCategoryLastArticleId,
			BCcDataId aForumTopicId,
			Integer aExpectedForumTopicArticleCount,
			Integer aExpectedForumTopicResponseCount,
			Integer aExpectedForumTopicVisitCount,
			BCcDataId aExpectedForumTopicLastArticleId,
			BCcDataId aArticleId,
			String aSearchPattern,
			Integer aExpectedSearchResultCount,
			List<BCnWidgetType> aExpectedForumWidgetList,
			BCiForumExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);

		forumId = aForumId;
		expectedForumCount = aExpectedForumCount;
		expectedFavouriteForumTopicCount = aExpectedFavouriteForumTopicCount;

		forumCategoryId = aForumCategoryId;
		expectedForumCategoryCount = aExpectedForumCategoryCount;
		expectedForumCategoryTopicCount = aExpectedForumCategoryTopicCount;
		expectedForumCategoryArticleCount = aExpectedForumCategoryArticleCount;
		expectedForumCategoryLastArticleId = aExpectedForumCategoryLastArticleId;

		forumTopicId = aForumTopicId;
		expectedForumTopicArticleCount = aExpectedForumTopicArticleCount;
		expectedForumTopicResponseCount = aExpectedForumTopicResponseCount;
		expectedForumTopicVisitCount = aExpectedForumTopicVisitCount;
		expectedForumTopicLastArticleId = aExpectedForumTopicLastArticleId;

		articleId = aArticleId;
		searchPattern = aSearchPattern;
		expectedSearchResultCount = aExpectedSearchResultCount;
		expectedForumWidgetList = aExpectedForumWidgetList;

		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getForumId() {
		return forumId;
	}

	@Override
	public Integer getExpectedForumCount() {
		return expectedForumCount;
	}

	@Override
	public Integer getExpectedFavouriteForumTopicCount() {
		return expectedFavouriteForumTopicCount;
	}

	@Override
	public BCcDataId getForumCategoryId() {
		return forumCategoryId;
	}

	@Override
	public Integer getExpectedForumCategoryCount() {
		return expectedForumCategoryCount;
	}

	@Override
	public Integer getExpectedForumCategoryTopicCount() {
		return expectedForumCategoryTopicCount;
	}

	@Override
	public Integer getExpectedForumCategoryArticleCount() {
		return expectedForumCategoryArticleCount;
	}

	@Override
	public BCcDataId getExpectedForumCategoryLastArticleId() {
		return expectedForumCategoryLastArticleId;
	}

	@Override
	public BCcDataId getForumTopicId() {
		return forumTopicId;
	}

	@Override
	public Integer getExpectedForumTopicArticleCount() {
		return expectedForumTopicArticleCount;
	}

	@Override
	public Integer getExpectedForumTopicResponseCount() {
		return expectedForumTopicResponseCount;
	}

	@Override
	public Integer getExpectedForumTopicVisitCount() {
		return expectedForumTopicVisitCount;
	}

	@Override
	public BCcDataId getExpectedForumTopicLastArticleId() {
		return expectedForumTopicLastArticleId;
	}

	@Override
	public BCcDataId getArticleId() {
		return articleId;
	}

	@Override
	public String getSearchPattern() {
		return searchPattern;
	}

	@Override
	public Integer getExpectedSearchResultCount() {
		return expectedSearchResultCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedForumWidgetList() {
		return expectedForumWidgetList;
	}

	@Override
	public BCiForumExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

}
