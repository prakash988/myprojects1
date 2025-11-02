package com.bcpraha.prj.hdsm.pl.controller.kundenauftragsbank;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnHaendlerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnKundenauftragsbankFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank.BCiKundenauftragsbankFacade;
import com.bcpraha.prj.hdsm.bl.facade.retailforecast.BCiRetailForecastFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCcgdKundenauftragsbankFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.kundenauftragsbank.BCiKundenauftragsbankPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdPortletForecastGraphParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletGraphBarItemOTO;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 08.11.2022 11:31
 */
@Controller
@RequestMapping(value = "/kundenauftragsbank")
public class BCcKundenauftragsbankJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	@Autowired
	private BCiKundenauftragsbankFacade kundenauftragsbankFacade;

	@RequestMapping(value = "/getBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getBasicInfo(
			ModelMap aModelMap) throws Exception {
		var result = kundenauftragsbankFacade.getBasicInfo();
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	@RequestMapping(value = "/getData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getData(
			ModelMap aModelMap,
			@Valid Date aDate
	) throws Exception {
		var result = kundenauftragsbankFacade.getData(aDate);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/*
	@RequestParam(value = "statusDatum", required = true) Date aStatusDatum,
			@RequestParam(value = "nodeType", required = true) BCnKundenauftragsbankNodeTyp aNodeType,
			@RequestParam(value = "idHaendler", required = false) Long aIdHaendler,
			@RequestParam(value = "idRegion", required = false) Long aIdRegion,
			@RequestParam(value = "idDistrikt", required = false) Long aIdDistrikt,
			@RequestParam(value = "idModellSet", required = false) Long aIdModellSet,
			@RequestParam(value = "modellSetWerk", required = false) Long aModellSetWerk
		 */

	/**
	 * @param aModelMap model map
	 * @param aDataFilter dataFilter
	 * @param aBindingResult binding result
	 * @throws Exception excepction
	 */
	@RequestMapping(value = "/readKundenauftragsbankFahrzeugeBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readKundenauftragsbankFahrzeugeBrowse(ModelMap aModelMap,
			@RequestParam(value = "filterObj") BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj
			,@Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		var browseView = this.kundenauftragsbankFacade.getKundenauftragsbankFahrzeugeBrowseView(aDataFilter, aFilterObj);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Read Haendler data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readKundenauftragsbankFahrzeugeBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readKundenauftragsbankFahrzeugeBrowseExport(ModelMap aModelMap,
			@RequestParam(value = "filterObj") BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj,
			@Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		String processId = this.kundenauftragsbankFacade.getKundenauftragsbankFahrzeugeBrowseExportAsyncProcess(aDataFilter, aFilterObj);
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
	@RequestMapping(value = "/readKundenauftragsbankFahrzeugeBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readKundenauftragsbankFahrzeugeBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@RequestParam(value = "filterObj") BCiKundenauftragsbankFahrzeugeFilterITO aFilterObj,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {

		BCnKundenauftragsbankFahrzeugeGridViewType viewType = BCnKundenauftragsbankFahrzeugeGridViewType.valueOf(aConfigCode);
		viewType = kundenauftragsbankFacade.modifyViewType(viewType);

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		//Remove certain columns for category
		if (!aFilterObj.getColumnTyp().equals(BCnKundenauftragsbankColumnTyp.VFW_IM_HAENDLERBESTAND)
				&& !aFilterObj.getColumnTyp().equals(BCnKundenauftragsbankColumnTyp.KUNDENAUFTRAGSBANK_TOTAL))
		{
			List<BCiGridConfigFieldOTO> fields = configuration.getFields();

			fields = fields.stream().filter(w-> !Arrays.stream(KUNDENAUFTRAGSBANK_FAHRZEUGE_GRID_ZULASSUNG_FIELD_ARRAY).anyMatch(k->k.equals(w.getName()))).collect(
					Collectors.toList());

 			((BCigdGridConfigurationOTO) configuration).setFields(fields);
		}

		if (aFilterObj.getColumnTyp().equals(BCnKundenauftragsbankColumnTyp.VFW_IM_HAENDLERBESTAND)
				|| aFilterObj.getColumnTyp().equals(BCnKundenauftragsbankColumnTyp.KUNDENAUFTRAGSBANK_TOTAL))
		{
			List<BCiGridConfigFieldOTO> fields = configuration.getFields();

			fields = fields.stream().filter(w-> !Arrays.stream(KUNDENAUFTRAGSBANK_FAHRZEUGE_GRID_STANDTAGE_FIELD_ARRAY).anyMatch(k->k.equals(w.getName()))).collect(
					Collectors.toList());

			((BCigdGridConfigurationOTO) configuration).setFields(fields);
		}

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	public static String[] KUNDENAUFTRAGSBANK_FAHRZEUGE_GRID_ZULASSUNG_FIELD_ARRAY = new String[] {
			 BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_DATUM,
			 BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_ERFASST_AM,
			 BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNGSTYP,
			 BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.ZULASSUNG_HDL_NR };

	public static String[] KUNDENAUFTRAGSBANK_FAHRZEUGE_GRID_STANDTAGE_FIELD_ARRAY = new String[] {
			BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.STANDTAGE_SEIT_FAKTURIERUNG,
			BCcgTOMetadata.KUNDENAUFTRAGSBANK_KUNDENAUFTRAGSBANK_FAHRZEUGE_BROWSE_VIEW_ITEM_OTO.STANDTAGE_SEIT_LIEFERUNG };

	/**
	 * Read Kundenauftragsbank data Report.
	 *
	 * @param aModelMap   map with output data
	 * @param aDate , date for which report is generated
	 * @param aIsWithModelSetWerk , date for which report is generated
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readKundenauftragsbankReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readKundenauftragsbankReport(
			ModelMap aModelMap,
			@RequestParam(value = "date", required = true) Date aDate,
			@RequestParam(value = "isWithModelSetWerk", required = true) Boolean aIsWithModelSetWerk
			)
			throws Exception {
		String processId = kundenauftragsbankFacade.createKundenauftragsbankReportAsync(aDate, aIsWithModelSetWerk);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//-------

	/**
	 * get portlet Basic info
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) {
		BCiKundenauftragsbankPortletBasicInfoOTO portletBasicInfo = this.kundenauftragsbankFacade.getPortletBasicInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletBasicInfo);
	}

	/**
	 * get portlet data
	 *
	 * @param aModelMap map with output data
	 * @param aFilteringEntity Entity of cOption
	 * @param aSecondComponentValue string value of dOption
	 */
	@RequestMapping(value = "/readPortletData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletData(
			ModelMap aModelMap,
			@RequestParam(value = "cOption") BCnKundenauftragsbankPortletFilteringEntity aFilteringEntity,
			@RequestParam(value = "dOption") String aSecondComponentValue) {
		BCiKundenauftragsbankPortletDataOTO portletData = this.kundenauftragsbankFacade.getPortletData(aFilteringEntity, aSecondComponentValue);
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}

	/**
	 * Gets districts
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readDistrikte" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readDistrikte(ModelMap aModelMap) {
		List<BCiDistriktOTO> distrikteList = this.kundenauftragsbankFacade.getDistriktList();
		getJsonSerializer().fillConvertedList(aModelMap, distrikteList);
	}

	/**
	 * Gets regions
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readRegionen" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readRegionen(ModelMap aModelMap) {
		List<BCiRegionOTO> regionenList = this.kundenauftragsbankFacade.getRegionList();
		getJsonSerializer().fillConvertedList(aModelMap, regionenList);
	}

	/**
	 * Read haendler list for portlet
	 *
	 * @param aModelMap map with output data
	 * @param aStringHaendler string of heandler
	 * @param aFilteringEntity Entity of cOption
	 */
	@RequestMapping(value = "/readHaendlerList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerList(
			ModelMap aModelMap,
			@RequestParam(value = "stringHaendler") String aStringHaendler,
			@RequestParam(value = "cOption") BCnKundenauftragsbankPortletFilteringEntity aFilteringEntity) {
		List<BCiHaendlerShortInfoOTO> haendlerList = this.kundenauftragsbankFacade.getHaendlerListByCriteria(aStringHaendler, aFilteringEntity);
		getJsonSerializer().fillConvertedList(aModelMap, haendlerList);
	}
}
