package com.bcpraha.prj.sdsc.bl.core.community.highlight;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnHighlightSecurityAction}
 * </p>
 * <p>
 * Description: Highlight security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 12:21
 */
public enum BCnHighlightSecurityAction implements BCiSecurityAction {

	VIEW_HIGHLIGHT,

	VIEW_HIGHLIGHT_LIST,
	VIEW_HIGHLIGHT_CONFIGURATION,
	CREATE_HIGHLIGHT,
	MODIFY_HIGHLIGHT,
	DELETE_HIGHLIGHT,

}
