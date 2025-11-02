package com.bcpraha.prj.sdsc.bl.facade.to.community.search;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiSearchResultContextDataOTO}
 * </p>
 * <p>
 * Description: Search result context data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.12.2018 12:31
 */
@PlTO
public interface BCiSearchResultContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return search query
	 */
	String getSearchQuery();

}
