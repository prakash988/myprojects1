package com.bcpraha.prj.psafs.pl.controller.protocol;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolHistoryJsonController}
 * </p>
 * <p>
 * Description: Json controller for protocol history tab
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 24.05.2021 16:37
 */
@Controller
@RequestMapping(value = "/protocolHistory")
public class BCcProtocolHistoryJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProtocolFacade protocolFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;
	/**
	 * Read Protocol browse.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId identifier of the protocol
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolHistoryBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolHistoryBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolHistoryBrowseViewOTO protocolBrowseHistoryViewOTO = this.protocolFacade.getProtocolHistoryBrowseView(aProtocolId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBrowseHistoryViewOTO);
	}

	/**
	 * Information for setting protocol browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId identifier of the protocol
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolHistoryBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolHistoryBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolHistoryGridViewType protocolGridViewType = BCnProtocolHistoryGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolGridViewType);
		configuration = protocolFacade.modifyProtocolHistoryGridConfiguration(aProtocolId, protocolGridViewType,configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Code data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId identifier of the protocol
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolHistoryBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolHistoryBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolFacade.getProtocolHistoryBrowseExportAsyncProcess(aProtocolId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
}
