package com.bcpraha.prj.sdbp.pl.system;

import java.util.Date;

import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.pl.to.system.BCiPerformanceMonitorLogResultItemITO;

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
 * @date 9. 1. 2017 14:50:04
 * @version $Rev$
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
				BCsCommonUtils.formatDateTime(startDate, DATE_FORMAT, LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale()));
		appendColumn(
				sb,
				BCsCommonUtils.formatDateTime(endDate, DATE_FORMAT, LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale()));
		appendColumn(sb, executeTime);
		appendColumn(sb, communicationTime);

		return sb.toString();
	}

	/**
	 * Resolves stress test log msg
	 * 
	 * @param aStressTestLogResultItemITO result item ITO
	 * @return log msg
	 */
	public static String resolvePerformanceMonitorLogMsg(BCiPerformanceMonitorLogResultItemITO aStressTestLogResultItemITO) {

		long executeTime = aStressTestLogResultItemITO.getEndTimestamp() - aStressTestLogResultItemITO.getStartTimestamp();

		Date startDate = new Date(aStressTestLogResultItemITO.getStartTimestamp());
		Date endDate = new Date(aStressTestLogResultItemITO.getEndTimestamp());

		StringBuilder sb = new StringBuilder();
		sb.append(SEPARATOR);
		appendColumn(sb, aStressTestLogResultItemITO.getRequestId());
		appendColumn(
				sb,
				BCsCommonUtils.formatDateTime(startDate, DATE_FORMAT, LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale()));
		appendColumn(
				sb,
				BCsCommonUtils.formatDateTime(endDate, DATE_FORMAT, LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale()));
		appendColumn(sb, executeTime);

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
