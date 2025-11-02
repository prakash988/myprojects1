package com.bcpraha.prj.psafs.pl.controller.kamdistrict;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnKamDistrictGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiKamDistrictFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCcgdChangedKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCcgdNewKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcKamDistrictJsonController}
 * </p>
 * <p>
 * Description: Json controller for kam district
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author priyanka.khatawate
 * @date 04-02-2021 19:31
 */

@Controller
@RequestMapping(value = "/kamDistrict")
public class BCcKamDistrictJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiKamDistrictFacade kamDistrictFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readKamDistrictBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readKamDistrictBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = true) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnKamDistrictGridViewType viewType = BCnKamDistrictGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		kamDistrictFacade.modifyKamDistrictGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readKamDistrictBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readKamDistrictBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiKamDistrictBrowseViewOTO kamDistrictBrowseView = kamDistrictFacade.getKamDistrictBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, kamDistrictBrowseView);
	}

	/**
	 * Find users by search pattern for customers performance overview.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readKamDistrictBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readKamDistrictBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = kamDistrictFacade.getKamDistrictBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.kamDistrictFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Gets the kamDistrict Detail
	 *
	 * @param aModelMap map with output data
	 * @param aKamDistrictId the identifier of the kam district
	 */
	@RequestMapping(value = "/readKamDistrictDetailData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readKamDistrictDetailData(
			ModelMap aModelMap,
			@RequestParam(value = "kamDistrictId", required = true) BCcDataId aKamDistrictId) {

		BCiKamDistrictDetailOTO data = kamDistrictFacade.getKamDistrictDetail(aKamDistrictId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets the KamDistrict Detail For New
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readKamDistrictDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readKamDistrictDetailForNew(
			ModelMap aModelMap) {

		BCiKamDistrictDetailOTO data = kamDistrictFacade.getKamDistrictDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modifies KamDistrict Detail Data
	 *
	 * @param aModelMap map with output data
	 * @param aChangedKamDistrictITO the input data for changed kamDistrict
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateKamDistrictDetailData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateKamDistrictDetailData(
			ModelMap aModelMap,
			@Valid BCcgdChangedKamDistrictITO aChangedKamDistrictITO,
			BindingResult aBindingResult) {
		kamDistrictFacade.modifyKamDistrict(aChangedKamDistrictITO);
	}

	/**
	 * Creates kamDistrict.
	 *
	 * @param aModelMap map with output data
	 * @param aNewKamDistrictITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createKamDistrict" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createKamDistrict(
			ModelMap aModelMap,
			@Valid BCcgdNewKamDistrictITO aNewKamDistrictITO,
			BindingResult aBindingResult) {
		BCcDataId kamDistrictIdId = kamDistrictFacade.createKamDistrict(aNewKamDistrictITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, kamDistrictIdId);
	}

	/**
	 * Delete KamDistrict
	 *
	 * @param aModelMap map with output data
	 * @param aKamDistrictId identifier of the kam district
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteKamDistrict" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteKamDistrict(
			ModelMap aModelMap,
			@RequestParam(value = "kamDistrictId") final BCcDataId aKamDistrictId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {
		this.kamDistrictFacade.deleteKamDistrict(aKamDistrictId, aChangeTimestamp);
	}

	/**
	 * Read available Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableFilterMarketNameList = this.kamDistrictFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Gets Available Responsible User List
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/getAvailableResponsibleUserList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableResponsibleUserList(
			ModelMap aModelMap, @RequestParam("marketId") BCcDataId aMarketId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> d = kamDistrictFacade.getAvailableResponsibleUserList(aMarketId, aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}
}
