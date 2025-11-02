package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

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
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionAvailableTocTextBlockGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionVersionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiCopiedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiExternalActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionApprovalStateModificationDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiChangedPromoteActionTocDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionAvailableTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocTextBlockItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionFacade}
 * </p>
 * <p>
 * Description: Promote action facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2019 14:05
 */
@Validated
public interface BCiPromoteActionFacade {

	/* Promote action browse */

	/**
	 * Get list of currently filtered promote actions and total count of available promote actions.
	 *
	 * @param aTransactionId the transaction id
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionBrowseViewOTO getPromoteActionBrowseView(
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aViewType view type
	 * @param aPublishedSince published since
	 * @param aPublishedUntil published until
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPromoteActionGridConfiguration(
			@NotNull BCnPromoteActionGridViewType aViewType,
			Date aPublishedSince,
			Date aPublishedUntil,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aTransactionId the transaction id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getPromoteActionBrowseExportAsyncProcess(
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aTransactionId the transaction id
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getPromoteActionBrowseExport(
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets the overview for the published promote actions
	 *
	 * @param aFilterITO the filter
	 * @return the published promote action overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPublishedPromoteActionOverviewOTO getPublishedPromoteActionOverview(@Valid @ValidTO BCiPublishedPromoteActionFilterITO aFilterITO);

	/* Promote action version browse */

	/**
	 * Get list of currently filtered promote actions and total count of available promote actions.
	 *
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionVersionBrowseViewOTO getPromoteActionVersionBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPromoteActionVersionGridConfiguration(
			@NotNull BCnPromoteActionVersionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getPromoteActionVersionBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getPromoteActionVersionBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @return promote action version overview
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionVersionOverviewOTO getPromoteActionVersionOverview();

	/* Promote action detail */

	/**
	 * Gets promote action detail
	 *
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return promote action detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionDetailOTO getPromoteActionDetail(@NotNull BCcDataId aPromoteActionId, BCcDataId aPromoteActionVersionId);

	/**
	 * Gets promote action detail for new action
	 *
	 * @param aSourcePromoteActionVersionId the identifier of the source promote action version
	 * @return promote action detail
	 */
	@NotNull
	@ValidTO
	BCiPromoteActionDetailOTO getPromoteActionDetailForNewPromoteAction(BCcDataId aSourcePromoteActionVersionId);

	/* Promote action data (action base data + version base data) */

	/**
	 * Gets the data of the "promote action"
	 *
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return the data of the "promote action"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionDataOTO getPromoteActionData(@NotNull BCcDataId aPromoteActionVersionId);

	/**
	 * Gets the default data for new promote action
	 *
	 * @param aSourcePromoteActionVersionId the identifier of the source promote action version
	 * @return the default data for new promote action
	 */
	@NotNull
	@ValidTO
	BCiPromoteActionDataOTO getPromoteActionDataForNewPromoteAction(BCcDataId aSourcePromoteActionVersionId);

	/**
	 * Gets changed promote action data
	 *
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @param aPromoteActionTypeId the identifier of the promote action type
	 * @return changed promote action data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiChangedPromoteActionDataOTO getChangedPromoteActionData(
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			@NotNull BCcDataId aPromoteActionTypeId);

	/**
	 * Creates new "promote action"
	 *
	 * @param aNewPromoteActionDataITO New "promote action" data
	 * @return Identifier of the new "promote action"
	 */
	@NotNull
	BCcDataId createPromoteAction(@NotNull @Valid @ValidTO BCiNewPromoteActionDataITO aNewPromoteActionDataITO);

	/**
	 * Deletes existing "promote action"
	 *
	 * @param aPromoteActionId Identifier of the "promote action"
	 * @param aChangeTimestamp the change timestamp
	 */
	void deletePromoteAction(@NotNull BCcDataId aPromoteActionId, @NotNull Long aChangeTimestamp);

	/* Promote action "version" */

	/**
	 * Gets default data for new promote action
	 *
	 * @param aPromoteActionId Identifier of the "promote action"
	 * @param aSourcePromoteActionVersionId the identifier of the "source" promote action version
	 * @return default data for new promote action version
	 */
	@NotNull
	@ValidTO
	BCiNewPromoteActionVersionBaseDataOTO getNewPromoteActionVersionBaseDataForNewVersion(
			@NotNull BCcDataId aPromoteActionId,
			BCcDataId aSourcePromoteActionVersionId);

	/**
	 * Creates promote action version for already existing promote action
	 *
	 * @param aNewPromoteActionVersionDataITO the new promote action version data + changed data for the already existing promote action
	 * @return identifier of the new promote action version
	 */
	@NotNull
	BCcDataId createPromoteActionVersion(@NotNull @Valid @ValidTO BCiNewPromoteActionVersionDataITO aNewPromoteActionVersionDataITO);

	/**
	 * Creates promote action version for already existing promote action
	 *
	 * @param aNewPromoteActionVersionDataITO the new promote action version data + changed data for the already existing promote action
	 * @return identifier of the new promote action version
	 */
	@NotNull
	BCcDataId copyPromoteActionVersion(@NotNull @Valid @ValidTO BCiCopiedPromoteActionVersionDataITO aNewPromoteActionVersionDataITO);

	/**
	 * Modifies existing "promote action version"
	 *
	 * @param aChangedPromoteActionVersionDataITO Changed promote action version data
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionVersionModificationResultOTO modifyPromoteActionVersion(@NotNull @Valid @ValidTO BCiChangedPromoteActionVersionDataITO aChangedPromoteActionVersionDataITO);

	/* Promote action plan */

	/**
	 * Gets the promote action plan data
	 *
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return the promote action version data data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionPlanDataOTO getPromoteActionPlanData(@NotNull BCcDataId aPromoteActionVersionId);

	/**
	 * Modifies existing "promote action plan"
	 *
	 * @param aPromoteActionPlanDataITO changed promote action plan data
	 * @return modification result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionPlanModificationResultOTO modifyPromoteActionPlanData(@NotNull @Valid @ValidTO BCiPromoteActionPlanDataITO aPromoteActionPlanDataITO);

	/**
	 * Gets available promote action version states
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aBudgetSectionState budget section state
	 * @param aTocSectionState toc section state
	 * @return available promote action version states
	 */
	@NotNull
	@Valid
	List<BCnPromoteActionVersionState> getAvailablePromoteActionVersionStateList(
			@NotNull BCcDataId aPromoteActionVersionId,
			BCnPromoteActionSectionState aBudgetSectionState,
			BCnPromoteActionSectionState aTocSectionState);

	/**
	 * Modifies promote action approval state
	 *
	 * @param aPromoteActionApprovalStateModificationDataITO promote action approval state modification data ito
	 */
	void modifyPromoteActionApprovalState(@NotNull @Valid @ValidTO BCiPromoteActionApprovalStateModificationDataITO aPromoteActionApprovalStateModificationDataITO);

	/**
	 * Get identifier to the generated promote action budget plan template.
	 *
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return report document ID
	 */
	@NotNull
	BCcDataId getPromoteActionBudgetPlanTemplate(@NotNull BCcDataId aPromoteActionVersionId);

	/**
	 * Get identifier of a generation process.
	 *
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return process ID
	 */
	@NotNull
	String getPromoteActionBudgetPlanTemplateAsyncProcess(@NotNull BCcDataId aPromoteActionVersionId);

	/**
	 * @param aPromoteActionVersionId promote action version id
	 * @param aDocumentType document type
	 * @return document id
	 */
	@NotNull
	BCcDataId getPromoteActionTocDocument(
			@NotNull BCcDataId aPromoteActionVersionId,
			@NotNull BCnPromoteActionSectionDocumentType aDocumentType);

	/**
	 * @param aPromoteActionVersionId promote action version id
	 * @param aDocumentType document type
	 * @return process ID
	 */
	@NotNull
	String getPromoteActionTocDocumentAsyncProcess(
			@NotNull BCcDataId aPromoteActionVersionId,
			@NotNull BCnPromoteActionSectionDocumentType aDocumentType);

	/**
	 * Updates promote action budget plans
	 */
	void updatePromoteActionBudgetPlans();

	/**
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @return promote action TOC data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionTocDataOTO getPromoteActionTocData(@NotNull BCcDataId aPromoteActionVersionId);

	/**
	 * @param aPromoteActionTocDataITO promote action toc data
	 */
	void modifyPromoteActionTocData(@NotNull @Valid @ValidTO BCiChangedPromoteActionTocDataITO aPromoteActionTocDataITO);

	/**
	 * Gets promote action available toc text block browse view
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTransactionId transaction id
	 * @param aFilter filter
	 * @return promote action available toc text block browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPromoteActionAvailableTocTextBlockBrowseViewOTO getPromoteActionAvailableTocTextBlockBrowseView(
			@NotNull BCcDataId aPromoteActionVersionId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aFilter);

	/**
	 * Modify  grid configuration according to given view type.
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aViewType the view type
	 * @param aGridConfiguration grid configuration
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyPromoteActionAvailableTocTextBlockGridConfiguration(
			@NotNull BCcDataId aPromoteActionVersionId,
			@NotNull BCnPromoteActionAvailableTocTextBlockGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTransactionId transaction id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getPromoteActionAvailableTocTextBlockBrowseExportAsyncProcess(
			@NotNull BCcDataId aPromoteActionVersionId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTransactionId transaction id
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getPromoteActionAvailableTocTextBlockBrowseExport(
			@NotNull BCcDataId aPromoteActionVersionId,
			BCcDataId aTransactionId,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Starts promote action toc text block selection transaction
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aExcludedTocTextBlockIdList excluded toc text block ids
	 * @return BCcDataId
	 */
	@NotNull
	BCcDataId startPromoteActionTocTextBlockSelectionTransaction(
			@NotNull BCcDataId aPromoteActionVersionId,
			@NotNull List<BCcDataId> aExcludedTocTextBlockIdList);

	/**
	 * Selects promote action toc text block
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTransactionId transaction id
	 * @param aTocTextBlockId toc text block id
	 */
	void selectPromoteActionTocTextBlock(
			@NotNull BCcDataId aPromoteActionVersionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aTocTextBlockId);

	/**
	 * Deselects promote action toc text block
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTransactionId transaction id
	 * @param aTocTextBlockId toc text block id
	 */
	void deselectPromoteActionTocTextBlock(
			@NotNull BCcDataId aPromoteActionVersionId,
			@NotNull BCcDataId aTransactionId,
			@NotNull BCcDataId aTocTextBlockId);

	/**
	 * Commits promote action toc text block selection transaction
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTransactionId transaction id
	 * @return new toc text block items
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiPromoteActionTocTextBlockItemOTO> getNewPromoteActionTocTextBlockItemList(
			@NotNull BCcDataId aPromoteActionVersionId,
			@NotNull BCcDataId aTransactionId);

	/**
	 * Rollback transaction
	 *
	 * @param aPromoteActionVersionId promote action version id
	 * @param aTransactionId transaction id
	 */
	void rollbackPromoteActionTocTextSelectionTransaction(
			@NotNull BCcDataId aPromoteActionVersionId, @NotNull BCcDataId aTransactionId);

	/**
	 * Gets available volume basis version list
	 *
	 * @param aPlanningYearId the identifier of the planning year
	 * @param aDataSourceType data source type
	 * @return available volume basis version list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAvailableVolumeBasisVersionOTO> getAvailableVolumeBasisVersionList(
			@NotNull BCcDataId aPlanningYearId,
			@NotNull BCnDataSourceType aDataSourceType);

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
	 * Gets available promote action car brand list
	 *
	 * @param aPlanningYearId the planning year
	 * @return promote action car brand list
	 */
	@NotNull
	List<BCnPromoteActionCarBrand> getAvailablePromoteActionCarBrandList(@NotNull BCcDataId aPlanningYearId);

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
			@NotNull BCnPromoteActionCarBrand aCarBrand);

	/**
	 * Gets available data source type list
	 *
	 * @return available data source type list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCnDataSourceType> getAvailableDataSourceTypeList();

	/**
	 * Gets available car model list
	 *
	 * @param aVolumeBasisVersionId the identifier of the volume basis version
	 * @param aDataSourceType the data source type
	 * @param aPromoteActionCarBrand promote action car brand
	 * @return available car model list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAvailableCarModelItemOTO> getAvailableCarModelList(
			@NotNull BCcDataId aVolumeBasisVersionId,
			@NotNull BCnDataSourceType aDataSourceType,
			@NotNull BCnPromoteActionCarBrand aPromoteActionCarBrand);

	/**
	 * Gets available customer category list
	 *
	 * @param aVolumeBasisVersionId the identifier of the volume basic version
	 * @param aDataSourceType the data source type
	 * @return available customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiAvailableCustomerCategoryItemOTO> getAvailableCustomerCategoryList(
			@NotNull BCcDataId aVolumeBasisVersionId,
			@NotNull BCnDataSourceType aDataSourceType);

	/**
	 * Gets available external action list
	 *
	 * @param aPlanningYearId the identifier of the planning year
	 * @param aDataSourceType data source
	 * @return available external action list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiExternalActionKeyValueOTO> getAvailableExternalActionList(
			@NotNull BCcDataId aPlanningYearId,
			@NotNull BCnDataSourceType aDataSourceType);

	/* Support methods for grids */

	/**
	 * Gets available planning year list
	 *
	 * @return available planning year list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<Integer> getAvailableFilterPlanningYearList();

	/**
	 * Available promote action type group names for browse filters
	 *
	 * @return sales area name list
	 */
	@NotNull
	List<String> getAvailableFilterPromoteActionTypeGroupNameList();

	/**
	 * Available promote action type group names for browse filters
	 *
	 * @return sales area name list
	 */
	@NotNull
	List<String> getAvailableFilterPromoteActionTypeNameList();

	/**
	 * Available customer category code list for filter
	 *
	 * @return customer category code list
	 */
	List<String> getAvailableFilterCustomerCategoryCodeList();

	/**
	 * Available car model name list for filter
	 *
	 * @return car model name list
	 */
	List<String> getAvailableFilterCarModelCodeList();
}
