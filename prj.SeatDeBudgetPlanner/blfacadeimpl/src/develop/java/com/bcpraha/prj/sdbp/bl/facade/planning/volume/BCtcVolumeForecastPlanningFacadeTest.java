package com.bcpraha.prj.sdbp.bl.facade.planning.volume;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.BCcVolumeForecastPlanningExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.BCcVolumeForecastPlanningTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.BCiVolumeForecastPlanningTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCcgdNewVolumeForecastPlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiNewVolumeForecastPlanITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiNewVolumeForecastPlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiVolumeForecastPlanDetailOTO;

/**
 * <p>
 * Title: {@link BCtcVolumeForecastPlanningFacadeTest}
 * </p>
 * <p>
 * Description: Volume forecast planning facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2022 9:16
 */
public class BCtcVolumeForecastPlanningFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiVolumeForecastPlanningTestParameter volumeForecastPlanningTestParameter;

	@Autowired
	private BCiVolumeForecastPlanningFacade volumeForecastPlanningFacade;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcVolumeForecastPlanningTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AUDI,
				BCsFacadeTestUtils.createPlanningSheetId(3100L),
				BCsFacadeTestUtils.createPlanningInstrumentInputId(19302L),
				BCnDataSourceType.WHOLESALE,
				"volumeForecastPlanTemplateReportFor19302.xlsx",
				new BCcVolumeForecastPlanningExpectedExceptions(
						null,
						null,
						null,
						null,
						null)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcVolumeForecastPlanningFacadeTest}
	 *
	 * @param aVolumeForecastPlanningTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcVolumeForecastPlanningFacadeTest(BCiVolumeForecastPlanningTestParameter aVolumeForecastPlanningTestParameter) {
		super();
		volumeForecastPlanningTestParameter = aVolumeForecastPlanningTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return volumeForecastPlanningTestParameter;
	}

	/**
	 * Tests {@link BCiVolumeForecastPlanningFacade#getNewVolumeForecastPlan(BCcDataId)}}
	 */
	@Test
	public void testGetNewVolumeForecastPlan() {

		BCiMethodCallResult<BCiNewVolumeForecastPlanOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> volumeForecastPlanningFacade.getNewVolumeForecastPlan(volumeForecastPlanningTestParameter.getPlanningInstrumentInputId()),
				volumeForecastPlanningTestParameter.getExpectedExceptions().getExpectedVolumeForecastPlanDetailViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiVolumeForecastPlanningFacade#createVolumeForecastPlan(BCiNewVolumeForecastPlanITO)}
	 *
	 * @throws Exception IllegalArgumentException for invalid source type
	 */
	@Test
	public void testCreateVolumeForecastPlan() throws Exception {

		BCcgdNewVolumeForecastPlanITO newVolumeForecastPlanITO = new BCcgdNewVolumeForecastPlanITO();

		if (volumeForecastPlanningTestParameter.getVolumeForecastPlanFilePath() == null) {
			return;
		}

		BCcDataId documentId = uploadDocument(volumeForecastPlanningTestParameter.getVolumeForecastPlanFilePath());

		newVolumeForecastPlanITO.setPlanningInstrumentInputId(volumeForecastPlanningTestParameter.getPlanningInstrumentInputId());
		newVolumeForecastPlanITO.setDataSourceType(volumeForecastPlanningTestParameter.getDataSourceType());
		newVolumeForecastPlanITO.setDescription("Description");
		newVolumeForecastPlanITO.setDocumentId(documentId);

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> volumeForecastPlanningFacade.createVolumeForecastPlan(newVolumeForecastPlanITO),
				volumeForecastPlanningTestParameter.getExpectedExceptions().getExpectedVolumeForecastPlanCreationException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiVolumeForecastPlanningFacade#getVolumeForecastPlanTemplate(BCcDataId, BCnDataSourceType)}}
	 */
	@Test
	public void testGetVolumeForecastPlanTemplate() {

		BCcDataId planningInstrumentInputId = volumeForecastPlanningTestParameter.getPlanningInstrumentInputId();
		BCnDataSourceType dataSourceType = volumeForecastPlanningTestParameter.getDataSourceType();
		if (planningInstrumentInputId == null && dataSourceType != null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> volumeForecastPlanningFacade.getVolumeForecastPlanTemplate(
						planningInstrumentInputId,
						dataSourceType)),
				volumeForecastPlanningTestParameter.getExpectedExceptions().getExpectedVolumeForecastPlanTemplateGenerationException());
	}

	/**
	 * Tests {@link BCiVolumeForecastPlanningFacade#getVolumeForecastPlanDetail(BCcDataId)}
	 */
	@Test
	public void testGetVolumeForecastPlanDetail() {

		BCiMethodCallResult<BCiVolumeForecastPlanDetailOTO> callResult = BCsAssert.assertMethodCall(
				() -> volumeForecastPlanningFacade.getVolumeForecastPlanDetail(volumeForecastPlanningTestParameter.getVolumeForecastPlanId()),
				volumeForecastPlanningTestParameter.getExpectedExceptions().getExpectedVolumeForecastPlanDetailViewingException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiVolumeForecastPlanningFacade#getVolumeForecastPlanDataExport(BCcDataId)}
	 */
	@Test
	public void testGetVolumeForecastPlanDataExport() {

		BCcDataId volumeForecastPlanId = volumeForecastPlanningTestParameter.getVolumeForecastPlanId();
		if (volumeForecastPlanId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> volumeForecastPlanningFacade.getVolumeForecastPlanDataExport(volumeForecastPlanId)),
				volumeForecastPlanningTestParameter.getExpectedExceptions().getExpectedVolumeForecastPlanDataExportException());
	}

	/**
	 * Tests {@link BCiVolumeForecastPlanningFacade#publishVolumeForecastPlan(BCcDataId, Long)} (BCcDataId)}
	 */
	@Test
	public void testPublishVolumeForecastPlan() {

		BCiMethodCallResult<BCiVolumeForecastPlanDetailOTO> callResult = BCsAssert.assertMethodCall(
				() -> volumeForecastPlanningFacade.getVolumeForecastPlanDetail(volumeForecastPlanningTestParameter.getVolumeForecastPlanId()),
				volumeForecastPlanningTestParameter.getExpectedExceptions().getExpectedVolumeForecastPlanDetailViewingException());

		if (callResult.isTestSkipped()) {
			return;
		}
		BCiVolumeForecastPlanDetailOTO volumeForecastPlanDetailOTO = callResult.getResult();
		Assert.assertNotNull(volumeForecastPlanDetailOTO);

		BCsAssert.assertMethodCall(
				() -> volumeForecastPlanningFacade.publishVolumeForecastPlan(
						volumeForecastPlanDetailOTO.getVolumeForecastPlanId(),
						volumeForecastPlanDetailOTO.getChangeTimestamp()),
				volumeForecastPlanningTestParameter.getExpectedExceptions().getExpectedVolumeForecastPlanDetailViewingException());
	}

}
