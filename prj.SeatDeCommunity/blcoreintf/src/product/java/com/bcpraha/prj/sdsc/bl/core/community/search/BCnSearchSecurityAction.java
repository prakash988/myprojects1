package com.bcpraha.prj.sdsc.bl.core.community.search;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnSearchSecurityAction}
 * </p>
 * <p>
 * Description: Search security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 13:42
 */
public enum BCnSearchSecurityAction implements BCiSecurityAction {
	VIEW_SEARCH_RESULT,
	VIEW_SEARCH_HISTORY
}
