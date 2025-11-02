package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.document.BCcPromoteActionDocumentTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.document.BCiPromoteActionDocumentTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCcgdChangedPromoteActionDocumentITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiChangedPromoteActionDocumentITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCigdChangedPromoteActionDocumentITO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCcgdNewDataDocumentITO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCiNewDataDocumentITO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCigdNewDataDocumentITO;

/**
 * <p>
 * Title: {@link BCtcPromoteActionDocumentFacadeTest}
 * </p>
 * <p>
 * Description: Promote action document facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 2:01 PM
 */
public class BCtcPromoteActionDocumentFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	BCiPromoteActionDocumentFacade promoteActionDocumentFacade;

	private final BCiPromoteActionDocumentTestParameter promoteActionDocumentTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [1]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [2]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.PROMOTION_NOVAK,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [3]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.PREMIUM_MANAGER_BRAUER,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [4]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.PREMIUM_HEINS,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [5]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.FINANCE_MANAGER_BUCHTEL,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [6]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.FINANCE_HINRICHS,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [7]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.SALES_MANAGER_PREIS,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [8]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.RETAIL_SALES_SCHWEINSTEIGER,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [9]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.SALES_MANAGER_PREIS,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [10]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.WHOLESALE_MANAGER_DRACHE,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);
		// [11]
		parameterBag.add(new BCcPromoteActionDocumentTestParameter(
				BCsTestUserHelper.WHOLESALE_LAUBE,
				BCsFacadeTestUtils.createPromoteActionId(1L),
				BCsFacadeTestUtils.createPromoteActionVersionId(11L),
				null,
				0,
				new BCcExpectedExceptions(null))
		);

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcPromoteActionDocumentFacadeTest}
	 *
	 * @param aPromoteActionDocumentTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcPromoteActionDocumentFacadeTest(BCiPromoteActionDocumentTestParameter aPromoteActionDocumentTestParameter) {
		super();
		promoteActionDocumentTestParameter = aPromoteActionDocumentTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return promoteActionDocumentTestParameter;
	}

	/**
	 * Tests {@link BCiPromoteActionDocumentFacade#getPromoteActionDocumentBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetPromoteActionDocumentBrowseView() {

		testBrowseViewMethod(
				(e) -> promoteActionDocumentFacade.getPromoteActionDocumentBrowseView(promoteActionDocumentTestParameter.getPromoteActionId(), e),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DOCUMENT_NAME,
				promoteActionDocumentTestParameter.getExpectedPromoteActionDocumentCount(),
				promoteActionDocumentTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionDocumentFacade#getPromoteActionDocumentBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetPromoteActionDocumentBrowseExport() {

		testBrowseExportMethod(
				e -> promoteActionDocumentFacade.getPromoteActionDocumentBrowseExport(
						promoteActionDocumentTestParameter.getPromoteActionId(),
						e),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.class,
				promoteActionDocumentTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionDocumentFacade#getPromoteActionDocumentDetail(BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionDocumentDetail() {

		testViewDetailMethod(
				promoteActionDocumentTestParameter.getPromoteActionDocumentId(),
				promoteActionDocumentFacade::getPromoteActionDocumentDetail,
				promoteActionDocumentTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionDocumentFacade#getPromoteActionDocumentDetailForNewDocument(BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionDocumentDetailForNewDocument() {

		final BCcDataId promoteActionVersionId = promoteActionDocumentTestParameter.getPromoteActionVersionId();
		if (promoteActionVersionId == null) {
			return;
		}

		BCiMethodCallResult<BCiPromoteActionDocumentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionDocumentFacade.getPromoteActionDocumentDetailForNewDocument(promoteActionVersionId),
				promoteActionDocumentTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPromoteActionDocumentDetailOTO promoteActionDocumentDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(promoteActionDocumentDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiPromoteActionDocumentFacade#createPromoteActionDocument(BCiNewDataDocumentITO)}
	 */
	@Test
	public void testCreatePromoteActionDocument() {

		final BCigdNewDataDocumentITO promoteActionDocumentITO = new BCcgdNewDataDocumentITO();

		promoteActionDocumentITO.setDataId(promoteActionDocumentTestParameter.getPromoteActionVersionId());
		promoteActionDocumentITO.setDescription("DESCRIPTION");
		promoteActionDocumentITO.setDocumentId(null);

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> promoteActionDocumentFacade.createPromoteActionDocument(promoteActionDocumentITO),
				promoteActionDocumentTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests
	 * {@link BCiPromoteActionDocumentFacade#modifyPromoteActionDocument(BCiChangedPromoteActionDocumentITO)}
	 */
	@Test
	public void testModifyPromoteActionDocument() {

		final BCcDataId promoteActionDocumentId = promoteActionDocumentTestParameter.getPromoteActionDocumentId();
		if (promoteActionDocumentId == null) {
			return;
		}

		BCiMethodCallResult<BCiPromoteActionDocumentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionDocumentFacade.getPromoteActionDocumentDetail(promoteActionDocumentId),
				promoteActionDocumentTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPromoteActionDocumentDetailOTO promoteActionDocumentDetail = methodCallResult.getResult();

		Assert.assertNotNull(promoteActionDocumentDetail);

		final String testDescription = "Modified description";

		final BCigdChangedPromoteActionDocumentITO changedPromoteActionDocumentITO = new BCcgdChangedPromoteActionDocumentITO();
		changedPromoteActionDocumentITO.setPromoteActionVersionId(promoteActionDocumentTestParameter.getPromoteActionVersionId());
		changedPromoteActionDocumentITO.setDataDocumentId(promoteActionDocumentDetail.getDataDocumentId());
		changedPromoteActionDocumentITO.setDescription(testDescription);
		changedPromoteActionDocumentITO.setDocumentId(null);
		changedPromoteActionDocumentITO.setChangeTimestamp(promoteActionDocumentDetail.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyPromoteActionDocumentResult = BCsAssert.assertMethodCall(
				() -> promoteActionDocumentFacade.modifyPromoteActionDocument(
						changedPromoteActionDocumentITO),
				promoteActionDocumentTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyPromoteActionDocumentResult.isTestSkipped()) {
			return;
		}

		BCiPromoteActionDocumentDetailOTO promoteActionDocumentModifiedDetail = promoteActionDocumentFacade.getPromoteActionDocumentDetail(
				promoteActionDocumentId);
		Assert.assertNotNull(promoteActionDocumentModifiedDetail);
		Assert.assertEquals(promoteActionDocumentModifiedDetail.getDescription(), testDescription);
		Assert.assertNull(promoteActionDocumentModifiedDetail.getDocument());
	}

	/**
	 * Tests {@link BCiPromoteActionDocumentFacade#deletePromoteActionDocument(BCcDataId, Long)}
	 */
	@Test
	public void testDeletePromoteActionDocument() {

		testDeleteMethod(
				promoteActionDocumentTestParameter.getPromoteActionDocumentId(),
				promoteActionDocumentFacade::deletePromoteActionDocument,
				promoteActionDocumentFacade::getPromoteActionDocumentDetail,
				promoteActionDocumentTestParameter.getExpectedExceptions());
	}

}
