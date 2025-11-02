package com.bcpraha.prj.sdbp.bl.common;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsDigestUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsFormatUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCnMonth;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.context.BCsLocaleContextHolder;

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
	 * Returns count of days between two dates. Ignores time part in dates.
	 *
	 * @param aStartDate start date
	 * @param aEndDate end date
	 * @return Count of days between two dates.
	 */
	public static long daysCountBetween(Date aStartDate, Date aEndDate) {
		Date startDate = BCsCommonUtils.normalizeValidSince(aStartDate);
		Date endDate = BCsCommonUtils.normalizeValidSince(aEndDate);

		ZoneId zoneId = LocaleContextHolder.getTimeZone().toZoneId();

		ZonedDateTime startZonedDate = ZonedDateTime.ofInstant(startDate.toInstant(), zoneId);
		ZonedDateTime endZonedDate = ZonedDateTime.ofInstant(endDate.toInstant(), zoneId);

		return ChronoUnit.DAYS.between(startZonedDate, endZonedDate);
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
	 * Resolves month date range
	 *
	 * @param aMonth month
	 * @param aYear year
	 * @return month date range
	 */
	public static BCcDateRange resolveMonthDateRange(BCnMonth aMonth, int aYear) {

		Calendar calendar = Calendar.getInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.set(Calendar.YEAR, aYear);
		calendar.set(Calendar.MONTH, aMonth.getMonthCalendarNumber());

		BCsDateTimeUtils.resolveStartOfMonth(calendar);
		Date monthStartDate = calendar.getTime();

		BCsDateTimeUtils.resolveEndOfMonth(calendar);
		Date monthEndDate = calendar.getTime();

		return BCcDateRange.of(monthStartDate, monthEndDate);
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
		return concatenate(aFirstName, aLastName);
	}

	/**
	 * Resolves street and its number
	 *
	 * @param aStreet Street
	 * @param aStreetNumber Street number
	 * @return Formatted the street and the number
	 */
	public static String resolveStreetAndNumber(String aStreet, String aStreetNumber) {
		return concatenate(aStreet, aStreetNumber);
	}

	/**
	 * Parses the street string into street name and street number, if it could be done in a natural
	 * way.
	 *
	 * @param aStreetString string to be normalized
	 * @return String array of length 1 or 2. If the normalization is successful, the 1st element
	 * represents the street name and the 2nd element stands for street number. Otherwise the
	 * input string is copied into the 1st element.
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
	 * Resolves zip and city
	 *
	 * @param aZip Zip code
	 * @param aCity City
	 * @return Formatted the zip code and the city
	 */
	public static String resolveZipAndCity(String aZip, String aCity) {
		return concatenate(aZip, aCity);
	}

	/**
	 * Resolves dealer name and number
	 *
	 * @param aDealerName Dealer name
	 * @param aDealerNumber dealer number
	 * @return Dealer name and number
	 */
	public static String resolveDealerNameAndNumber(String aDealerName, String aDealerNumber) {
		if ((aDealerName == null) || (aDealerNumber == null)) {
			if (aDealerName != null) {
				return aDealerName;
			}
			if (aDealerNumber != null) {
				return aDealerNumber;
			}
			return null;
		}
		return aDealerName + " (" + aDealerNumber + ")";
	}

	/**
	 * Resolves car model code (brand + code)
	 *
	 * @param aCarBrand car brand
	 * @param aCarModelCode car model code
	 * @return Dealer name and number
	 */
	public static String resolveCarModelCode(BCnCarBrand aCarBrand, String aCarModelCode) {
		return aCarBrand.getItemCode() + "_" + aCarModelCode;
	}

	/**
	 * Resolves code and name format ("CODE / NAME")
	 *
	 * @param aCode code
	 * @param aName name
	 * @return formatted code and name
	 */
	public static String resolveCodeAndName(String aCode, String aName) {
		return concatenateValues(aCode, aName, " / ");
	}

	/**
	 * Resolves commission number and year format ("NUMBER / YEAR")
	 *
	 * @param aCommissionNumber commission number
	 * @param aCommissionYear commission year
	 * @return formatted data
	 */
	public static String resolveCommissionNumberAndYear(String aCommissionNumber, Integer aCommissionYear) {
		if (aCommissionNumber == null && aCommissionYear == null) {
			return null;
		}

		StringBuilder sb = new StringBuilder();
		if (aCommissionNumber != null) {
			sb.append(aCommissionNumber);
		}
		sb.append(" / ");
		if (aCommissionYear != null) {
			sb.append(aCommissionYear);
		}

		return sb.toString();
	}

	/**
	 * Decodes car mode code (brand+code)
	 *
	 * @param aCarModelCode car mode code (brand+code)
	 * @param aCarBrandConsumer car brand consumer
	 * @param aCarModelCodeConsumer car brand consumer
	 */
	public static void decodeCarModelCode(
			String aCarModelCode,
			Consumer<BCnCarBrand> aCarBrandConsumer,
			Consumer<String> aCarModelCodeConsumer) {

		if (StringUtils.isEmpty(aCarModelCode)) {
			return;
		}

		String[] data = StringUtils.split(aCarModelCode, "_");
		if (data.length != 2) {
			throw new IllegalArgumentException("Invalid car model code");
		}

		BCnCarBrand carBrand = BCnCarBrand.findItem(data[0]);

		aCarBrandConsumer.accept(carBrand);
		aCarModelCodeConsumer.accept(data[1]);
	}

	/**
	 * Concatenates two string values
	 *
	 * @param aValue1 the value #1
	 * @param aValue2 the value #2
	 * @return the concatenated values
	 */
	private static String concatenate(String aValue1, String aValue2) {
		if ((aValue1 == null) && (aValue2 == null)) {
			return null;
		}

		StringBuilder sb = new StringBuilder();
		if (aValue1 != null) {
			sb.append(aValue1.trim());
		}
		if (aValue2 != null) {
			if (sb.length() > 0) {
				sb.append(" ");
			}
			sb.append(aValue2.trim());
		}

		return sb.toString();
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
	 * Integer subtract
	 *
	 * @param aValues Array of integer values to sum
	 * @return Integer, or null if all parameters are null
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
					if (isFirst) {
						result = value;
					}
					else {
						result = -value;
					}
				}
				else {
					result = result - value;
				}
			}
			isFirst = false;
		}
		return result;
	}

	/**
	 * BigDecimals subtract
	 *
	 * @param aValues Array of BigDecimal values to sum
	 * @return BigDecimal, or null if all parameters are null
	 */
	public static BigDecimal subtractBigDecimals(final BigDecimal... aValues) {
		if (aValues == null) {
			throw new IllegalArgumentException("Array of integer values is not specified [null]");
		}

		BigDecimal result = null;
		boolean isFirst = true;
		for (BigDecimal value : aValues) {
			if (value != null) {
				if (result == null) {
					if (isFirst) {
						result = value;
					}
					else {
						result = BigDecimal.ZERO.subtract(value);
					}
				}
				else {
					result = result.subtract(value);
				}
			}
			isFirst = false;
		}
		return result;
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
	 * Multiplies a BigDecimal object with an Integer multiplier
	 *
	 * @param aMultiplicand multiplicand
	 * @param aMultiplier multiplier
	 * @param aScale Scale
	 * @return a BigDecimal value
	 */
	public static BigDecimal multiplyBigDecimals(BigDecimal aMultiplicand, Integer aMultiplier, int aScale) {
		if (aMultiplicand == null || aMultiplier == null) {
			return null;
		}
		else {
			BigDecimal multiplier = new BigDecimal(aMultiplier);
			return multiplier.multiply(aMultiplicand).setScale(aScale, RoundingMode.HALF_UP);
		}
	}

	/**
	 * Divides a BigDecimal object with an Integer divisor
	 *
	 * @param aDividend Dividend
	 * @param aDivisor Divisor
	 * @param aScale Scale
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideIntegers(Integer aDividend, Integer aDivisor, int aScale) {
		if (aDivisor == null || aDividend == null) {
			return null;
		}
		else {
			BigDecimal bigDecimalDividend = new BigDecimal(aDividend);
			BigDecimal bigDecimalDivisor = new BigDecimal(aDivisor);
			return divideBigDecimals(bigDecimalDividend, bigDecimalDivisor, aScale);
		}
	}

	/**
	 * Divides a BigDecimal object with an Integer divisor
	 *
	 * @param aDividend Dividend
	 * @param aDivisor Divisor
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideIntegersAsPercentage(Integer aDividend, Integer aDivisor) {
		if (aDivisor == null || aDividend == null) {
			return null;
		}
		else {
			BigDecimal bigDecimalDividend = new BigDecimal(aDividend * 100);
			BigDecimal bigDecimalDivisor = new BigDecimal(aDivisor);
			return divideBigDecimals(bigDecimalDividend, bigDecimalDivisor, 2);
		}
	}

	/**
	 * Divides a BigDecimal object with an Integer divisor
	 *
	 * @param aDividend Dividend
	 * @param aDivisor Divisor
	 * @param aScale Scale
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideBigDecimals(BigDecimal aDividend, Integer aDivisor, int aScale) {
		if (aDivisor == null || aDividend == null) {
			return null;
		}
		else {
			BigDecimal bigDecimalDivisor = new BigDecimal(aDivisor);
			return divideBigDecimals(aDividend, bigDecimalDivisor, aScale);
		}
	}

	/**
	 * Divides a BigDecimal object with an Integer divisor
	 *
	 * @param aDividend Dividend
	 * @param aDivisor Divisor
	 * @param aScale Scale
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideBigDecimals(BigDecimal aDividend, BigDecimal aDivisor, int aScale) {
		if (aDivisor == null || aDividend == null) {
			return null;
		}
		else {
			if (aDivisor.compareTo(BigDecimal.ZERO) == 0) {
				return null;
			}
			return aDividend.divide(aDivisor, aScale, RoundingMode.HALF_UP);
		}
	}

	/**
	 * Divides a BigDecimal object with a BigDecimal divisor. The result is converted to percentage
	 *
	 * @param aDividend Dividend
	 * @param aDivisor Divisor
	 * @return a BigDecimal value
	 */
	public static BigDecimal divideBigDecimalsAsPercentage(BigDecimal aDividend, BigDecimal aDivisor) {
		return divideBigDecimals(aDividend == null ? null : aDividend.multiply(new BigDecimal(100)), aDivisor, 2);
	}

	/**
	 * Divides two longs as percentage.
	 *
	 * @param aDividend the 'portion' value
	 * @param aDivisor the 'total' value
	 * @return resolved percentage as BigDecimal
	 */
	public static BigDecimal divideAsPercentage(Long aDividend, Long aDivisor) {
		if (aDividend == null || aDivisor == null) {
			return null;
		}
		// avoiding BigDecimal arithmetic (resulting com.bcpraha.prj.sdbp.pl.format is #0.00)
		long l = aDivisor == 0 ? 0 : aDividend * 10000 / aDivisor;
		double percentage = l / 100.0;
		return BigDecimal.valueOf(percentage);
	}

	/**
	 * Formats a number using export-default format [#0.00] and default locale
	 *
	 * @param aNumber number to format
	 * @return formatted number string
	 */
	public static String formatNumberForExport(Number aNumber) {
		return BCsFormatUtils.formatNumber(aNumber, DEFAULT_DECIMAL_FORMAT, BCsLocaleContextHolder.getLocale());
	}

	/**
	 * Formats a number using a format of [#,##0.00] and default locale
	 *
	 * @param aNumber number to format
	 * @return formatted number string
	 */
	public static String formatNumber(Number aNumber) {
		return BCsFormatUtils.formatNumber(aNumber, BCsLocaleContextHolder.getLocale());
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
		if (resolveValueChanged(aNewValue, aOldValue)) {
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
	 * @return true, if the value was changed
	 */
	public static <T> boolean resolveValueChanged(T aNewValue, T aOldValue) {
		if (!BCsObjectUtils.objectsEqual(aNewValue, aOldValue)) {
			/* Special cases for comparison BigDecimals and Strings */
			if ((aNewValue instanceof BigDecimal) && (aOldValue instanceof BigDecimal)) {
				BigDecimal newBigDecimalValue = (BigDecimal) aNewValue;
				BigDecimal oldBigDecimalValue = (BigDecimal) aOldValue;

				if (newBigDecimalValue.compareTo(oldBigDecimalValue) == 0) {
					return false;
				}
			}
			else if (((aNewValue instanceof String) || (aNewValue == null)) && ((aOldValue instanceof String) || (aOldValue == null))) {
				String newStringValue = (String) aNewValue;
				String oldStringValue = (String) aOldValue;

				if (StringUtils.isEmpty(newStringValue) && StringUtils.isEmpty(oldStringValue)) {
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
				/* Special cases for comparison of BigDecimals and Strings */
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
	 * Logs the method duration
	 *
	 * @param <T> Return type
	 * @param aFunction the method
	 * @param aThreshold the threshold
	 * @param aMethodName the method name
	 * @param aLogger the logger
	 * @return the method result
	 */
	public static <T> T logDuration(Supplier<T> aFunction, long aThreshold, String aMethodName, Logger aLogger) {

		long start = System.currentTimeMillis();
		try {
			return aFunction.get();
		}
		finally {
			long duration = System.currentTimeMillis() - start;
			if (duration > aThreshold) {
				aLogger.debug("The method [" + aMethodName + "] called. Duration [" + duration + "] ms");
			}
		}

	}

}
