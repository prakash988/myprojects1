package com.bcpraha.prj.sdsc.bl.facade.community.job;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineNotificationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberDailyNotificationMailService;
import com.bcpraha.prj.sdsc.bl.facade.prize.BCiPrizeFacade;

/**
 * <p>
 * Title: {@link BCcCommunityDailyNotificationJob}
 * </p>
 * <p>
 * Description: Daily notification job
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
 * @date 19. 12. 2016 11:13:31
 */
@Service
public class BCcCommunityDailyNotificationJob extends BCcCommunityNotificationJob {

	@Autowired
	private BCiMemberDailyNotificationMailService memberDailyNotificationMailService;

	@Autowired
	private BCiPrizeFacade prizeFacade;

	@Override
	protected void executeJob() {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
		calendar.add(Calendar.DATE, -1);

		Date startDate = BCsDateTimeUtils.getStartOfDay(calendar);
		Date endDate = BCsDateTimeUtils.getEndOfDay(calendar);

		notifyMembers(memberDailyNotificationMailService, BCnEmailNotificationType.DAILY, startDate, endDate);
		notifyPrizeRefusalDeadlines();
	}

	@Override
	protected String getJobName() {
		return "Daily notification job";
	}

	private void notifyPrizeRefusalDeadlines() {
		prizeFacade.notifyPrizeRefusalDeadline(BCnPrizeRefusalDeadlineNotificationType.THIRD_REMINDER);
		prizeFacade.notifyPrizeRefusalDeadline(BCnPrizeRefusalDeadlineNotificationType.SECOND_REMINDER);
		prizeFacade.notifyPrizeRefusalDeadline(BCnPrizeRefusalDeadlineNotificationType.FIRST_REMINDER);
	}

}
