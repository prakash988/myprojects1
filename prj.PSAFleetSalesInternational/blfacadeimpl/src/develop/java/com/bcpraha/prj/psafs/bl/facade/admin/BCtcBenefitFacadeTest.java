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
import com.bcpraha.prj.psafs.bl.facade.admin.benefit.BCiBenefitTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.benefit.BCsBenefitFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCcgdChangedBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCcgdNewBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiChangedBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiNewBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCigdChangedBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCigdNewBenefitITO;

/**
 * <p>
 * Title: {@link BCtcBenefitFacadeTest}
 * </p>
 * <p>
 * Description: Benefit facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 28/05/2021 09:33
 */
public class BCtcBenefitFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiBenefitFacade benefitFacade;

	private final BCiBenefitTestParameter benefitTestParameter;

	/**
	 * Constructs {@link BCtcBenefitFacadeTest}.
	 *
	 * @param aBenefitFacadeTestParameter benefit test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsBenefitFacadeTestParameterProvider.class)
	public BCtcBenefitFacadeTest(BCiBenefitTestParameter aBenefitFacadeTestParameter) {
		benefitTestParameter = aBenefitFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return benefitTestParameter;
	}

	/**
	 * Tests {@link BCiBenefitFacade#getBenefitBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetBenefitBrowseView() {
		testBrowseViewMethod(benefitFacade::getBenefitBrowseView, null,
				BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.BENEFIT_NAME, benefitTestParameter.getExpectedBenefitCount(),
				benefitTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBenefitFacade#getBenefitBrowseExportAsyncProcess(BCiExportDataFilterITO)} (BCiExportDataFilterITO)}.
	 */
	@Test
	public void testGetBenefitBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(benefitFacade::getBenefitBrowseExportAsyncProcess, null,
				BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.class, benefitTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiBenefitFacade#getBenefitDetail(BCcDataId)}.
	 */
	@Test
	public void testGetBenefitDetail() {
		testViewDetailMethod(
				benefitTestParameter.getBenefitId(),
				benefitFacade::getBenefitDetail,
				benefitTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBenefitFacade#getBenefitDetailForNew()}.
	 */
	@Test
	public void testGetBenefitDetailForNew() {
		BCiMethodCallResult<BCiBenefitDetailOTO> result = BCsAssert.assertMethodCall(
				() -> benefitFacade.getBenefitDetailForNew(),
				benefitTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBenefitDetailOTO benefitDetailOTO = result.getResult();
		Assert.assertNotNull(benefitDetailOTO);
	}

	/**
	 * Tests {@link BCiBenefitFacade#createBenefit(BCiNewBenefitITO)}.
	 */
	@Test
	public void testCreateBenefit() {
		final BCigdNewBenefitITO newBenefitITO = new BCcgdNewBenefitITO();
		newBenefitITO.setBenefitCode(benefitTestParameter.getBenefitName());
		newBenefitITO.setBenefitName(benefitTestParameter.getBenefitName());
		newBenefitITO.setMarketId(benefitTestParameter.getMarketId());
		newBenefitITO.setDefaultDescription("Benefit Description");

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> benefitFacade.createBenefit(newBenefitITO),
				benefitTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId benefitId = result.getResult();
		BCiBenefitDetailOTO benefitDetailOTO = benefitFacade.getBenefitDetail(benefitId);

		Assert.assertNotNull(benefitDetailOTO);
		Assert.assertEquals(benefitDetailOTO.getBenefitName(), newBenefitITO.getBenefitName());
		Assert.assertEquals(benefitDetailOTO.getMarket().getId(), newBenefitITO.getMarketId());
	}

	/**
	 * Tests {@link BCiBenefitFacade#modifyBenefit(BCiChangedBenefitITO)}.
	 */
	@Test
	public void testModifyBenefit() {
		BCcDataId benefitId = benefitTestParameter.getBenefitId();

		if (benefitId == null) {
			return;
		}

		BCiMethodCallResult<BCiBenefitDetailOTO> getBenefitDetailResult = BCsAssert.assertMethodCall(
				() -> benefitFacade.getBenefitDetail(benefitId),
				benefitTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getBenefitDetailResult.isTestSkipped()) {
			return;
		}

		BCiBenefitDetailOTO benefitDetailOTO = getBenefitDetailResult.getResult();

		BCigdChangedBenefitITO changedBenefitITO = new BCcgdChangedBenefitITO();
		changedBenefitITO.setBenefitId(benefitDetailOTO.getBenefitId());
		changedBenefitITO.setBenefitName(benefitTestParameter.getBenefitName());
		changedBenefitITO.setChangeTimestamp(benefitDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyBenefitResult = BCsAssert.assertMethodCall(
				() -> benefitFacade.modifyBenefit(changedBenefitITO),
				benefitTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyBenefitResult.isTestSkipped()) {
			return;
		}

		BCiBenefitDetailOTO modifiedBenefitDetail = benefitFacade.getBenefitDetail(benefitId);
		Assert.assertNotNull(modifiedBenefitDetail);
		Assert.assertEquals(modifiedBenefitDetail.getBenefitName(), benefitTestParameter.getBenefitName());
	}

	/**
	 * Tests {@link BCiBenefitFacade#deleteBenefit(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteBenefit() {
		testDeleteMethod(
				benefitTestParameter.getBenefitId(),
				benefitFacade::deleteBenefit,
				benefitFacade::getBenefitDetail,
				benefitTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBenefitFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = benefitFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiBenefitFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = benefitFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

}