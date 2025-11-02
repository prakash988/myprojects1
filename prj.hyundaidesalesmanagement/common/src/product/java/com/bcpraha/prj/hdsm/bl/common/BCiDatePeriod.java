package com.bcpraha.prj.hdsm.bl.common;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiDatePeriod}
 * </p>
 * <p>
 * Description: Date period
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 10/8/2019 3:56 PM
 */
public interface BCiDatePeriod {
	/**
	 * @return get period begin date. Can be {@code null}.
	 */
	Date getBegin();

	/**
	 * @return get period end date. Can be {@code null}.
	 */
	Date getEnd();

	/**
	 * Check if datum is in period
	 *
	 * @param aDatum datum to check
	 * @return <b>True</b> if is in period, otherwise <b>false</b>
	 */
	default boolean isInPeriod(Date aDatum) {
		Date begin = getBegin();
		Date end = getEnd();
		return ((begin != null && begin.before(aDatum)) && (end == null || (end.after(aDatum))));
	}

	/**
	 * In open period is tested date also in case when begin, end is null;
	 * @param aDatum tested date
	 * @return {@code true} if date is in period, otherwise {@code false}
	 */
	default boolean isInOpenPeriod(Date aDatum) {
		Date begin = getBegin();
		Date end = getEnd();

		if (begin != null && aDatum.before(begin)) {
			return false;
		}

		if (end != null && aDatum.after(end)) {
			return false;
		}

		return true;
	}

	/**
	 * @param aJahr a year
	 * @return {@code true} if period is at least one day in the year, else return {@code false}
	 */
	default boolean isPeriodAtLeastOneDayInYear(int aJahr) {
		Date startOfYear = BCsCommonUtils.getStartOfYear(aJahr);
		Date endOfYear = BCsCommonUtils.getEndOfYear(aJahr);

		Date begin = getBegin();
		Date end = getEnd();

		// (begin <= 31.12.2019) AND (end ist leer OR (end >= 1.1.2019) AND (begin <= end))
		return (begin != null && begin.before(endOfYear)) && (end == null || (end.after(startOfYear) && begin.before(end)));
	}

}
