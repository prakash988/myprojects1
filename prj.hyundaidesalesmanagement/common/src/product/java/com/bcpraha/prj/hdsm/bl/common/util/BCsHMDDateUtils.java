package com.bcpraha.prj.hdsm.bl.common.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.time.DateUtils;

import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;

/**
 * <p>
 * Title: {@link BCsHMDDateUtils}
 * </p>
 * <p>
 * Description: Implementation of date utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev$
 * @date 14.4.2011 12:33:34
 */
/* LPTASK ladislav.nagy 25.04.2020 21:16  Move code from BCsSDPDateUtils and BCsHMDDateUtils to a library */
public class BCsHMDDateUtils extends BCsDateUtils {

	/**
	 * Constant used for representation of the future (e.g. in preselection the system uses in
	 * comparisons end of the action or this fictional future date)
	 */
	public static final Date MAX_DATE = BCsDateUtils.resolveDate("31.12.2200");

	/**
	 * Constant used for representation of the past
	 */
	public static final Date MIN_DATE = BCsDateUtils.resolveDate("01.01.1900");

	/**
	 * @param aDate date to be changed
	 * @return the same date as in parameter with time 23:59:59,999
	 */
	public static Date getDateEndOfDay(Date aDate) {
		Date end = BCsHMDDateUtils.setHours(aDate, 23);
		end = BCsHMDDateUtils.setMinutes(end, 59);
		end = BCsHMDDateUtils.setSeconds(end, 59);
		end = BCsHMDDateUtils.setMilliseconds(end, 0);

		end = BCsHMDDateUtils.round(end, Calendar.SECOND);

		return end;
	}

	/**
	 * @param aDate date to be changed
	 * @return the same date as in parameter with time 00:00:00,000
	 */
	public static Date getDateStartOfDay(Date aDate) {
		Date end = BCsHMDDateUtils.setHours(aDate, 0);
		end = BCsHMDDateUtils.setMinutes(end, 0);
		end = BCsHMDDateUtils.setSeconds(end, 0);
		end = BCsHMDDateUtils.setMilliseconds(end, 0);

		end = BCsHMDDateUtils.round(end, Calendar.SECOND);

		return end;
	}

	/**
	 * @param aDate date
	 * @return aDate if not null, {@link BCsHMDDateUtils#MAX_DATE} otherwise
	 */
	public static Date getMaxDateIfNull(final Date aDate) {
		if (aDate == null) {
			return MAX_DATE;
		}

		return aDate;
	}

	/**
	 * @param aDate date
	 * @return aDate if not null, {@link BCsHMDDateUtils#MIN_DATE} otherwise
	 */
	public static Date getMinDateIfNull(final Date aDate) {
		if (aDate == null) {
			return MIN_DATE;
		}

		return aDate;
	}

	/**
	 * @param aDate array of dates
	 * @return minimal date from the given dates, <code>null</code> if the array is empty
	 */
	public static Date resolveMinDate(final Date... aDate) {
		if (aDate == null || aDate.length == 0) {
			return null;
		}

		Date minDate = aDate[0];

		for (Date date : aDate) {
			if (date.compareTo(minDate) < 0) {
				minDate = date;
			}
		}

		return minDate;
	}

	/**
	 * @param aDate array of dates
	 * @return minimal date from the given dates, <code>null</code> if the array is empty
	 */
	public static Date resolveMaxDate(final Date... aDate) {
		if (aDate == null || aDate.length == 0) {
			return null;
		}

		Date maxDate = aDate[0];

		for (Date date : aDate) {
			if (date.compareTo(maxDate) > 0) {
				maxDate = date;
			}
		}

		return maxDate;
	}

	/**
	 * @param aDate date to be analyzed
	 * @param aCalendarField calendar field
	 * @return field of the date
	 * @see Calendar#YEAR
	 * @see Calendar#MONTH
	 */
	public static int resolveCalendarField(final Date aDate, final int aCalendarField) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aDate);
		return calendar.get(aCalendarField);
	}

	/**
	 * This method calculates difference between two dates. Even if you use two dates without time, take care about time shift (+/- 1 hr) that might cause a problem.
	 * @param aDate1 date 1
	 * @param aDate2 date 2
	 * @param aRoundingMode rounding mode
	 * @return count of days between two dates
	 */
	public static Long getDayDifferenceBetweenDates(final Date aDate1, final Date aDate2, final RoundingMode aRoundingMode) {
		BigDecimal d1 = new BigDecimal(aDate1.getTime());
		BigDecimal d2 = new BigDecimal(aDate2.getTime());

		return d1.subtract(d2).divide(new BigDecimal(DateUtils.MILLIS_PER_DAY), aRoundingMode).longValue();
	}

	/**
	 * @param aStartDate start date
	 * @param aEndDate end date
	 * @return list of years between the given dates
	 */
	public static List<Integer> getYearsBetweenDates(final Date aStartDate, final Date aEndDate) {
		if (aStartDate == null || aEndDate == null || aStartDate.after(aEndDate)) {
			throw BCsExceptionFactory.illegalArgumentException("Unsupported arguments.", null);
		}

		List<Integer> result = new ArrayList<Integer>();

		Calendar startDateStartOfYear = Calendar.getInstance();
		startDateStartOfYear.setTime(aStartDate);
		int year = startDateStartOfYear.get(Calendar.YEAR);
		startDateStartOfYear.set(year, 0, 1, 0, 0);

		Calendar endDateStartOfYear = Calendar.getInstance();
		endDateStartOfYear.setTime(aEndDate);
		year = startDateStartOfYear.get(Calendar.YEAR);
		startDateStartOfYear.set(year, 0, 1, 0, 0);

		while (startDateStartOfYear.before(endDateStartOfYear)) {
			year = startDateStartOfYear.get(Calendar.YEAR);
			result.add(year);

			startDateStartOfYear.set(Calendar.YEAR, year + 1);
		}

		return result;
	}

	/**
	 * @param aDate date of the resulting start month date
	 * @return start of the month
	 */
	public static Date getDateStartOfMonth(final Date aDate) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aDate);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);

		return calendar.getTime();
	}

	/**
	 * @param aDate date of the resulting start quarter date
	 * @return start of the quarter
	 */
	public static Date getDateStartOfQuarter(final Date aDate) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aDate);
		calendar.set(
				Calendar.MONTH,
				(calendar.get(Calendar.MONTH) / 3) * 3);  // <count of quarters that are over> * 3;   0=Janury, 1= February, ...
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);

		return calendar.getTime();
	}

	/**
	 * @param aDate date of the resulting start year date
	 * @return start of the year
	 */
	public static Date getDateStartOfYear(final Date aDate) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aDate);
		calendar.set(Calendar.MONTH, 0);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);

		return calendar.getTime();
	}

	/**
	 * @return start of the current year (e.g. 1.1.2019 00:00:000)
	 */
	public static Date getDateStartOfTheCurrentYear() {
		return getDateStartOfYear(getCurrentDateWithoutTime());
	}

	/**
	 * @param aDate date of the resulting end month date
	 * @return end of the month
	 */
	public static Date getDateEndOfMonth(final Date aDate) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aDate);
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		calendar.set(Calendar.MONTH, BCsHMDDateUtils.resolveCalendarField(aDate, Calendar.MONTH) + 1);

		return BCsHMDDateUtils.addMilliseconds(calendar.getTime(), -1);
	}

	/**
	 * @param aDate date of the resulting end month date
	 * @return end of the month
	 */
	public static Date getDateEndOfQuarter(final Date aDate) {
		Date start = getDateStartOfQuarter(aDate);

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(start);

		calendar.add(Calendar.MONTH, 3);
		calendar.add(Calendar.MILLISECOND, -1);
		return calendar.getTime();
	}

	/**
	 * @param aDate date of the resulting end year date
	 * @return end of the year
	 */
	public static Date getDateEndOfYear(final Date aDate) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aDate);
		calendar.set(Calendar.MONTH, 11); // 11 = December
		calendar.set(Calendar.DAY_OF_MONTH, 31);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);

		calendar.add(Calendar.DAY_OF_MONTH, 1);
		calendar.add(Calendar.MILLISECOND, -1);
		return calendar.getTime();
	}

	/**
	 * @return end of the current year (e.g. 31.12.2019 23:59:999)
	 */
	public static Date getDateEndOfTheCurrentYearWithTime() {
		return getDateEndOfYear(getCurrentDateWithoutTime());
	}

	/**
	 * @param aYear year
	 * @return first date of the year given by the parameter (e.g. 1.1.2020)
	 */
	public static Date getFirstDateOfYear(int aYear) {
		return resolveDate(1, 1, aYear);
	}

	/**
	 * @param aYear year
	 * @return last date of the year given by the parameter (e.g. 31.12.2020)
	 */
	public static Date getLastDateOfYear(int aYear) {
		return resolveDate(31, 12, aYear);
	}

	/**
	 * @param aDay day
	 * @param aMonth month
	 * @param aYear year
	 * @return date with the given day/month/year (hours, minutes and seconds are adjusted to zero); warning: milliseconds can be non-null -
	 * 		in some cases this is not what you want
	 */
	public static Date resolveDate(final Integer aDay, final Integer aMonth, final Integer aYear) {
		Calendar c = Calendar.getInstance();
		c.set(aYear, aMonth - 1, aDay, 0, 0, 0);
		c.set(Calendar.MILLISECOND, 0);

		return c.getTime();
	}

	/**
	 * @return the current date without time
	 */
	public static Date getCurrentDateWithoutTime() {
		return DateUtils.truncate(Calendar.getInstance().getTime(), java.util.Calendar.DAY_OF_MONTH);
	}

	public static Date getCurrentDateWithTime() {
		return Calendar.getInstance().getTime();
	}

	/**
	 * @param aDate date whose date part has to be returned
	 * @param aCalendarDatePartConstant the requested date part (e.g. Calendar.YEAR)
	 * @return Datepart without necessity to create calendar in the calling code. It throws an exception when the date is null.
	 */
	public static int getDatePart(final Date aDate, int aCalendarDatePartConstant) {
		if (aDate == null) {
			throw new IllegalArgumentException("The date must not be null.");
		}

		Calendar cal = Calendar.getInstance();
		cal.setTime(aDate);
		return cal.get(aCalendarDatePartConstant);
	}

	/**
	 * @param aDate1 first tested date
	 * @param aDate2 second tested date
	 * @param aThrowExceptionIfNull if true and at least one of the dates is null, the method throws an exception
	 * @param aCheckSameDayOfMonth if true the method tests whether the dates have a same day (e.g. 31).
	 * @param aCheckSameMonth if true the method tests whether the dates have a same month (e.g. 12)
	 * @param aCheckSameYear if true the method tests whether the dates have a same year (e.g. 2018)
	 * @return true if the requested date parts are same (e.g. same month and year). Otherwise it returns false.
	 * 		If one or both of the dates are null, it returns false as well or it throws an exception according to the parameter.
	 */
	public static boolean haveSameDateParts(
			Date aDate1,
			Date aDate2,
			boolean aCheckSameDayOfMonth,
			boolean aCheckSameMonth,
			boolean aCheckSameYear,
			boolean aThrowExceptionIfNull) {

		if (aDate1 == null || aDate2 != null) {
			if (aThrowExceptionIfNull) {
				throw new IllegalArgumentException("The date must not be null.");
			}
			else {
				return false;
			}
		}

		Calendar cal1 = Calendar.getInstance();
		cal1.setTime(aDate1);
		Calendar cal2 = Calendar.getInstance();
		cal2.setTime(aDate2);

		return ((aCheckSameDayOfMonth == false) || (cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR)))
				&& ((aCheckSameMonth == false) || (cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH)))
				&& ((aCheckSameDayOfMonth == false) || (cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH)));
	}

	/**
	 * @param aMonth values 1 - 12
	 * @return quarter number of month given by the parameter. Possible result values 1 - 4.
	 */
	public static int getQuarterOfMonth(int aMonth) {
		// integer divided by integer is always integer. Java truncates the result (e.g. 10/6 = 1)
		return ((aMonth-1) / 3) + 1;
	}

	/**
	 * @return current year (e.g. 2018).
	 */
	public static int getCurrentYear() {
		return Calendar.getInstance().get(Calendar.YEAR);
	}

	/**
	 * @return current month (e.g. 11 for November).
	 */
	public static int getCurrentQuarter() {
		return getQuarterOfMonth(getCurrentMonth());
	}


	/**
	 * @return current month (e.g. 11 for November).
	 */
	public static int getCurrentMonth() {
		return Calendar.getInstance().get(Calendar.MONTH) + 1;
	}

	/**
	 * @param aJahr year
	 * @return true if leap year, or false if not
	 */
	public static boolean isLeapYear(Integer aJahr)
	{
		Calendar c = Calendar.getInstance();
		c.set(aJahr, Calendar.MARCH, 1, 0, 0);
		c.add(Calendar.DATE, -1);
		return c.get(Calendar.DATE) == 29;
	}

	/* NPTASK ladislav.nagy 07.04.2020 23:07  Think about usage in BCcHaendlerDAO.createHaendlerNeuwagenAktivAndJvzDefinedCriteria */
	/**
	 * @param aDate date that has to be checked whether it is in the time interval given by the other parameters
	 * @param aMinDate begin of the date interval. Null means "no min. limit".
	 * @param aMaxDate end of the date interval. Null means "no max. limit".
	 * @return true if the given date is in the given time period
	 */
	public static boolean isDateInDateIntervalSafe(Date aDate, Date aMinDate, Date aMaxDate) {
		return (aMinDate == null || aDate.getTime() >= aMinDate.getTime()) && (aMaxDate == null
				|| aDate.getTime() <= aMaxDate.getTime());
	}

	/**
	 * @param month number of month
	 * @return name of month by id
	 */
	public static String theMonth(int month){
		String[] monthNames = { BCnMonat.JANUAR.getText(),
				BCnMonat.FEBRUAR.getText(),
				BCnMonat.MAERZ.getText(),
				BCnMonat.APRIL.getText(),
				BCnMonat.MAI.getText(),
				BCnMonat.JUNI.getText(),
				BCnMonat.JULI.getText(),
				BCnMonat.AUGUST.getText(),
				BCnMonat.SEPTEMBER.getText(),
				BCnMonat.OKTOBER.getText(),
				BCnMonat.NOVEMBER.getText(),
				BCnMonat.DEZEMBER.getText()};
		return monthNames[month];
	}

	public static int getYearSharedByTwoDates (Date aDate1, Date aDate2) {
		int year1 = BCsHMDDateUtils.getDatePart(aDate1, Calendar.YEAR);
		int year2 = BCsHMDDateUtils.getDatePart(aDate2, Calendar.YEAR);

		if (year1 != year2) {
			throw BCsExceptionFactory.illegalArgumentException("Begin and end of Ausnahmegenehmigung period must be in the same year.", null);
		}

		return year1;
	}

	public static LocalDate convertToLocalDateViaInstant(Date dateToConvert) {
		return dateToConvert.toInstant()
				.atZone(ZoneId.systemDefault())
				.toLocalDate();
	}

	public static List<String> getFuture3Months(Date aDate)
	{
		List<String> months = new ArrayList<>();

		for (int i = 1; i <= 3; i++)
		{
			var date = convertToLocalDateViaInstant(aDate).plusMonths(i);
			int month = date.getMonthValue();
			var monatEnum = BCnMonat.findItemByMonatId(month);
			months.add(monatEnum.getText() + " " + date.getYear());
		}

		return months;
	}

	public static String formatToStringWithTime(Date aDate) {
		return aDate == null ? null : FORMAT_WITH_TIME.format(aDate);
	}

}
