package com.bcpraha.prj.hdsm.bl.core.common;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiCommonSecurityResolver}
 * </p>
 * <p>
 * Description: Common security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 7.2.2013 9:48:17
 * @version $Rev:$
 */
public interface BCiCommonSecurityResolver<T extends BCiSecurityAction> extends BCiSecurityResolver<Long, T, BCiSessionBenutzer> {
	
}
