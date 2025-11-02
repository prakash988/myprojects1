package com.bcpraha.prj.sdbp.pl.controller.car;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarSelectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdbp.bl.facade.car.BCiCarFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdChangedCarPlanningDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiBulkModifyCarDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBasicDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarOrderDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiChangedCarDataITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpDataFilterITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCarJsonController}
 * </p>
 * <p>
 * Description: Car Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marek.svoboda
 * @date 20.09.2021 12:00
 */
@Controller
@RequestMapping("car")
public class BCcCarJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCarFacade carFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Reads car.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCarBrowseViewOTO carBrowseView = this.carFacade.getCarBrowseView(aTransactionId, aCarFilterITO, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, carBrowseView);
	}

	/**
	 * Information for setting the car grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarGridViewType carGridViewType = BCnCarGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(carGridViewType);
		configuration = carFacade.modifyCarGridConfiguration(carGridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read car data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.carFacade.getCarBrowseExportAsyncProcess(aTransactionId, aCarFilterITO, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Available car model name list for filter
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterTransshipPointNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterTransshipPointNameList(ModelMap aModelMap) {

		List<String> d = carFacade.getAvailableFilterTransshipPointNameList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Gets Available Filter Car Model Code list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterCarModelCodeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterCarModelCodeList(ModelMap aModelMap) {

		List<String> availableFilterCarModelCodeList = carFacade.getAvailableFilterCarModelCodeList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterCarModelCodeList);
	}

	/**
	 * Gets Available Filter Customer Category Code list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterCustomerCategoryCodeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterCustomerCategoryCodeList(ModelMap aModelMap) {

		List<String> availableFilterCustomerCategoryCodeList = carFacade.getAvailableFilterCustomerCategoryCodeList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterCustomerCategoryCodeList);
	}

	/**
	 * Gets detail
	 *
	 * @param aModelMap map with output data
	 * @param aCarId Identifier of the car
	 * @return the car detail
	 */
	@RequestMapping(value = "/readCarDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarDetail(
			ModelMap aModelMap,
			@RequestParam(value = "carId", required = true) final BCcDataId aCarId) {
		BCiCarDetailOTO detail = carFacade.getCarDetail(aCarId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail
	 *
	 * @param aModelMap map with output data
	 * @param aCarId Identifier of the car
	 * @return the car detail
	 */
	@RequestMapping(value = "/readCarBasicData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarBasicData(
			ModelMap aModelMap,
			@RequestParam(value = "carId", required = true) final BCcDataId aCarId) {
		BCiCarBasicDataOTO detail = carFacade.getCarBasicData(aCarId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail
	 *
	 * @param aModelMap map with output data
	 * @param aCarId Identifier of the car
	 * @return the car detail
	 */
	@RequestMapping(value = "/readCarOrderData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarOrderData(
			ModelMap aModelMap,
			@RequestParam(value = "carId", required = true) final BCcDataId aCarId) {
		BCiCarOrderDataOTO detail = carFacade.getCarOrderData(aCarId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail
	 *
	 * @param aModelMap map with output data
	 * @param aCarId Identifier of the car
	 * @return the car detail
	 */
	@RequestMapping(value = "/readPlanningData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPlanningData(
			ModelMap aModelMap,
			@RequestParam(value = "carId", required = true) final BCcDataId aCarId) {
		BCiCarPlanningDataOTO detail = carFacade.getCarPlanningData(aCarId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Modify Planned Transship Point Arrival Date by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarPlanningDataITO changed car data ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePlannedTransshipPointArrivalDateValue" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updatePlannedTransshipPointArrivalDateValue(
			ModelMap aModelMap,
			BCcgdChangedCarPlanningDataITO aChangedCarPlanningDataITO,
			BindingResult aBindingResult) {
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualStockArrivalDateValue(null);
//		aChangedCarPlanningDataITO.setPlannedTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedCustomerDeliveryDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setPlannedStockArrivalDateValue(null);

		carFacade.modifyCarPlanningData(aChangedCarPlanningDataITO);
	}

	/**
	 * Modify Corrected Actual Planned Transship Point Arrival Date by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarPlanningDataITO changed car data ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCorrectedActualPlannedTransshipPointArrivalDateValue" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updateCorrectedActualPlannedTransshipPointArrivalDateValue(
			ModelMap aModelMap,
			BCcgdChangedCarPlanningDataITO aChangedCarPlanningDataITO,
			BindingResult aBindingResult) {
//		aChangedCarPlanningDataITO.setCorrectedActualPlannedTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualStockArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedCustomerDeliveryDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setPlannedStockArrivalDateValue(null);

		carFacade.modifyCarPlanningData(aChangedCarPlanningDataITO);
	}

	/**
	 * Modify Corrected Actual Planned Transship Point Departure Date by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarPlanningDataITO changed car data ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCorrectedActualPlannedTransshipPointDepartureDateValue" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updateCorrectedActualPlannedTransshipPointDepartureDate(
			ModelMap aModelMap,
			BCcgdChangedCarPlanningDataITO aChangedCarPlanningDataITO,
			BindingResult aBindingResult) {
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointArrivalDateValue(null);
//		aChangedCarPlanningDataITO.setCorrectedActualPlannedTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualStockArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedCustomerDeliveryDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setPlannedStockArrivalDateValue(null);

		carFacade.modifyCarPlanningData(aChangedCarPlanningDataITO);
	}

	/**
	 * Modify Planned Transship Point Departure Date by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarPlanningDataITO changed car data ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePlannedTransshipPointDepartureDateValue" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updatePlannedTransshipPointDepartureDate(
			ModelMap aModelMap,
			BCcgdChangedCarPlanningDataITO aChangedCarPlanningDataITO,
			BindingResult aBindingResult) {
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualStockArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedCustomerDeliveryDateValue(null);
//		aChangedCarPlanningDataITO.setPlannedTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setPlannedStockArrivalDateValue(null);

		carFacade.modifyCarPlanningData(aChangedCarPlanningDataITO);
	}

	/**
	 * Modify Planned Stock Arrival Date by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarPlanningDataITO changed car data ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePlannedStockArrivalDateValue" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updatePlannedStockArrivalDateValue(
			ModelMap aModelMap,
			BCcgdChangedCarPlanningDataITO aChangedCarPlanningDataITO,
			BindingResult aBindingResult) {
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualStockArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedCustomerDeliveryDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointDepartureDateValue(null);
//		aChangedCarPlanningDataITO.setPlannedStockArrivalDateValue(null);

		carFacade.modifyCarPlanningData(aChangedCarPlanningDataITO);
	}

	/**
	 * Modify Corrected Actual Stock Arrival Date by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarPlanningDataITO changed car data ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCorrectedActualStockArrivalDateValue" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updateCorrectedActualStockArrivalDateValue(
			ModelMap aModelMap,
			BCcgdChangedCarPlanningDataITO aChangedCarPlanningDataITO,
			BindingResult aBindingResult) {
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointDepartureDateValue(null);
//		aChangedCarPlanningDataITO.setCorrectedActualStockArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedCustomerDeliveryDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setPlannedStockArrivalDateValue(null);

		carFacade.modifyCarPlanningData(aChangedCarPlanningDataITO);
	}

	/**
	 * Modify Planned Customer Delivery Date by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarPlanningDataITO changed car data ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePlannedCustomerDeliveryDateValue" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updatePlannedCustomerDeliveryDateValue(
			ModelMap aModelMap,
			BCcgdChangedCarPlanningDataITO aChangedCarPlanningDataITO,
			BindingResult aBindingResult) {
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointArrivalDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setCorrectedActualStockArrivalDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointArrivalDateValue(null);
//		aChangedCarPlanningDataITO.setPlannedCustomerDeliveryDateValue(null);
		aChangedCarPlanningDataITO.setPlannedTransshipPointDepartureDateValue(null);
		aChangedCarPlanningDataITO.setPlannedStockArrivalDateValue(null);

		carFacade.modifyCarPlanningData(aChangedCarPlanningDataITO);
	}

	/**
	 * Starts the car selection transaction
	 *
	 * @param aModelMap map with output data
	 * @return the identifier of the created transaction
	 */
	@RequestMapping(value = "/startCarSelectionTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startCarSelectionTransaction(ModelMap aModelMap, @RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO) {

		BCcDataId transactionId = carFacade.startCarSelectionTransaction(aCarFilterITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, transactionId);
	}

	/**
	 * Starts the car selection transaction
	 *
	 * @param aModelMap map with output data
	 * @return the identifier of the created transaction
	 */
	@RequestMapping(value = "/closeCarSelectionTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void closeCarSelectionTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId", required = true) BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO) {

		carFacade.closeCarSelectionTransaction(aTransactionId, aCarFilterITO);
	}

	/**
	 * Selects the car
	 *
	 * @param aModelMap map with output data
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarId the identifier of the car
	 */
	@RequestMapping(value = "/selectCar" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void selectCar(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId", required = true) BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO,
			@RequestParam(value = "carId", required = true) final BCcDataId aCarId) {

		carFacade.selectCar(aTransactionId, aCarFilterITO, aCarId);
	}

	/**
	 * Deselects the car
	 *
	 * @param aModelMap map with output data
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarId the identifier of the car
	 */
	@RequestMapping(value = "/deselectCar" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deselectCar(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId", required = true) BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO,
			@RequestParam(value = "carId", required = true) final BCcDataId aCarId) {

		carFacade.deselectCar(aTransactionId, aCarFilterITO, aCarId);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aTransactionId The transaction id
	 */
	@RequestMapping(value = "/readSelectAllCarsAsyncProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getSelectCarsAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.carFacade.getSelectAllCarsAsyncProcess(aTransactionId, aCarFilterITO, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aTransactionId The transaction id
	 * @param aCarFilterITO car filter ITO
	 * @param aDocumentId The identifier of the document (excel file)
	 * @param aCarSelectionDocumentType car selection document type
	 */
	@RequestMapping(value = "/readSelectCarsAsyncProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getSelectCarsAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO,
			@RequestParam(value = "documentId") BCcDataId aDocumentId,
			@RequestParam(value = "carSelectionDocumentType") BCnCarSelectionDocumentType aCarSelectionDocumentType) {

		String processId = this.carFacade.getSelectCarsAsyncProcess(aTransactionId, aCarFilterITO, aDocumentId, aCarSelectionDocumentType);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Deselects the cars
	 *
	 * @param aModelMap map with output data
	 * @param aTransactionId the identifier of the transaction
	 */
	@RequestMapping(value = "/readDeleteCarSelectionAsyncProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getDeleteCarSelectionAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO) {

		String processId = this.carFacade.getDeleteCarSelectionAsyncProcess(aTransactionId, aCarFilterITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets Available market list for car
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterCarBrandListCar" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterCarBrandListCar(ModelMap aModelMap) {

		List<com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand> list = carFacade.getAvailableFilterCarBrandList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

//	/**
//	 * Selects cars affected by planning parameter
//	 *
//	 * @param aTransactionId The transaction id
//	 * @param aPlanningParameterDefinitionType parameter definition type
//	 * @param aPlanningParameterId planning parameter id
//	 */
//	@RequestMapping(value = "/selectCarByPlanning" + EXTENSION_TYPE, method = {
//			RequestMethod.GET, RequestMethod.POST
//	})
//	public void selectCarByPlanning(
//			ModelMap aModelMap,
//			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
//			@RequestParam("planningParameterDefinitionType") BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
//			@RequestParam("planningParameterId") BCcDataId aPlanningParameterId) {
//
//		carFacade.selectCars(aTransactionId, aPlanningParameterDefinitionType, aPlanningParameterId);
//	}

	/**
	 * Selects cars affected by planning parameter
	 *
	 * @param aTransactionId The transaction id
	 * @param aPlanningParameterDefinitionType parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return process ID
	 */
	@RequestMapping(value = "/readSelectCarsByPlanningAsyncProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getSelectCarsByPlanningAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO,
			@RequestParam("planningParameterDefinitionType") BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			@RequestParam("planningParameterId") BCcDataId aPlanningParameterId) {

		String processId = this.carFacade.getSelectCarsAsyncProcess(
				aTransactionId,
				aCarFilterITO,
				aPlanningParameterDefinitionType,
				aPlanningParameterId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets the car data for bulk modification
	 *
	 * @param aTransactionId Identifier of the transaction
	 * @param aCarFilterITO car filter
	 * @return the car data for bulk modification
	 */
	@RequestMapping(value = "/readBulkModifyCarData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getBulkModifyCarData(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO) {

		BCiBulkModifyCarDataOTO result = this.carFacade.getBulkModifyCarData(
				aTransactionId,
				aCarFilterITO);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aTransactionId The transaction id
	 */
	@RequestMapping(value = "/readBulkModifyCarDataAsyncProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getBulkModifyCarDataAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carFilter") BCiCarFilterITO aCarFilterITO,
			@RequestParam(value = "bulkData", required = false) BCiChangedCarDataITO aChangedCarDataITO) {

		String processId = this.carFacade.getBulkModifyCarDataAsyncProcess(aTransactionId, aCarFilterITO, aChangedCarDataITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

}
