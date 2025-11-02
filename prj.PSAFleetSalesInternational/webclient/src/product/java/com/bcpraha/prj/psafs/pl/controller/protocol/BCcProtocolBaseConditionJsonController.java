package com.bcpraha.prj.psafs.pl.controller.protocol;

import java.math.BigDecimal;
import java.util.Date;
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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionCarModelVersionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolBaseConditionOptionGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolBaseConditionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCiProtocolBehaviorInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdChangedProtocolBaseConditionBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdNewProtocolBaseConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionOptionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCnProtocolBaseConditionSplitType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiProtocolBaseConditionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionJsonController}
 * </p>
 * <p>
 * Description: Protocol Base Condition Json Controller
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
@RequestMapping(value = "/protocolBaseCondition")
public class BCcProtocolBaseConditionJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProtocolBaseConditionFacade protocolBaseConditionFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* Protocol base condition BROWSE */

	/**
	 * Read Protocol Type.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBaseConditionBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseConditionBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolBaseConditionBrowseViewOTO protocolBaseConditionBrowseViewOTO = this.protocolBaseConditionFacade.getProtocolBaseConditionBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBaseConditionBrowseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBaseConditionBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolBaseConditionBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolBaseConditionGridViewType protocolBaseConditionGridViewType = BCnProtocolBaseConditionGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolBaseConditionGridViewType);
		configuration = protocolBaseConditionFacade.modifyProtocolBaseConditionGridConfiguration(
				protocolBaseConditionGridViewType,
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

	@RequestMapping(value = "/readProtocolBaseConditionBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseConditionBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolBaseConditionFacade.getProtocolBaseConditionBrowseExportAsyncProcess(aDataFilter);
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

		List<BCnMandant> mandantList = this.protocolBaseConditionFacade.getAvailableFilterMandantList();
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

		List<BCiKeyValueOTO<String, String>> marketNameList = this.protocolBaseConditionFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, marketNameList);
	}

	// PROTOCOL BASE CONDITION DETAIL ---------------------------------------------------------------------------------------------------------------------

	/**
	 * Gets protocol base condition detail.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId data ID identifying a required protocol base condition
	 */
	@RequestMapping(value = "/readProtocolBaseConditionDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseConditionDetail(
			ModelMap aModelMap,
			@RequestParam("protocolBaseConditionId") BCcDataId aProtocolBaseConditionId) {
		BCiProtocolBaseConditionDetailOTO protocolBaseConditionDetail = this.protocolBaseConditionFacade.getProtocolBaseConditionDetail(
				aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBaseConditionDetail);
	}

	/**
	 * Gets protocol base condition detail.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId data ID identifying a required protocol base condition
	 * @param aProtocolBaseConditionSplitType protocol Base Condition Split Type value
	 */
	@RequestMapping(value = "/readProtocolBaseConditionDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseConditionDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "protocolBaseConditionSplitType", required = false) BCnProtocolBaseConditionSplitType aProtocolBaseConditionSplitType) {

		BCiProtocolBaseConditionDetailOTO protocolBaseConditionDetail = this.protocolBaseConditionFacade.getProtocolBaseConditionDetailForNew(
				aProtocolBaseConditionId,
				aProtocolBaseConditionSplitType);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBaseConditionDetail);
	}

	/**
	 * Gets protocol base condition base data detail.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId data ID identifying a required protocol base condition
	 */
	@RequestMapping(value = "/readProtocolBaseConditionBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseConditionBaseData(
			ModelMap aModelMap,
			@RequestParam("protocolBaseConditionId") BCcDataId aProtocolBaseConditionId) {
		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionDetail = this.protocolBaseConditionFacade.getProtocolBaseConditionBaseData(
				aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBaseConditionDetail);
	}

	/**
	 * Gets protocol base condition base data detail.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId data ID identifying a required protocol base condition
	 * @param aProtocolBaseConditionSplitType protocol Base Condition Split Type value
	 */
	@RequestMapping(value = "/readProtocolBaseConditionBaseDataForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseConditionBaseDataForNew(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "protocolBaseConditionSplitType", required = false) BCnProtocolBaseConditionSplitType aProtocolBaseConditionSplitType) {
		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionDetail = this.protocolBaseConditionFacade.getProtocolBaseConditionBaseDataForNew(
				aProtocolBaseConditionId,
				aProtocolBaseConditionSplitType);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBaseConditionDetail);
	}

	/**
	 * Read available Protocol type List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market Id
	 * @param aMandantId market Id
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aSearchPattern market Id
	 */
	@RequestMapping(value = "/readAvailableProtocolTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId,
			@RequestParam(value = "protocolBaseConditionId",required = false) BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "searchPattern",required = false) String aSearchPattern) {

		List<BCiProtocolTypeKeyValueOTO> protocolTypeList = this.protocolBaseConditionFacade.getAvailableProtocolTypeList(
				aMarketId,
				aMandantId,
				aProtocolBaseConditionId,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, protocolTypeList);
	}

	/**
	 * Read available Car Model Set List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolTypeId Protocol Type Id
	 * @param aValidSince Date
	 * @param aValidUntil Date
	 */
	@RequestMapping(value = "/readAvailableCarModelSetList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelSetList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId",required = false) BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "protocolTypeId") BCcDataId aProtocolTypeId,
			@RequestParam(value = "validSince") Date aValidSince,
			@RequestParam(value = "validUntil") Date aValidUntil) {

		List<BCiKeyValueOTO<BCcDataId, String>> protocolTypeList = this.protocolBaseConditionFacade.getAvailableCarModelSetList(
				aProtocolBaseConditionId,
				aProtocolTypeId,
				aValidSince,
				aValidUntil);
		getJsonSerializer().fillConvertedList(aModelMap, protocolTypeList);
	}

	/**
	 * Read available Car Model Set List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId Market Id
	 * @param aMandantId Mandant Id
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aValidSince Date
	 * @param aValidUntil Date
	 */
	@RequestMapping(value = "/readAvailablePromoCodeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePromoCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId,
			@RequestParam(value = "protocolBaseConditionId",required = false) BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "validSince") Date aValidSince,
			@RequestParam(value = "validUntil") Date aValidUntil) {

		List<BCiKeyValueOTO<BCcDataId, String>> promoCodeList = this.protocolBaseConditionFacade.getAvailablePromoCodeList(
				aMarketId,
				aMandantId,
				aProtocolBaseConditionId,
				aValidSince,
				aValidUntil
		);
		getJsonSerializer().fillConvertedList(aModelMap, promoCodeList);
	}

	/**
	 * Read available Car Model Set List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId Market Id
	 * @param aSearchPattern Search pattern
	 * @param aExcludedCustomerIdList excluded customer id list
	 */
	@RequestMapping(value = "/readAvailableProtocolBaseConditionLeaserList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolBaseConditionLeaserList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "query",required = false) String aSearchPattern,
			@RequestParam(value = "excludedCustomerIdList",required = false) List<BCcDataId> aExcludedCustomerIdList) {

		List<BCiProtocolBaseConditionLeaserItemOTO> list = this.protocolBaseConditionFacade.getAvailableProtocolBaseConditionLeaserList(
				aMarketId,
				aSearchPattern,
				aExcludedCustomerIdList
		);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Protocol base condition template download.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId car model id
	 */
	@RequestMapping(value = "/getProtocolBaseConditionTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getProtocolBaseConditionTemplate(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId) {

		BCcDataId processId = this.protocolBaseConditionFacade.getProtocolBaseConditionTemplate(aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, processId);
	}

	/**
	 * Save protocol's base condition.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedProtocolBaseConditionITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyProtocolBaseCondition" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolBaseCondition(
			ModelMap aModelMap,
			@Valid BCcgdChangedProtocolBaseConditionBaseDataITO aChangedProtocolBaseConditionITO,
			BindingResult aBindingResult) {

		this.protocolBaseConditionFacade.modifyProtocolBaseConditionBaseData(aChangedProtocolBaseConditionITO);
	}

	/**
	 * Create new protocol base condition.
	 *
	 * @param aModelMap model map to fill in
	 * @param aNewProtocolBaseConditionITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createProtocolBaseCondition" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProtocolBaseCondition(
			ModelMap aModelMap,
			@Valid BCcgdNewProtocolBaseConditionITO aNewProtocolBaseConditionITO,
			BindingResult aBindingResult) {

		BCcDataId baseConditionId = this.protocolBaseConditionFacade.createProtocolBaseCondition(aNewProtocolBaseConditionITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, baseConditionId);
	}

	/**
	 * Validate protocol's base condition.
	 *
	 * @param aModelMap model map to fill in
	 * @param aMarketId The identifier of the market
	 * @param aMandantId The identifier of the mandant
	 * @param aProtocolBaseConditionId The identifier of the protocol base condition (<code>null</code> if the
	 * 		new protocol base condition is being created)
	 * @param aValidSince Valid since date
	 * @param aValidUntil Valid until date
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aDefaultPromoCodeList the list of default promo code identifiers
	 * @param aAvailablePromoCodeList the list of available promo code identifiers
	 * @param aLeaserIdList aLeaserIdList
	 * @param aCarModelSetId the identifier of the car model set
	 * @param aTcoUsageType aTcoUsageType
	 * @param aTcoCodeList aTcoCodeList
	 * @param aCcbUsageType aCcbUsageType
	 * @param aCashCcbCodeList aCashCcbCodeList
	 * @param aLeaserCcbCodeList aLeaserCcbCodeList
	 * @param aCcbCode aCcbCode
	 * @param aSourceProtocolBaseConditionId the identifier of the source protocol base condition
	 */
	@RequestMapping(value = "/validateProtocolBaseCondition" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateProtocolBaseCondition(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "validSince") Date aValidSince,
			@RequestParam(value = "validUntil") Date aValidUntil,
			@RequestParam(value = "protocolTypeId", required = false) BCcDataId aProtocolTypeId,
			@RequestParam(value = "defaultPromoCodeList", required = false) List<BCcDataId> aDefaultPromoCodeList,
			@RequestParam(value = "availablePromoCodeList", required = false) List<BCcDataId> aAvailablePromoCodeList,
			@RequestParam(value = "protocolBaseConditionLeaserIdList", required = false) List<BCcDataId> aLeaserIdList,
			@RequestParam(value = "carModelSetId", required = false) BCcDataId aCarModelSetId,
			@RequestParam(value = "tcoUsageType", required = false) BCnProtocolBaseConditionTcoUsageType aTcoUsageType,
			@RequestParam(value = "tcoCodeList", required = false) List<String> aTcoCodeList,
			@RequestParam(value = "ccbUsageType", required = false) BCnProtocolBaseConditionCcbUsageType aCcbUsageType,
			@RequestParam(value = "cashCcbCodeList", required = false) List<String> aCashCcbCodeList,
			@RequestParam(value = "leaserCcbCodeList", required = false) List<String> aLeaserCcbCodeList,
			@RequestParam(value = "ccbCode", required = false) String aCcbCode,
			@RequestParam(value = "sourceProtocolBaseConditionId", required = false) BCcDataId aSourceProtocolBaseConditionId) {

		BCiProtocolBaseConditionValidationResultOTO validationResult = this.protocolBaseConditionFacade.validateProtocolBaseConditionAttributes(
				aMarketId,
				aMandantId,
				aProtocolBaseConditionId,
				aValidSince,
				aValidUntil,
				aProtocolTypeId,
				aDefaultPromoCodeList,
				aAvailablePromoCodeList,
				aCarModelSetId,
				aLeaserIdList,
				aTcoUsageType,
				aTcoCodeList,
				aCcbUsageType,
				aCashCcbCodeList,
				aLeaserCcbCodeList,
				aSourceProtocolBaseConditionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, validationResult);
	}

	/**
	 * Delete protocol base condition.
	 *
	 * @param aModelMap model map to fill in
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aChangeTimestamp the change timestamp
	 */
	@RequestMapping(value = "/deleteProtocolBaseCondition" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteProtocolBaseCondition(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		this.protocolBaseConditionFacade.deleteProtocolBaseCondition(aProtocolBaseConditionId, aChangeTimestamp);
	}

	/**
	 * Upload protocol base condition.
	 *
	 * @param aModelMap model map to fill in
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aDocumentId the the identifier of the document
	 * @param aChangeTimestamp the change timestamp
	 */
	@RequestMapping(value = "/uploadProtocolBaseConditionData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void uploadProtocolBaseConditionData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "documentId") BCcDataId aDocumentId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		this.protocolBaseConditionFacade.uploadProtocolBaseConditionData(aProtocolBaseConditionId, aDocumentId, aChangeTimestamp);
	}

	/**
	 * Read Protocol Base condition export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId filter with given fields
	 */

	@RequestMapping(value = "/getProtocolBaseConditionDataExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getProtocolBaseConditionDataExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId) {

		BCcDataId processId = protocolBaseConditionFacade.getProtocolBaseConditionDataExport(aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, processId);
	}

	/**
	 * Get Protocol BehaviorInfo.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolTypeId map with output data
	 */
	@RequestMapping(value = "/readProtocolBehaviorInfo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBehaviorInfo(
			ModelMap aModelMap,
			@RequestParam(value = "protocolTypeId") BCcDataId aProtocolTypeId) {
		BCiProtocolBehaviorInfoOTO protocolBehavior = this.protocolBaseConditionFacade.getProtocolBehaviorInfo(aProtocolTypeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBehavior);
	}

	/**
	 * Gets Protocol Base Condition History list
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId the protocol base condition id
	 */
	@RequestMapping(value = "/readProtocolBaseConditionHistoryBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseConditionHistoryBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId) {

		List<BCiProtocolBaseConditionHistoryItemOTO> baseConditionHistoryList = protocolBaseConditionFacade.getProtocolBaseConditionHistoryList(
				aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedList(aModelMap, baseConditionHistoryList);
	}

	// PROTOCOL BASE CONDITION STATE MODIFICATION ------------------------------------------------------------------------------------------------------------

	/**
	 * Gets Available Protocol Base Condition State List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId data ID identifying a required protocol base condition
	 */
	@RequestMapping(value = "/readAvailableProtocolBaseConditionStateList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolBaseConditionStateList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId",required = false) BCcDataId aProtocolBaseConditionId) {
		List<com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState> list = this.protocolBaseConditionFacade.getAvailableProtocolBaseConditionStateList(
				aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Modify Protocol Base Condition State
	 *
	 * @param aModelMap model map to fill in
	 * @param aProtocolBaseConditionId Protocol Base Condition Id
	 * @param aProtocolBaseConditionState Protocol Base Condition State
	 * @param aChangeTimeStamp Change Time Stamp
	 * @param aConfirmedMessageCodeList aConfirmedMessageCodeList
	 */
	@RequestMapping(value = "/modifyProtocolBaseConditionState" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolBaseConditionState(
			ModelMap aModelMap,
			@RequestParam("protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam("protocolBaseConditionState") BCnProtocolBaseConditionState aProtocolBaseConditionState,
			@RequestParam("changeTimeStamp") Long aChangeTimeStamp,
			@RequestParam(value = "confirmedMessageCodeList", required = false) List<String> aConfirmedMessageCodeList) {

		BCiProcessAwareModificationResultOTO result = this.protocolBaseConditionFacade.modifyProtocolBaseConditionState(
				aProtocolBaseConditionId,
				aProtocolBaseConditionState,
				aChangeTimeStamp,
				aConfirmedMessageCodeList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	// PROTOCOL BASE CONDITION CAR MODEL ---------------------------------------------------------------------------------------------------------------------

	/**
	 * Read Browse view.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId protocol Base Condition Id
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBaseConditionCarModelBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseConditionCarModelBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolBaseConditionCarModelBrowseViewOTO browseViewOTO = this.protocolBaseConditionFacade.getProtocolBaseConditionCarModelBrowseView(
				aProtocolBaseConditionId,
				aTransactionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId protocol Base Condition Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBaseConditionCarModelBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolBaseConditionCarModelBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolBaseConditionCarModelGridViewType gridViewType = BCnProtocolBaseConditionCarModelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelGridConfiguration(
				aProtocolBaseConditionId,
				gridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Type data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId protocol Base Condition Id
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolBaseConditionCarModelBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolBaseConditionCarModelBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolBaseConditionFacade.getProtocolBaseConditionCarModelBrowseExportAsyncProcess(
				aProtocolBaseConditionId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Start Protocol Base Condition Car Model Transaction.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId protocol Base Condition Id
	 */
	@RequestMapping(value = "/startProtocolBaseConditionCarModelTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startProtocolBaseConditionCarModelTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId) {

		BCiStartTransactionResultOTO result = protocolBaseConditionFacade.startProtocolBaseConditionCarModelTransaction(
				aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Rollback Protocol Base Condition Car Model Transaction.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId protocol Base Condition Id
	 * @param aTransactionId transaction Id
	 */
	@RequestMapping(value = "/rollbackProtocolBaseConditionCarModelTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackProtocolBaseConditionCarModelTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolBaseConditionFacade.rollbackProtocolBaseConditionCarModelTransaction(
				aProtocolBaseConditionId, aTransactionId);
	}

	/**
	 * Commit Protocol Base Condition Car Model Transaction.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId protocol Base Condition Id
	 * @param aTransactionId transaction Id
	 */
	@RequestMapping(value = "/commitProtocolBaseConditionCarModelTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void commitProtocolBaseConditionCarModelTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolBaseConditionFacade.commitProtocolBaseConditionCarModelTransaction(
				aProtocolBaseConditionId, aTransactionId);
	}

	/**
	 * Modify Protocol Base Condition Car Model Default Discount
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionCarModelId Protocol Base Condition Car Model Id
	 * @param aTransactionId Transaction Id
	 * @param aChangeTimestamp Change Timestamp
	 * @param aDefaultDiscount default Discount
	 */
	@RequestMapping(value = "/modifyProtocolBaseConditionCarModelDefaultDiscount" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolBaseConditionCarModelDefaultDiscount(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionCarModelId") BCcDataId aProtocolBaseConditionCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "changeTimestamp",required = false) Long aChangeTimestamp,
			@RequestParam(value = "defaultDiscount",required = false) BigDecimal aDefaultDiscount) {

		BCiProtocolBaseConditionCarModelModificationResultOTO result = protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelDefaultDiscount(
				aProtocolBaseConditionCarModelId, aTransactionId, aDefaultDiscount, aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Protocol Base Condition Car Model Default Dealer Rest Margin
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionCarModelId Protocol Base Condition Car Model Id
	 * @param aTransactionId Transaction Id
	 * @param aChangeTimestamp Change Timestamp
	 * @param aDefaultDealerRestMargin Default Dealer Rest Margin
	 */
	@RequestMapping(value = "/modifyProtocolBaseConditionCarModelDefaultDealerRestMargin" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolBaseConditionCarModelDefaultDealerRestMargin(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionCarModelId") BCcDataId aProtocolBaseConditionCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "changeTimestamp",required = false) Long aChangeTimestamp,
			@RequestParam(value = "defaultDealerRestMargin",required = false) BigDecimal aDefaultDealerRestMargin) {

		BCiProtocolBaseConditionCarModelModificationResultOTO result = protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelDefaultDealerRestMargin(
				aProtocolBaseConditionCarModelId, aTransactionId, aDefaultDealerRestMargin, aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Protocol Base Condition Car Model Default Dealer Rest Margin Amount
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionCarModelId Protocol Base Condition Car Model Id
	 * @param aTransactionId Transaction Id
	 * @param aChangeTimestamp Change Timestamp
	 * @param aDefaultDealerRestMarginAmount Default Dealer Rest Margin Amount
	 */
	@RequestMapping(value = "/modifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionCarModelId") BCcDataId aProtocolBaseConditionCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "changeTimestamp",required = false) Long aChangeTimestamp,
			@RequestParam(value = "defaultDealerRestMarginAmount",required = false) BigDecimal aDefaultDealerRestMarginAmount) {

		BCiProtocolBaseConditionCarModelModificationResultOTO result = protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount(
				aProtocolBaseConditionCarModelId, aTransactionId, aDefaultDealerRestMarginAmount, aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read Available Car Model List
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId Protocol Base Condition Id
	 * @param aTransactionId Transaction Id
	 * @param aSearchPattern query
	 */
	@RequestMapping(value = "/readAvailableCarModelList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "query",required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = protocolBaseConditionFacade.getAvailableCarModelList(
				aProtocolBaseConditionId,
				aTransactionId,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Adds new car model to the base condition (model set)
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId Protocol Base Condition Id
	 * @param aCarModelId the identifier of the new car model
	 * @param aTransactionId Transaction Id
	 */
	@RequestMapping(value = "/addCarModel" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void addCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId", required = true) BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId,
			@RequestParam(value = "transactionId", required = true) BCcDataId aTransactionId) {

		BCiProtocolBaseConditionCarModelModificationResultOTO result = protocolBaseConditionFacade.addCarModel(
				aProtocolBaseConditionId,
				aCarModelId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Remove Car Model
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionCarModelId Protocol Base Condition Id
	 * @param aTransactionId Transaction Id
	 * @param aChangeTimestamp aChangeTimestamp
	 */
	@RequestMapping(value = "/removeCarModel" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void removeCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId") BCcDataId aProtocolBaseConditionCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {

		BCiProtocolBaseConditionCarModelModificationResultOTO result = protocolBaseConditionFacade.removeCarModel(
				aProtocolBaseConditionCarModelId,
				aTransactionId,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	//Car Model Version List Dialog------------------------------------------------------------------------------------------------------------

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aTransactionId aTransactionId
	 */
	@RequestMapping(value = "/readCarModelVersionListDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionListDetail(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId) {

		BCiCarModelVersionListDetailOTO browseView = protocolBaseConditionFacade.getProtocolBaseConditionCarModelVersionListDetail(
				aCarModelId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelVersionBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCarModelVersionBrowseViewOTO browseView = protocolBaseConditionFacade.getProtocolBaseConditionCarModelVersionBrowseView(
				aCarModelId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelVersionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "gridConfigCode") String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolBaseConditionCarModelVersionGridViewType viewType = BCnProtocolBaseConditionCarModelVersionGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelVersionGridConfiguration(aCarModelId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Export browse.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelVersionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		String processId = protocolBaseConditionFacade.getProtocolBaseConditionCarModelVersionBrowseExportAsyncProcess(
				aCarModelId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Modify Default Car Model Version
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aTransactionId aTransactionId
	 * @param aCarModelVersionId car model version id
	 * @param aChangeTimestamp aChangeTimestamp
	 */
	@RequestMapping(value = "/modifyDefaultCarModelVersion" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyDefaultCarModelVersion(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelVersionId",required = false) BCcDataId aCarModelVersionId,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiProtocolBaseConditionCarModelModificationResultOTO result = protocolBaseConditionFacade.modifyDefaultProtocolBaseConditionCarModelVersion(
				aCarModelId,
				aTransactionId,
				aCarModelVersionId,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	//PROTOCOL BASE CONDITION OPTIONS------------------------------------------------------------------------------------------

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId condition id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBaseConditionOptionBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolBaseConditionOptionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolBaseConditionOptionBrowseViewOTO browseView = protocolBaseConditionFacade.getProtocolBaseConditionOptionBrowseView(
				aProtocolBaseConditionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId condition id
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBaseConditionOptionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolBaseConditionOptionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "gridConfigCode") String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolBaseConditionOptionGridViewType viewType = BCnProtocolBaseConditionOptionGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		protocolBaseConditionFacade.modifyProtocolBaseConditionOptionGridConfiguration(aProtocolBaseConditionId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Export browse.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId condition id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBaseConditionOptionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolBaseConditionOptionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolBaseConditionFacade.getProtocolBaseConditionOptionBrowseExportAsyncProcess(
				aProtocolBaseConditionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Open detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionOptionId id
	 */
	@RequestMapping(value = "/readProtocolBaseConditionOptionDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolBaseConditionOptionDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionOptionId") BCcDataId aProtocolBaseConditionOptionId) {

		BCiProtocolBaseConditionOptionDetailOTO browseView = protocolBaseConditionFacade.getProtocolBaseConditionOptionDetail(
				aProtocolBaseConditionOptionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Modify Option
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionOptionITO ITO object
	 * @param aBindingResult binding
	 */
	@RequestMapping(value = "/modifyProtocolBaseConditionOption" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolBaseConditionOption(
			ModelMap aModelMap,
			@Valid BCcgdProtocolBaseConditionOptionITO aProtocolBaseConditionOptionITO,
			BindingResult aBindingResult) {
		this.protocolBaseConditionFacade.modifyProtocolBaseConditionOption(aProtocolBaseConditionOptionITO);
	}
}
