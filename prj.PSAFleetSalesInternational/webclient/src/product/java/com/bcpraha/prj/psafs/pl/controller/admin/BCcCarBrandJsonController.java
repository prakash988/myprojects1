package com.bcpraha.prj.psafs.pl.controller.admin;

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
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarBrandFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdChangedCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdExternalCarBrandDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCcgdNewCarBrandITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiCarBrandDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand.BCiExternalCarBrandDataOTO;

/**
 * <p>
 * Title: {@link BCcCarBrandJsonController}
 * </p>
 * <p>
 * Description: Controller for car Brand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vivek.gn
 * @date 12-04-2021 10:10
 */
@Controller
@RequestMapping(value = "/carBrand")
public class BCcCarBrandJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCarBrandFacade carBrandFacade;

	/**
	 * Load grid data for car brand.
	 *
	 * @param aModelMap map with output data
	 * @param aYear filter by year
	 */
	@RequestMapping(value = "/readCarBrandConfigurationBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarBrandConfigurationBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@RequestParam(value = "year", required = false) Integer aYear) {

		BCiCarBrandConfigurationBrowseViewOTO carBrandGridView = carBrandFacade.getCarBrandConfigurationBrowseView(aMarketId, aYear);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carBrandGridView);
	}

	/**
	 * Read car brand detail for new
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCarBrandDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBrandDetailForNew(
			ModelMap aModelMap) {
		BCiCarBrandDetailOTO carBrandDetailOTO = this.carBrandFacade.getCarBrandDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, carBrandDetailOTO);
	}

	/**
	 * Read car brand detail data
	 *
	 * @param aModelMap map with output data
	 * @param aCarBrandId car brand id
	 */
	@RequestMapping(value = "/readCarBrandDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBrandDetail(
			ModelMap aModelMap,
			@RequestParam(value = "carBrandId") BCcDataId aCarBrandId) {
		BCiCarBrandDetailOTO carBrandDetailOTO = this.carBrandFacade.getCarBrandDetail(aCarBrandId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carBrandDetailOTO);
	}

	/**
	 * Get Available Market List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> marketList = this.carBrandFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, marketList);
	}


	/**
	 * Get Available year List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCarBrandConfigurationYearList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarBrandConfigurationYearList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId) {
		List<Integer> availableCarSegmentConfigurationYearList = this.carBrandFacade.getAvailableCarBrandConfigurationYearList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, availableCarSegmentConfigurationYearList);
	}

	/**
	 * Create new car brand
	 *
	 * @param aModelMap map with output data
	 * @param aNewCarBrandITO new car brand ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCarBrand" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCarBrand(
			ModelMap aModelMap,
			@Valid BCcgdNewCarBrandITO aNewCarBrandITO,
			BindingResult aBindingResult) {
		BCcDataId carBrandId = this.carBrandFacade.createCarBrand(aNewCarBrandITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, carBrandId);
	}

	/**
	 * Delete car Brand
	 *
	 * @param aModelMap map with output data
	 * @param aCarBrandId car brand id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteCarBrand" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCarBrand(
			ModelMap aModelMap,
			@RequestParam(value = "carBrandId") BCcDataId aCarBrandId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		this.carBrandFacade.deleteCarBrand(aCarBrandId, aChangeTimestamp);
	}

	/**
	 * Get Available Car brand List
	 *
	 * @param aModelMap map with output data
	 * @param aYear the year
	 */
	@RequestMapping(value = "/readAvailableCarBrandList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarBrandList(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = true) Integer aYear,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId) {
		List<BCiKeyValueOTO<BCcDataId, String>> carBrandList = this.carBrandFacade.getAvailableCarBrandList(aMarketId, aYear);
		getJsonSerializer().fillConvertedList(aModelMap, carBrandList);
	}

	/**
	 * Create Car brand configuration
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId the market id
	 * @param aCarBrandId the car brand id
	 * @param aYear the year
	 */
	@RequestMapping(value = "/createCarBrandConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCarBrandConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "carBrandId", required = true) BCcDataId aCarBrandId,
			@RequestParam(value = "year", required = true) Integer aYear) {
		this.carBrandFacade.createCarBrandConfiguration(aMarketId, aCarBrandId, aYear);
	}

	/**
	 * Swap car brand configuration sort order
	 *
	 * @param aModelMap map with output data
	 * @param aCurrentRecordId first record id
	 * @param aOtherRecordId second record id
	 */
	@RequestMapping(value = "/swapCarBrandConfigurationSortOrder" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void swapCarBrandConfigurationSortOrder(
			ModelMap aModelMap,
			@RequestParam(value = "currentRecordId", required = true) final BCcDataId aCurrentRecordId,
			@RequestParam(value = "otherRecordId", required = true) final BCcDataId aOtherRecordId) {
		this.carBrandFacade.swapCarBrandConfigurationSortOrder(aCurrentRecordId, aOtherRecordId);
	}

	/**
	 * Delete car brand configuration
	 *
	 * @param aModelMap map with output data
	 * @param aCarBrandConfigurationId identifier of the car brand configuration
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteCarBrandConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCarBrandConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "carBrandConfigurationId") final BCcDataId aCarBrandConfigurationId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {
		this.carBrandFacade.deleteCarBrandConfiguration(aCarBrandConfigurationId, aChangeTimestamp);
	}

	/**
	 * Copy car brand configuration
	 *
	 * @param aModelMap map with output data
	 * @param aSourceYear selected year to copy
	 * @param aMarketId marketId to copy
	 */
	@RequestMapping(value = "/copyCarBrandConfigurations" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void copyCarBrandConfigurations(
			ModelMap aModelMap,
			@RequestParam(value = "sourceYear", required = true) final Integer aSourceYear,
			@RequestParam(value = "marketId", required = true) final BCcDataId aMarketId) {
		this.carBrandFacade.copyCarBrandConfigurations(aSourceYear, aMarketId);
	}

	/**
	 * Modify car brand
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarBrandITO changed car brand
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCarBrand" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCarBrand(
			ModelMap aModelMap,
			@Valid BCcgdChangedCarBrandITO aChangedCarBrandITO,
			BindingResult aBindingResult) {
		this.carBrandFacade.modifyCarBrand(aChangedCarBrandITO);
	}

	/**
	 * Read External Car Brand Data
	 *
	 * @param aModelMap map with output data
	 * @param aCarBrandId car brand id
	 * @param aMarketId market Id
	 */
	@RequestMapping(value = "/readExternalCarBrandData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBrandDetail(
			ModelMap aModelMap,
			@RequestParam(value = "carBrandId") BCcDataId aCarBrandId,
			@RequestParam(value = "marketId") BCcDataId aMarketId) {
		BCiExternalCarBrandDataOTO data = this.carBrandFacade.getExternalCarBrandData(aCarBrandId, aMarketId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify External Car Brand Data
	 *
	 * @param aModelMap map with output data
	 * @param aExternalCarBrandDataITO external Car Brand Data ITO
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/modifyExternalCarBrandData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBrandDetail(
			ModelMap aModelMap,
			@Valid BCcgdExternalCarBrandDataITO aExternalCarBrandDataITO,
			BindingResult aBindingResult) {
		this.carBrandFacade.modifyExternalCarBrandData(aExternalCarBrandDataITO);
	}
}
