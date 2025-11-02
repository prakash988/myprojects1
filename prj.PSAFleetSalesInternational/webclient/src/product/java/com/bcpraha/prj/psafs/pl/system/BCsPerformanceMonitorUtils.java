package com.bcpraha.prj.psafs.pl.system;

import java.util.Date;

import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;

/**
 * <p>
 * Title: {@link BCsPerformanceMonitorUtils}
 * </p>
 * <p>
 * Description: Performance monitor utils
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
 * @date 9. 1. 2017 14:50:04
 */
public class BCsPerformanceMonitorUtils {

	private static final String SEPARATOR = ";";
	private static final String SEPARATOR_REPLACEMENT = "|";
	private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss,SSS";

	/**
	 * Resolves log msg
	 *
	 * @param aRequestId Request id
	 * @param aUserName user name
	 * @param aRequestURI request URI
	 * @param aParams params
	 * @param aStartTime start date
	 * @param aEndTime end date
	 * @param aPlStartTime pl start time
	 * @return log msg
	 */
	public static String resolvePerformanceMonitorLogMsg(
			String aRequestId,
			String aUserName,
			String aRequestURI,
			String aParams,
			Long aStartTime,
			Long aEndTime,
			Long aPlStartTime) {

		Long executeTime = aEndTime - aStartTime;

		Date startDate = new Date(aStartTime);
		Date endDate = new Date(aEndTime);

		Long communicationTime = null;
		if (aPlStartTime != null) {
			communicationTime = aStartTime - aPlStartTime;
		}

		StringBuilder sb = new StringBuilder();
		sb.append(SEPARATOR);
		appendColumn(sb, aRequestId);
		appendColumn(sb, aUserName);
		appendColumn(sb, aRequestURI);
		appendColumn(sb, aParams);
		appendColumn(
				sb,
				BCsCommonUtils.formatDateTime(startDate, DATE_FORMAT, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()));
		appendColumn(
				sb,
				BCsCommonUtils.formatDateTime(endDate, DATE_FORMAT, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()));
		appendColumn(sb, executeTime);
		appendColumn(sb, communicationTime);

		return sb.toString();
	}

	private static void appendColumn(StringBuilder aStringBuilder, Object aObject) {

		if (aObject != null) {
			String column = aObject.toString();
			column = column.replace(SEPARATOR, SEPARATOR_REPLACEMENT);

			aStringBuilder.append(column);
		}

		aStringBuilder.append(SEPARATOR);
	}

}
