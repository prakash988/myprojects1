package com.bcpraha.prj.hdsm.bl.facade.system;

import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.system.BCiSystemMessageOTO;

/**
 * <p>
 * Title: {@link BCiSystemTOResolver}
 * </p>
 * <p>
 * Description: System TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 25. 1. 2014 18:39:12
 */
public interface BCiSystemTOResolver {

	/**
	 * Resolves system message
	 *
	 * @param aSessionUser Session user
	 * @return system message or <code>null</code>
	 */
	BCiSystemMessageOTO resolveSystemMessage(BCiSessionBenutzer aSessionUser);

}
