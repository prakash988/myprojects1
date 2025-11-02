package com.bcpraha.prj.sdsc.bl.common.system;

import java.util.Locale;
import java.util.TimeZone;

/**
 * <p>
 * Title: {@link BCiUserTestParameter}
 * </p>
 * <p>
 * Description: User test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 21 $
 * @date 6.2.2013 22:59:46
 */
public interface BCiUserTestParameter {

	/**
	 * @return the identification of the SSO session
	 */
	String getSsoSessionId();

	/**
	 * Gets user's login name
	 *
	 * @return user's login name
	 */
	String getLoginName();

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * Gets department
	 *
	 * @return department
	 */
	BCnDepartment getDepartment();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets application module
	 *
	 * @return application module
	 */
	BCnApplicationModule getModule();

	/**
	 * Gets user's locale
	 *
	 * @return user's locale
	 */
	Locale getLocale();

	/**
	 * Gets user's time zone
	 *
	 * @return user's time zone
	 */
	TimeZone getTimeZone();

}
