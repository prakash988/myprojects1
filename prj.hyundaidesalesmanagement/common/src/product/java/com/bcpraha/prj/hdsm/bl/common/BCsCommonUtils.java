package com.bcpraha.prj.hdsm.bl.common;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.slf4j.Logger;
import com.bcpraha.common.common.BCsClassUtils;
import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsDigestUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsFormatUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCsCommonUtils}
 * </p>
 * <p>
 * Description: Common utilities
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
public final class BCsCommonUtils {

	private static final String SHORT_DATE_FORMAT = "dd.MM.yyyy";
	private static final String SHORT_DATE_AND_TIME_FORMAT = "dd.MM.yyyy HH:mm";
	private static final String DEFAULT_DECIMAL_FORMAT = "#0.00";

	/**
	 * Constructs {@link BCsCommonUtils}
	 */
	private BCsCommonUtils() {
	}

	/**
	 * Finds item in the item array
	 *
	 * @param <V> Type of the item code
	 * @param <T> Type of the item
	 * @param aItems Array of items
	 * @param aItemCode Code for the item
	 * @return Found item or <code>null</code>
	 */
	public static <V, T extends BCiPersistentItem<V>> T findItem(T[] aItems, V aItemCode) {
		for (T item : aItems) {
			if (BCsObjectUtils.objectsEqual(aItemCode, item.getItemCode())) {
				return item;
			}
		}
		return null;
	}

	/**
	 * Localizes item
	 *
	 * @param aLocalizedItem Item to localize
	 * @param aLocale Locale
	 * @return localized items
	 */
	public static String localizeItem(BCiLocalizedEnumItem aLocalizedItem, Locale aLocale) {
		if (aLocalizedItem == null) {
			return null;
		}
		String localizedItem = BCsLocalizator.getText(aLocalizedItem.getLocalizationKey(), aLocale);
		return localizedItem;
	}

	/**
	 * Gets the string representation for a date, with a concrete pattern, timezone and locale
	 *
	 * @param aDate Date to be converted
	 * @param aPattern to be used
	 * @param aTimeZone to be used
	 * @param aLocale to be used
	 * @return the string representation of date
	 */
	public static String formatDateTime(Date aDate, String aPattern, TimeZone aTimeZone, Locale aLocale) {
		SimpleDateFormat format = new SimpleDateFormat(aPattern, aLocale);
		format.setTimeZone(aTimeZone);

		return format.format(aDate);
	}

	/**
	 * Gets the string representation of date with the short format
	 *
	 * @param aDate Date to be converted
	 * @param aTimeZone to be used
	 * @param aLocale to be used
	 * @return the string representation of date
	 */
	public static String formatShortDate(Date aDate, TimeZone aTimeZone, Locale aLocale) {
		return formatDateTime(aDate, SHORT_DATE_FORMAT, aTimeZone, aLocale);
	}

	/**
	 * Gets the string representation of date and time with the long format
	 *
	 * @param aDate Date to be converted
	 * @param aTimeZone to be used
	 * @param aLocale to be used
	 * @return the string representation of date
	 */
	public static String formatShortDateAndTime(Date aDate, TimeZone aTimeZone, Locale aLocale) {
		return formatDateTime(aDate, SHORT_DATE_AND_TIME_FORMAT, aTimeZone, aLocale);
	}

	/**
	 * Parse short date
	 *
	 * @param aValue Date string value
	 * @param aTimeZone Time zone
	 * @param aLocale Locale
	 * @return date
	 */
	public static Date parseShortDate(String aValue, TimeZone aTimeZone, Locale aLocale) {
		SimpleDateFormat format = new SimpleDateFormat(SHORT_DATE_FORMAT, aLocale);
		format.setTimeZone(aTimeZone);

		try {
			Date shortDate = format.parse(aValue);
			return shortDate;
		}
		catch (ParseException ex) {
			return null;
		}
	}

	/**
	 * Parse date from String
	 *
	 * @param aValue Date string value
	 * @param aFormat format of date
	 * @param aTimeZone Time zone
	 * @param aLocale Locale
	 * @return Date if date have correct format, otherwise <b>null</b>
	 */
	public static Date parseDate(String aValue, String aFormat, TimeZone aTimeZone, Locale aLocale) {
		SimpleDateFormat format = new SimpleDateFormat(aFormat, aLocale);
		format.setTimeZone(aTimeZone);

		try {
			Date shortDate = format.parse(aValue);
			return shortDate;
		}
		catch (ParseException ex) {
			return null;
		}
	}

	/**
	 * Returns the first NOT NULL value
	 *
	 * @param <T> an object
	 * @param aValues Array of values
	 * @return the first NOT NULL value
	 */
	@SafeVarargs
	public static <T> T coalesce(T... aValues) {
		if (aValues == null) {
			return null;
		}
		for (T value : aValues) {
			if (value != null) {
				return value;
			}
		}
		return null;
	}

	/**
	 * Encrypts password
	 *
	 * @param aPassword Password to encrypt
	 * @return Encrypted password
	 */
	public static String encryptPassword(String aPassword) {
		return BCsDigestUtils.shaDigestHex(aPassword);
	}

	/**
	 * Resolves display name
	 *
	 * @param aFirstName First name
	 * @param aLastName Last name
	 * @return Display name
	 */
	public static String resolveDisplayName(String aFirstName, String aLastName) {
		return concatenateValues(aFirstName, aLastName);
	}

	/**
	 * Resolves haendler name and number
	 *
	 * @param aDealerName Dealer name
	 * @param aDealerNumber haendler number
	 * @return Dealer name and number
	 */
	public static String resolveDealerNameAndNumber(String aDealerName, String aDealerNumber) {
		return aDealerName + " (" + aDealerNumber + ")";
	}

	/**
	 * Resolves customer name and number
	 *
	 * @param aCustomerName Customer name
	 * @param aBusinessCustomerNumber business customer number
	 * @return Customer name and number
	 */
	public static String resolveCustomerNameAndNumber(String aCustomerName, String aBusinessCustomerNumber) {
		if (aBusinessCustomerNumber == null) {
			return aCustomerName;
		}
		return aBusinessCustomerNumber + ", " + aCustomerName;
	}

	/**
	 * Resolves names of sales area and its responsible user
	 *
	 * @param aSalesAreaName Sales area name
	 * @param aResponsibleSalesAreaUserName responsible sales area user name
	 * @return names of sales area and its responsible user
	 */
	public static String resolveSalesAreaNameAndResponsibleUserName(String aSalesAreaName, String aResponsibleSalesAreaUserName) {
		if ((aSalesAreaName == null) && (aResponsibleSalesAreaUserName == null)) {
			return null;
		}

		if (aResponsibleSalesAreaUserName == null) {
			return aSalesAreaName;
		}
		return aSalesAreaName + ", " + aResponsibleSalesAreaUserName;
	}

	/**
	 * Resolves street and its number
	 *
	 * @param aStreet Street
	 * @param aStreetNumber Street number
	 * @return Formatted the street and the number
	 */
	public static String resolveStreetAndNumber(String aStreet, String aStreetNumber) {
		return concatenateValues(aStreet, aStreetNumber);
	}

	/**
	 * Resolves zip and city
	 *
	 * @param aZip Zip code
	 * @param aCity City
	 * @return Formatted the zip code and the city
	 */
	public static String resolveZipAndCity(String aZip, String aCity) {
		return concatenateValues(aZip, aCity);
	}

	/**
	 * Resolves car model attribute code and name
	 *
	 * @param aCarModelCode car model attribute code
	 * @param aCarModelName car model attribute name
	 * @return Formatted the car model attribute code and the name
	 */
	public static String resolveCarModelAttributeCodeAndName(String aCarModelCode, String aCarModelName) {
		return concatenateValues("-", aCarModelCode, aCarModelName);
	}

	/**
	 * Concatenates the two values
	 *
	 * @param aValue1 Value #1
	 * @param aValue2 Value #2
	 * @return final string
	 */
	private static String concatenateValues(String aValue1, String aValue2) {
		if ((aValue1 == null) && (aValue2 == null)) {
			return null;
		}

		StringBuilder buffer = new StringBuilder();
		if (aValue1 != null) {
			buffer.append(aValue1.trim());
		}
		if (aValue2 != null) {
			if (buffer.length() > 0) {
				buffer.append(" ");
			}
			buffer.append(aValue2.trim());
		}

		return buffer.toString();
	}

	/**
	 * Concatenates values
	 *
	 * @param aDelimiter delimiter
	 * @param aValues Values
	 * @return final string
	 */
	public static String concatenateValues(String aDelimiter, String... aValues) {

		if (aValues == null || aValues.length == 0) {
			return null;
		}

		String delimiter = aDelimiter == null ? " " : aDelimiter;
		String values = Stream.of(aValues).filter(e -> !StringUtils.isEmpty(e)).map(String::trim).collect(Collectors.joining(delimiter));

		return values;
	}

	/**
	 * Resolves quarter from the month
	 *
	 * @param aMonth Month (values 1-12)
	 * @return quarter from the month
	 */
	public static Integer resolveQuarter(Integer aMonth) {
		if (aMonth == null) {
			return null;
		}
		return ((aMonth - 1) / 3) + 1;
	}

	/**
	 * Resolves array of months for the quarter
	 *
	 * @param aQuarter Quarter
	 * @return array of months for the quarter
	 */
	public static Integer[] resolveQuarterMonths(Integer aQuarter) {
		if (aQuarter == null) {
			return null;
		}

		switch (aQuarter) {
		case 1:
			return new Integer[] {
					1, 2, 3
			};
		case 2:
			return new Integer[] {
					4, 5, 6
			};
		case 3:
			return new Integer[] {
					7, 8, 9
			};
		case 4:
			return new Integer[] {
					10, 11, 12
			};

		default:
			throw new IllegalArgumentException("Invalid quarter!");
		}
	}

	/**
	 * * Resolves quarter date interval
	 *
	 * @param aYear the year
	 * @param aQuarter the quarter
	 * @param aTimeZone the time zone to use
	 * @param aLocale the locale for the week data
	 * @return the date interval
	 */
	public static Date[] resolveQuarterDateInterval(Integer aYear, Integer aQuarter, TimeZone aTimeZone, Locale aLocale) {

		Integer[] months = BCsCommonUtils.resolveQuarterMonths(aQuarter);
		Integer startMonth = months[0];
		Integer endMonth = months[months.length - 1];

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aTimeZone, aLocale);

		calendar.set(aYear, startMonth - 1, 1);
		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(aYear, endMonth - 1, 1);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		return new Date[] {
				startDate, endDate
		};
	}

	/**
	 * Gets the start of the previous year
	 *
	 * @param aTimeZone the time zone to use
	 * @param aLocale the locale for the week data
	 * @return start of the previous year
	 */
	public static Date resolveStartDateOfPreviousYear(TimeZone aTimeZone, Locale aLocale) {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aTimeZone, aLocale);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		calendar.setTime(currentDate);

		int currentYear = calendar.get(Calendar.YEAR);
		calendar.set(currentYear - 1, Calendar.JANUARY, 1);

		Date startOfMonth = BCsDateTimeUtils.getStartOfMonth(calendar);

		return startOfMonth;
	}

	/**
	 * Resolves whatever date parts are equals
	 *
	 * @param aTimeZone the time zone to use
	 * @param aLocale locale
	 * @param aCalendarField {@link Calendar} calendar field
	 * @param aDate1 date 1
	 * @param aDate2 date 2
	 * @return date parts are equals
	 */
	public static boolean resolveDatePartEquals(TimeZone aTimeZone, Locale aLocale, int aCalendarField, Date aDate1, Date aDate2) {

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aTimeZone, aLocale);
		calendar.setTime(aDate1);
		int value1 = calendar.get(aCalendarField);

		calendar.setTime(aDate2);
		int value2 = calendar.get(aCalendarField);

		return value1 == value2;
	}

	/**
	 * Resolves whether the haendler numbers are equals. It compares the strings without the leading
	 * zeros.
	 *
	 * @param aDealerNumber1 Dealer number #1
	 * @param aDealerNumber2 Dealer number #2
	 * @return <code>true</code> if the haendler numbers are equal
	 */
	public static boolean dealerNumbersEqual(String aDealerNumber1, String aDealerNumber2) {

		if (BCsObjectUtils.objectsEqual(aDealerNumber1, aDealerNumber2)) {
			return true;
		}

		String dealerNumber1 = aDealerNumber1;
		while ((dealerNumber1 != null) && (dealerNumber1.startsWith("0"))) {
			dealerNumber1 = dealerNumber1.substring(1);
		}

		String dealerNumber2 = aDealerNumber2;
		while ((dealerNumber2 != null) && (dealerNumber2.startsWith("0"))) {
			dealerNumber2 = dealerNumber2.substring(1);
		}

		return BCsObjectUtils.objectsEqual(dealerNumber1, dealerNumber2);
	}

	/**
	 * Integer sum
	 *
	 * @param aValues Array of integer values to sum
	 * @return Integer, or null if both parameter are null
	 */
	public static Integer sumIntegers(final Integer... aValues) {
		if (aValues == null) {
			throw new IllegalArgumentException("Array of integer values is not specified [null]");
		}

		Integer locResult = null;
		for (Integer locValue : aValues) {
			if (locValue != null) {
				if (locResult == null) {
					locResult = locValue;
				}
				else {
					locResult = locResult + locValue;
				}
			}
		}
		return locResult;
	}

	/**
	 * BigDecimal sum
	 *
	 * @param aValues Array of BigDecimal values to sum
	 * @return sum
	 */
	public static BigDecimal sumBigDecimals(final BigDecimal... aValues) {
		if (aValues == null) {
			throw new IllegalArgumentException("Array of BigDecimal values is not specified [null]");
		}

		BigDecimal locResult = null;
		for (BigDecimal locValue : aValues) {
			if (locValue != null) {
				if (locResult == null) {
					locResult = locValue;
				}
				else {
					locResult = locResult.add(locValue);
				}
			}
		}
		return locResult;
	}

	/**
	 * BigDecimal subtraction
	 *
	 * @param aFirstValue The fist value
	 * @param aSecondValue The second value
	 * @return FirstValue - SecondValue, or null if one of the parameters is <code>null</code>
	 */
	public static BigDecimal subtractBigDecimals(BigDecimal aFirstValue, BigDecimal aSecondValue) {

		BigDecimal locResult;

		if (aFirstValue != null && aSecondValue != null) {
			locResult = aFirstValue.subtract(aSecondValue);
		}
		else if (aFirstValue != null) {
			locResult = aFirstValue;
		}
		else if (aSecondValue != null) {
			locResult = BigDecimal.ZERO.subtract(aSecondValue);
		}
		else {
			locResult = null;
		}
		return locResult;
	}

	/**
	 * Calculates the ratio in percentage
	 *
	 * @param aDividend Dividend
	 * @param aDivisor Divisor
	 * @return the ratio in percentage
	 */
	public static BigDecimal calculatePercentage(Integer aDividend, Integer aDivisor) {
		if ((aDividend == null) || (aDivisor == null)) {
			return null;
		}
		else {
			if (aDivisor.equals(0)) {
				return null;
			}
			BigDecimal dividend = BigDecimal.valueOf(aDividend * 100);
			BigDecimal divisor = BigDecimal.valueOf(aDivisor);
			return dividend.divide(divisor, 2, RoundingMode.HALF_UP);
		}
	}

	/**
	 * Calculates the ratio in percentage
	 *
	 * @param aDividend Dividend
	 * @param aDivisor Divisor
	 * @return the ratio in percentage
	 */
	public static BigDecimal calculatePercentage(BigDecimal aDividend, BigDecimal aDivisor) {
		if ((aDividend == null) || (aDivisor == null)) {
			return null;
		}
		else {
			if (BigDecimal.ZERO.compareTo(aDivisor) == 0) {
				return null;
			}
			BigDecimal dividend = aDividend.multiply(BigDecimal.valueOf(100));
			return dividend.divide(aDivisor, 2, RoundingMode.HALF_UP);
		}
	}

	/**
	 * Parses the street string into street name and street number, if it could be done in a natural
	 * way.
	 *
	 * @param aStreetString string to be normalized
	 * @return String array of length 1 or 2. If the normalization is successful, the 1st element
	 * 		represents the street name and the 2nd element stands for street number. Otherwise the
	 * 		input string is copied into the 1st element.
	 */
	public static String[] normalizeStreetString(String aStreetString) {

		if (StringUtils.isEmpty(aStreetString)) {
			return new String[] {
					aStreetString
			};
		}

		String name = null;
		String number = null;
		for (int i = 0; i < aStreetString.length(); i++) {
			if (Character.isDigit(aStreetString.charAt(i))) {
				name = aStreetString.substring(0, i).trim();
				number = aStreetString.substring(i).trim();
				break;
			}
		}
		if (name == null || number.length() > 20) {
			return new String[] {
					aStreetString
			};
		}
		else {
			return new String[] {
					name, number
			};
		}
	}

	/**
	 * Formats a number using export-default format [#0.00] and PSA-default locale
	 *
	 * @param aNumber number to format
	 * @return formatted number string
	 */
	public static String formatNumberForExport(Number aNumber) {
		return BCsFormatUtils.formatNumber(aNumber, DEFAULT_DECIMAL_FORMAT, BCsCommonConsts.DEFAULT_LOCALE);
	}

	/**
	 * Formats a number using a format of [#,##0.00] and PSA-default locale
	 *
	 * @param aNumber number to format
	 * @return formatted number string
	 */
	public static String formatNumber(Number aNumber) {
		return BCsFormatUtils.formatNumber(aNumber, BCsCommonConsts.DEFAULT_LOCALE);
	}

	/**
	 * Compares two bigDecimals for equality.
	 *
	 * @param aValue1 value #1
	 * @param aValue2 value #2
	 * @return <code>true</code>, if both values are equal
	 */
	public static boolean bigDecimalsEqual(BigDecimal aValue1, BigDecimal aValue2) {

		return BCsObjectUtils.objectsEqual(aValue1, aValue2) || ((aValue1 != null) && (aValue2 != null) && aValue1.compareTo(aValue2) == 0);

	}

	/**
	 * Resolves resource {@link Path} be it either from file system or from class path
	 *
	 * @param aPathString string to resolve the path from. May be an absolute path or a name of a
	 * 		resource
	 * @return resolved path
	 */
	public static Path getResourcePath(String aPathString) {

		Path path = Paths.get(aPathString.trim());
		if (Files.notExists(path)) {

			ClassLoader classLoader = BCsClassUtils.getClassLoader(BCsCommonUtils.class);
			URL resource = classLoader.getResource(aPathString);

			if (resource == null) {
				throw new BCxInvalidDataException(
						"The resource [" + aPathString + "] could not have been found neither on drive nor on classpath!");
			}

			try {
				path = Paths.get(resource.toURI());
			}
			catch (URISyntaxException e) {
				throw new BCxInvalidDataException(
						"The resource [" + aPathString + "] could not have been found neither on drive nor on classpath!");
			}
		}

		if (Files.notExists(path)) {
			throw new BCxInvalidDataException("The resource [" + aPathString + "] could not have been found neither on drive nor on classpath!");
		}

		return path;
	}

	/**
	 * Execute method a log time execution
	 *
	 * @param aFunction function
	 * @param aMsg description/method name
	 * @param aLogger logger
	 * @param <T> return type
	 * @return original function result
	 */
	public static <T> T logExecutionTime(Supplier<T> aFunction, String aMsg, Logger aLogger) {
		String msg = aMsg != null ? aMsg : "";

		Instant start = Instant.now();
		aLogger.debug("EXECUTION STARTING [" + msg + "] ...");
		T result = aFunction.get();
		Instant end = Instant.now();

		Duration executionTime = Duration.between(start, end);
		msg += " Execution time [" + DurationFormatUtils.formatDurationHMS(executionTime.toMillis()) + "]";
		aLogger.debug(msg);

		return result;
	}

	/**
	 * Converts integer to roman number
	 *
	 * @param aNumber number
	 * @return roman number
	 */
	public static String convertIntegerToRoman(int aNumber) {
		int number = aNumber;
		int[] magnitude = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
		String[] symbol = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };

		StringBuilder roman = new StringBuilder();
		for (int x = 0; x < magnitude.length; x++) {
			int repeat = number / magnitude[x];
			for (int i = 1; i <= repeat; i++) {
				roman.append(symbol[x]);
			}
			number = number % magnitude[x];
		}
		return roman.toString();
	}

	/**
	 * Resolves correct locale for the mandant
	 *
	 * @param aLocale locale
	 * @param aMandant mandant
	 * @return mandant locale
	 */
	public static Locale resolveLocale(Locale aLocale, BCnMandant aMandant) {

		String variant = aMandant != null ? aMandant.getItemCode() : "";

		if (BCsObjectUtils.objectsEqual(aLocale.getVariant(), variant, true)) {
			return aLocale;
		}

		return new Locale(aLocale.getLanguage(), aLocale.getCountry(), variant);
	}

	/**
	 * Gets max Datum from datum array
	 *
	 * @param aDates datum array
	 * @return Max datum
	 */
	public static Date getMaxDatum(Date... aDates) {
		Date maxDatum = null;
		for (Date datum : aDates) {
			if (datum != null && (maxDatum == null || datum.getTime() > maxDatum.getTime())) {
				maxDatum = datum;
			}
		}
		return maxDatum;
	}

	/**
	 * Gets max Datum from datum array
	 *
	 * @param aDates datum array
	 * @return Max datum
	 */
	public static Date getMinDatum(Date... aDates) {
		Date minDatum = null;
		for (Date datum : aDates) {
			if (datum != null && (minDatum == null || datum.getTime() < minDatum.getTime())) {
				minDatum = datum;
			}
		}
		return minDatum;
	}

	/**
	 * Increment datum by number of tagen
	 *
	 * @param aDatum datum which should be incremented
	 * @param aTagen number of tagen
	 * @return new Datum
	 */
	public static Date incrementDatumByTagen(Date aDatum, int aTagen) {
		if (aDatum != null) {
			Calendar c = Calendar.getInstance();
			c.setTime(aDatum);
			c.add(Calendar.DATE, aTagen);
			return c.getTime();
		} else {
			return null;
		}
	}

	/**
	 * Increment datum by number of tagen
	 *
	 * @param aDatum datum which should be incremented
	 * @param aSeconds number of tagen
	 * @return new Datum
	 */
	public static Date incrementDatumBySeconds(Date aDatum, int aSeconds) {
		if (aDatum != null) {
			Calendar c = Calendar.getInstance();
			c.setTime(aDatum);
			c.add(Calendar.SECOND, aSeconds);
			return c.getTime();
		} else {
			return null;
		}
	}

	/**
	 * Get middle of the day the from datum
	 *
	 * @param aDatum datum
	 * @return new datum
	 */
	public static Date getMiddleOfTheDay(Date aDatum) {
		if (aDatum != null) {
			return setTimeInDatum(aDatum, 12, 0, 0);
		} else {
			return null;
		}
	}

	/**
	 * Gets midnight from the datum
	 *
	 * @param aDatum datum
	 * @return new datum
	 */
	public static Date getMidNight(Date aDatum) {
		if (aDatum != null) {
			return setTimeInDatum(aDatum, 23, 59, 59);
		} else {
			return null;
		}
	}

	/**
	 * Get year from the datum
	 *
	 * @param aDatum date
	 * @return year
	 */
	public static int getYearFromDate(Date aDatum) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aDatum);
		return calendar.get(Calendar.YEAR);
	}

	/**
	 * Set time in datum.
	 *
	 * @param aDatum datum which should be changed
	 * @param aHour hour
	 * @param aMinute minute
	 * @param aSecond second
	 * @return new Datum
	 */
	public static Date setTimeInDatum(Date aDatum,int aHour, int aMinute, int aSecond) {
		Calendar c = Calendar.getInstance();
		c.setTime(aDatum);
		c.set(Calendar.HOUR_OF_DAY, aHour);
		c.set(Calendar.MINUTE, aMinute);
		c.set(Calendar.SECOND, aSecond);
		return c.getTime();
	}

	/**
	 * Check if datum is in interval
	 *
	 * @param aIntervalStartDatum start of interval. Datum should be higher or equal to this datum.
	 * @param aIntervalEndDatum end of interval. Datum should be higher or equal to this datum.
	 * @param aDatum datum to compare
	 * @return <b>true</b> if datum is in interval, otherwise <b>false</b>
	 */
	public static boolean istDatumInInterval(Date aIntervalStartDatum, Date aIntervalEndDatum, Date aDatum) {
		return aIntervalStartDatum.getTime() <= aDatum.getTime() && aIntervalEndDatum.getTime() >= aDatum.getTime();
	}

	/**
	 * Date is formatted to start of the day - time is set to 00:00:00
	 *
	 * @param aDatum a date
	 * @return	date with time set to 00:00:00
	 */
	public static Date getStartingTimeOfTheDay(Date aDatum) {
		if (aDatum != null) {
			return setTimeInDatum(aDatum, 0, 0, 0);
		} else {
			return null;
		}
	}

	/**
	 * Predicate which can be used in filter and is returning only distinct for key.
	 *
	 * @param aKeyExtractor key
	 * @param <T> aKeyExtractor define which values should be unique
	 * @return Predicated for filter
	 */
	public static <T> Predicate<T> distinctByKey(Function<? super T, ?> aKeyExtractor) {
		Set<Object> seen = ConcurrentHashMap.newKeySet();
		return t -> seen.add(aKeyExtractor.apply(t));
	}

	/**
	 * Convert {@link LocalDate} to Date.
	 *
	 * @param aLocalDate instance of {@link LocalDate}
	 * @return Date instance representig datetime of {@link LocalDate}
	 */
	public static Date localDateAsDate(LocalDate aLocalDate) {
		if (aLocalDate == null) {
			return null;
		}

		return Date.from(aLocalDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
	}

	/**
	 * Take not null object from native query set in aValue and convert it to type T.
	 *
	 * @param aValue	columne value from native query
	 * @param aClass	type to be converted into
	 * @param <T>	type to convert aValue
	 * @return null or converted object
	 */
	@SuppressWarnings("unchecked")
	public static <T> T resolveColumnValue(Object aValue, Class<T> aClass) {
		if (aValue != null) {
			return (T) aValue;
		}
		return null;
	}

	/**
	 * @param aJahr year
	 * @return start day of year
	 */
	public static Date getStartOfYear(int aJahr) {
		return parseShortDate(BCsCommonConsts.FIRST_DAY_OF_YEAR + aJahr, BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
	}

	/**
	 * @param aJahr year
	 * @return start day of a year with set time to 00:00:00
	 */
	public static Date getStartOfYearTimestamp(int aJahr) {
		Date date = parseShortDate(BCsCommonConsts.FIRST_DAY_OF_YEAR + aJahr, BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		return getStartingTimeOfTheDay(date);
	}

	/**
	 * @param aJahr year
	 * @return end day of year
	 */
	public static Date getEndOfYear(int aJahr) {
		return parseShortDate(BCsCommonConsts.LAST_DAY_OF_YEAR + aJahr, BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
	}

	/**
	 * @param aJahr year
	 * @return end day of year with set time to 23:59:59
	 */
	public static Date getEndOfYearTimestamp(int aJahr) {
		Date date = parseShortDate(BCsCommonConsts.LAST_DAY_OF_YEAR + aJahr, BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		return getMidNight(date);
	}

	/**
	 * Calculate number of days between two dates.
	 *
	 * @param d1 first date
	 * @param d2 second date
	 * @return
	 */
	public static long getDifferenceDays(Date d1, Date d2) {
		long diff = d2.getTime() - d1.getTime();
		return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
	}

}
