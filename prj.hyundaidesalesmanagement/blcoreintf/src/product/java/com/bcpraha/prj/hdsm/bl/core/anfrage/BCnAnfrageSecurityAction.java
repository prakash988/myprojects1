package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnAnfrageSecurityAction}
 * </p>
 * <p>
 * Description: Anfrage Security Action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 19-05-2023 10:25
 */
public enum BCnAnfrageSecurityAction implements BCiSecurityAction {
	VIEW_ANFRAGE_LIST,
	MODIFY_ANFRAGE,
	DELETE_ANFRAGE
}
