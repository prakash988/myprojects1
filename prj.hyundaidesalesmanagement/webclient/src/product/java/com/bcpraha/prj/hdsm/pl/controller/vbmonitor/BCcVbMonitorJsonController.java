package com.bcpraha.prj.hdsm.pl.controller.vbmonitor;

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
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVbMonitorGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.vbmonitor.BCiVbMonitorFacade;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorRequestITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorJvzEinstufungHistorieOTO;

/**
 * <p>
 * Title: {@link BCcVbMonitorJsonController}
 * </p>
 * <p>
 * Description: Controller for
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vladislav.kostka
 * @date 2. 4. 2019 10:01
 */

@Controller
@RequestMapping(value = "/vbMonitor")
public class BCcVbMonitorJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiVbMonitorFacade vbMonitorFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * @param aModelMap model map
	 * @param aDataFilter dataFilter
	 * @param aBindingResult binding result
	 * @throws Exception excepction
	 */
	@RequestMapping(value = "/readBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerBrowse(ModelMap aModelMap, @Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {
		BCiVbMonitorBrowseOTO haendlerBrowseView = this.vbMonitorFacade.getVbMonitorBrowseDataOTO(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, haendlerBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {
		BCnVbMonitorGridViewType viewType = BCnVbMonitorGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		vbMonitorFacade.modifyVbMonitorGridConfiguration(viewType, configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read VbMonitor data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {
		String processId = this.vbMonitorFacade.getVbMonitorBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets available dealers
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBrowseDealers" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseDealers(
			ModelMap aModelMap) throws Exception {
		List<BCiKeyValueOTO<Long, String>> availableDealersList = this.vbMonitorFacade.getHaendlerArtList();
		getJsonSerializer().fillConvertedList(aModelMap, availableDealersList);
	}

	/**
	 * Read VbMonitor basic info header
	 *
	 * @param aModelMap map with output data
	 * @param aRequest the HTTP request
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readVbMonitorBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readViewBasicInfo(ModelMap aModelMap, @Valid BCcgdVbMonitorRequestITO aRequest, BindingResult aBindingResult) {
		BCiVbMonitorBasicInfoOTO basicInfo = this.vbMonitorFacade.getVbMonitorBasicInfo(aRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, basicInfo);
	}

	/**
	 * Read supported jahre
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readSupportedJahre" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readSupportedJahre(ModelMap aModelMap) {
		List<Integer> supportedJahre = this.vbMonitorFacade.getSupportedJahre();
		getJsonSerializer().fillConvertedList(aModelMap, supportedJahre);
	}

	/**
	 * Filling data for detail in VbMonitor.
	 *
	 * @param aModelMap map with output data
	 * @param aVbMonitorRequest requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readViewData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readViewData(ModelMap aModelMap, @Valid BCcgdVbMonitorRequestITO aVbMonitorRequest, BindingResult aBindingResult) {
		BCiOutputDataObject viewData = vbMonitorFacade.getVbMonitorData(aVbMonitorRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, viewData);
	}

	/**
	 * Modify haendler JVZ einstufung
	 *
	 * @param aModelMap map with output data
	 * @param aVbMonitorModifyJvzITO Changed heandler JVZ einstufung
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyJvzEinstufung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void modifyPlanerJvzEinstufung(
			ModelMap aModelMap, @Valid BCcgdVbMonitorModifyJvzITO aVbMonitorModifyJvzITO, BindingResult aBindingResult
	) {
		this.vbMonitorFacade.modifyVbMonitorJvzEinstufung(aVbMonitorModifyJvzITO);
	}

	/**
	 * Read LwPlaner JVZ einstufung historie
	 *
	 * @param aModelMap map with output data
	 * @param aVbMonitorRequest request object
	 */
	@RequestMapping(value = "/readJVZHistorie" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readJVZHistorie(ModelMap aModelMap, @Valid BCcgdVbMonitorRequestITO aVbMonitorRequest) {
		List<BCiVbMonitorJvzEinstufungHistorieOTO> JVZHistorie = this.vbMonitorFacade.getVbMonitorJvzEinstufungHistorie(
				aVbMonitorRequest.getIdHaendler(),
				aVbMonitorRequest.getJahr());
		getJsonSerializer().fillConvertedList(aModelMap, JVZHistorie);
	}

}
