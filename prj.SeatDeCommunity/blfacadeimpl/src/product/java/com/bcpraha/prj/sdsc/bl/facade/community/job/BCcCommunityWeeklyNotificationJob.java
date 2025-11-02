package com.bcpraha.prj.sdsc.bl.facade.community.job;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberWeeklyNotificationMailService;

/**
 * <p>
 * Title: {@link BCcCommunityWeeklyNotificationJob}
 * </p>
 * <p>
 * Description: Community weekly notification job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 20. 12. 2016 14:41:15
 */
@Service
public class BCcCommunityWeeklyNotificationJob extends BCcCommunityNotificationJob {

	@Autowired
	private BCiMemberWeeklyNotificationMailService memberWeeklyNotificationMailService;

	@Override
	protected void executeJob() {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.add(Calendar.WEEK_OF_YEAR, -1);

		int firstDayOfWeek = calendar.getFirstDayOfWeek();
		calendar.set(Calendar.DAY_OF_WEEK, firstDayOfWeek);
		Date startDate = BCsDateTimeUtils.getStartOfDay(calendar);

		calendar.set(Calendar.DAY_OF_WEEK, (firstDayOfWeek + 7) / 7);
		Date endDate = BCsDateTimeUtils.getEndOfDay(calendar);

		notifyMembers(memberWeeklyNotificationMailService, BCnEmailNotificationType.WEEKLY, startDate, endDate);
		sendCommunityStatistics(startDate, endDate);
	}

	@Override
	protected String getJobName() {
		return "Weekly notification job";
	}
}
