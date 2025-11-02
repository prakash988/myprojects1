package com.bcpraha.prj.hdsm.pl.controller.haendler;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.prj.hdsm.common.to.anfrage.BCiHaendlerWithNameShortInfoOTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnHaendlerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnLwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVbMonitorGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.haendler.BCiHaendlerFacade;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCcgdHaendlerDetailEmailBenachrichtigungITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailBasisdatenOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailHeaderOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseOTO;

/**
 * Description: This controller returns any data appointed in the haendler portlets
 *
 * @author Ladislav Solana
 * @date 13.03.2019
 */
@Controller
@RequestMapping(value = "/haendler")
public class BCcHaendlerJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiHaendlerFacade haendlerFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * @param aModelMap model map
	 * @param aDataFilter dataFilter
	 * @param aBindingResult binding result
	 * @throws Exception excepction
	 */
	@RequestMapping(value = "/readHaendlerBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerBrowse(ModelMap aModelMap, @Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {
		BCiHaendlerBrowseViewOTO haendlerBrowseView = this.haendlerFacade.getHaendlerBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, haendlerBrowseView);
	}

	/**
	 * Read Haendler data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readHaendlerBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		String processId = this.haendlerFacade.getHaendlerBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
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
	@RequestMapping(value = "/readHaendlerBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {

		BCnHaendlerGridViewType viewType = BCnHaendlerGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		haendlerFacade.modifyHaendlerGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read haendler list for portlet
	 *
	 * @param aModelMap map with output data
	 * @param aStringHaendler string of heandler
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readHaendlerList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerList(ModelMap aModelMap, @RequestParam(value = "stringHaendler") String aStringHaendler)
			throws Exception {
		List<BCiHaendlerShortInfoOTO> haendlerList = this.haendlerFacade.getHaendlerListByCriteria(aStringHaendler);
		getJsonSerializer().fillConvertedList(aModelMap, haendlerList);
	}

	/**
	 * Gets available haendlers
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBrowseDealers" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseDealers(
			ModelMap aModelMap) throws Exception {
		List<BCiKeyValueOTO<Long, String>> availableDealersList = this.haendlerFacade.getHaendlerArtList();
		getJsonSerializer().fillConvertedList(aModelMap, availableDealersList);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aIdHaendler id haendler
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readHaendlerDetailHeader" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerDetailHeader(
			ModelMap aModelMap,
			@RequestParam(value = "idHaendler") Long aIdHaendler) throws Exception {
		BCiHaendlerDetailHeaderOTO processId = this.haendlerFacade.getHaendlerDetailHeader(aIdHaendler);
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aIdHaendler id haendler
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readHaendlerDetailBasisdaten" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerDetailBasisdaten(
			ModelMap aModelMap,
			@RequestParam(value = "idHaendler") Long aIdHaendler) throws Exception {
		BCiHaendlerDetailBasisdatenOTO processId = this.haendlerFacade.getHaendlerDetailBasisdaten(aIdHaendler);
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aIdHaendler id haendler
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readHaendlerDetailEmailBenachrichtigung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerDetailEmailBenachrichtigung(
			ModelMap aModelMap,
			@RequestParam(value = "idHaendler") Long aIdHaendler) throws Exception {
		BCiHaendlerDetailEmailBenachrichtigungOTO processId = this.haendlerFacade.getHaendlerDetailEmailBenachrichtigung(aIdHaendler);
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aChangedHaendlerITO list of objects
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/modifyHaendlerDetailEmailBenachrichtigung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void modifyHaendlerDetailEmailBenachrichtigung(
			ModelMap aModelMap,
			@Valid BCcgdHaendlerDetailEmailBenachrichtigungITO aChangedHaendlerITO) throws Exception {
		this.haendlerFacade.modifyHaendlerDetailEmailBenachrichtigung(aChangedHaendlerITO);
	}

	/**
	 * Resolve and load dealers according to given parameter as a part of dealer number.
	 *
	 * @param aModelMap model map with data
	 * @param aHaendlerLike part of a dealer number or of a dealer name to filter a result list
	 */
	@RequestMapping(value = "/readHaendlerRestrictCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerRestrictCombo(
			ModelMap aModelMap,
			@RequestParam(value = "hdlLike", required = false) String aHaendlerLike) {

		List<BCiHaendlerWithNameShortInfoOTO> resultData = haendlerFacade.getHaendlerWithNameShortInfoForCombo(aHaendlerLike, true);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}
}