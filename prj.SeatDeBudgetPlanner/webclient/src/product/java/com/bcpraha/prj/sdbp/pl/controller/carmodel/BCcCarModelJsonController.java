package com.bcpraha.prj.sdbp.pl.controller.carmodel;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarModelGridViewType;

import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdbp.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdChangedCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdChangedCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdNewCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdNewCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiAvailableCarModelSetMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelDetailOTO;

import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpDataFilterITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCarModelJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ilja.meleskevic
 * @date 7/12/2023 5:12 PM
 */

@Controller
@RequestMapping("carmodel")
public class BCcCarModelJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCarModelFacade carModelFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	// ===CAR MODEL CONTROLLER ===
	// 		Car Model Browse Grid View -------------------->

	/**
	 *  Gets browse view for the car models.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readCarModelBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelBrowse(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

			BCiCarModelBrowseViewOTO browseView = this.carModelFacade.getCarModelBrowseView(aDataFilter);

			getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Modify car model set grid configuration according to given view type.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarModelGridViewType gridViewType = BCnCarModelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = carModelFacade.modifyCarModelGridConfiguration(gridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.carModelFacade.getCarModelBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Available list for filter
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableCarBrandList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarBrandList(ModelMap aModelMap) {
		List<BCnCarBrand> d = carModelFacade.getAvailableCarBrandList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	// 	Car Model Detail --------------------------------------->.

	/**
	 * Gets car model detail
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId Identifier
	 */
	@RequestMapping(value = "/readCarModelDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelDetail(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = true) final BCcDataId aCarModelId) {
		BCiCarModelDetailOTO detail = carModelFacade.getCarModelDetail(aCarModelId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail for new
	 * @param aModelMap map with output data
	 * @param aCarModelId the identifier of the car model (source for copying)
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 */
	@RequestMapping(value = "/readCarModelDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = false) final BCcDataId aCarModelId,
			@RequestParam(value = "marketId", required = false) final BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = false) final BCcDataId aMandantId) {
		BCiCarModelDetailOTO detail = carModelFacade.getCarModelDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates new car model
	 *
	 * @param aModelMap map with output data
	 * @param aNewCarModelITO the input data
	 * @param aBindingResult binding
	 */
	@RequestMapping(value = "/createNewCarModel" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createNewCarModel(
			ModelMap aModelMap,
			@Valid BCcgdNewCarModelITO aNewCarModelITO,
			BindingResult aBindingResult) {
		BCcDataId detailId = carModelFacade.createCarModel(aNewCarModelITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, detailId);
	}

	/**
	 * Modifies car model detail
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarModelITO the input data
	 * @param aBindingResult binding
	 */
	@RequestMapping(value = "/modifyCarModel" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCarModel(
			ModelMap aModelMap,
			@Valid BCcgdChangedCarModelITO aChangedCarModelITO,
			BindingResult aBindingResult) {
		carModelFacade.modifyCarModel(aChangedCarModelITO);
	}

	/**
	 * Deletes car model
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId the identifier of the car model
	 * @param aChangeTimestamp Change Timestamp
	 */
	@RequestMapping(value = "/deleteCarModel" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = true) final BCcDataId aCarModelId,
			@RequestParam(value = "changeTimestamp", required = true) final Long aChangeTimestamp) {
		carModelFacade.deleteCarModel(aCarModelId, aChangeTimestamp);
	}

	// === CAR MODEL SET CONTROLLER ===
	// Car Model Set Browse View ---------------->
	/**
	 *  Gets browse view for the car models.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readCarModelSetBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelSetBrowse(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCarModelSetBrowseViewOTO browseView = this.carModelFacade.getCarModelSetBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Modify car model set grid configuration according to given view type.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelSetBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelSetBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarModelSetGridViewType gridViewType = BCnCarModelSetGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = carModelFacade.modifyCarModelSetGridConfiguration(gridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelSetBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelSetBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.carModelFacade.getCarModelSetBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Available Model Set list for filter
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelSetId Identifier
	 */
	@RequestMapping(value = "/getAvailableCarModelSetMemberItemList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarModelSetMemberItemList(
			ModelMap aModelMap,
			@RequestParam(value = "carModelSetId", required = true) final BCcDataId aCarModelSetId) {

		List<BCiAvailableCarModelSetMemberItemOTO> d = carModelFacade.getAvailableCarModelSetMemberItemList(aCarModelSetId);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Available Year list for filter
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelSetId Identifier
	 * @param aPlanningInstrumentType Identifier
	 */
	@RequestMapping(value = "/getAvailableYearList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableYearList(
			ModelMap aModelMap,
			@RequestParam(value = "carModelSetId", required = false) final BCcDataId aCarModelSetId,
			@RequestParam(value = "planningInstrumentType", required = false) final BCnPlanningInstrumentType aPlanningInstrumentType) {

		List<Integer> d = carModelFacade.getAvailableYearList(aCarModelSetId, aPlanningInstrumentType);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Available Planning Instrument Type list for filter
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelSetId Identifier
	 */
	@RequestMapping(value = "/getAvailablePlanningInstrumentTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePlanningInstrumentTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "carModelSetId", required = false) final BCcDataId aCarModelSetId,
			@RequestParam(value = "year", required = false) final Integer aYear) {

		List<BCnPlanningInstrumentType> d = carModelFacade.getAvailablePlanningInstrumentTypeList(aCarModelSetId, aYear);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	// Car Model Set Detail ---------------------->

	/**
	 * Gets car model detail
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId Identifier
	 */
	@RequestMapping(value = "/readCarModelSetDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelSetDetail(
			ModelMap aModelMap,
			@RequestParam(value = "carModelSetId", required = true) final BCcDataId aCarModelId) {
		BCiCarModelSetDetailOTO detail = carModelFacade.getCarModelSetDetail(aCarModelId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail for new
	 * @param aModelMap map with output data
	 * @param aCarModelId the identifier of the car model (source for copying)
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 */
	@RequestMapping(value = "/readCarModelSetDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelSetDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "carModelSetId", required = false) final BCcDataId aCarModelId,
			@RequestParam(value = "marketId", required = false) final BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = false) final BCcDataId aMandantId) {
		BCiCarModelSetDetailOTO detail = carModelFacade.getCarModelSetDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates new car model
	 *
	 * @param aModelMap map with output data
	 * @param aNewCarModelSetITO the input data
	 * @param aBindingResult binding
	 */
	@RequestMapping(value = "/createNewCarModelSet" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createNewCarModelSet(
			ModelMap aModelMap,
			@Valid BCcgdNewCarModelSetITO aNewCarModelSetITO,
			BindingResult aBindingResult) {
		BCcDataId detailId = carModelFacade.createCarModelSet(aNewCarModelSetITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, detailId);
	}

	/**
	 * Modifies car model detail
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarModelSetITO the input data
	 * @param aBindingResult binding
	 */
	@RequestMapping(value = "/modifyCarModelSet" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCarModelSet(
			ModelMap aModelMap,
			@Valid BCcgdChangedCarModelSetITO aChangedCarModelSetITO,
			BindingResult aBindingResult) {
		carModelFacade.modifyCarModelSet(aChangedCarModelSetITO);
	}

	/**
	 * Deletes car model
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelSetId the identifier of the car model
	 * @param aChangeTimestamp Change Timestamp
	 */
	@RequestMapping(value = "/deleteCarModelSet" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteCarModelSet(
			ModelMap aModelMap,
			@RequestParam(value = "carModelSetId", required = true) final BCcDataId aCarModelSetId,
			@RequestParam(value = "changeTimestamp", required = true) final Long aChangeTimestamp) {
		carModelFacade.deleteCarModelSet(aCarModelSetId, aChangeTimestamp);
	}



}

