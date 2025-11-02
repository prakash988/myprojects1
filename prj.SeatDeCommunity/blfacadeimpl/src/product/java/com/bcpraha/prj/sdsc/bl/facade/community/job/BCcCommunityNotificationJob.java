package com.bcpraha.prj.sdsc.bl.facade.community.job;

import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.core.community.common.BCiCommunityNotificationCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberNotificationMailService;
import com.bcpraha.prj.sdsc.bl.facade.admin.BCiAdminFacade;
import com.bcpraha.prj.sdsc.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiReportFacade;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;

/**
 * <p>
 * Title: {@link BCcCommunityNotificationJob}
 * </p>
 * <p>
 * Description: Common community notification job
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
public abstract class BCcCommunityNotificationJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiCommunityNotificationCoreService communityNotificationCoreService;

	@Autowired
	private BCiAdminFacade adminFacade;

	@Autowired
	private BCiReportFacade reportFacade;

	/**
	 * Notifies about the latest changes in the forum topic articles
	 *
	 * @param aStartDate the start date
	 * @param aEndDate the end date
	 */
	protected void notifyForumTopicArticlesChanges(Date aStartDate, Date aEndDate) {

		TimeZone timeZone = LocaleContextHolder.getTimeZone();
		Locale locale = LocaleContextHolder.getLocale();

		for (BCnDepartment department : BCnDepartment.values()) {
			transactionalConcurrencyMediator.execute(
					() -> communityNotificationCoreService.notifyForumTopicArticlesChanges(
							department,
							aStartDate,
							aEndDate,
							(aDepartmentId, aStartDateLoc, aEndDateLoc) -> adminFacade.getForumTopicArticleReport(
									aDepartmentId,
									aStartDateLoc,
									aEndDateLoc)),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Notification of the forum topic article changes in the period <"
							+ BCsCommonUtils.formatShortDateAndTime(aStartDate, timeZone, locale) + ", "
							+ BCsCommonUtils.formatShortDateAndTime(aEndDate, timeZone, locale) + "> for [+" + department + "]! "
			);
		}
	}

	/**
	 * Sends the community statics
	 *
	 * @param aStartDate the start date
	 * @param aEndDate the end date
	 */
	protected void sendCommunityStatistics(Date aStartDate, Date aEndDate) {
		TimeZone timeZone = LocaleContextHolder.getTimeZone();
		Locale locale = LocaleContextHolder.getLocale();

		transactionalConcurrencyMediator.execute(
				() -> communityNotificationCoreService.sendCommunityStatistics(
						BCnDepartment.NEW_CARS,
						aStartDate,
						aEndDate,
						(departmentId, startDate, endDate) -> reportFacade.getCommunityStatisticsReport(departmentId, startDate, endDate)),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Notification of the community statistics in the period <"
						+ BCsCommonUtils.formatShortDateAndTime(aStartDate, timeZone, locale) + ", "
						+ BCsCommonUtils.formatShortDateAndTime(aEndDate, timeZone, locale) + ">! ");
	}

	/**
	 * Notifies the members
	 *
	 * @param aMemberNotificationMailService the member notification mail service
	 * @param aEmailNotificationType the email notification type
	 * @param aStartDate the start date
	 * @param aEndDate end date
	 */
	protected void notifyMembers(
			BCiMemberNotificationMailService aMemberNotificationMailService,
			BCnEmailNotificationType aEmailNotificationType,
			Date aStartDate,
			Date aEndDate) {
		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		List<BCcDataId> memberIdList = transactionalConcurrencyMediator.execute(
				() -> memberDAO.getMemberIdList(aEmailNotificationType),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Notification for members - getting ids.");

		TimeZone timeZone = LocaleContextHolder.getTimeZone();
		Locale locale = LocaleContextHolder.getLocale();

		for (BCcDataId memberId : memberIdList) {
			String description = "Notification for the member " + memberId + " about the changes in the period <"
					+ BCsCommonUtils.formatShortDateAndTime(aStartDate, timeZone, locale) + ", "
					+ BCsCommonUtils.formatShortDateAndTime(aEndDate, timeZone, locale) + ">! ";

			transactionalConcurrencyMediator.execute(
					() -> communityNotificationCoreService.notifyMember(aMemberNotificationMailService, memberId, aStartDate, aEndDate),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					description);
		}
	}
}
