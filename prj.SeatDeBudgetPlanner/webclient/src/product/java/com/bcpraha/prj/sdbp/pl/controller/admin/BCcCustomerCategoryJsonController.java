package com.bcpraha.prj.sdbp.pl.controller.admin;

import javax.validation.Valid;

import java.util.List;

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
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCustomerCategoryStructureGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdbp.bl.facade.admin.BCiCustomerCategoryFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdChangedCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdChangedCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdNewCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdNewCustomerCategoryStructureMemberITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiChangedCustomerCategoryStructureITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructurePlanningLevelTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdChangedTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterOperationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpDataFilterITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryJsonController}
 * </p>
 * <p>
 * Description: Customer Category Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 14.08.2023 12:02
 */
@Controller
@RequestMapping("admin/customerCategory")
public class BCcCustomerCategoryJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCustomerCategoryFacade customerCategoryFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	// Browse Grid View ----------------------------------------------

	/**
	 * Gets browse view for Customer Category.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readCustomerCategoryStructureBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerCategoryStructureBrowse(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCustomerCategoryStructureBrowseViewOTO browseView = this.customerCategoryFacade.getCustomerCategoryStructureBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Modify Customer Category grid configuration according to given view type.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerCategoryStructureBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerCategoryStructureBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerCategoryStructureGridViewType gridViewType = BCnCustomerCategoryStructureGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = customerCategoryFacade.modifyCustomerCategoryStructureGridConfiguration(gridViewType, configuration);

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
	@RequestMapping(value = "/readCustomerCategoryStructureBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerCategoryStructureBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerCategoryFacade.getCustomerCategoryStructureBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//-----Detail-----------------------------------------------------

	/**
	 * Gets Detail.
	 *
	 * @param aCustomerCategoryStructureId BCcDataId
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readCustomerCategoryStructureDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerCategoryStructureDetail(
			ModelMap aModelMap,
			@RequestParam("customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId) {
		BCiCustomerCategoryStructureDetailOTO data = customerCategoryFacade.getCustomerCategoryStructureDetail(aCustomerCategoryStructureId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets Detail for new.
	 *
	 * @param aModelMap model map to fill in
	 * @param aSourceCustomerCategoryStructureId BCcDataId of item its data will be copied as initial values for the new
	 */
	@RequestMapping(value = "/readCustomerCategoryStructureDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerCategoryStructureDetailForNew(
			ModelMap aModelMap,
			@RequestParam("sourceCustomerCategoryStructureId") BCcDataId aSourceCustomerCategoryStructureId) {

		BCiCustomerCategoryStructureDetailOTO data = customerCategoryFacade.getCustomerCategoryStructureDetailForNew(
				aSourceCustomerCategoryStructureId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Creates new customer category structure
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerCategoryStructureITO the input data
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/createCustomerCategoryStructure" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createCustomerCategoryStructure(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerCategoryStructureITO aNewCustomerCategoryStructureITO,
			BindingResult aBindingResult) {
		BCcDataId customerCategoryStructureId = customerCategoryFacade.createCustomerCategoryStructure(aNewCustomerCategoryStructureITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, customerCategoryStructureId);
	}

	/**
	 * Modifies customer category structure
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerCategoryStructureITO data to be modified
	 */
	@RequestMapping(value = "/modifyCustomerCategoryStructure" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCustomerCategoryStructure(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerCategoryStructureITO aChangedCustomerCategoryStructureITO,
			BindingResult aBindingResult) {
		customerCategoryFacade.modifyCustomerCategoryStructure(aChangedCustomerCategoryStructureITO);
	}

	/**
	 * Delete detail
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerCategoryStructureId Identifier
	 * @param aChangeTimestamp Change Timestamp
	 */
	@RequestMapping(value = "/deleteCustomerCategoryStructure" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteCustomerCategoryStructure(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId", required = true) final BCcDataId aCustomerCategoryStructureId,
			@RequestParam(value = "changeTimestamp", required = true) final Long aChangeTimestamp) {
		customerCategoryFacade.deleteCustomerCategoryStructure(aCustomerCategoryStructureId, aChangeTimestamp);
	}

	/**
	 * Start transaction.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerCategoryStructureId BCcDataId
	 */
	@RequestMapping(value = "/startCustomerCategoryStructureTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startCustomerCategoryStructureTransaction(
			ModelMap aModelMap,
			@RequestParam("customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId) {

		BCiStartTransactionResultOTO data = customerCategoryFacade.startCustomerCategoryStructureTransaction(aCustomerCategoryStructureId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Rollback Customer Category Structure Transaction
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerCategoryStructureId BCcDataId
	 * @param aTransactionId Transaction Id
	 */
	@RequestMapping(value = "/rollbackCustomerCategoryStructureTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackCustomerCategoryStructureTransaction(
			ModelMap aModelMap,
			@RequestParam("customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId,
			@RequestParam("transactionId") BCcDataId aTransactionId) {

		customerCategoryFacade.rollbackCustomerCategoryStructureTransaction(aCustomerCategoryStructureId, aTransactionId);
	}

	//Customer category structure member dialog  ------------------------------------------------------------------------

	/**
	 * Gets Detail.
	 *
	 * @param aCustomerCategoryStructureId BCcDataId
	 * @param aCustomerCategoryId BCcDataId
	 * @param aTransactionId BCcDataId
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readCustomerCategoryStructureMemberDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerCategoryStructureMemberDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId", required = false) BCcDataId aCustomerCategoryStructureId,
			@RequestParam(value = "customerCategoryId") BCcDataId aCustomerCategoryId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId) {
		BCiCustomerCategoryStructureMemberDetailOTO data = customerCategoryFacade.getCustomerCategoryStructureMemberDetail(
				aCustomerCategoryStructureId,
				aCustomerCategoryId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify customer category structure member b ci customer category structure member modification result.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedCustomerCategoryStructureMemberITO the changed customer category structure member
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/modifyCustomerCategoryStructureMember" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCustomerCategoryStructureMember(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerCategoryStructureMemberITO aChangedCustomerCategoryStructureMemberITO,
			BindingResult aBindingResult) {
		BCiCustomerCategoryStructureMemberModificationResultOTO result = customerCategoryFacade.modifyCustomerCategoryStructureMember(
				aChangedCustomerCategoryStructureMemberITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Gets Detail for new.
	 *
	 * @param aCustomerCategoryStructureId BCcDataId
	 * @param aParentCustomerCategoryId BCcDataId
	 * @param aIsCustomerCategoryChannel boolean
	 * @param aTransactionId BCcDataId
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readCustomerCategoryStructureMemberDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerCategoryStructureMemberDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId", required = false) BCcDataId aCustomerCategoryStructureId,
			@RequestParam(value = "parentCustomerCategoryId", required = false) BCcDataId aParentCustomerCategoryId,
			@RequestParam(value = "isCustomerCategoryChannel", required = false) boolean aIsCustomerCategoryChannel,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {
		BCiCustomerCategoryStructureMemberDetailOTO data = customerCategoryFacade.getCustomerCategoryStructureMemberDetailForNew(
				aCustomerCategoryStructureId,
				aParentCustomerCategoryId,
				aIsCustomerCategoryChannel,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Create customer category structure member b ci customer category structure member modification result.
	 *
	 * @param aModelMap model map to fill in
	 * @param aNewCustomerCategoryStructureMemberITO the new customer category structure member
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/createCustomerCategoryStructureMember" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createCustomerCategoryStructureMember(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerCategoryStructureMemberITO aNewCustomerCategoryStructureMemberITO,
			BindingResult aBindingResult) {
		BCiCustomerCategoryStructureMemberModificationResultOTO result = customerCategoryFacade.createCustomerCategoryStructureMember(
				aNewCustomerCategoryStructureMemberITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Delete customer category structure member.
	 *
	 * @param aCustomerCategoryStructureId BCcDataId
	 * @param aCustomerCategoryId BCcDataId
	 * @param aTransactionId BCcDataId
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/deleteCustomerCategoryStructureMember" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteCustomerCategoryStructureMember(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId", required = false) BCcDataId aCustomerCategoryStructureId,
			@RequestParam(value = "customerCategoryId") BCcDataId aCustomerCategoryId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId) {
		customerCategoryFacade.deleteCustomerCategoryStructureMember(
				aCustomerCategoryStructureId,
				aCustomerCategoryId,
				aTransactionId);
	}

	/**
	 * Order customer category structure members.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aParentCustomerCategoryId the parent customer category id
	 * @param aCustomerCategoryIdList the customer category id list
	 * @param aTransactionId the transaction id
//	 * @param aBindingResult result
	 * @return the customer category structure member modification result
	 */
	@RequestMapping(value = "/orderCustomerCategoryStructureMembers" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void orderCustomerCategoryStructureMembers(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId,
			@RequestParam(value = "parentCustomerCategoryId") BCcDataId aParentCustomerCategoryId,
			@RequestParam(value = "customerCategoryIdList") List<BCcDataId> aCustomerCategoryIdList,
			@RequestParam(value = "transactionId", required = true) BCcDataId aTransactionId) {
		BCiCustomerCategoryStructureMemberModificationResultOTO result = customerCategoryFacade.orderCustomerCategoryStructureMembers(
				aCustomerCategoryStructureId,
				aParentCustomerCategoryId,
				aCustomerCategoryIdList,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Gets available parent customer category list.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aCustomerCategoryIdList the customer category id list
	 * @param aTransactionId the transaction id
	 */
	@RequestMapping(value = "/readAvailableParentCustomerCategoryList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableParentCustomerCategoryList(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId,
			@RequestParam(value = "customerCategoryId") BCcDataId aCustomerCategoryId,
			@RequestParam(value = "customerCategoryIdList") List<BCcDataId> aCustomerCategoryIdList,
			@RequestParam(value = "transactionId", required = true) BCcDataId aTransactionId) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = customerCategoryFacade.getAvailableParentCustomerCategoryList(
				aCustomerCategoryStructureId,
				aCustomerCategoryId,
				aTransactionId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available customer cluster list.
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readAvailableCustomerClusterList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerClusterList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = customerCategoryFacade.getAvailableCustomerClusterList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available customer category kpi list.
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readAvailableCustomerCategoryKpiList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerCategoryKpiList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = customerCategoryFacade.getAvailableCustomerCategoryKpiList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available data sources
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerCategoryStructureId customer category structure id
	 */
	@RequestMapping(value = "/readAvailableDataSourceList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableDataSourceList(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId) {
		List<BCnDataSourceType> list = customerCategoryFacade.getAvailableDataSourceList(aCustomerCategoryStructureId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available customer category structure state list.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerCategoryStructureId the customer category structure id
	 * @param aTransactionId the transaction id
	 */
	@RequestMapping(value = "/readAvailableCustomerCategoryStructureStateList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableCustomerCategoryStructureStateList(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {
		List<BCnCustomerCategoryStructureState> list = customerCategoryFacade.getAvailableCustomerCategoryStructureStateList(
				aCustomerCategoryStructureId,
				aTransactionId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	//Structure Planning Level List-------------------------------------------------------------------------------

	/**
	 * Get Customer Category Structure Planning Level List.
	 *
	 * @param aCustomerCategoryStructureId BCcDataId
	 * @param aDataSourceType BCnDataSourceType
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readCustomerCategoryStructurePlanningLevelList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerCategoryStructureDetail(
			ModelMap aModelMap,
			@RequestParam("customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId,
			@RequestParam("dataSourceType") BCnDataSourceType aDataSourceType) {
		List<BCiCustomerCategoryStructurePlanningLevelTreeItemOTO> data = customerCategoryFacade.getCustomerCategoryStructurePlanningLevelList(
				aCustomerCategoryStructureId,
				aDataSourceType);
		getJsonSerializer().fillConvertedList(aModelMap, data);
	}

	/**
	 * Modify Monthly Planning Instrument Input
	 *
	 * @param aCustomerCategoryStructureId aCustomerCategoryStructureId
	 * @param aDataSourceType aDataSourceType
	 * @param aCustomerCategoryIdList aCustomerCategoryIdList
	 */
	@RequestMapping(value = "/modifyCustomerCategoryStructurePlanningLevels" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyMonthlyPlanningInstrumentInput(
			ModelMap aModelMap,
			@RequestParam(value = "customerCategoryStructureId") BCcDataId aCustomerCategoryStructureId,
			@RequestParam(value = "dataSourceType") BCnDataSourceType aDataSourceType,
			@RequestParam(value = "customerCategoryIdList") List<BCcDataId> aCustomerCategoryIdList) {
		customerCategoryFacade.modifyCustomerCategoryStructurePlanningLevels(
				aCustomerCategoryStructureId,
				aDataSourceType,
				aCustomerCategoryIdList);
	}
}
