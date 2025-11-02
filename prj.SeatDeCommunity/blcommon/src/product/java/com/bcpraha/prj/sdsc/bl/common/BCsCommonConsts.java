package com.bcpraha.prj.sdsc.bl.common;

import java.util.Locale;
import java.util.TimeZone;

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
	public static final long USER_SESSION_UPDATE_PERIOD_MILLIS = BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 60 * 5;

	public static final boolean IS_APPLICATION_DISABLED_FOR_SALESMAN = false;

	public static final boolean IS_AFTER_SALES_DISABLED_FOR_REGULAR_USERS = false;

	public static final String MAINTENANCE_END_DATE = "2019-07-02 08:00";

	public static final boolean IS_MAILING_LIST_ENABLED = true;

	public static final boolean IS_SALE_REGISTRATION_FORCE_VALIDATION_DATA_ENABLED = true;

	/**
	 * Constructs {@link BCsCommonConsts}
	 */
	private BCsCommonConsts() {
	}

}
