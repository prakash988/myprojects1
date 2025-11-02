package com.bcpraha.prj.sdbp.bl.facade.car;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarSelectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiBulkModifyCarDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBasicDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarOrderDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarSelectionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiChangedCarDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiChangedCarPlanningDataITO;

/**
 * <p>
 * Title: {@link BCiCarFacade}
 * </p>
 * <p>
 * Description: Car Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 9:40
 */
@Validated
public interface BCiCarFacade {

	/**
	 * Gets browse view for cars
	 *
	 * @param aTransactionId the transaction id
	 * @param aCarFilterITO car filter
	 * @param aDataFilter Data filter
	 * @return browse view for cars
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBrowseViewOTO getCarBrowseView(
			BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify car grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCarGridConfiguration(
			@NotNull BCnCarGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aTransactionId the transaction id
	 * @param aCarFilterITO car filter
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCarBrowseExportAsyncProcess(
			BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aTransactionId the transaction id
	 * @param aCarFilterITO car filter
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getCarBrowseExport(
			BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/* Car selection */

	/**
	 * Starts the car selection transaction
	 *
	 * @param aCarFilterITO car filter
	 * @return the identifier of the created transaction
	 */
	BCcDataId startCarSelectionTransaction(@Valid @ValidTO BCiCarFilterITO aCarFilterITO);

	/**
	 * Closes the car selection transaction
	 *
	 * @param aTransactionId identifier of the transaction to be closed
	 * @param aCarFilterITO car filter
	 */
	void closeCarSelectionTransaction(@NotNull BCcDataId aTransactionId, @Valid @ValidTO BCiCarFilterITO aCarFilterITO);

	/**
	 * Selects the car
	 *
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarFilterITO car filter
	 * @param aCarId the identifier of the car
	 */
	void selectCar(@NotNull BCcDataId aTransactionId, @Valid @ValidTO BCiCarFilterITO aCarFilterITO, @NotNull BCcDataId aCarId);

	/**
	 * Deselects the car
	 *
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarFilterITO car filter
	 * @param aCarId the identifier of the car
	 */
	void deselectCar(@NotNull BCcDataId aTransactionId, @Valid @ValidTO BCiCarFilterITO aCarFilterITO, @NotNull BCcDataId aCarId);

	/**
	 * Selects the cars
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aDataFilter aFilter data filter
	 * @param aCarFilterITO car filter
	 * @return process identifier.
	 */
	String getSelectAllCarsAsyncProcess(
			@NotNull BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Selects the cars
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aCarFilterITO car filter
	 * @param aDataFilter aFilter data filter
	 */
	void selectAllCars(
			@NotNull BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Selects the cars with help of the VIN codes (the VIN codes are part of the excel file which has to be uploaded)
	 *
	 * @param aTransactionId The transaction id
	 * @param aCarFilterITO car filter
	 * @param aDocumentId The identifier of the document (excel file)
	 * @param aCarSelectionDocumentType car selection document type
	 * @return process ID
	 */
	@NotNull
	String getSelectCarsAsyncProcess(
			@NotNull BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull BCcDataId aDocumentId,
			@NotNull BCnCarSelectionDocumentType aCarSelectionDocumentType);

	/**
	 * Selects the cars with help of the VIN codes (the VIN codes are part of the excel file which has to be uploaded)
	 *
	 * @param aTransactionId The transaction id
	 * @param aCarFilterITO car filter
	 * @param aDocumentId The identifier of the document (excel file)
	 * @param aCarSelectionDocumentType car selection document type
	 * @return selection result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarSelectionResultOTO selectCars(
			@NotNull BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull BCcDataId aDocumentId,
			@NotNull BCnCarSelectionDocumentType aCarSelectionDocumentType);

	/**
	 * Selects cars affected by planning parameter
	 *
	 * @param aTransactionId The transaction id
	 * @param aCarFilterITO car filter
	 * @param aPlanningParameterDefinitionType parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return process ID
	 */
	@NotNull
	String getSelectCarsAsyncProcess(
			@NotNull BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			@NotNull BCcDataId aPlanningParameterId);

	/**
	 * Selects cars affected by planning parameter
	 *
	 * @param aTransactionId The transaction id
	 * @param aCarFilterITO car filter
	 * @param aPlanningParameterDefinitionType parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 */
	void selectCars(
			@NotNull BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			@NotNull BCcDataId aPlanningParameterId);

	/**
	 * Deselects the cars
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aCarFilterITO car filter
	 * @return process identifier.
	 */
	String getDeleteCarSelectionAsyncProcess(@NotNull BCcDataId aTransactionId, @Valid @ValidTO BCiCarFilterITO aCarFilterITO);

	/**
	 * Deselects the cars
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aCarFilterITO car filter
	 */
	void deleteCarSelection(@NotNull BCcDataId aTransactionId, @Valid @ValidTO BCiCarFilterITO aCarFilterITO);

	/**
	 * Gets the car data for bulk modification
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aCarFilterITO car filter
	 * @return the car data for bulk modification
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBulkModifyCarDataOTO getBulkModifyCarData(@NotNull BCcDataId aTransactionId, @Valid @ValidTO BCiCarFilterITO aCarFilterITO);

	/**
	 * Bulk modifies car data asynchronously and returns the process identifier.
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aCarFilterITO car filter
	 * @param aChangedCarDataITO The data for modification
	 * @return asynchronous process identifier
	 */
	@NotNull
	String getBulkModifyCarDataAsyncProcess(
			@NotNull BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull @Valid @ValidTO BCiChangedCarDataITO aChangedCarDataITO);

	/**
	 * Modifies car data in bulk.
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aCarFilterITO car filter
	 * @param aChangedCarDataITO The data for modification
	 */
	void bulkModifyCarData(
			@NotNull BCcDataId aTransactionId,
			@Valid @ValidTO BCiCarFilterITO aCarFilterITO,
			@NotNull @Valid @ValidTO BCiChangedCarDataITO aChangedCarDataITO);

	/* Car detail */

	/**
	 * Gets detail
	 *
	 * @param aCarId Identifier of the car
	 * @return the car detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarDetailOTO getCarDetail(@NotNull BCcDataId aCarId);

	/**
	 * Gets the car basic data
	 *
	 * @param aCarId The identifier of the car
	 * @return the car basic data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarBasicDataOTO getCarBasicData(@NotNull BCcDataId aCarId);

	/**
	 * Gets the car order data
	 *
	 * @param aCarId The identifier of the car
	 * @return the car order data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarOrderDataOTO getCarOrderData(@NotNull BCcDataId aCarId);

	/**
	 * Gets the car order data
	 *
	 * @param aCarId The identifier of the car
	 * @return the car order data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCarPlanningDataOTO getCarPlanningData(@NotNull BCcDataId aCarId);

	/**
	 * Modify car planning data.
	 *
	 * @param aChangedCarPlanningDataITO data to be modified
	 */
	void modifyCarPlanningData(@NotNull @Valid @ValidTO BCiChangedCarPlanningDataITO aChangedCarPlanningDataITO);

	/**
	 * Available car model name list for filter
	 *
	 * @return car model name list
	 */
	@NotNull
	List<String> getAvailableFilterTransshipPointNameList();

	/**
	 * Available customer category code list for filter
	 *
	 * @return customer category code list
	 */
	@NotNull
	List<String> getAvailableFilterCustomerCategoryCodeList();

	/**
	 * Gets available car brand list for filter
	 *
	 * @return available car brand list for filter
	 */
	@NotNull
	List<BCnCarBrand> getAvailableFilterCarBrandList();

	/**
	 * Available car model name list for filter
	 *
	 * @return car model name list
	 */
	@NotNull
	List<String> getAvailableFilterCarModelCodeList();

}
