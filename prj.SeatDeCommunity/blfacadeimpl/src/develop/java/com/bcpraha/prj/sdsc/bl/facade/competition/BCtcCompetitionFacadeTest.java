package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.Iterator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionOverviewOTO;

/**
 * <p>
 * Title: {@link BCtcCompetitionFacadeTest}
 * </p>
 * <p>
 * Description: Test case for the Competition Facade.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/25/2019 9:16 AM
 */
public class BCtcCompetitionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCompetitionFacade competitionFacade;

	private final BCiCompetitionTestParameter competitionTestParameter;

	/**
	 * @return bag of test parameters.
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(20L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [1]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [2]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [3]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [4]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [5]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [6]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [7]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [8]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [9]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [10]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [11]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [12]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [13]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [14]
		parameterBag.add(new BCcCompetitionTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createCompetitionId(49L),
				BCsFacadeTestUtils.createCompetitionOverviewId(25L),
				Stream.of(BCnWidgetType.COMPETITION_INTRODUCTION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_INFORMATION).collect(Collectors.toList()),
				Stream.of(BCnWidgetType.COMPETITION_RULES).collect(Collectors.toList()),
				new BCcCompetitionExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		return parameterBag.getData();
	}

	/**
	 * @param aCompetitionTestParameter competition test parameter.
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcCompetitionFacadeTest(BCiCompetitionTestParameter aCompetitionTestParameter) {
		super();
		competitionTestParameter = aCompetitionTestParameter;
	}

	/**
	 * Test {@link BCiCompetitionFacade#modifyCompetitionIntroductionViewConfiguration(BCcDataId, BCiViewConfigurationOTO)}  }
	 */
	@Test
	public void testModifyCompetitionIntroductionViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {

				BCiViewConfigurationOTO viewConfigurationOTO = competitionFacade.modifyCompetitionIntroductionViewConfiguration(
						competitionTestParameter.getCompetitionId(),
						BCsTestViewConfigurationHelper.createCompetitionIntroductionViewConfiguration());

				return viewConfigurationOTO;

			}, competitionTestParameter.getExpectedCompetitionIntroductionViewConfigurationWidgetList());

			return null;

		}, competitionTestParameter.getExpectedExceptions().getExpectedModifyCompetitionIntroductionViewConfigurationException());

	}

	/**
	 * Test {@link BCiCompetitionFacade#modifyCompetitionInformationViewConfiguration(BCcDataId, BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyCompetitionInformationViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {

				BCiViewConfigurationOTO viewConfigurationOTO = competitionFacade.modifyCompetitionInformationViewConfiguration(
						competitionTestParameter.getCompetitionId(),
						BCsTestViewConfigurationHelper.createCompetitionInformationViewConfiguration());

				return viewConfigurationOTO;
			}, competitionTestParameter.getExpectedCompetitionInformationViewConfigurationWidgetList());

			return null;

		}, competitionTestParameter.getExpectedExceptions().getExpectedModifyCompetitionInformationViewConfigurationException());

	}

	/**
	 * Test {@link BCiCompetitionFacade#modifyCompetitionRulesViewConfiguration(BCcDataId, BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyCompetitionRulesViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {

				BCiViewConfigurationOTO viewConfigurationOTO = competitionFacade.modifyCompetitionRulesViewConfiguration(
						competitionTestParameter.getCompetitionId(),
						BCsTestViewConfigurationHelper.createCompetitionRulesViewConfiguration());
				return viewConfigurationOTO;
			}, competitionTestParameter.getExpectedCompetitionRulesViewConfigurationWidgetList());

			return null;

		}, competitionTestParameter.getExpectedExceptions().getExpectedModifyCompetitionRulesViewConfigurationException());
	}

	/**
	 * Test {@link BCiCompetitionFacade#getCompetitionOverview(BCcDataId)}
	 */
	@Test
	public void testGetCompetitionOverview() {

		BCcDataId competitionOverviewId = competitionTestParameter.getCompetitionOverviewId();
		BCiMethodCallResult<BCiCompetitionOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> competitionFacade.getCompetitionOverview(competitionOverviewId),
				competitionTestParameter.getExpectedExceptions().getExpectedGetCompetitionOverviewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCompetitionOverviewOTO competitionOverviewOTO = methodCallResult.getResult();
		Assert.assertNotNull(competitionOverviewOTO);

	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return competitionTestParameter;
	}
}
