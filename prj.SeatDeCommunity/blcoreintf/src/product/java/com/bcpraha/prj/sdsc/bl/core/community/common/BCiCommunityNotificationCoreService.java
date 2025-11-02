package com.bcpraha.prj.sdsc.bl.core.community.common;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberNotificationMailService;

/**
 * <p>
 * Title: {@link BCiCommunityNotificationCoreService}
 * </p>
 * <p>
 * Description: Community notification core service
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
 * @date 21. 12. 2016 11:11:12
 */
public interface BCiCommunityNotificationCoreService {

	/**
	 * Notify members about the changes in the community
	 *
	 * @param aMailService mail service
	 * @param aMemberId member id
	 * @param aStartDate date since
	 * @param aEndDate date until
	 */
	void notifyMember(BCiMemberNotificationMailService aMailService, BCcDataId aMemberId, Date aStartDate, Date aEndDate);

	/**
	 * Notify about new or modified forum topic articles
	 *
	 * @param aDepartment department
	 * @param aArticleChangeStartDate start date of the article change filter
	 * @param aArticleChangeEndDate end date of the article change filter
	 * @param aReportGenerator function returning identifier of the report
	 */
	void notifyForumTopicArticlesChanges(
			BCnDepartment aDepartment,
			Date aArticleChangeStartDate,
			Date aArticleChangeEndDate,
			BCiNotificationReportGenerator aReportGenerator);

	/**
	 * Sends community statistics
	 *
	 * @param aDepartment department
	 * @param aStartDate start date start date
	 * @param aEndDate end date end date
	 * @param aReportGenerator function returning identifier of the report
	 */
	void sendCommunityStatistics(
			BCnDepartment aDepartment,
			Date aStartDate,
			Date aEndDate,
			BCiNotificationReportGenerator aReportGenerator);

	interface BCiNotificationReportGenerator {

		/**
		 * Generates report
		 *
		 * @param aDepartmentId department id
		 * @param aStartDate start date
		 * @param aEndDate end date
		 * @return
		 */
		BCcDataId generateReport(BCcDataId aDepartmentId, Date aStartDate, Date aEndDate);
	}

}
