package com.bcpraha.prj.sdbp.bl.facade.admin;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock.BCcTocTextBlockFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock.BCcTocTextBlockPromoteActionTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock.BCcTocTextBlockTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock.BCiTocTextBlockFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock.BCiTocTextBlockPromoteActionTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock.BCiTocTextBlockTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCcgdChangedTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCcgdNewTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiChangedTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiNewTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCigdChangedTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCigdNewTocTextBlockITO;

/**
 * <p>
 * Title: {@link BCtcTocTextBlockFacadeTest}
 * </p>
 * <p>
 * Description: Toc Text Block Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2022 11:50
 */
public class BCtcTocTextBlockFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiTocTextBlockFacade tocTextBlockFacade;

	private final BCiTocTextBlockFacadeTestParameter tocTextBlockFacadeTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcTocTextBlockFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcTocTextBlockTestParameter(
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						BCsFacadeTestUtils.createTocCategoryId(3L),
						3,
						14,
						BCsCommonConsts.IS_TOC_ENABLED ? new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class) : new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcTocTextBlockPromoteActionTestParameter(
						BCsFacadeTestUtils.createTocTextBlockId(101L),
						1,
						new BCcExpectedExceptions(BCsCommonConsts.IS_TOC_ENABLED ? null : AccessDeniedException.class)
				)));
		// [1]
		parameterBag.add(new BCcTocTextBlockFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcTocTextBlockTestParameter(
						BCsFacadeTestUtils.createTocTextBlockId(201L),
						BCsFacadeTestUtils.createTocCategoryId(4L),
						3,
						14,
						BCsCommonConsts.IS_TOC_ENABLED ? new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class) : new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcTocTextBlockPromoteActionTestParameter(
						BCsFacadeTestUtils.createTocTextBlockId(201L),
						1,
						new BCcExpectedExceptions(BCsCommonConsts.IS_TOC_ENABLED ? null : AccessDeniedException.class)
				)));
		// [2]
		parameterBag.add(new BCcTocTextBlockFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcTocTextBlockTestParameter(
						BCsFacadeTestUtils.createTocTextBlockId(301L),
						BCsFacadeTestUtils.createTocCategoryId(5L),
						3,
						14,
						BCsCommonConsts.IS_TOC_ENABLED ? new BCcExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null) : new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcTocTextBlockPromoteActionTestParameter(
						BCsFacadeTestUtils.createTocTextBlockId(301L),
						0,
						new BCcExpectedExceptions(BCsCommonConsts.IS_TOC_ENABLED ? null : AccessDeniedException.class)
				)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcTocTextBlockFacadeTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcTocTextBlockFacadeTest(BCiTocTextBlockFacadeTestParameter aTestParameter) {
		super();
		tocTextBlockFacadeTestParameter = aTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return tocTextBlockFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiTocTextBlockFacade#getTocTextBlockBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetTocTextBlockBrowseView() {
		BCiTocTextBlockTestParameter tocTextBlockTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockTestParameter();

		testBrowseViewMethod(
				tocTextBlockFacade::getTocTextBlockBrowseView,
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.ACTIVE,
				tocTextBlockTestParameter.getExpectedTocTextBlockCount(),
				tocTextBlockTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiTocTextBlockFacade#getTocTextBlockBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetTocTextBlockBrowseExport() {
		BCiTocTextBlockTestParameter tocTextBlockTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockTestParameter();

		testBrowseExportMethod(
				tocTextBlockFacade::getTocTextBlockBrowseExport,
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.class,
				tocTextBlockTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiTocTextBlockFacade#getTocTextBlockDetail(BCcDataId)}
	 */
	@Test
	public void testGetTocTextBlockDetail() {
		BCiTocTextBlockTestParameter tocTextBlockTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockTestParameter();

		testViewDetailMethod(
				tocTextBlockTestParameter.getTocTextBlockId(),
				tocTextBlockFacade::getTocTextBlockDetail,
				tocTextBlockTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiTocTextBlockFacade#getTocTextBlockDetailForNew(BCcDataId)}
	 */
	@Test
	public void testGetTocTextBlockDetailForNew() {
		BCiTocTextBlockTestParameter tocTextBlockTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockTestParameter();

		BCiMethodCallResult<BCiTocTextBlockDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> tocTextBlockFacade.getTocTextBlockDetailForNew(tocTextBlockTestParameter.getTocTextBlockId()),
				tocTextBlockTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiTocTextBlockDetailOTO tocTextBlockDetailOTO = methodCallResult.getResult();

		Assert.assertNotNull(tocTextBlockDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiTocTextBlockFacade#createTocTextBlock(BCiNewTocTextBlockITO)}
	 */
	@Test
	public void testCreateTocTextBlock() {
		BCiTocTextBlockTestParameter tocTextBlockTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockTestParameter();

		BCigdNewTocTextBlockITO tocTextBlockITO = new BCcgdNewTocTextBlockITO();
		tocTextBlockITO.setTocCategoryId(tocTextBlockTestParameter.getTocCategoryId());
		tocTextBlockITO.setKeyword("Neco");
		tocTextBlockITO.setActive(true);
		tocTextBlockITO.setForInternal(false);
		tocTextBlockITO.setForDealer(false);
		tocTextBlockITO.setForCustomer(false);
		tocTextBlockITO.setFormattedText("<h1>Nadpis</h1>");
		tocTextBlockITO.setImportant(false);

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> tocTextBlockFacade.createTocTextBlock(tocTextBlockITO),
				tocTextBlockTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCcDataId newTocTextBlockId = methodCallResult.getResult();
		Assert.assertNotNull(newTocTextBlockId);
	}

	/**
	 * Tests
	 * {@link BCiTocTextBlockFacade#modifyTocTextBlock(BCiChangedTocTextBlockITO)}
	 */
	@Test
	public void testModifyTocTextBlock() {

		BCiTocTextBlockTestParameter tocTextBlockTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockTestParameter();

		BCiMethodCallResult<BCiTocTextBlockDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> tocTextBlockFacade.getTocTextBlockDetail(tocTextBlockTestParameter.getTocTextBlockId()),
				tocTextBlockTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}
		BCiTocTextBlockDetailOTO tocTextBlockDetailOTO = detailResult.getResult();

		BCigdChangedTocTextBlockITO tocTextBlockITO = new BCcgdChangedTocTextBlockITO();
		tocTextBlockITO.setTocTextBlockId(tocTextBlockDetailOTO.getTocTextBlockId());
		tocTextBlockITO.setChangeTimestamp(tocTextBlockDetailOTO.getChangeTimestamp());

		tocTextBlockITO.setTocCategoryId(getModifiedValue(
				tocTextBlockDetailOTO.getTocCategory().getId(),
				tocTextBlockTestParameter.getTocCategoryId(),
				tocTextBlockDetailOTO.getTocCategoryFieldPermissionLevel()));
		tocTextBlockITO.setKeyword("Neco");
		tocTextBlockITO.setActive(true);
		tocTextBlockITO.setForInternal(getModifiedValue(
				tocTextBlockDetailOTO.isForInternal(),
				false,
				tocTextBlockDetailOTO.getIsForInternalFieldPermissionLevel()));
		tocTextBlockITO.setForDealer(getModifiedValue(
				tocTextBlockDetailOTO.isForDealer(),
				false,
				tocTextBlockDetailOTO.getIsForDealerFieldPermissionLevel()));
		tocTextBlockITO.setForCustomer(getModifiedValue(
				tocTextBlockDetailOTO.isForCustomer(),
				false,
				tocTextBlockDetailOTO.getIsForCustomerFieldPermissionLevel()));
		tocTextBlockITO.setFormattedText(getModifiedValue(
				tocTextBlockDetailOTO.getFormattedText(),
				"<h1>Nadpis</h1>\n<p>Odstavec</p>\nNeco mimo<br>\nNeco dalsiho",
				tocTextBlockDetailOTO.getFormattedTextFieldPermissionLevel()));
		tocTextBlockITO.setImportant(false);

		BCsAssert.assertMethodCall(
				() -> tocTextBlockFacade.modifyTocTextBlock(tocTextBlockITO),
				tocTextBlockTestParameter.getExpectedExceptions().getExpectedModificationException());
	}

	private <T> T getModifiedValue(T aOriginalValue, T aNewValue, BCnPermissionLevel aPermissionLevel) {

		if (BCnPermissionLevel.ENABLED.equals(aPermissionLevel)) {
			return aNewValue;
		}
		else {
			return aOriginalValue;
		}
	}

	/**
	 * Tests {@link BCiTocTextBlockFacade#deleteTocTextBlock(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteTocTextBlock() {

		BCiTocTextBlockTestParameter tocTextBlockTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockTestParameter();

		testDeleteMethod(
				tocTextBlockTestParameter.getTocTextBlockId(),
				tocTextBlockFacade::deleteTocTextBlock,
				tocTextBlockFacade::getTocTextBlockDetail,
				tocTextBlockTestParameter.getExpectedExceptions());
	}

	/* Toc text block promote action */

	/**
	 * Tests {@link BCcTocTextBlockFacade#getTocTextBlockPromoteActionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetTocTextBlockPromoteActionBrowseView() {

		BCiTocTextBlockPromoteActionTestParameter tocTextBlockPromoteActionTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockPromoteActionTestParameter();

		testBrowseViewMethod(
				(aDataFilterITO) -> tocTextBlockFacade.getTocTextBlockPromoteActionBrowseView(
						tocTextBlockPromoteActionTestParameter.getTocTextBlockId(),
						aDataFilterITO),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.TOC_TEXT_BLOCK_PROMOTE_ACTION_ID,
				tocTextBlockPromoteActionTestParameter.getExpectedTocTextBlockPromoteActionCount(),
				tocTextBlockPromoteActionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCcTocTextBlockFacade#getTocTextBlockPromoteActionBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetTocTextBlockPromoteActionBrowseExport() {
		BCiTocTextBlockPromoteActionTestParameter tocTextBlockPromoteActionTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockPromoteActionTestParameter();

		testBrowseExportMethod(
				(aDataFilterITO) -> tocTextBlockFacade.getTocTextBlockPromoteActionBrowseExport(
						tocTextBlockPromoteActionTestParameter.getTocTextBlockId(),
						aDataFilterITO),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_PROMOTE_ACTION_ITEM_OTO.class,
				tocTextBlockPromoteActionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiTocTextBlockFacade#getAvailableTocCategoryList()}
	 */
	@Test
	public void testGetAvailableTocCategoryList() {

		BCiTocTextBlockTestParameter tocTextBlockTestParameter = tocTextBlockFacadeTestParameter.getTocTextBlockTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> detailResult = BCsAssert.assertMethodCall(
				() -> tocTextBlockFacade.getAvailableTocCategoryList());

		if (detailResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> tocCategoryList = detailResult.getResult();

		Assert.assertNotNull(tocCategoryList);
		Assert.assertEquals(
				tocCategoryList.size(),
				tocTextBlockTestParameter.getExpectedTocCategoryCount());
	}

}
