package com.bcpraha.prj.psafs.bl.common.system;

import java.util.Locale;
import java.util.TimeZone;

/**
 * <p>Title: {@link BCiUserTestParameter}</p>
 * <p>Description: User test parameter</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 6.2.2013 22:59:46
 */
public interface BCiUserTestParameter {

	/**
	 * Gets user's username
	 *
	 * @return user's username
	 */
	String getUsername();

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * @return market code
	 */
	String getMarketCode();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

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
