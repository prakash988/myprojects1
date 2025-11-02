package com.bcpraha.prj.sdsc.bl.facade.to.community.search;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiSearchQueryContextDataOTO}
 * </p>
 * <p>
 * Description: Search query context data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.12.2018 12:29
 */
@PlTO
public interface BCiSearchQueryContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return search forum articles
	 */
	Boolean getSearchForumArticles();

	/**
	 * @return search galleries
	 */
	Boolean getSearchGalleries();

	/**
	 * @return search members
	 */
	Boolean getSearchMembers();

	/**
	 * @return search query
	 */
	String getSearchQuery();
}
