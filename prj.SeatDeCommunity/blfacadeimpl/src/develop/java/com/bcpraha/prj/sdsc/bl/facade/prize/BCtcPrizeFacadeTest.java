package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.io.InputStream;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCigdExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeAcceptanceITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiAcceptedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiNewPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeAcceptanceDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeAcceptanceITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiRefusedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCigdPrizeAcceptanceITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCnPrizeAcceptanceDecisionType;

/**
 * <p>
 * Title: {@link BCtcPrizeFacadeTest}
 * </p>
 * <p>
 * Description: test case for the prize facade.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 5/3/2019 12:06 PM
 */
public class BCtcPrizeFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiPrizeTestParameter prizeTestParameter;

	@Autowired
	private BCiPrizeFacade prizeFacade;

	@Autowired
	private BCiDocumentFacade documentFacade;

	/**
	 * Constructs {@link BCtcPrizeFacadeTest}
	 *
	 * @param aPrizeTestParameter prize test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPrizeFacadeTestParameterProvider.class)
	public BCtcPrizeFacadeTest(BCiPrizeTestParameter aPrizeTestParameter) {
		super();
		prizeTestParameter = aPrizeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return prizeTestParameter;
	}

	/**
	 * Tests {@link BCiPrizeFacade#modifySalesmanPrizeViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifySalesmanPrizeOverviewViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = prizeFacade.modifySalesmanPrizeViewConfiguration(
						BCsTestViewConfigurationHelper.createPrizeSalesmanPrizeOverviewViewConfiguration());
				return viewConfigurationOTO;
			}, prizeTestParameter.getExpectedSalesmanPrizeWidgetList());

			return null;

		}, prizeTestParameter.getExpectedExceptions().getExpectedSalesmanPrizeViewConfigurationModificationException());

	}

	/**
	 * Tests {@link BCiPrizeFacade#getAcceptedPrizeBrowseView(Integer, BCiDataFilterITO)}
	 */
	@Test
	public void testGetAcceptedPrizeBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {

					assertDataBrowseViewMethodCall(() -> {
						BCiAcceptedPrizeBrowseViewOTO acceptedPrizeBrowseViewOTO = prizeFacade.getAcceptedPrizeBrowseView(
								prizeTestParameter.getYear(),
								BCsFilterUtils.createFilter());
						return acceptedPrizeBrowseViewOTO;
					}, prizeTestParameter.getExpectedAcceptedPrizeCount());
					return null;
				}, prizeTestParameter.getExpectedExceptions().getExpectedAcceptedPrizeListViewException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getAcceptedPrizeBrowseExportAsyncProcess(Integer, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetAcceptedPrizeBrowseExportAsyncProcess() {
		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.PRIZE_ACCEPTED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR },
						null);

		assertDataGenerationAsyncMethodCall(
				() -> prizeFacade.getAcceptedPrizeBrowseExportAsyncProcess(prizeTestParameter.getYear(), filter),
				prizeTestParameter.getExpectedExceptions().getExpectedAcceptedPrizeListExportException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getProfitTaxationReportAsyncProcess(Integer)}
	 */
	@Test
	public void testGetProfitTaxationReportAsyncProcess() {

		assertDataGenerationAsyncMethodCall(
				() -> prizeFacade.getProfitTaxationReportAsyncProcess(prizeTestParameter.getYear()),
				prizeTestParameter.getExpectedExceptions().getExpectedProfitTaxationReportException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getAvailableProfitTaxationYearList()}
	 */
	@Test
	public void testGetAvailableProfitTaxationYearList() {

		BCiMethodCallResult<List<Integer>> methodCallResult = BCsAssert.assertMethodCall(
				() -> prizeFacade.getAvailableProfitTaxationYearList(),
				prizeTestParameter.getExpectedExceptions().getExpectedAvailableProfitTaxationYearListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<Integer> availableProfitTaxationYearList = methodCallResult.getResult();

		if (availableProfitTaxationYearList.size() == 0) {
			return;
		}

		int lastYear = Integer.MAX_VALUE;
		for (Integer year : availableProfitTaxationYearList) {
			Assert.assertTrue(lastYear > year);
			lastYear = year;
		}
	}

	/**
	 * Tests {@link BCiPrizeFacade#getNewPrizeBrowseView(Integer, BCiDataFilterITO)}
	 */
	@Test
	public void testGetNewPrizeBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {

					assertDataBrowseViewMethodCall(() -> {
						BCiNewPrizeBrowseViewOTO newPrizeBrowseViewOTO = prizeFacade.getNewPrizeBrowseView(
								prizeTestParameter.getYear(),
								BCsFilterUtils.createFilter());
						return newPrizeBrowseViewOTO;
					}, prizeTestParameter.getExpectedNewPrizeCount());
					return null;
				}, prizeTestParameter.getExpectedExceptions().getExpectedNewPrizeListViewException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getNewPrizeBrowseExportAsyncProcess(Integer, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetNewPrizeBrowseExportAsyncProcess() {

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.PRIZE_NEW_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR },
						null);

		assertDataGenerationAsyncMethodCall(
				() -> prizeFacade.getNewPrizeBrowseExportAsyncProcess(prizeTestParameter.getYear(), filter),
				prizeTestParameter.getExpectedExceptions().getExpectedRefusedPrizeListExportException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getRefusedPrizeBrowseView(Integer, BCiDataFilterITO)}
	 */
	@Test
	public void testGetRefusedPrizeBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCiRefusedPrizeBrowseViewOTO refusedPrizeBrowseViewOTO = prizeFacade.getRefusedPrizeBrowseView(
								prizeTestParameter.getYear(),
								BCsFilterUtils.createFilter());
						return refusedPrizeBrowseViewOTO;
					}, prizeTestParameter.getExpectedRefusedPrizeCount());
					return null;
				}, prizeTestParameter.getExpectedExceptions().getExpectedRefusedPrizeListViewException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getRefusedPrizeBrowseExportAsyncProcess(Integer, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetRefusedPrizeBrowseExportAsyncProcess() {

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.PRIZE_REFUSED_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR },
						null);

		assertDataGenerationAsyncMethodCall(
				() -> prizeFacade.getRefusedPrizeBrowseExportAsyncProcess(prizeTestParameter.getYear(), filter),
				prizeTestParameter.getExpectedExceptions().getExpectedRefusedPrizeListExportException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getPrizeBrowseView(BCcDataId, Integer, Boolean, BCiDataFilterITO)}
	 */
	@Test
	public void testGetPrizeBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {

					assertDataBrowseViewMethodCall(() -> {
						BCiPrizeBrowseViewOTO prizeBrowseViewOTO = prizeFacade.getPrizeBrowseView(null, null, null, BCsFilterUtils.createFilter());
						return prizeBrowseViewOTO;
					}, prizeTestParameter.getExpectedPrizeCount());
					return null;
				}, prizeTestParameter.getExpectedExceptions().getExpectedPrizeListViewException());

	}

	/**
	 * Tests {@link BCiPrizeFacade#getPrizeBrowseExportAsyncProcess(BCcDataId, Integer, Boolean, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetPrizeBrowseExportAsyncProcess() {

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.PRIZE_PRIZE_ITEM_OTO.PRIZE_AVAILABLE_YEAR },
						null);

		assertDataGenerationAsyncMethodCall(
				() -> prizeFacade.getPrizeBrowseExportAsyncProcess(null, prizeTestParameter.getYear(), null, filter),
				prizeTestParameter.getExpectedExceptions().getExpectedPrizeListExportException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getAvailablePrizeDocumentList(BCcDataId)}
	 */
	@Test
	public void testGetAvailablePrizeDocumentList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> prizeFacade.getAvailablePrizeDocumentList(prizeTestParameter.getPrizeId()),
				prizeTestParameter.getExpectedExceptions().getExpectedAvailablePrizeDocumentListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> result = methodCallResult.getResult();
		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiPrizeFacade#modifyPrizeListViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyPrizeListViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = prizeFacade.modifyPrizeListViewConfiguration(
						BCsTestViewConfigurationHelper.createPrizeListViewConfiguration());
				return viewConfigurationOTO;
			}, prizeTestParameter.getExpectedPrizeWidgetList());

			return null;

		}, prizeTestParameter.getExpectedExceptions().getExpectedPrizeViewConfigurationModificationException());

	}

	/**
	 * Tests {@link BCiPrizeFacade#getPrizeAcceptanceData(BCcDataId)}
	 */
	@Test
	public void testGetPrizeAcceptanceData() {

		BCsAssert.assertMethodCall(
				() -> {
					BCiPrizeAcceptanceDataOTO prizeAcceptanceDataOTO = prizeFacade.getPrizeAcceptanceData(prizeTestParameter.getPrizeId());
					return prizeAcceptanceDataOTO;
				}, prizeTestParameter.getExpectedExceptions().getExpectedPrizeAcceptanceDataException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#decidePrizeAcceptance(BCiPrizeAcceptanceITO)}
	 */
	@Test
	public void testDecidePrizeAcceptance() {

		BCiMethodCallResult<BCiPrizeAcceptanceDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() ->
						prizeFacade.getPrizeAcceptanceData(prizeTestParameter.getPrizeId()),
				prizeTestParameter.getExpectedExceptions().getExpectedPrizeAcceptanceDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPrizeAcceptanceDataOTO prizeAcceptanceDataOTO = methodCallResult.getResult();

		BCigdPrizeAcceptanceITO prizeAcceptanceITO = new BCcgdPrizeAcceptanceITO();
		prizeAcceptanceITO.setPrizeId(prizeAcceptanceDataOTO.getPrizeId());
		prizeAcceptanceITO.setAcceptedPrizeCount(1);
		prizeAcceptanceITO.setPrizeAcceptanceDecisionType(BCnPrizeAcceptanceDecisionType.PARTIAL_ACCEPTANCE);

		BCsAssert.assertMethodCall(
				() -> {
					prizeFacade.decidePrizeAcceptance(prizeAcceptanceITO);
					return null;
				},
				prizeTestParameter.getExpectedExceptions().getDecidingPrizeAcceptanceException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#decidePrizeAcceptance(BCiPrizeAcceptanceITO)}
	 */
	@Test
	public void testDecidePrizeAcceptanceRefused() {

		BCiMethodCallResult<BCiPrizeAcceptanceDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() ->
						prizeFacade.getPrizeAcceptanceData(prizeTestParameter.getPrizeId()),
				prizeTestParameter.getExpectedExceptions().getExpectedPrizeAcceptanceDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPrizeAcceptanceDataOTO prizeAcceptanceDataOTO = methodCallResult.getResult();

		BCigdPrizeAcceptanceITO prizeAcceptanceITO = new BCcgdPrizeAcceptanceITO();
		prizeAcceptanceITO.setPrizeId(prizeAcceptanceDataOTO.getPrizeId());
		prizeAcceptanceITO.setAcceptedPrizeCount(0);
		prizeAcceptanceITO.setPrizeAcceptanceDecisionType(BCnPrizeAcceptanceDecisionType.REFUSE);

		BCsAssert.assertMethodCall(
				() -> {
					prizeFacade.decidePrizeAcceptance(prizeAcceptanceITO);
					return null;
				},
				prizeTestParameter.getExpectedExceptions().getDecidingPrizeAcceptanceException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#getPrizeModificationData(BCcDataId)}
	 * SERVICE_PROVIDER
	 */
	@Test
	public void testGetPrizeModificationData() {

		BCsAssert.assertMethodCall(
				() -> {
					BCiPrizeModificationDataOTO prizeModificationDataOTO = prizeFacade.getPrizeModificationData(prizeTestParameter.getPrizeId());
					return prizeModificationDataOTO;
				}, prizeTestParameter.getExpectedExceptions().getExpectedPrizeModificationDataException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#modifyPrize(BCiPrizeITO, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyPrize() {

		BCiPrizeModificationTestParameter prizeModificationTestParameter = this.prizeTestParameter.getPrizeModificationTestParameter();

		BCiMethodCallResult<BCiPrizeModificationDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiPrizeModificationDataOTO prizeModificationDataOTO = prizeFacade.getPrizeModificationData(prizeTestParameter.getPrizeId());
					return prizeModificationDataOTO;
				}, prizeTestParameter.getExpectedExceptions().getExpectedPrizeModificationDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPrizeModificationDataOTO prizeModificationDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(prizeModificationDataOTO);

		BCcgdPrizeITO prizeITO = new BCcgdPrizeITO();
		prizeITO.setActive(prizeModificationTestParameter.isActive());
		prizeITO.setDescription(prizeModificationTestParameter.getDescription());
		prizeITO.setDocumentId(prizeModificationTestParameter.getDocumentId());
		prizeITO.setWonAt(prizeModificationTestParameter.getWonAt());
		prizeITO.setPrizeCount(prizeModificationTestParameter.getPrizeCount());
		prizeITO.setPrizeId(prizeModificationDataOTO.getPrizeId());
		prizeITO.setPrizeRefused(prizeModificationTestParameter.isRefused());
		prizeITO.setSalesmanId(prizeModificationTestParameter.getSalesmanId());
		prizeITO.setChangeTimestamp(prizeModificationDataOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiPrizeModificationResultOTO> modificationResult = BCsAssert.assertMethodCall(
				() -> prizeFacade.modifyPrize(prizeITO, null, BCsFilterUtils.createFilter()),
				this.prizeTestParameter.getExpectedExceptions().getExpectedModifyPrizeException());

		if (modificationResult.isTestSkipped()) {
			return;
		}

		BCiPrizeModificationResultOTO prizeModificationResultOTO = modificationResult.getResult();
		Assert.assertNotNull(prizeModificationResultOTO);
		Assert.assertNotNull(prizeModificationResultOTO.getPrizeRecordPosition());
		Assert.assertTrue(prizeModificationResultOTO.getPrizeRecordPosition().getIsRecordFound());

	}

	/**
	 * Tests {@link BCiPrizeFacade#getImportPrizesAsyncProcess(BCcDataId)}
	 *
	 * @throws Exception expected exceptions
	 */
	@Test
	public void testGetImportPrizesAsyncProcess() throws Exception {

		InputStream is = BCsStreamUtils.loadStream(null, prizeTestParameter.getExpectedImportingPrizeFileName(), true);
		byte[] data = BCsStreamUtils.streamToByteArray(is);

		BCigdDocumentITO documentITO = new BCcgdDocumentITO();
		documentITO.setCreateDate(new Date());
		documentITO.setDocumentData(data);
		documentITO.setDocumentExtension("xlsx");
		documentITO.setDocumentName("prizeImportTemplate");
		documentITO.setTemporary(true);

		BCcDataId documentId = documentFacade.uploadDocument(documentITO);
		Assert.assertNotNull(documentId);

		BCsAssert.assertMethodCall(
				() -> prizeFacade.getImportPrizesAsyncProcess(documentId),
				prizeTestParameter.getExpectedExceptions().getExpectedPrizeImportationException());
	}

	/**
	 * Tests {@link BCiPrizeFacade#acceptPrizes()}
	 */
	@Test(enabled = false)
	public void testAcceptingPrizes() {
		/* this method cant be tested... */

		BCsAssert.assertMethodCall(
				() -> {
					prizeFacade.acceptPrizes();
					return null;
				},
				prizeTestParameter.getExpectedExceptions().getExpectedPrizeAcceptanceException());
	}

}
