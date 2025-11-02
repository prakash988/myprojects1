package com.bcpraha.prj.sdbp.bl.facade.budget;

import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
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
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.budget.analysis.BCiBudgetAnalysisTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.budget.analysis.BCsBudgetAnalysisFacadeTestParameterProvider;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdChangedBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdNewBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisGroupingTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisMonetaryBasisTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiChangedBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiNewBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCigdBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarModelSelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;

/**
 * <p>
 * Title: {@link BCtcBudgetAnalysisFacadeTest}
 * </p>
 * <p>
 * Description: Budget Analysis Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2021 10:26
 */
public class BCtcBudgetAnalysisFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiBudgetAnalysisFacade budgetAnalysisFacade;

	private final BCiBudgetAnalysisTestParameter budgetAnalysisTestParameter;

	/**
	 * Constructs {@link BCtcBaselineBudgetFacadeTest}
	 *
	 * @param aBudgetAnalysisTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsBudgetAnalysisFacadeTestParameterProvider.class)
	public BCtcBudgetAnalysisFacadeTest(BCiBudgetAnalysisTestParameter aBudgetAnalysisTestParameter) {
		super();
		budgetAnalysisTestParameter = aBudgetAnalysisTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return budgetAnalysisTestParameter;
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getBudgetAnalysisBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetBudgetAnalysisBrowseView() {

		testBrowseViewMethod(
				budgetAnalysisFacade::getBudgetAnalysisBrowseView,
				null,
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.BUDGET_ANALYSIS_NAME,
				budgetAnalysisTestParameter.getExpectedBudgetAnalysisCount(),
				budgetAnalysisTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getBudgetAnalysisBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetBudgetAnalysisBrowseExport() {

		testBrowseExportMethod(
				budgetAnalysisFacade::getBudgetAnalysisBrowseExport,
				null,
				BCcgTOMetadata.BUDGET_ANALYSIS_BUDGET_ANALYSIS_ITEM_OTO.class,
				budgetAnalysisTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getBudgetAnalysisOverview()}
	 */
	@Test
	public void testGetBudgetAnalysisOverview() {

		BCiMethodCallResult<BCiBudgetAnalysisOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisOverview(),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedViewBudgetAnalysisOverviewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisOverviewOTO budgetAnalysisOverviewOTO = methodCallResult.getResult();
		Assert.assertNotNull(budgetAnalysisOverviewOTO);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getBudgetAnalysisDetail(BCcDataId)}
	 */
	@Test
	public void testGetBudgetAnalysisDetail() {
		testViewDetailMethod(
				budgetAnalysisTestParameter.getBudgetAnalysisId(),
				budgetAnalysisFacade::getBudgetAnalysisDetail,
				budgetAnalysisTestParameter.getExpectedExceptions());
	}

	private BCiBudgetAnalysisDetailOTO getBudgetAnalysisDetailOTO(BCcDataId aBudgetAnalysisId) {
		BCiMethodCallResult<BCiBudgetAnalysisDetailOTO> detailCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisDetail(aBudgetAnalysisId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailCallResult.isTestSkipped()) {
			return null;
		}

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = detailCallResult.getResult();

		return budgetAnalysisDetailOTO;
	}

	private BCcDataId startAndGetBudgetAnalysisTransactionId(BCcDataId aBudgetAnalysisId) {

		BCiMethodCallResult<BCiStartTransactionResultOTO> startBudgetAnalysisTransactionCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.startBudgetAnalysisTransaction(aBudgetAnalysisId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		if (startBudgetAnalysisTransactionCallResult.isTestSkipped()) {
			return null;
		}

		BCiStartTransactionResultOTO startTransactionResultOTO = startBudgetAnalysisTransactionCallResult.getResult();
		BCcDataId budgetAnalysisTransactionId = startTransactionResultOTO.getTransactionId();

		return budgetAnalysisTransactionId;
	}

	private BCcDataId startAndGetBudgetAnalysisSelectionPromoteActionTransaction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCiBudgetAnalysisDetailOTO aBudgetAnalysisDetailOTO) {
		BCiMethodCallResult<BCcDataId> startTransactionCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.startBudgetAnalysisAvailablePromoteActionSelectionTransaction(
						aBudgetAnalysisId,
						aBudgetAnalysisTransactionId,
						aBudgetAnalysisDetailOTO.getCarBrand(),
						aBudgetAnalysisDetailOTO.getValidSince(),
						aBudgetAnalysisDetailOTO.getValidUntil()),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		if (startTransactionCallResult.isTestSkipped()) {
			return null;
		}

		BCcDataId transactionId = startTransactionCallResult.getResult();

		return transactionId;
	}

	private void rollbackBudgetAnalysisTransaction(BCcDataId aBudgetAnalysisId, BCcDataId aBudgetAnalysisTransactionId) {
		BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.rollbackBudgetAnalysisTransaction(
						aBudgetAnalysisId,
						aBudgetAnalysisTransactionId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());
	}

	private void rollbackBudgetAnalysisPromoteActionTransaction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aBudgetAnalysisPromoteActionSelectionTransactionId) {
		BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.rollbackBudgetAnalysisAvailablePromoteActionSelectionTransaction(
						aBudgetAnalysisId,
						aBudgetAnalysisTransactionId,
						aBudgetAnalysisPromoteActionSelectionTransactionId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());
	}

	private void commitBudgetAnalysisPromoteActionTransaction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aBudgetAnalysisPromoteActionSelectionTransactionId) {
		BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.commitBudgetAnalysisAvailablePromoteActionSelectionTransaction(
						aBudgetAnalysisId,
						aBudgetAnalysisTransactionId,
						aBudgetAnalysisPromoteActionSelectionTransactionId,
						BCnBudgetAnalysisPromoteActionVersionSelectionType.LAST),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());
	}

	private void commitOrRollbackBudgetAnalysisPromoteActionTransaction(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			BCcDataId aBudgetAnalysisPromoteActionSelectionTransactionId,
			Boolean aToCommitBudgetAnalysisPromoteActionTransaction) {

		if (aToCommitBudgetAnalysisPromoteActionTransaction) {
			commitBudgetAnalysisPromoteActionTransaction(
					aBudgetAnalysisId,
					aBudgetAnalysisTransactionId,
					aBudgetAnalysisPromoteActionSelectionTransactionId);
		}
		else {
			rollbackBudgetAnalysisPromoteActionTransaction(
					aBudgetAnalysisId,
					aBudgetAnalysisTransactionId,
					aBudgetAnalysisPromoteActionSelectionTransactionId);
		}
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getBudgetAnalysisDetailForNew(BCcDataId, BCnBudgetAnalysisType)}
	 */
	@Test
	public void testGetBudgetAnalysisDetailForNew() {

		BCiMethodCallResult<BCiBudgetAnalysisDetailOTO> budgetAnalysisDetailForNewResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisDetailForNew(budgetAnalysisTestParameter.getBudgetAnalysisId(), null),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisDetailForNewException());

		if (budgetAnalysisDetailForNewResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = budgetAnalysisDetailForNewResult.getResult();
		Assert.assertNotNull(budgetAnalysisDetailOTO);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#createBudgetAnalysis(BCiNewBudgetAnalysisITO)}
	 */
	@Test
	public void testCreateBudgetAnalysis() {

		BCiMethodCallResult<BCiBudgetAnalysisDetailOTO> budgetAnalysisDetailResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisDetail(budgetAnalysisTestParameter.getBudgetAnalysisId()),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (budgetAnalysisDetailResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = budgetAnalysisDetailResult.getResult();
		Assert.assertNotNull(budgetAnalysisDetailOTO);

		BCiMethodCallResult<BCiBudgetAnalysisDetailOTO> budgetAnalysisDetailForNewResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisDetailForNew(null, BCnBudgetAnalysisType.MONETARY),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisDetailForNewException());

		if (budgetAnalysisDetailForNewResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailForNewOTO = budgetAnalysisDetailForNewResult.getResult();
		Assert.assertNotNull(budgetAnalysisDetailForNewOTO);

		BCcgdNewBudgetAnalysisITO newBudgetAnalysisITO = new BCcgdNewBudgetAnalysisITO();
		fillBudgetAnalysisITO(newBudgetAnalysisITO, budgetAnalysisDetailOTO);

		newBudgetAnalysisITO.setValidSince(budgetAnalysisTestParameter.getValidSince());
		newBudgetAnalysisITO.setBudgetAnalysisType(budgetAnalysisTestParameter.getBudgetAnalysisType());
		newBudgetAnalysisITO.setValidUntil(budgetAnalysisTestParameter.getValidUntil());
		newBudgetAnalysisITO.setTransactionId(budgetAnalysisDetailForNewOTO.getTransactionId());
		newBudgetAnalysisITO.setGroupingType(budgetAnalysisTestParameter.getBudgetAnalysisGroupingType());
		newBudgetAnalysisITO.setKpiType(budgetAnalysisTestParameter.getKpiType());
		newBudgetAnalysisITO.setSourceBaselineBudgetId(budgetAnalysisTestParameter.getSourceBaselineBudgetId());
		newBudgetAnalysisITO.setSourceMonetaryBasisType(budgetAnalysisTestParameter.getSourceMonetaryBasisType());
		newBudgetAnalysisITO.setSourcePenetrationPercentage(budgetAnalysisTestParameter.getSourcePenetrationPercentage());
		newBudgetAnalysisITO.setTargetBaselineBudgetId(budgetAnalysisTestParameter.getTargetBaselineBudgetId());
		newBudgetAnalysisITO.setTargetMonetaryBasisType(budgetAnalysisTestParameter.getTargetMonetaryBasisType());
		newBudgetAnalysisITO.setTargetPenetrationPercentage(budgetAnalysisTestParameter.getTargetPenetrationPercentage());

		BCiMethodCallResult<BCcDataId> budgetAnalysisCreationResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.createBudgetAnalysis(newBudgetAnalysisITO),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (budgetAnalysisCreationResult.isTestSkipped()) {
			return;
		}

		BCcDataId budgetAnalysisId = budgetAnalysisCreationResult.getResult();
		Assert.assertNotNull(budgetAnalysisId);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#modifyBudgetAnalysis(BCiChangedBudgetAnalysisITO)}
	 */
	@Test
	public void testModifyBudgetAnalysis() {

		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();

		BCiMethodCallResult<BCiBudgetAnalysisDetailOTO> budgetAnalysisDetailResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisDetail(budgetAnalysisId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (budgetAnalysisDetailResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = budgetAnalysisDetailResult.getResult();
		Assert.assertNotNull(budgetAnalysisDetailOTO);

		BCcDataId budgetAnalysisTransactionId = startAndGetBudgetAnalysisTransactionId(budgetAnalysisId);
		if (budgetAnalysisTransactionId == null) {
			return;
		}

		BCcgdChangedBudgetAnalysisITO changedBudgetAnalysisITO = new BCcgdChangedBudgetAnalysisITO();
		fillBudgetAnalysisITO(changedBudgetAnalysisITO, budgetAnalysisDetailOTO);

		changedBudgetAnalysisITO.setBudgetAnalysisId(budgetAnalysisId);
		changedBudgetAnalysisITO.setChangeTimestamp(budgetAnalysisDetailOTO.getChangeTimestamp());
		changedBudgetAnalysisITO.setValidSince(budgetAnalysisTestParameter.getValidSince());
		changedBudgetAnalysisITO.setValidUntil(budgetAnalysisTestParameter.getValidUntil());
		changedBudgetAnalysisITO.setTransactionId(budgetAnalysisTransactionId);
		changedBudgetAnalysisITO.setGroupingType(budgetAnalysisTestParameter.getBudgetAnalysisGroupingType());

		BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.modifyBudgetAnalysis(changedBudgetAnalysisITO),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedModificationException());

		BCiMethodCallResult<BCiBudgetAnalysisDetailOTO> budgetAnalysisDetailAfterModifyResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisDetail(budgetAnalysisId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (budgetAnalysisDetailAfterModifyResult.isTestSkipped()) {
			return;
		}
		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailAfterModify = budgetAnalysisDetailAfterModifyResult.getResult();
		Assert.assertEquals(budgetAnalysisDetailAfterModify.getBudgetAnalysisName(), changedBudgetAnalysisITO.getBudgetAnalysisName());
	}

	private void fillBudgetAnalysisITO(BCigdBudgetAnalysisITO aBudgetAnalysisITO, BCiBudgetAnalysisDetailOTO aBudgetAnalysisDetailOTO) {

		List<BCcDataId> customerCategoryIdList = aBudgetAnalysisDetailOTO.getCustomerCategoryList().stream().map(BCiKeyValueOTO::getId).collect(
				Collectors.toList());
		List<BCcDataId> carModelIdList = aBudgetAnalysisDetailOTO.getCarModelList().stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());
		List<BCcDataId> promoteActionTypeBudgetGroupList = aBudgetAnalysisDetailOTO.getPromoteActionTypeBudgetGroupList().stream().filter(
				BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO::isSelected).map(
				BCiKeyValueOTO::getId).collect(Collectors.toList());

		aBudgetAnalysisITO.setTransactionId(aBudgetAnalysisDetailOTO.getTransactionId());
		aBudgetAnalysisITO.setPlanningYearId(
				aBudgetAnalysisDetailOTO.getPlanningYear() == null ? null : aBudgetAnalysisDetailOTO.getPlanningYear().getId());
		aBudgetAnalysisITO.setCarBrand(aBudgetAnalysisDetailOTO.getCarBrand());
		aBudgetAnalysisITO.setBudgetAnalysisName(aBudgetAnalysisDetailOTO.getBudgetAnalysisName());
		aBudgetAnalysisITO.setValidSince(aBudgetAnalysisDetailOTO.getValidSince());
		aBudgetAnalysisITO.setValidUntil(aBudgetAnalysisDetailOTO.getValidUntil());
		aBudgetAnalysisITO.setVisibilityType(aBudgetAnalysisDetailOTO.getVisibilityType());
		aBudgetAnalysisITO.setPromoteActionTypeBudgetGroupList(promoteActionTypeBudgetGroupList);
		aBudgetAnalysisITO.setSourceMonetaryBasisType(BCnBudgetAnalysisMonetaryBasisType.valueOf(aBudgetAnalysisDetailOTO.getSourceMonetaryBasisType().getId()));
		aBudgetAnalysisITO.setSourceBaselineBudgetId(
				aBudgetAnalysisDetailOTO.getSourceBaselineBudget() == null ? null : aBudgetAnalysisDetailOTO.getSourceBaselineBudget().getId());
		aBudgetAnalysisITO.setSourceVolumeBasisVersionId(aBudgetAnalysisDetailOTO.getSourceVolumeBasisVersion() == null
				? null
				: aBudgetAnalysisDetailOTO.getSourceVolumeBasisVersion().getId());
		aBudgetAnalysisITO.setSourceDataSourceType(aBudgetAnalysisDetailOTO.getSourceDataSourceType());
		aBudgetAnalysisITO.setSourcePenetrationPercentage(aBudgetAnalysisDetailOTO.getSourcePenetrationPercentage());
		aBudgetAnalysisITO.setTargetMonetaryBasisType(BCnBudgetAnalysisMonetaryBasisType.valueOf(aBudgetAnalysisDetailOTO.getTargetMonetaryBasisType().getId()));
		aBudgetAnalysisITO.setTargetBaselineBudgetId(
				aBudgetAnalysisDetailOTO.getTargetBaselineBudget() == null ? null : aBudgetAnalysisDetailOTO.getTargetBaselineBudget().getId());
		aBudgetAnalysisITO.setTargetVolumeBasisVersionId(aBudgetAnalysisDetailOTO.getTargetVolumeBasisVersion() == null
				? null
				: aBudgetAnalysisDetailOTO.getTargetVolumeBasisVersion().getId());
		aBudgetAnalysisITO.setTargetDataSourceType(aBudgetAnalysisDetailOTO.getTargetDataSourceType());
		aBudgetAnalysisITO.setTargetPenetrationPercentage(aBudgetAnalysisDetailOTO.getTargetPenetrationPercentage());
		aBudgetAnalysisITO.setCarModelList(carModelIdList);
		aBudgetAnalysisITO.setCustomerCategoryList(customerCategoryIdList);
		aBudgetAnalysisITO.setGroupingType(BCnBudgetAnalysisGroupingType.valueOf(aBudgetAnalysisDetailOTO.getGroupingType().getId()));
		aBudgetAnalysisITO.setKpiType(aBudgetAnalysisDetailOTO.getKpiType());
		aBudgetAnalysisITO.setPromoteActionVersionSelectionType(aBudgetAnalysisDetailOTO.getPromoteActionVersionSelectionType());

	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#modifyBudgetAnalysisPromoteActionList(BCcDataId, BCcDataId, BCnCarBrand, Date, Date, BCnBudgetAnalysisPromoteActionVersionSelectionType)}
	 */
	@Test
	public void testModifyBudgetAnalysisPromoteActionList() {
		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = getBudgetAnalysisDetailOTO(budgetAnalysisId);
		if (budgetAnalysisDetailOTO == null) {
			return;
		}

		BCcDataId budgetAnalysisTransactionId = startAndGetBudgetAnalysisTransactionId(budgetAnalysisId);
		if (budgetAnalysisTransactionId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiBudgetAnalysisPromoteActionItemOTO>> budgetAnalysisPromoteActionListResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.modifyBudgetAnalysisPromoteActionList(
						budgetAnalysisId,
						budgetAnalysisTransactionId,
						budgetAnalysisDetailOTO.getCarBrand(),
						budgetAnalysisDetailOTO.getValidSince(),
						budgetAnalysisDetailOTO.getValidUntil(),
						budgetAnalysisDetailOTO.getPromoteActionVersionSelectionType()),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		if (budgetAnalysisPromoteActionListResult.isTestSkipped()) {
			return;
		}

		List<BCiBudgetAnalysisPromoteActionItemOTO> result = budgetAnalysisPromoteActionListResult.getResult();
		Assert.assertEquals((Integer) result.size(), budgetAnalysisTestParameter.getExpectedBudgetAnalysisPromoteActionCount());

		rollbackBudgetAnalysisTransaction(budgetAnalysisId, budgetAnalysisTransactionId);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#modifyBudgetAnalysisPromoteActionSelection(BCcDataId, BCcDataId, BCcDataId, Date, Date, BCnBudgetAnalysisPromoteActionVersionSelectionType, boolean)}
	 */
	@Test
	public void testModifyBudgetAnalysisPromoteActionSelection() {

		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();
		BCcDataId promoteActionId = budgetAnalysisTestParameter.getPromoteActionId();
		if (budgetAnalysisId == null || promoteActionId == null) {
			return;
		}

		BCcDataId budgetAnalysisTransactionId = startAndGetBudgetAnalysisTransactionId(budgetAnalysisId);
		if (budgetAnalysisTransactionId == null) {
			return;
		}

		BCiMethodCallResult<BCiBudgetAnalysisPromoteActionModificationResultOTO> budgetAnalysisPromoteActionResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.modifyBudgetAnalysisPromoteActionSelection(
						budgetAnalysisId,
						budgetAnalysisTransactionId,
						promoteActionId,
						budgetAnalysisTestParameter.getValidSince(),
						budgetAnalysisTestParameter.getValidUntil(),
						BCnBudgetAnalysisPromoteActionVersionSelectionType.LAST,
						budgetAnalysisTestParameter.isSelected()),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		if (budgetAnalysisPromoteActionResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisPromoteActionModificationResultOTO result = budgetAnalysisPromoteActionResult.getResult();
		Assert.assertNotNull(result.getCurrentPromoteActionItem());

		rollbackBudgetAnalysisTransaction(budgetAnalysisId, budgetAnalysisTransactionId);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#modifyBudgetAnalysisPromoteActionVersion(BCcDataId, BCcDataId, Date, Date, BCcDataId)}
	 */
	@Test
	public void testModifyBudgetAnalysisPromoteActionVersion() {

		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();
		BCcDataId promoteActionId = budgetAnalysisTestParameter.getPromoteActionId();
		if (budgetAnalysisId == null || promoteActionId == null) {
			return;
		}

		BCcDataId budgetAnalysisTransactionId = startAndGetBudgetAnalysisTransactionId(budgetAnalysisId);
		if (budgetAnalysisTransactionId == null) {
			return;
		}

		BCiMethodCallResult<BCiBudgetAnalysisPromoteActionModificationResultOTO> budgetAnalysisPromoteActionResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.modifyBudgetAnalysisPromoteActionVersion(
						budgetAnalysisId,
						budgetAnalysisTransactionId,
						budgetAnalysisTestParameter.getValidSince(),
						budgetAnalysisTestParameter.getValidUntil(),
						budgetAnalysisTestParameter.getPromoteActionVersionId()),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		if (budgetAnalysisPromoteActionResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisPromoteActionModificationResultOTO result = budgetAnalysisPromoteActionResult.getResult();
		Assert.assertNotNull(result.getCurrentPromoteActionItem());

		rollbackBudgetAnalysisTransaction(budgetAnalysisId, budgetAnalysisTransactionId);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getBudgetAnalysisAvailablePromoteActionBrowseView(BCcDataId, BCcDataId, BCcDataId, BCnCarBrand, Date, Date, BCiDataFilterITO)} ()}
	 */
	@Test
	public void testGetBudgetAnalysisAvailablePromoteActionBrowseView() {
		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = getBudgetAnalysisDetailOTO(budgetAnalysisId);
		if (budgetAnalysisDetailOTO == null) {
			return;
		}

		BCcDataId budgetAnalysisTransactionId = startAndGetBudgetAnalysisTransactionId(budgetAnalysisId);
		if (budgetAnalysisTransactionId == null) {
			return;
		}

		BCcDataId transactionId = startAndGetBudgetAnalysisSelectionPromoteActionTransaction(
				budgetAnalysisId,
				budgetAnalysisTransactionId,
				budgetAnalysisDetailOTO);

		if (transactionId == null) {
			return;
		}

		BCiMethodCallResult<BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO> browseViewCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisAvailablePromoteActionBrowseView(
						budgetAnalysisId,
						budgetAnalysisTransactionId,
						transactionId,
						budgetAnalysisDetailOTO.getCarBrand(),
						budgetAnalysisDetailOTO.getValidSince(),
						budgetAnalysisDetailOTO.getValidUntil(),
						BCsFilterUtils.createFilter(null, Collections.emptyList())),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		if (browseViewCallResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO result = browseViewCallResult.getResult();
		Assert.assertNotNull(result);

		commitOrRollbackBudgetAnalysisPromoteActionTransaction(
				budgetAnalysisId,
				budgetAnalysisTransactionId,
				transactionId,
				budgetAnalysisTestParameter.isBudgetAnalysisPromoteActionTransactionCommitExpected());
		rollbackBudgetAnalysisTransaction(budgetAnalysisId, budgetAnalysisTransactionId);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getBudgetAnalysisAvailablePromoteActionBrowseExport(BCcDataId, BCcDataId, BCcDataId, BCnCarBrand, Date, Date, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetBudgetAnalysisAvailablePromoteActionBrowseExport() {
		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = getBudgetAnalysisDetailOTO(budgetAnalysisId);
		if (budgetAnalysisDetailOTO == null) {
			return;
		}

		BCcDataId budgetAnalysisTransactionId = startAndGetBudgetAnalysisTransactionId(budgetAnalysisId);
		if (budgetAnalysisTransactionId == null) {
			return;
		}

		BCcDataId transactionId = startAndGetBudgetAnalysisSelectionPromoteActionTransaction(
				budgetAnalysisId,
				budgetAnalysisTransactionId,
				budgetAnalysisDetailOTO);

		if (transactionId == null) {
			return;
		}

		BCiMethodCallResult<BCcDataId> exportCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisAvailablePromoteActionBrowseExport(
						budgetAnalysisId,
						budgetAnalysisTransactionId,
						transactionId,
						budgetAnalysisDetailOTO.getCarBrand(),
						budgetAnalysisDetailOTO.getValidSince(),
						budgetAnalysisDetailOTO.getValidUntil(),
						BCsFilterUtils.createDefaultExportDataFilter(
								Collections.singletonList(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.IS_SELECTED)
										.toArray(new String[0]),
								null)),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		if (exportCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId result = exportCallResult.getResult();
		Assert.assertNotNull(result);

		commitOrRollbackBudgetAnalysisPromoteActionTransaction(
				budgetAnalysisId,
				budgetAnalysisTransactionId,
				transactionId,
				budgetAnalysisTestParameter.isBudgetAnalysisPromoteActionTransactionCommitExpected());
		rollbackBudgetAnalysisTransaction(budgetAnalysisId, budgetAnalysisTransactionId);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#selectBudgetAnalysisAvailablePromoteAction(BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testSelectBudgetAnalysisAvailablePromoteAction() {
		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();
		BCcDataId promoteActionId = budgetAnalysisTestParameter.getPromoteActionId();

		if (budgetAnalysisId == null || promoteActionId == null) {
			return;
		}

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = getBudgetAnalysisDetailOTO(budgetAnalysisId);
		if (budgetAnalysisDetailOTO == null) {
			return;
		}

		BCcDataId budgetAnalysisTransactionId = startAndGetBudgetAnalysisTransactionId(budgetAnalysisId);
		if (budgetAnalysisTransactionId == null) {
			return;
		}

		BCcDataId transactionId = startAndGetBudgetAnalysisSelectionPromoteActionTransaction(
				budgetAnalysisId,
				budgetAnalysisTransactionId,
				budgetAnalysisDetailOTO);

		if (transactionId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.selectBudgetAnalysisAvailablePromoteAction(
						budgetAnalysisId,
						budgetAnalysisTransactionId,
						transactionId,
						promoteActionId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());


		commitOrRollbackBudgetAnalysisPromoteActionTransaction(
				budgetAnalysisId,
				budgetAnalysisTransactionId,
				transactionId,
				budgetAnalysisTestParameter.isBudgetAnalysisPromoteActionTransactionCommitExpected());
		rollbackBudgetAnalysisTransaction(budgetAnalysisId, budgetAnalysisTransactionId);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#deselectBudgetAnalysisAvailablePromoteAction(BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testDeselectBudgetAnalysisAvailablePromoteAction() {
		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();
		BCcDataId promoteActionId = budgetAnalysisTestParameter.getPromoteActionId();

		if (budgetAnalysisId == null || promoteActionId == null) {
			return;
		}

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = getBudgetAnalysisDetailOTO(budgetAnalysisId);
		if (budgetAnalysisDetailOTO == null) {
			return;
		}

		BCcDataId budgetAnalysisTransactionId = startAndGetBudgetAnalysisTransactionId(budgetAnalysisId);
		if (budgetAnalysisTransactionId == null) {
			return;
		}

		BCcDataId transactionId = startAndGetBudgetAnalysisSelectionPromoteActionTransaction(
				budgetAnalysisId,
				budgetAnalysisTransactionId,
				budgetAnalysisDetailOTO);

		if (transactionId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.selectBudgetAnalysisAvailablePromoteAction(
						budgetAnalysisId,
						budgetAnalysisTransactionId,
						transactionId,
						promoteActionId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.deselectBudgetAnalysisAvailablePromoteAction(
						budgetAnalysisId,
						budgetAnalysisTransactionId,
						transactionId,
						promoteActionId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisPromoteActionsModificationException());

		commitOrRollbackBudgetAnalysisPromoteActionTransaction(
				budgetAnalysisId,
				budgetAnalysisTransactionId,
				transactionId,
				budgetAnalysisTestParameter.isBudgetAnalysisPromoteActionTransactionCommitExpected());
		rollbackBudgetAnalysisTransaction(budgetAnalysisId, budgetAnalysisTransactionId);
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#calculateBudgetAnalysisData(BCcDataId, BCnBudgetAnalysisType, BCiBudgetAnalysisITO)}
	 */
	@Test
	public void testCalculateBudgetAnalysisData() {

		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();

		BCiMethodCallResult<BCiBudgetAnalysisDetailOTO> budgetAnalysisDetailResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getBudgetAnalysisDetail(budgetAnalysisId),
				budgetAnalysisTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (budgetAnalysisDetailResult.isTestSkipped()) {
			return;
		}

		BCiBudgetAnalysisDetailOTO budgetAnalysisDetailOTO = budgetAnalysisDetailResult.getResult();
		Assert.assertNotNull(budgetAnalysisDetailOTO);

		BCnBudgetAnalysisType budgetAnalysisType = budgetAnalysisDetailOTO.getBudgetAnalysisType();
		BCcDataId sourceBaselineBudgetId =
				budgetAnalysisDetailOTO.getSourceBaselineBudget() != null ? budgetAnalysisDetailOTO.getSourceBaselineBudget().getId() : null;

		BCigdBudgetAnalysisITO budgetAnalysisITO = new BCcgdBudgetAnalysisITO();
		fillBudgetAnalysisITO(budgetAnalysisITO, budgetAnalysisDetailOTO);
		budgetAnalysisITO.setValidSince(budgetAnalysisTestParameter.getValidSince());
		budgetAnalysisITO.setValidUntil(budgetAnalysisTestParameter.getValidUntil());

		List<BCnBudgetAnalysisKpiType> kpiTypeList = budgetAnalysisFacade.getAvailableBudgetAnalysisKpiTypeList(budgetAnalysisType);
		List<BCiBudgetAnalysisMonetaryBasisTypeOTO> availableBudgetAnalysisMonetaryBasisTypeList = budgetAnalysisFacade.getAvailableBudgetAnalysisMonetaryBasisTypeList(
				budgetAnalysisType, null);
		List<BCiBudgetAnalysisGroupingTypeOTO> availableBudgetAnalysisGroupingTypeList = budgetAnalysisFacade.getAvailableBudgetAnalysisGroupingTypeList();

		for (BCiBudgetAnalysisMonetaryBasisTypeOTO monetaryBasisTypeOTO : availableBudgetAnalysisMonetaryBasisTypeList) {
			BCnBudgetAnalysisMonetaryBasisType monetaryBasisType = BCnBudgetAnalysisMonetaryBasisType.valueOf(
					monetaryBasisTypeOTO.getId());
			budgetAnalysisITO.setSourceMonetaryBasisType(monetaryBasisType);

			if (BCnPermissionLevel.ENABLED.equals(monetaryBasisTypeOTO.getBaselineBudgetFieldPermissionLevel())) {
				if (sourceBaselineBudgetId == null) {
					continue;
				}
				else {
					budgetAnalysisITO.setSourceBaselineBudgetId(sourceBaselineBudgetId);
				}
			}
			else {
				budgetAnalysisITO.setSourceBaselineBudgetId(null);
			}

			for (BCnBudgetAnalysisKpiType kpiType : kpiTypeList) {
				budgetAnalysisITO.setKpiType(kpiType);
				for (BCiBudgetAnalysisGroupingTypeOTO groupingTypeOTO : availableBudgetAnalysisGroupingTypeList) {
					BCnBudgetAnalysisGroupingType groupingType = BCnBudgetAnalysisGroupingType.valueOf(groupingTypeOTO.getId());
					if (BCnBudgetAnalysisGroupingType.PROMOTE_ACTION.equals(groupingType)
							&& BCnBudgetAnalysisMonetaryBasisType.BASELINE_BUDGET.equals(monetaryBasisType))

						budgetAnalysisITO.setGroupingType(groupingType);

					BCiMethodCallResult<BCiBudgetAnalysisDataOTO> methodCallResult = BCsAssert.assertMethodCall(
							() -> budgetAnalysisFacade.calculateBudgetAnalysisData(
									budgetAnalysisId,
									budgetAnalysisDetailOTO.getBudgetAnalysisType(),
									budgetAnalysisITO),
							budgetAnalysisTestParameter.getExpectedExceptions().getExpectedBudgetAnalysisCalculationException());

					if (methodCallResult.isTestSkipped()) {
						return;
					}

					BCiBudgetAnalysisDataOTO budgetAnalysisDataOTO = methodCallResult.getResult();

					Assert.assertNotNull(budgetAnalysisDataOTO);
					Assert.assertNotNull(budgetAnalysisDataOTO.getValueList());
					Assert.assertFalse(budgetAnalysisDataOTO.getValueList().isEmpty());
					Assert.assertNotNull(budgetAnalysisDataOTO.getTotalValue());
					Assert.assertNotNull(budgetAnalysisDataOTO.getTotalValue().getSourceValue());
					Assert.assertNotNull(budgetAnalysisDataOTO.getTotalValue().getTargetValue());
				}
			}
		}
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailablePlanningYearList()}
	 */
	@Test
	public void testGetAvailablePlanningYearList() {
		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, Integer>>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailablePlanningYearList());

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, Integer>> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals((Integer) resultList.size(), budgetAnalysisTestParameter.getExpectedAvailablePlanningYearCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableBudgetAnalysisMonetaryBasisTypeList(BCnBudgetAnalysisType, List)}
	 */
	@Test
	public void testGetAvailableBudgetAnalysisMonetaryBasisTypeList() {
		BCiMethodCallResult<List<BCiBudgetAnalysisMonetaryBasisTypeOTO>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableBudgetAnalysisMonetaryBasisTypeList(BCnBudgetAnalysisType.MONETARY, null));

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCiBudgetAnalysisMonetaryBasisTypeOTO> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals(
				(Integer) resultList.size(),
				budgetAnalysisTestParameter.getExpectedAvailableBudgetAnalysisMonetaryBasisTypeCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableBaselineBudgetList(BCcDataId, BCnCarBrand)}
	 */
	@Test
	public void testGetAvailableBaselineBudgetList() {
		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableBaselineBudgetList(
						budgetAnalysisTestParameter.getPlanningYearId(),
						budgetAnalysisTestParameter.getCarBrand()));

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals((Integer) resultList.size(), budgetAnalysisTestParameter.getExpectedAvailableBaselineBudgetCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableVolumeBasisVersionList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableVolumeBasisVersionList() {
		BCiMethodCallResult<List<BCiBudgetAnalysisVolumeBasisVersionOTO>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableVolumeBasisVersionList(budgetAnalysisTestParameter.getPlanningYearId()));

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCiBudgetAnalysisVolumeBasisVersionOTO> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals((Integer) resultList.size(), budgetAnalysisTestParameter.getExpectedAvailableVolumeBasisVersionCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableDataSourceTypeList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableDataSourceTypeList() {
		BCiMethodCallResult<List<BCnDataSourceType>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableDataSourceTypeList(budgetAnalysisTestParameter.getVolumeBasisVersionId()));

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCnDataSourceType> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals((Integer) resultList.size(), budgetAnalysisTestParameter.getExpectedAvailableDataSourceTypeCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableCarBrandList()}
	 */
	@Test
	public void testGetAvailableCarBrandList() {

		List<BCnCarBrand> availableCarBrandList = budgetAnalysisFacade.getAvailableCarBrandList();

		Assert.assertNotNull(availableCarBrandList);
		Assert.assertFalse(availableCarBrandList.isEmpty());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableCarModelList(BCcDataId, BCcDataId, BCnBudgetAnalysisPromoteActionVersionSelectionType, BCcDataId, BCnDataSourceType, BCcDataId, BCnDataSourceType, BCcDataId, BCnCarBrand)}
	 */
	@Test
	public void testGetAvailableCarModelList() {

		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();

		if (budgetAnalysisId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableCarModelList(
						budgetAnalysisId,
						null,
						budgetAnalysisTestParameter.getSelectionType(),
						budgetAnalysisTestParameter.getVolumeBasisVersionId(),
						budgetAnalysisTestParameter.getSourceDataSourceType(),
						budgetAnalysisTestParameter.getTargetVolumeBasisVersionId(),
						budgetAnalysisTestParameter.getTargetDataSourceType(),
						budgetAnalysisTestParameter.getPlanningYearId(),
						budgetAnalysisTestParameter.getCarBrand()));

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals((Integer) resultList.size(), budgetAnalysisTestParameter.getExpectedAvailableCarModelCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableCarModelList2(BCcDataId, BCcDataId, BCnBudgetAnalysisPromoteActionVersionSelectionType, BCcDataId, BCnDataSourceType, BCcDataId, BCnDataSourceType, BCcDataId, BCnCarBrand)}
	 */
	@Test
	public void testGetAvailableCarModelList2() {

		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();

		if (budgetAnalysisId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiCarModelSelectableTreeItemOTO>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableCarModelList2(
						budgetAnalysisId,
						null,
						budgetAnalysisTestParameter.getSelectionType(),
						budgetAnalysisTestParameter.getVolumeBasisVersionId(),
						budgetAnalysisTestParameter.getSourceDataSourceType(),
						budgetAnalysisTestParameter.getTargetVolumeBasisVersionId(),
						budgetAnalysisTestParameter.getTargetDataSourceType(),
						budgetAnalysisTestParameter.getPlanningYearId(),
						budgetAnalysisTestParameter.getCarBrand()));

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCiCarModelSelectableTreeItemOTO> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals(resultList.size(), 1);

		BCiCarModelSelectableTreeItemOTO rootCarModelItemOTO = resultList.get(0);

		Assert.assertEquals(
				(Integer) rootCarModelItemOTO.getChildrenList().size(),
				budgetAnalysisTestParameter.getExpectedAvailableCarModelCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableCustomerCategoryList(BCcDataId, BCcDataId, BCnBudgetAnalysisPromoteActionVersionSelectionType, BCcDataId, BCnDataSourceType, BCcDataId, BCnDataSourceType)}
	 */
	@Test(enabled = false)
	public void testGetAvailableCustomerCategoryList() {
		BCcDataId budgetAnalysisId = budgetAnalysisTestParameter.getBudgetAnalysisId();

		if (budgetAnalysisId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiCustomerCategorySelectableTreeItemOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableCustomerCategoryList(
						budgetAnalysisId,
						null,
						budgetAnalysisTestParameter.getSelectionType(),
						budgetAnalysisTestParameter.getVolumeBasisVersionId(),
						budgetAnalysisTestParameter.getSourceDataSourceType(),
						budgetAnalysisTestParameter.getTargetVolumeBasisVersionId(),
						budgetAnalysisTestParameter.getTargetDataSourceType()));

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiCustomerCategorySelectableTreeItemOTO> resultList = methodCallResult.getResult();
		Assert.assertNotNull(resultList);

		Queue<BCiCustomerCategorySelectableTreeItemOTO> queue = new LinkedList<>(resultList);
		int leavesCount = 0;
		while (!queue.isEmpty()) {
			BCiCustomerCategorySelectableTreeItemOTO customerCategorySelectableTreeItemOTO = queue.poll();
			List<BCiCustomerCategorySelectableTreeItemOTO> childrenList = customerCategorySelectableTreeItemOTO.getChildrenList();
			if (childrenList == null || childrenList.isEmpty()) {
				leavesCount++;
			}
			else {
				queue.addAll(childrenList);
			}
		}

		Assert.assertEquals((Integer) leavesCount, budgetAnalysisTestParameter.getExpectedAvailableCustomerCategoryCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailablePromoteActionVersionList(BCcDataId, Date, Date)}
	 */
	@Test
	public void testGetAvailablePromoteActionVersionList() {

		BCcDataId promoteActionId = budgetAnalysisTestParameter.getPromoteActionId();
		if (promoteActionId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailablePromoteActionVersionList(
						promoteActionId,
						budgetAnalysisTestParameter.getPromoteActionValidSince(),
						budgetAnalysisTestParameter.getPromoteActionValidUntil()));

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals((Integer) resultList.size(), budgetAnalysisTestParameter.getExpectedAvailablePromoteActionVersionCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableBudgetAnalysisGroupingTypeList()}
	 */
	@Test
	public void testGetAvailableBudgetAnalysisGroupingTypeList() {
		BCiMethodCallResult<List<BCiBudgetAnalysisGroupingTypeOTO>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableBudgetAnalysisGroupingTypeList());

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCiBudgetAnalysisGroupingTypeOTO> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals((Integer) resultList.size(), budgetAnalysisTestParameter.getExpectedAvailableBudgetAnalysisGroupingTypeCount());
	}

	/**
	 * Tests {@link BCiBudgetAnalysisFacade#getAvailableBudgetAnalysisKpiTypeList(BCnBudgetAnalysisType)}
	 */
	@Test
	public void testGetAvailableBudgetAnalysisKpiTypeList() {
		BCiMethodCallResult<List<BCnBudgetAnalysisKpiType>> getterCallResult = BCsAssert.assertMethodCall(
				() -> budgetAnalysisFacade.getAvailableBudgetAnalysisKpiTypeList(BCnBudgetAnalysisType.MONETARY));

		if (getterCallResult.isTestSkipped()) {
			return;
		}

		List<BCnBudgetAnalysisKpiType> resultList = getterCallResult.getResult();
		Assert.assertNotNull(resultList);
		Assert.assertEquals((Integer) resultList.size(), budgetAnalysisTestParameter.getExpectedAvailableBudgetAnalysisKpiTypeCount());
	}
}
