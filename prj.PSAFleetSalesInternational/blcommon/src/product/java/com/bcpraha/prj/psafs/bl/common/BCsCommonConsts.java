package com.bcpraha.prj.psafs.bl.common;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.stream.Collectors;

import org.apache.commons.lang3.LocaleUtils;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;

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
	public static final Locale DEFAULT_LOCALE = Locale.ENGLISH;

	/**
	 * Defines the default formatting locale for the application
	 */
	/* HPTASK simon.kohout 30.05.2023 14:50 german/germany */
	public static final Locale DEFAULT_FORMATTING_LOCALE = Locale.GERMANY;

	/**
	 * Defines default time zone for the application
	 */
	public static final TimeZone DEFAULT_TIME_ZONE = TimeZone.getTimeZone("CET");

	/**
	 * Defines supported languages - this constant should be replaced by DB column...
	 */
	public static final Set<String> SUPPORTED_LANGUAGE_ISO2_CODE_SET = Set.of("it", "en", "fr", "es", "pt", "de", "pl", "nl", "uk");

	public static final Set<Locale> SUPPORTED_LOCALE_SET = Collections.unmodifiableSet(SUPPORTED_LANGUAGE_ISO2_CODE_SET.stream()
			.map(LocaleUtils::toLocale).collect(Collectors.toSet()));

	/**
	 * Prefix for the public data identification
	 */
	public static final String PUBLIC_DATA_CODE_PREFIX = "FS";

	public static final String INTERNATIONAL_MARKET_CODE = "INT";
	public static final String GERMANY_MARKET_CODE = "DE";
	public static final String FRANCE_MARKET_CODE = "FR";
	public static final String BELGIUM_MARKET_CODE = "BE";

	/**
	 * Defines the update period for monitoring user activities
	 */
	public static final long USER_SESSION_UPDATE_PERIOD_MILLIS = BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 60 * 5;

	public static final String HAZELCAST_TASK_QUEUE_NAME = "taskQueue";

	/**
	 * Normalized dealer number length
	 */
	public static final int DEALER_NUMBER_LENGTH = 6;

	/**
	 * Minimal protocol car count
	 */
	public static final int MINIMAL_PROTOCOL_CAR_COUNT = 1;

	/**
	 * Minimal protocol discount (in percentage)
	 */
	public static final int MINIMAL_PROTOCOL_DISCOUNT = 0;

	/**
	 * Maximal protocol discount (in percentage)
	 */
	public static final int MAXIMAL_PROTOCOL_DISCOUNT = 100;

	/**
	 * Default discount type
	 */
	public static final BCnDiscountType DEFAULT_DISCOUNT_TYPE = BCnDiscountType.DISCOUNT_WITH_OPTIONS;

	/**
	 * Minimal protocol dealer rest margin (in percentage)
	 */
	public static final int MINIMAL_PROTOCOL_DEALER_REST_MARGIN = 0;

	/**
	 * Maximal protocol dealer rest margin (in percentage)
	 */
	public static final int MAXIMAL_PROTOCOL_DEALER_REST_MARGIN = 100;

	/**
	 * Minimal protocol dealer rest margin (in percentage)
	 */
	public static final int MINIMAL_PROTOCOL_DEALER_REST_MARGIN_AMOUNT = 0;

	/**
	 * Minimal protocol discount (in percentage)
	 */
	public static final BigDecimal MINIMAL_DECIMAL_PROTOCOL_DISCOUNT = BigDecimal.ZERO;

	/**
	 * Maximal protocol discount (in percentage)
	 */
	public static final BigDecimal MAXIMAL_DECIMAL_PROTOCOL_DISCOUNT = BigDecimal.valueOf(99.99);

	/**
	 * Minimal protocol dealer rest margin (in percentage)
	 */
	public static final BigDecimal MINIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN = BigDecimal.ZERO;

	/**
	 * Maximal protocol dealer rest margin (in percentage)
	 */
	public static final BigDecimal MAXIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN = BigDecimal.valueOf(99.99);

	/**
	 * Minimal protocol dealer rest margin amount
	 */
	public static final BigDecimal MINIMAL_DECIMAL_PROTOCOL_DEALER_REST_MARGIN_AMOUNT = BigDecimal.ZERO;

	/**
	 * Minimal car model option assignment discount (in percentage)
	 */
	public static final BigDecimal MINIMAL_DECIMAL_CAR_MODEL_OPTION_ASSIGNMENT_DISCOUNT = BigDecimal.ZERO;

	/**
	 * Maximal car model option assignment discount (in percentage)
	 */
	public static final BigDecimal MAXIMAL_DECIMAL_CAR_MODEL_OPTION_ASSIGNMENT_DISCOUNT = BigDecimal.valueOf(100.00);

	/**
	 * Minimal car model option assignment discount amount
	 */
	public static final BigDecimal MINIMAL_DECIMAL_CAR_MODEL_OPTION_ASSIGNMENT_DISCOUNT_AMOUNT = BigDecimal.ZERO;

	/**
	 * Minimal car model version assignment car count
	 */
	public static final Integer MINIMAL_CAR_MODEL_VERSION_ASSIGNMENT_CAR_COUNT = 0;

	public static final BigDecimal MINIMAL_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT = BigDecimal.valueOf(-99.99);
	public static final BigDecimal MINIMAL_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ABSOLUTE_DISCOUNT = BigDecimal.ZERO;
	public static final BigDecimal MAXIMAL_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_DISCOUNT = BigDecimal.valueOf(99.99);

	/**
	 * Maximal bonus level count
	 */
	public static final int MAXIMAL_BONUS_LEVEL_COUNT = 6;

	/**
	 * Value of bonus level's volume to field that represents an open end
	 */
	public static final Integer BONUS_LEVEL_OPEN_END_VOLUME_TO = 999999999;

	/**
	 * Minimal protocol discount (in percentage)
	 */
	public static final int MINIMAL_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARGIN_THRESHOLD = 0;

	/**
	 * Maximal protocol discount (in percentage)
	 */
	public static final int MAXIMAL_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_MARGIN_THRESHOLD = 100;

	/**
	 * Minimal protocol base condition option discount
	 */
	public static final int MINIMAL_PROTOCOL_BASE_CONDITION_OPTION_DISCOUNT = 0;

	/**
	 * Maximal protocol base condition option discount
	 */
	public static final int MAXIMAL_PROTOCOL_BASE_CONDITION_OPTION_DISCOUNT = 100;

	/**
	 * Minimal gross profit ratio (in percentage)
	 */
	public static final int MINIMAL_FINANCIAL_APPROVAL_GROSS_PROFIT_RATIO = -999999;

	/**
	 * Maximal gross profit ratio  (in percentage)
	 */
	public static final int MAXIMAL_FINANCIAL_APPROVAL_GROSS_PROFIT_RATIO = 999999;

	/**
	 * FAW external mandant code for migrated FAWs
	 */
	public static final String FINANCIAL_APPROVAL_FCA_EXTERNAL_MANDANT_CODE = "FCA";

	/**
	 * Default customer payment valid until
	 */
	public static final LocalDate DEFAULT_CUSTOMER_PAYMENT_VALID_UNTIL = LocalDate.of(2099, Month.DECEMBER, 31);

	/**
	 * EOTP pattern
	 */
	public static final String PROTOCOL_ACCOUNTING_EOTP_CODE_REGULAR_EXPRESSION = "^[a-zA-Z0-9]{3}-[a-zA-Z0-9]{8}-[a-zA-Z0-9]{5}-[a-zA-Z0-9]{4}$";

	/**
	 * Maximum Scoring Kpi Volume_To Value
	 */
	public static final Integer MAXIMAL_SCORING_KPI_VOLUME_TO = 999999999;

	/**
	 * The string used as a key in model view and client session to signal the frontend that a refresh is needed
	 */
	public static final String IS_REFRESH_NEEDED_PARAM_NAME = "isRefreshNeeded";

	/**
	 * The string used as a key in model view and client session to signal when the refresh token expires
	 */
	public static final String REFRESH_TOKEN_EXPIRES_AT_PARAM_NAME = "refreshTokenExpiresAt";

	public static final String MY_PEOPLE_DATA_ATTRIBUTE = "MyPeopleData";
	public static final String EXTERNAL_USER_IDENT_ATTRIBUTE = "ExternalUserIdent";

	public static final String MOBILE_HOME_VIEW_REQUEST_MAPPING = "/mobile";

	public static final boolean IS_C1ST_SOLICITATION_CREATION_ENABLED = true;

	public static final boolean IS_MANUAL_SOLICITATION_CREATION_ENABLED = true;

	public static final boolean IS_PAYMENT_TERM_ENABLED = true;

	public static final boolean IS_EMAIL_NOTIFICATION_CONFIGURATION_ENABLED = true;

	public static final boolean IS_SECURITY_ACTION_LIST_ENABLED = false;

	public static final boolean IS_SCORING_TOOL_ENABLED = true;

	public static final boolean IS_SCORING_GROUP_CHANGE_REQUEST_ENABLED = true;

	public static final boolean IS_EXTERNAL_FAD_IMPORT_ENABLED = true;

	public static final boolean IS_CENTRAL_ACCOUNT_ENABLED = false;

	public static final boolean IS_PROTOCOL_MASS_MODIFICATION_ENABLED = true;

	public static final String PEUGEOT_COLOR = "#007edb";
	public static final String CITROEN_COLOR = "#e1412d";
	public static final String DS_COLOR = "#000000";
	public static final String OPEL_COLOR = "#f7d900";

	/**
	 * Constructs {@link BCsCommonConsts}
	 */
	private BCsCommonConsts() {
	}

}
