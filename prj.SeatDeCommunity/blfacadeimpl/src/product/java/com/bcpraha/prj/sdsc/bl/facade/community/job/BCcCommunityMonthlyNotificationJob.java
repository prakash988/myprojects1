package com.bcpraha.prj.sdsc.bl.facade.community.job;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberMonthlyNotificationMailService;

/**
 * <p>
 * Title: {@link BCcCommunityMonthlyNotificationJob}
 * </p>
 * <p>
 * Description: The community monthly notification job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20. 12. 2016 14:44:14
 * @version $Rev$
 */
@Service
public class BCcCommunityMonthlyNotificationJob extends BCcCommunityNotificationJob {

	@Autowired
	private BCiMemberMonthlyNotificationMailService memberMonthlyNotificationMailService;

	@Override
	protected void executeJob() {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.add(Calendar.MONTH, -1);

		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		notifyMembers(memberMonthlyNotificationMailService, BCnEmailNotificationType.MONTHLY, startDate, endDate);

	}

	@Override
	protected String getJobName() {
		return "Monthly notification job";
	}
}
