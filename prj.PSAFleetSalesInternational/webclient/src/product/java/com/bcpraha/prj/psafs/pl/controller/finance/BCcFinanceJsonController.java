package com.bcpraha.prj.psafs.pl.controller.finance;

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
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnAvailableFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.finance.BCiFinancialApprovalFacade;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiAvailableFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCustomerSelectionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCcgdFinancialApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdChangedFinancialApprovalBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdNewFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiAvailableFinancialApprovalCarSegmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalDocumentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdNewFinancialApprovalRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdNewFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcFinanceJsonController}
 * </p>
 * <p>
 * Description: Json controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 13.5.2022 11:46:00
 */

@Controller
@RequestMapping(value = "/finance")
public class BCcFinanceJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiFinancialApprovalFacade financialApprovalFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* BROWSE */

	/**
	 * Read sales browse View.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/financialApprovalBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void financialApprovalBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalBrowseViewOTO browseView = financialApprovalFacade.getFinancialApprovalBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalAuthorizationGroupId financial approval authorization group id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/financialApprovalBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void financialApprovalBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalAuthorizationGroupId", required = false) BCcDataId aFinancialApprovalAuthorizationGroupId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalGridViewType viewType = BCnFinancialApprovalGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		financialApprovalFacade.modifyFinancialApprovalGridConfiguration(
				viewType,
				configuration,
				aProtocolId,
				aFinancialApprovalAuthorizationGroupId);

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
	@RequestMapping(value = "/financialApprovalBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = financialApprovalFacade.getFinancialApprovalBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get Available Market List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> marketList = financialApprovalFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, marketList);
	}

	/**
	 * Read available mandant names.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<String, String>> mandantList = financialApprovalFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
	}

	/**
	 * Read available financial approval authorization groups.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterFinancialApprovalGroupList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterFinancialApprovalGroupList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> financialApprovalGroupList = financialApprovalFacade.getAvailableFilterFinancialApprovalGroupList();
		getJsonSerializer().fillConvertedList(aModelMap, financialApprovalGroupList);
	}

	/**
	 * Information for financial approval authorization portlet.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalAuthorizationGroupId financial approval authorization group id
	 * @param aUseDefault indicates whether view is read in the default view
	 */
	@RequestMapping(value = "/readFinancialApprovalAuthorizationOverview" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFinancialApprovalAuthorizationOverview(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalAuthorizationGroupId", required = false) final BCcDataId aFinancialApprovalAuthorizationGroupId,
			@RequestParam(value = "useDefault", required = true) final boolean aUseDefault) {

		BCiFinancialApprovalOverviewOTO financialApprovalAuthorizationOverviewOTO = financialApprovalFacade.getFinancialApprovalAuthorizationOverview(
				aFinancialApprovalAuthorizationGroupId,
				aUseDefault);

		getJsonSerializer().fillConvertedBasicData(aModelMap, financialApprovalAuthorizationOverviewOTO);

	}

	/**
	 * Find authorization groups by search pattern for financial approval authorization overview.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readFinancialApprovalAuthorizationGroups" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalAuthorizationGroups(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = false) final String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> financialApprovalAuthorizationGroupsList = this.financialApprovalFacade.findFinancialApprovalAuthorizationGroups(
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, financialApprovalAuthorizationGroupsList);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readFinancialApprovalReportAsyncProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalReportAsyncProcess(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = financialApprovalFacade.getFinancialApprovalReportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/* SELECT CLIENT DIALOG */

	/**
	 * Read Financial Approval Customer Selection.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readFinancialApprovalCustomerSelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalCustomerSelection(
			ModelMap aModelMap) {

		BCiFinancialApprovalCustomerSelectionOTO obj = financialApprovalFacade.getFinancialApprovalCustomerSelection();
		getJsonSerializer().fillConvertedBasicData(aModelMap, obj);
	}

	/**
	 * Read available clients.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern Search pattern
	 */
	@RequestMapping(value = "/readCustomerForNewBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerForNewBonus(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO> list = financialApprovalFacade.findCustomers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/*DETAIL*/

	/**
	 * Read available clients.
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalITO New Financial Approval object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createFinancialApproval" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createFinancialApproval(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdNewFinancialApprovalITO aNewFinancialApprovalITO,
			BindingResult aBindingResult,
			@RequestParam(value = "confirmedMessageCodeList", required = false) List<String> aConfirmedMessageCodeList) {

		BCiFinancialApprovalCreationResultOTO resultOTO = financialApprovalFacade.createFinancialApproval(
				aNewFinancialApprovalITO,
				aConfirmedMessageCodeList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Gets the base data
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalId identifier
	 */
	@RequestMapping(value = "/readFinancialApprovalDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalDetail(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId", required = true) BCcDataId aFinancialApprovalId) {

		BCiFinancialApprovalDetailOTO data = financialApprovalFacade.getFinancialApprovalDetail(aFinancialApprovalId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets the base data
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 * @param aProtocolId the identifier of protocol
	 * @param aProtocolRequestId the identifier of the request
	 * @param aProfitabilityStudyId profitability study identification
	 */
	@RequestMapping(value = "/readFinancialApprovalDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId) {

		BCiFinancialApprovalDetailOTO data = financialApprovalFacade.getFinancialApprovalDetailForNew(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/*REQUEST*/

	/**
	 * Read browse View.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/financialApprovalRequestBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void financialApprovalRequestBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalRequestBrowseViewOTO browseView = financialApprovalFacade.getFinancialApprovalRequestBrowseView(
				aFinancialApprovalId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/financialApprovalRequestBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void financialApprovalRequestBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalRequestGridViewType viewType = BCnFinancialApprovalRequestGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		financialApprovalFacade.modifyFinancialApprovalRequestGridConfiguration(aFinancialApprovalId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/financialApprovalRequestBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void financialApprovalRequestBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = financialApprovalFacade.getFinancialApprovalRequestBrowseExportAsyncProcess(aFinancialApprovalId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aChangeTimestamp Change Timestamp
	 */
	@RequestMapping(value = "/deleteFinancialApproval" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteFinancialApproval(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		financialApprovalFacade.deleteFinancialApproval(aFinancialApprovalId, aChangeTimestamp);
	}

	/*Financial Approval Request Dialog*/

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalRequestId Financial Approval Id
	 */
	@RequestMapping(value = "/readFinancialApprovalRequestDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalRequestDetail(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalRequestId") BCcDataId aFinancialApprovalRequestId) {

		BCiFinancialApprovalRequestDetailOTO detail = financialApprovalFacade.getFinancialApprovalRequestDetail(aFinancialApprovalRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readFinancialApprovalRequestDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalRequestDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId) {

		BCiFinancialApprovalRequestDetailOTO detail = financialApprovalFacade.getFinancialApprovalRequestDetailForNew(aFinancialApprovalId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Create.
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalRequestITO aNewFinancialApprovalRequestITO
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/createFinancialApprovalRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createFinancialApprovalRequest(
			ModelMap aModelMap,
			@Valid BCcgdNewFinancialApprovalRequestITO aNewFinancialApprovalRequestITO,
			BindingResult aBindingResult) {

		BCcDataId id = financialApprovalFacade.createFinancialApprovalRequest(aNewFinancialApprovalRequestITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}

	/**
	 * Create.
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalRequestMessageITO Financial Approval Id
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/createFinancialApprovalRequestMessage" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createFinancialApprovalRequestMessage(
			ModelMap aModelMap,
			@Valid BCcgdNewFinancialApprovalRequestMessageITO aNewFinancialApprovalRequestMessageITO,
			BindingResult aBindingResult) {

		BCcDataId id = financialApprovalFacade.createFinancialApprovalRequestMessage(aNewFinancialApprovalRequestMessageITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalRequestTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalRequestTypeList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalFacade.getAvailableFinancialApprovalRequestTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalGroupList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFinancialApprovalGroupList(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalFacade.getAvailableFinancialApprovalGroupList(aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/*AUTHORIZATION*/

	/**
	 * Read browse View.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/financialApprovalAuthorizationBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void financialApprovalAuthorizationBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalAuthorizationBrowseViewOTO browseView = financialApprovalFacade.getFinancialApprovalAuthorizationBrowseView(
				aFinancialApprovalId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/financialApprovalAuthorizationBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void financialApprovalAuthorizationBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalAuthorizationGridViewType viewType = BCnFinancialApprovalAuthorizationGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		financialApprovalFacade.modifyFinancialApprovalAuthorizationGridConfiguration(aFinancialApprovalId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/financialApprovalAuthorizationBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void financialApprovalAuthorizationBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = financialApprovalFacade.getFinancialApprovalAuthorizationBrowseExportAsyncProcess(aFinancialApprovalId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Modify data.
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalRequestMessageITO NewFinancialApprovalRequestMessageITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyFinancialApprovalAuthorization" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyFinancialApprovalAuthorization(
			ModelMap aModelMap,
			@Valid BCcgdFinancialApprovalAuthorizationITO aNewFinancialApprovalRequestMessageITO,
			BindingResult aBindingResult) {

		financialApprovalFacade.modifyFinancialApprovalAuthorization(aNewFinancialApprovalRequestMessageITO);
	}

	/*Base Data sub tab*/

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId aCustomerId
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId aProfitabilityStudyId
	 */
	@RequestMapping(value = "/readFinancialApprovalBaseDataForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalBaseDataForNew(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "sourceFinancialApprovalId", required = false) BCcDataId aSourceFinancialApprovalId,
			@RequestParam(value = "copySourceFinancialApprovalDocuments", required = false) Boolean aCopySourceFinancialApprovalDocuments) {

		BCiFinancialApprovalBaseDataOTO detail = financialApprovalFacade.getFinancialApprovalBaseDataForNew(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aSourceFinancialApprovalId,
				aCopySourceFinancialApprovalDocuments);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readFinancialApprovalBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId) {

		BCiFinancialApprovalBaseDataOTO detail = financialApprovalFacade.getFinancialApprovalBaseData(aFinancialApprovalId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Modify.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedFinancialApprovalBaseDataITO aChangedFinancialApprovalBaseDataITO
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/modifyFinancialApprovalBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyFinancialApprovalBaseData(
			ModelMap aModelMap,
			@Valid BCcgdChangedFinancialApprovalBaseDataITO aChangedFinancialApprovalBaseDataITO,
			BindingResult aBindingResult) {

		financialApprovalFacade.modifyFinancialApprovalBaseData(aChangedFinancialApprovalBaseDataITO);
	}

	/**
	 * Validation method
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aMandantId Mandant Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aTotalCarCount Total Car Count
	 * @param aBevPercentage Bev Percentage
	 * @param aPhevPercentage Phev Percentage
	 * @param aProtocolFinancingType Protocol Financing Type
	 * @param aAdditionalF2mMargin Additional F2m Margin
	 * @param aFinancialApprovalBuybackType Financial Approval Buyback Type
	 * @param aAverageMonthlyHoldingCost Average Monthly Holding Cost
	 * @param aEnvisagedReturnSince Envisaged Return Since
	 * @param aEnvisagedReturnUntil Envisaged Return Until
	 * @param aMaximalMileage Maximal Mileage
	 * @param aMinimalRetentionInMonths Minimal Retention In Months
	 */
	@RequestMapping(value = "/validateFinancialApprovalAttributes" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void validateFinancialApprovalAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "mandantId", required = false) BCcDataId aMandantId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId,
			@RequestParam(value = "totalCarCount", required = false) Integer aTotalCarCount,
			@RequestParam(value = "requestedTotalCarCount", required = false) Integer aRequestedTotalCarCount,
			@RequestParam(value = "bevPercentage", required = false) BigDecimal aBevPercentage,
			@RequestParam(value = "phevPercentage", required = false) BigDecimal aPhevPercentage,
			@RequestParam(value = "protocolFinancingType", required = false) BCnProtocolFinancingType aProtocolFinancingType,
			@RequestParam(value = "additionalF2mMargin", required = false) BigDecimal aAdditionalF2mMargin,
			@RequestParam(value = "financialApprovalBuybackType", required = false) BCnFinancialApprovalBuybackType aFinancialApprovalBuybackType,
			@RequestParam(value = "averageMonthlyHoldingCost", required = false) BigDecimal aAverageMonthlyHoldingCost,
			@RequestParam(value = "envisagedReturnSince", required = false) Date aEnvisagedReturnSince,
			@RequestParam(value = "envisagedReturnUntil", required = false) Date aEnvisagedReturnUntil,
			@RequestParam(value = "maximalMileage", required = false) Integer aMaximalMileage,
			@RequestParam(value = "minimalRetentionInMonths", required = false) Integer aMinimalRetentionInMonths) {

		BCiFinancialApprovalValidationResultOTO result = financialApprovalFacade.validateFinancialApprovalAttributes(
				aCustomerId,
				aMandantId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId,
				aTotalCarCount,
				aRequestedTotalCarCount,
				aBevPercentage,
				aPhevPercentage,
				aProtocolFinancingType,
				aAdditionalF2mMargin,
				aFinancialApprovalBuybackType,
				aAverageMonthlyHoldingCost,
				aEnvisagedReturnSince,
				aEnvisagedReturnUntil, aMaximalMileage, aMinimalRetentionInMonths);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId) {

		List<BCiMandantKeyValueOTO> list = financialApprovalFacade.getAvailableMandantList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId, aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aIsConfidential is confidential
	 * @param aSearchPattern query
	 */
	@RequestMapping(value = "/readAvailableResponsibleUserList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableResponsibleUserList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId,
			@RequestParam(value = "isConfidential", required = false) boolean aIsConfidential,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalFacade.getAvailableResponsibleUserList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId, aFinancialApprovalId,
				aIsConfidential,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalCustomerCategoryList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalFacade.getAvailableFinancialApprovalCustomerCategoryList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId, aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalSalesTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalSalesTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId) {

		List<BCnFinancialApprovalSalesType> list = financialApprovalFacade.getAvailableFinancialApprovalSalesTypeList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableProtocolFinancingTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolFinancingTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId) {

		List<BCnProtocolFinancingType> list = financialApprovalFacade.getAvailableProtocolFinancingTypeList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId, aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalCarSegmentList2" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalCarSegmentList2(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId) {

		List<BCiAvailableFinancialApprovalCarSegmentOTO> list = financialApprovalFacade.getAvailableFinancialApprovalCarSegmentList2(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalCarSegmentList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalCarSegmentList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalFacade.getAvailableFinancialApprovalCarSegmentList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId Profitability Study Id
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalBuybackTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalBuybackTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId) {

		List<BCnFinancialApprovalBuybackType> list = financialApprovalFacade.getAvailableFinancialApprovalBuybackTypeList(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId, aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readFinancialApprovalDocumentTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalDocumentTypeList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = financialApprovalFacade.getFinancialApprovalDocumentTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aDocumentId aDocumentId
	 * @param aFinancialApprovalDocumentTypeId aFinancialApprovalDocumentTypeId
	 */
	@RequestMapping(value = "/getFinancialApprovalDocumentForNewDocument" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getFinancialApprovalDocumentForNewDocument(
			ModelMap aModelMap,
			@RequestParam(value = "documentId") BCcDataId aDocumentId,
			@RequestParam(value = "financialApprovalDocumentTypeId") BCcDataId aFinancialApprovalDocumentTypeId) {

		BCiFinancialApprovalDocumentOTO document = financialApprovalFacade.getFinancialApprovalDocumentForNewDocument(
				aDocumentId,
				aFinancialApprovalDocumentTypeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, document);
	}

	/*Financial Approval State Modification dialog*/

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalId Financial Approval Id
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalStateList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFinancialApprovalStateList(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId", required = false) BCcDataId aFinancialApprovalId) {

		List<BCnFinancialApprovalState> list = financialApprovalFacade.getAvailableFinancialApprovalStateList(aFinancialApprovalId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Modify Financial Approval State
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalId Financial Approval Id
	 * @param aFinancialApprovalState Financial Approval State
	 * @param aIsInternational Is International
	 * @param aChangeTimeStamp Change Time Stamp
	 */
	@RequestMapping(value = "/modifyFinancialApprovalState" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyFinancialApprovalState(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalId") BCcDataId aFinancialApprovalId,
			@RequestParam(value = "financialApprovalState") BCnFinancialApprovalState aFinancialApprovalState,
			@RequestParam(value = "isInternational", required = false) Boolean aIsInternational,
			@RequestParam(value = "changeTimeStamp") Long aChangeTimeStamp) {

		BCiFinancialApprovalStateModificationResultOTO result = financialApprovalFacade.modifyFinancialApprovalState(
				aFinancialApprovalId,
				aFinancialApprovalState,
				aIsInternational,
				aChangeTimeStamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	// Available Financial Approval Browse View --------------------------------------------------------------------------------------------------------

	/**
	 * Read Available Financial Approval browse View.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId profitability Study Id
	 * @param aMandantId mandant id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFinancialApprovalBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "mandantId", required = false) BCcDataId aMandantId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiAvailableFinancialApprovalBrowseViewOTO browseView = financialApprovalFacade.getAvailableFinancialApprovalBrowseView(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aMandantId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for the Available Financial Approval browse view
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnAvailableFinancialApprovalGridViewType viewType = BCnAvailableFinancialApprovalGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		financialApprovalFacade.modifyAvailableFinancialApprovalGridConfiguration(
				viewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer Id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aProfitabilityStudyId profitability Study Id
	 * @param aMandantId mandant id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId,
			@RequestParam(value = "profitabilityStudyId", required = false) BCcDataId aProfitabilityStudyId,
			@RequestParam(value = "mandantId", required = false) BCcDataId aMandantId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = financialApprovalFacade.getAvailableFinancialApprovalBrowseExportAsyncProcess(
				aCustomerId,
				aProtocolId,
				aProtocolRequestId,
				aProfitabilityStudyId,
				aMandantId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

}
