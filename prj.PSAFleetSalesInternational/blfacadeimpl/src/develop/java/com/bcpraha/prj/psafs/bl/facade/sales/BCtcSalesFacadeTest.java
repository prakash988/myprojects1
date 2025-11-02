package com.bcpraha.prj.psafs.bl.facade.sales;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;

/**
 * <p>
 * Title: {@link BCtcSalesFacadeTest}
 * </p>
 * <p>
 * Description: sales analysis facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/24/2021 11:26 PM
 */
public class BCtcSalesFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSalesFacade salesFacade;

	private final BCiSalesFacadeTestParameter salesFacadeTestParameter;

	/**
	 * Constructs {@link BCtcSalesFacadeTest}
	 *
	 * @param aSalesFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsSalesFacadeTestParameterProvider.class)
	public BCtcSalesFacadeTest(BCiSalesFacadeTestParameter aSalesFacadeTestParameter) {
		super();
		salesFacadeTestParameter = aSalesFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return salesFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiSalesFacade#updateSales(boolean)}
	 */
	@Test
	public void testUpdateSales() {

		BCsAssert.assertMethodCall(
				() -> salesFacade.updateSales(true),
				salesFacadeTestParameter.getSalesTestParameter().getExpectedExceptions().getExpectedSalesUpdatingException());

	}

	/**
	 * Tests {@link BCiSalesFacade#getSalesAnalysisBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetSalesAnalysisBrowseView() {

		BCiSalesAnalysisTestParameter salesAnalysisTestParameter = salesFacadeTestParameter.getSalesAnalysisTestParameter();

		testBrowseViewMethod(
				salesFacade::getSalesAnalysisBrowseView,
				null,
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.SALES_ID,
				salesAnalysisTestParameter.getExpectedSalesAnalysisCount(),
				salesAnalysisTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSalesFacade#getSalesAnalysisBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSalesAnalysisBrowseExportAsyncProcess() {

		BCiSalesAnalysisTestParameter salesAnalysisTestParameter = salesFacadeTestParameter.getSalesAnalysisTestParameter();

		testBrowseExportAsyncMethod(
				salesFacade::getSalesAnalysisBrowseExportAsyncProcess,
				salesAnalysisTestParameter.getSalesAnalysisFilterCondition(),
				BCcgTOMetadata.SALES_SALES_ANALYSIS_ITEM_OTO.class,
				salesAnalysisTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSalesFacade#getSalesDetail(BCcDataId)}
	 */
	@Test
	public void testGetSalesDetail() {

		BCiSalesTestParameter salesTestParameter = salesFacadeTestParameter.getSalesTestParameter();

		testViewDetailMethod(
				salesTestParameter.getSaleId(),
				salesFacade::getSalesDetail,
				salesTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSalesFacade#getUpdateSelectedSalesDataAsyncProcess(BCiDataFilterITO)}
	 */
	@Test
	public void testUpdateSalesData() {

		BCiSalesAnalysisTestParameter salesAnalysisTestParameter = salesFacadeTestParameter.getSalesAnalysisTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		assertAsyncProcessMethodCall(
				() -> salesFacade.getUpdateSelectedSalesDataAsyncProcess(dataFilterITO),
				Void.class,
				salesAnalysisTestParameter.getExpectedExceptions().getExpectedSalesAnalysisDataUpdatingException());
	}
}
