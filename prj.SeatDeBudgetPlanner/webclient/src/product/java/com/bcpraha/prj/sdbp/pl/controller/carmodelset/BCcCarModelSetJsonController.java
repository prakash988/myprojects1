package com.bcpraha.prj.sdbp.pl.controller.carmodelset;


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
import com.bcpraha.prj.sdbp.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdbp.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdChangedCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdChangedCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdNewCarModelITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCcgdNewCarModelSetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelDetailOTO;

import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.car.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpDataFilterITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCarModelSetJsonController}
 * </p>
 * <p>
 * Description: Car Model Set Json controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ilja.meleskevic
 * @date 24/07/2023 17:08
 */
//@Controller
//@RequestMapping("carmodel")
public class BCcCarModelSetJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCarModelFacade carModelFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	// Car Model Set Browse Grid View ----------------------------------------------------------------------------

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

//	/**
//	 * Available list for filter - NOT CORRECTED YET!
//	 *
//	 * @param aModelMap map with output data
//	 */
//	@RequestMapping(value = "/getAvailableCarBrandList" + EXTENSION_TYPE, method = {
//			RequestMethod.GET, RequestMethod.POST
//	})
//	public void getAvailableCarBrandList(ModelMap aModelMap) {
//
//		List<BCnCarBrand> d = carModelFacade.getAvailableCarBrandList();
//		getJsonSerializer().fillConvertedList(aModelMap, d);
//	}

	// Car Model Set Detail ------------------------------------------------------------------------------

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
	@RequestMapping(value = "/createNewCarModelSet`" + EXTENSION_TYPE, method = {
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
