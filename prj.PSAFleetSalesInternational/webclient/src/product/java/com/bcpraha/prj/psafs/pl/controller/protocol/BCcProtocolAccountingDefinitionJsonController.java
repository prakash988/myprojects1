package com.bcpraha.prj.psafs.pl.controller.protocol;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAccountingDefinitionGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolAccountingDefinitionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdChangedProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdNewProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCcgdChangedSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCcgdNewSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2023 16:38
 */
@Controller
@RequestMapping(value = "/protocolAccountingDefinition")
public class BCcProtocolAccountingDefinitionJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	@Autowired
	private BCiProtocolAccountingDefinitionFacade protocolAccountingDefinitionFacade;

	/* Protocol accounting definition BROWSE */

	/**
	 * Read Protocol Type.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAccountingDefinitionBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolAccountingDefinitionBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolAccountingDefinitionBrowseViewOTO protocolAccountingDefinitionBrowseViewOTO = this.protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolAccountingDefinitionBrowseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAccountingDefinitionBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAccountingDefinitionBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolAccountingDefinitionGridViewType protocolAccountingDefinitionGridViewType = BCnProtocolAccountingDefinitionGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolAccountingDefinitionGridViewType);
		configuration = protocolAccountingDefinitionFacade.modifyProtocolAccountingDefinitionGridConfiguration(
				protocolAccountingDefinitionGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Type data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolAccountingDefinitionBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAccountingDefinitionBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available mandant names.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMandantListForFilter" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantListForFilter(
			ModelMap aModelMap) {

		List<BCnMandant> mandantList = this.protocolAccountingDefinitionFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
	}

	/**
	 * Read available Market names.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketNameListForFilter" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketNameListForFilter(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<String, String>> marketNameList = this.protocolAccountingDefinitionFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, marketNameList);
	}

	/**
	 * Generate protocol accounting definition data import template
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readProtocolAccountingDefinitionDataImportTemplate" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAccountingDefinitionDataImportTemplate(
			ModelMap aModelMap) {

		String processId = this.protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDataImportTemplateAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Import protocol accounting definition data
	 *
	 * @param aModelMap map with output data
	 * @param aDocumentId document id
	 */
	@RequestMapping(value = "/readImportProtocolAccountingDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readImportProtocolAccountingDefinitionData(
			ModelMap aModelMap,
			@RequestParam(value = "documentId", required = true) final BCcDataId aDocumentId) {

		String processId = this.protocolAccountingDefinitionFacade.getImportProtocolAccountingDefinitionDataAsyncProcess(aDocumentId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
	//DETAIL--------------------------------------------------------------------------------------------------------

	/**
	 * Gets detail.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAccountingDefinitionId aProtocolAccountingDefinitionId
	 */
	@RequestMapping(value = "/readProtocolAccountingDefinitionDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAccountingDefinitionDetail(ModelMap aModelMap, @RequestParam(value = "protocolAccountingDefinitionId") BCcDataId aProtocolAccountingDefinitionId) {
		BCiProtocolAccountingDefinitionDetailOTO detail = this.protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDetail(aProtocolAccountingDefinitionId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail for new.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoCodeId aPromoCodeId
	 * @param aSubSubChannelId aSubSubChannelId
	 * @param aSourceProtocolAccountingDefinitionId aSourceProtocolAccountingDefinitionId
	 */
	@RequestMapping(value = "/readProtocolAccountingDefinitionDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAccountingDefinitionDetailForNew(ModelMap aModelMap,
			@RequestParam(value = "promoCodeId") BCcDataId aPromoCodeId,
			@RequestParam(value = "subSubChannelId") BCcDataId aSubSubChannelId,
			@RequestParam(value = "sourceProtocolAccountingDefinitionId", required = false) BCcDataId aSourceProtocolAccountingDefinitionId) {
		BCiProtocolAccountingDefinitionDetailOTO detail = this.protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDetailForNew(aPromoCodeId, aSubSubChannelId, aSourceProtocolAccountingDefinitionId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Modify data.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedProtocolAccountingDefinitionITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyProtocolAccountingDefinition" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolAccountingDefinition(
			ModelMap aModelMap,
			@Valid BCcgdChangedProtocolAccountingDefinitionITO aChangedProtocolAccountingDefinitionITO,
			BindingResult aBindingResult) {

		this.protocolAccountingDefinitionFacade.modifyProtocolAccountingDefinition(aChangedProtocolAccountingDefinitionITO);
	}

	/**
	 * Create.
	 *
	 * @param aModelMap map with output data
	 * @param aNewProtocolAccountingDefinitionITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createProtocolAccountingDefinition" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProtocolAccountingDefinition(
			ModelMap aModelMap,
			@Valid BCcgdNewProtocolAccountingDefinitionITO aNewProtocolAccountingDefinitionITO,
			BindingResult aBindingResult) {

		BCcDataId Id = this.protocolAccountingDefinitionFacade.createProtocolAccountingDefinition(aNewProtocolAccountingDefinitionITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, Id);
	}

	/**
	 * Delete
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAccountingDefinitionId identifier
	 * @param aChangeTimeStamp change in time stamp
	 */
	@RequestMapping(value = "/deleteProtocolAccountingDefinition" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteProtocolAccountingDefinition(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAccountingDefinitionId") final BCcDataId aProtocolAccountingDefinitionId,
			@RequestParam(value = "changeTimeStamp") final Long aChangeTimeStamp) {

		this.protocolAccountingDefinitionFacade.deleteProtocolAccountingDefinition(aProtocolAccountingDefinitionId, aChangeTimeStamp);
	}

	/**
	 * Terminate
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAccountingDefinitionId identifier
	 * @param aChangeTimeStamp change in time stamp
	 */
	@RequestMapping(value = "/terminateProtocolAccountingDefinition" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void terminateProtocolAccountingDefinition(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAccountingDefinitionId") final BCcDataId aProtocolAccountingDefinitionId,
			@RequestParam(value = "changeTimeStamp") final Long aChangeTimeStamp) {

		this.protocolAccountingDefinitionFacade.terminateProtocolAccountingDefinition(aProtocolAccountingDefinitionId, aChangeTimeStamp);
	}

}
