package com.bcpraha.prj.sdsc.bl.facade.session;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserSessionInfoOTO;

/**
 * <p>
 * Title: {@link BCtcSessionFacadeTest}
 * </p>
 * <p>
 * Description: Session facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1212 $
 * @date 5.2.2013 22:08:04
 */
public class BCtcSessionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSessionFacade sessionFacade;

	private final BCiSessionTestParameter sessionTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		List<BCcDataId> competitionIdList = Stream.of(
				BCsFacadeTestUtils.createCompetitionId(56L),
				BCsFacadeTestUtils.createCompetitionId(64L),
				BCsFacadeTestUtils.createCompetitionId(65L),
				BCsFacadeTestUtils.createCompetitionId(66L)).collect(
				Collectors.toList());

		// [0]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				"Markus Brown (Administrator)",
				Arrays.asList(
						BCsFacadeTestUtils.createHighlightId(1L),
						BCsFacadeTestUtils.createHighlightId(2L)),
				competitionIdList,
				Stream.of(
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [1]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				"Hans Dampf (Verkäufer Einzelkunden)",
				Arrays.asList(
						BCsFacadeTestUtils.createHighlightId(1L),
						BCsFacadeTestUtils.createHighlightId(2L)),
				competitionIdList,
				Stream.of(
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				1,
				new BCcSessionExpectedExceptions(null)));

		// [2]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				"Volker Racho (Verkäufer Einzelkunden)",
				Arrays.asList(
						BCsFacadeTestUtils.createHighlightId(1L),
						BCsFacadeTestUtils.createHighlightId(2L)),
				competitionIdList,
				Stream.of(
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [3]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				"Herbert Hašler (Serviceleiter)",
				Collections.singletonList(BCsFacadeTestUtils.createHighlightId(1000L)),
				Collections.emptyList(),
				Stream.of(
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [4]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				"Inka Luwak (Serviceberater)",
				Collections.singletonList(BCsFacadeTestUtils.createHighlightId(1000L)),
				Collections.emptyList(),
				Stream.of(
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [5]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				"Artur Rigl (Teiledienstverantwortlicher)",
				Collections.singletonList(
						BCsFacadeTestUtils.createHighlightId(1000L)),
				Collections.emptyList(),
				Stream.of(
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [6]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				"Markus Brown (Administrator)",
				Collections.singletonList(
						BCsFacadeTestUtils.createHighlightId(1000L)),
				Collections.emptyList(),
				Stream.of(
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [7]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				"Gareth James (Mitarbeiter SVC)",
				Collections.singletonList(BCsFacadeTestUtils.createHighlightId(1000L)),
				Collections.emptyList(),
				Stream.of(
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [8]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				"Trevor Hastie (Teiledienstmitarbeiter)",
				Collections.singletonList(BCsFacadeTestUtils.createHighlightId(1000L)),
				Collections.emptyList(),
				Stream.of(
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [9]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				"Marten Engel (Moderator Aftersales)",
				Collections.singletonList(BCsFacadeTestUtils.createHighlightId(1000L)),
				Collections.emptyList(),
				Stream.of(
						BCnWidgetType.HIGHLIGHT,
						BCnWidgetType.SEARCH,
						BCnWidgetType.ACTIVITY_LIST,
						BCnWidgetType.LOGGED_IN_MEMBER_LIST,
						BCnWidgetType.NEW_MEMBER_LIST).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		// [10]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				"Julian Hertzberg ($Geschäftsführer#)",
				Collections.emptyList(),
//				Collections.emptyList(),
				competitionIdList,
				Stream.of(
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW,
						BCnWidgetType.COMPETITION_OVERVIEW).collect(Collectors.toList()),
				0,
				new BCcSessionExpectedExceptions(null)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSessionFacadeTest}
	 *
	 * @param aSessionTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSessionFacadeTest(BCiSessionTestParameter aSessionTestParameter) {
		super();
		sessionTestParameter = aSessionTestParameter;
	}

	/**
	 * Tests {@link BCiSessionFacade#getUserSessionInfo()}
	 */
	@Test
	public void testGetUserSessionInfo() {
		BCiUserSessionInfoOTO userSessionInfoTO = sessionFacade.getUserSessionInfo();
		Assert.assertNotNull(userSessionInfoTO);
		Assert.assertEquals(userSessionInfoTO.getDisplayName(), sessionTestParameter.getExpectedDisplayName());
		Assert.assertEquals(userSessionInfoTO.getSystemNotificationList().size(), sessionTestParameter.getExpectedNotificationCount());
	}

	/**
	 * Tests {@link BCiSessionFacade#modifyHomeViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyHomeViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(
					() -> {
						BCiViewConfigurationOTO viewConfigurationOTO = sessionFacade.modifyHomeViewConfiguration(BCsTestViewConfigurationHelper.createHomeViewConfiguration());
						assertHighlightAndCompetitionOverview(viewConfigurationOTO);
						return viewConfigurationOTO;
					},
					sessionTestParameter.getExpectedHomeWidgetList());

			return null;

		}, sessionTestParameter.getExpectedExceptions().getExpectedModifyHomeViewConfigurationException());
	}

	private void assertHighlightAndCompetitionOverview(BCiViewConfigurationOTO aViewConfigurationOTO) {

		Set<BCcDataId> expectedHighlightIdList = new HashSet<>(sessionTestParameter.getExpectedHighlightIdList());
		Set<BCcDataId> expectedCompetitionIdList = new HashSet<>(sessionTestParameter.getExpectedCompetitionIdList());

		for (BCiLayoutConfigurationOTO layoutConfigurationOTO : aViewConfigurationOTO.getLayoutConfigurationList()) {
			for (BCiColumnConfigurationOTO columnConfigurationOTO : layoutConfigurationOTO.getColumnConfigurationList()) {
				for (BCiWidgetConfigurationOTO widgetConfigurationOTO : columnConfigurationOTO.getWidgetConfigurationList()) {

					BCiWidgetContextDataOTO widgetContextData = widgetConfigurationOTO.getWidgetContextData();

					if (BCnWidgetType.HIGHLIGHT.equals(widgetConfigurationOTO.getWidgetType())) {
						Assert.assertNotNull(widgetContextData);

						BCcDataId highlightId = ((BCiHighlightContextDataOTO) widgetContextData).getHighlightId();
						Assert.assertNotNull(highlightId);
						Assert.assertTrue(expectedHighlightIdList.remove(highlightId));
					}
					else if (BCnWidgetType.COMPETITION_OVERVIEW.equals(widgetConfigurationOTO.getWidgetType())) {
						Assert.assertNotNull(widgetContextData);

						BCcDataId competitionId = ((BCiCompetitionContextDataOTO) widgetContextData).getCompetitionId();
						Assert.assertNotNull(competitionId);
						Assert.assertTrue(expectedCompetitionIdList.remove(competitionId));
					}
				}
			}
		}
		Assert.assertTrue(expectedHighlightIdList.isEmpty());
		Assert.assertTrue(expectedCompetitionIdList.isEmpty());
	}

	/**
	 * Tests {@link BCiSessionFacade#getCurrentUserDisplayName()}
	 */
	@Test
	public void testGetCurrentUserDisplayName() {

		String userDisplayName = sessionFacade.getCurrentUserDisplayName();
		Assert.assertEquals(userDisplayName, sessionTestParameter.getExpectedDisplayName());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return sessionTestParameter;
	}

}
