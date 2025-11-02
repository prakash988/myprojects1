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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTypeFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdChangedProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdNewProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolTypeJsonController}
 * </p>
 * <p>
 * Description: Protocol Type Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 30.09.2020 13:36
 */
@Controller
@RequestMapping(value = "/protocolType")
public class BCcProtocolTypeJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProtocolTypeFacade protocolTypeFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read Protocol Type.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolTypeBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolTypeBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolTypeBrowseViewOTO protocolTypeBrowseViewOTO = this.protocolTypeFacade.getProtocolTypeBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolTypeBrowseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolTypeBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolTypeBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolTypeGridViewType protocolTypeGridViewType = BCnProtocolTypeGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolTypeGridViewType);
		configuration = protocolTypeFacade.modifyProtocolTypeGridConfiguration(protocolTypeGridViewType, configuration);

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

	@RequestMapping(value = "/readProtocolTypeBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolTypeBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolTypeFacade.getProtocolTypeBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.protocolTypeFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read AvailableFilterMandantList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableFilterMarketNameList = this.protocolTypeFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/* Protocol Type Detail */

	/**
	 * Read Protocol Detail.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolTypeId protocol id
	 */
	@RequestMapping(value = "/readProtocolTypeDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolTypeDetail(ModelMap aModelMap, @RequestParam("protocolTypeId") BCcDataId aProtocolTypeId) {
		BCiProtocolTypeDetailOTO protocolDetail = this.protocolTypeFacade.getProtocolTypeDetail(aProtocolTypeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolDetail);
	}

	/**
	 * Read Protocol Detail For New.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readProtocolTypeDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolTypeDetailForNew(ModelMap aModelMap) {
		BCiProtocolTypeDetailOTO protocolDetail = this.protocolTypeFacade.getProtocolTypeDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolDetail);
	}

	/**
	 * Create Protocol Detail.
	 *
	 * @param aModelMap map with output data
	 * @param aNewProtocolTypeITO new protocol
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createProtocolType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProtocolType(ModelMap aModelMap, @Valid BCcgdNewProtocolTypeITO aNewProtocolTypeITO, BindingResult aBindingResult) {
		BCcDataId newProtocolId = this.protocolTypeFacade.createProtocolType(aNewProtocolTypeITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, newProtocolId);
	}

	/**
	 * Modify Protocol Detail.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedProtocolTypeITO modified protocol
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateProtocolType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateProtocolType(
			ModelMap aModelMap,
			@Valid BCcgdChangedProtocolTypeITO aChangedProtocolTypeITO,
			BindingResult aBindingResult) {
		this.protocolTypeFacade.modifyProtocolType(aChangedProtocolTypeITO);
	}

	/**
	 * Delete Protocol Detail.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolTypeId id of protocol to delete
	 * @param aChangeTimestamp timestamp
	 */
	@RequestMapping(value = "/deleteProtocolType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteProtocolType(
			ModelMap aModelMap,
			@RequestParam(value = "protocolTypeId") BCcDataId aProtocolTypeId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		this.protocolTypeFacade.deleteProtocolType(aProtocolTypeId, aChangeTimestamp);
	}

	/**
	 * Gets available protocol sales types for given protocol level
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolLevel the protocol level
	 */
	@RequestMapping(value = "/readAvailableProtocolSalesTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolSalesTypeList(ModelMap aModelMap, @RequestParam(value = "protocolLevel") BCnProtocolLevel aProtocolLevel) {
		List<BCnProtocolSalesType> protocolLevelList = this.protocolTypeFacade.getAvailableProtocolSalesTypeList(aProtocolLevel);

		getJsonSerializer().fillConvertedList(aModelMap, protocolLevelList);
	}

	/**
	 * Read Market List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> marketList = this.protocolTypeFacade.getAvailableMarketList();

		getJsonSerializer().fillConvertedList(aModelMap, marketList);
	}

	/**
	 * Read Mandant List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId marked id
	 */
	@RequestMapping(value = "/readMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readMarketList(ModelMap aModelMap, @RequestParam(value = "marketId") BCcDataId aMarketId) {
		List<BCiMandantKeyValueOTO> mandantList = this.protocolTypeFacade.getAvailableMandantList(aMarketId);

		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
	}


	/**
	 * Read Available Market List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketNameList = this.protocolTypeFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, availableMarketNameList);
	}

	/**
	 * Read available Mandant List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market Id
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId) {

		List<BCiMandantKeyValueOTO> mandantList = this.protocolTypeFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
	}
}
