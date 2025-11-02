package com.bcpraha.prj.hdsm.bl.core.system;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnNachrichtSecurityAction}
 * </p>
 * <p>
 * Description: BCnNachrichtSecurityAction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 12:31 PM
 */
public enum BCnNachrichtSecurityAction implements BCiSecurityAction {
	VIEW_NACHRICHT,
	MODIFY_NACHRICHT
}
