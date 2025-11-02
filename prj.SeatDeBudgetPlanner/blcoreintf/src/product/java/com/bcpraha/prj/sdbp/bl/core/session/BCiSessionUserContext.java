package com.bcpraha.prj.sdbp.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSessionUserContext}
 * </p>
 * <p>
 * Description: Core com.bcpraha.prj.sdbp.bl.facade.session user context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 671 $
 */

public interface BCiSessionUserContext {

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * Gets identifier of the mandant
	 *
	 * @return identifier of the mandant
	 */
	BCcDataId getMandantId();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets locale for the user context
	 *
	 * @return locale for the user context
	 */
	Locale getLocale();

	/**
	 * Gets formatting locale for the user context
	 *
	 * @return formatting locale for the user context
	 */
	Locale getFormattingLocale();

	/**
	 * Gets time zone for the user context
	 *
	 * @return time zone for the user context
	 */
	TimeZone getTimeZone();

	/**
	 * Gets security manager
	 *
	 * @return security manager
	 */
	BCiSecurityManager getSecurityManager();

}
