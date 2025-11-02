package com.bcpraha.prj.sdsc.bl.facade.session;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.view.BCnMainMenuType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiCompetitionMenuItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdCompetitionMenuItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiMaintenanceInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserActionPermissionsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCigdMaintenanceInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCigdPortletInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCigdUserActionPermissionsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCigdUserLoginPossibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCigdUserSessionInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCnPortletType;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcSessionTOHelper}
 * </p>
 * <p>
 * Description: Session TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1666 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcSessionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiUserLoginPossibilityOTO}
	 *
	 * @param aUserLoginPossibilityOTO TO to fill
	 * @param aUserRoleEO Source data
	 * @param aDepartment the department
	 * @return Filled TO
	 */
	public BCigdUserLoginPossibilityOTO fillUserLoginPossibilityOTO(
			BCigdUserLoginPossibilityOTO aUserLoginPossibilityOTO,
			BCcUserRoleEO aUserRoleEO,
			BCnDepartment aDepartment) {

		BCnUserRole userRole = aUserRoleEO.getUserRoleDefinition().getUserRole();

		aUserLoginPossibilityOTO.setUserRole(userRole);
		aUserLoginPossibilityOTO.setDepartment(aDepartment);
		aUserLoginPossibilityOTO.setText(BCsLocalizator.getText(userRole.getLocalizationKey()));

		return aUserLoginPossibilityOTO;
	}

	/**
	 * Fills {@link BCiUserSessionInfoOTO}
	 *
	 * @param aUserSessionInfoOTO TO to fill
	 * @param aUserId identifier of the user
	 * @param aDealerId identifier of the dealer
	 * @param aDisplayName Current user display name
	 * @param aMemberName member name
	 * @param aMemberImageId member image id
	 * @param aUserRole Current user role
	 * @param aDepartment Current department
	 * @param aApplicationModule current application module
	 * @param aMaintenanceInfoOTO maintenance info OTO
	 * @param aSystemMessageOTO system message OTO
	 * @param aSystemNotificationList system notification list
	 * @param aCompetitionMenuList competition menu list
	 * @param aUserActionPermissionsOTO User action permissions
	 * @return Filled TO
	 */
	public BCigdUserSessionInfoOTO fillUserSessionInfoOTO(
			BCigdUserSessionInfoOTO aUserSessionInfoOTO,
			BCcDataId aUserId,
			BCcDataId aDealerId,
			String aDisplayName,
			String aMemberName,
			BCcDataId aMemberImageId,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment,
			BCnApplicationModule aApplicationModule,
			BCiMaintenanceInfoOTO aMaintenanceInfoOTO,
			BCiSystemMessageOTO aSystemMessageOTO,
			List<BCiSystemNotificationOTO> aSystemNotificationList,
			List<BCiCompetitionMenuItemOTO> aCompetitionMenuList,
			BCiUserActionPermissionsOTO aUserActionPermissionsOTO) {

		aUserSessionInfoOTO.setUserId(aUserId);
		aUserSessionInfoOTO.setDealerId(aDealerId);
		aUserSessionInfoOTO.setDisplayName(aDisplayName);
		aUserSessionInfoOTO.setMemberName(aMemberName);
		aUserSessionInfoOTO.setMemberImageId(aMemberImageId);
		aUserSessionInfoOTO.setUserRole(aUserRole);
		aUserSessionInfoOTO.setDepartment(aDepartment);
		aUserSessionInfoOTO.setApplicationModule(aApplicationModule);
		aUserSessionInfoOTO.setSystemMessage(aSystemMessageOTO);
		aUserSessionInfoOTO.setSystemNotificationList(aSystemNotificationList);
		aUserSessionInfoOTO.setCompetitionMenuList(aCompetitionMenuList);
		aUserSessionInfoOTO.setMaintenanceInfo(aMaintenanceInfoOTO);
		aUserSessionInfoOTO.setUserActionPermissions(aUserActionPermissionsOTO);

		return aUserSessionInfoOTO;
	}

	/**
	 * Fills {@link BCiUserActionPermissionsOTO}
	 *
	 * @param aUserActionPermissionsOTO TO to fill
	 * @param aChangeUserLoginPossibilityPermissionLevel the permission level
	 * @param aViewCurrentMemberPermissionLevel the permission level
	 * @param aViewMemberListPermissionLevel the permission level
	 * @param aViewForumListPermissionLevel the permission level
	 * @param aViewGalleryListPermissionLevel the permission level
	 * @param aViewTrophiesPermissionLevel the permission level
	 * @param aViewSalesRatingPermissionLevel the permission level
	 * @param aViewSaleRegistrationListPermissionLevel the permission level
	 * @param aViewParticipationPermissionLevel the permission level
	 * @param aViewDealerParticipationPermissionLevel the permission level
	 * @param aViewSalesmanPrizePermissionLevel the permission level
	 * @param aViewPrizeListPermissionLevel the permission level
	 * @param aViewAdminConsolePermissionLevel the permission level
	 * @param aGenerateForumTopicArticleReportPermissionLevel the permission level
	 * @param aGenerateUserListReportPermissionLevel the permission level
	 * @param aViewUserListPermissionLevel the permission level
	 * @param aViewUserAccountGroupListPermissionLevel the permission level
	 * @param aViewCommunityNotificationMailingListPermissionLevel the permission level
	 * @param aViewHighlightListPermissionLevel the permission level
	 * @param aViewQuartzJobListPermissionLevel the permission level
	 * @return Filled TO
	 */
	public BCigdUserActionPermissionsOTO fillUserActionPermissionsOTO(
			BCigdUserActionPermissionsOTO aUserActionPermissionsOTO,
			BCnPermissionLevel aChangeUserLoginPossibilityPermissionLevel,
			BCnPermissionLevel aViewCurrentMemberPermissionLevel,
			BCnPermissionLevel aViewMemberListPermissionLevel,
			BCnPermissionLevel aViewForumListPermissionLevel,
			BCnPermissionLevel aViewGalleryListPermissionLevel,
			BCnPermissionLevel aViewTrophiesPermissionLevel,
			BCnPermissionLevel aViewSalesRatingPermissionLevel,
			BCnPermissionLevel aViewSaleRegistrationListPermissionLevel,
			BCnPermissionLevel aViewParticipationPermissionLevel,
			BCnPermissionLevel aViewDealerParticipationPermissionLevel,
			BCnPermissionLevel aViewSalesmanPrizePermissionLevel,
			BCnPermissionLevel aViewPrizeListPermissionLevel,
			BCnPermissionLevel aViewAdminConsolePermissionLevel,
			BCnPermissionLevel aGenerateForumTopicArticleReportPermissionLevel,
			BCnPermissionLevel aGenerateUserListReportPermissionLevel,
			BCnPermissionLevel aViewUserListPermissionLevel,
			BCnPermissionLevel aViewUserAccountGroupListPermissionLevel,
			BCnPermissionLevel aViewCommunityNotificationMailingListPermissionLevel,
			BCnPermissionLevel aViewHighlightListPermissionLevel,
			BCnPermissionLevel aViewQuartzJobListPermissionLevel) {

		aUserActionPermissionsOTO.setChangeUserLoginPossibilityPermissionLevel(aChangeUserLoginPossibilityPermissionLevel);
		aUserActionPermissionsOTO.setViewCurrentMemberPermissionLevel(aViewCurrentMemberPermissionLevel);
		aUserActionPermissionsOTO.setViewMemberListPermissionLevel(aViewMemberListPermissionLevel);
		aUserActionPermissionsOTO.setViewForumListPermissionLevel(aViewForumListPermissionLevel);
		aUserActionPermissionsOTO.setViewGalleryListPermissionLevel(aViewGalleryListPermissionLevel);
		aUserActionPermissionsOTO.setViewTrophiesViewingPermissionLevel(aViewTrophiesPermissionLevel);
		aUserActionPermissionsOTO.setViewSalesRatingPermissionLevel(aViewSalesRatingPermissionLevel);
		aUserActionPermissionsOTO.setViewSaleRegistrationListPermissionLevel(aViewSaleRegistrationListPermissionLevel);
		aUserActionPermissionsOTO.setViewParticipationPermissionLevel(aViewParticipationPermissionLevel);
		aUserActionPermissionsOTO.setViewDealerParticipationPermissionLevel(aViewDealerParticipationPermissionLevel);
		aUserActionPermissionsOTO.setViewSalesmanPrizePermissionLevel(aViewSalesmanPrizePermissionLevel);
		aUserActionPermissionsOTO.setViewPrizeListPermissionLevel(aViewPrizeListPermissionLevel);
		aUserActionPermissionsOTO.setViewAdministrationConsolePermissionLevel(aViewAdminConsolePermissionLevel);
		aUserActionPermissionsOTO.setGenerateForumTopicArticleReportPermissionLevel(aGenerateForumTopicArticleReportPermissionLevel);
		aUserActionPermissionsOTO.setGenerateUserListReportPermissionLevel(aGenerateUserListReportPermissionLevel);
		aUserActionPermissionsOTO.setViewUserListPermissionLevel(aViewUserListPermissionLevel);
		aUserActionPermissionsOTO.setViewUserAccountGroupListPermissionLevel(aViewUserAccountGroupListPermissionLevel);
		aUserActionPermissionsOTO.setViewCommunityNotificationMailingListPermissionLevel(aViewCommunityNotificationMailingListPermissionLevel);
		aUserActionPermissionsOTO.setViewHighlightListPermissionLevel(aViewHighlightListPermissionLevel);
		aUserActionPermissionsOTO.setViewCustomWidgetConfigurationPermissionLevel(BCnPermissionLevel.HIDDEN);
		aUserActionPermissionsOTO.setViewQuartzJobListPermissionLevel(aViewQuartzJobListPermissionLevel);

		return aUserActionPermissionsOTO;
	}

	/**
	 * Fills {@link BCiCompetitionMenuItemOTO}
	 *
	 * @param aCompetitionMenuItemOTO TO to fill
	 * @param aCompetitionEO competition EO
	 * @param aViewIntroductionPermissionLevel permission level
	 * @param aViewInformationPermissionLevel permission level
	 * @param aViewRulesPermissionLevel permission level
	 * @param aViewRankingListPermissionLevel permission level
	 * @param aViewSalesRatingPermissionLevel permission level
	 * @param aViewSaleRegistrationListPermissionLevel permission level
	 * @param aViewSlotMachinePermissionLevel permission level
	 * @param aViewSlotMachineConfigurationPermissionLevel permission level
	 * @param aSalesmanRankingListReportGenerationPermissionLevel permission level
	 * @param aInvalidSaleRegistrationReportGenerationPermissionLevel permission level
	 * @param aViewSpinningWheelPermissionLevel permission level
	 * @param aViewSpinningWheelConfigurationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdCompetitionMenuItemOTO fillCompetitionMenuItemOTO(
			BCigdCompetitionMenuItemOTO aCompetitionMenuItemOTO,
			BCcCompetitionEO aCompetitionEO,
			BCnPermissionLevel aViewIntroductionPermissionLevel,
			BCnPermissionLevel aViewInformationPermissionLevel,
			BCnPermissionLevel aViewRulesPermissionLevel,
			BCnPermissionLevel aViewRankingListPermissionLevel,
			BCnPermissionLevel aViewSalesRatingPermissionLevel,
			BCnPermissionLevel aViewSaleRegistrationListPermissionLevel,
			BCnPermissionLevel aViewSlotMachinePermissionLevel,
			BCnPermissionLevel aViewSlotMachineConfigurationPermissionLevel,
			BCnPermissionLevel aSalesmanRankingListReportGenerationPermissionLevel,
			BCnPermissionLevel aInvalidSaleRegistrationReportGenerationPermissionLevel,
			BCnPermissionLevel aViewSpinningWheelPermissionLevel,
			BCnPermissionLevel aViewSpinningWheelConfigurationPermissionLevel) {

		aCompetitionMenuItemOTO.setCompetitionId(aCompetitionEO.getCompetitionId());
		aCompetitionMenuItemOTO.setLabel(aCompetitionEO.getCompetitionName());
		aCompetitionMenuItemOTO.setMainMenuType(BCnMainMenuType.COMPETITION);
		aCompetitionMenuItemOTO.setViewIntroductionPermissionLevel(aViewIntroductionPermissionLevel);
		aCompetitionMenuItemOTO.setViewInformationPermissionLevel(aViewInformationPermissionLevel);
		aCompetitionMenuItemOTO.setViewRulesPermissionLevel(aViewRulesPermissionLevel);
		aCompetitionMenuItemOTO.setViewRankingListPermissionLevel(aViewRankingListPermissionLevel);
		aCompetitionMenuItemOTO.setViewSalesRatingPermissionLevel(aViewSalesRatingPermissionLevel);
		aCompetitionMenuItemOTO.setViewSaleRegistrationListPermissionLevel(aViewSaleRegistrationListPermissionLevel);
		aCompetitionMenuItemOTO.setViewSlotMachinePermissionLevel(aViewSlotMachinePermissionLevel);
		aCompetitionMenuItemOTO.setViewSlotMachineConfigurationPermissionLevel(aViewSlotMachineConfigurationPermissionLevel);
		aCompetitionMenuItemOTO.setViewSpinningWheelPermissionLevel(aViewSpinningWheelPermissionLevel);
		aCompetitionMenuItemOTO.setViewSpinningWheelConfigurationPermissionLevel(aViewSpinningWheelConfigurationPermissionLevel);
		aCompetitionMenuItemOTO.setSalesmanRankingReportGenerationPermissionLevel(aSalesmanRankingListReportGenerationPermissionLevel);
		aCompetitionMenuItemOTO.setInvalidSaleRegistrationReportGenerationPermissionLevel(
				aInvalidSaleRegistrationReportGenerationPermissionLevel);

		return aCompetitionMenuItemOTO;
	}

	/**
	 * Fills {@link BCiPortletInfoOTO}
	 *
	 * @param aPortletInfoOTO TO to fill
	 * @param aPortletType Portlet type
	 * @return Filled TO
	 */
	public BCigdPortletInfoOTO fillPortletInfoOTO(BCigdPortletInfoOTO aPortletInfoOTO, BCnPortletType aPortletType) {

		aPortletInfoOTO.setPortletType(aPortletType);

		return aPortletInfoOTO;
	}

	/**
	 * Fills {@link BCiWidgetConfigurationOTO}
	 *
	 * @param aWidgetConfigurationOTO TO to fill
	 * @param aWidgetType widget type
	 * @param aWidgetContextDataOTO widget context data
	 * @return Filled TO
	 */
	public BCigdWidgetConfigurationOTO fillWidgetConfigurationOTO(
			BCigdWidgetConfigurationOTO aWidgetConfigurationOTO,
			BCnWidgetType aWidgetType,
			BCiWidgetContextDataOTO aWidgetContextDataOTO) {

		aWidgetConfigurationOTO.setWidgetType(aWidgetType);
		aWidgetConfigurationOTO.setWidgetContextData(aWidgetContextDataOTO);

		return aWidgetConfigurationOTO;
	}

	/**
	 * Fills {@link BCiMemberInfoOTO}
	 *
	 * @param aMaintenanceInfoOTO TO to fill
	 * @param aIsMaintenanceActive is maintenance active
	 * @param aMaintenanceDurationInMilliseconds duration in milliseconds
	 * @return Filled TO
	 */
	public BCigdMaintenanceInfoOTO fillMaintenanceInfoOTO(
			BCigdMaintenanceInfoOTO aMaintenanceInfoOTO,
			boolean aIsMaintenanceActive,
			Long aMaintenanceDurationInMilliseconds) {

		aMaintenanceInfoOTO.setMaintenanceActive(aIsMaintenanceActive);
		aMaintenanceInfoOTO.setMaintenanceDurationInMilliseconds(aMaintenanceDurationInMilliseconds);

		return aMaintenanceInfoOTO;
	}
}
