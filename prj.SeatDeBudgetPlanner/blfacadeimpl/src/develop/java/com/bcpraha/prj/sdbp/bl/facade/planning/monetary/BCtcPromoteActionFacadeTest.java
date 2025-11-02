package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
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
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCiPromoteActionFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCiPromoteActionTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCiPromoteActionVersionModificationTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCsPromoteActionFacadeTestParameterProvider;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.BCiPromoteActionPlanTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc.BCiPromoteActionTocTextBlockTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdChangedPromoteActionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdChangedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdChangedPromoteActionVersionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdCopiedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdNewPromoteActionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdNewPromoteActionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdNewPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdNewPromoteActionVersionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionExternalActionConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionExternalActionConditionItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPublishedPromoteActionFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiCopiedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiExternalActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionExternalActionConditionItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionInfoItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdChangedPromoteActionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdChangedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdChangedPromoteActionVersionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdCopiedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdNewPromoteActionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdNewPromoteActionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdNewPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdNewPromoteActionVersionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionExternalActionConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionExternalActionConditionItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionVersionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPublishedPromoteActionFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionApprovalStateModificationDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionApprovalItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionApprovalStateModificationDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionApprovalStateModificationDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCcgdChangedPromoteActionTocDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiChangedPromoteActionTocDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;

/**
 * <p>
 * Title: {@link BCtcPromoteActionFacadeTest}
 * </p>
 * <p>
 * Description: PromoteActionFacadeTest
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2019 16:48
 */
public class BCtcPromoteActionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPromoteActionFacade promoteActionFacade;

	private final BCiPromoteActionFacadeTestParameter promoteActionFacadeTestParameter;

	/**
	 * Constructs {@link BCtcPromoteActionFacadeTest}
	 *
	 * @param aPromoteActionFacadeTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPromoteActionFacadeTestParameterProvider.class)
	public BCtcPromoteActionFacadeTest(BCiPromoteActionFacadeTestParameter aPromoteActionFacadeTestParameter) {
		super();
		promoteActionFacadeTestParameter = aPromoteActionFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return promoteActionFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetPromoteActionBrowseView() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		testBrowseViewMethod(
				dataFilter -> promoteActionFacade.getPromoteActionBrowseView(null, dataFilter),
				BCsFilterUtils.createCondition(
						BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.IS_SELECTED,
						BCnComparisonOperator.EQUALS,
						false),
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_NAME,
				promoteActionTestParameter.getExpectedPromoteActionCount(),
				promoteActionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetPromoteActionBrowseExport() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		testBrowseExportMethod(
				filter -> promoteActionFacade.getPromoteActionBrowseExport(null, filter),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.class,
				promoteActionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPublishedPromoteActionOverview(BCiPublishedPromoteActionFilterITO)}
	 */
	@Test
	public void testGetPublishedPromoteActionOverview() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCigdPublishedPromoteActionFilterITO publishedPromoteActionFilterITO;
		if (promoteActionTestParameter.getPublishedSince() == null || promoteActionTestParameter.getPublishedUntil() == null) {
			publishedPromoteActionFilterITO = null;
		}
		else {
			publishedPromoteActionFilterITO = new BCcgdPublishedPromoteActionFilterITO();
			publishedPromoteActionFilterITO.setPublishedSince(promoteActionTestParameter.getPublishedSince());
			publishedPromoteActionFilterITO.setPublishedUntil(promoteActionTestParameter.getPublishedUntil());
		}

		BCiMethodCallResult<BCiPublishedPromoteActionOverviewOTO> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getPublishedPromoteActionOverview(publishedPromoteActionFilterITO),
				promoteActionTestParameter.getExpectedExceptions().getExpectedViewPublishedPromoteActionOverviewException());

		BCiPublishedPromoteActionOverviewOTO publishedPromoteActionOverviewOTO = result.getResult();

		Assert.assertNotNull(publishedPromoteActionOverviewOTO);
		Assert.assertEquals(
				publishedPromoteActionOverviewOTO.getPromoteActionCount(),
				promoteActionTestParameter.getExpectedPublishedPromoteActionCount());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionVersionBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetPromoteActionVersionBrowseView() {

		BCcFilterBinaryCondition<BCnUserRole> condition = BCsFilterUtils.createCondition(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_APPROVAL_PENDING_BY_USER_ROLES,
				BCnComparisonOperator.EQUALS,
				BCnUserRole.PROMOTION_MANAGER);

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		testBrowseViewMethod(
				promoteActionFacade::getPromoteActionVersionBrowseView,
				condition,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_NAME,
				promoteActionTestParameter.getExpectedPromoteActionVersionCount(),
				promoteActionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionVersionBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetPromoteActionVersionBrowseExport() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		testBrowseExportMethod(
				promoteActionFacade::getPromoteActionVersionBrowseExport,
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.class,
				promoteActionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionVersionOverview()}
	 */
	@Test
	public void testGetPromoteActionVersionOverview() {

		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCiMethodCallResult<BCiPromoteActionVersionOverviewOTO> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getPromoteActionVersionOverview(),
				promoteActionTestParameter.getExpectedExceptions().getExpectedViewPromoteActionVersionOverviewException());

		BCiPromoteActionVersionOverviewOTO promoteActionApprovalOverview = result.getResult();

		Assert.assertNotNull(promoteActionApprovalOverview);
		Assert.assertEquals(
				promoteActionApprovalOverview.getBudgetPendingApprovalCount(),
				promoteActionTestParameter.getExpectedBudgetPendingApprovalCount());
		Assert.assertEquals(
				promoteActionApprovalOverview.getTocPendingApprovalCount(),
				promoteActionTestParameter.getExpectedTocPendingApprovalCount());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionDetail(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionDetail() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		testViewDetailMethod(
				promoteActionTestParameter.getPromoteActionId(),
				(e) -> promoteActionFacade.getPromoteActionDetail(e, null),
				promoteActionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionDetailForNewPromoteAction(BCcDataId)} )}
	 */
	@Test
	public void testGetPromoteActionDetailForNewPromoteAction() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCiMethodCallResult<BCiPromoteActionDetailOTO> result = BCsAssert.assertMethodCall(() -> {

			BCiPromoteActionDetailOTO promoteActionDetailOTO = promoteActionFacade.getPromoteActionDetailForNewPromoteAction(
					promoteActionTestParameter.getPromoteActionVersionId());

			return promoteActionDetailOTO;
		}, promoteActionTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPromoteActionDetailOTO promoteActionDetailOTO = result.getResult();
		Assert.assertNotNull(promoteActionDetailOTO);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionData(BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionData() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCiMethodCallResult<BCiPromoteActionDataOTO> result = BCsAssert.assertMethodCall(() -> {

			BCiPromoteActionDataOTO promoteActionDataOTO = promoteActionFacade.getPromoteActionData(
					promoteActionTestParameter.getPromoteActionVersionId());

			return promoteActionDataOTO;
		}, promoteActionTestParameter.getExpectedExceptions().getExpectedViewPromoteActionDataException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPromoteActionDataOTO promoteActionDataOTO = result.getResult();
		Assert.assertNotNull(promoteActionDataOTO);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionDataForNewPromoteAction(BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionDataForNewPromoteAction() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCiMethodCallResult<BCiPromoteActionDataOTO> result = BCsAssert.assertMethodCall(() -> {

			BCiPromoteActionDataOTO promoteActionDataOTO = promoteActionFacade.getPromoteActionDataForNewPromoteAction(
					promoteActionTestParameter.getPromoteActionVersionId());

			return promoteActionDataOTO;
		}, promoteActionTestParameter.getExpectedExceptions().getExpectedViewPromoteActionDataForNewPromoteActionException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPromoteActionDataOTO promoteActionDataOTO = result.getResult();
		Assert.assertNotNull(promoteActionDataOTO);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getChangedPromoteActionData(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetChangedPromoteActionData() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCiMethodCallResult<BCiChangedPromoteActionDataOTO> result = BCsAssert.assertMethodCall(() -> {

			BCiChangedPromoteActionDataOTO changedPromoteActionDataOTO = promoteActionFacade.getChangedPromoteActionData(
					promoteActionTestParameter.getPromoteActionId(),
					promoteActionTestParameter.getPromoteActionVersionId(),
					promoteActionTestParameter.getPromoteActionTypeId());

			return changedPromoteActionDataOTO;
		}, promoteActionTestParameter.getExpectedExceptions().getExpectedViewChangedPromoteActionDataException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiChangedPromoteActionDataOTO changedPromoteActionDataOTO = result.getResult();
		Assert.assertNotNull(changedPromoteActionDataOTO);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#createPromoteAction(com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionDataITO)}
	 */
	@Test
	public void testCreatePromoteAction() {
		final BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		final BCigdNewPromoteActionITO newPromoteActionITO = new BCcgdNewPromoteActionITO();

		BCcDataId planningYearId = promoteActionTestParameter.getPlanningYearId();

		newPromoteActionITO.setPromoteActionName("NAME");
		newPromoteActionITO.setPlanningYearId(planningYearId);
		newPromoteActionITO.setPromoteActionTypeId(promoteActionTestParameter.getPromoteActionTypeId());
		newPromoteActionITO.setDataSourceType(promoteActionTestParameter.getDataSourceType());
		newPromoteActionITO.setSalesType(promoteActionTestParameter.getPromoteActionSalesType());
		newPromoteActionITO.setPromoteActionCarBrand(promoteActionTestParameter.getPromoteActionCarBrand());
		newPromoteActionITO.setBaselineBudgetId(promoteActionTestParameter.getBaselineBudgetId());

		BCigdNewPromoteActionVersionITO newPromoteActionVersionITO = resolvePromoteActionVersionITO(
				new BCcgdNewPromoteActionVersionITO(),
				promoteActionTestParameter.getPromoteActionVersionModificationTestParameter());

		BCigdNewPromoteActionDataITO newPromoteActionDataITO = new BCcgdNewPromoteActionDataITO();
		newPromoteActionDataITO.setPromoteAction(newPromoteActionITO);
		newPromoteActionDataITO.setPromoteActionVersion(newPromoteActionVersionITO);

		BCiMethodCallResult<BCcDataId> callResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.createPromoteAction(newPromoteActionDataITO),
				promoteActionTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (callResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(callResult.getResult());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#deletePromoteAction(BCcDataId, Long)}
	 */
	@Test
	public void testDeletePromoteAction() {
		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		testDeleteMethod(
				promoteActionTestParameter.getPromoteActionId(),
				promoteActionFacade::deletePromoteAction,
				e -> promoteActionFacade.getPromoteActionDetail(e, null),
				promoteActionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getNewPromoteActionVersionBaseDataForNewVersion(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionBaseDataForNewPromoteAction() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCiMethodCallResult<BCiNewPromoteActionVersionBaseDataOTO> result = BCsAssert.assertMethodCall(() -> {
			BCiNewPromoteActionVersionBaseDataOTO newPromoteActionVersionBaseDataOTO = promoteActionFacade.getNewPromoteActionVersionBaseDataForNewVersion(
					promoteActionTestParameter.getPromoteActionId(), promoteActionTestParameter.getPromoteActionVersionId());

			return newPromoteActionVersionBaseDataOTO;
		}, promoteActionTestParameter.getExpectedExceptions().getExpectedViewNewPromoteActionVersionBaseDataForNewVersionException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiNewPromoteActionVersionBaseDataOTO newPromoteActionVersionBaseDataOTO = result.getResult();
		Assert.assertNotNull(newPromoteActionVersionBaseDataOTO);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#createPromoteActionVersion(BCiNewPromoteActionVersionDataITO)}
	 */
	@Test
	public void testCreatePromoteActionVersion() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCcDataId promoteActionId = promoteActionTestParameter.getPromoteActionId();
		if (promoteActionId == null) {
			return;
		}

		BCiMethodCallResult<BCiPromoteActionDetailOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {
			BCiPromoteActionDetailOTO promoteActionDetailOTO = promoteActionFacade.getPromoteActionDetail(
					promoteActionTestParameter.getPromoteActionId(),
					null);

			return promoteActionDetailOTO;
		}, promoteActionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPromoteActionDetailOTO promoteActionDetailOTO = methodCallResult.getResult();

		BCigdChangedPromoteActionITO changedPromoteActionITO = new BCcgdChangedPromoteActionITO();
		changedPromoteActionITO.setPromoteActionId(promoteActionId);
		changedPromoteActionITO.setDataSourceType(promoteActionTestParameter.getDataSourceType());
		changedPromoteActionITO.setSalesType(promoteActionDetailOTO.getSalesType());
		changedPromoteActionITO.setPromoteActionCarBrand(promoteActionTestParameter.getPromoteActionCarBrand());
		changedPromoteActionITO.setBaselineBudgetId(null);
		changedPromoteActionITO.setPlanningYearId(promoteActionTestParameter.getPlanningYearId());
		changedPromoteActionITO.setPromoteActionName("test");
		changedPromoteActionITO.setPromoteActionTypeId(promoteActionTestParameter.getPromoteActionTypeId());
		changedPromoteActionITO.setChangeTimestamp(promoteActionDetailOTO.getChangeTimestamp());

		BCigdNewPromoteActionVersionITO newPromoteActionVersionITO = resolvePromoteActionVersionITO(
				new BCcgdNewPromoteActionVersionITO(),
				promoteActionTestParameter.getPromoteActionVersionModificationTestParameter());

		BCigdNewPromoteActionVersionDataITO newPromoteActionVersionDataITO = new BCcgdNewPromoteActionVersionDataITO();
		newPromoteActionVersionDataITO.setPromoteAction(changedPromoteActionITO);
		newPromoteActionVersionDataITO.setPromoteActionVersion(newPromoteActionVersionITO);

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.createPromoteActionVersion(newPromoteActionVersionDataITO),
				promoteActionTestParameter.getExpectedExceptions().getExpectedCreatePromoteActionVersionException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId promoteActionVersion = result.getResult();
		Assert.assertNotNull(promoteActionVersion);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#copyPromoteActionVersion(BCiCopiedPromoteActionVersionDataITO)}
	 */
	@Test
	public void testCopyPromoteActionVersion() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCcDataId promoteActionId = promoteActionTestParameter.getPromoteActionId();
		if (promoteActionId == null) {
			return;
		}

		BCiPromoteActionDetailOTO promoteActionDetailOTO = promoteActionFacade.getPromoteActionDetail(promoteActionId, null);

		BCigdChangedPromoteActionITO changedPromoteActionITO = new BCcgdChangedPromoteActionITO();
		changedPromoteActionITO.setPromoteActionId(promoteActionId);
		changedPromoteActionITO.setDataSourceType(promoteActionTestParameter.getDataSourceType());
		changedPromoteActionITO.setSalesType(promoteActionDetailOTO.getSalesType());
		changedPromoteActionITO.setPromoteActionCarBrand(promoteActionTestParameter.getPromoteActionCarBrand());
		changedPromoteActionITO.setBaselineBudgetId(null);
		changedPromoteActionITO.setPlanningYearId(promoteActionTestParameter.getPlanningYearId());
		changedPromoteActionITO.setPromoteActionName("test");
		changedPromoteActionITO.setPromoteActionTypeId(promoteActionTestParameter.getPromoteActionTypeId());
		changedPromoteActionITO.setChangeTimestamp(promoteActionDetailOTO.getChangeTimestamp());

		BCigdNewPromoteActionVersionITO newPromoteActionVersionITO = resolvePromoteActionVersionITO(
				new BCcgdNewPromoteActionVersionITO(),
				promoteActionTestParameter.gePromoteActionVersionCopyingTestParameter());

		BCigdCopiedPromoteActionVersionDataITO copiedPromoteActionVersionDataITO = new BCcgdCopiedPromoteActionVersionDataITO();
		copiedPromoteActionVersionDataITO.setSourcePromoteActionVersionId(promoteActionTestParameter.getPromoteActionVersionId());
		copiedPromoteActionVersionDataITO.setPromoteAction(changedPromoteActionITO);
		copiedPromoteActionVersionDataITO.setPromoteActionVersion(newPromoteActionVersionITO);

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.copyPromoteActionVersion(
						copiedPromoteActionVersionDataITO),
				promoteActionTestParameter.getExpectedExceptions().getExpectedCopyPromoteActionVersionException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId copiedPromoteActionVersion = result.getResult();
		Assert.assertNotNull(copiedPromoteActionVersion);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#modifyPromoteActionVersion(BCiChangedPromoteActionVersionDataITO)}
	 */
	@Test
	public void testModifyPromoteActionVersion() {

		BCiPromoteActionTestParameter promoteActionTestParameter = this.promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCcDataId promoteActionVersionId = promoteActionTestParameter.getPromoteActionVersionId();
		if (promoteActionVersionId == null) {
			return;
		}

		BCiMethodCallResult<BCiPromoteActionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getPromoteActionData(promoteActionVersionId),
				promoteActionTestParameter.getExpectedExceptions().getExpectedViewPromoteActionDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiPromoteActionDataOTO promoteActionDataOTO = methodCallResult.getResult();
		BCiPromoteActionBaseDataOTO promoteActionBaseDataOTO = promoteActionDataOTO.getPromoteActionBaseData();
		BCiPromoteActionVersionBaseDataOTO promoteActionVersionBaseDataOTO = promoteActionDataOTO.getPromoteActionVersionBaseData();

		BCigdChangedPromoteActionITO changedPromoteActionITO = new BCcgdChangedPromoteActionITO();
		changedPromoteActionITO.setPromoteActionId(promoteActionBaseDataOTO.getPromoteActionId());
		changedPromoteActionITO.setDataSourceType(promoteActionTestParameter.getDataSourceType());
		changedPromoteActionITO.setSalesType(promoteActionBaseDataOTO.getSalesType());
		changedPromoteActionITO.setPromoteActionCarBrand(promoteActionBaseDataOTO.getPromoteActionCarBrand());
		changedPromoteActionITO.setBaselineBudgetId(null);
		changedPromoteActionITO.setPlanningYearId(promoteActionTestParameter.getPlanningYearId());
		changedPromoteActionITO.setPromoteActionName("test");
		changedPromoteActionITO.setPromoteActionTypeId(promoteActionTestParameter.getPromoteActionTypeId());
		changedPromoteActionITO.setChangeTimestamp(promoteActionBaseDataOTO.getChangeTimestamp());

		BCigdChangedPromoteActionVersionITO changedPromoteActionVersionITO = resolvePromoteActionVersionITO(
				new BCcgdChangedPromoteActionVersionITO(),
				promoteActionTestParameter.getPromoteActionVersionModificationTestParameter());

		changedPromoteActionVersionITO.setPromoteActionVersionId(promoteActionVersionId);
		changedPromoteActionVersionITO.setChangeTimestamp(promoteActionVersionBaseDataOTO.getChangeTimestamp());

		BCigdChangedPromoteActionVersionDataITO changedPromoteActionVersionDataITO = new BCcgdChangedPromoteActionVersionDataITO();
		changedPromoteActionVersionDataITO.setResetOfPromoteActionPlanEnabled(true);
		changedPromoteActionVersionDataITO.setPromoteAction(changedPromoteActionITO);
		changedPromoteActionVersionDataITO.setPromoteActionVersion(changedPromoteActionVersionITO);

		BCiMethodCallResult<BCiPromoteActionVersionModificationResultOTO> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.modifyPromoteActionVersion(
						changedPromoteActionVersionDataITO),
				promoteActionTestParameter.getExpectedExceptions().getExpectedViewNewPromoteActionVersionBaseDataForNewVersionException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPromoteActionVersionModificationResultOTO promoteActionVersionModificationResultOTO = result.getResult();
		Assert.assertNotNull(promoteActionVersionModificationResultOTO);
	}

	private <T extends BCigdPromoteActionVersionITO> T resolvePromoteActionVersionITO(
			T aPromoteActionVersionITO,
			BCiPromoteActionVersionModificationTestParameter aPromoteActionVersionModificationTestParameter) {

		BCigdPromoteActionConditionITO carModelConditionITO = null;
		List<BCcDataId> carModelIdList = aPromoteActionVersionModificationTestParameter.getCarModelIdList();
		if (carModelIdList != null) {
			carModelConditionITO = new BCcgdPromoteActionConditionITO();
			carModelConditionITO.setConditionItemList(carModelIdList);
		}

		BCigdPromoteActionConditionITO customerCategoryConditionITO = null;
		List<BCcDataId> customerCategoryIdList = aPromoteActionVersionModificationTestParameter.getCustomerCategoryIdList();
		if (customerCategoryIdList != null) {
			customerCategoryConditionITO = new BCcgdPromoteActionConditionITO();
			customerCategoryConditionITO.setConditionItemList(customerCategoryIdList);
		}

		BCigdPromoteActionExternalActionConditionITO externalActionConditionITO = null;
		List<BCcDataId> externalActionDefinitionIdList = aPromoteActionVersionModificationTestParameter.getExternalActionDefinitionIdList();
		List<String> externalActionCodeList = aPromoteActionVersionModificationTestParameter.getExternalActionCodeList();
		if (externalActionDefinitionIdList != null || externalActionCodeList != null) {

			List<BCiPromoteActionExternalActionConditionItemITO> conditionItemList = new ArrayList<>();
			if (externalActionDefinitionIdList != null) {
				for (BCcDataId externalActionDefinitionId : externalActionDefinitionIdList) {
					BCigdPromoteActionExternalActionConditionItemITO promoteActionExternalActionConditionItemITO = new BCcgdPromoteActionExternalActionConditionItemITO();
					promoteActionExternalActionConditionItemITO.setExternalActionDefinitionId(externalActionDefinitionId);
					promoteActionExternalActionConditionItemITO.setExternalActionCode(null);

					conditionItemList.add(promoteActionExternalActionConditionItemITO);
				}
			}

			if (externalActionCodeList != null) {
				for (String externalActionCode : externalActionCodeList) {
					BCigdPromoteActionExternalActionConditionItemITO promoteActionExternalActionConditionItemITO = new BCcgdPromoteActionExternalActionConditionItemITO();
					promoteActionExternalActionConditionItemITO.setExternalActionDefinitionId(null);
					promoteActionExternalActionConditionItemITO.setExternalActionCode(externalActionCode);

					conditionItemList.add(promoteActionExternalActionConditionItemITO);
				}

				externalActionConditionITO = new BCcgdPromoteActionExternalActionConditionITO();
				externalActionConditionITO.setConditionItemList(conditionItemList);
			}
		}

		aPromoteActionVersionITO.setCarModelCondition(carModelConditionITO);
		aPromoteActionVersionITO.setCustomerCategoryCondition(customerCategoryConditionITO);
		aPromoteActionVersionITO.setExternalActionCondition(externalActionConditionITO);
		aPromoteActionVersionITO.setVolumeBasisVersionId(aPromoteActionVersionModificationTestParameter.getPlanningInstrumentVersionId());
		aPromoteActionVersionITO.setValidSince(aPromoteActionVersionModificationTestParameter.getValidSince());
		aPromoteActionVersionITO.setValidUntil(aPromoteActionVersionModificationTestParameter.getValidUntil());

		return aPromoteActionVersionITO;
	}

	/* Promote action plan */

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionPlanData(BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionPlanData() {

		BCiPromoteActionPlanTestParameter promoteActionPlanTestParameter = promoteActionFacadeTestParameter.getPromoteActionPlanTestParameter();

		BCcDataId promoteActionVersionId = promoteActionPlanTestParameter.getPromoteActionVersionId();
		if (promoteActionVersionId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getPromoteActionPlanData(promoteActionVersionId),
				promoteActionPlanTestParameter.getExpectedExceptions().getExpectedViewPromoteActionPlanDataException());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#modifyPromoteActionPlanData(BCiPromoteActionPlanDataITO)}}
	 *
	 * @throws Exception e
	 */
	@Test
	public void testModifyPromoteActionPlanData() throws Exception {

		BCiPromoteActionPlanTestParameter promoteActionPlanTestParameter = promoteActionFacadeTestParameter.getPromoteActionPlanTestParameter();

		BCcDataId promoteActionVersionId = promoteActionPlanTestParameter.getPromoteActionVersionId();
		if (promoteActionVersionId == null) {
			return;
		}

		BCiPromoteActionPlanDataOTO promoteActionPlanDataOTO = promoteActionFacade.getPromoteActionPlanData(promoteActionVersionId);

		BCigdPromoteActionPlanDataITO promoteActionPlanDataITO = new BCcgdPromoteActionPlanDataITO();

		promoteActionPlanDataITO.setPromoteActionVersionId(promoteActionPlanDataOTO.getPromoteActionVersionId());
		promoteActionPlanDataITO.setPromoteActionVersionState(promoteActionPlanDataOTO.getPromoteActionVersionState());

		// Budget.
		promoteActionPlanDataITO.setBudgetSectionState(BCnPromoteActionSectionState.PROCESSING);
		promoteActionPlanDataITO.setSimplePlanBudget(promoteActionPlanTestParameter.getSimplePlanBudget());
		promoteActionPlanDataITO.setSimplePlanVolumeValue(promoteActionPlanTestParameter.getSimplePlanVolumeValue());

		if (promoteActionPlanTestParameter.getBudgetPlanDocumentPath() != null) {
			BCcDataId documentId = uploadDocument(promoteActionPlanTestParameter.getBudgetPlanDocumentPath());
			promoteActionPlanDataITO.setBudgetPlanDocumentId(documentId);
		}
		else {
			promoteActionPlanDataITO.setBudgetPlanDocumentId(null);
		}

		// TOC.
		promoteActionPlanDataITO.setTocSectionState(BCnPromoteActionSectionState.PROCESSING);
		promoteActionPlanDataITO.setTocInternalDocumentId(promoteActionPlanTestParameter.getTocInternalDocumentId());
		promoteActionPlanDataITO.setTocDealerDocumentId(promoteActionPlanTestParameter.getTocDealerDocumentId());
		promoteActionPlanDataITO.setTocCustomerDocumentId(promoteActionPlanTestParameter.getTocCustomerDocumentId());

		promoteActionPlanDataITO.setResetOfAllPromoteActionApprovalsEnabled(false);
		promoteActionPlanDataITO.setChangeTimestamp(promoteActionPlanDataOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiPromoteActionPlanModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiPromoteActionPlanModificationResultOTO promoteActionPlanModificationResultOTO = promoteActionFacade.modifyPromoteActionPlanData(
							promoteActionPlanDataITO);

					if (!promoteActionPlanModificationResultOTO.isSuccess()
							&& promoteActionPlanModificationResultOTO.isResetOfAllPromoteActionApprovalsRequired()) {
						promoteActionPlanDataITO.setResetOfAllPromoteActionApprovalsEnabled(true);

						return promoteActionFacade.modifyPromoteActionPlanData(promoteActionPlanDataITO);
					}
					return promoteActionPlanModificationResultOTO;
				}, promoteActionPlanTestParameter.getExpectedExceptions().getExpectedPromoteActionPlanDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertTrue(methodCallResult.getResult().isSuccess());
		promoteActionPlanDataOTO = promoteActionFacade.getPromoteActionPlanData(promoteActionVersionId);
		Assert.assertTrue(promoteActionPlanDataOTO.getBudgetSectionApprovalList().stream()
				.map(BCiPromoteActionApprovalItemOTO::getPromoteActionApprovalState)
				.allMatch(BCnPromoteActionApprovalState.PENDING::equals));

		BCiPromoteActionDetailOTO promoteActionDetailOTO = promoteActionFacade.getPromoteActionDetail(
				resolvePromoteActionId(promoteActionVersionId),
				promoteActionVersionId);

		BCiPromoteActionVersionInfoItemOTO versionInfo = promoteActionDetailOTO.getPromoteActionVersionInfoList().stream()
				.filter(item -> item.getPromoteActionVersionId().equals(promoteActionVersionId))
				.findAny()
				.orElseThrow();

		Assert.assertEquals(versionInfo.getPlannedBudget().doubleValue(), promoteActionPlanTestParameter.getExpectedPlannedBudget(), 0.1);
		Assert.assertEquals(versionInfo.getPlannedVolumeValue(), promoteActionPlanTestParameter.getExpectedPlannedVolumeValue());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailablePromoteActionVersionStateList(BCcDataId, BCnPromoteActionSectionState, BCnPromoteActionSectionState)}
	 */
	@Test
	public void testGetAvailablePromoteActionVersionStateList() {

		BCiPromoteActionPlanTestParameter promoteActionPlanTestParameter = promoteActionFacadeTestParameter.getPromoteActionPlanTestParameter();

		BCcDataId promoteActionVersionId = promoteActionPlanTestParameter.getPromoteActionVersionId();
		if (promoteActionVersionId == null) {
			return;
		}

		BCiMethodCallResult<List<BCnPromoteActionVersionState>> methodCallResult = BCsAssert.assertMethodCall(
				() ->
						promoteActionFacade.getAvailablePromoteActionVersionStateList(
								promoteActionVersionId,
								BCnPromoteActionSectionState.PROCESSING,
								BCnPromoteActionSectionState.PROCESSING)
				, promoteActionPlanTestParameter.getExpectedExceptions().getExpectedAvailablePromoteActionVersionStateListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCnPromoteActionVersionState> promoteActionVersionStateList = methodCallResult.getResult();

		Assert.assertNotNull(promoteActionVersionStateList);
		Assert.assertFalse(promoteActionVersionStateList.isEmpty());
	}

	/**
	 * tests {@link BCiPromoteActionFacade#modifyPromoteActionApprovalState(BCiPromoteActionApprovalStateModificationDataITO)}
	 */
	@Test
	public void testModifyPromoteActionApprovalState() {

		BCiPromoteActionPlanTestParameter promoteActionPlanTestParameter = promoteActionFacadeTestParameter.getPromoteActionPlanTestParameter();

		BCcDataId promoteActionVersionId = promoteActionPlanTestParameter.getPromoteActionVersionId();
		if (promoteActionVersionId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> {
					BCiPromoteActionPlanDataOTO promoteActionPlanDataOTO = promoteActionFacade.getPromoteActionPlanData(promoteActionVersionId);

					BCigdPromoteActionApprovalStateModificationDataITO promoteActionApprovalStateModificationDataITO = new BCcgdPromoteActionApprovalStateModificationDataITO();
					promoteActionApprovalStateModificationDataITO.setPromoteActionSectionApprovalId(promoteActionPlanTestParameter.getPromoteActionSectionApprovalId());
					promoteActionApprovalStateModificationDataITO.setPromoteActionApprovalState(BCnPromoteActionApprovalState.APPROVED);
					promoteActionApprovalStateModificationDataITO.setChangeTimestamp(promoteActionPlanDataOTO.getChangeTimestamp());

					promoteActionFacade.modifyPromoteActionApprovalState(promoteActionApprovalStateModificationDataITO);
				}
				,
				promoteActionPlanTestParameter.getExpectedExceptions().getExpectedPromoteActionApprovalStateModificationException());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionBudgetPlanTemplate(BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionPlanTemplate() {

		BCiPromoteActionPlanTestParameter promoteActionPlanTestParameter = promoteActionFacadeTestParameter.getPromoteActionPlanTestParameter();

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> promoteActionFacade.getPromoteActionBudgetPlanTemplate(
						promoteActionPlanTestParameter.getPromoteActionVersionId())),
				promoteActionPlanTestParameter.getExpectedExceptions().getExpectedPromoteActionPlanTemplateGenerationException());

	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionData(BCcDataId)}
	 */
	@Test
	public void testGetPromoteActionTocData() {

		BCiPromoteActionTocTextBlockTestParameter testParameter = promoteActionFacadeTestParameter.getPromoteActionTocTextBlockTestParameter();

		BCiMethodCallResult<BCiPromoteActionTocDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getPromoteActionTocData(
						testParameter.getPromoteActionVersionId()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPromoteActionTocDataOTO promoteActionTocDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(promoteActionTocDataOTO);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#modifyPromoteActionTocData(BCiChangedPromoteActionTocDataITO)}
	 */
	@Test
	public void testModifyPromoteActionTocData() {

		BCiPromoteActionTocTextBlockTestParameter testParameter = promoteActionFacadeTestParameter.getPromoteActionTocTextBlockTestParameter();

		BCiMethodCallResult<BCiPromoteActionTocDataOTO> detailCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getPromoteActionTocData(
						testParameter.getPromoteActionVersionId()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocDataViewingException());

		if (detailCallResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCcDataId> transactionStartCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.startPromoteActionTocTextBlockSelectionTransaction(
						testParameter.getPromoteActionVersionId(), Collections.emptyList()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocTextBlockSelectionTransactionStartingException());

		if (transactionStartCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId transactionId = transactionStartCallResult.getResult();
		Assert.assertNotNull(transactionId);

		BCsAssert.assertMethodCall(
				() -> promoteActionFacade.selectPromoteActionTocTextBlock(
						testParameter.getPromoteActionVersionId(), transactionId,
						testParameter.getTocTextBlockId()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocTextBlockSelectingException());

		BCiMethodCallResult<List<BCiPromoteActionTocTextBlockItemOTO>> newTocListCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getNewPromoteActionTocTextBlockItemList(
						testParameter.getPromoteActionVersionId(), transactionId
				),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocDataModificationException());

		if (newTocListCallResult.isTestSkipped()) {
			return;
		}

		List<BCiPromoteActionTocTextBlockItemOTO> tocTextBlockList = newTocListCallResult.getResult();

		BCiPromoteActionTocDataOTO promoteActionTocDataOTO = detailCallResult.getResult();

		BCcgdChangedPromoteActionTocDataITO changedPromoteActionTocDataITO = new BCcgdChangedPromoteActionTocDataITO();
		changedPromoteActionTocDataITO.setPromoteActionVersionId(promoteActionTocDataOTO.getPromoteActionVersionId());
		changedPromoteActionTocDataITO.setTocDescription("description");
		changedPromoteActionTocDataITO.setChangeTimestamp(promoteActionTocDataOTO.getChangeTimestamp());
		changedPromoteActionTocDataITO.setTocTextBlockIdList(tocTextBlockList.stream().map(BCiPromoteActionTocTextBlockItemOTO::getTocTextBlockId).collect(
				Collectors.toList()));

		BCsAssert.assertMethodCall(
				() -> promoteActionFacade.modifyPromoteActionTocData(changedPromoteActionTocDataITO),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocDataModificationException());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionAvailableTocTextBlockBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetPromoteActionAvailableTocTextBlockBrowseView() {

		BCiPromoteActionTocTextBlockTestParameter testParameter = promoteActionFacadeTestParameter.getPromoteActionTocTextBlockTestParameter();

		testBrowseViewMethod(
				dataFilter -> promoteActionFacade.getPromoteActionAvailableTocTextBlockBrowseView(
						testParameter.getPromoteActionVersionId(),
						null,
						dataFilter),
				null,
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.TOC_TEXT_BLOCK_CODE,
				3,
				testParameter.getExpectedExceptions().getExpectedPromoteActionAvailableTocTextBlockBrowseViewException());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#startPromoteActionTocTextBlockSelectionTransaction(BCcDataId, List)}
	 */
	@Test
	public void testStartPromoteActionTocTextBlockSelectionTransaction() {

		BCiPromoteActionTocTextBlockTestParameter testParameter = promoteActionFacadeTestParameter.getPromoteActionTocTextBlockTestParameter();

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.startPromoteActionTocTextBlockSelectionTransaction(
						testParameter.getPromoteActionVersionId(), Collections.emptyList()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocTextBlockSelectionTransactionStartingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId transactionId = methodCallResult.getResult();
		Assert.assertNotNull(transactionId);
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#selectPromoteActionTocTextBlock(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testSelectPromoteActionTocTextBlock() {

		BCiPromoteActionTocTextBlockTestParameter testParameter = promoteActionFacadeTestParameter.getPromoteActionTocTextBlockTestParameter();

		BCiMethodCallResult<BCcDataId> transactionStartCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.startPromoteActionTocTextBlockSelectionTransaction(
						testParameter.getPromoteActionVersionId(), Collections.emptyList()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocTextBlockSelectionTransactionStartingException());

		if (transactionStartCallResult.isTestSkipped()) {
			return;
		}
		BCcDataId transactionId = transactionStartCallResult.getResult();
		Assert.assertNotNull(transactionId);

		BCsAssert.assertMethodCall(
				() -> promoteActionFacade.selectPromoteActionTocTextBlock(
						testParameter.getPromoteActionVersionId(), transactionId,
						testParameter.getTocTextBlockId()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocTextBlockSelectingException());

	}

	/**
	 * Tests {@link BCiPromoteActionFacade#deselectPromoteActionTocTextBlock(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testDeselectPromoteActionTocTextBlock() {

		BCiPromoteActionTocTextBlockTestParameter testParameter = promoteActionFacadeTestParameter.getPromoteActionTocTextBlockTestParameter();

		BCiMethodCallResult<BCcDataId> transactionStartCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.startPromoteActionTocTextBlockSelectionTransaction(
						testParameter.getPromoteActionVersionId(), Collections.emptyList()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocTextBlockSelectionTransactionStartingException());

		if (transactionStartCallResult.isTestSkipped()) {
			return;
		}
		BCcDataId transactionId = transactionStartCallResult.getResult();
		Assert.assertNotNull(transactionId);

		BCsAssert.assertMethodCall(
				() -> promoteActionFacade.deselectPromoteActionTocTextBlock(
						testParameter.getPromoteActionVersionId(), transactionId,
						testParameter.getTocTextBlockId()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocTextBlockDeselectingException());

	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getNewPromoteActionTocTextBlockItemList(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testCommitPromoteActionTocTextBlockSelectionTransaction() {

		BCiPromoteActionTocTextBlockTestParameter testParameter = promoteActionFacadeTestParameter.getPromoteActionTocTextBlockTestParameter();

		BCiMethodCallResult<BCcDataId> transactionStartCallResult = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.startPromoteActionTocTextBlockSelectionTransaction(
						testParameter.getPromoteActionVersionId(), Collections.emptyList()),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocTextBlockSelectionTransactionStartingException());

		if (transactionStartCallResult.isTestSkipped()) {
			return;
		}
		BCcDataId transactionId = transactionStartCallResult.getResult();
		Assert.assertNotNull(transactionId);

		BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getNewPromoteActionTocTextBlockItemList(
						testParameter.getPromoteActionVersionId(), transactionId
				),
				testParameter.getExpectedExceptions().getExpectedPromoteActionTocDataModificationException());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getPromoteActionTocDocument(BCcDataId, BCnPromoteActionSectionDocumentType)}
	 */
	@Test
	public void testGetPromoteActionTocDocument() {

		BCiPromoteActionPlanTestParameter promoteActionPlanTestParameter = promoteActionFacadeTestParameter.getPromoteActionPlanTestParameter();

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> promoteActionFacade.getPromoteActionTocDocument(
						promoteActionPlanTestParameter.getPromoteActionVersionId(),
						BCnPromoteActionSectionDocumentType.INTERNAL)),
				promoteActionPlanTestParameter.getExpectedExceptions().getExpectedPromoteActionTocDocumentGenerationException());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableVolumeBasisVersionList(BCcDataId, BCnDataSourceType)}
	 */
	@Test
	public void testGetAvailableVolumeBasisVersionList() {

		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();
		BCcDataId planningYearId = promoteActionTestParameter.getPlanningYearId();
		if (planningYearId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiAvailableVolumeBasisVersionOTO>> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getAvailableVolumeBasisVersionList(
						planningYearId, promoteActionTestParameter.getDataSourceType()),
				promoteActionTestParameter.getExpectedExceptions().getExpectedGetAvailableVolumeBasisVersionListException());

		if (result.isTestSkipped()) {
			return;
		}
		List<BCiAvailableVolumeBasisVersionOTO> availableVolumeBasisVersionList = result.getResult();

		Assert.assertNotNull(availableVolumeBasisVersionList);
		Assert.assertEquals(
				availableVolumeBasisVersionList.size(),
				(int) promoteActionTestParameter.getExpectedAvailableVolumeBasisVersionListSize());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailablePlanningYearList()}
	 */
	@Test
	public void testGetAvailablePlanningYearList() {
		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, Integer>>> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getAvailablePlanningYearList(),
				promoteActionTestParameter.getExpectedExceptions().getExpectedGetAvailablePlanningYearListException());

		if (result.isTestSkipped()) {
			return;
		}
		List<BCiKeyValueOTO<BCcDataId, Integer>> planningYearList = result.getResult();

		Assert.assertNotNull(planningYearList);
		Assert.assertEquals(planningYearList.size(), (int) promoteActionTestParameter.getExpectedAvailablePlanningYearListSize());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailablePromoteActionCarBrandList(BCcDataId)}
	 */
	@Test
	public void testGetAvailablePromoteActionCarBrandList() {
		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();
		if (promoteActionTestParameter.getPlanningYearId() == null) {
			return;
		}

		List<BCnPromoteActionCarBrand> availablePromoteActionCarBrandList = promoteActionFacade.getAvailablePromoteActionCarBrandList(
				promoteActionTestParameter.getPlanningYearId());

		Assert.assertNotNull(availablePromoteActionCarBrandList);
		Assert.assertFalse(availablePromoteActionCarBrandList.isEmpty());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableDataSourceTypeList()}
	 */
	@Test
	public void testGetAvailableDataSourceTypeList() {
		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCiMethodCallResult<List<BCnDataSourceType>> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getAvailableDataSourceTypeList(),
				promoteActionTestParameter.getExpectedExceptions().getExpectedGetAvailableDataSourceTypeListException());

		if (result.isTestSkipped()) {
			return;
		}
		List<BCnDataSourceType> dataSourceTypeList = result.getResult();

		Assert.assertNotNull(dataSourceTypeList);
		Assert.assertEquals(dataSourceTypeList.size(), (int) promoteActionTestParameter.getExpectedAvailableDataSourceTypeListSize());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableCarModelList(BCcDataId, BCnDataSourceType, BCnPromoteActionCarBrand)}
	 */
	@Test
	public void testGetAvailableCarModelList() {
		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();

		BCcDataId planningYearId = promoteActionTestParameter.getPlanningYearId();
		BCcDataId volumeBasisVersionId = promoteActionTestParameter.getPromoteActionVersionModificationTestParameter().getPlanningInstrumentVersionId();
		if (planningYearId == null || volumeBasisVersionId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiAvailableCarModelItemOTO>> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getAvailableCarModelList(
						volumeBasisVersionId,
						promoteActionTestParameter.getDataSourceType(),
						promoteActionTestParameter.getPromoteActionCarBrand()),
				promoteActionTestParameter.getExpectedExceptions().getExpectedGetAvailableCarModelListException());

		if (result.isTestSkipped()) {
			return;
		}
		List<BCiAvailableCarModelItemOTO> availableCarModelItemList = result.getResult();

		Assert.assertNotNull(availableCarModelItemList);

		int carModelCount = availableCarModelItemList.stream().mapToInt(e -> e.getChildrenList().size()).sum();
		Assert.assertEquals(carModelCount, (int) promoteActionTestParameter.getExpectedAvailableCarModelListSize());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableCustomerCategoryList(BCcDataId, BCnDataSourceType)}
	 */
	@Test
	public void testGetAvailableCustomerCategoryList() {
		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();
		BCcDataId volumeBasisVersionId = promoteActionTestParameter.getPromoteActionVersionModificationTestParameter().getPlanningInstrumentVersionId();
		if (volumeBasisVersionId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiAvailableCustomerCategoryItemOTO>> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getAvailableCustomerCategoryList(volumeBasisVersionId, promoteActionTestParameter.getDataSourceType()),
				promoteActionTestParameter.getExpectedExceptions().getExpectedGetAvailableCustomerCategoryListException());

		if (result.isTestSkipped()) {
			return;
		}
		List<BCiAvailableCustomerCategoryItemOTO> customerCategoryList = result.getResult();

		Assert.assertNotNull(customerCategoryList);
		Assert.assertEquals(customerCategoryList.size(), (int) promoteActionTestParameter.getExpectedAvailableCustomerCategoryListSize());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableExternalActionList(BCcDataId, BCnDataSourceType)}
	 */
	@Test
	public void testGetAvailableExternalActionList() {
		BCiPromoteActionTestParameter promoteActionTestParameter = promoteActionFacadeTestParameter.getPromoteActionTestParameter();
		BCcDataId planningYearId = promoteActionTestParameter.getPlanningYearId();
		if (planningYearId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiExternalActionKeyValueOTO>> result = BCsAssert.assertMethodCall(
				() -> promoteActionFacade.getAvailableExternalActionList(planningYearId, promoteActionTestParameter.getDataSourceType()),
				promoteActionTestParameter.getExpectedExceptions().getExpectedGetAvailableExternalActionListException());

		if (result.isTestSkipped()) {
			return;
		}
		List<BCiExternalActionKeyValueOTO> externalActionList = result.getResult();

		Assert.assertNotNull(externalActionList);
		Assert.assertEquals(externalActionList.size(), (int) promoteActionTestParameter.getExpectedAvailableExternalActionListSize());

	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableFilterPlanningYearList()}
	 */
	@Test
	public void testGetAvailableFilterPlanningYearList() {

		List<Integer> planningYearList = promoteActionFacade.getAvailableFilterPlanningYearList();

		Assert.assertNotNull(planningYearList);
		Assert.assertEquals(
				planningYearList.size(),
				(int) promoteActionFacadeTestParameter.getPromoteActionTestParameter().getExpectedAvailablePlanningYearListSize());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableFilterPromoteActionTypeGroupNameList()}
	 */
	@Test
	public void testGetAvailableFilterPromoteActionTypeGroupNameList() {

		List<String> promoteActionTypeGroupNameList = promoteActionFacade.getAvailableFilterPromoteActionTypeGroupNameList();

		Assert.assertNotNull(promoteActionTypeGroupNameList);
		Assert.assertFalse(promoteActionTypeGroupNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableFilterPromoteActionTypeNameList()}
	 */
	@Test
	public void testGetAvailableFilterPromoteActionTypeNameList() {

		List<String> promoteActionTypeNameList = promoteActionFacade.getAvailableFilterPromoteActionTypeNameList();

		Assert.assertNotNull(promoteActionTypeNameList);
		Assert.assertFalse(promoteActionTypeNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableFilterCustomerCategoryCodeList()}
	 */
	@Test
	public void testGetAvailableFilterCustomerCategoryCodeList() {

		List<String> availableFilterCustomerCategoryCodeList = promoteActionFacade.getAvailableFilterCustomerCategoryCodeList();

		Assert.assertNotNull(availableFilterCustomerCategoryCodeList);
		Assert.assertFalse(availableFilterCustomerCategoryCodeList.isEmpty());
	}

	/**
	 * Tests {@link BCiPromoteActionFacade#getAvailableFilterCarModelCodeList()}
	 */
	@Test
	public void testGetAvailableFilterCarModelCodeList() {

		List<String> availableFilterCarModelCodeList = promoteActionFacade.getAvailableFilterCarModelCodeList();

		Assert.assertNotNull(availableFilterCarModelCodeList);
		Assert.assertFalse(availableFilterCarModelCodeList.isEmpty());
	}

	private BCcDataId resolvePromoteActionId(BCcDataId aPromoteActionVersionId) {
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionVersionEO promoteActionVersion = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);
		return promoteActionVersion.getPromoteAction().getPromoteActionId();
	}

}
