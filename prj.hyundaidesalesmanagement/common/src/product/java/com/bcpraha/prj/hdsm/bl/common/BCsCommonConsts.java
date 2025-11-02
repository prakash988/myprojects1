package com.bcpraha.prj.hdsm.bl.common;

import java.util.Locale;
import java.util.TimeZone;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;

/**
 * <p>
 * Title: {@link BCsCommonConsts}
 * </p>
 * <p>
 * Description: Common constants
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 3.2.2013 16:05:26
 */
public final class BCsCommonConsts {

	public static final boolean LW_PLANNER_ENABLED = true;

	/**
	 * Defines default locale for the application
	 */
	public static final Locale DEFAULT_LOCALE = Locale.GERMANY;

	/**
	 * Defines default time zone for the application
	 */
	public static final TimeZone DEFAULT_TIME_ZONE = TimeZone.getTimeZone("CET");

	/**
	 * Defines the update period for monitoring user activities
	 */
	public static final long BENUTZER_SESSION_UPDATE_PERIOD_MILLIS = BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 60 * 5;

	/**
	 * Defines start of the year
	 */
	public static final String FIRST_DAY_OF_YEAR = "1.1.";

	/**
	 * Defines end of the year
	 */
	public static final String LAST_DAY_OF_YEAR = "31.12.";

	/**
	 * Defines date format in which is data stored in V_EXT_IMP_BESTELLUNG
	 */
	public static final String SHORT_DATE_FORMAT_FOR_IMP_BESTELLUNG = "yyyy-MM-dd";


	///////////////////////////////////////////////////////////////////////
	// Following constants needed by BCcAbstractSessionScheduledJob
	/**
	 * Logger name for SQL information.
	 */
	public static final String SQLTIMING_LOGGER_SUFFIX = ".sqltiming";

	/**
	 * Prefix of each MDC property.
	 */
	public static final String PROPERTY_PREFIX = "bc.prop.";

	/*
	 * SYSTEM properties
	 */

	/**
	 * IP address is stored in MDC under this key.
	 */
	public static final String PROPERTY_SERVER_IP_ADDRESS = "system.serverIpAddress";

	/**
	 * Browser (web client) used by a current user.
	 */
	public static final String PROPERTY_WEB_CLIENT = "system.webClient";

	/**
	 * HTTP session id open for a current user.
	 */
	public static final String PROPERTY_HTTP_SESSION_ID = "system.httpSessionId";

	/**
	 * User properties for LOGGING_EVENT table
	 */
	public static final String PROPERTY_ID_USER = "system.idUser";
	public static final String PROPERTY_ID_USER_ROLE = "system.idUserRole";

	///////////////////////////////////////////////////////////////////////

	/**
	 * Constructs {@link BCsCommonConsts}
	 */
	private BCsCommonConsts() {
	}

}
