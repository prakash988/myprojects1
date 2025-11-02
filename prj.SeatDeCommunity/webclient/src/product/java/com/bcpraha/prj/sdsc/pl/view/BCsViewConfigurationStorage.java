package com.bcpraha.prj.sdsc.pl.view;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.bcpraha.prj.sdsc.bl.common.view.BCnLayoutType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCigdWidgetConfigurationOTO;

/**
 * <p>
 * Title: {@link BCsViewConfigurationStorage}
 * </p>
 * <p>
 * Description: View configuration storage
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.11.2018 13:57
 */
public class BCsViewConfigurationStorage {

	private static final Map<BCnViewType, Supplier<BCiViewConfigurationOTO>> STORAGE;

	static {

		// @formatter:off
		Map<BCnViewType, Supplier<BCiViewConfigurationOTO>> tempStorage = Stream.of(

				entry(BCnViewType.TMP_FILTER,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.TMP_FILTER, true,
								BCsViewConfigurationStorage.createTmpSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createTmpMediumLayoutConfiguration())),

					entry(BCnViewType.HOME,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.HOME, true,
								BCsViewConfigurationStorage.createHomeSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createHomeMediumLayoutConfiguration(),
								BCsViewConfigurationStorage.createHomeLargeLayoutConfiguration())),

				entry(BCnViewType.SEARCH_RESULT,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.SEARCH_RESULT, true,
								BCsViewConfigurationStorage.createSearchSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createSearchMediumLayoutConfiguration())),

				entry(BCnViewType.MEMBER_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.MEMBER_LIST, true,
								BCsViewConfigurationStorage.createMemberListSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createMemberListMediumLayoutConfiguration())),

				entry(BCnViewType.MEMBER,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.MEMBER, true,
								BCsViewConfigurationStorage.createMemberDetailSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createMemberDetailMediumLayoutConfiguration(),
								BCsViewConfigurationStorage.createMemberDetailLargeLayoutConfiguration())),

					entry(BCnViewType.FORUM_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.FORUM_LIST, true,
								BCsViewConfigurationStorage.createForumListSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createForumListMediumLayoutConfiguration())),

					entry(BCnViewType.FORUM,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.FORUM, true,
								BCsViewConfigurationStorage.createForumDetailSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createForumDetailMediumLayoutConfiguration())),

					entry(BCnViewType.FORUM_CATEGORY,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.FORUM_CATEGORY, true,
								BCsViewConfigurationStorage.createForumCategorySmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createForumCategoryMediumLayoutConfiguration())),

					entry(BCnViewType.FORUM_TOPIC,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.FORUM_TOPIC, true,
								BCsViewConfigurationStorage.createForumTopicSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createForumTopicMediumLayoutConfiguration())),

				entry(BCnViewType.GALLERY_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.GALLERY_LIST, true,
								BCsViewConfigurationStorage.createGalleryListSmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createGalleryListMediumLayoutConfiguration())),

				entry(BCnViewType.GALLERY,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.GALLERY, true,
								BCsViewConfigurationStorage.createGallerySmallLayoutConfiguration(),
								BCsViewConfigurationStorage.createGalleryMediumLayoutConfiguration())),

				entry(BCnViewType.COMPETITION_RANKING_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.COMPETITION_RANKING_LIST, true,
								BCsViewConfigurationStorage.createCompetitionRankingListLayoutConfiguration(),
								BCsViewConfigurationStorage.createCompetitionRankingListMediumLayoutConfiguration())),

					entry(BCnViewType.COMPETITION_SALES_RATING,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.COMPETITION_SALES_RATING, true,
								BCsViewConfigurationStorage.createCompetitionSalesRatingLayoutConfiguration())),

					entry(BCnViewType.SALES_RATING,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.SALES_RATING, true,
								BCsViewConfigurationStorage.createCompetitionSalesRatingLayoutConfiguration())),

						entry(BCnViewType.SALE_REGISTRATION_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.SALE_REGISTRATION_LIST, true,
								BCsViewConfigurationStorage.createSaleRegistrationListLayoutConfiguration(),
								BCsViewConfigurationStorage.createSaleRegistrationListMediumLayoutConfiguration())),

					entry(BCnViewType.COMPETITION_SALE_REGISTRATION_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.COMPETITION_SALE_REGISTRATION_LIST, true,
								BCsViewConfigurationStorage.createCompetitionSaleRegistrationListLayoutConfiguration(),
								BCsViewConfigurationStorage.createCompetitionSaleRegistrationListMediumLayoutConfiguration())),

					entry(BCnViewType.COMPETITION_INFORMATION,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.COMPETITION_INFORMATION, true,
								BCsViewConfigurationStorage.createCompetitionInformationSmallLayoutConfiguration())),

					entry(BCnViewType.PARTICIPATION,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.PARTICIPATION, true,
								BCsViewConfigurationStorage.createParticipationSmallLayoutConfiguration())),

				entry(BCnViewType.SALESMAN_PRIZE,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.SALESMAN_PRIZE, true,
								BCsViewConfigurationStorage.createSalesmanPrizeSmallLayoutConfiguration())),

					entry(BCnViewType.HIGHLIGHT_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.HIGHLIGHT_LIST, true,
								BCsViewConfigurationStorage.createHighlightListSmallLayoutConfiguration())),

					entry(BCnViewType.USER_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.USER_LIST, true,
								BCsViewConfigurationStorage.createUserListSmallLayoutConfiguration())),

				entry(BCnViewType.USER_ACCOUNT_GROUP_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.USER_ACCOUNT_GROUP_LIST, true,
								BCsViewConfigurationStorage.createUserAccountGroupListSmallLayoutConfiguration())),

				entry(BCnViewType.QUARTZ_JOB_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.QUARTZ_JOB_LIST, true,
								BCsViewConfigurationStorage.createQuartzJobListSmallLayoutConfiguration())),

				entry(BCnViewType.PRIZE_LIST,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.PRIZE_LIST, true,
								BCsViewConfigurationStorage.createPrizeListSmallLayoutConfiguration())),

					entry(BCnViewType.TROPHIES,
						() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.TROPHIES, true,
								BCsViewConfigurationStorage.createTrophiesSmallLayoutConfiguration())),

						entry(BCnViewType.COMMUNITY_NOTIFICATION_MAILING_LIST,
								() -> BCsViewConfigurationStorage.createViewConfigurationOTO(BCnViewType.COMMUNITY_NOTIFICATION_MAILING_LIST, true,
										BCsViewConfigurationStorage.createMailingListSmallLayoutConfiguration()))
				)

				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		// @formatter:on

		STORAGE = Collections.unmodifiableMap(tempStorage);
	}

	/**
	 * Gets STORAGE
	 *
	 * @return STORAGE
	 */
	public static Map<BCnViewType, Supplier<BCiViewConfigurationOTO>> getStorage() {
		return STORAGE;
	}

	private static Map.Entry<BCnViewType, Supplier<BCiViewConfigurationOTO>> entry(
			BCnViewType aKey,
			Supplier<BCiViewConfigurationOTO> aValue) {
		return new AbstractMap.SimpleEntry<>(aKey, aValue);
	}

	/**
	 * Creates view configuration OTO
	 *
	 * @param aViewType the view type
	 * @param aGenerateMissingLayouts if true the layouts for missing layout types are copied from the closest smaller layout type
	 * @param aLayoutConfigurations array of layout configuration - the array must not be empty
	 * @return view configuration
	 */
	private static BCiViewConfigurationOTO createViewConfigurationOTO(
			BCnViewType aViewType,
			boolean aGenerateMissingLayouts,
			BCiLayoutConfigurationOTO... aLayoutConfigurations) {

		if (aLayoutConfigurations == null || aLayoutConfigurations.length < 1) {
			throw new IllegalArgumentException("The layout definition is missing");
		}

		List<BCiLayoutConfigurationOTO> layoutConfigurationList;
		if (aGenerateMissingLayouts) {

			Map<BCnLayoutType, BCiLayoutConfigurationOTO> layoutConfigurationMap = Stream.of(aLayoutConfigurations)
					.collect(Collectors.toMap(BCiLayoutConfigurationOTO::getLayoutType, e -> e));

			layoutConfigurationList = new ArrayList<>();
			BCiLayoutConfigurationOTO lastLayoutConfigurationOTO = null;
			for (BCnLayoutType layoutType : BCnLayoutType.values()) {

				BCiLayoutConfigurationOTO layoutConfigurationOTO = layoutConfigurationMap.get(layoutType);
				if (lastLayoutConfigurationOTO == null && layoutConfigurationOTO == null) {
					throw new IllegalArgumentException("The first layout configuration must be specified!");
				}

				if (layoutConfigurationOTO == null) {
					layoutConfigurationOTO = copyLayoutConfiguration(lastLayoutConfigurationOTO, layoutType);
				}
				else {
					lastLayoutConfigurationOTO = layoutConfigurationOTO;
				}

				layoutConfigurationList.add(layoutConfigurationOTO);
			}
		}
		else {
			layoutConfigurationList = Stream.of(aLayoutConfigurations).collect(Collectors.toList());
		}

		BCigdViewConfigurationOTO viewConfigurationOTO = new BCcgdViewConfigurationOTO();
		viewConfigurationOTO.setViewType(aViewType);
		viewConfigurationOTO.setLayoutConfigurationList(layoutConfigurationList);

		return viewConfigurationOTO;
	}

	/**
	 * Copies the layout configuration
	 *
	 * @param aLayoutConfigurationOTO source layout configuration
	 * @param aLayoutType target layout tpe
	 * @return copied layout configuration
	 */
	private static BCigdLayoutConfigurationOTO copyLayoutConfiguration(
			BCiLayoutConfigurationOTO aLayoutConfigurationOTO,
			BCnLayoutType aLayoutType) {

		AtomicInteger fixColumnCounter = new AtomicInteger();

		List<BCiColumnConfigurationOTO> columnConfigurationList = aLayoutConfigurationOTO.getColumnConfigurationList().stream()
				.map(e -> {
					BCigdColumnConfigurationOTO columnConfigurationOTO = copyColumnConfiguration(e);
					if (!columnConfigurationOTO.isFlex()) {
						fixColumnCounter.addAndGet(columnConfigurationOTO.getColSpan());
					}
					return columnConfigurationOTO;
				})
				.collect(Collectors.toList());

		recalculateFlexColumns(columnConfigurationList, fixColumnCounter.get(), aLayoutConfigurationOTO.getLayoutType(), aLayoutType);

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(aLayoutType);
		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * Recalculates colspan of flex columns
	 *
	 * @param aColumnConfigurationList column configuration list
	 * @param aFixColumnCount count of the columns with fixed span
	 * @param aSourceLayoutType source layout type
	 * @param aTargetLayoutType target layout type
	 */
	private static void recalculateFlexColumns(
			List<BCiColumnConfigurationOTO> aColumnConfigurationList,
			int aFixColumnCount,
			BCnLayoutType aSourceLayoutType,
			BCnLayoutType aTargetLayoutType) {

		if (aSourceLayoutType.getColumnCount() > aTargetLayoutType.getColumnCount()) {
			throw new IllegalArgumentException("Only column upscaling is supported!");
		}

		if (aFixColumnCount >= aSourceLayoutType.getColumnCount()) {
			return;
		}

		int sourceFlexColumnCount = aSourceLayoutType.getColumnCount() - aFixColumnCount;
		int targetFlexColumnCount = aTargetLayoutType.getColumnCount() - aFixColumnCount;

		int totalColSpan = 0;
		BCiColumnConfigurationOTO lastColumnConfigurationOTO = null;
		for (BCiColumnConfigurationOTO columnConfigurationOTO : aColumnConfigurationList) {
			if (columnConfigurationOTO.isFlex()) {
				int colSpan = (int) Math.round((double) columnConfigurationOTO.getColSpan() / sourceFlexColumnCount * targetFlexColumnCount);
				totalColSpan += colSpan;

				((BCigdColumnConfigurationOTO) columnConfigurationOTO).setColSpan(colSpan);
				lastColumnConfigurationOTO = columnConfigurationOTO;
			}
		}

		if (totalColSpan != targetFlexColumnCount && lastColumnConfigurationOTO != null) {
			int dColSpan = targetFlexColumnCount - totalColSpan;
			Integer lastColSpan = lastColumnConfigurationOTO.getColSpan();
			((BCigdColumnConfigurationOTO) lastColumnConfigurationOTO).setColSpan(lastColSpan + dColSpan);
		}

	}

	/**
	 * Copies column configuration
	 *
	 * @param aSourceColumnConfigurationOTO source configuration
	 * @return copied configuration
	 */
	private static BCigdColumnConfigurationOTO copyColumnConfiguration(BCiColumnConfigurationOTO aSourceColumnConfigurationOTO) {

		List<BCiWidgetConfigurationOTO> widgetConfigurationList = aSourceColumnConfigurationOTO.getWidgetConfigurationList().stream()
				.map(e -> {
					BCigdWidgetConfigurationOTO widgetConfigurationOTO = new BCcgdWidgetConfigurationOTO();
					widgetConfigurationOTO.setWidgetType(e.getWidgetType());
					widgetConfigurationOTO.setWidgetContextData(null);
					return widgetConfigurationOTO;
				}).collect(Collectors.toList());

		BCigdColumnConfigurationOTO columnConfigurationOTO = new BCcgdColumnConfigurationOTO();
		columnConfigurationOTO.setColSpan(aSourceColumnConfigurationOTO.getColSpan());
		columnConfigurationOTO.setFlex(aSourceColumnConfigurationOTO.isFlex());
		columnConfigurationOTO.setWidgetConfigurationList(widgetConfigurationList);

		return columnConfigurationOTO;
	}

	/**
	 * Gets column configuration
	 *
	 * @param aColSpan colspan
	 * @param aIsFlex is flex
	 * @param aWidgetTypes widget type
	 * @return column configuration
	 */
	private static BCigdColumnConfigurationOTO getColumnConfiguration(Integer aColSpan, boolean aIsFlex, BCnWidgetType... aWidgetTypes) {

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
		columnConfigurationOTO.setColSpan(aColSpan);
		columnConfigurationOTO.setFlex(aIsFlex);
		columnConfigurationOTO.setWidgetConfigurationList(widgetConfigurationList);

		return columnConfigurationOTO;

	}

	// TMP FILTER LAYOUT ==================================================================================================================

	/**
	 * @return small tmp layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createTmpSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.TMP_FILTER_QUERY,
						BCnWidgetType.TMP_FILTER_RESULT_A,
						BCnWidgetType.TMP_FILTER_RESULT_B)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium tmp layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createTmpMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.TMP_FILTER_QUERY,
						BCnWidgetType.TMP_FILTER_FAVORITES),
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.TMP_FILTER_RESULT_A,
						BCnWidgetType.TMP_FILTER_RESULT_B)

		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Home ==================================================================================================================

	/**
	 * @return small member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createHomeSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.TOC_NOTIFICATION,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createHomeMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.TOC_NOTIFICATION),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.SEARCH,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return large member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createHomeLargeLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.LARGE);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST),
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.TOC_NOTIFICATION),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.SEARCH,
						BCnWidgetType.NEW_MEMBER_LIST)

		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// GLOBAL SEARCH ==================================================================================================================

	/**
	 * @return small tmp layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createSearchSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH_QUERY,
						BCnWidgetType.SEARCH_HISTORY,
						BCnWidgetType.SEARCH_FORUM_ARTICLE_SEARCH_RESULT,
						BCnWidgetType.GALLERY_SEARCH_RESULT,
						BCnWidgetType.MEMBER_SEARCH_RESULT)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium tmp layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createSearchMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.SEARCH_FORUM_ARTICLE_SEARCH_RESULT,
						BCnWidgetType.GALLERY_SEARCH_RESULT,
						BCnWidgetType.MEMBER_SEARCH_RESULT),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH_QUERY,
						BCnWidgetType.SEARCH_HISTORY)

		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Member list ==================================================================================================================

	/**
	 * @return small tmp layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createMemberListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.MEMBER_LIST,
						BCnWidgetType.ACTIVITY_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium tmp layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createMemberListMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.MEMBER_LIST),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST)

		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Member detail ==================================================================================================================

	/**
	 * @return small member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createMemberDetailSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.MEMBER_DETAIL,
						BCnWidgetType.MEMBER_PENDING_CONTACT_LIST,
						BCnWidgetType.MEMBER_CONTACT_LIST,
						BCnWidgetType.ACTIVITY_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createMemberDetailMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.MEMBER_DETAIL),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.MEMBER_PENDING_CONTACT_LIST,
						BCnWidgetType.MEMBER_CONTACT_LIST,
						BCnWidgetType.ACTIVITY_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return large member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createMemberDetailLargeLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.LARGE);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.MEMBER_PENDING_CONTACT_LIST,
						BCnWidgetType.MEMBER_CONTACT_LIST),
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.MEMBER_DETAIL),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.ACTIVITY_LIST)

		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Forum list ==================================================================================================================

	/**
	 * @return small member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createForumListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.FORUM_LIST,
						BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createForumListMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.FORUM_LIST),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

// Forum list ==================================================================================================================

	/**
	 * @return small member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createForumTopicSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST,
						BCnWidgetType.FORUM_TOPIC_DETAIL)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium member detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createForumTopicMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST),
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.FORUM_TOPIC_DETAIL)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Forum detail ==================================================================================================================

	/**
	 * @return small forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createForumDetailSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.FORUM_DETAIL,
						BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST,
						BCnWidgetType.SEARCH)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createForumDetailMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.FORUM_DETAIL)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Forum Category ==================================================================================================================

	/**
	 * @return small forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createForumCategorySmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.FORUM_CATEGORY_DETAIL,
						BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST,
						BCnWidgetType.SEARCH)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createForumCategoryMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.FORUM_CATEGORY_DETAIL)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Gallery list ==================================================================================================================

	/**
	 * @return small gallery list layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createGalleryListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.GALLERY_LIST,
						BCnWidgetType.FAVOURITE_GALLERY_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium gallery list layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createGalleryListMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.GALLERY_LIST),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.FAVOURITE_GALLERY_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Gallery ==================================================================================================================

	/**
	 * @return small gallery layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createGallerySmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.GALLERY_DETAIL,
						BCnWidgetType.FAVOURITE_GALLERY_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium gallery layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createGalleryMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.GALLERY_DETAIL),
				getColumnConfiguration(
						3,
						false,
						BCnWidgetType.SEARCH,
						BCnWidgetType.FAVOURITE_GALLERY_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	// Competition Ranking List ==================================================================================================================

//
//		BCsViewConfigurationStorage.createCompetitionRankingListLayoutConfiguration(),
//				BCsViewConfigurationStorage.createCompetitionRankingListMediumLayoutConfiguration()))

	/**
	 * @return small forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createCompetitionRankingListLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.COMPETITION_RANKING_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createCompetitionRankingListMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.COMPETITION_RANKING_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createSaleRegistrationListLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.SALE_REGISTRATION_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createSaleRegistrationListMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.SALE_REGISTRATION_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createCompetitionSaleRegistrationListLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.COMPETITION_SALE_REGISTRATION_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createCompetitionSaleRegistrationListMediumLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.MEDIUM);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.COMPETITION_SALE_REGISTRATION_LIST)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createCompetitionSalesRatingLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						3,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.SALES_RATING_OVERVIEW)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createCompetitionInformationSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.COMPETITION_INFORMATION)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createParticipationSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.TOC,
						BCnWidgetType.TOC_USER_SUMMARY,
						BCnWidgetType.TOC_USER_AGREEMENT
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return medium forum detail layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createSalesmanPrizeSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.NEW_PRIZE_LIST,
						BCnWidgetType.ACCEPTED_PRIZE_LIST,
						BCnWidgetType.REFUSED_PRIZE_LIST
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small HighlightList layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createHighlightListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.HIGHLIGHT_LIST
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small UserList layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createUserListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.USER_LIST
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small User account groupList layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createUserAccountGroupListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.USER_ACCOUNT_GROUP_LIST
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small quartz job list layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createQuartzJobListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.QUARTZ_JOB_LIST
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small prize list layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createPrizeListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.PRIZE_LIST
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	private static BCigdLayoutConfigurationOTO createTrophiesSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.TROPHY_OVERVIEW,
						BCnWidgetType.ACTIVE_TROPHY_LIST,
						BCnWidgetType.INACTIVE_TROPHY_LIST
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

	/**
	 * @return small mailing list layout configuration
	 */
	private static BCigdLayoutConfigurationOTO createMailingListSmallLayoutConfiguration() {

		BCigdLayoutConfigurationOTO layoutConfigurationOTO = new BCcgdLayoutConfigurationOTO();
		layoutConfigurationOTO.setLayoutType(BCnLayoutType.SMALL);

		List<BCiColumnConfigurationOTO> columnConfigurationList = Stream.of(
				getColumnConfiguration(
						4,
						true,
						BCnWidgetType.MAILING_LIST
				)
		).collect(Collectors.toList());

		layoutConfigurationOTO.setColumnConfigurationList(columnConfigurationList);

		return layoutConfigurationOTO;
	}

}