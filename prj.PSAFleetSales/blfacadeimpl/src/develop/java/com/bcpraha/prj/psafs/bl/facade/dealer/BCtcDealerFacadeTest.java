package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdChangedDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdChangedDealerITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdChangedDealerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdChangedDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdChangedDealerITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCigdChangedDealerPersonITO;

/**
 * <p>
 * Title: {@link BCtcDealerFacadeTest}
 * </p>
 * <p>
 * Description: Dealer facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 27. 11. 2013 11:03:33
 */
public class BCtcDealerFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiDealerFacade dealerFacade;

	@Autowired
	private BCiSessionFacade sessionFacade;

	private final BCiDealerFacadeTestParameter dealerFacadeTestParameter;

	/**
	 * Constructs {@link BCtcDealerFacadeTest}
	 *
	 * @param aDealerFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsDealerFacadeTestParametersProvider.class)
	public BCtcDealerFacadeTest(BCiDealerFacadeTestParameter aDealerFacadeTestParameter) {
		super();
		dealerFacadeTestParameter = aDealerFacadeTestParameter;
	}

	// -------------------DEALER TESTING-------------------

	/**
	 * Tests {@link BCiDealerFacade#findDealers(String)}
	 */
	@Test
	public void testFindDealers() {
		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerFacade.findDealers(dealerFacadeTestParameter.getDealerTestParameter().getDealerSearchPattern());
		Assert.assertNotNull(dealerList);

		Assert.assertEquals(dealerList.size(), dealerFacadeTestParameter.getDealerTestParameter().getExpectedDealerCount().intValue());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerBrowseItem(BCcDataId)}
	 *
	 */
	@Test
	public void testGetDealerBrowseItem() {

		BCiDealerTestParameter dealerTestParameter = dealerFacadeTestParameter.getDealerTestParameter();
		final BCcDataId dealerId = dealerTestParameter.getDealerId();

		BCiMethodCallResult<BCiDealerItemOTO> getDealerBrowseItemResult = BCsAssert.assertMethodCall(() -> {

			BCiDealerItemOTO dealerItemOTO = dealerFacade.getDealerBrowseItem(dealerId);

			return dealerItemOTO;
		}, dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedBrowseViewException());

		if (getDealerBrowseItemResult.isTestSkipped()) {
			return;
		}

		BCiDealerItemOTO dealerItemOTO = getDealerBrowseItemResult.getResult();
		Assert.assertNotNull(dealerItemOTO);
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#getDealerBrowseView(com.bcpraha.common.common.filter.BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetDealerBrowseView() {

		final BCcFilterBinaryCondition<String> criteria;
		if (dealerFacadeTestParameter.getDealerTestParameter().getDealerSearchPattern() == null) {
			criteria = null;
		}
		else {
			criteria = BCsFilterUtils.createCondition(
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER,
					BCnComparisonOperator.STARTS_WITH,
					dealerFacadeTestParameter.getDealerTestParameter().getDealerSearchPattern());
		}

		BCsAssert.assertMethodCall(() -> {

			final BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(criteria);

			assertDataBrowseViewMethodCall(() -> {
				BCiDealerBrowseViewOTO dealerBrowseViewOTO = dealerFacade.getDealerBrowseView(dataFilterITO);
				Assert.assertNotNull(dealerBrowseViewOTO);
				return dealerBrowseViewOTO;

			}, dealerFacadeTestParameter.getDealerTestParameter().getExpectedDealerCount());
		}, dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedBrowseViewException());

	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#getDealerBrowseExportAsyncProcess(com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetDealerBrowseExportAsyncProcess() {

		final BCcFilterBinaryCondition<String> criteria;
		if (dealerFacadeTestParameter.getDealerTestParameter().getDealerSearchPattern() == null) {
			criteria = null;
		}
		else {
			criteria = BCsFilterUtils.createCondition(
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER,
					BCnComparisonOperator.STARTS_WITH,
					dealerFacadeTestParameter.getDealerTestParameter().getDealerSearchPattern());
		}

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.CITY, BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_ID
			}, criteria);

			assertDataGenerationAsyncProcessMethodCall(() -> {
				String pId = dealerFacade.getDealerBrowseExportAsyncProcess(filter);
				return pId;
			}, ASYNC_PROCESS_TIMEOUT_MILLIS);

		}, dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#getDealerBrowseExport(com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetDealerBrowseExport() {

		final BCcFilterBinaryCondition<String> criteria;
		if (dealerFacadeTestParameter.getDealerTestParameter().getDealerSearchPattern() == null) {
			criteria = null;
		}
		else {
			criteria = BCsFilterUtils.createCondition(
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER,
					BCnComparisonOperator.STARTS_WITH,
					dealerFacadeTestParameter.getDealerTestParameter().getDealerSearchPattern());
		}

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.CITY, BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_ID
			}, criteria);

			assertDataGenerationMethodCall(() -> dealerFacade.getDealerBrowseExport(filter));
		}, dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerInfo(BCcDataId)}
	 *
	 */
	@Test
	public void testGetDealerInfo() {

		BCiMethodCallResult<BCiDealerInfoOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {
			BCiDealerInfoOTO dealerInfoOTO = dealerFacade.getDealerInfo(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
			return dealerInfoOTO;
		}, dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedDealerInfoViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiDealerInfoOTO dealerInfoOTO = methodCallResult.getResult();

		Assert.assertNotNull(dealerInfoOTO);
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerDetail(BCcDataId)}
	 *
	 */
	@Test
	public void testGetDealerDetail() {

		BCiMethodCallResult<BCiDealerDetailOTO> dealerResult = BCsAssert.assertMethodCall(
				() -> {
					BCiDealerDetailOTO dealerDetailOTO = dealerFacade.getDealerDetail(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
					return dealerDetailOTO;
				},
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (dealerResult.isTestSkipped()) {
			return;
		}

		BCiDealerDetailOTO dealerDetailOTO = dealerResult.getResult();

		Assert.assertNotNull(dealerDetailOTO);

		final BCiOtherMandantDataLinksOTO<BCiDealerInfoOTO> otherMandantDealerLinksOTO = dealerDetailOTO.getOtherMandantDealerLinks();
		Assert.assertNotNull(otherMandantDealerLinksOTO);

		List<BCiOtherMandantDataLinkOTO<BCiDealerInfoOTO>> otherMandantDealerLinkList = otherMandantDealerLinksOTO.getOtherMandantDataLinkList();

		if (!otherMandantDealerLinkList.isEmpty()) {
			Set<BCcDataId> expectedLinkedDealerSet = Stream.of(dealerFacadeTestParameter.getDealerTestParameter().getExpectedLinkedDealerIds())
					.collect(Collectors.toSet());

			for (BCiOtherMandantDataLinkOTO<BCiDealerInfoOTO> otherMandantDealerLinkOTO : otherMandantDealerLinkList) {

				Assert.assertTrue(expectedLinkedDealerSet.remove(otherMandantDealerLinkOTO.getLinkedDataId()));

				BCsAssert.assertMethodCall(
						() -> dealerFacade.getDealerDetail(otherMandantDealerLinkOTO.getLinkedDataId()),
						AccessDeniedException.class,
						dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

				BCiSessionUser sessionUser = getSessionUser();

				sessionFacade.login(
						sessionUser.getUserId(),
						sessionUser.getCurrentUserRole(),
						otherMandantDealerLinkOTO.getMandant(),
						sessionUser.getCurrentLocale(),
						sessionUser.getCurrentTimeZone(),
						false);

				sessionFacade.changeUserContext(otherMandantDealerLinkOTO.getUserContextCode());

				BCiDealerDetailOTO linkedDealeDetailOTO = dealerFacade.getDealerDetail(otherMandantDealerLinkOTO.getLinkedDataId());
				Assert.assertNotNull(linkedDealeDetailOTO);

				BCsAssert.assertMethodCall(
						() -> dealerFacade.getDealerDetail(dealerFacadeTestParameter.getDealerTestParameter().getDealerId()),
						AccessDeniedException.class,
						dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedViewDetailException());
			}

			Assert.assertTrue(expectedLinkedDealerSet.isEmpty());
		}
	}

	/**
	 * Tests {@link BCiDealerFacade#modifyDealer(BCiChangedDealerITO)}
	 *
	 */
	@Test
	public void testModifyDealer() {

		if (dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedViewDetailException() != null) {
			return;
		}

		BCiDealerDetailOTO dealerDetail = dealerFacade.getDealerDetail(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
		Assert.assertNotNull(dealerDetail);

		final BCigdChangedDealerITO changedDealerITO = new BCcgdChangedDealerITO();
		changedDealerITO.setDealerId(dealerDetail.getDealerId());
		changedDealerITO.setChangeTimestamp(dealerDetail.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyDealerResult = BCsAssert.assertMethodCall(
				() -> dealerFacade.modifyDealer(changedDealerITO),
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedModificationException());
		if (modifyDealerResult.isTestSkipped()) {
			return;
		}

		BCiDealerDetailOTO dealerModifiedDetail = dealerFacade.getDealerDetail(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
		Assert.assertNotNull(dealerModifiedDetail);
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerCareData(BCcDataId)}
	 *
	 */
	@Test
	public void testGetDealerCareData() {

		BCiMethodCallResult<BCiDealerCareDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiDealerCareDataOTO dealerCareDataOTO = dealerFacade.getDealerCareData(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
					return dealerCareDataOTO;
				},
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiDealerCareDataOTO dealerCareDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(dealerCareDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#modifyDealerCareData(com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerCareDataITO)}
	 *
	 */
	@Test
	public void testModifyDealerCareData() {

		BCiMethodCallResult<BCiDealerCareDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiDealerCareDataOTO dealerCareDataOTO = dealerFacade.getDealerCareData(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
					return dealerCareDataOTO;
				},
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiDealerCareDataOTO dealerCareDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(dealerCareDataOTO);

		final BCigdChangedDealerCareDataITO changedDealerCareDataITO = new BCcgdChangedDealerCareDataITO();
		changedDealerCareDataITO.setDealerId(dealerCareDataOTO.getDealerId());
		changedDealerCareDataITO.setPreferredSalesAreaId(dealerCareDataOTO.getPreferredSalesArea() == null ? null
				: dealerCareDataOTO.getPreferredSalesArea().getId());
		changedDealerCareDataITO.setPreferredKamSalesAreaId(dealerCareDataOTO.getPreferredKamSalesArea() == null ? null
				: dealerCareDataOTO.getPreferredKamSalesArea().getId());
		changedDealerCareDataITO.setChangeTimestamp(dealerCareDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyDealerCareDataResult = BCsAssert.assertMethodCall(
				() -> dealerFacade.modifyDealerCareData(changedDealerCareDataITO),
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedModificationException());
		if (modifyDealerCareDataResult.isTestSkipped()) {
			return;
		}

		BCiDealerCareDataOTO modifiedDealerCareDataOTO = dealerFacade.getDealerCareData(dealerFacadeTestParameter.getDealerTestParameter().getDealerId());
		Assert.assertNotNull(modifiedDealerCareDataOTO);
		if (dealerCareDataOTO.getPreferredKamSalesArea() == null) {
			Assert.assertNull(modifiedDealerCareDataOTO.getPreferredKamSalesArea());
		}
		else {
			Assert.assertNotNull(modifiedDealerCareDataOTO.getPreferredKamSalesArea());
		}
	}

	// -------------------DEALER PERSON TESTING-------------------

	/**
	 * Tests {@link BCiDealerFacade#findDealerPersons(BCcDataId, String, Boolean)}
	 *
	 */
	@Test
	public void testFindDealerPersons() {

		List<BCiKeyValueOTO<BCcDataId, String>> dealerPersonList = dealerFacade.findDealerPersons(
				dealerFacadeTestParameter.getDealerTestParameter().getDealerId(),
				null,
				null);

		Assert.assertNotNull(dealerPersonList);
		Assert.assertEquals(
				dealerPersonList.size(),
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedDealerPersonCount().intValue());
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#getDealerPersonBrowseView(BCcDataId, BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetDealerPersonBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {

					final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

					assertDataBrowseViewMethodCall(
							() -> {
								BCiDealerPersonBrowseViewOTO dealerPersonBrowseViewOTO = dealerFacade.getDealerPersonBrowseView(
										dealerFacadeTestParameter.getDealerTestParameter().getDealerId(),
										dataFilterITO);
								Assert.assertNotNull(dealerPersonBrowseViewOTO);

								return dealerPersonBrowseViewOTO;

							},
							dealerFacadeTestParameter.getDealerTestParameter().getExpectedDealerPersonCount());

				},
				dealerFacadeTestParameter.getDealerTestParameter().getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiDealerFacade#getDealerPersonBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetDealerPersonBrowseExportAsyncProcess() {

		BCsAssert.assertMethodCall(
				() -> {

					final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
							BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.DEALER_PERSON_ID, BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.LAST_NAME
					}, null);

					assertDataGenerationAsyncProcessMethodCall(
							() -> {
								String pId = dealerFacade.getDealerPersonBrowseExportAsyncProcess(
										dealerFacadeTestParameter.getDealerTestParameter().getDealerId(),
										filter);
								return pId;
							},
							ASYNC_PROCESS_TIMEOUT_MILLIS);

				},
				dealerFacadeTestParameter.getDealerPersonTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerPersonBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetDealerPersonBrowseExport() {

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.DEALER_PERSON_ID, BCcgTOMetadata.DEALER_DEALER_PERSON_ITEM_OTO.LAST_NAME
			}, null);

			assertDataGenerationMethodCall(() -> dealerFacade.getDealerPersonBrowseExport(
					dealerFacadeTestParameter.getDealerTestParameter().getDealerId(),
					filter));

		}, dealerFacadeTestParameter.getDealerPersonTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiDealerFacade#getDealerPersonDetail(BCcDataId)}
	 *
	 */
	@Test
	public void testGetDealerPersonDetail() {

		BCiMethodCallResult<BCiDealerPersonDetailOTO> dealerPersonDetailResult = BCsAssert.assertMethodCall(
				() -> {
					BCiDealerPersonDetailOTO dealerPersonDetail = dealerFacade.getDealerPersonDetail(dealerFacadeTestParameter.getDealerPersonTestParameter().getDealerPersonId());
					return dealerPersonDetail;
				},
				dealerFacadeTestParameter.getDealerPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (dealerPersonDetailResult.isTestSkipped()) {
			return;
		}

		BCiDealerPersonDetailOTO dealerPersonDetail = dealerPersonDetailResult.getResult();

		Assert.assertNotNull(dealerPersonDetail);

	}

	/**
	 * Tests {@link BCiDealerFacade#modifyDealerPerson(BCiChangedDealerPersonITO)}
	 *
	 */
	@Test
	public void testModifyDealerPerson() {

		if (dealerFacadeTestParameter.getDealerPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException() != null) {
			return;
		}

		BCiDealerPersonDetailOTO dealerPersonDetail = dealerFacade.getDealerPersonDetail(dealerFacadeTestParameter.getDealerPersonTestParameter().getDealerPersonId());
		Assert.assertNotNull(dealerPersonDetail);

		final String testEmail = "test@test.com";
		final String testPhone = "123 456 789";
		final String testMobile = "987 654 321";

		BCiKeyValueOTO<BCcDataId, String> salutation = dealerPersonDetail.getSalutation();
		BCiKeyValueOTO<BCcDataId, String> job = dealerPersonDetail.getJob();

		final BCigdChangedDealerPersonITO changedDealerPersonITO = new BCcgdChangedDealerPersonITO();
		changedDealerPersonITO.setDealerPersonId(dealerPersonDetail.getDealerPersonId());
		changedDealerPersonITO.setSalutationId(salutation == null ? null : salutation.getId());
		changedDealerPersonITO.setEmail(testEmail);
		changedDealerPersonITO.setPhone(testPhone);
		changedDealerPersonITO.setMobile(testMobile);
		changedDealerPersonITO.setJobId(job == null ? null : job.getId());
		changedDealerPersonITO.setChangeTimestamp(dealerPersonDetail.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyDealerPersonResult = BCsAssert.assertMethodCall(
				() -> dealerFacade.modifyDealerPerson(changedDealerPersonITO),
				dealerFacadeTestParameter.getDealerPersonTestParameter().getExpectedExceptions().getExpectedModificationException());
		if (modifyDealerPersonResult.isTestSkipped()) {
			return;
		}

		BCiDealerPersonDetailOTO dealerPersonModifiedDetail = dealerFacade.getDealerPersonDetail(dealerFacadeTestParameter.getDealerPersonTestParameter().getDealerPersonId());
		Assert.assertNotNull(dealerPersonModifiedDetail);
		Assert.assertEquals(dealerPersonModifiedDetail.getEmail(), testEmail);
		Assert.assertEquals(dealerPersonModifiedDetail.getPhone(), testPhone);
		Assert.assertEquals(dealerPersonModifiedDetail.getMobile(), testMobile);

	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return dealerFacadeTestParameter;
	}

}
