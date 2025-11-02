package com.bcpraha.prj.psafs.bl.facade.extsys;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCcgdExternalSystemExportSchedulerITO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemExportSchedulerITO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdExternalSystemExportSchedulerITO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnExternalSystemExportType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcExternalSystemFacadeTest}
 * </p>
 * <p>
 * Description: External System Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.10.2019 10:24
 */
public class BCtcExternalSystemFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	private final BCiExternalSystemFacadeTestParameter externalSystemFacadeTestParameter;

	/**
	 * Constructs {@link BCtcExternalSystemFacadeTest}
	 *
	 * @param aExternalSystemFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsExternalSystemFacadeTestParameterProvider.class)
	public BCtcExternalSystemFacadeTest(BCiExternalSystemFacadeTestParameter aExternalSystemFacadeTestParameter) {
		super();
		externalSystemFacadeTestParameter = aExternalSystemFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#getExternalSystemExportScheduler()}
	 */
	@Test
	public void testGetExternalSystemExportScheduler() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.getExternalSystemExportScheduler(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalSystemDataExportSchedulingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#getScheduleExternalSystemDataExportAsyncProcess(BCiExternalSystemExportSchedulerITO)}
	 */
	@Test
	public void testGetScheduleExternalSystemDataExportAsyncProcess() {
		for (BCnExternalSystemExportType exportType : BCnExternalSystemExportType.values()) {
			assertExportSchedulingAsyncProcess(exportType);
		}
	}

	private void assertExportSchedulingAsyncProcess(BCnExternalSystemExportType aExportType) {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> externalSystemFacade.getAvailableMarketListForExport(aExportType),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalSystemDataExportSchedulingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = methodCallResult.getResult();
		Assert.assertFalse(marketList.isEmpty());

		for (BCiKeyValueOTO<BCcDataId, String> keyValueOTO : marketList) {
			List<BCiMandantKeyValueOTO> mandantListForExport = externalSystemFacade.getAvailableMandantListForExport(
					keyValueOTO.getId(),
					aExportType);
			Assert.assertFalse(mandantListForExport.isEmpty());

			List<BCcDataId> mandantList = mandantListForExport.stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());

			BCigdExternalSystemExportSchedulerITO externalSystemExportSchedulerITO = new BCcgdExternalSystemExportSchedulerITO();
			externalSystemExportSchedulerITO.setExportType(aExportType);
			externalSystemExportSchedulerITO.setMandantList(mandantList);
			externalSystemExportSchedulerITO.setMarketId(keyValueOTO.getId());
			externalSystemExportSchedulerITO.setOnlyActiveOrApprovedProtocolsIncluded(true);
			externalSystemExportSchedulerITO.setExportFullCustomerHierarchy(false);
			externalSystemExportSchedulerITO.setIncludeHistoricCustomerRelations(false);

			externalSystemFacade.getScheduleExternalSystemDataExportAsyncProcess(externalSystemExportSchedulerITO);
		}
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#getScheduleExternalFadInitDataExportAsyncProcess()}
	 */
	@Test
	public void testGetScheduleExternalFadInitDataExportAsyncProcess() {

		assertAsyncProcessMethodCall(
				() -> externalSystemFacade.getScheduleExternalFadInitDataExportAsyncProcess(),
				Void.class,
				externalSystemFacadeTestParameter.getExternalSystemTestParameter().getExpectedExceptions().getExpectedExternalFadDataExportSchedulingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#getExternalSystemLogBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetExternalSystemLogBrowseView() {
		BCiExternalSystemLogTestParameter externalSystemLogTestParameter = externalSystemFacadeTestParameter.getExternalSystemLogTestParameter();

		BCsAssert.assertMethodCall(
				() -> {
					final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

					assertDataBrowseViewMethodCall(
							() -> externalSystemFacade.getExternalSystemLogBrowseView(dataFilterITO),
							externalSystemLogTestParameter.getExpectedExternalSystemLogCount());
				},
				externalSystemLogTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Test {@link BCiExternalSystemFacade#getExternalSystemLogBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetExternalSystemLogBrowseExportAsyncProcess() {
		BCiExternalSystemLogTestParameter externalSystemLogTestParameter = externalSystemFacadeTestParameter.getExternalSystemLogTestParameter();

		testBrowseExportAsyncMethod(externalSystemFacade::getExternalSystemLogBrowseExportAsyncProcess, null,
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_ITEM_OTO.class, externalSystemLogTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#updateExternalArcadData()}
	 */
	@Test
	public void testUpdateExternalArcadData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.updateExternalArcadData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalArcadDataUpdatingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalArcadData()}
	 */
	@Test
	public void importExternalArcadData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalArcadData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalArcadDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalGeosData()}
	 */
	@Test
	public void importExternalGeosData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalGeosData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalGeosDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalFpcData()}
	 */
	@Test
	public void importExternalFpcData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalFpcData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalFpcDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalCronosData()}
	 */
	@Test
	public void importExternalCronosData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalCronosData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalCronosDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#importExternalIsisData()}
	 */
	@Test
	public void importExternalIsisData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.importExternalIsisData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalIsisDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#exportExternalReclidData()}
	 */
	@Test
	public void exportExternalReclidData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.exportExternalReclidData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalReclidDataExportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#exportExternalOptimizedReclidData()}
	 */
	@Test
	public void exportExternalOptimizedReclidData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.exportExternalOptimizedReclidData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalReclidDataExportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#exportExternalIfdbData()}
	 */
	@Test
	public void exportExternalIfdbData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.exportExternalIfdbData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalIfdbDataExportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#exportExternalFtData()}
	 */
	@Test
	public void exportExternalFtData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.exportExternalFtData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalFtDataExportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#exportExternalFadData()}
	 */
	@Test
	public void exportExternalFtFinancialApprovalData() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalSystemFacade.exportExternalFadData(),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalFadDataExportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#getImportExternalFadDataAsyncProcess()}
	 */
	@Test
	public void testGetImportExternalFadDataAsyncProcess() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		assertAsyncProcessMethodCall(
				() -> externalSystemFacade.getImportExternalFadDataAsyncProcess(),
				Void.class,
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalFadDataImportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#getExportC1stInitDataAsyncProcess(BCnCustomerCareType, boolean)}
	 */
	@Test
	public void testGetExportExternalC1stInitDataAsyncProcess() {
		BCiExternalSystemTestParameter externalSystemTestParameter = externalSystemFacadeTestParameter.getExternalSystemTestParameter();

		assertDataGenerationAsyncMethodCall(
				() -> externalSystemFacade.getExportC1stInitDataAsyncProcess(null, false),
				externalSystemTestParameter.getExpectedExceptions().getExpectedExternalC1stInitDataExportingException());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#getAvailableFilterMarketNameListForExternalSystemLog()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		List<BCiKeyValueOTO<String, String>> marketNameList = externalSystemFacade.getAvailableFilterMarketNameListForExternalSystemLog();

		Assert.assertNotNull(marketNameList);
		Assert.assertFalse(marketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiExternalSystemFacade#getAvailableFilterMandantListExternalSystemLog()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		List<BCnMandant> mandantList = externalSystemFacade.getAvailableFilterMandantListExternalSystemLog();

		Assert.assertNotNull(mandantList);
		Assert.assertFalse(mandantList.isEmpty());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return externalSystemFacadeTestParameter;
	}
}
