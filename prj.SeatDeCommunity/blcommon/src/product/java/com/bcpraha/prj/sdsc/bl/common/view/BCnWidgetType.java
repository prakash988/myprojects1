package com.bcpraha.prj.sdsc.bl.common.view;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnWidgetType}
 * </p>
 * <p>
 * Description: Widget type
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
public enum BCnWidgetType {
	/**
	 * only for test purposes
	 */
	TMP_FILTER_QUERY("TmpTestFilterQueryWidget"),
	TMP_FILTER_FAVORITES("TmpTestFilterFavoritesWidget"),
	TMP_FILTER_RESULT_A("TmpTestFilterFilterResultAWidget"),
	TMP_FILTER_RESULT_B("TmpTestFilterResultBWidget"),

	SEARCH("SearchQueryWidget"),
	SEARCH_QUERY("SearchQueryWidget"), // context: BCiSearchQueryContextDataOTO
	SEARCH_HISTORY("SearchHistoryListWidget"), // context:null
	SEARCH_FORUM_ARTICLE_SEARCH_RESULT("ForumArticleSearchResultListWidget"), //context:BCiSearchResultContextDataOTO

	MEMBER_CONTACT_LIST("MemberTableWidget"),    //context: BCiMemberContextDataOTO
	MEMBER_PENDING_CONTACT_LIST("MemberTableWidget"),    //context: BCiMemberContextDataOTO
	MEMBER_LIST("MemberTableWidget"),            //context:null
	MEMBER_SEARCH_RESULT("MemberTableWidget"),   //context:BCiSearchResultContextDataOTO
	NEW_MEMBER_LIST("MemberTableWidget"),        //context:null
	LOGGED_IN_MEMBER_LIST("MemberTableWidget"),        //context:null

	MEMBER_ACTIVITY_LIST("MemberActivityListWidget"),  //context: BCiActivityContextDataOTO - deprecated use ACTIVITY_LIST instead
	ACTIVITY_LIST("ActivityListWidget"),         //context: BCiActivityContextDataOTO

	MEMBER_DETAIL("MemberDetailWidget"),          // context: BCiMemberContextDataOTO

	FORUM_LIST("ForumListWidget"),                // context:null
	FORUM_DETAIL("ForumDetailWidget"),            // context:BCiForumContextDataOTO
	FORUM_CATEGORY_DETAIL("ForumCategoryDetailWidget"),            // context:BCiForumCategoryContextDataOTO
	FORUM_TOPIC_DETAIL("ForumTopicDetailWidget"),                  // context:BCiForumTopicContextDataOTO
	FAVOURITE_FORUM_TOPIC_LIST("FavouriteForumTopicListWidget"),    // context:null

	GALLERY_LIST("GalleryListWidget"),                // context:null
	GALLERY_DETAIL("GalleryDetailWidget"), // context: BCiGalleryContextDataOTO
	FAVOURITE_GALLERY_LIST("FavouriteGalleryListWidget"), // context:null
	GALLERY_SEARCH_RESULT("GalleryListWidget"),   //context:BCiSearchResultContextDataOTO

	COMPETITION_INTRODUCTION("CompetitionIntroductionWidget"),  // context:BCiCompetitionContextDataOTO
	COMPETITION_INFORMATION("CompetitionInformationWidget"),  // context:BCiCompetitionContextDataOTO
	COMPETITION_RULES("CompetitionRulesWidget"),  // context:BCiCompetitionContextDataOTO
	COMPETITION_RANKING_LIST("CompetitionRankingListWidget"),  // context:BCiCompetitionContextDataOTO
	COMPETITION_SALE_REGISTRATION_LIST("CompetitionSaleRegistrationListWidget"),  // context:BCiCompetitionContextDataOTO
	COMPETITION_OVERVIEW("CompetitionOverviewWidget"), // context:BCiCompetitionOverviewContextDataOTO

	TROPHY_OVERVIEW("TrophyOverviewWidget"),  // context:null
	ACTIVE_TROPHY_LIST("TrophyListWidget"),  // context: BCiTrophyListContextDataOTO
	INACTIVE_TROPHY_LIST("TrophyListWidget"),  // context: BCiTrophyListContextDataOTO

	/* HPTASK simon.kohout 14.01.2019 14:11 rename the widget -> SalesRatingOverviewWidget */
	SALES_RATING_OVERVIEW("CompetitionSalesRatingOverviewWidget"),  // context:BCiSalesRatingOverviewContextDataOTO
	SALE_REGISTRATION_LIST("SalesmanSaleRegistrationListWidget"),  // context:BCiSaleRegistrationListContextDataOTO

	NEW_PRIZE_LIST("NewPrizeListWidget"), // context:null
	ACCEPTED_PRIZE_LIST("AcceptedPrizeListWidget"), // context:null
	REFUSED_PRIZE_LIST("RefusedPrizeListWidget"), // context:null
	PRIZE_LIST("PrizeListWidget"), // context:null

	SALESMAN_CONTEXT_SELECTION("SalesmanContextSelection"), //context:BCiSalesmanContextSelectionContextDataOTO

	TOC_NOTIFICATION("TocNotificationWidget"),
	TOC("TocWidget"), // context:BCiTocContextDataOTO
	TOC_USER_AGREEMENT("TocUserAgreementWidget"), //context: null
	TOC_USER_SUMMARY("TocUserSummaryWidget"), //context:null

	TOC_DEALER_AGREEMENT("TocDealerAgreementWidget"), //context:null

	USER_LIST("UserListWidget"), //context:null
	USER_ACCOUNT_GROUP_LIST("UserAccountGroupListWidget"), // context:null
	HIGHLIGHT_LIST("HighlightListWidget"), // context:null
	HIGHLIGHT("HighlightWidget"), // context: BCiHighlightContextDataOTO

	MAILING_LIST("MailingListWidget"), // context: BCiMailingListContextDataOTO

	QUARTZ_JOB_LIST("QuartzJobListWidget"); // context: null

	/**
	 * From the name are derived names for PL classes
	 */
	private final String widgetName;

	BCnWidgetType(String aWidgetName) {
		widgetName = aWidgetName;
	}

	/**
	 * @return the name of the widget
	 */
	public String getWidgetName() {
		return widgetName;
	}
}
