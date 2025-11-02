package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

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
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.kamdistrict.BCiKamDistrictTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.kamdistrict.BCsKamDistrictFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCcgdChangedKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCcgdNewKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiChangedKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiNewKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCigdChangedKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCigdNewKamDistrictITO;

/**
 * <p>
 * Title: {@link BCtcKamDistrictFacadeTest}
 * </p>
 * <p>
 * Description: KAM district facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18/12/2020 10:33
 */
public class BCtcKamDistrictFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiKamDistrictFacade kamDistrictFacade;

	private final BCiKamDistrictTestParameter kamDistrictTestParameter;

	/**
	 * Constructs {@link BCtcKamDistrictFacadeTest}.
	 *
	 * @param aKamDistrictFacadeTestParameter KAM district test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsKamDistrictFacadeTestParameterProvider.class)
	public BCtcKamDistrictFacadeTest(BCiKamDistrictTestParameter aKamDistrictFacadeTestParameter) {
		kamDistrictTestParameter = aKamDistrictFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return kamDistrictTestParameter;
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#getKamDistrictBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetKamDistrictBrowseView() {
		testBrowseViewMethod(kamDistrictFacade::getKamDistrictBrowseView, null,
				BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.KAM_DISTRICT_NAME, kamDistrictTestParameter.getExpectedKamDistrictCount(),
				kamDistrictTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#getKamDistrictBrowseExportAsyncProcess(BCiExportDataFilterITO)}.
	 */
	@Test
	public void testGetKamDistrictBrowseExport() {
		testBrowseExportAsyncMethod(kamDistrictFacade::getKamDistrictBrowseExportAsyncProcess, null,
				BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.class, kamDistrictTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#getKamDistrictDetail(BCcDataId)}.
	 */
	@Test
	public void testGetKamDistrictDetail() {
		testViewDetailMethod(
				kamDistrictTestParameter.getKamDistrictId(),
				kamDistrictFacade::getKamDistrictDetail,
				kamDistrictTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#getKamDistrictDetailForNew()}.
	 */
	@Test
	public void testGetKamDistrictDetailForNew() {
		BCiMethodCallResult<BCiKamDistrictDetailOTO> result = BCsAssert.assertMethodCall(
				() -> kamDistrictFacade.getKamDistrictDetailForNew(),
				kamDistrictTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiKamDistrictDetailOTO kamDistrictDetailOTO = result.getResult();
		Assert.assertNotNull(kamDistrictDetailOTO);
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#createKamDistrict(BCiNewKamDistrictITO)}.
	 */
	@Test
	public void testCreateKamDistrict() {
		final BCigdNewKamDistrictITO newKamDistrictITO = new BCcgdNewKamDistrictITO();
		newKamDistrictITO.setKamDistrictName(kamDistrictTestParameter.getKamDistrictName());
		newKamDistrictITO.setMarketId(kamDistrictTestParameter.getMarketId());
		newKamDistrictITO.setResponsibleUserId(kamDistrictTestParameter.getResponsibleUserId());

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> kamDistrictFacade.createKamDistrict(newKamDistrictITO),
				kamDistrictTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId kamDistrictId = result.getResult();
		BCiKamDistrictDetailOTO kamDistrictDetailOTO = kamDistrictFacade.getKamDistrictDetail(kamDistrictId);

		Assert.assertNotNull(kamDistrictDetailOTO);
		Assert.assertEquals(kamDistrictDetailOTO.getKamDistrictName(), newKamDistrictITO.getKamDistrictName());
		Assert.assertEquals(kamDistrictDetailOTO.getMarket().getId(), newKamDistrictITO.getMarketId());
		Assert.assertEquals(kamDistrictTestParameter.getResponsibleUserId() == null, kamDistrictDetailOTO.getResponsibleUser() == null);
		if (kamDistrictTestParameter.getResponsibleUserId() != null) {
			Assert.assertEquals(kamDistrictDetailOTO.getResponsibleUser().getId(), newKamDistrictITO.getResponsibleUserId());
		}
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#modifyKamDistrict(BCiChangedKamDistrictITO)}.
	 */
	@Test
	public void testModifyKamDistrict() {
		BCcDataId kamDistrictId = kamDistrictTestParameter.getKamDistrictId();

		if (kamDistrictId == null) {
			return;
		}

		BCiMethodCallResult<BCiKamDistrictDetailOTO> getKamDistrictDetailResult = BCsAssert.assertMethodCall(
				() -> kamDistrictFacade.getKamDistrictDetail(kamDistrictId),
				kamDistrictTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getKamDistrictDetailResult.isTestSkipped()) {
			return;
		}

		BCiKamDistrictDetailOTO kamDistrictDetailOTO = getKamDistrictDetailResult.getResult();

		BCigdChangedKamDistrictITO changedKamDistrictITO = new BCcgdChangedKamDistrictITO();
		changedKamDistrictITO.setKamDistrictId(kamDistrictDetailOTO.getKamDistrictId());
		changedKamDistrictITO.setKamDistrictName(kamDistrictTestParameter.getKamDistrictName());
		changedKamDistrictITO.setChangeTimestamp(kamDistrictDetailOTO.getChangeTimestamp());
		changedKamDistrictITO.setResponsibleUserId(kamDistrictTestParameter.getResponsibleUserId());

		BCiMethodCallResult<Void> modifyKamDistrictResult = BCsAssert.assertMethodCall(
				() -> kamDistrictFacade.modifyKamDistrict(changedKamDistrictITO),
				kamDistrictTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyKamDistrictResult.isTestSkipped()) {
			return;
		}

		BCiKamDistrictDetailOTO modifiedKamDistrictDetail = kamDistrictFacade.getKamDistrictDetail(kamDistrictId);
		Assert.assertNotNull(modifiedKamDistrictDetail);
		Assert.assertEquals(modifiedKamDistrictDetail.getKamDistrictName(), kamDistrictTestParameter.getKamDistrictName());
		Assert.assertEquals(kamDistrictTestParameter.getResponsibleUserId() == null, kamDistrictDetailOTO.getResponsibleUser() == null);
		if (kamDistrictTestParameter.getResponsibleUserId() != null) {
			Assert.assertEquals(modifiedKamDistrictDetail.getResponsibleUser().getId(), kamDistrictTestParameter.getResponsibleUserId());
		}
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#deleteKamDistrict(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteKamDistrict() {
		testDeleteMethod(
				kamDistrictTestParameter.getKamDistrictId(),
				kamDistrictFacade::deleteKamDistrict,
				kamDistrictFacade::getKamDistrictDetail,
				kamDistrictTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#getAvailableResponsibleUserList(BCcDataId, String)}.
	 */
	@Test
	public void testGetAvailableResponsibleUserList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableResponsibleUserList = kamDistrictFacade.getAvailableResponsibleUserList(
				kamDistrictTestParameter.getMarketId(), kamDistrictTestParameter.getUserSearchPattern());

		Assert.assertNotNull(availableResponsibleUserList);
		Assert.assertEquals(availableResponsibleUserList.size(), kamDistrictTestParameter.getExpectedAvailableResponsibleUserCount());
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = kamDistrictFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiKamDistrictFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = kamDistrictFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

}