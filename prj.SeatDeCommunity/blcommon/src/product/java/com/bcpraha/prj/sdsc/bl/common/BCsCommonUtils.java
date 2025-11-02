package com.bcpraha.prj.sdsc.bl.common;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidParameterException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsDigestUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsFormatUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;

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
	private static final String SHORT_TIME_FORMAT = "HH:mm";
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
		for (T locItem : aItems) {
			if (BCsObjectUtils.objectsEqual(aItemCode, locItem.getItemCode())) {
				return locItem;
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
		/*
		 * ResourceBundle locResourceBundle = ResourceBundle.getBundle("EnumsBundle", aLocale); String
		 * locLocalizedItem =
		 * locResourceBundle.getString(aLocalizedItem.getLocalizationKey().getResourceKeyString());
		 */
		String locLocalizedItem = BCsLocalizator.getText(aLocalizedItem.getLocalizationKey(), aLocale);
		return locLocalizedItem;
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
		SimpleDateFormat locFormat = new SimpleDateFormat(aPattern, aLocale);
		locFormat.setTimeZone(aTimeZone);

		return locFormat.format(aDate);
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
	 * Gets the string representation of time with the short format
	 *
	 * @param aDate Date to be converted
	 * @param aTimeZone to be used
	 * @param aLocale to be used
	 * @return the string representation of time
	 */
	public static String formatShortTime(Date aDate, TimeZone aTimeZone, Locale aLocale) {
		return formatDateTime(aDate, SHORT_TIME_FORMAT, aTimeZone, aLocale);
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
		SimpleDateFormat locFormat = new SimpleDateFormat(SHORT_DATE_FORMAT, aLocale);
		locFormat.setTimeZone(aTimeZone);

		try {
			Date shortDate = locFormat.parse(aValue);
			return shortDate;
		}
		catch (ParseException ex) {
			return null;
		}
	}

	/**
	 * Converts the value to Long
	 *
	 * @param aValue the value
	 * @return the Long value
	 */
	public static Long convertToLong(Object aValue) {
		if (aValue instanceof Number) {
			return ((Number) aValue).longValue();
		}
		else if (aValue instanceof String) {
			return Long.valueOf((String) aValue);
		}
		else {
			throw new IllegalArgumentException("Invalid number format [" + aValue + "]!");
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
	 * @param aIsWithdrawnUser Indicates whether the user is withdrawn
	 * @param aShowRealNameOfWithdrawnUser Indicates whether the real name is show for the withdrawn user as well
	 * @return Display name
	 */
	public static String resolveDisplayName(
			String aFirstName,
			String aLastName,
			boolean aIsWithdrawnUser,
			boolean aShowRealNameOfWithdrawnUser) {

		StringBuilder builder = new StringBuilder();
		if (aIsWithdrawnUser) {
			/* HPTASK roman.kunovsky 16.10.2018 23:53 i18n */
			builder.append("Ehemaliges Mitglied");
			if (aShowRealNameOfWithdrawnUser) {
				builder.append(" (");
				builder.append(concatenateValues(aFirstName, aLastName));
				builder.append(")");
			}
		}
		else {
			builder.append(concatenateValues(aFirstName, aLastName));
		}

		String displayName = builder.toString();
		return StringUtils.isNotEmpty(displayName) ? displayName : null;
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
	 * @param aValues Values
	 * @return final string
	 */
	public static String concatenateValues(String... aValues) {
		if (aValues == null || aValues.length == 0) {
			return null;
		}
		String values = Stream.of(aValues).filter(Objects::nonNull).map(String::trim).collect(Collectors.joining(" "));

		return values;
	}

	/**
	 * Resolves the week from the date
	 *
	 * @param aDate the date
	 * @param aTimeZone the time zone
	 * @param aLocale the locale
	 * @return the week
	 */
	public static int resolveWeek(Date aDate, TimeZone aTimeZone, Locale aLocale) {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aTimeZone, aLocale);
		calendar.setTime(aDate);
		int week = calendar.get(Calendar.WEEK_OF_YEAR);

		return week;
	}

	/**
	 * /** Integer sum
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
	 * Integer sum
	 *
	 * @param aValues Array of integer values to sum
	 * @return Integer, or null if both parameter are null
	 */
	public static Long sumIntegers(final Long... aValues) {
		if (aValues == null) {
			throw new IllegalArgumentException("Array of long values is not specified [null]");
		}

		Long locResult = null;
		for (Long locValue : aValues) {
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
	 * @param aValues Array of values to sum
	 * @return the sum
	 */
	public static BigDecimal sumBigDecimals(final BigDecimal... aValues) {
		if (aValues == null) {
			throw new IllegalArgumentException("Array of BigDecimal values is not specified [null]");
		}

		BigDecimal result = null;
		for (BigDecimal value : aValues) {
			if (value != null) {
				if (result == null) {
					result = value;
				}
				else {
					result = result.add(value);
				}
			}
		}
		return result;
	}

	/**
	 * /** Integer subtract
	 *
	 * @param aValues Array of integer values to sum
	 * @return Integer, or null if both parameter are null
	 */
	public static Integer subtractIntegers(final Integer... aValues) {
		if (aValues == null) {
			throw new IllegalArgumentException("Array of integer values is not specified [null]");
		}

		Integer result = null;
		boolean isFirst = true;
		for (Integer value : aValues) {
			if (value != null) {
				if (result == null) {
					result = value;
				}
				else {
					result = result - value;
				}
			}
			else {
				if (isFirst) {
					result = 0;
				}
			}
			isFirst = false;
		}
		return result;
	}

	/**
	 * Gets minimal value
	 *
	 * @param aValues array of values
	 * @param <T> parameter
	 * @return min value
	 */
	@SafeVarargs
	public static <T extends Comparable<T>> T getMinimalValue(final T... aValues) {
		if (aValues == null) {
			throw new IllegalArgumentException("Array of values is not specified [null]");
		}

		T maxValue = Stream.of(aValues).filter(Objects::nonNull).min(Comparator.naturalOrder()).orElse(null);
		return maxValue;
	}

	/**
	 * Gets maximal value
	 *
	 * @param aValues array of values
	 * @param <T> parameter
	 * @return max value
	 */
	@SafeVarargs
	public static <T extends Comparable<T>> T getMaximalValue(final T... aValues) {
		if (aValues == null) {
			throw new IllegalArgumentException("Array of values is not specified [null]");
		}

		T minValue = Stream.of(aValues).filter(Objects::nonNull).max(Comparator.naturalOrder()).orElse(null);
		return minValue;
	}

	/**
	 * Multiplies BigDecimals
	 *
	 * @param aValue Value
	 * @param aMultiplicand Multiplicand
	 * @param aScale Scale
	 * @param aIsMultiplicandPercentage Indicates whether multiplicand represents percentage
	 * @return the value
	 */
	public static BigDecimal multiplyBigDecimals(BigDecimal aValue, BigDecimal aMultiplicand, int aScale, boolean aIsMultiplicandPercentage) {
		if ((aValue == null) || (aMultiplicand == null)) {
			return null;
		}

		BigDecimal value = aValue.multiply(aMultiplicand);
		if (aIsMultiplicandPercentage) {
			value = value.divide(new BigDecimal(100), aScale, RoundingMode.HALF_UP);
		}

		return value;
	}

	/**
	 * Divides a BigDecimal object with an Integer divisor
	 *
	 * @param aDivident Divident
	 * @param aDivisor Divisor
	 * @param aScale Scale
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideIntegers(Integer aDivident, Integer aDivisor, int aScale) {
		if (aDivisor == null || aDivident == null) {
			return null;
		}
		else {
			BigDecimal locBigDecimalDivident = new BigDecimal(aDivident);
			BigDecimal locBigDecimalDivisor = new BigDecimal(aDivisor);
			return divideBigDecimals(locBigDecimalDivident, locBigDecimalDivisor, aScale);
		}
	}

	/**
	 * Divides a BigDecimal object with an Integer divisor
	 *
	 * @param aDivident Divident
	 * @param aDivisor Divisor
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideIntegersAsPercentage(Integer aDivident, Integer aDivisor) {
		if (aDivisor == null || aDivident == null) {
			return null;
		}
		else {
			BigDecimal locBigDecimalDivident = new BigDecimal(aDivident * 100);
			BigDecimal locBigDecimalDivisor = new BigDecimal(aDivisor);
			return divideBigDecimals(locBigDecimalDivident, locBigDecimalDivisor, 2);
		}
	}

	/**
	 * Divides a BigDecimal object with an Integer divisor
	 *
	 * @param aDivident Divident
	 * @param aDivisor Divisor
	 * @param aScale Scale
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideBigDecimals(BigDecimal aDivident, Integer aDivisor, int aScale) {
		if (aDivisor == null || aDivident == null) {
			return null;
		}
		else {
			BigDecimal locBigDecimalDivisor = new BigDecimal(aDivisor);
			return divideBigDecimals(aDivident, locBigDecimalDivisor, aScale);
		}
	}

	/**
	 * Divides a BigDecimal object with an Integer divisor
	 *
	 * @param aDivident Divident
	 * @param aDivisor Divisor
	 * @param aScale Scale
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideBigDecimals(BigDecimal aDivident, BigDecimal aDivisor, int aScale) {
		if (aDivisor == null || aDivident == null) {
			return null;
		}
		else {
			if (aDivisor.compareTo(BigDecimal.ZERO) == 0) {
				return null;
			}
			return aDivident.divide(aDivisor, aScale, RoundingMode.HALF_UP);
		}
	}

	/**
	 * Formats a number using export-default format [#0.00] and default locale
	 *
	 * @param aNumber number to format
	 * @return formatted number string
	 */
	public static String formatNumberForExport(Number aNumber) {
		return BCsFormatUtils.formatNumber(aNumber, DEFAULT_DECIMAL_FORMAT, BCsCommonConsts.DEFAULT_LOCALE);
	}

	/**
	 * Formats a number using a format of [#,##0.00] and default locale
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
	 * Convenience method for string joining
	 *
	 * @param aSeparator separator string
	 * @param aValues values to be joined
	 * @return joined values
	 */
	public static String joinStrings(String aSeparator, String... aValues) {
		return StringUtils.join(aValues, aSeparator);
	}

	/**
	 * Check if the value has changed and call the setter i
	 *
	 * @param aNewValue new value
	 * @param aOldValue old value
	 * @param aSetter setter
	 * @param aIsChangedDefaultValue is changed
	 * @param <T> t
	 * @return true if value is changed or the passed default value
	 */
	public static <T> boolean updateValue(T aNewValue, T aOldValue, Consumer<T> aSetter, boolean aIsChangedDefaultValue) {
		if (resolveValueChanged(aNewValue, aOldValue, true)) {
			aSetter.accept(aNewValue);
			return true;
		}
		return aIsChangedDefaultValue;
	}

	/**
	 * Resolves if value is changed
	 *
	 * @param <T> the data type
	 * @param aNewValue new value
	 * @param aOldValue old value
	 * @param aRequireExactMatch if true exact match is required to detect change (e.g empty string vs null)
	 * @return true, if the value was changed
	 */
	public static <T> boolean resolveValueChanged(T aNewValue, T aOldValue, boolean aRequireExactMatch) {
		if (!BCsObjectUtils.objectsEqual(aNewValue, aOldValue)) {
			/* Special cases for comparison BigDecimals and Strings and Collections */
			if ((aNewValue instanceof BigDecimal) && (aOldValue instanceof BigDecimal)) {
				if (!aRequireExactMatch && bigDecimalsEqual((BigDecimal) aNewValue, (BigDecimal) aOldValue)) {
					return false;
				}
			}
			else if (((aNewValue instanceof String) || (aNewValue == null)) && ((aOldValue instanceof String) || (aOldValue == null))) {
				if (!aRequireExactMatch && StringUtils.isEmpty((String) aNewValue) && StringUtils.isEmpty((String) aOldValue)) {
					return false;
				}
			}
			else if ((aNewValue instanceof Collection) && (aOldValue instanceof Collection)) {
				if (CollectionUtils.isEqualCollection((Collection<?>) aNewValue, (Collection<?>) aOldValue)) {
					return false;
				}
			}

			return true;
		}
		else {
			return false;
		}
	}

	/**
	 * Converts minutes count to normalized string
	 *
	 * @param aMinutes minutes
	 * @return normalized string
	 */
	public static String convertMinutesToString(Integer aMinutes) {

		if (aMinutes == null) {
			return null;
		}

		Integer hours = aMinutes / 60;
		Integer minutes = aMinutes % 60;

		NumberFormat formatter = new DecimalFormat("00");

		String result = formatter.format(hours) + ":" + formatter.format(minutes);
		return result;
	}

	/**
	 * Converts normalized string to minutes
	 *
	 * @param aTimeString normalized string
	 * @return minutes
	 */
	public static Integer convertStringToMinutes(String aTimeString) {
		if (aTimeString == null) {
			return null;
		}

		String[] values = aTimeString.split(":");
		if (values.length != 2 || !NumberUtils.isCreatable(values[0]) || !NumberUtils.isCreatable(values[1])) {
			throw new InvalidParameterException("Invalid time string format!");
		}

		int hours = Integer.parseInt(values[0]);
		int minutes = Integer.parseInt(values[1]);

		Integer result = hours * 60 + minutes;
		return result;
	}

	/**
	 * Creates text snippet
	 *
	 * @param aText original text
	 * @param aLength maximal length of the snippet
	 * @return text snippet
	 */
	public static String createTextSnippet(String aText, Integer aLength) {
		if (StringUtils.isEmpty(aText) || aText.length() <= aLength) {
			return aText;
		}

		int pos = aText.lastIndexOf(" ", aLength - 3);
		if (pos < 0) {
			return aText.substring(0, aLength);
		}
		return aText.substring(0, pos) + "...";

	}

	/**
	 * Validates a field value
	 *
	 * @param <T> The data type
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevel Permission level
	 * @param aFieldName Name of the field
	 * @return exception to be raised/ignored
	 */
	public static <T> BCxInvalidDataException validateValueNotThrowing(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			BCnPermissionLevel aFieldModificationPermissionLevel,
			String aFieldName) {

		if ((aNewValue == null) && (aRequired)) {
			return new BCxInvalidDataException("The \"" + aFieldName + "\" is mandatory field!");
		}

		if (!BCnPermissionLevel.ENABLED.equals(aFieldModificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewValue, aOldValue)) {
				/* Special cases for comparison BigDecimals and Strings */
				if ((aNewValue instanceof BigDecimal) && (aOldValue instanceof BigDecimal)) {
					BigDecimal newBigDecimalValue = (BigDecimal) aNewValue;
					BigDecimal oldBigDecimalValue = (BigDecimal) aOldValue;

					if (newBigDecimalValue.compareTo(oldBigDecimalValue) == 0) {
						return null;
					}
				}
				else if (((aNewValue instanceof String) || (aNewValue == null)) && ((aOldValue instanceof String) || (aOldValue == null))) {
					String newStringValue = (String) aNewValue;
					String oldStringValue = (String) aOldValue;

					if (StringUtils.isEmpty(newStringValue) && StringUtils.isEmpty(oldStringValue)) {
						return null;
					}
				}

				return new BCxInvalidDataException("The \"" + aFieldName + "\" can't be modified!");
			}
		}

		return null;
	}

	/**
	 * Validates a field value
	 *
	 * @param <T> The data type
	 * @param aNewValue New value
	 * @param aOldValue Old value
	 * @param aRequired Indicates whether the field is mandatory
	 * @param aFieldModificationPermissionLevel Permission level
	 * @param aFieldName Name of the field
	 */
	public static <T> void validateValue(
			T aNewValue,
			T aOldValue,
			boolean aRequired,
			BCnPermissionLevel aFieldModificationPermissionLevel,
			String aFieldName) {

		BCxInvalidDataException exception = validateValueNotThrowing(
				aNewValue,
				aOldValue,
				aRequired,
				aFieldModificationPermissionLevel,
				aFieldName);
		if (exception != null) {
			throw exception;
		}

	}

	/**
	 * Resolves data change date
	 *
	 * @param aCreatedDate created date
	 * @param aChangeDate change date
	 * @return actual article change date
	 */
	public static Date resolveDataChangeDate(Date aCreatedDate, Date aChangeDate) {
		return aChangeDate != null && aChangeDate.after(aCreatedDate) ? aChangeDate : aCreatedDate;
	}

	/**
	 * Creates regex from string containing wildcards
	 *
	 * @param aString string
	 * @return regex
	 */
	public static String createRegexFromString(String aString) {
		StringBuilder out = new StringBuilder("^");
		for (int i = 0; i < aString.length(); ++i) {
			final char c = aString.charAt(i);
			switch (c) {
			case '*':
				out.append(".*");
				break;
			case '?':
				out.append('.');
				break;
			case '.':
				out.append("\\.");
				break;
			case '\\':
				out.append("\\\\");
				break;
			default:
				out.append(c);
			}
		}
		out.append('$');
		return out.toString();
	}

	/**
	 * Resolves min value
	 *
	 * @param <T> the type of the value
	 * @param aValues values
	 * @return min value
	 */
	@SafeVarargs
	public static <T extends Comparable<T>> T resolveMinValue(T... aValues) {
		if (aValues == null) {
			return null;
		}
		T minValue = Stream.of(aValues).filter(Objects::nonNull).min(Comparable::compareTo).orElse(null);
		return minValue;
	}

	/**
	 * Resolves max value
	 *
	 * @param <T> the type of the value
	 * @param aValues values
	 * @return max value
	 */
	@SafeVarargs
	public static <T extends Comparable<T>> T resolveMaxValue(T... aValues) {
		if (aValues == null) {
			return null;
		}
		T maxValue = Stream.of(aValues).filter(Objects::nonNull).max(Comparable::compareTo).orElse(null);
		return maxValue;
	}

	/**
	 * Resolve date range intersection
	 *
	 * @param aDateRange date range
	 * @param aOtherDateRange other date range
	 * @return intersection
	 */
	public static BCcDateRange resolveIntersection(BCcDateRange aDateRange, BCcDateRange aOtherDateRange) {

		Date startDate = BCsCommonUtils.resolveMaxValue(aDateRange.getStartDate(), aOtherDateRange.getStartDate());
		Date endDate = BCsCommonUtils.resolveMinValue(aDateRange.getEndDate(), aOtherDateRange.getEndDate());

		if (startDate != null && endDate != null) {
			if (startDate.after(endDate)) {
				return null;
			}
		}
		return BCcDateRange.of(startDate, endDate);
	}

	/**
	 * Resolve if date in date range
	 *
	 * @param aDateRange date range
	 * @param aDate date
	 * @return is in range
	 */
	public static boolean resolveIsInDateRange(BCcDateRange aDateRange, Date aDate) {
		if (aDateRange == null || aDate == null) {
			return true;
		}

		if (aDateRange.getStartDate() != null && aDateRange.getStartDate().compareTo(aDate) > 0) {
			return false;
		}
		if (aDateRange.getEndDate() != null && aDateRange.getEndDate().compareTo(aDate) < 0) {
			return false;
		}

		return true;
	}

	/**
	 * Normalizes the "valid since" date (time = beginning of the day)
	 *
	 * @param aValidSince the valid since
	 * @return normalized date
	 */
	public static Date normalizeValidSince(Date aValidSince) {

		Date normalizedValidSince = BCsDateTimeUtils.resolveStartOfDay(
				aValidSince,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		return normalizedValidSince;
	}

	/**
	 * Normalizes the "valid since" date (time = beginning of the day)
	 *
	 * @param aValidSince the valid since
	 * @param aDayOffset number of days to add
	 * @return normalized date
	 */
	public static Date normalizeValidSince(Date aValidSince, Integer aDayOffset) {
		if (aDayOffset == null || aDayOffset == 0) {
			return normalizeValidSince(aValidSince);
		}

		Calendar calendar = Calendar.getInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.setTime(aValidSince);
		calendar.add(Calendar.DAY_OF_MONTH, aDayOffset);

		return normalizeValidSince(calendar.getTime());
	}

	/**
	 * Normalizes the "valid since" date (time = beginning of the day)
	 *
	 * @param aValidSince the valid since
	 * @return normalized date
	 */
	public static Date normalizeValidSince(LocalDate aValidSince) {

		if (aValidSince == null) {
			return null;
		}

		ZonedDateTime zonedDateTime = aValidSince.atStartOfDay(LocaleContextHolder.getTimeZone().toZoneId());
		Date validSince = Date.from(zonedDateTime.toInstant());
		return normalizeValidSince(validSince);
	}

	/**
	 * Normalizes the "valid until" date (time = end of the day)
	 *
	 * @param aValidUntil the valid until
	 * @return normalized date
	 */
	public static Date normalizeValidUntil(Date aValidUntil) {

		Date normalizedValidUntil = BCsDateTimeUtils.resolveEndOfDay(
				aValidUntil,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		return normalizedValidUntil;
	}

	/**
	 * Normalizes the "valid until" date (time = beginning of the day)
	 *
	 * @param aValidUntil the valid until
	 * @param aDayOffset number of days to add
	 * @return normalized date
	 */
	public static Date normalizeValidUntil(Date aValidUntil, Integer aDayOffset) {
		if (aDayOffset == null || aDayOffset == 0) {
			return normalizeValidUntil(aValidUntil);
		}

		Calendar calendar = Calendar.getInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.setTime(aValidUntil);
		calendar.add(Calendar.DAY_OF_MONTH, aDayOffset);

		return normalizeValidUntil(calendar.getTime());
	}

	/**
	 * Normalizes the "valid until" date (time = end of the day)
	 *
	 * @param aValidUntil the valid until
	 * @return normalized date
	 */
	public static Date normalizeValidUntil(LocalDate aValidUntil) {

		if (aValidUntil == null) {
			return null;
		}

		ZonedDateTime zonedDateTime = aValidUntil.atStartOfDay(LocaleContextHolder.getTimeZone().toZoneId());
		Date validSince = Date.from(zonedDateTime.toInstant());
		return normalizeValidUntil(validSince);
	}

	/**
	 * Resolves local date
	 *
	 * @param aDate date
	 * @return local date in current timezone
	 */
	public static LocalDate resolveLocalDate(Date aDate) {
		if (aDate == null) {
			return null;
		}
		return aDate.toInstant()
				.atZone(LocaleContextHolder.getTimeZone().toZoneId())
				.toLocalDate();
	}

	/**
	 * Resolves server info
	 *
	 * @return server info
	 */
	public static String resolveServerInfo() {
		String serverInfo;

		try {
			InetAddress inetAddress;
			inetAddress = InetAddress.getLocalHost();
			serverInfo = String.format("ip=[%s] host_name=[%s]", inetAddress.getHostAddress(), inetAddress.getHostName());
		}
		catch (UnknownHostException ex) {
			serverInfo = "UnknownHost";
		}

		return serverInfo;
	}

	/**
	 * Resolves correct locale for the department
	 *
	 * @param aLocale locale
	 * @param aDepartment department
	 * @return mandant locale
	 */
	public static Locale resolveLocale(Locale aLocale, BCnDepartment aDepartment) {

		String variant = aDepartment != null ? aDepartment.getItemCode() : "";

		if (BCsObjectUtils.objectsEqual(aLocale.getVariant(), variant, true)) {
			return aLocale;
		}

		return new Locale(aLocale.getLanguage(), aLocale.getCountry(), variant);
	}
}
