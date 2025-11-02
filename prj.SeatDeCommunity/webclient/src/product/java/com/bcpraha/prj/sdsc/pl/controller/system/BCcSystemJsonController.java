package com.bcpraha.prj.sdsc.pl.controller.system;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiEnumFacade;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSalesmanContextSelectionDataOTO;
import com.bcpraha.prj.sdsc.pl.common.BCsControllerHelper;

/**
 * <p>
 * Title: {@link BCcSystemJsonController}
 * </p>
 * <p>
 * Description: System JSON controller implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Oct 13, 2014 12:47:35 PM
 */
@Controller
@RequestMapping("system")
public class BCcSystemJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiEnumFacade enumFacade;

	@Autowired
	private BCiSystemFacade systemFacade;

	@Autowired
	private BCiSessionFacade sessionFacade;

	/**
	 * Load data for combobox type of enum. Every enum that is to be processed by this method has to
	 * be registered in BCcEnumFacade!
	 *
	 * @param aModelMap map with output data
	 * @param aEnumName name of the enum
	 */
	@RequestMapping(value = "/readEnumDataList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void loadEnumCombo(ModelMap aModelMap, @RequestParam(value = "enumName") String aEnumName) {
		List<BCiLocalizedEnumOTO> resultDataList = enumFacade.getEnumPropertiesList(aEnumName);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Reads the application url
	 *
	 * @param aModelMap model map
	 * @param aApplicationModule applicationModule
	 */
	@RequestMapping(value = "/readApplicationUrl" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineUrl(
			ModelMap aModelMap,
			@RequestParam(value = "applicationModule", required = false) BCnApplicationModule aApplicationModule) {

		String applicationUrl = systemFacade.getApplicationUrl(aApplicationModule);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "url", applicationUrl);
	}

	/**
	 * Reads available salesman List
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern - search pattern
	 * @param aOnlyActive - only active (boolean)
	 */
	@RequestMapping(value = "/readAvailableSalesmanList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableSalesmanList(
			ModelMap aModelMap,
			@RequestParam(value = "likeString", required = false) String aSearchPattern,
			@RequestParam(value = "onlyActive", required = false) Boolean aOnlyActive) {

		List<BCiKeyValueOTO<BCcDataId, String>> resultData = systemFacade.getAvailableSalesmanList(aSearchPattern, aOnlyActive);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Reads available salesman List
	 *
	 * @param aModelMap model map
	 * @param aQuery - search pattern
	 * @param aOnlyActive - only active (boolean)
	 */
	@RequestMapping(value = "/readAvailableSalesmanListModern" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableSalesmanListModern(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = false) BCiAbstractFilterNode aQuery,
			@RequestParam(value = "onlyActive", required = false) Boolean aOnlyActive) {

		String value = BCsControllerHelper.decodeSearchPattern(aQuery);

		List<BCiKeyValueOTO<BCcDataId, String>> resultData = systemFacade.getAvailableSalesmanList(value, aOnlyActive);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Reads available salesman List
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern - search pattern
	 */
	@RequestMapping(value = "/readAvailableRegionList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableRegionList(
			ModelMap aModelMap,
			@RequestParam(value = "likeString", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> resultData = systemFacade.getAvailableRegionList(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Reads available salesman List
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern - search pattern
	 */
	@RequestMapping(value = "/readAvailableDistrictList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableDistrictList(
			ModelMap aModelMap,
			@RequestParam(value = "likeString", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> resultData = systemFacade.getAvailableDistrictList(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aSalesmanId aSalesmanId
	 */
	@RequestMapping(value = "/changeEmulatedSalesmanContext" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void changeEmulatedSalesmanContext(
			ModelMap aModelMap,
			@RequestParam(value = "salesmanId", required = false) BCcDataId aSalesmanId) {

		sessionFacade.changeEmulatedSalesmanContext(aSalesmanId);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readSalesmanContextSelectionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSalesmanContextSelectionData(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId", required = false) BCcDataId aCompetitionId) {

		BCiSalesmanContextSelectionDataOTO contextSelectionData = systemFacade.getSalesmanContextSelectionData(aCompetitionId);

		getJsonSerializer().fillConvertedObject(aModelMap, contextSelectionData);

	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aSystemMessageId aSystemMessageId
	 */
	@RequestMapping(value = "/confirmSystemMessage" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void confirmSystemMessage(
			ModelMap aModelMap,
			@RequestParam(value = "systemMessageId") BCcDataId aSystemMessageId) {

		systemFacade.confirmSystemMessage(aSystemMessageId);
	}
}
