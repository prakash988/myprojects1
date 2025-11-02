package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.community.report.BCcReportExpectedExceptions;
import com.bcpraha.prj.sdsc.bl.facade.community.report.BCcReportTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.community.report.BCiReportExpectedExceptions;
import com.bcpraha.prj.sdsc.bl.facade.community.report.BCiReportTestParameter;

/**
 * <p>
 * Title: {@link BCtcReportFacadeTest}
 * </p>
 * <p>
 * Description: report facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/4/2020 9:22 AM
 */
public class BCtcReportFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiReportFacade reportFacade;

	private final BCiReportTestParameter reportTestParameter;

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return reportTestParameter;
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiReportExpectedExceptions noExpectedExceptions = new BCcReportExpectedExceptions(null);

		// [0]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN_JOB,
						noExpectedExceptions));

		// [1]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		// [2]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.SERVICE_MANAGER_HASLER,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		// [3]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		// [4]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		// [5]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		// [6]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		// [7]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.SPARE_PARTS_HASTIE,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		// [8]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		// [9]
		parameterBag.add(
				new BCcReportTestParameter(
						BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
						new BCcReportExpectedExceptions(
								AccessDeniedException.class)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcReportFacadeTest}
	 *
	 * @param aReportFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcReportFacadeTest(BCiReportTestParameter aReportFacadeTestParameter) {
		super();
		reportTestParameter = aReportFacadeTestParameter;
	}

	/**
	 * Tests
	 * {@link BCiReportFacade#getCommunityStatisticsReport(BCcDataId, Date, Date)}
	 */
	@Test
	public void testGetSalesObjectivesReport() {

		Calendar instance = Calendar.getInstance();
		instance.set(2020, Calendar.JANUARY, 13);
		Date startDate = BCsDateTimeUtils.getEndOfDay(instance);

		instance.set(2020, Calendar.JANUARY, 20);
		Date endDate = BCsDateTimeUtils.getEndOfDay(instance);

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> reportFacade.getCommunityStatisticsReport(BCsFacadeTestUtils.createDepartmentId(1L), startDate, endDate),
				reportTestParameter.getExpectedExceptions().getCommunityStatisticsReportGenerationExpectedException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId documentId = methodCallResult.getResult();

		Assert.assertNotNull(documentId);
		BCiDocumentOTO documentOTO = getDocument(documentId);

		Assert.assertNotNull(documentOTO);
		Assert.assertNotNull(documentOTO.getDocumentName());
		Assert.assertNotNull(documentOTO.getDocumentExtension());
		Assert.assertTrue(documentOTO.getDocumentData().length > 0);

//		FileOutputStream fileOutputStream = new FileOutputStream("C:/Users/marketa.jarkovska/Desktop/"
//				+ documentOTO.getDocumentName() + "." + documentOTO.getDocumentExtension());
//		fileOutputStream.write(documentOTO.getDocumentData());
//
//		fileOutputStream.close();
	}
}
