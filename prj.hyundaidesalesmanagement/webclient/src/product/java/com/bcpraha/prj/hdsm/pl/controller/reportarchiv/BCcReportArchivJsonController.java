package com.bcpraha.prj.hdsm.pl.controller.reportarchiv;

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
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnReportArchivGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.reportarchiv.BCiReportArchivFacade;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivOTO;
import com.bcpraha.prj.hdsm.common.to.reportarchiv.BCiReportArchivPortletOTO;

/**
 * <p>
 * Title: {@link BCcReportArchivJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vladislav.kostka
 * @date 24. 7. 2019 9:53
 */

@Controller
@RequestMapping(value = "/reportArchiv")
public class BCcReportArchivJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiReportArchivFacade reportArchivFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * @param aModelMap model map
	 * @param aDataFilter dataFilter
	 * @param aBindingResult binding result
	 * @throws Exception excepction
	 */
	@RequestMapping(value = "/readBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readReportArchivBrowse(ModelMap aModelMap, @Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {
		BCiReportArchivOTO reportArchivBrowseView = this.reportArchivFacade.getReportArchiveBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, reportArchivBrowseView);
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
		BCnReportArchivGridViewType viewType = BCnReportArchivGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		reportArchivFacade.modifyReportArchivGridConfiguration(viewType, configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Report Archive data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {
		String processId = this.reportArchivFacade.getReportArchivBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * get portlet Basic info
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) {
		BCiReportArchivPortletOTO portletBasicInfo = this.reportArchivFacade.getReportArchivPortletData();
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletBasicInfo);
	}

	/**
	 * Read Report Typ data.
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBrowseReportTyp" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseReportTyp(ModelMap aModelMap)
			throws Exception {
		List<BCiKeyValueOTO<String, String>> reportTypList = this.reportArchivFacade.getReportTyp();
		getJsonSerializer().fillConvertedList(aModelMap, reportTypList);
	}

	/**
	 * Read Rollen List data.
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBrowseRollenList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseRollenList(ModelMap aModelMap)
			throws Exception {
		List<BCiKeyValueOTO<String, String>> rollenList = this.reportArchivFacade.getRollenList();
		getJsonSerializer().fillConvertedList(aModelMap, rollenList);
	}

}
