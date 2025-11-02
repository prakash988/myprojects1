package com.bcpraha.prj.sdbp.bl.common;

import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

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
	 * Defines the default formatting locale for the application
	 */
	public static final Locale DEFAULT_FORMATTING_LOCALE = Locale.GERMANY;

	/**
	 * Defines default time zone for the application
	 */
	public static final TimeZone DEFAULT_TIME_ZONE = TimeZone.getTimeZone("CET");

	/**
	 * Defines the update period for monitoring user activities
	 */
	public static final long USER_SESSION_UPDATE_PERIOD_MILLIS =
			BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 60 * 5;

	/**
	 * The string used as a key in model view and client session to signal the frontend that a refresh is needed
	 */
	public static final String IS_REFRESH_NEEDED_PARAM_NAME = "isRefreshNeeded";

	/**
	 * The string used as a key in model view and client session to signal when the refresh token expires
	 */
	public static final String REFRESH_TOKEN_EXPIRES_AT_PARAM_NAME = "refreshTokenExpiresAt";

	/**
	 * The number of years in the PR planning
	 */
	public static final int PLANNING_ROUND_YEAR_RANGE = 5;

	/**
	 * Minimal planning year used in the BP 2.0
	 */
	public static final Integer MIN_PLANNING_YEAR = 2020;

	/**
	 * Correction planning parameter car model space char XXXXXX/XXX
	 */
	public static final String CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_CHAR = "*";

	/**
	 * Correction planning parameter car model space database char XXXXXX/XXX
	 */
	public static final String CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_DATABASE_CHAR = "_";

	/**
	 * Correction planning parameter car model delimiter XXXXXX/XXX
	 */
	public static final String CORRECTION_PLANNING_PARAMETER_CAR_MODEL_DELIMITER = "/";

	/**
	 * Correction planning parameter car model code length XXXXXX/XXX
	 */
	public static final Integer CORRECTION_PLANNING_PARAMETER_CAR_MODEL_CODE_LENGTH = 6;

	/**
	 * Correction planning parameter car model extension code length XXXXXX/XXX
	 */
	public static final Integer CORRECTION_PLANNING_PARAMETER_CAR_MODEL_EXTENSION_CODE_LENGTH = 3;

	/**
	 * Correction planning parameter car model length XXXXXX/XXX
	 */
	public static final Integer CORRECTION_PLANNING_PARAMETER_CAR_MODEL_LENGTH =
			CORRECTION_PLANNING_PARAMETER_CAR_MODEL_CODE_LENGTH + CORRECTION_PLANNING_PARAMETER_CAR_MODEL_DELIMITER.length()
					+ CORRECTION_PLANNING_PARAMETER_CAR_MODEL_EXTENSION_CODE_LENGTH;

	/**
	 * Supported data source types for potential volume planning
	 */
	public static final List<BCnDataSourceType> SUPPORTED_POTENTIAL_VOLUME_PLANNING__DATA_SOURCE_TYPES = List.of(
			BCnDataSourceType.DELIVERY_TO_CUSTOMER,
			BCnDataSourceType.WHOLESALE);

	/**
	 * Supported data source types for potential volume planning
	 */
	public static final List<BCnDataSourceType> SUPPORTED_VOLUME_FORECAST_PLANNING__DATA_SOURCE_TYPES = List.of(
			BCnDataSourceType.DELIVERY_TO_CUSTOMER,
			BCnDataSourceType.DESY_ORDERS,
			BCnDataSourceType.WHOLESALE);

	/**
	 * Other customer category code used in baseline budget
	 */
	public static final String BASELINE_BUDGET_OTHER_CUSTOMER_CATEGORY_CODE = "CCA_GENERAL";

	public static final String CUSTOMER_CATEGORY_CHANEL_CODE_PREFIX = "CC";

	public static final boolean IS_TOC_ENABLED = true;

	public static final boolean IS_BUDGET_ANALYSIS_ENABLED = true;

	public static final boolean IS_MASTER_DATA_MANAGEMENT_ENABLED = true;

	/**
	 * Constructs {@link BCsCommonConsts}
	 */
	private BCsCommonConsts() {
	}

}
