package com.bcpraha.prj.sdsc.bl.facade.community.highlight;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcHighlightTestParameter}
 * </p>
 * <p>
 * Description: Highlight test parameter.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/5/2019 12:33 PM
 */
public class BCcHighlightTestParameter extends BCcCommonTestParameter implements BCiHighlightTestParameter {

	private final BCcDataId highlightId;
	private final Integer expectedHighlightCount;
	private final BCiHighlightExpectedExceptions highlightExpectedExceptions;
	private final String highlightCreationArticleTitle;
	private final String highlightCreationArticleText;
	private final String highlightCreationLinkUrl;
	private final Boolean highlightCreationArticleStatus;
	private final Integer highlightCreationArticleSortOrder;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aHighlightIdForDeletion highlight id
	 * @param aExpectedHighlightCount expected item count for the method highlight browse view
	 * @param aHighlightCreationArticleTitle article title for highlight creation
	 * @param aHighlightCreationArticleText article text for highlight creation
	 * @param aHighlightCreationLinkUrl article link url for highlight creation
	 * @param aHighlightCreationArticleStatus article status for highlight creation
	 * @param aHighlightCreationArticleSortOrder article sort for highlight order creation
	 * @param aHighlightExpectedExceptions expected exception for highlight test case
	 */
	public BCcHighlightTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aHighlightIdForDeletion,
			Integer aExpectedHighlightCount,
			String aHighlightCreationArticleTitle,
			String aHighlightCreationArticleText,
			String aHighlightCreationLinkUrl,
			Boolean aHighlightCreationArticleStatus,
			Integer aHighlightCreationArticleSortOrder,
			BCiHighlightExpectedExceptions aHighlightExpectedExceptions) {
		super(aUserTestParameter);
		highlightId = aHighlightIdForDeletion;
		expectedHighlightCount = aExpectedHighlightCount;
		highlightExpectedExceptions = aHighlightExpectedExceptions;
		highlightCreationArticleTitle = aHighlightCreationArticleTitle;
		highlightCreationArticleText = aHighlightCreationArticleText;
		highlightCreationLinkUrl = aHighlightCreationLinkUrl;
		highlightCreationArticleStatus = aHighlightCreationArticleStatus;
		highlightCreationArticleSortOrder = aHighlightCreationArticleSortOrder;
	}

	@Override
	public BCiHighlightExpectedExceptions getExpectedExceptions() {
		return highlightExpectedExceptions;
	}

	@Override
	public BCcDataId getHighlightId() {
		return highlightId;
	}

	@Override
	public Integer getExpectedHighlightCount() {
		return expectedHighlightCount;
	}

	@Override
	public String getHighlightArticleTitle() {
		return highlightCreationArticleTitle;
	}

	@Override
	public String getHighlightArticleText() {
		return highlightCreationArticleText;
	}

	@Override
	public String getHighlightLinkUrl() {
		return highlightCreationLinkUrl;
	}

	@Override
	public Boolean getHighlightArticleStatus() {
		return highlightCreationArticleStatus;
	}

	@Override
	public Integer getHighlightSortOrder() {
		return highlightCreationArticleSortOrder;
	}
}
