package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCcExternalActionExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCcExternalActionFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCcExternalActionTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCcExternalBankActionExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCcExternalBankActionTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCcExternalIncentiveActionExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCcExternalIncentiveActionTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCiExternalActionFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCiExternalActionTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCiExternalBankActionTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCiExternalIncentiveActionTestParameter;

/**
 * <p>
 * Title: {@link BCtcExternalActionFacadeTest}
 * </p>
 * <p>
 * Description: External system facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:22
 */
public class BCtcExternalActionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiExternalActionFacade externalActionFacade;

	private final BCiExternalActionFacadeTestParameter externalActionFacadeTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						new BCcExternalActionExpectedExceptions(null))
		));
		// [1]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [2]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_NOVAK,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [3]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(2L),
						0,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(2L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(2L),
						new BCcExternalActionExpectedExceptions(null))
		));
		// [4]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(3L),
						0,
						new BCcExternalIncentiveActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(3L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(3L),
						new BCcExternalActionExpectedExceptions(AccessDeniedException.class, null))
		));
		// [5]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(4L),
						0,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(4L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(4L),
						new BCcExternalActionExpectedExceptions(null))
		));
		// [6]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(5L),
						0,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(5L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(5L),
						new BCcExternalActionExpectedExceptions(null))
		));
		// [7]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(6L),
						0,
						new BCcExternalIncentiveActionExpectedExceptions(
								null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(6L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(6L),
						new BCcExternalActionExpectedExceptions(null))
		));
		// [8]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						0,
						new BCcExternalIncentiveActionExpectedExceptions(
								null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null))
		));

		// [9]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.PREMIUM_MANAGER_BRAUER,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [10]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.PREMIUM_HEINS,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [11]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.FINANCE_MANAGER_BUCHTEL,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [12]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.FINANCE_HINRICHS,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [13]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.SALES_MANAGER_PREIS,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [14]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.RETAIL_SALES_SCHWEINSTEIGER,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [15]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.WHOLESALE_MANAGER_DRACHE,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));
		// [16]
		parameterBag.add(new BCcExternalActionFacadeTestParameter(
				BCsTestUserHelper.WHOLESALE_LAUBE,
				new BCcExternalIncentiveActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						2,
						new BCcExternalIncentiveActionExpectedExceptions(null)),
				new BCcExternalBankActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(1L),
						0,
						new BCcExternalBankActionExpectedExceptions(AccessDeniedException.class)),
				new BCcExternalActionTestParameter(
						BCsFacadeTestUtils.createPromoteActionId(7L),
						new BCcExternalActionExpectedExceptions(null, AccessDeniedException.class))
		));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcExternalActionFacadeTest}
	 *
	 * @param aExternalActionTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcExternalActionFacadeTest(BCiExternalActionFacadeTestParameter aExternalActionTestParameter) {
		super();
		externalActionFacadeTestParameter = aExternalActionTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return externalActionFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiExternalActionFacade#getExternalIncentiveActionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetExternalIncentiveActionBrowseView() {

		BCiExternalIncentiveActionTestParameter externalIncentiveActionTestParameter = externalActionFacadeTestParameter.getExternalIncentiveActionTestParameter();

		testBrowseViewMethod(
				(e) -> externalActionFacade.getExternalIncentiveActionBrowseView(externalIncentiveActionTestParameter.getPromoteActionId(), e),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.ACTION_NAME,
				externalIncentiveActionTestParameter.getExpectedExternalIncentiveActionCount(),
				externalIncentiveActionTestParameter.getExpectedExceptions().getExpectedExternalIncentiveActionBrowseViewException());
	}

	/**
	 * Tests {@link BCiExternalActionFacade#getExternalIncentiveActionBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetExternalIncentiveActionBrowseExport() {

		BCiExternalIncentiveActionTestParameter externalIncentiveActionTestParameter = externalActionFacadeTestParameter.getExternalIncentiveActionTestParameter();

		if (externalIncentiveActionTestParameter.getPromoteActionId() == null) {
			return;
		}

		testBrowseExportMethod(
				e -> externalActionFacade.getExternalIncentiveActionBrowseExport(
						externalIncentiveActionTestParameter.getPromoteActionId(),
						e),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_INCENTIVE_ACTION_ITEM_OTO.class,
				externalIncentiveActionTestParameter.getExpectedExceptions().getExpectedExternalIncentiveActionBrowseExportException());
	}

	/**
	 * Tests {@link BCiExternalActionFacade#getExternalBankActionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetExternalBankActionBrowseView() {

		BCiExternalBankActionTestParameter externalBankActionTestParameter = externalActionFacadeTestParameter.getExternalBankActionTestParameter();

		testBrowseViewMethod(
				(e) -> externalActionFacade.getExternalBankActionBrowseView(externalBankActionTestParameter.getPromoteActionId(), e),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.ACTION_NAME,
				externalBankActionTestParameter.getExpectedExternalBankActionCount(),
				externalBankActionTestParameter.getExpectedExceptions().getExpectedExternalBankActionBrowseViewException());
	}

	/**
	 * Tests {@link BCiExternalActionFacade#getExternalBankActionBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetExternalBankActionBrowseExport() {

		BCiExternalBankActionTestParameter externalBankActionTestParameter = externalActionFacadeTestParameter.getExternalBankActionTestParameter();

		testBrowseExportMethod(
				e -> externalActionFacade.getExternalBankActionBrowseExport(
						externalBankActionTestParameter.getPromoteActionId(),
						e),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_EXTSYS_EXTERNAL_BANK_ACTION_ITEM_OTO.class,
				externalBankActionTestParameter.getExpectedExceptions().getExpectedExternalBankActionBrowseExportException());
	}

	/**
	 * Tests {@link BCiExternalActionFacade#updateExternalActionData(BCcDataId)}
	 */
	@Test
	public void testUpdateExternalActionData() {

		BCiExternalActionTestParameter externalActionTestParameter = externalActionFacadeTestParameter.getExternalActionTestParameter();

		if (externalActionTestParameter.getPromoteActionId() == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> externalActionFacade.updateExternalActionData(externalActionTestParameter.getPromoteActionId()),
				externalActionTestParameter.getExpectedExceptions().getExpectedExternalActionDataUpdateException());
	}

	/**
	 * Tests {@link BCiExternalActionFacade#updateAllExternalActionData()}
	 */
	@Test
	public void testUpdateAllExternalActionData() {

		BCiExternalActionTestParameter externalActionTestParameter = externalActionFacadeTestParameter.getExternalActionTestParameter();

		BCsAssert.assertMethodCall(
				() -> externalActionFacade.updateAllExternalActionData(),
				externalActionTestParameter.getExpectedExceptions().getExpectedAllExternalActiveDataUpdatingException());
	}

}
