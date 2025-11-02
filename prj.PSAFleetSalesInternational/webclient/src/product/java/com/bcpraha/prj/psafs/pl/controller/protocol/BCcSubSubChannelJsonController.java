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
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSubSubChannelGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiSubSubChannelFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCcgdChangedSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCcgdNewSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcSubSubChannelJsonController}
 * </p>
 * <p>
 * Description: Promo Code Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 30.09.2020 13:29
 */

@Controller
@RequestMapping(value = "/subSubChannel")
public class BCcSubSubChannelJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSubSubChannelFacade subSubChannelFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

//SubSubChannel browse grid

	/**
	 * Read browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSubSubChannelBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSubSubChannelBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiSubSubChannelBrowseViewOTO browseViewOTO = subSubChannelFacade.getSubSubChannelBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSubSubChannelBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSubSubChannelBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnSubSubChannelGridViewType gridViewType = BCnSubSubChannelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = subSubChannelFacade.modifySubSubChannelGridConfiguration(gridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readSubSubChannelBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSubSubChannelBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = subSubChannelFacade.getSubSubChannelBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.subSubChannelFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	// Detail

	/**
	 * Gets detail.
	 *
	 * @param aModelMap map with output data
	 * @param aSubSubChannelId SubSubChannelId
	 */
	@RequestMapping(value = "/readSubSubChannelDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSubSubChannelDetail(ModelMap aModelMap, @RequestParam(value = "subSubChannelId") BCcDataId aSubSubChannelId) {
		BCiSubSubChannelDetailOTO detail = this.subSubChannelFacade.getSubSubChannelDetail(aSubSubChannelId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail for new.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readSubSubChannelDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSubSubChannelDetailForNew(ModelMap aModelMap) {
		BCiSubSubChannelDetailOTO detail = this.subSubChannelFacade.getSubSubChannelDetailForNew();
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Modify data.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedSubSubChannelITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifySubSubChannel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifySubSubChannel(
			ModelMap aModelMap,
			@Valid BCcgdChangedSubSubChannelITO aChangedSubSubChannelITO,
			BindingResult aBindingResult) {

		this.subSubChannelFacade.modifySubSubChannel(aChangedSubSubChannelITO);
	}

	/**
	 * Create.
	 *
	 * @param aModelMap map with output data
	 * @param aNewSubSubChannelITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createSubSubChannel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createSubSubChannel(
			ModelMap aModelMap,
			@Valid BCcgdNewSubSubChannelITO aNewSubSubChannelITO,
			BindingResult aBindingResult) {

		BCcDataId promoCodeGroupId = this.subSubChannelFacade.createSubSubChannel(aNewSubSubChannelITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, promoCodeGroupId);
	}

	/**
	 * Delete
	 *
	 * @param aModelMap map with output data
	 * @param aSubSubChannelId identifier
	 * @param aChangeTimeStamp change in time stamp
	 */
	@RequestMapping(value = "/deleteSubSubChannel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteSubSubChannel(
			ModelMap aModelMap,
			@RequestParam(value = "subSubChannelId") final BCcDataId aSubSubChannelId,
			@RequestParam(value = "changeTimeStamp") final Long aChangeTimeStamp) {

		this.subSubChannelFacade.deleteSubSubChannel(aSubSubChannelId, aChangeTimeStamp);
	}

	/**
	 * Terminate
	 *
	 * @param aModelMap map with output data
	 * @param aSubSubChannelId identifier
	 * @param aChangeTimeStamp change in time stamp
	 */
	@RequestMapping(value = "/terminateSubSubChannel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void terminateSubSubChannel(
			ModelMap aModelMap,
			@RequestParam(value = "subSubChannelId") final BCcDataId aSubSubChannelId,
			@RequestParam(value = "changeTimeStamp") final Long aChangeTimeStamp) {

		this.subSubChannelFacade.terminateSubSubChannel(aSubSubChannelId, aChangeTimeStamp);
	}

	/**
	 * Read available Market List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> marketNameList = this.subSubChannelFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, marketNameList);
	}
}
