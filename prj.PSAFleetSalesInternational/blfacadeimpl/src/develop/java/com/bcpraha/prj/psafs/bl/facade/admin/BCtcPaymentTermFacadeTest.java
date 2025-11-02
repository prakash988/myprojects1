package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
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
import com.bcpraha.prj.psafs.bl.facade.admin.paymentterm.BCiPaymentTermApprovalTypeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.paymentterm.BCiPaymentTermFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.paymentterm.BCiPaymentTermLeadTimeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.paymentterm.BCiPaymentTermLeadTimeTypeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.paymentterm.BCsPaymentTermFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdChangedPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdChangedPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdNewPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdNewPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermApprovalTypeAuthorizationItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiChangedPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiChangedPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiNewPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiNewPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeAuthorizationItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdChangedPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdChangedPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdNewPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdNewPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCigdPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;

/**
 * <p>
 * Title: {@link BCtcPaymentTermFacadeTest}
 * </p>
 * <p>
 * Description: Payment term facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 21.03.2023 16:02
 */
public class BCtcPaymentTermFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPaymentTermFacade paymentTermFacade;

	private final BCiPaymentTermFacadeTestParameter paymentTermFacadeTestParameter;

	/**
	 * Constructs {@link BCtcPaymentTermFacadeTest}.
	 *
	 * @param aPaymentTermFacadeTestParameter payment term facade test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPaymentTermFacadeTestParameterProvider.class)
	public BCtcPaymentTermFacadeTest(BCiPaymentTermFacadeTestParameter aPaymentTermFacadeTestParameter) {
		paymentTermFacadeTestParameter = aPaymentTermFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return paymentTermFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermLeadTimeBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetPaymentTermLeadTimeBrowseView() {
		BCiPaymentTermLeadTimeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTestParameter();

		testBrowseViewMethod(
				paymentTermFacade::getPaymentTermLeadTimeBrowseView,
				null,
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_DETAIL_OTO.PAYMENT_TERM_LEAD_TIME_CODE,
				testParameter.getExpectedPaymentTermLeadTimeCount(),
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermLeadTimeBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetPaymentTermLeadTimeBrowseExportAsyncProcess() {

		BCiPaymentTermLeadTimeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTestParameter();

		testBrowseExportAsyncMethod(
				paymentTermFacade::getPaymentTermLeadTimeBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_ITEM_OTO.class,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermLeadTimeDetail(BCcDataId)}
	 */
	@Test
	public void testGetPaymentTermLeadTimeDetail() {
		BCiPaymentTermLeadTimeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTestParameter();

		testViewDetailMethod(
				testParameter.getPaymentTermLeadTimeId(),
				paymentTermFacade::getPaymentTermLeadTimeDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermLeadTimeDetailForNew()}
	 */
	@Test
	public void testGetPaymentTermLeadTimeDetailForNew() {
		BCiPaymentTermLeadTimeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTestParameter();

		BCiMethodCallResult<BCiPaymentTermLeadTimeDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.getPaymentTermLeadTimeDetailForNew(),
				testParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPaymentTermLeadTimeDetailOTO paymentTermLeadTimeDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(paymentTermLeadTimeDetailOTO);
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#createPaymentTermLeadTime(BCiNewPaymentTermLeadTimeITO)}
	 */
	@Test
	public void testCreatePaymentTermLeadTime() {
		BCiPaymentTermLeadTimeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTestParameter();

		BCigdNewPaymentTermLeadTimeITO newPaymentTermLeadTimeITO = new BCcgdNewPaymentTermLeadTimeITO();
		fillPaymentTermLeadTimeITO(newPaymentTermLeadTimeITO);

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.createPaymentTermLeadTime(newPaymentTermLeadTimeITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId paymentTermLeadTimeId = result.getResult();
		Assert.assertNotNull(paymentTermLeadTimeId);

		BCiPaymentTermLeadTimeDetailOTO paymentTermLeadTimeDetailOTO = paymentTermFacade.getPaymentTermLeadTimeDetail(paymentTermLeadTimeId);
		Assert.assertNotNull(paymentTermLeadTimeDetailOTO);

		Assert.assertEquals(paymentTermLeadTimeDetailOTO.getPaymentTermLeadTimeCode(), testParameter.getPaymentTermLeadTimeCode());
		Assert.assertEquals(paymentTermLeadTimeDetailOTO.getLeadTimeInDays(), testParameter.getLeadTimeInDays());
		Assert.assertEquals(paymentTermLeadTimeDetailOTO.isActive(), testParameter.isActive());
	}

	BCigdPaymentTermLeadTimeITO fillPaymentTermLeadTimeITO(BCigdPaymentTermLeadTimeITO aPaymentTermLeadTimeITO) {

		BCiPaymentTermLeadTimeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTestParameter();

		aPaymentTermLeadTimeITO.setPaymentTermLeadTimeCode(testParameter.getPaymentTermLeadTimeCode());
		aPaymentTermLeadTimeITO.setLeadTimeInDays(testParameter.getLeadTimeInDays());
		aPaymentTermLeadTimeITO.setActive(testParameter.isActive());
		aPaymentTermLeadTimeITO.setActiveMarketIdList(testParameter.getActiveMarketIdList());

		return aPaymentTermLeadTimeITO;
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#modifyPaymentTermLeadTime(BCiChangedPaymentTermLeadTimeITO)}
	 */
	@Test
	public void testModifyPaymentTermLeadTime() {
		BCiPaymentTermLeadTimeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTestParameter();

		BCcDataId paymentTermLeadTimeId = testParameter.getPaymentTermLeadTimeId();
		if (paymentTermLeadTimeId == null) {
			return;
		}

		BCiMethodCallResult<BCiPaymentTermLeadTimeDetailOTO> getDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.getPaymentTermLeadTimeDetail(paymentTermLeadTimeId),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());
		if (getDetailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiPaymentTermLeadTimeDetailOTO paymentTermLeadTimeDetailOTO = getDetailMethodCallResult.getResult();

		BCigdChangedPaymentTermLeadTimeITO changedPaymentTermLeadTimeITO = new BCcgdChangedPaymentTermLeadTimeITO();
		fillPaymentTermLeadTimeITO(changedPaymentTermLeadTimeITO);
		changedPaymentTermLeadTimeITO.setPaymentTermLeadTimeId(paymentTermLeadTimeId);
		changedPaymentTermLeadTimeITO.setPaymentTermLeadTimeCode(paymentTermLeadTimeDetailOTO.getPaymentTermLeadTimeCode());
		changedPaymentTermLeadTimeITO.setLeadTimeInDays(paymentTermLeadTimeDetailOTO.getLeadTimeInDays());
		changedPaymentTermLeadTimeITO.setChangeTimestamp(paymentTermLeadTimeDetailOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(
				() -> paymentTermFacade.modifyPaymentTermLeadTime(changedPaymentTermLeadTimeITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

		BCiPaymentTermLeadTimeDetailOTO changedPaymentTermLeadTimeDetailOTO = paymentTermFacade.getPaymentTermLeadTimeDetail(
				paymentTermLeadTimeId);
		Assert.assertNotNull(changedPaymentTermLeadTimeDetailOTO);

		Assert.assertEquals(changedPaymentTermLeadTimeDetailOTO.isActive(), testParameter.isActive());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#deletePaymentTermLeadTime(BCcDataId, Long)}
	 */
	@Test
	public void testDeletePaymentTermLeadTime() {
		BCiPaymentTermLeadTimeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTestParameter();

		testDeleteMethod(
				testParameter.getPaymentTermLeadTimeId(),
				paymentTermFacade::deletePaymentTermLeadTime,
				paymentTermFacade::getPaymentTermLeadTimeDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermLeadTimeTypeBrowseView(BCiDataFilterITO)}.
	 */
	@Test
	public void testGetPaymentTermLeadTimeTypeBrowseView() {
		BCiPaymentTermLeadTimeTypeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTypeTestParameter();

		testBrowseViewMethod(
				paymentTermFacade::getPaymentTermLeadTimeTypeBrowseView,
				null,
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME,
				testParameter.getExpectedPaymentTermLeadTimeTypeCount(),
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermLeadTimeTypeBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetPaymentTermLeadTimeTypeBrowseExportAsyncProcess() {

		BCiPaymentTermLeadTimeTypeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTypeTestParameter();

		testBrowseExportAsyncMethod(
				paymentTermFacade::getPaymentTermLeadTimeTypeBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_FLAT_ITEM_OTO.class,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermLeadTimeTypeDetail(BCcDataId)}
	 */
	@Test
	public void testGetPaymentTermLeadTimeTypeDetail() {
		BCiPaymentTermLeadTimeTypeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTypeTestParameter();

		testViewDetailMethod(
				testParameter.getPaymentTermLeadTimeTypeId(),
				paymentTermFacade::getPaymentTermLeadTimeTypeDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermLeadTimeTypeDetailForNew()}
	 */
	@Test
	public void testGetPaymentTermLeadTimeTypeDetailForNew() {
		BCiPaymentTermLeadTimeTypeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTypeTestParameter();

		BCiMethodCallResult<BCiPaymentTermLeadTimeTypeDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.getPaymentTermLeadTimeTypeDetailForNew(),
				testParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPaymentTermLeadTimeTypeDetailOTO paymentTermLeadTimeTypeDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(paymentTermLeadTimeTypeDetailOTO);
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#createPaymentTermLeadTimeType(BCiNewPaymentTermLeadTimeTypeITO)}
	 */
	@Test
	public void testCreatePaymentTermLeadTimeType() {
		BCiPaymentTermLeadTimeTypeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTypeTestParameter();

		BCigdNewPaymentTermLeadTimeTypeITO newPaymentTermLeadTimeTypeITO = new BCcgdNewPaymentTermLeadTimeTypeITO();
		fillPaymentTermLeadTimeTypeITO(newPaymentTermLeadTimeTypeITO, null);

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.createPaymentTermLeadTimeType(newPaymentTermLeadTimeTypeITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId paymentTermLeadTimeTypeId = result.getResult();
		Assert.assertNotNull(paymentTermLeadTimeTypeId);

		BCiPaymentTermLeadTimeTypeDetailOTO paymentTermLeadTimeTypeDetailOTO = paymentTermFacade.getPaymentTermLeadTimeTypeDetail(
				paymentTermLeadTimeTypeId);
		Assert.assertNotNull(paymentTermLeadTimeTypeDetailOTO);

		Assert.assertEquals(paymentTermLeadTimeTypeDetailOTO.getPaymentTermLeadTimeTypeName(), testParameter.getPaymentTermLeadTimeTypeName());
		Assert.assertEquals(paymentTermLeadTimeTypeDetailOTO.getPaymentTermLeadTimeTypeCode(), testParameter.getPaymentTermLeadTimeTypeCode());
		Assert.assertEquals(paymentTermLeadTimeTypeDetailOTO.isActive(), testParameter.isActive());
	}

	BCigdPaymentTermLeadTimeTypeITO fillPaymentTermLeadTimeTypeITO(
			BCigdPaymentTermLeadTimeTypeITO aPaymentTermLeadTimeTypeITO,
			BCiPaymentTermLeadTimeTypeDetailOTO aPaymentTermLeadTimeTypeDetailOTO) {

		BCiPaymentTermLeadTimeTypeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTypeTestParameter();

		aPaymentTermLeadTimeTypeITO.setPaymentTermLeadTimeTypeName(testParameter.getPaymentTermLeadTimeTypeName());
		aPaymentTermLeadTimeTypeITO.setPaymentTermLeadTimeTypeCode(aPaymentTermLeadTimeTypeDetailOTO == null
				? testParameter.getPaymentTermLeadTimeTypeCode()
				: aPaymentTermLeadTimeTypeDetailOTO.getPaymentTermLeadTimeTypeCode());
		aPaymentTermLeadTimeTypeITO.setPaymentTermLeadTimeTypeName(aPaymentTermLeadTimeTypeDetailOTO == null
				? testParameter.getPaymentTermLeadTimeTypeName()
				: aPaymentTermLeadTimeTypeDetailOTO.getPaymentTermLeadTimeTypeName());
		aPaymentTermLeadTimeTypeITO.setActive(testParameter.isActive());
		aPaymentTermLeadTimeTypeITO.setActiveMarketIdList(testParameter.getActiveMarketIdList());

		return aPaymentTermLeadTimeTypeITO;
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#modifyPaymentTermLeadTimeType(BCiChangedPaymentTermLeadTimeTypeITO)}
	 */
	@Test
	public void testModifyPaymentTermLeadTimeType() {
		BCiPaymentTermLeadTimeTypeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTypeTestParameter();

		BCcDataId paymentTermLeadTimeTypeId = testParameter.getPaymentTermLeadTimeTypeId();
		if (paymentTermLeadTimeTypeId == null) {
			return;
		}

		BCiMethodCallResult<BCiPaymentTermLeadTimeTypeDetailOTO> getDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.getPaymentTermLeadTimeTypeDetail(
						paymentTermLeadTimeTypeId),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());
		if (getDetailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiPaymentTermLeadTimeTypeDetailOTO paymentTermLeadTimeTypeDetailOTO = getDetailMethodCallResult.getResult();

		BCigdChangedPaymentTermLeadTimeTypeITO changedPaymentTermLeadTimeTypeITO = new BCcgdChangedPaymentTermLeadTimeTypeITO();
		fillPaymentTermLeadTimeTypeITO(changedPaymentTermLeadTimeTypeITO, paymentTermLeadTimeTypeDetailOTO);
		changedPaymentTermLeadTimeTypeITO.setPaymentTermLeadTimeTypeId(paymentTermLeadTimeTypeId);
		changedPaymentTermLeadTimeTypeITO.setChangeTimestamp(paymentTermLeadTimeTypeDetailOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(
				() -> paymentTermFacade.modifyPaymentTermLeadTimeType(changedPaymentTermLeadTimeTypeITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

		BCiPaymentTermLeadTimeTypeDetailOTO changedPaymentTermLeadTimeTypeDetailOTO = paymentTermFacade.getPaymentTermLeadTimeTypeDetail(
				paymentTermLeadTimeTypeId);
		Assert.assertNotNull(changedPaymentTermLeadTimeTypeDetailOTO);

		Assert.assertEquals(changedPaymentTermLeadTimeTypeDetailOTO.isActive(), testParameter.isActive());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#deletePaymentTermLeadTimeType(BCcDataId, Long)}
	 */
	@Test
	public void testDeletePaymentTermLeadTimeType() {
		BCiPaymentTermLeadTimeTypeTestParameter testParameter = paymentTermFacadeTestParameter.getPaymentTermLeadTimeTypeTestParameter();

		testDeleteMethod(
				testParameter.getPaymentTermLeadTimeTypeId(),
				paymentTermFacade::deletePaymentTermLeadTimeType,
				paymentTermFacade::getPaymentTermLeadTimeTypeDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getPaymentTermApprovalTypeDetail()}
	 */
	@Test
	public void testGetPaymentTermApprovalTypeDetail() {
		BCiPaymentTermApprovalTypeTestParameter paymentTermApprovalTypeTestParameter = paymentTermFacadeTestParameter.getPaymentTermApprovalTypeTestParameter();

		BCiMethodCallResult<BCiPaymentTermApprovalTypeDetailOTO> result = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.getPaymentTermApprovalTypeDetail(),
				paymentTermApprovalTypeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPaymentTermApprovalTypeDetailOTO paymentTermApprovalTypeDetailOTO = result.getResult();

		Assert.assertNotNull(paymentTermApprovalTypeDetailOTO);
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#modifyPaymentTermApprovalType(BCiPaymentTermApprovalTypeITO)}
	 */
	@Test
	public void testModifyPaymentTermApprovalType() {
		BCiPaymentTermApprovalTypeTestParameter paymentTermApprovalTypeTestParameter = paymentTermFacadeTestParameter.getPaymentTermApprovalTypeTestParameter();

		BCiMethodCallResult<BCiPaymentTermApprovalTypeDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.getPaymentTermApprovalTypeDetail(),
				paymentTermApprovalTypeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}

		BCiPaymentTermApprovalTypeDetailOTO paymentTermApprovalTypeDetailOTO = detailResult.getResult();

		Assert.assertNotNull(paymentTermApprovalTypeDetailOTO);

//		List<BCiPaymentTermApprovalTypeAuthorizationItemITO> list = paymentTermApprovalTypeDetailOTO.getAuthorizationList().stream().map(a -> {
//					BCcgdPaymentTermApprovalTypeAuthorizationItemITO itemITO = new BCcgdPaymentTermApprovalTypeAuthorizationItemITO();
//					itemITO.setRanking(a.getRanking());
//					itemITO.setPaymentTermApprovalAuthorizationGroupId(a.getPaymentTermApprovalAuthorizationGroup().getId());
//					return itemITO;
//				}
//		).collect(Collectors.toList());

		List<BCiPaymentTermApprovalTypeAuthorizationItemITO> list = new ArrayList<>();
		for (Pair<BCcDataId, Integer> pair : paymentTermApprovalTypeTestParameter.getPaymentTermApprovalAuthorizationGroupPairList()) {
			BCcgdPaymentTermApprovalTypeAuthorizationItemITO itemITO = new BCcgdPaymentTermApprovalTypeAuthorizationItemITO();
			itemITO.setPaymentTermApprovalAuthorizationGroupId(pair.getLeft());
			itemITO.setRanking(pair.getRight());
			list.add(itemITO);
		}

		BCcgdPaymentTermApprovalTypeITO paymentTermApprovalTypeITO = new BCcgdPaymentTermApprovalTypeITO();
		paymentTermApprovalTypeITO.setMarketId(paymentTermApprovalTypeDetailOTO.getMarket().getId());
		paymentTermApprovalTypeITO.setChangeTimestamp(paymentTermApprovalTypeDetailOTO.getChangeTimestamp());
		paymentTermApprovalTypeITO.setAuthorizationList(list);

		BCsAssert.assertMethodCall(
				() -> paymentTermFacade.modifyPaymentTermApprovalType(paymentTermApprovalTypeITO),
				paymentTermApprovalTypeTestParameter.getExpectedExceptions().getExpectedModificationException());

		BCiMethodCallResult<BCiPaymentTermApprovalTypeDetailOTO> newDetailResult = BCsAssert.assertMethodCall(
				() -> paymentTermFacade.getPaymentTermApprovalTypeDetail(),
				paymentTermApprovalTypeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (newDetailResult.isTestSkipped()) {
			return;
		}

		BCiPaymentTermApprovalTypeDetailOTO newPaymentTermApprovalTypeDetailOTO = newDetailResult.getResult();

		Assert.assertNotNull(newPaymentTermApprovalTypeDetailOTO);
	}

	/**
	 * Tests {@link BCiPaymentTermFacade#getAvailablePaymentTermApprovalAuthorizationGroupList(List)}
	 */
	@Test
	public void testGetAvailableDealerSalesAreaList() {

		BCiPaymentTermApprovalTypeTestParameter paymentTermApprovalTypeTestParameter = paymentTermFacadeTestParameter.getPaymentTermApprovalTypeTestParameter();

		List<BCcDataId> collect = paymentTermApprovalTypeTestParameter.getPaymentTermApprovalAuthorizationGroupPairList().stream().map(Pair::getLeft).collect(
				Collectors.toList());

		List<BCiKeyValueOTO<BCcDataId, String>> availableDealerSalesAreaList = paymentTermFacade.getAvailablePaymentTermApprovalAuthorizationGroupList(
				collect);

		Assert.assertNotNull(availableDealerSalesAreaList);
		Assert.assertFalse(availableDealerSalesAreaList.isEmpty());

		for (BCiKeyValueOTO<BCcDataId, String> keyValueOTO : availableDealerSalesAreaList) {
			Assert.assertFalse(collect.contains(keyValueOTO.getId()));
		}

	}
}
