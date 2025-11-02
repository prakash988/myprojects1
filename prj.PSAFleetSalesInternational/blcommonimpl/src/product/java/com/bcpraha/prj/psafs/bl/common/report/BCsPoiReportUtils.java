package com.bcpraha.prj.psafs.bl.common.report;

import java.util.Calendar;
import java.util.Date;

import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;

/**
 * <p>
 * Title: {@link BCsPoiReportUtils}
 * </p>
 * <p>
 * Description: Poi report utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 10. 7. 2017 9:59:42
 */
public final class BCsPoiReportUtils {

	/**
	 * @param aValidUntil valid until
	 * @return valid until with 0 seconds and 0 milliseconds
	 */
	public static Date normalizeValidUntil(Date aValidUntil) {
		if (aValidUntil == null) {
			return null;
		}
		Calendar locCalendar = BCsCalendarUtils.getCalendarInstance(BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
		locCalendar.setTime(aValidUntil);
		locCalendar.set(Calendar.SECOND, 0);
		locCalendar.set(Calendar.MILLISECOND, 0);
		return locCalendar.getTime();
	}
}
