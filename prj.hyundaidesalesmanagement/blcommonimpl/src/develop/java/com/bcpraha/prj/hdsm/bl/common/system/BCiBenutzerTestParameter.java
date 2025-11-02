package com.bcpraha.prj.hdsm.bl.common.system;

import java.util.Locale;
import java.util.TimeZone;


/**
 * <p>Title: {@link BCiBenutzerTestParameter}</p>
 * <p>Description: User test parameter</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 6.2.2013 22:59:46
 * @version $Rev: 3880 $
 *
 */
public interface BCiBenutzerTestParameter {

	/**
	 * Gets id benutzer
	 * @return id benutzer
	 */
	Long getIdBenutzer();

	/**
	 * Gets user's login name
	 * @return user's login name
	 */
	String getLoginName();
	
	/**
	 * Gets user's password
	 * @return user's password
	 */
	String getPassword();

	/**
	 * Gets user role
	 * @return user role
	 */
	BCnBenutzerRolle getBenutzerRolle();
	
	/**
	 * Gets mandant
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets user's locale
	 * @return user's locale
	 */
	Locale getLocale();
	
	/**
	 * Gets user's time zone
	 * @return user's time zone
	 */
	TimeZone getTimeZone();
	
	
	
}
