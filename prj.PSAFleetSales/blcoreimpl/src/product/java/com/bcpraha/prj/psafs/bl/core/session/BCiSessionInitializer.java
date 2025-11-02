package com.bcpraha.prj.psafs.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSessionInitializer}
 * </p>
 * <p>
 * Description: Session initializer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 11.3.2013 19:43:38
 * @version $Rev: 262 $
 */
public interface BCiSessionInitializer {

	/**
	 * Session login
	 * 
	 * @param aSession Session
	 * @param aLoginName User login name
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aLocale Locale
	 * @param aTimeZone Timezone
	 */
	void login(BCiSession aSession, String aLoginName, BCnUserRole aUserRole, BCnMandant aMandant, Locale aLocale, TimeZone aTimeZone);

	/**
	 * Session logout
	 * 
	 * @param aSession Session
	 */
	void logout(BCiSession aSession);

}
