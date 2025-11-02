package com.bcpraha.prj.sdsc.bl.facade.community.highlight;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiHighlightTestParameter}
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
 * @date 3/5/2019 12:31 PM
 */

public interface BCiHighlightTestParameter extends BCiCommonTestParameter {

	/**
	 * @return highlight id.
	 */
	BCcDataId getHighlightId();

	/**
	 * @return expected highlight count.
	 */
	Integer getExpectedHighlightCount();

	/**
	 * @return article title.
	 */
	String getHighlightArticleTitle();

	/**
	 * @return article text.
	 */
	String getHighlightArticleText();

	/**
	 * @return link url.
	 */
	String getHighlightLinkUrl();

	/**
	 * @return article status (active or not).
	 */
	Boolean getHighlightArticleStatus();

	/**
	 * @return article sort order.
	 */
	Integer getHighlightSortOrder();

	/**
	 * @return expected exceptions.
	 */
	BCiHighlightExpectedExceptions getExpectedExceptions();

}
