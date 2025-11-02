package com.bcpraha.prj.sdsc.bl.common.view;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnViewType}
 * </p>
 * <p>
 * Description: View type - uniquely identifies all views in the application - viewName - text identifier, unique, camel case, PL derives js
 * class names from it - mainMenuType - identifies how views are logically grouped in the app's main menu - routeName - defines route name,
 * unique, it allows generate url links for both BL and PL, it has to follow HTTP route naming convention
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.11.2018 15:52
 */
@PlEnum(generateConstants = true, generateFields = true)
public enum BCnViewType {

	/**
	 * only for test purposes
	 */
	TMP_FILTER("TmpTestFilterView", BCnMainMenuType.COMMUNITY, "test"),

	// attributes: viewName, mainMenuType, routeName
	HOME("HomeView", BCnMainMenuType.HOME, "home"),
	MEMBER("MemberView", BCnMainMenuType.COMMUNITY, "member"),
	MEMBER_LIST("MemberListView", BCnMainMenuType.COMMUNITY, "members"),
	SEARCH_RESULT("SearchResultView", null, "search"),
	FORUM_LIST("ForumListView", BCnMainMenuType.COMMUNITY, "forums"),
	FORUM("ForumView", BCnMainMenuType.COMMUNITY, "forum"),
	FORUM_CATEGORY("ForumCategoryView", BCnMainMenuType.COMMUNITY, "category"),
	FORUM_TOPIC("ForumTopicView", BCnMainMenuType.COMMUNITY, "topic"),

	GALLERY_LIST("GalleryListView", BCnMainMenuType.COMMUNITY, "galleries"),
	GALLERY("GalleryView", BCnMainMenuType.COMMUNITY, "gallery"),

	COMPETITION_INTRODUCTION("CompetitionIntroductionView", BCnMainMenuType.COMPETITION, "competition-intro"),
	COMPETITION_INFORMATION("CompetitionInformationView", BCnMainMenuType.COMPETITION, "competition-information"),
	COMPETITION_RULES("CompetitionRulesView", BCnMainMenuType.COMPETITION, "competition-rules"),
	COMPETITION_RANKING_LIST("CompetitionRankingListView", BCnMainMenuType.COMPETITION, "competition-rankings"),
	COMPETITION_SALES_RATING("CompetitionSalesRatingView", BCnMainMenuType.COMPETITION, "competition-sales-rating"),
	COMPETITION_SALE_REGISTRATION_LIST("CompetitionSaleRegistrationListView", BCnMainMenuType.COMPETITION, "competition-sale-registrations"),
	/* HPTASK simon.kohout 29.05.2019 15:19 remove  */
	COMPETITION_SALESMAN_TROPHIES("CompetitionSalesmanTrophiesView", BCnMainMenuType.COMPETITION, "competition-trophies"),

	TROPHIES("TrophiesView", BCnMainMenuType.COMPETITION, "trophies"),

	SALESMAN_PRIZE("SalesmanPrizeView", BCnMainMenuType.COMPETITION, "prize"),
	PRIZE_LIST("PrizeListView", BCnMainMenuType.COMPETITION, "prizes"),

	SALE_REGISTRATION_LIST("SaleRegistrationListView", BCnMainMenuType.SALES, "sale-registration"),
	SALES_RATING("SalesRatingView", BCnMainMenuType.SALES, "sales-rating"),

	PARTICIPATION("ParticipationView", BCnMainMenuType.PARTICIPATION, "participation"),

	DEALER_PARTICIPATION("DealerParticipationView", BCnMainMenuType.PARTICIPATION, "dealer-participation"),

	USER_LIST("UserListView", BCnMainMenuType.ADMIN, "users"),
	USER_ACCOUNT_GROUP_LIST("UserAccountGroupListView", BCnMainMenuType.ADMIN, "account-groups"),
	HIGHLIGHT_LIST("HighlightListView", BCnMainMenuType.ADMIN, "highlights"),
	COMMUNITY_NOTIFICATION_MAILING_LIST("CommunityNotificationMailingListView", BCnMainMenuType.ADMIN, "notification-mailing-list"),
	QUARTZ_JOB_LIST("QuartzJobListView", BCnMainMenuType.ADMIN, "jobs");

	/**
	 * From the name are derived names for PL classes, camel case starting with uppercase character
	 */
	private final String viewName;
	private final BCnMainMenuType mainMenuType;
	private final String routeName;

	BCnViewType(String aViewName, BCnMainMenuType aMainMenuType, String aRouteName) {
		viewName = aViewName;
		mainMenuType = aMainMenuType;
		routeName = aRouteName;
	}

	/**
	 * @return the name of the view
	 */
	public String getViewName() {
		return viewName;
	}

	/**
	 * Gets mainMenuType
	 *
	 * @return mainMenuType
	 */
	public BCnMainMenuType getMainMenuType() {
		return mainMenuType;
	}

	/**
	 * Gets routeName
	 *
	 * @return routeName
	 */
	public String getRouteName() {
		return routeName;
	}
}
