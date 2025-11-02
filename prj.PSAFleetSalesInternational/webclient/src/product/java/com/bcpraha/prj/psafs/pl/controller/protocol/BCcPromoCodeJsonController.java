package com.bcpraha.prj.psafs.pl.controller.protocol;

import java.util.Collections;
import java.util.List;
import java.util.Date;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiPromoCodeFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdChangedPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdChangedPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdNewPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdNewPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeSubSubChannelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcPromoCodeJsonController}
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
@RequestMapping(value = "/promoCode")
public class BCcPromoCodeJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPromoCodeFacade promoCodeFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	//Promo Code Group Browse

	/**
	 * Read Promo code.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoCodeGroupBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoCodeGroupBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiPromoCodeGroupBrowseViewOTO promoCodeGroupBrowseViewOTO = this.promoCodeFacade.getPromoCodeGroupBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, promoCodeGroupBrowseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoCodeGroupBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoCodeGroupBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnPromoCodeGroupGridViewType promoCodeGroupGridViewType = BCnPromoCodeGroupGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(promoCodeGroupGridViewType);
		configuration = promoCodeFacade.modifyPromoCodeGroupGridConfiguration(promoCodeGroupGridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Promo Code Group data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readPromoCodeGroupBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoCodeGroupBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = promoCodeFacade.getPromoCodeGroupBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.promoCodeFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read AvailableFilterMandantList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableFilterMarketNameList = this.promoCodeFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	// Promo code Group detail

	/**
	 * Gets promo Code Group as template for a creation.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoCodeGroupId identifier of the customer
	 */
	@RequestMapping(value = "/readPromoCodeGroupDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoCodeGroupDetail(ModelMap aModelMap, @RequestParam(value = "promoCodeGroupId") BCcDataId aPromoCodeGroupId) {

		BCiPromoCodeGroupDetailOTO promoCodeTemplate = this.promoCodeFacade.getPromoCodeGroupDetail(aPromoCodeGroupId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, promoCodeTemplate);
	}

	/**
	 * Update promo code group by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedPromoCodeGroupITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePromoCodeGroup" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updatePromoCodeGroup(
			ModelMap aModelMap,
			@Valid BCcgdChangedPromoCodeGroupITO aChangedPromoCodeGroupITO,
			BindingResult aBindingResult) {

		this.promoCodeFacade.modifyPromoCodeGroup(aChangedPromoCodeGroupITO);
	}

	/**
	 * Create promo code group.
	 *
	 * @param aModelMap map with output data
	 * @param aNewPromoCodeGroupITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createPromoCodeGroup" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createPromoCodeGroup(
			ModelMap aModelMap,
			@Valid BCcgdNewPromoCodeGroupITO aNewPromoCodeGroupITO,
			BindingResult aBindingResult) {

		BCcDataId promoCodeGroupId = this.promoCodeFacade.createPromoCodeGroup(aNewPromoCodeGroupITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, promoCodeGroupId);
	}

	/**
	 * Delete promo code group
	 *
	 * @param aModelMap map with output data
	 * @param aPromoCodeGroupId identifier of the promo code
	 * @param aChangeTimeStamp change in time stamp
	 */
	@RequestMapping(value = "/deletePromoCodeGroup" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deletePromoCodeGroup(
			ModelMap aModelMap,
			@RequestParam(value = "promoCodeGroupId") final BCcDataId aPromoCodeGroupId,
			@RequestParam(value = "changeTimeStamp") final Long aChangeTimeStamp) {

		this.promoCodeFacade.deletePromoCodeGroup(aPromoCodeGroupId, aChangeTimeStamp);
	}

	/**
	 * Read Promo code.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoCodeBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoCodeBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiPromoCodeBrowseViewOTO promoCodeBrowseViewOTO = this.promoCodeFacade.getPromoCodeBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, promoCodeBrowseViewOTO);
	}

	/**
	 * Information for setting promo code browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoCodeBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoCodeBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnPromoCodeGridViewType promoCodeGridViewType = BCnPromoCodeGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(promoCodeGridViewType);
		configuration = promoCodeFacade.modifyPromoCodeGridConfiguration(promoCodeGridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Promo Code data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readPromoCodeBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoCodeBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = promoCodeFacade.getPromoCodeBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read Promo Code detail data.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoCodeId the identifier of the promo code
	 */

	@RequestMapping(value = "/readPromoCodeDetailData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoCodeDetailData(
			ModelMap aModelMap,
			@RequestParam(value = "promoCodeId") BCcDataId aPromoCodeId) {

		BCiPromoCodeDetailOTO promoCodeDetailOTO = promoCodeFacade.getPromoCodeDetail(aPromoCodeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, promoCodeDetailOTO);
	}

	/**
	 * Read Promo Code detail data.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoCodeId the identifier of the promo code
	 */

	@RequestMapping(value = "/readPromoCodeHistory" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoCodeHistoryList(
			ModelMap aModelMap,
			@RequestParam(value = "promoCodeId") BCcDataId aPromoCodeId) {

		List<BCiPromoCodeHistoryItemOTO> promoCodeHistoryList = promoCodeFacade.getPromoCodeHistoryList(aPromoCodeId);
		getJsonSerializer().fillConvertedList(aModelMap, promoCodeHistoryList);
	}

	/**
	 * Read available Market List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> marketNameList = this.promoCodeFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, marketNameList);
	}

	/**
	 * Read available Market List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market Id
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId) {

		List<BCiMandantKeyValueOTO> mandantList = this.promoCodeFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
	}

	/**
	 * Read available Promo code group List.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoCodeId promo code Id
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readAvailablePromoCodeGroupList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePromoCodeGroupList(
			ModelMap aModelMap,
			@RequestParam(value = "promoCodeId",required = false) BCcDataId aPromoCodeId,
			@RequestParam(value = "searchPattern",required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> promoCodeGroupList = this.promoCodeFacade.getAvailablePromoCodeGroupList(aPromoCodeId, null);
		getJsonSerializer().fillConvertedList(aModelMap, promoCodeGroupList);
	}

	/**
	 * Read available Market List.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoCodeId promo code Id
	 * @param aChangeTimestamp Change time stamp
	 */
	@RequestMapping(value = "/deletePromoCode" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deletePromoCode(
			ModelMap aModelMap,
			@RequestParam(value = "promoCodeId") BCcDataId aPromoCodeId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		this.promoCodeFacade.deletePromoCode(aPromoCodeId, aChangeTimestamp);
	}

	/**
	 * modify promo code
	 *
	 * @param aModelMap map with output data
	 * @param aChangedPromoCodeITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyPromoCode" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyPromoCode(
			ModelMap aModelMap,
			@Valid BCcgdChangedPromoCodeITO aChangedPromoCodeITO,
			BindingResult aBindingResult) {

		this.promoCodeFacade.modifyPromoCode(aChangedPromoCodeITO);
	}

	/**
	 * Read Promo Code detail data for new.
	 *
	 * @param aModelMap map with output data
	 */

	@RequestMapping(value = "/readPromoCodeDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoCodeDetailForNew(
			ModelMap aModelMap) {

		BCiPromoCodeDetailOTO promoCodeDetailOTO = promoCodeFacade.getPromoCodeDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, promoCodeDetailOTO);
	}

	/**
	 * Create promo code.
	 *
	 * @param aModelMap map with output data
	 * @param aNewPromoCodeITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createPromoCode" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createPromoCode(
			ModelMap aModelMap,
			@Valid BCcgdNewPromoCodeITO aNewPromoCodeITO,
			BindingResult aBindingResult) {

		BCcDataId promoCodeId = this.promoCodeFacade.createPromoCode(aNewPromoCodeITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, promoCodeId);
	}

	/**
	 * Read available List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId aMarketId
	 * @param aPromoCodeId promo code Id
	 * @param aValidSince aValidSince
	 * @param aValidUntil aValidUntil
	 */
	@RequestMapping(value = "/readAvailableSubSubChannelList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableSubSubChannelList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "promoCodeId", required = false) BCcDataId aPromoCodeId,
			@RequestParam(value = "validSince") Date aValidSince,
			@RequestParam(value = "validUntil") Date aValidUntil) {

		List<BCiPromoCodeSubSubChannelOTO> list = this.promoCodeFacade.getAvailableSubSubChannelList(aMarketId, aPromoCodeId, aValidSince, aValidUntil);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Validate customer contract condition data
	 *
	 * @param aModelMap model map
	 * @param aMarketId aMarketId
	 * @param aMandantId aMandantId
	 * @param aPromoCodeId aPromoCodeId
	 * @param aValidSince aValidSince
	 * @param aValidUntil aValidUntil
	 * @param aSubSubChannelIdList aSubSubChannelIdList
	 * @param aPromoCode aPromoCode
	 */
	@RequestMapping(value = "/validatePromoCodeAttributes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validatePromoCodeAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId,
			@RequestParam(value = "promoCodeId", required = false) BCcDataId aPromoCodeId,
			@RequestParam(value = "promoCode", required = false) String aPromoCode,
			@RequestParam(value = "validSince", required = false) Date aValidSince,
			@RequestParam(value = "validUntil", required = false) Date aValidUntil,
			@RequestParam(value = "subSubChannelIdList", required = false) List<BCcDataId> aSubSubChannelIdList) {

		BCiPromoCodeValidationResultOTO result = promoCodeFacade.validatePromoCodeAttributes(aMarketId, aMandantId, aPromoCodeId, aPromoCode, aValidSince, aValidUntil, aSubSubChannelIdList);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}
}
