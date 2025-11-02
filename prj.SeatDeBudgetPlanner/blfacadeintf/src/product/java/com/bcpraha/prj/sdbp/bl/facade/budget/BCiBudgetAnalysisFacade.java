package com.bcpraha.prj.sdbp.bl.facade.budget;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBudgetAnalysisGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBudgetAnalysisPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisGroupingTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisMonetaryBasisTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiChangedBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiNewBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarModelSelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisFacade}
 * </p>
 * <p>
 * Description: Budget Analysis Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.03.2021 10:44
 */
@Validated
public interface BCiBudgetAnalysisFacade {

	/**
	 * Gets budget analysis browse view
	 *
	 * @param aDataFilter data filter
	 * @return budget analysis browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBudgetAnalysisBrowseViewOTO getBudgetAnalysisBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify  grid configuration according to given view type.
	 *
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyBudgetAnalysisGridConfiguration(
			@NotNull BCnBudgetAnalysisGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBudgetAnalysisBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getBudgetAnalysisBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @return budget analysis overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBudgetAnalysisOverviewOTO getBudgetAnalysisOverview();

	/**
	 * @param aBudgetAnalysisId budget analysis ID
	 * @return budget analysis detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBudgetAnalysisDetailOTO getBudgetAnalysisDetail(@NotNull BCcDataId aBudgetAnalysisId);

	/**
	 * @param aBudgetAnalysisId source budget analysis id
	 * @param aBudgetAnalysisType budget analysis type
	 * @return budget analysis detail OTO for new budget analysis
	 */
	@NotNull
	@ValidTO
	BCiBudgetAnalysisDetailOTO getBudgetAnalysisDetailForNew(
			BCcDataId aBudgetAnalysisId,
			BCnBudgetAnalysisType aBudgetAnalysisType);

	/**
	 * @param aNewBudgetAnalysisITO new budget analysis ITO
	 * @return Identifier of just created budget analysis
	 */
	@NotNull
	BCcDataId createBudgetAnalysis(@NotNull @Valid @ValidTO BCiNewBudgetAnalysisITO aNewBudgetAnalysisITO);

	/**
	 * @param aChangedBudgetAnalysisITO changed budget analysis ITO
	 */
	void modifyBudgetAnalysis(@NotNull @Valid @ValidTO BCiChangedBudgetAnalysisITO aChangedBudgetAnalysisITO);

	/**
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteBudgetAnalysis(@NotNull BCcDataId aBudgetAnalysisId, @NotNull Long aChangeTimestamp);

	/* Promote actions */

	/**
	 * Starts budget analysis transaction
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @return result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiStartTransactionResultOTO startBudgetAnalysisTransaction(BCcDataId aBudgetAnalysisId);

	/**
	 * Gets budget analysis promote action item list
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aTransactionId the transaction ID
	 * @param aCarBrand car brand
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSelectionType selection type
	 * @return promote actions
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiBudgetAnalysisPromoteActionItemOTO> modifyBudgetAnalysisPromoteActionList(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnCarBrand aCarBrand,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType);

	/**
	 * Modifies promote action selection flag
	 *
	 * @param aBudgetAnalysisId the budget analysis ID
	 * @param aTransactionId the transaction ID
	 * @param aPromoteActionId the promote action ID
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSelectionType selection type
	 * @param aIsSelected is selected flag
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBudgetAnalysisPromoteActionModificationResultOTO modifyBudgetAnalysisPromoteActionSelection(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aPromoteActionId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			boolean aIsSelected);

	/**
	 * Modifies promote action version
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aTransactionId the transaction ID
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aPromoteActionVersionId the promote action version ID
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBudgetAnalysisPromoteActionModificationResultOTO modifyBudgetAnalysisPromoteActionVersion(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aTransactionId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull BCcDataId aPromoteActionVersionId);

	/**
	 * Rollbacks budget analysis transaction
	 *
	 * @param aBudgetAnalysisId the budget analysis ID
	 * @param aTransactionId the transaction ID
	 */
	void rollbackBudgetAnalysisTransaction(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aTransactionId);

	/* Available promote actions */

	/**
	 * Get list of currently filtered promote actions and total count of available promote actions.
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aBudgetAnalysisTransactionId budget analysis transaction id
	 * @param aTransactionId the transaction ID
	 * @param aCarBrand car brand
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO getBudgetAnalysisAvailablePromoteActionBrowseView(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aBudgetAnalysisTransactionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnCarBrand aCarBrand,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aBudgetAnalysisId the budget analysis id
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyBudgetAnalysisAvailablePromoteActionGridConfiguration(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCnBudgetAnalysisPromoteActionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aBudgetAnalysisTransactionId budget analysis transaction id
	 * @param aTransactionId the transaction ID
	 * @param aCarBrand car brand
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBudgetAnalysisAvailablePromoteActionBrowseExportAsyncProcess(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aBudgetAnalysisTransactionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnCarBrand aCarBrand,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aBudgetAnalysisTransactionId budget analysis transaction id
	 * @param aTransactionId the transaction ID
	 * @param aCarBrand car brand
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getBudgetAnalysisAvailablePromoteActionBrowseExport(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aBudgetAnalysisTransactionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnCarBrand aCarBrand,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Starts transaction
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aBudgetAnalysisTransactionId transaction ID
	 * @param aCarBrand car brand
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return transaction ID
	 */
	@NotNull
	BCcDataId startBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aBudgetAnalysisTransactionId,
			@NotNull BCnCarBrand aCarBrand,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil);

	/**
	 * Selects promote action
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aBudgetAnalysisTransactionId budget analysis transaction id
	 * @param aTransactionId the transaction ID
	 * @param aPromoteActionId promote action ID
	 */
	void selectBudgetAnalysisAvailablePromoteAction(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aBudgetAnalysisTransactionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aPromoteActionId);

	/**
	 * Deselect promote action
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aBudgetAnalysisTransactionId budget analysis transaction id
	 * @param aTransactionId the transaction ID
	 * @param aPromoteActionId promote action ID
	 */
	void deselectBudgetAnalysisAvailablePromoteAction(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aBudgetAnalysisTransactionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aPromoteActionId);

	/**
	 * Commits transaction
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aBudgetAnalysisTransactionId the budget analysis transaction ID
	 * @param aTransactionId the transaction ID
	 * @param aSelectionType selection type
	 */
	void commitBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aBudgetAnalysisTransactionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType);

	/**
	 * Closes transaction
	 *
	 * @param aBudgetAnalysisId budget analysis ID
	 * @param aBudgetAnalysisTransactionId the budget analysis transaction ID
	 * @param aTransactionId the transaction ID
	 */
	void rollbackBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCcDataId aBudgetAnalysisTransactionId,
			@NotNull BCcDataId aTransactionId);

	/* Calculations */

	/**
	 * Gets budget analysis data OTO
	 *
	 * @param aBudgetAnalysisId the budget analysis ID
	 * @param aBudgetAnalysisType budget analysis type
	 * @param aBudgetAnalysisITO parameters
	 * @return budget analysis data OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBudgetAnalysisDataOTO calculateBudgetAnalysisData(
			BCcDataId aBudgetAnalysisId,
			@NotNull BCnBudgetAnalysisType aBudgetAnalysisType,
			@NotNull @Valid @ValidTO BCiBudgetAnalysisITO aBudgetAnalysisITO);


	/* Available data */

	/**
	 * Gets budget analysis type list
	 *
	 * @return kpi type list
	 */
	@NotNull
	List<BCnBudgetAnalysisType> getAvailableBudgetAnalysisTypeList();

	/**
	 * Gets available planning year list
	 *
	 * @return available planning year list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePlanningYearList();

	/**
	 * @param aBudgetAnalysisType budget analysis type
	 * @param aPromoteActionTypeBudgetGroupIdList promote action budget group list
	 * @return available budget analysis compared data type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiBudgetAnalysisMonetaryBasisTypeOTO> getAvailableBudgetAnalysisMonetaryBasisTypeList(
			@NotNull BCnBudgetAnalysisType aBudgetAnalysisType,
			List<BCcDataId> aPromoteActionTypeBudgetGroupIdList);

	/**
	 * Gets available baseline budget list
	 *
	 * @param aPlanningYearId the planning year ID
	 * @param aCarBrand the car brand
	 * @return available baseline budget list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableBaselineBudgetList(
			@NotNull BCcDataId aPlanningYearId,
			@NotNull BCnCarBrand aCarBrand);

	/**
	 * Gets available volume basis version list
	 *
	 * @param aPlanningYearId the identifier of the planning year
	 * @return available volume basis version list
	 */
	@ValidTO
	@NotNull @Valid
	List<BCiBudgetAnalysisVolumeBasisVersionOTO> getAvailableVolumeBasisVersionList(@NotNull BCcDataId aPlanningYearId);

	/**
	 * Gets available data source type list
	 *
	 * @param aVolumeBasisVersionId the volume basis version ID
	 * @return available data source type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnDataSourceType> getAvailableDataSourceTypeList(@NotNull BCcDataId aVolumeBasisVersionId);

	/**
	 * Gets available car brand list
	 *
	 * @return available car brand list
	 */
	@NotNull
	List<BCnCarBrand> getAvailableCarBrandList();

	/**
	 * Gets available car model list
	 *
	 * @param aBudgetAnalysisId budget analysis id
	 * @param aTransactionId transaction id
	 * @param aSelectionType selection type
	 * @param aSourceVolumeBasisVersionId source volume basis version id
	 * @param aSourceDataSourceType source data source type
	 * @param aTargetVolumeBasisVersionId target volume basis version id
	 * @param aTargetDataSourceType target data source type
	 * @param aPlanningYearId the identifier of the volume basis version
	 * @param aCarBrand car brand
	 * @return available car model list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			BCcDataId aSourceVolumeBasisVersionId,
			BCnDataSourceType aSourceDataSourceType,
			BCcDataId aTargetVolumeBasisVersionId,
			BCnDataSourceType aTargetDataSourceType,
			BCcDataId aPlanningYearId,
			BCnCarBrand aCarBrand);

	/**
	 * Gets available car model list
	 *
	 * @param aBudgetAnalysisId budget analysis id
	 * @param aTransactionId transaction id
	 * @param aSelectionType selection type
	 * @param aSourceVolumeBasisVersionId source volume basis version id
	 * @param aSourceDataSourceType source data source type
	 * @param aTargetVolumeBasisVersionId target volume basis version id
	 * @param aTargetDataSourceType target data source type
	 * @param aPlanningYearId the identifier of the volume basis version
	 * @param aCarBrand car brand
	 * @return available car model list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCarModelSelectableTreeItemOTO> getAvailableCarModelList2(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			BCcDataId aSourceVolumeBasisVersionId,
			BCnDataSourceType aSourceDataSourceType,
			BCcDataId aTargetVolumeBasisVersionId,
			BCnDataSourceType aTargetDataSourceType,
			BCcDataId aPlanningYearId,
			BCnCarBrand aCarBrand);

	/**
	 * Gets available customer category list
	 *
	 * @param aBudgetAnalysisId budget analysis id
	 * @param aTransactionId transaction id
	 * @param aSelectionType selection type
	 * @param aSourceVolumeBasisVersionId source volume basis version id
	 * @param aSourceDataSourceType source data source type
	 * @param aTargetVolumeBasisVersionId target volume basis version id
	 * @param aTargetDataSourceType target data source type
	 * @return available customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerCategorySelectableTreeItemOTO> getAvailableCustomerCategoryList(
			BCcDataId aBudgetAnalysisId,
			BCcDataId aTransactionId,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			BCcDataId aSourceVolumeBasisVersionId,
			BCnDataSourceType aSourceDataSourceType,
			BCcDataId aTargetVolumeBasisVersionId,
			BCnDataSourceType aTargetDataSourceType);

	/**
	 * Gets promote action version list
	 *
	 * @param aPromoteActionId the promote action id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return version list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoteActionVersionList(
			@NotNull BCcDataId aPromoteActionId,
			@NotNull Date aValidSince,
			@NotNull Date aValidUntil);

	/**
	 * Gets budget analysis data type list
	 *
	 * @return available budget analysis data type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiBudgetAnalysisGroupingTypeOTO> getAvailableBudgetAnalysisGroupingTypeList();

	/**
	 * Gets budget analysis kpi type list
	 *
	 * @param aBudgetAnalysisType budget analysis type
	 * @return kpi type list
	 */
	@NotNull
	List<BCnBudgetAnalysisKpiType> getAvailableBudgetAnalysisKpiTypeList(BCnBudgetAnalysisType aBudgetAnalysisType);
}
