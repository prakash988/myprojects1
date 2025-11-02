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
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarSegmentFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCcgdChangedCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCcgdNewCarSegmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment.BCiCarSegmentDetailOTO;

/**
 * <p>
 * Title: {@link BCcCarSegmentJsonController}
 * </p>
 * <p>
 * Description: Controller for car segment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marek.svoboda
 * @date 18.03.2021 15:39
 */
@Controller
@RequestMapping(value = "/carSegment")
public class BCcCarSegmentJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCarSegmentFacade carSegmentFacade;

	/**
	 * Load grid data.
	 *
	 * @param aModelMap map with output data
	 * @param aYear filter by year
	 */
	@RequestMapping(value = "/readCarSegmentGridView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarSegmentGridView(
			ModelMap aModelMap,
			@RequestParam (value = "year", required = false) Integer aYear) {

		BCiCarSegmentConfigurationBrowseViewOTO carSegmentGridView = carSegmentFacade.getCarSegmentConfigurationBrowseView(aYear);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carSegmentGridView);
	}

	/**
	 * Delete
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCarSegmentConfigurationYearList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarSegmentConfigurationYearList(ModelMap aModelMap) {
		List<Integer> availableCarSegmentConfigurationYearList = this.carSegmentFacade.getAvailableCarSegmentConfigurationYearList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCarSegmentConfigurationYearList);
	}

	/**
	 * Delete car segment configuration
	 *
	 * @param aModelMap map with output data
	 * @param aCarSegmentId identifier of the car segment
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteCarSegmentConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCarSegmentConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "carSegmentId") final BCcDataId aCarSegmentId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {
		this.carSegmentFacade.deleteCarSegmentConfiguration(aCarSegmentId, aChangeTimestamp);
	}

	/**
	 * Copy car segment configuration
	 *
	 * @param aModelMap map with output data
	 * @param aYear selected year to copy
	 */
	@RequestMapping(value = "/copyCarSegmentConfigurations" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void copyCarSegmentConfigurations(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = true) final Integer aYear) {
		this.carSegmentFacade.copyCarSegmentConfigurations(aYear);
	}

	/**
	 * Swap car segment configuration sort order
	 *
	 * @param aModelMap map with output data
	 * @param aCurrentRecordId first record id
	 * @param aOtherRecordId second record id
	 */
	@RequestMapping(value = "/swapCarSegmentConfigurationSortOrder" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void swapCarSegmentConfigurationSortOrder(
			ModelMap aModelMap,
			@RequestParam(value = "currentRecordId", required = true) final BCcDataId aCurrentRecordId,
			@RequestParam(value = "otherRecordId", required = true) final BCcDataId aOtherRecordId) {
		this.carSegmentFacade.swapCarSegmentConfigurationSortOrder(aCurrentRecordId, aOtherRecordId);
	}

	/**
	 * Read car segment detail for new
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCarSegmentDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarSegmentDetailForNew(
			ModelMap aModelMap) {
		BCiCarSegmentDetailOTO carSegmentDetailOTO = this.carSegmentFacade.getCarSegmentDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, carSegmentDetailOTO);
	}

	/**
	 * Read car segment detail data
	 *
	 * @param aModelMap map with output data
	 * @param aCarSegmentId car segment id
	 */
	@RequestMapping(value = "/readCarSegmentDetailData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarSegmentDetailData(
			ModelMap aModelMap,
			@RequestParam(value = "carSegmentId") BCcDataId aCarSegmentId) {
		BCiCarSegmentDetailOTO carSegmentDetailOTO = this.carSegmentFacade.getCarSegmentDetail(aCarSegmentId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carSegmentDetailOTO);
	}
	/**
	 * Get Available Car segment List
	 *
	 * @param aModelMap map with output data
	 * @param aYear the year
	 */
	@RequestMapping(value = "/readAvailableCarSegmentList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarSegmentList(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = true) Integer aYear) {
		List<BCiKeyValueOTO<BCcDataId, String>> carSegmentList = this.carSegmentFacade.getAvailableCarSegmentList(aYear);
		getJsonSerializer().fillConvertedList(aModelMap, carSegmentList);
	}

	/**
	 * Create Car segment configuration
	 *
	 * @param aModelMap map with output data
	 * @param aCarSegmentId the car segment id
	 * @param aYear the year
	 */
	@RequestMapping(value = "/createCarSegmentConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCarSegmentConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "carSegmentId", required = true) BCcDataId aCarSegmentId,
			@RequestParam(value = "year", required = true) Integer aYear) {
		this.carSegmentFacade.createCarSegmentConfiguration(aCarSegmentId, aYear);
	}
	/**
	 * Create new car segment
	 *
	 * @param aModelMap map with output data
	 * @param aCarSegment new car segment
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCarSegment" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCarSegment(
			ModelMap aModelMap,
			@Valid BCcgdNewCarSegmentITO aCarSegment,
			BindingResult aBindingResult) {
		BCcDataId carSegmentId = this.carSegmentFacade.createCarSegment(aCarSegment);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, carSegmentId);
	}

	/**
	 * Modify car segment
	 *
	 * @param aModelMap map with output data
	 * @param aCarSegment changed car segment
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCarSegment" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCarSegment(
			ModelMap aModelMap,
			@Valid BCcgdChangedCarSegmentITO aCarSegment,
			BindingResult aBindingResult) {
		this.carSegmentFacade.modifyCarSegment(aCarSegment);
	}

	/**
	 * Delete car segment
	 *
	 * @param aModelMap map with output data
	 * @param aCarSegmentId car segment id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteCarSegment" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCarSegment(
			ModelMap aModelMap,
			@RequestParam(value = "carSegmentId") BCcDataId aCarSegmentId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		this.carSegmentFacade.deleteCarSegment(aCarSegmentId, aChangeTimestamp);
	}
}
