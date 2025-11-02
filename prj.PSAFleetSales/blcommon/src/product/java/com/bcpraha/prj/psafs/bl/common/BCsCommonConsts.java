package com.bcpraha.prj.psafs.bl.common;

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

	/**
	 * Normalized dealer number length
	 */
	public static final int DEALER_NUMBER_LENGTH = 6;

	/**
	 * Start date of the customer contract usage type validation
	 */
	public static final long CUSTOMER_CONTRACT_USAGE_TYPE_VALIDATION_SINCE_MILLIS = BCsCommonUtils.parseShortDate(
			"01.01.2019",
			DEFAULT_TIME_ZONE,
			DEFAULT_LOCALE).getTime();

	/**
	 * Start date of the car bonus application bank product validation
	 */
	public static final long CAR_BONUS_APPLICATION_BANK_PRODUCT_VALIDATION_SINCE_MILLIS = BCsCommonUtils.parseShortDate(
			"01.04.2019",
			DEFAULT_TIME_ZONE,
			DEFAULT_LOCALE).getTime();

	/**
	 * Number of days between the car registration and possible deactivation of the bank product
	 */
	public static final long BANK_PRODUCT_DEACTIVATION_REGISTRATION_DATE_DIFFERENCE_IN_DAYS = 5L;

	/**
	 * Indicates whether the Business Managers are only limited to their sales areas
	 */
	public static final boolean NOT_LIMITED_ACCESS_FOR_PEUGEOT_B2B_SMALL_FLEET_USERS = true;

	/**
	 * Indicates whether the dealer users have access to the system
	 */
	public static final boolean IS_DEALER_ACCESS_SUPPORTED = true;

	/**
	 * Indicates whether the dealer users have only read only access to the system
	 */
	public static final boolean IS_DEALER_READONLY_ACCESS = true;

	/**
	 * Constructs {@link BCsCommonConsts}
	 */
	private BCsCommonConsts() {
	}

}
