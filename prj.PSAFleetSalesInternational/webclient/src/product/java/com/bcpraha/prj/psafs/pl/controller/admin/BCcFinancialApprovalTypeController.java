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
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeAuthorizationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeAuthorizationUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalTypeFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdChangedFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdChangedFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdNewFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdNewFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeController}
 * </p>
 * <p>
 * Description: Financial Approval Type Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 04.07.2022 16:12
 */
@Controller
@RequestMapping(value = "/financialApprovalType")
public class BCcFinancialApprovalTypeController extends BCcAbstractJsonController {

	@Autowired
	private BCiFinancialApprovalTypeFacade financialApprovalTypeFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	//Financial Approval Type Browse--------------------------------------------------------

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalTypeBrowseViewOTO browseView = financialApprovalTypeFacade.getFinancialApprovalTypeBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
		  @RequestParam(value = "gridConfigCode", required = true) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalTypeGridViewType viewType = BCnFinancialApprovalTypeGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		financialApprovalTypeFacade.modifyFinancialApprovalTypeGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Export browse.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = financialApprovalTypeFacade.getFinancialApprovalTypeBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets available filter list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<String, String>> list = financialApprovalTypeFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available filter list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(
			ModelMap aModelMap) {

		List<BCnMandant> list = financialApprovalTypeFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available filter list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterFinancialApprovalCustomerCategoryNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterFinancialApprovalCustomerCategoryNameList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<String, String>> list = financialApprovalTypeFacade.getAvailableFilterFinancialApprovalCustomerCategoryNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	//Financial Approval Type Detail--------------------------------------------------------

	/**
	 * Get detail.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId financial Approval Type Id
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId") BCcDataId aFinancialApprovalTypeId) {

		BCiFinancialApprovalTypeDetailOTO view = financialApprovalTypeFacade.getFinancialApprovalTypeDetail(aFinancialApprovalTypeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, view);
	}

	/**
	 * Get detail for new.
	 *
	 * @param aModelMap map with output data
	 * @param aSourceFinancialApprovalTypeId source financial Approval Type Id
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "sourceFinancialApprovalTypeId", required = false) BCcDataId aSourceFinancialApprovalTypeId) {

		BCiFinancialApprovalTypeDetailOTO view = financialApprovalTypeFacade.getFinancialApprovalTypeDetailForNew(aSourceFinancialApprovalTypeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, view);
	}

	/**
	 * Gets available list
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId marketId
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId) {

		List<BCiMandantKeyValueOTO> list = financialApprovalTypeFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available list
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId marketId
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalTypeStateList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalTypeStateList(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId) {

		List<BCnFinancialApprovalTypeState> list = financialApprovalTypeFacade.getAvailableFinancialApprovalTypeStateList(
				aFinancialApprovalTypeId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available list
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId marketId
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalCustomerCategoryList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalTypeFacade.getAvailableFinancialApprovalCustomerCategoryList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId aFinancialApprovalTypeId
	 * @param aAuthorizationLevel aAuthorizationLevel
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeAuthorizationBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeAuthorizationBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "authorizationLevel") BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalTypeAuthorizationBrowseViewOTO browseView = financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationBrowseView(
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId aFinancialApprovalTypeId
	 * @param aAuthorizationLevel aAuthorizationLevel
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeAuthorizationBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeAuthorizationBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "authorizationLevel") BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			@RequestParam(value = "gridConfigCode") String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalTypeAuthorizationGridViewType viewType = BCnFinancialApprovalTypeAuthorizationGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		financialApprovalTypeFacade.modifyFinancialApprovalTypeAuthorizationGridConfiguration(
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				viewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Export browse.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId aFinancialApprovalTypeId
	 * @param aAuthorizationLevel aAuthorizationLevel
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeAuthorizationBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeAuthorizationBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "authorizationLevel") BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationBrowseExportAsyncProcess(
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Create new
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalTypeITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createFinancialApprovalType" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createFinancialApprovalType(
			ModelMap aModelMap,
			@Valid BCcgdNewFinancialApprovalTypeITO aNewFinancialApprovalTypeITO,
			BindingResult aBindingResult) {

		BCcDataId id = financialApprovalTypeFacade.createFinancialApprovalType(aNewFinancialApprovalTypeITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}

	/**
	 * Edit
	 *
	 * @param aModelMap map with output data
	 * @param aChangedFinancialApprovalTypeITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyFinancialApprovalType" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyFinancialApprovalType(
			ModelMap aModelMap,
			@Valid BCcgdChangedFinancialApprovalTypeITO aChangedFinancialApprovalTypeITO,
			BindingResult aBindingResult) {

		financialApprovalTypeFacade.modifyFinancialApprovalType(aChangedFinancialApprovalTypeITO);
	}

	/**
	 * Delete
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId id
	 * @param aChangeTimestamp change Timestamp
	 */
	@RequestMapping(value = "/deleteFinancialApprovalType" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteFinancialApprovalType(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId") BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		financialApprovalTypeFacade.deleteFinancialApprovalType(aFinancialApprovalTypeId, aChangeTimestamp);
	}

	//Financial Approval Type Authorization Group Dialog--------------------------------------------------------

	/**
	 * Gets available list
	 *
	 * @param aModelMap map with output data
	 * @param aExcludedMarketIdList excluded Market Id List
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(
			ModelMap aModelMap,
			@RequestParam(value = "excludedMarketIdList", required = false) List<BCcDataId> aExcludedMarketIdList) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalTypeFacade.getAvailableMarketList(aExcludedMarketIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Start transaction.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId financial Approval Type Id
	 */
	@RequestMapping(value = "/startFinancialApprovalAuthorizationTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startFinancialApprovalAuthorizationTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId") BCcDataId aFinancialApprovalTypeId) {

		BCiStartTransactionResultOTO view = financialApprovalTypeFacade.startFinancialApprovalAuthorizationTransaction(aFinancialApprovalTypeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, view);
	}

	/**
	 * Rollback transaction.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId financial Approval Type Id
	 * @param aTransactionId transaction Id
	 */
	@RequestMapping(value = "/rollbackFinancialApprovalAuthorizationTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackFinancialApprovalAuthorizationTransaction(
			ModelMap aModelMap,
			/*added change*/	@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			/*added change*/	@RequestParam(value = "transactionId", required = false ) BCcDataId aTransactionId) {

		financialApprovalTypeFacade.rollbackFinancialApprovalAuthorizationTransaction(aFinancialApprovalTypeId, aTransactionId);
	}

	/**
	 * Get detail
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId financial Approval Type Id
	 * @param aFinancialApprovalTypeAuthorizationId financial Approval Type Id
	 * @param aTransactionId transaction Id
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeAuthorizationDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeAuthorizationDetail(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "financialApprovalTypeAuthorizationId", required = false) BCcDataId aFinancialApprovalTypeAuthorizationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId) {

		BCiFinancialApprovalTypeAuthorizationDetailOTO view = financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetail(
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, view);
	}

	/**
	 * Get detail for new
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId financial Approval Type Id
	 * @param aAuthorizationLevel authorization Level
	 * @param aTransactionId transaction Id
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeAuthorizationDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeAuthorizationDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "authorizationLevel") BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		BCiFinancialApprovalTypeAuthorizationDetailOTO view = financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetailForNew(
				aFinancialApprovalTypeId,
				aAuthorizationLevel,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, view);
	}

	/**
	 * Create new
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalTypeAuthorizationITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createFinancialApprovalTypeAuthorization" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createFinancialApprovalTypeAuthorization(
			ModelMap aModelMap,
			@Valid BCcgdNewFinancialApprovalTypeAuthorizationITO aNewFinancialApprovalTypeAuthorizationITO,
			BindingResult aBindingResult) {

		BCiFinancialApprovalTypeAuthorizationModificationResultOTO data = financialApprovalTypeFacade.createFinancialApprovalTypeAuthorization(
				aNewFinancialApprovalTypeAuthorizationITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify
	 *
	 * @param aModelMap map with output data
	 * @param aChangedFinancialApprovalTypeAuthorizationITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyFinancialApprovalTypeAuthorization" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyFinancialApprovalTypeAuthorization(
			ModelMap aModelMap,
			@Valid BCcgdChangedFinancialApprovalTypeAuthorizationITO aChangedFinancialApprovalTypeAuthorizationITO,
			BindingResult aBindingResult) {

		BCiFinancialApprovalTypeAuthorizationModificationResultOTO data = financialApprovalTypeFacade.modifyFinancialApprovalTypeAuthorization(
				aChangedFinancialApprovalTypeAuthorizationITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Delete
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId id
	 * @param aFinancialApprovalTypeAuthorizationId id
	 * @param aTransactionId id
	 */
	@RequestMapping(value = "/deleteFinancialApprovalTypeAuthorization" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteFinancialApprovalTypeAuthorization(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "financialApprovalTypeAuthorizationId", required = false) BCcDataId aFinancialApprovalTypeAuthorizationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId) {

		BCiFinancialApprovalTypeAuthorizationModificationResultOTO data = financialApprovalTypeFacade.deleteFinancialApprovalTypeAuthorization(
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets available list
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId id
	 * @param aFinancialApprovalTypeAuthorizationId id
	 * @param aAuthorizationLevel Authorization Level
	 * @param aTransactionId id
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalGroupList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFinancialApprovalGroupList(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "financialApprovalTypeAuthorizationId", required = false) BCcDataId aFinancialApprovalTypeAuthorizationId,
			@RequestParam(value = "authorizationLevel") BCnFinancialApprovalAuthorizationLevel aAuthorizationLevel,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalTypeFacade.getAvailableFinancialApprovalGroupList(
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				aAuthorizationLevel,
				aTransactionId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	//Financial Approval Type Authorization User Dialog--------------------------------------------------------

	/**
	 * Financial Approval Type Authorization User Browse View.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId financial Approval Type Id
	 * @param aFinancialApprovalTypeAuthorizationId aFinancialApprovalTypeAuthorizationId
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter aDataFilter
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeAuthorizationUserBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeAuthorizationUserBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "financialApprovalTypeAuthorizationId", required = false) BCcDataId aFinancialApprovalTypeAuthorizationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalTypeAuthorizationUserBrowseViewOTO view = financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationUserBrowseView(aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, view);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTypeId aFinancialApprovalTypeId
	 * @param aFinancialApprovalTypeAuthorizationId aFinancialApprovalTypeAuthorizationId
	 * @param aTransactionId aTransactionId
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readFinancialApprovalTypeAuthorizationUserBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalTypeAuthorizationUserBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTypeId", required = false) BCcDataId aFinancialApprovalTypeId,
			@RequestParam(value = "financialApprovalTypeAuthorizationId", required = false) BCcDataId aFinancialApprovalTypeAuthorizationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@RequestParam(value = "gridConfigCode") String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalTypeAuthorizationUserGridViewType viewType = BCnFinancialApprovalTypeAuthorizationUserGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		financialApprovalTypeFacade.modifyFinancialApprovalTypeAuthorizationUserGridConfiguration(
				aFinancialApprovalTypeId,
				aFinancialApprovalTypeAuthorizationId,
				aTransactionId,
				viewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

}
