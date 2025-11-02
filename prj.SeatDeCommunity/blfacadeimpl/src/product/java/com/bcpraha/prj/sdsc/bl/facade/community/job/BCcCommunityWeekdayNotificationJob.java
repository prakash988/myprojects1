package com.bcpraha.prj.sdsc.bl.facade.community.job;

import java.util.Calendar;
import java.util.Date;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;

/**
 * <p>
 * Title: {@link BCcCommunityWeekdayNotificationJob}
 * </p>
 * <p>
 * Description: Community weekday notification job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.02.2018 8:54
 */
@Service
public class BCcCommunityWeekdayNotificationJob extends BCcCommunityNotificationJob {

	@Override
	protected void executeJob() {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.add(Calendar.DATE, -1);

		int endDay = calendar.get(Calendar.DAY_OF_WEEK);
		Date endDate = BCsDateTimeUtils.getEndOfDay(calendar);

		if (endDay == Calendar.SUNDAY) {
			calendar.add(Calendar.DATE, -2);
		}
		Date startDate = BCsDateTimeUtils.getStartOfDay(calendar);

		notifyForumTopicArticlesChanges(startDate, endDate);
	}

	@Override
	protected String getJobName() {
		return "Notification job executed on every weekdays";
	}
}
