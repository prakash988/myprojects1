package com.bcpraha.prj.sdsc.bl.core.common;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;


/**
 * <p>Title: {@link BCnDefaultSecurityAction}</p>
 * <p>Description: Default security action</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 9.2.2013 19:12:18
 * @version $Rev: 365 $
 *
 */
public enum BCnDefaultSecurityAction implements BCiSecurityAction {
	
	MANUAL_CHECK,
	PERMIT_ALL
}
