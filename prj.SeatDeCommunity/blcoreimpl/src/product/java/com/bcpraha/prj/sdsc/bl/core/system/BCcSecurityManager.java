package com.bcpraha.prj.sdsc.bl.core.system;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.lib.quartz.bl.common.job.BCnQuartzSecurityAction;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.common.admin.BCnAdminSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCnActivitySecurityAction;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCnForumSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCnGallerySecurityAction;
import com.bcpraha.prj.sdsc.bl.core.community.highlight.BCnHighlightSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCnMemberSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.community.report.BCnReportSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.community.search.BCnSearchSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.competition.BCnCompetitionSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.competition.BCnSlotMachineConfigurationSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.competition.BCnSpinningWheelConfigurationSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.competition.BCnTrophySecurityAction;
import com.bcpraha.prj.sdsc.bl.core.participation.BCnParticipationSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.prize.BCnPrizeSecurityAction;
import com.bcpraha.prj.sdsc.bl.core.sales.BCnSalesSecurityAction;

/**
 * <p>
 * Title: {@link BCcSecurityManager}
 * </p>
 * <p>
 * Description: The security manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 30.9.2016 14:06:04
 */
public class BCcSecurityManager implements BCiSecurityManager, Serializable {

	private static final long serialVersionUID = 1L;
	private Map<BCiSecurityAction, Boolean> securityActionMap;

	/**
	 * Constructs {@link BCcSecurityManager}
	 *
	 * @param aUserRole User role
	 * @param aDepartment department
	 * @param aModule Module
	 */
	public BCcSecurityManager(
			BCnUserRole aUserRole,
			BCnDepartment aDepartment,
			BCnApplicationModule aModule) {
		super();
		initializeSecurityActions(aUserRole, aDepartment, aModule);
	}

	@Override
	public final boolean isPossibleTo(BCiSecurityAction... aSecurityActions) {
		if (aSecurityActions == null) {
			throw new IllegalArgumentException("Security actions must be specified [null]!");
		}
		if (aSecurityActions.length == 0) {
			throw new IllegalArgumentException("Security actions must be specified [empty array]!");
		}

		for (BCiSecurityAction securityAction : aSecurityActions) {
			Boolean value = securityActionMap.get(securityAction);
			if (value == null) {
				throw new IllegalStateException("Unknown security action [" + securityAction + "]!");
			}
			if (!value) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Initializes security actions
	 *
	 * @param aUserRole the user role
	 * @param aDepartment department
	 * @param aModule the module
	 */
	private void initializeSecurityActions(
			BCnUserRole aUserRole,
			BCnDepartment aDepartment,
			BCnApplicationModule aModule) {

		securityActionMap = new HashMap<>();

		/* COMMUNITY */

		boolean isCommunityUserRole = BCnUserRole.ADMINISTRATOR.equals(aUserRole) || BCnUserRole.ANALYST.equals(aUserRole)
				|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole) || BCnUserRole.REGIONAL_REPRESENTATIVE.equals(aUserRole)
				|| BCnUserRole.DISTRICT_MANAGER.equals(aUserRole) || BCnUserRole.PRIVATE_SALESMAN.equals(aUserRole)
				|| BCnUserRole.BUSINESS_SALESMAN.equals(aUserRole) || BCnUserRole.DEALER_MANAGER.equals(aUserRole)
				|| BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole)
				|| BCnUserRole.SERVICE_CLERK.equals(aUserRole) || BCnUserRole.SERVICE_PROVIDER.equals(aUserRole)
				|| BCnUserRole.SERVICE_MANAGER.equals(aUserRole) || BCnUserRole.SERVICE_ADVISOR.equals(aUserRole)
				|| BCnUserRole.SPARE_PARTS_MANAGER.equals(aUserRole) || BCnUserRole.SPARE_PARTS.equals(aUserRole)
				|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(aUserRole) || BCnUserRole.AFTER_SALES_MODERATOR.equals(aUserRole);

		boolean possibleToAccessCommunity = BCnApplicationModule.COMMUNITY.equals(aModule) && isCommunityUserRole;
		boolean possibleToContributeCommunity =
				possibleToAccessCommunity && !BCnUserRole.ANALYST.equals(aUserRole) && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);
		boolean possibleToManageCommunity = possibleToAccessCommunity
				&& (BCnUserRole.ADMINISTRATOR.equals(aUserRole) || BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
				|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(aUserRole));

		initializeActivitySecurityActions(securityActionMap, aUserRole, possibleToAccessCommunity);
		initializeMemberSecurityActions(securityActionMap, aUserRole, possibleToAccessCommunity);
		initializeForumSecurityActions(
				securityActionMap,
				aUserRole,
				possibleToAccessCommunity,
				possibleToContributeCommunity,
				possibleToManageCommunity);
		initializeGallerySecurityActions(
				securityActionMap,
				aUserRole,
				possibleToAccessCommunity,
				possibleToContributeCommunity,
				possibleToManageCommunity);
		initializeSearchSecurityActions(securityActionMap, aUserRole, possibleToAccessCommunity);
		initializeHighlightsSecurityActions(securityActionMap, aUserRole, possibleToAccessCommunity);


		/* COMPETITIONS */

		boolean isCompetitionUserRole = isCommunityUserRole;
		boolean possibleToAccessCompetitions =
				isCompetitionUserRole && BCnApplicationModule.COMMUNITY.equals(aModule) && BCnDepartment.NEW_CARS.equals(aDepartment);

		initializeCompetitionSecurityActions(
				securityActionMap,
				aUserRole,
				aModule,
				isCompetitionUserRole,
				possibleToAccessCompetitions);
		initializeTrophySecurityActions(securityActionMap, aUserRole, possibleToAccessCompetitions);
		initializeSlotMachineConfigurationSecurityActions(securityActionMap, aUserRole, aDepartment);
		initializeSpinningWheelConfigurationSecurityActions(securityActionMap, aUserRole, aDepartment);
		initializePrizeSecurityActions(securityActionMap, aUserRole, possibleToAccessCompetitions);
		initializeSalesSecurityActions(securityActionMap, aUserRole, possibleToAccessCompetitions);
		initializeParticipationSecurityActions(
				securityActionMap,
				aUserRole,
				possibleToAccessCommunity,
				possibleToAccessCompetitions);

		/* COMMON */

		initializeAdminSecurityActions(securityActionMap, aUserRole, aDepartment, aModule, possibleToAccessCommunity);
		initializeQuartzSecurityActions(securityActionMap, aUserRole, possibleToAccessCommunity);
		initializeSystemSecurityActions(securityActionMap, aUserRole, possibleToAccessCompetitions);
		initializeJobsSecurityActions(securityActionMap, aModule);
	}

	private void initializeMemberSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCommunity) {

		boolean possibleToAccessMemberSection = aPossibleToAccessCommunity && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);

		aSecurityActionMap.put(BCnMemberSecurityAction.VIEW_MEMBER_LIST, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.VIEW_MEMBER_CONTACT_LIST, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.VIEW_LOGGED_IN_MEMBER_LIST, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.VIEW_NEW_MEMBER_LIST, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.VIEW_MEMBER, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.CREATE_MEMBER, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.MODIFY_MEMBER_IMAGE, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.MODIFY_MEMBER_HOBBY_DESCRIPTION, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.MODIFY_MEMBER_SIGNATURE, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.MODIFY_MEMBER_EMAIL_NOTIFICATION_TYPE, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.SEND_EMAIL, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.SEND_MEMBER_CONTACT_REQUEST, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.ACCEPT_MEMBER_CONTACT_REQUEST, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.REFUSE_MEMBER_CONTACT_REQUEST, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.DELETE_MEMBER_CONTACT, possibleToAccessMemberSection);
		aSecurityActionMap.put(BCnMemberSecurityAction.VIEW_MEMBER_SEARCH_RESULT, possibleToAccessMemberSection);
	}

	private void initializeActivitySecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCommunity) {

		boolean possibleToAccessActivitySection = aPossibleToAccessCommunity && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);

		aSecurityActionMap.put(BCnActivitySecurityAction.VIEW_ACTIVITY_LIST, possibleToAccessActivitySection);
	}

	private void initializeForumSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCommunity,
			boolean aPossibleToContributeCommunity,
			boolean aPossibleToManageCommunity) {

		boolean possibleToAccessForumSection = aPossibleToAccessCommunity && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);
		boolean possibleToContributeForumSection = possibleToAccessForumSection && aPossibleToContributeCommunity;
		boolean possibleToManageForumSection = possibleToAccessForumSection && aPossibleToManageCommunity;

		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FORUM_LIST, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FORUM, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.CREATE_FORUM, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.DELETE_FORUM, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_ACTIVITY, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_VISIBILITY, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.ORDER_FORUM_LIST, possibleToManageForumSection);

		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FORUM_CATEGORY_LIST, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FORUM_CATEGORY, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.CREATE_FORUM_CATEGORY, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.DELETE_FORUM_CATEGORY, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_ACTIVITY, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_VISIBILITY, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_PIN, possibleToManageForumSection);

		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FORUM_TOPIC_LIST, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FORUM_TOPIC, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.CREATE_FORUM_TOPIC, possibleToContributeForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.DELETE_FORUM_TOPIC, possibleToContributeForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_ACTIVITY, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_VISIBILITY, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_PIN, possibleToManageForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_FAVOURITE_FLAG, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_NOTIFICATION, possibleToAccessForumSection);

		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FORUM_ARTICLE, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.CREATE_FORUM_ARTICLE, possibleToContributeForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.MODIFY_FORUM_ARTICLE, possibleToContributeForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.DELETE_FORUM_ARTICLE, possibleToContributeForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.LIKE_FORUM_ARTICLE, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FAVOURITE_FORUM_TOPIC_LIST, possibleToAccessForumSection);
		aSecurityActionMap.put(BCnForumSecurityAction.VIEW_FORUM_ARTICLE_SEARCH_RESULT, possibleToAccessForumSection);
	}

	private void initializeGallerySecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCommunity,
			boolean aPossibleToContributeCommunity,
			boolean aPossibleToManageCommunity) {

		boolean possibleToAccessGallerySection = aPossibleToAccessCommunity && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);
		boolean possibleToContributeGallerySection = possibleToAccessGallerySection && aPossibleToContributeCommunity;
		boolean possibleToManageGallerySection = possibleToAccessGallerySection && aPossibleToManageCommunity;

		aSecurityActionMap.put(BCnGallerySecurityAction.VIEW_GALLERY, possibleToAccessGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.VIEW_GALLERY_LIST, possibleToAccessGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.VIEW_FAVOURITE_GALLERY_LIST, possibleToAccessGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.CREATE_GALLERY, possibleToManageGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.MODIFY_GALLERY, possibleToManageGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.DELETE_GALLERY, possibleToManageGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.TOGGLE_GALLERY_ACTIVITY, possibleToManageGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.TOGGLE_GALLERY_VISIBILITY, possibleToManageGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.TOGGLE_GALLERY_FAVOURITE_FLAG, possibleToAccessGallerySection);

		aSecurityActionMap.put(BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_LIST, possibleToAccessGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.VIEW_GALLERY_MEDIA, possibleToAccessGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.CREATE_GALLERY_MEDIA, possibleToContributeGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.MODIFY_GALLERY_MEDIA, possibleToContributeGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.DELETE_GALLERY_MEDIA, possibleToContributeGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.TOGGLE_GALLERY_MEDIA_VISIBILITY, possibleToManageGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.LIKE_GALLERY_MEDIA, possibleToAccessGallerySection);

		aSecurityActionMap.put(BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_ARTICLE_LIST, possibleToAccessGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_ARTICLE, possibleToAccessGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.CREATE_GALLERY_MEDIA_ARTICLE, possibleToContributeGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.MODIFY_GALLERY_MEDIA_ARTICLE, possibleToContributeGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.DELETE_GALLERY_MEDIA_ARTICLE, possibleToContributeGallerySection);
		aSecurityActionMap.put(BCnGallerySecurityAction.LIKE_GALLERY_MEDIA_ARTICLE, possibleToAccessGallerySection);

		aSecurityActionMap.put(BCnGallerySecurityAction.VIEW_GALLERY_SEARCH_RESULT, possibleToAccessGallerySection);
	}

	private void initializeSearchSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCommunity) {

		boolean possibleToAccessSearchSection = aPossibleToAccessCommunity && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);

		aSecurityActionMap.put(BCnSearchSecurityAction.VIEW_SEARCH_RESULT, possibleToAccessSearchSection);
		aSecurityActionMap.put(BCnSearchSecurityAction.VIEW_SEARCH_HISTORY, possibleToAccessSearchSection);
	}

	private void initializeHighlightsSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCommunity) {

		boolean possibleToAccessHighlightsSection = aPossibleToAccessCommunity && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);

		boolean possibleToManageHighlights = possibleToAccessHighlightsSection && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
				|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole) || BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(aUserRole));

		aSecurityActionMap.put(BCnHighlightSecurityAction.VIEW_HIGHLIGHT, possibleToAccessHighlightsSection);
		aSecurityActionMap.put(BCnHighlightSecurityAction.VIEW_HIGHLIGHT_LIST, possibleToManageHighlights);
		aSecurityActionMap.put(BCnHighlightSecurityAction.VIEW_HIGHLIGHT_CONFIGURATION, possibleToManageHighlights);
		aSecurityActionMap.put(BCnHighlightSecurityAction.CREATE_HIGHLIGHT, possibleToManageHighlights);
		aSecurityActionMap.put(BCnHighlightSecurityAction.MODIFY_HIGHLIGHT, possibleToManageHighlights);
		aSecurityActionMap.put(BCnHighlightSecurityAction.DELETE_HIGHLIGHT, possibleToManageHighlights);
	}

	private void initializeCompetitionSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			BCnApplicationModule aModule,
			boolean aIsCompetitionUserRole,
			boolean aPossibleToAccessCompetitions) {

		boolean possibleToViewSalesmanRankingList = aPossibleToAccessCompetitions;
		boolean possibleToViewCompetitionStaticsData = aPossibleToAccessCompetitions && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
				|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
				|| BCnUserRole.ANALYST.equals(aUserRole)
				|| BCnUserRole.SERVICE_PROVIDER.equals(aUserRole));

		boolean possibleToAccessSlotMachine = aIsCompetitionUserRole && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);
		boolean possibleToPlaySlotMachine = BCnApplicationModule.SALESMAN.equals(aModule) && aIsCompetitionUserRole
				&& (BCnUserRole.PRIVATE_SALESMAN.equals(aUserRole) || BCnUserRole.BUSINESS_SALESMAN.equals(aUserRole));

		boolean possibleToAccessSpinningWheel = possibleToAccessSlotMachine;

		boolean possibleToViewSaleRegistration = aPossibleToAccessCompetitions && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);

		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_COMPETITION, aPossibleToAccessCompetitions);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_COMPETITION_OVERVIEW, aPossibleToAccessCompetitions);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_INTRODUCTION, aPossibleToAccessCompetitions);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_INFORMATION, aPossibleToAccessCompetitions);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_RULES, aPossibleToAccessCompetitions);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_RANKING_LIST, aPossibleToAccessCompetitions);

		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_SALESMAN_RANKING_LIST, possibleToViewSalesmanRankingList);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_DISTRICT_RANKING_LIST, possibleToViewCompetitionStaticsData);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_REGION_RANKING_LIST, possibleToViewCompetitionStaticsData);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.GENERATE_SALESMAN_RANKING_LIST_REPORT, possibleToViewCompetitionStaticsData);
		aSecurityActionMap.put(
				BCnCompetitionSecurityAction.GENERATE_INVALID_SALE_REGISTRATION_REPORT,
				possibleToViewCompetitionStaticsData);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_SALES_RATING, false);

		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_SALE_REGISTRATION_LIST, possibleToViewSaleRegistration);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_SALESMAN_TROPHIES, aPossibleToAccessCompetitions);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_SALE_REGISTRATION_STATISTICS, possibleToViewSaleRegistration);

		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_SLOT_MACHINE, possibleToAccessSlotMachine);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.PLAY_SLOT_MACHINE, possibleToPlaySlotMachine);
		aSecurityActionMap.put(BCnCompetitionSecurityAction.SELECT_SLOT_MACHINE_PRIZE, possibleToPlaySlotMachine);

		aSecurityActionMap.put(BCnCompetitionSecurityAction.VIEW_SPINNING_WHEEL, possibleToAccessSpinningWheel);
	}

	private void initializeTrophySecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCompetitions) {

		boolean possibleToAccessTrophySection = aPossibleToAccessCompetitions && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);

		aSecurityActionMap.put(BCnTrophySecurityAction.VIEW_TROPHIES, possibleToAccessTrophySection);
		aSecurityActionMap.put(BCnTrophySecurityAction.VIEW_TROPHY_OVERVIEW, possibleToAccessTrophySection);
		aSecurityActionMap.put(BCnTrophySecurityAction.VIEW_TROPHY_LIST, possibleToAccessTrophySection);
	}

	private void initializeSlotMachineConfigurationSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment) {

		boolean possibleToViewSlotMachineConfiguration =
				BCnDepartment.NEW_CARS.equals(aDepartment) && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
						|| BCnUserRole.ANALYST.equals(aUserRole)
						|| BCnUserRole.SERVICE_PROVIDER.equals(aUserRole));
		boolean possibleToManageSlotMachineConfiguration =
				possibleToViewSlotMachineConfiguration && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole));
		boolean possibleToViewSlotMachineRestriction =
				possibleToViewSlotMachineConfiguration && (!BCnUserRole.SERVICE_PROVIDER.equals(aUserRole));
		boolean possibleToManageSlotMachineRestriction =
				possibleToViewSlotMachineRestriction && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole));

		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_CONFIGURATION,
				possibleToViewSlotMachineConfiguration);

		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD_LIST,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PERIOD,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.COPY_SLOT_MACHINE_PERIOD,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PERIOD,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.PUBLISH_SLOT_MACHINE_PERIOD,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.WITHDRAW_SLOT_MACHINE_PERIOD,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VALIDATE_SLOT_MACHINE_PERIOD,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD_BASE_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PERIOD_BASE_DATA,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_INFO_LAYOUT_DEFINITION_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_INFO_LAYOUT_DEFINITION_DATA,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PANEL_LAYOUT_DEFINITION_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PANEL_LAYOUT_DEFINITION_DATA,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RULES_DEFINITION_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_RULES_DEFINITION_DATA,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_OVERVIEW_DEFINITION_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_OVERVIEW_DEFINITION_DATA,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_OVERVIEW_DEFINITION_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_OVERVIEW_DEFINITION_DATA,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PREVIEW,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PREVIEW,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.PLAY_SLOT_MACHINE_PREVIEW,
				possibleToViewSlotMachineConfiguration);

		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_LIST,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PRIZE_CATEGORY,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PRIZE_CATEGORY,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_BASE_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_BASE_DATA,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_MONETARY_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_MONETARY_DATA,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_SETTINGS_DATA,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_SETTINGS_DATA,
				possibleToManageSlotMachineConfiguration);

		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_PARAMETER_LIST,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_PARAMETER,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PRIZE_PARAMETER,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_PARAMETER,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PRIZE_PARAMETER,
				possibleToManageSlotMachineConfiguration);

		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_DRAW_REPORT,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_PRIZE_OVERVIEW_REPORT,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_DAILY_OVERVIEW_REPORT,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_SALESMAN_REPORT,
				possibleToViewSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.DISTRIBUTE_NEW_SLOT_MACHINE_PRIZES,
				possibleToManageSlotMachineConfiguration);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.REDISTRIBUTE_ALL_SLOT_MACHINE_PRIZES,
				possibleToManageSlotMachineConfiguration);

		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RESTRICTION_LIST,
				possibleToViewSlotMachineRestriction);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RESTRICTION,
				possibleToViewSlotMachineRestriction);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_RESTRICTION,
				possibleToManageSlotMachineRestriction);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_RESTRICTION,
				possibleToManageSlotMachineRestriction);
		aSecurityActionMap.put(
				BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_RESTRICTION,
				possibleToManageSlotMachineRestriction);
	}

	private void initializeSpinningWheelConfigurationSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment) {

		boolean possibleToViewSpinningWheelConfiguration =
				BCnDepartment.NEW_CARS.equals(aDepartment) && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
						|| BCnUserRole.ANALYST.equals(aUserRole)
						|| BCnUserRole.SERVICE_PROVIDER.equals(aUserRole));
		boolean possibleToManageSpinningWheelConfiguration =
				possibleToViewSpinningWheelConfiguration && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole));
		boolean possibleToViewLotteryRestriction =
				possibleToViewSpinningWheelConfiguration && (!BCnUserRole.SERVICE_PROVIDER.equals(aUserRole));
		boolean possibleToManageLotteryRestriction =
				possibleToViewLotteryRestriction && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole));

		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_CONFIGURATION,
				possibleToViewSpinningWheelConfiguration);

		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD_LIST,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.CREATE_SPINNING_WHEEL_PERIOD,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.COPY_SPINNING_WHEEL_PERIOD,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.DELETE_SPINNING_WHEEL_PERIOD,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.PUBLISH_SPINNING_WHEEL_PERIOD,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.WITHDRAW_SPINNING_WHEEL_PERIOD,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VALIDATE_SPINNING_WHEEL_PERIOD,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD_BASE_DATA,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PERIOD_BASE_DATA,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_RULES_DEFINITION_DATA,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_RULES_DEFINITION_DATA,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PREVIEW,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PREVIEW,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.PLAY_SPINNING_WHEEL_PREVIEW,
				possibleToViewSpinningWheelConfiguration);

		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_LIST,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.CREATE_SPINNING_WHEEL_PRIZE_CATEGORY,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.DELETE_SPINNING_WHEEL_PRIZE_CATEGORY,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_BASE_DATA,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_BASE_DATA,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_MONETARY_DATA,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_MONETARY_DATA,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_SETTINGS_DATA,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_SETTINGS_DATA,
				possibleToManageSpinningWheelConfiguration);

		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER_LIST,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.CREATE_SPINNING_WHEEL_PRIZE_PARAMETER,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PRIZE_PARAMETER,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.DELETE_SPINNING_WHEEL_PRIZE_PARAMETER,
				possibleToManageSpinningWheelConfiguration);

		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_DRAW_REPORT,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_PRIZE_OVERVIEW_REPORT,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_DAILY_OVERVIEW_REPORT,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_SALESMAN_REPORT,
				possibleToViewSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.DISTRIBUTE_NEW_SPINNING_WHEEL_PRIZES,
				possibleToManageSpinningWheelConfiguration);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.REDISTRIBUTE_ALL_SPINNING_WHEEL_PRIZES,
				possibleToManageSpinningWheelConfiguration);

		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_LOTTERY_RESTRICTION_LIST,
				possibleToViewLotteryRestriction);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.VIEW_LOTTERY_RESTRICTION,
				possibleToViewLotteryRestriction);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.CREATE_LOTTERY_RESTRICTION,
				possibleToManageLotteryRestriction);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_LOTTERY_RESTRICTION,
				possibleToManageLotteryRestriction);
		aSecurityActionMap.put(
				BCnSpinningWheelConfigurationSecurityAction.DELETE_LOTTERY_RESTRICTION,
				possibleToManageLotteryRestriction);
	}

	private void initializePrizeSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCompetitions) {

		boolean possibleToViewPrizeOverview = aPossibleToAccessCompetitions && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
				|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
				|| BCnUserRole.ANALYST.equals(aUserRole)
				|| BCnUserRole.SERVICE_PROVIDER.equals(aUserRole)
				|| aUserRole.isSalesmanUserRole()
		);
		boolean possibleToAcceptPrize = possibleToViewPrizeOverview && aUserRole.isSalesmanUserRole();
		boolean possibleToViewPrizeList = possibleToViewPrizeOverview && !aUserRole.isSalesmanUserRole();
		boolean possibleToManagePrize = possibleToViewPrizeList;
		boolean possibleToImportPrize = possibleToManagePrize && BCnUserRole.ADMINISTRATOR.equals(aUserRole);

		aSecurityActionMap.put(BCnPrizeSecurityAction.VIEW_SALESMAN_PRIZE, possibleToViewPrizeOverview);
		aSecurityActionMap.put(BCnPrizeSecurityAction.VIEW_NEW_PRIZE_LIST, possibleToViewPrizeOverview);
		aSecurityActionMap.put(BCnPrizeSecurityAction.DECIDE_PRIZE_ACCEPTANCE, possibleToAcceptPrize);
		aSecurityActionMap.put(BCnPrizeSecurityAction.VIEW_ACCEPTED_PRIZE_LIST, possibleToViewPrizeOverview);
		aSecurityActionMap.put(BCnPrizeSecurityAction.GENERATE_PROFIT_TAXATION_REPORT, possibleToViewPrizeOverview);
		aSecurityActionMap.put(BCnPrizeSecurityAction.VIEW_REFUSED_PRIZE_LIST, possibleToViewPrizeOverview);
		aSecurityActionMap.put(BCnPrizeSecurityAction.VIEW_PRIZE_LIST, possibleToViewPrizeList);
		aSecurityActionMap.put(BCnPrizeSecurityAction.MODIFY_PRIZE, possibleToManagePrize);
		aSecurityActionMap.put(BCnPrizeSecurityAction.IMPORT_PRIZES, possibleToImportPrize);
	}

	private void initializeSalesSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCompetitions) {

		boolean possibleViewSalesRating =
				aPossibleToAccessCompetitions && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
						|| BCnUserRole.REGIONAL_REPRESENTATIVE.equals(aUserRole) || BCnUserRole.DISTRICT_MANAGER.equals(aUserRole)
						|| BCnUserRole.ANALYST.equals(aUserRole) || aUserRole.isSalesmanUserRole());
		boolean possibleToViewSaleRegistrations =
				aPossibleToAccessCompetitions && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
						|| BCnUserRole.REGIONAL_REPRESENTATIVE.equals(aUserRole) || BCnUserRole.DISTRICT_MANAGER.equals(aUserRole)
						|| BCnUserRole.ANALYST.equals(aUserRole) || aUserRole.isSalesmanUserRole());
		boolean possibleToManageOthersSaleRegistration = aPossibleToAccessCompetitions &&
				(BCnUserRole.ADMINISTRATOR.equals(aUserRole) || BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
						|| BCnUserRole.REGIONAL_REPRESENTATIVE.equals(aUserRole) || BCnUserRole.DISTRICT_MANAGER.equals(aUserRole));
		boolean possibleToManageSaleRegistration = possibleToManageOthersSaleRegistration || aUserRole.isSalesmanUserRole();
		boolean possibleToManageSaleRegistrationForceValidation = aPossibleToAccessCompetitions && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
				|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)) && BCsCommonConsts.IS_SALE_REGISTRATION_FORCE_VALIDATION_DATA_ENABLED;

		aSecurityActionMap.put(BCnSalesSecurityAction.VIEW_SALES_RATING, possibleViewSalesRating);
		aSecurityActionMap.put(BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_LIST, possibleToViewSaleRegistrations);
		aSecurityActionMap.put(BCnSalesSecurityAction.SEARCH_SALE_REGISTRATION, possibleToManageOthersSaleRegistration);
		aSecurityActionMap.put(BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_STATISTICS, possibleToViewSaleRegistrations);
		aSecurityActionMap.put(BCnSalesSecurityAction.CREATE_SALE_REGISTRATION, possibleToManageSaleRegistration);
		aSecurityActionMap.put(BCnSalesSecurityAction.DELETE_AVAILABLE_SALE, possibleToManageSaleRegistration);
		aSecurityActionMap.put(BCnSalesSecurityAction.UPDATE_SALE_REGISTRATION, possibleToManageOthersSaleRegistration);
		aSecurityActionMap.put(BCnSalesSecurityAction.DELETE_SALE_REGISTRATION, possibleToManageSaleRegistration);
		aSecurityActionMap.put(
				BCnSalesSecurityAction.VIEW_SALE_REGISTRATION_FORCE_VALIDATION_DATA, possibleToManageSaleRegistrationForceValidation);
		aSecurityActionMap.put(
				BCnSalesSecurityAction.MODIFY_SALE_REGISTRATION_FORCE_VALIDATION_DATA, possibleToManageSaleRegistrationForceValidation);
	}

	private void initializeParticipationSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCommunity,
			boolean aPossibleToAccessCompetitions) {

		boolean possibleToAccessParticipation = aPossibleToAccessCommunity;
		boolean possibleToAccessDealerParticipation = aPossibleToAccessCommunity && BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);
		boolean possibleToModifySaleCompetitionEmail = aPossibleToAccessCommunity && !BCnUserRole.DEALER_MANAGING_DIRECTOR.equals(aUserRole);
		boolean possibleToRegisterSalesman = aPossibleToAccessCompetitions && aUserRole.isSalesmanUserRole();
		boolean possibleToViewUserList =
				BCnUserRole.ADMINISTRATOR.equals(aUserRole) || BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
						|| BCnUserRole.REGIONAL_REPRESENTATIVE.equals(aUserRole) || BCnUserRole.DISTRICT_MANAGER.equals(aUserRole)
						|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(aUserRole);

		aSecurityActionMap.put(
				BCnParticipationSecurityAction.VIEW_PARTICIPATION,
				possibleToAccessParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.VIEW_TOC,
				possibleToAccessParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.VIEW_TOC_NOTIFICATION,
				possibleToAccessParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.VIEW_TOC_USER_AGREEMENT,
				possibleToAccessParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.VIEW_TOC_USER_SUMMARY,
				possibleToAccessParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.ACCEPT_TOC,
				possibleToAccessParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.REJECT_TOC,
				possibleToAccessParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.VIEW_DEALER_PARTICIPATION,
				possibleToAccessDealerParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.VIEW_TOC_DEALER_AGREEMENT,
				possibleToAccessDealerParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.ACCEPT_DEALER_TOC,
				possibleToAccessDealerParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.REJECT_DEALER_TOC,
				possibleToAccessDealerParticipation);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.MODIFY_SALE_COMPETITION_EMAIL,
				possibleToModifySaleCompetitionEmail);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.REGISTER_SALESMAN,
				possibleToRegisterSalesman);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.VIEW_USER_LIST,
				possibleToViewUserList);
		aSecurityActionMap.put(
				BCnParticipationSecurityAction.GENERATE_USER_LIST_REPORT,
				possibleToViewUserList);
	}

	private void initializeAdminSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment,
			BCnApplicationModule aModule,
			boolean aPossibleToAccessCommunity) {

		boolean possibleToViewAndManageAdminConsole = aPossibleToAccessCommunity && BCnUserRole.ADMINISTRATOR.equals(aUserRole);
		boolean possibleToGenerateForumTopicArticleReport =
				(aPossibleToAccessCommunity || BCnApplicationModule.JOB.equals(aModule)) && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole) || BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(aUserRole));
		boolean possibleToViewAndManageUserAccountGroup =
				aPossibleToAccessCommunity && BCnDepartment.NEW_CARS.equals(aDepartment) && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
						|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole) || BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(aUserRole));
		boolean possibleToViewAndManageMailingList =
				aPossibleToAccessCommunity && (BCnUserRole.ADMINISTRATOR.equals(aUserRole) || BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
						|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(aUserRole)) && BCsCommonConsts.IS_MAILING_LIST_ENABLED;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_ADMINISTRATION_CONSOLE, possibleToViewAndManageAdminConsole);
		aSecurityActionMap.put(BCnAdminSecurityAction.PERFORM_ADMINISTRATION_CONSOLE_ACTION, possibleToViewAndManageAdminConsole);
		aSecurityActionMap.put(BCnAdminSecurityAction.GENERATE_FORUM_TOPIC_ARTICLE_REPORT, possibleToGenerateForumTopicArticleReport);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_USER_ACCOUNT_GROUP_LIST, possibleToViewAndManageUserAccountGroup);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_USER_ACCOUNT_GROUP, possibleToViewAndManageUserAccountGroup);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_USER_ACCOUNT_GROUP, possibleToViewAndManageUserAccountGroup);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_COMMUNITY_NOTIFICATION_MAILING_LIST, possibleToViewAndManageMailingList);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_MAILING_LIST, possibleToViewAndManageMailingList);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_MAILING_LIST, possibleToViewAndManageMailingList);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_MAILING_LIST_ITEM, possibleToViewAndManageMailingList);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_MAILING_LIST_ITEM, possibleToViewAndManageMailingList);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_MAILING_LIST_ITEM, possibleToViewAndManageMailingList);
	}

	private void initializeQuartzSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCommunity) {

		boolean viewQuartzJob = aPossibleToAccessCommunity && BCnUserRole.ADMINISTRATOR.equals(aUserRole);

		aSecurityActionMap.put(BCnQuartzSecurityAction.VIEW_QUARTZ_JOB_LIST, viewQuartzJob);
		aSecurityActionMap.put(BCnQuartzSecurityAction.VIEW_QUARTZ_JOB, viewQuartzJob);
		aSecurityActionMap.put(BCnQuartzSecurityAction.MODIFY_QUARTZ_JOB, viewQuartzJob);
		aSecurityActionMap.put(BCnQuartzSecurityAction.EXECUTE_QUARTZ_JOB, viewQuartzJob);
	}

	private void initializeSystemSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aPossibleToAccessCompetitions) {

		boolean possibleToViewSalesmanContextSelection = aPossibleToAccessCompetitions && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)
				|| BCnUserRole.SALES_COMPETITION_STAFF.equals(aUserRole)
				|| BCnUserRole.ANALYST.equals(aUserRole)
				|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(aUserRole)
				|| BCnUserRole.SERVICE_PROVIDER.equals(aUserRole));
		aSecurityActionMap.put(BCnSystemSecurityAction.VIEW_SALESMAN_CONTEXT_SELECTION, possibleToViewSalesmanContextSelection);
		/* HPTASK marketa.jarkovska 05.06.2024 11:55 is DEALER_MANAGING_DIRECTOR able to do that?*/
		aSecurityActionMap.put(
				BCnSystemSecurityAction.VIEW_USER_ACCOUNT_GROUP_EXISTENCE_NOTIFICATION,
				aPossibleToAccessCompetitions);
	}

	private void initializeJobsSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnApplicationModule aApplicationModule) {

		boolean possibleToRunJobs = BCnApplicationModule.JOB.equals(aApplicationModule);

		aSecurityActionMap.put(
				BCnReportSecurityAction.GENERATE_COMMUNITY_STATISTICS_REPORT,
				possibleToRunJobs);
		aSecurityActionMap.put(
				BCnSystemSecurityAction.UPDATE_USER_STATE,
				possibleToRunJobs);
		aSecurityActionMap.put(
				BCnSystemSecurityAction.WITHDRAW_INACTIVE_USER,
				possibleToRunJobs);
		aSecurityActionMap.put(BCnSalesSecurityAction.UPDATE_ALL_SALE_REGISTRATIONS, possibleToRunJobs);
		aSecurityActionMap.put(BCnForumSecurityAction.UPDATE_FORUM_ARTICLE_DATA, possibleToRunJobs);
		aSecurityActionMap.put(BCnPrizeSecurityAction.NOTIFY_PRIZE_REFUSAL_DEADLINE, possibleToRunJobs);
		aSecurityActionMap.put(BCnPrizeSecurityAction.GENERATE_COMPETITION_PRIZES, possibleToRunJobs);
		aSecurityActionMap.put(BCnPrizeSecurityAction.ACCEPT_PRIZES, possibleToRunJobs);
		aSecurityActionMap.put(BCnPrizeSecurityAction.UPDATE_PRIZES_TAXATION, possibleToRunJobs);
		aSecurityActionMap.put(BCnSystemSecurityAction.IMPORT_DEALER_DATA, possibleToRunJobs);
		aSecurityActionMap.put(BCnSystemSecurityAction.UPDATE_SALESMAN_DATA, possibleToRunJobs);
	}

}
