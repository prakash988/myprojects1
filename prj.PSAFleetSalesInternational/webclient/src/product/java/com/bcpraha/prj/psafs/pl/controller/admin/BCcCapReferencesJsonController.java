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
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCapReferenceGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCapReferenceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCapReferenceDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCapReferencesJsonController}
 * </p>
 * <p>
 * Description: Controller for cap references
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 14.02.2022 15:42
 */
@Controller
@RequestMapping(value = "/capReferences")
public class BCcCapReferencesJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCarModelFacade carModelFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read Cap References browse.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCapReferenceBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCapReferenceBrowseView(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiCapReferenceBrowseViewOTO browseView = carModelFacade.getCapReferenceBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting protocol car model grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCapReferenceBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCapReferencesBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCapReferenceGridViewType capReferenceGridViewType = BCnCapReferenceGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(capReferenceGridViewType);
		configuration = carModelFacade.modifyCapReferenceGridConfiguration(
				capReferenceGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Cap Reference Browse View Export
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readCapReferenceBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCapReferenceBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = carModelFacade.getCapReferenceBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read AvailableFilterMarketNameListForCapReference
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameListForCapReference" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterMarketNameListForCapReference(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = carModelFacade.getAvailableFilterMarketNameListForCapReference();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read AvailableFilterMandantListForCapReference
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantListForCapReference" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterMandantListForCapReference(ModelMap aModelMap) {
		List<BCnMandant> availableFilter = carModelFacade.getAvailableFilterMandantListForCapReference();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilter);
	}

	/**
	 * Gets the cap reference detail
	 *
	 * @param aModelMap map with output data
	 * @param aExternalCarModelVersionId the identifier of version
	 */
	@RequestMapping(value = "/readCapReferenceDetailData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCapReferenceDetailData(
			ModelMap aModelMap,
			@RequestParam(value = "externalCarModelVersionId", required = false) BCcDataId aExternalCarModelVersionId) {

		BCiCapReferenceDetailOTO data = carModelFacade.getCapReferenceDetail(aExternalCarModelVersionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}
}
