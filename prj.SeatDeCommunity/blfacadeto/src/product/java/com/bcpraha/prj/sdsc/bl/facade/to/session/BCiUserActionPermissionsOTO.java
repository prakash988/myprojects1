package com.bcpraha.prj.sdsc.bl.facade.to.session;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiUserActionPermissionsOTO}
 * </p>
 * <p>
 * Description: User action permission OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1666 $
 * @date 16.2.2016 16:20:32
 */
@PlTO
public interface BCiUserActionPermissionsOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for changing login possibility
	 */
	BCnPermissionLevel getChangeUserLoginPossibilityPermissionLevel();

	/**
	 * @return permission level for accessing the detail of the current logged member
	 */
	BCnPermissionLevel getViewCurrentMemberPermissionLevel();

	/**
	 * @return permission level for accessing the member list
	 */
	BCnPermissionLevel getViewMemberListPermissionLevel();

	/**
	 * @return permission level for accessing the forums list
	 */
	BCnPermissionLevel getViewForumListPermissionLevel();

	/**
	 * @return permission level for accessing the gallery list
	 */
	BCnPermissionLevel getViewGalleryListPermissionLevel();

	/**
	 * @return permission level for accessing the trophies page
	 */
	BCnPermissionLevel getViewTrophiesViewingPermissionLevel();

	/**
	 * @return permission level for accessing the participation view
	 */
	BCnPermissionLevel getViewParticipationPermissionLevel();

	/**
	 * @return permission level for accessing the dealer participation view
	 */
	BCnPermissionLevel getViewDealerParticipationPermissionLevel();

	/**
	 * @return indicates whether the user can see sale ranking page
	 */
	BCnPermissionLevel getViewSalesRatingPermissionLevel();

	/**
	 * @return indicates whether the user can see sale registration list
	 */
	BCnPermissionLevel getViewSaleRegistrationListPermissionLevel();

	/**
	 * @return indicates whether the user can see salesman prize
	 */
	BCnPermissionLevel getViewSalesmanPrizePermissionLevel();

	/**
	 * @return indicates whether the user can see prize list
	 */
	BCnPermissionLevel getViewPrizeListPermissionLevel();

	/**
	 * @return permission level for accessing administration console
	 */
	BCnPermissionLevel getViewAdministrationConsolePermissionLevel();

	/**
	 * @return permission level for generation of the forum topic article report
	 */
	BCnPermissionLevel getGenerateForumTopicArticleReportPermissionLevel();

	/**
	 * @return permission level for generation of the user list report
	 */
	BCnPermissionLevel getGenerateUserListReportPermissionLevel();

	/**
	 * @return permission level for accessing the user list
	 */
	BCnPermissionLevel getViewUserListPermissionLevel();

	/**
	 * @return permission level for accessing the user account group list
	 */
	BCnPermissionLevel getViewUserAccountGroupListPermissionLevel();

	/**
	 * @return permission level for accessing the mailing list
	 */
	BCnPermissionLevel getViewCommunityNotificationMailingListPermissionLevel();

	/**
	 * @return permission level for accessing the highlight list
	 */
	BCnPermissionLevel getViewHighlightListPermissionLevel();

	/**
	 * @return permission level for accessing the custom widget configuration
	 */
	BCnPermissionLevel getViewCustomWidgetConfigurationPermissionLevel();

	/**
	 * @return permission level for accessing the quartz job list
	 */
	BCnPermissionLevel getViewQuartzJobListPermissionLevel();

}
