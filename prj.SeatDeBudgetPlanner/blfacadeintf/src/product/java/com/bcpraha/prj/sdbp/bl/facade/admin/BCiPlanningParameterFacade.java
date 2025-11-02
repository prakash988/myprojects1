package com.bcpraha.prj.sdbp.bl.facade.admin;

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
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCorrectionPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnStockPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTransportPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNadinActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterManagementOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterOperationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParametersStatisticsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiPlanningParameterFacade}
 * </p>
 * <p>
 * Description: TransportPlanning parameter facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:39
 */
@Validated
public interface BCiPlanningParameterFacade {

	/**
	 * Gets permission levels for transport planning parameter's views
	 *
	 * @return permission levels for transport planning parameter's views
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterManagementOTO getPlanningParameterManagement();


	/* Transport planning parameter management */

	/**
	 * Gets browse view for the transport planning parameters
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the transport planning parameters
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTransportPlanningParameterBrowseViewOTO getTransportPlanningParameterBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify transport planning parameter grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyTransportPlanningParameterGridConfiguration(
			@NotNull BCnTransportPlanningParameterGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getTransportPlanningParameterBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getTransportPlanningParameterBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail
	 *
	 * @param aTransportPlanningParameterId Identifier of the transport planning parameter
	 * @return the transport planning parameter detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiTransportPlanningParameterDetailOTO getTransportPlanningParameterDetail(@NotNull BCcDataId aTransportPlanningParameterId);

	/**
	 * Gets detail
	 *
	 * @param aSourceTransportPlanningParameterId source transport planning parameter ID
	 * @return the transport planning parameter detail
	 */
	@NotNull
	@ValidTO
	BCiTransportPlanningParameterDetailOTO getTransportPlanningParameterDetailForNew(BCcDataId aSourceTransportPlanningParameterId);

	/**
	 * Gets transport planning parameter history
	 *
	 * @param aTransportPlanningParameterId transport planning parameter ID
	 * @return resolved history list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiTransportPlanningParameterHistoryItemOTO> getTransportPlanningParameterHistoryList(@NotNull BCcDataId aTransportPlanningParameterId);

	/**
	 * Creates new transport planning parameter
	 *
	 * @param aNewTransportPlanningParameterITO Source data
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO createTransportPlanningParameter(@NotNull @Valid @ValidTO BCiNewTransportPlanningParameterITO aNewTransportPlanningParameterITO);

	/**
	 * Modifies the transport planning parameter
	 *
	 * @param aChangedTransportPlanningParameterITO Changed transport planning parameter data
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO modifyTransportPlanningParameter(@NotNull @Valid @ValidTO BCiChangedTransportPlanningParameterITO aChangedTransportPlanningParameterITO);

	/**
	 * Deletes the transport planning parameter
	 *
	 * @param aTransportPlanningParameterId identifier of the transport planning parameter
	 * @param aChangeTimestamp change timestamp
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO deleteTransportPlanningParameter(
			@NotNull BCcDataId aTransportPlanningParameterId,
			@NotNull Long aChangeTimestamp);

	/* Stock planning parameter management */

	/**
	 * Gets browse view for the stock planning parameters
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the stock planning parameters
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiStockPlanningParameterBrowseViewOTO getStockPlanningParameterBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify stock planning parameter grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyStockPlanningParameterGridConfiguration(
			@NotNull BCnStockPlanningParameterGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getStockPlanningParameterBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getStockPlanningParameterBrowseExport(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail
	 *
	 * @param aStockPlanningParameterId Identifier of the stock planning parameter
	 * @return the stock planning parameter detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiStockPlanningParameterDetailOTO getStockPlanningParameterDetail(@NotNull BCcDataId aStockPlanningParameterId);

	/**
	 * Gets detail
	 *
	 * @param aSourceStockPlanningParameterId source stock planning parameter ID
	 * @return the stock planning parameter detail
	 */
	@NotNull
	@ValidTO
	BCiStockPlanningParameterDetailOTO getStockPlanningParameterDetailForNew(BCcDataId aSourceStockPlanningParameterId);

	/**
	 * Gets stock planning parameter history
	 *
	 * @param aStockPlanningParameterId stock planning parameter ID
	 * @return resolved history list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiStockPlanningParameterHistoryItemOTO> getStockPlanningParameterHistoryList(@NotNull BCcDataId aStockPlanningParameterId);

	/**
	 * Creates new stock planning parameter
	 *
	 * @param aNewStockPlanningParameterITO Source data
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO createStockPlanningParameter(@NotNull @Valid @ValidTO BCiNewStockPlanningParameterITO aNewStockPlanningParameterITO);

	/**
	 * Modifies the stock planning parameter
	 *
	 * @param aChangedStockPlanningParameterITO Changed stock planning parameter data
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO modifyStockPlanningParameter(@NotNull @Valid @ValidTO BCiChangedStockPlanningParameterITO aChangedStockPlanningParameterITO);

	/**
	 * Deletes the stock planning parameter
	 *
	 * @param aStockPlanningParameterId identifier of the stock planning parameter
	 * @param aChangeTimestamp change timestamp
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO deleteStockPlanningParameter(
			@NotNull BCcDataId aStockPlanningParameterId,
			@NotNull Long aChangeTimestamp);

	/* Correction planning parameter management */

	/**
	 * Gets browse view for the correction planning parameters
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the correction planning parameters
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCorrectionPlanningParameterBrowseViewOTO getCorrectionPlanningParameterBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify correction planning parameter grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCorrectionPlanningParameterGridConfiguration(
			@NotNull BCnCorrectionPlanningParameterGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCorrectionPlanningParameterBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCorrectionPlanningParameterBrowseExport(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail
	 *
	 * @param aCorrectionPlanningParameterId Identifier of the correction planning parameter
	 * @return the correction planning parameter detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCorrectionPlanningParameterDetailOTO getCorrectionPlanningParameterDetail(@NotNull BCcDataId aCorrectionPlanningParameterId);

	/**
	 * Gets detail
	 *
	 * @param aSourceCorrectionPlanningParameterId source correction planning parameter ID
	 * @return the correction planning parameter detail
	 */
	@NotNull
	@ValidTO
	BCiCorrectionPlanningParameterDetailOTO getCorrectionPlanningParameterDetailForNew(BCcDataId aSourceCorrectionPlanningParameterId);

	/**
	 * Gets correction planning parameter history
	 *
	 * @param aCorrectionPlanningParameterId correction planning parameter ID
	 * @return resolved history list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCorrectionPlanningParameterHistoryItemOTO> getCorrectionPlanningParameterHistoryList(@NotNull BCcDataId aCorrectionPlanningParameterId);

	/**
	 * Creates new correction planning parameter
	 *
	 * @param aNewCorrectionPlanningParameterITO Source data
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO createCorrectionPlanningParameter(@NotNull @Valid @ValidTO BCiNewCorrectionPlanningParameterITO aNewCorrectionPlanningParameterITO);

	/**
	 * Modifies the correction planning parameter
	 *
	 * @param aChangedCorrectionPlanningParameterITO Changed correction planning parameter data
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO modifyCorrectionPlanningParameter(@NotNull @Valid @ValidTO BCiChangedCorrectionPlanningParameterITO aChangedCorrectionPlanningParameterITO);

	/**
	 * Deletes the correction planning parameter
	 *
	 * @param aCorrectionPlanningParameterId identifier of the correction planning parameter
	 * @param aChangeTimestamp change timestamp
	 * @return operation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParameterOperationResultOTO deleteCorrectionPlanningParameter(
			@NotNull BCcDataId aCorrectionPlanningParameterId,
			@NotNull Long aChangeTimestamp);


	/* Common methods */

	/**
	 * Creates the asynchronous update task
	 *
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return the asynchronous process ID
	 */
	@NotNull
	String getUpdatePlanningParameterDependentDataAsyncProcess(
			@NotNull BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId);

	/**
	 * Gets affected
	 *
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return affected car count
	 */
	@NotNull
	Long getAffectedCarCount(
			@NotNull BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			@NotNull BCcDataId aPlanningParameterId);

	/**
	 * @return Planning parameters statistics
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiPlanningParametersStatisticsOTO getPlanningParametersStatistics();


	/* Support method for details */

	/**
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return available car model list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId);

	/**
	 * Gets available customer category list
	 *
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return available customer category list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiCustomerCategorySelectableTreeItemOTO> getAvailableCustomerCategoryList(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId);

	/**
	 * @return available transship point list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableTransshipPointList();

	/**
	 * @param aCorrectionPlanningParameterId identifier of the correction planning parameter
	 * @return car model list
	 */
	@ValidTO
	@NotNull @Valid
	List<BCiNadinActionKeyValueOTO> getAvailableNadinActionList(BCcDataId aCorrectionPlanningParameterId);

	/**
	 * @param aCorrectionPlanningParameterId identifier of the correction planning parameter
	 * @return the available PR code list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<String> getAvailablePrCodeList(BCcDataId aCorrectionPlanningParameterId);

	/* Support methods for grids */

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

	/**
	 * Available car model name list for filter
	 *
	 * @return car model name list
	 */
	List<String> getAvailableFilterTransshipPointNameList();

}
