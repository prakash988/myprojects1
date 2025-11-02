package com.bcpraha.prj.psafs.bl.core.news;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnNewsSecurityAction}
 * </p>
 * <p>
 * Description: News security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 9.2.2013 19:12:18
 * @version $Rev$
 */
public enum BCnNewsSecurityAction implements BCiSecurityAction {

	VIEW_NEWS_OVERVIEW,
	VIEW_NEWS_LIST,
	EXPORT_NEWS_LIST,
	VIEW_NEWS,
	VIEW_NEWS_DOCUMENT,
	VIEW_ALL_NEWS,
	CREATE_NEWS,
	MODIFY_NEWS,
	DELETE_NEWS

}
