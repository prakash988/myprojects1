package com.bcpraha.prj.psafs.bl.facade.admin;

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
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.salesarea.BCiSalesAreaTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.salesarea.BCsSalesAreaFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCcgdChangedSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCcgdNewSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiNewSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCigdChangedSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCigdNewSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcSalesAreaFacadeTest}
 * </p>
 * <p>
 * Description: Sales Area Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/06/2021 19:50
 */
public class BCtcSalesAreaFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSalesAreaFacade salesAreaFacade;

	private final BCiSalesAreaTestParameter salesAreaTestParameter;

	/**
	 * Constructs {@link BCtcSalesAreaFacadeTest}.
	 *
	 * @param aSalesAreaFacadeTestParameter sales area test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsSalesAreaFacadeTestParameterProvider.class)
	public BCtcSalesAreaFacadeTest(BCiSalesAreaTestParameter aSalesAreaFacadeTestParameter) {
		salesAreaTestParameter = aSalesAreaFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return salesAreaTestParameter;
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getSalesAreaBrowseView(BCnSalesAreaType, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSalesAreaBrowseView() {
		testBrowseViewMethod(
				aDataFilterITO -> salesAreaFacade.getSalesAreaBrowseView(salesAreaTestParameter.getSalesAreaType(), aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.SALES_AREA_NAME,
				salesAreaTestParameter.getExpectedSalesAreaCount(),
				salesAreaTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getSalesAreaBrowseExportAsyncProcess(BCnSalesAreaType, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSalesAreaBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				aExportDataFilterITO -> salesAreaFacade.getSalesAreaBrowseExportAsyncProcess(salesAreaTestParameter.getSalesAreaType(), aExportDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.class,
				salesAreaTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getSalesAreaDetail(BCcDataId)}.
	 */
	@Test
	public void testGetSalesAreaDetail() {
		testViewDetailMethod(
				salesAreaTestParameter.getSalesAreaId(),
				salesAreaFacade::getSalesAreaDetail,
				salesAreaTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getSalesAreaDetailForNew(BCnSalesAreaType)}
	 */
	@Test
	public void testGetSalesAreaDetailForNew() {

		BCiMethodCallResult<BCiSalesAreaDetailOTO> creationSalesAreaResult = BCsAssert.assertMethodCall(
				() -> salesAreaFacade.getSalesAreaDetailForNew(salesAreaTestParameter.getSalesAreaType()),
				salesAreaTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (creationSalesAreaResult.isTestSkipped()) {
			return;
		}

		BCiSalesAreaDetailOTO salesAreaDetailOTO = creationSalesAreaResult.getResult();
		Assert.assertNotNull(salesAreaDetailOTO);
		Assert.assertEquals(salesAreaDetailOTO.getSalesAreaType(), salesAreaTestParameter.getSalesAreaType());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#createSalesArea(BCiNewSalesAreaITO)}
	 */
	@Test
	public void testCreateSalesArea() {

		List<BCiKeyValueOTO<BCcDataId, String>> availableDealerSalesAreaList = salesAreaFacade.getAvailableDealerSalesAreaList(
				salesAreaTestParameter.getMarketId(),
				salesAreaTestParameter.getMandantId(),
				null,
				salesAreaTestParameter.getSalesAreaType());

		List<BCcDataId> dealerSalesAreaIdList = availableDealerSalesAreaList.stream().map(BCiKeyValueOTO::getId).limit(2).collect(Collectors.toList());

		BCigdNewSalesAreaITO salesAreaITO = new BCcgdNewSalesAreaITO();
		salesAreaITO.setMarketId(salesAreaTestParameter.getMarketId());
		salesAreaITO.setMandantId(salesAreaTestParameter.getMandantId());
		salesAreaITO.setSalesAreaType(salesAreaTestParameter.getSalesAreaType());
		salesAreaITO.setSalesAreaName("salesName");
		salesAreaITO.setResponsibleUserId(salesAreaTestParameter.getResponsibleUserId());
		salesAreaITO.setIsDefault(salesAreaTestParameter.getIsDefault());
		salesAreaITO.setDealerSalesAreaIdList(dealerSalesAreaIdList);

		BCiMethodCallResult<BCcDataId> creationSalesAreaResult = BCsAssert.assertMethodCall(
				() -> salesAreaFacade.createSalesArea(salesAreaITO),
				salesAreaTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (creationSalesAreaResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(creationSalesAreaResult.getResult());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#modifySalesArea(com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiChangedSalesAreaITO)}.
	 */
	@Test
	public void testModifySalesArea() {
		BCcDataId salesAreaId = salesAreaTestParameter.getSalesAreaId();

		if (salesAreaId == null) {
			return;
		}

		BCiMethodCallResult<BCiSalesAreaDetailOTO> getSalesAreaDetailResult = BCsAssert.assertMethodCall(
				() -> salesAreaFacade.getSalesAreaDetail(salesAreaId),
				salesAreaTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getSalesAreaDetailResult.isTestSkipped()) {
			return;
		}

		BCiSalesAreaDetailOTO salesAreaDetailOTO = getSalesAreaDetailResult.getResult();

		List<BCcDataId> dealerSalesAreaIdList = salesAreaDetailOTO.getDealerSalesAreaList().stream().map(BCiKeyValueOTO::getId).collect(
				Collectors.toList());

		BCigdChangedSalesAreaITO salesAreaITO = new BCcgdChangedSalesAreaITO();
		salesAreaITO.setSalesAreaId(salesAreaDetailOTO.getSalesAreaId());
		salesAreaITO.setSalesAreaName("salesName");
		salesAreaITO.setResponsibleUserId(salesAreaTestParameter.getResponsibleUserId());
		salesAreaITO.setIsDefault(salesAreaTestParameter.getIsDefault());
		salesAreaITO.setDealerSalesAreaIdList(dealerSalesAreaIdList);
		salesAreaITO.setChangeTimestamp(salesAreaDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifySalesAreaResult = BCsAssert.assertMethodCall(
				() -> salesAreaFacade.modifySalesArea(salesAreaITO),
				salesAreaTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifySalesAreaResult.isTestSkipped()) {
			return;
		}

		BCiSalesAreaDetailOTO modifiedSalesAreaDetailOTO = salesAreaFacade.getSalesAreaDetail(salesAreaId);
		Assert.assertNotNull(modifiedSalesAreaDetailOTO);
		Assert.assertEquals(modifiedSalesAreaDetailOTO.getSalesAreaName(), salesAreaITO.getSalesAreaName());
		Assert.assertEquals(salesAreaTestParameter.getResponsibleUserId() == null, salesAreaDetailOTO.getResponsibleUser() == null);
		if (salesAreaTestParameter.getResponsibleUserId() != null) {
			Assert.assertEquals(modifiedSalesAreaDetailOTO.getResponsibleUser().getId(), salesAreaTestParameter.getResponsibleUserId());
		}
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#deleteSalesArea(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSalesArea() {
		BCcDataId salesAreaId = salesAreaTestParameter.getSalesAreaId();

		if (salesAreaId == null) {
			return;
		}

		BCiMethodCallResult<BCiSalesAreaDetailOTO> getSalesAreaDetailResult = BCsAssert.assertMethodCall(
				() -> salesAreaFacade.getSalesAreaDetail(salesAreaId),
				salesAreaTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getSalesAreaDetailResult.isTestSkipped()) {
			return;
		}

		BCiSalesAreaDetailOTO salesAreaDetailOTO = getSalesAreaDetailResult.getResult();

		BCsAssert.assertMethodCall(
				() -> salesAreaFacade.deleteSalesArea(salesAreaId, salesAreaDetailOTO.getChangeTimestamp()),
				salesAreaTestParameter.getExpectedExceptions().getExpectedDeletionException());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getAvailableResponsibleUserList(BCcDataId, BCcDataId, BCnSalesAreaType, String)}
	 */
	@Test
	public void testGetAvailableResponsibleUserList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableResponsibleUserList = salesAreaFacade.getAvailableResponsibleUserList(
				salesAreaTestParameter.getMarketId(),
				salesAreaTestParameter.getMandantId(),
				salesAreaTestParameter.getSalesAreaType(),
				salesAreaTestParameter.getUserSearchPattern());

		Assert.assertNotNull(availableResponsibleUserList);
		Assert.assertEquals(availableResponsibleUserList.size(), salesAreaTestParameter.getExpectedAvailableResponsibleUserCount());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getAvailableDealerSalesAreaList(BCcDataId, BCcDataId, BCcDataId, BCnSalesAreaType)}
	 */
	@Test
	public void testGetAvailableDealerSalesAreaList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableDealerSalesAreaList = salesAreaFacade.getAvailableDealerSalesAreaList(
				salesAreaTestParameter.getMarketId(),
				salesAreaTestParameter.getMandantId(),
				salesAreaTestParameter.getSalesAreaId(),
				salesAreaTestParameter.getSalesAreaType());

		Assert.assertNotNull(availableDealerSalesAreaList);
		Assert.assertEquals(availableDealerSalesAreaList.size(), salesAreaTestParameter.getExpectedAvailableDealerSalesAreaCount());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getAvailableMarketList()}
	 */
	@Test
	public void testGetAvailableMarketListForNewCarModel() {

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = salesAreaFacade.getAvailableMarketList();

		Assert.assertNotNull(marketList);
		Assert.assertFalse(marketList.isEmpty());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getAvailableMandantList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantListForNewCarModel() {

		List<BCiMandantKeyValueOTO> mandantList = salesAreaFacade.getAvailableMandantList(salesAreaTestParameter.getMarketId());

		Assert.assertNotNull(mandantList);
		Assert.assertFalse(mandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = salesAreaFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiSalesAreaFacade#getAvailableFilterMandantList()}.
	 */
	@Test
	public void testGetAvailableFilterMandantList() {
		List<BCnMandant> availableFilterMandantList = salesAreaFacade.getAvailableFilterMandantList();
		Assert.assertNotNull(availableFilterMandantList);
		Assert.assertFalse(availableFilterMandantList.isEmpty());
	}
}