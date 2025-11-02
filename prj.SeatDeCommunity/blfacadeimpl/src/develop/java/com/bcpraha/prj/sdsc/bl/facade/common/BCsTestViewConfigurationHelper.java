package com.bcpraha.prj.sdsc.bl.facade.common;

import java.util.AbstractMap.SimpleEntry;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.prj.sdsc.bl.common.view.BCnLayoutType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiActivityContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchQueryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchResultContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSalesmanContextSelectionContextDataOTO;

/**
 * <p>
 * Title: {@link BCsTestViewConfigurationHelper}
 * </p>
 * <p>
 * Description: Test view configuration helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.01.2019 15:56
 */
public class BCsTestViewConfigurationHelper {

	private static final Map<BCnWidgetType, Class<?>> WIDGET_TYPE_CLASS_MAP = Collections.unmodifiableMap(
			Stream.of(
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TMP_FILTER_QUERY, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TMP_FILTER_FAVORITES, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TMP_FILTER_RESULT_A, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TMP_FILTER_RESULT_B, null),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.SEARCH, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.SEARCH_QUERY, BCiSearchQueryContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.SEARCH_HISTORY, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(
									BCnWidgetType.SEARCH_FORUM_ARTICLE_SEARCH_RESULT,
									BCiSearchResultContextDataOTO.class),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.MEMBER_CONTACT_LIST, BCiMemberContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.MEMBER_PENDING_CONTACT_LIST, BCiMemberContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.MEMBER_LIST, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.MEMBER_SEARCH_RESULT, BCiSearchResultContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.NEW_MEMBER_LIST, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.LOGGED_IN_MEMBER_LIST, null),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.MEMBER_ACTIVITY_LIST, BCiActivityContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.ACTIVITY_LIST, BCiActivityContextDataOTO.class),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.MEMBER_DETAIL, BCiMemberContextDataOTO.class),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.FORUM_LIST, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.FORUM_DETAIL, BCiForumContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.FORUM_CATEGORY_DETAIL, BCiForumCategoryContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.FORUM_TOPIC_DETAIL, BCiForumTopicContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST, null),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.GALLERY_LIST, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.GALLERY_DETAIL, BCiGalleryContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.GALLERY_SEARCH_RESULT, BCiSearchResultContextDataOTO.class),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.COMPETITION_INTRODUCTION, BCiCompetitionContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.COMPETITION_INFORMATION, BCiCompetitionContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.COMPETITION_RULES, BCiCompetitionContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.COMPETITION_RANKING_LIST, BCiCompetitionContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(
									BCnWidgetType.COMPETITION_SALE_REGISTRATION_LIST,
									BCiCompetitionContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.COMPETITION_OVERVIEW, BCiCompetitionOverviewContextDataOTO.class),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.SALES_RATING_OVERVIEW, BCiSalesRatingOverviewContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.SALE_REGISTRATION_LIST, BCiSaleRegistrationListContextDataOTO.class),

							new SimpleEntry<BCnWidgetType, Class<?>>(
									BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
									BCiSalesmanContextSelectionContextDataOTO.class),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TOC_NOTIFICATION, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TOC, BCiTocContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TOC_USER_AGREEMENT, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TOC_USER_SUMMARY, null),

							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.USER_LIST, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.HIGHLIGHT_LIST, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.MAILING_LIST, BCiMailingListContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.HIGHLIGHT, BCiHighlightContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.TROPHY_OVERVIEW, null),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.INACTIVE_TROPHY_LIST, BCiTrophyListContextDataOTO.class),
							new SimpleEntry<BCnWidgetType, Class<?>>(BCnWidgetType.ACTIVE_TROPHY_LIST, BCiTrophyListContextDataOTO.class))
					.collect(
							HashMap::new,
							(aResult, aEntry) -> Stream.of(aEntry.getKey()).forEach(e -> aResult.put(e, aEntry.getValue())),
							BCsTestViewConfigurationHelper::putAll)
	);

	private static <K, V, T extends Map<K, V>> T putAll(T aM1, T aM2) {
		aM1.putAll(aM2);
		return aM1;
	}

	/**
	 * Gets map with key widget type and value relevant class
	 *
	 * @return map with key widget type and value relevant class
	 */
	public static Map<BCnWidgetType, Class<?>> getWidgetTypeClassMap() {
		return WIDGET_TYPE_CLASS_MAP;
	}

	/**
	 * Creates layout configuration with single column
	 *
	 * @param aWidgetTypes widget types
	 * @return layout configuration
	 */
	private static List<BCiLayoutConfigurationOTO> createLayoutConfiguration(BCnWidgetType... aWidgetTypes) {

		List<BCiWidgetConfigurationOTO> widgetConfigurationList;
		if (aWidgetTypes == null || aWidgetTypes.length < 1) {
			widgetConfigurationList = Collections.emptyList();
		}
		else {
			widgetConfigurationList = Stream.of(aWidgetTypes)
					.map(e -> {
						BCigdWidgetConfigurationOTO widgetConfigurationOTO = new BCcgdWidgetConfigurationOTO();
						widgetConfigurationOTO.setWidgetType(e);
						widgetConfigurationOTO.setWidgetContextData(null);
						return widgetConfigurationOTO;
					}).collect(Collectors.toList());
		}

		BCigdColumnConfigurationOTO columnConfigurationOTO = new BCcgdColumnConfigurationOTO();
		columnConfigurationOTO.setColSpan(BCnLayoutType.EXTRA_LARGE.getColumnCount());
		columnConfigurationOTO.setFlex(true);
		columnConfigurationOTO.setWidgetConfigurationList(widgetConfigurationList);

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.EXTRA_LARGE);
		layoutConfigurationOTO.setColumnConfigurationList(Collections.singletonList(columnConfigurationOTO));

		return Collections.singletonList(layoutConfigurationOTO);
	}

	/**
	 * @return participation view configuration
	 */
	public static BCiViewConfigurationOTO createParticipationViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.PARTICIPATION);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.TOC,
				BCnWidgetType.TOC_USER_AGREEMENT,
				BCnWidgetType.TOC_USER_SUMMARY));

		return viewConfigurationOTO;
	}

	/**
	 * @return dealer participation view configuration
	 */
	public static BCiViewConfigurationOTO createDealerParticipationViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.DEALER_PARTICIPATION);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.TOC,
				BCnWidgetType.TOC_DEALER_AGREEMENT));

		return viewConfigurationOTO;
	}

	/**
	 * @return participation view configuration
	 */
	public static BCiViewConfigurationOTO createSalesRatingViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.SALES_RATING);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
				BCnWidgetType.SALES_RATING_OVERVIEW));

		return viewConfigurationOTO;
	}

	/**
	 * @return forum list view configuration.
	 */
	public static BCiViewConfigurationOTO createForumListViewConfiguration() {

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.FORUM_LIST);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.SEARCH,
				BCnWidgetType.FORUM_LIST,
				BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST));

		return viewConfigurationOTO;
	}

	/**
	 * @return member list view configuration.
	 */
	public static BCiViewConfigurationOTO createMemberListViewConfiguration() {

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.MEMBER_LIST);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.SEARCH,
				BCnWidgetType.MEMBER_LIST,
				BCnWidgetType.ACTIVITY_LIST));
		return viewConfigurationOTO;
	}

	/**
	 * @return search result view configuration.
	 */
	public static BCiViewConfigurationOTO createSearchResultViewConfiguration() {

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.SEARCH_RESULT);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.SEARCH_QUERY,
				BCnWidgetType.SEARCH_HISTORY,
				BCnWidgetType.SEARCH_FORUM_ARTICLE_SEARCH_RESULT,
				BCnWidgetType.GALLERY_SEARCH_RESULT,
				BCnWidgetType.MEMBER_SEARCH_RESULT));
		return viewConfigurationOTO;
	}

	/**
	 * @return competition introduction view configuration.
	 */
	public static BCiViewConfigurationOTO createCompetitionIntroductionViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.COMPETITION_INTRODUCTION);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(BCnWidgetType.COMPETITION_INTRODUCTION));
		return viewConfigurationOTO;
	}

	/**
	 * @return competition information view configuration.
	 */
	public static BCiViewConfigurationOTO createCompetitionInformationViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.COMPETITION_INFORMATION);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(BCnWidgetType.COMPETITION_INFORMATION));
		return viewConfigurationOTO;
	}

	/**
	 * @return competition rules view configuration.
	 */
	public static BCiViewConfigurationOTO createCompetitionRulesViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.COMPETITION_RULES);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(BCnWidgetType.COMPETITION_RULES));
		return viewConfigurationOTO;
	}

	/**
	 * @return competition ranking list view configuration.
	 */
	public static BCiViewConfigurationOTO createCompetitionRankingListViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.COMPETITION_RANKING_LIST);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
				BCnWidgetType.COMPETITION_RANKING_LIST));
		return viewConfigurationOTO;
	}

	/**
	 * @return competition sales rating view configuration.
	 */
	public static BCiViewConfigurationOTO createCompetitionSalesRatingViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.COMPETITION_RANKING_LIST);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
				BCnWidgetType.COMPETITION_RANKING_LIST));
		return viewConfigurationOTO;
	}

	/**
	 * @return competition sale registration list view configuration.
	 */
	public static BCiViewConfigurationOTO createCompetitionSaleRegistrationListViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.COMPETITION_SALES_RATING);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
				BCnWidgetType.SALES_RATING_OVERVIEW));
		return viewConfigurationOTO;
	}

	/**
	 * @return user list view configuration
	 */
	public static BCiViewConfigurationOTO createUserListViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.USER_LIST);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(BCnWidgetType.USER_LIST));

		return viewConfigurationOTO;
	}

	/**
	 * @return home view configuration
	 */
	public static BCiViewConfigurationOTO createHomeViewConfiguration() {

		List<BCnWidgetType> aWidgetTypeList = Arrays.asList(
				BCnWidgetType.TOC_NOTIFICATION,
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
				BCnWidgetType.SEARCH,
				BCnWidgetType.ACTIVITY_LIST,
				BCnWidgetType.LOGGED_IN_MEMBER_LIST,
				BCnWidgetType.NEW_MEMBER_LIST);

		BCnWidgetType[] widgetTypes = new BCnWidgetType[aWidgetTypeList.size()];
		widgetTypes = aWidgetTypeList.toArray(widgetTypes);

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.HOME);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(widgetTypes));

		return viewConfigurationOTO;
	}

	/**
	 * @return gallery list view configuration.
	 */
	public static BCiViewConfigurationOTO createGalleryListViewConfiguration() {

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.GALLERY_LIST);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.GALLERY_LIST,
				BCnWidgetType.SEARCH));
		return viewConfigurationOTO;
	}

	/**
	 * @return gallery list view configuration.
	 */
	public static BCiViewConfigurationOTO createGalleryViewConfiguration() {

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.GALLERY);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.GALLERY_DETAIL,
				BCnWidgetType.SEARCH));
		return viewConfigurationOTO;
	}

	/**
	 * @return prize salesman prize overview view configuration
	 */
	public static BCiViewConfigurationOTO createPrizeSalesmanPrizeOverviewViewConfiguration() {

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.SALESMAN_PRIZE);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.NEW_PRIZE_LIST,
				BCnWidgetType.ACCEPTED_PRIZE_LIST,
				BCnWidgetType.REFUSED_PRIZE_LIST,
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION));

		return viewConfigurationOTO;
	}

	/**
	 * @return prize list view configuration
	 */
	public static BCiViewConfigurationOTO createPrizeListViewConfiguration() {

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.PRIZE_LIST);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.PRIZE_LIST));

		return viewConfigurationOTO;

	}

	/**
	 * @return salesman trophy view configuration
	 */
	public static BCiViewConfigurationOTO createTrophiesViewConfiguration() {
		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.TROPHIES);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.TROPHY_OVERVIEW,
				BCnWidgetType.ACTIVE_TROPHY_LIST,
				BCnWidgetType.INACTIVE_TROPHY_LIST,
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION));
		return viewConfigurationOTO;
	}

	/**
	 * @return mailing list view configuration
	 */
	public static BCiViewConfigurationOTO createMailingListViewConfiguration() {

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(BCnViewType.COMMUNITY_NOTIFICATION_MAILING_LIST);
		viewConfigurationOTO.setLayoutConfigurationList(createLayoutConfiguration(
				BCnWidgetType.MAILING_LIST
		));
		return viewConfigurationOTO;
	}
}
