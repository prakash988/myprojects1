package com.bcpraha.prj.psafs.pl.controller.system.configuration;

import java.math.BigDecimal;
import java.util.Collections;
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
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnMarketMandantSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnMarketSystemConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiSystemConfigurationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketMandantSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiExternalSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiExternalSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcSystemConfigurationJsonController}
 * </p>
 * <p>
 * Description: Json controller for systemConfiguration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author mariia.myhulia
 * @date 08.11.2022 12:13
 */

@Controller
@RequestMapping(value = "/systemConfiguration")
public class BCcSystemConfigurationJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSystemConfigurationFacade systemConfigurationFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read available Filter Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableLanguageList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableLanguageList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableLanguageList = this.systemConfigurationFacade.getAvailableLanguageList();
		getJsonSerializer().fillConvertedList(aModelMap, availableLanguageList);
	}

	/**
	 * Read available Filter Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.systemConfigurationFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read Available Filter Mandant List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableFilterMarketNameList = this.systemConfigurationFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read Available Filter Mandant List.
	 *
	 * @param aModelMap map with output data
	 * @param aSystemConfigurationId SystemConfigurationId
	 */
	@RequestMapping(value = "/readAvailableCentralAccountActorTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCentralAccountActorTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "systemConfigurationId") BCcDataId aSystemConfigurationId) {
		List<String> availableCentralAccountActorTypeList = this.systemConfigurationFacade.getAvailableCentralAccountActorTypeList(
				aSystemConfigurationId);
		getJsonSerializer().fillConvertedList(aModelMap, availableCentralAccountActorTypeList);
	}

	// --- MARKET MANDANT--- //

	/**
	 * Read MarketMandantSystemConfiguration browse.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market identifier
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMarketMandantSystemConfigurationBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readMarketMandantSystemConfigurationBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiMarketMandantSystemConfigurationBrowseViewOTO systemConfigurationBrowseViewOTO = this.systemConfigurationFacade.getMarketMandantSystemConfigurationBrowseView(
				aMarketId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, systemConfigurationBrowseViewOTO);
	}

	/**
	 * Information for setting MarketMandantSystemConfiguration browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market identifier
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMarketMandantSystemConfigurationBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readMarketMandantSystemConfigurationBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnMarketMandantSystemConfigurationGridViewType marketSystemConfigurationGridViewType = BCnMarketMandantSystemConfigurationGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(marketSystemConfigurationGridViewType);
		configuration = systemConfigurationFacade.modifyMarketMandantSystemConfigurationGridConfiguration(
				aMarketId,
				marketSystemConfigurationGridViewType,
				configuration
		);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read MarketMandantSystemConfiguration data export.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market identifier
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMarketMandantSystemConfigurationBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readMarketMandantSystemConfigurationBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = systemConfigurationFacade.getMarketMandantSystemConfigurationBrowseExportAsyncProcess(aMarketId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read MarketMandantSystemConfigurationDetail .
	 *
	 * @param aModelMap map with output data
	 * @param aSystemConfigurationId systemConfiguration identifier
	 */
	@RequestMapping(value = "/getMarketMandantSystemConfigurationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getMarketMandantSystemConfigurationDetail(
			ModelMap aModelMap,
			@RequestParam(value = "systemConfigurationId", required = true) BCcDataId aSystemConfigurationId
	) {
		BCiMarketMandantSystemConfigurationDetailOTO marketMandantSystemConfigurationDetailOTO = this.systemConfigurationFacade.getMarketMandantSystemConfigurationDetail(
				aSystemConfigurationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, marketMandantSystemConfigurationDetailOTO);
	}

	/**
	 * Modifies existing MarketMandantSystemConfiguration
	 *
	 * @param aModelMap map with output data
	 * @param aMarketMandantSystemConfigurationITO the input changed data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyMarketMandantSystemConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyMarketMandantSystemConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdMarketMandantSystemConfigurationITO aMarketMandantSystemConfigurationITO,
			BindingResult aBindingResult) {

		this.systemConfigurationFacade.modifyMarketMandantSystemConfiguration(aMarketMandantSystemConfigurationITO);
	}

	/**
	 * Validate changed isFinancialApprovalSupported.It recalculates value for isProfitabilityStudyMandatoryForFinancialApproval and its permission
	 *
	 * @param aModelMap map with output data
	 * @param aSystemConfigurationId systemConfiguration identifier
	 * @param aIsFinancialApprovalSupported changed value of isFinancialApprovalSupported
	 * @param aIsProfitabilityStudyMandatoryForFinancialApproval value of isFinancialApprovalSupported
	 * @param aIsScoringToolSupported value of isScoringToolSupported
	 * @param aIsScoringToolSupportedForAllDealers value of isScoringToolSupportedForAllDealers
	 * @param aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold value of maxAutomaticSolicitationCarPoolsRatioThreshold
	 * @param aMaxAutomaticSolicitationCarPoolsRatioThreshold value of maxAutomaticSolicitationCarPoolCarCountRatioThreshold
	 * @param aMinAutomaticSolicitationCarCountThreshold value of minAutomaticSolicitationCarCountThreshold
	 */
	@RequestMapping(value = "/validateMarketMandantSystemConfigurationAttributes" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void validateMarketMandantSystemConfigurationAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "systemConfigurationId", required = true) BCcDataId aSystemConfigurationId,
			@RequestParam(value = "isFinancialApprovalSupported", required = false) boolean aIsFinancialApprovalSupported,
			@RequestParam(value = "isProfitabilityStudyMandatoryForFinancialApproval", required = false) boolean aIsProfitabilityStudyMandatoryForFinancialApproval,
			@RequestParam(value = "isScoringToolSupported", required = false) boolean aIsScoringToolSupported,
			@RequestParam(value = "isScoringToolSupportedForAllDealers", required = false) boolean aIsScoringToolSupportedForAllDealers,
			@RequestParam(value = "maxAutomaticSolicitationCarPoolsRatioThreshold", required = false) BigDecimal aMaxAutomaticSolicitationCarPoolsRatioThreshold,
			@RequestParam(value = "maxAutomaticSolicitationCarPoolCarCountRatioThreshold", required = false) BigDecimal aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold,
			@RequestParam(value = "minAutomaticSolicitationCarCountThreshold", required = false) Integer aMinAutomaticSolicitationCarCountThreshold) {
		BCiMarketMandantSystemConfigurationValidationResultOTO marketMandantSystemConfigurationValidationResultOTO = this.systemConfigurationFacade.validateMarketMandantSystemConfigurationAttributes(
				aSystemConfigurationId,
				aIsFinancialApprovalSupported, aIsProfitabilityStudyMandatoryForFinancialApproval,
				aIsScoringToolSupported,
				aIsScoringToolSupportedForAllDealers,
				aMaxAutomaticSolicitationCarPoolsRatioThreshold,
				aMaxAutomaticSolicitationCarPoolCarCountRatioThreshold,
				aMinAutomaticSolicitationCarCountThreshold);
		getJsonSerializer().fillConvertedBasicData(aModelMap, marketMandantSystemConfigurationValidationResultOTO);
	}

	// /--- MARKET MANDANT--- //

	// --- MARKET --- //

	/**
	 * Read MarketSystemConfiguration browse.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMarketSystemConfigurationBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readMarketSystemConfigurationBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiMarketSystemConfigurationBrowseViewOTO systemConfigurationBrowseViewOTO = this.systemConfigurationFacade.getMarketSystemConfigurationBrowseView(
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, systemConfigurationBrowseViewOTO);
	}

	/**
	 * Information for setting MarketSystemConfiguration browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMarketSystemConfigurationBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readMarketSystemConfigurationBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnMarketSystemConfigurationGridViewType marketSystemConfigurationGridViewType = BCnMarketSystemConfigurationGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(marketSystemConfigurationGridViewType);
		configuration = systemConfigurationFacade.modifyMarketSystemConfigurationGridConfiguration(
				marketSystemConfigurationGridViewType,
				configuration
		);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read MarketSystemConfiguration data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMarketSystemConfigurationBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readMarketSystemConfigurationBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = systemConfigurationFacade.getMarketSystemConfigurationBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read MarketSystemConfigurationDetail.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId marketId identifier
	 */
	@RequestMapping(value = "/getMarketSystemConfigurationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getMarketSystemConfigurationDetail(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId
	) {
		BCiMarketSystemConfigurationDetailOTO marketSystemConfigurationDetailOTO = this.systemConfigurationFacade.getMarketSystemConfigurationDetail(
				aMarketId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, marketSystemConfigurationDetailOTO);
	}

	/**
	 * Read MarketSystemConfigurationDetail .
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId marketId identifier
	 */
	@RequestMapping(value = "/getMarketSystemConfigurationBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getMarketSystemConfigurationBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId
	) {
		BCiMarketSystemConfigurationBaseDataOTO marketSystemConfigurationBaseDataOTO = this.systemConfigurationFacade.getMarketSystemConfigurationBaseData(
				aMarketId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, marketSystemConfigurationBaseDataOTO);
	}

	/**
	 * Modifies existing MarketSystemConfiguration
	 *
	 * @param aModelMap map with output data
	 * @param aMarketSystemConfigurationITO the input changed data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyMarketSystemConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyMarketSystemConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdMarketSystemConfigurationITO aMarketSystemConfigurationITO,
			BindingResult aBindingResult) {

		/* HPTASK martin.hruska 9/13/2024 3:21 PM dummy values, remove once filled in the request body  */
//		aMarketSystemConfigurationITO.setScoringToolProtocolSolicitationDocumentMandatory(false);
//		aMarketSystemConfigurationITO.setMultiMandantProtocolCreationSupported(false);
//		aMarketSystemConfigurationITO.setDefaultDiscountGeneratedInProtocolSolicitation(false);

		this.systemConfigurationFacade.modifyMarketSystemConfiguration(aMarketSystemConfigurationITO);
	}

	/**
	 * Validates market system configuration attributes
	 *
	 * @param aMarketId the identifier of the market
	 * @param aIsProtocolManagementSupported Indicates whether the protocol management is supported
	 * @param aIsCustomerProtocolMassCreationSupported Indicates whether mass creation of protocols  is supported
	 * @param aIsDefaultDiscountGeneratedInProtocolSolicitation Indicates whether default discount generation in the protocols  is supported
	 * @return validation result
	 */
	@RequestMapping(value = "/validateMarketSystemConfigurationAttributes" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void validateMarketSystemConfigurationAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "isProtocolManagementSupported", required = false) boolean aIsProtocolManagementSupported,
			@RequestParam(value = "isCustomerProtocolMassCreationSupported", required = false) boolean aIsCustomerProtocolMassCreationSupported,
			@RequestParam(value = "isDefaultDiscountGeneratedInProtocolSolicitation", required = false) boolean aIsDefaultDiscountGeneratedInProtocolSolicitation) {
		BCiMarketSystemConfigurationValidationResultOTO result = this.systemConfigurationFacade.validateMarketSystemConfigurationAttributes(
				aMarketId,
				aIsProtocolManagementSupported,
				aIsCustomerProtocolMassCreationSupported,
				aIsDefaultDiscountGeneratedInProtocolSolicitation);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	// /--- MARKET --- //

	// --- External System Configuration --- //

	/**
	 * Read ExternalSystemConfiguration browse.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market identifier
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalSystemConfigurationBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalSystemConfigurationBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiExternalSystemConfigurationBrowseViewOTO systemConfigurationBrowseViewOTO = this.systemConfigurationFacade.getExternalSystemConfigurationBrowseView(
				aMarketId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, systemConfigurationBrowseViewOTO);
	}

	/**
	 * Information for setting ExternalSystemConfiguration browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market identifier
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalSystemConfigurationBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalSystemConfigurationBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnExternalSystemConfigurationGridViewType externalConfigurationGridViewType = BCnExternalSystemConfigurationGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(externalConfigurationGridViewType);
		configuration = systemConfigurationFacade.modifyExternalSystemConfigurationGridConfiguration(
				aMarketId,
				externalConfigurationGridViewType,
				configuration
		);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read ExternalSystemConfiguration data export.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market identifier
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalSystemConfigurationBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalSystemConfigurationBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = systemConfigurationFacade.getExternalSystemConfigurationBrowseExportAsyncProcess(aMarketId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

//getExternalSystemConfigurationDetail

	/**
	 * Read ExternalSystemConfigurationDetail.
	 *
	 * @param aModelMap map with output data
	 * @param aExternalSystemConfigurationId systemConfiguration identifier
	 */
	@RequestMapping(value = "/getExternalSystemConfigurationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getExternalSystemConfigurationDetail(
			ModelMap aModelMap,
			@RequestParam(value = "externalSystemConfigurationId", required = true) BCcDataId aExternalSystemConfigurationId
	) {
		BCiExternalSystemConfigurationDetailOTO externalSystemConfigurationDetailOTO = this.systemConfigurationFacade.getExternalSystemConfigurationDetail(
				aExternalSystemConfigurationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, externalSystemConfigurationDetailOTO);
	}

	// /--- External System Configuration --- //

}
