package com.bcpraha.prj.psafs.pl.controller.customer;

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

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSubsidiaryGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerSubsidiaryFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdChangedCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdNewCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryJsonController}
 * </p>
 * <p>
 * Description: Customer Subsidiary Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 09.02.2022 9:17
 */
@Controller
@RequestMapping(value = "/customerSubsidiary")
public class BCcCustomerSubsidiaryJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCustomerSubsidiaryFacade customerSubsidiaryFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	// CUSTOMER SUBSIDIARY BROWSE ---------------------------------------------------------------------------------------------------------

	/**
	 * Get list of currently filtered customer subsidiary and total count of available customer subsidiaries.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerSubsidiaryBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSubsidiaryBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCustomerSubsidiaryBrowseViewOTO data = this.customerSubsidiaryFacade.getCustomerSubsidiaryBrowseView(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readCustomerSubsidiaryBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerSubsidiaryBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@RequestParam(value = "gridConfigCode", required = true) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerSubsidiaryGridViewType viewType = BCnCustomerSubsidiaryGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		customerSubsidiaryFacade.modifyCustomerSubsidiaryGridConfiguration(
				aCustomerId,
				viewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customer subsidiary data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerSubsidiaryBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSubsidiaryBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerSubsidiaryFacade.getCustomerSubsidiaryBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Customer Subsidiary Data Import Template generate document
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerSubsidiaryDataImportTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSubsidiaryDataImportTemplate(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {

		String processId = this.customerSubsidiaryFacade.getCustomerSubsidiaryDataImportTemplateAsyncProcess(aCustomerId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Import Customer Subsidiary Data Process
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 * @param aDocumentId document id
	 */
	@RequestMapping(value = "/readImportCustomerSubsidiaryData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readImportCustomerSubsidiaryData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@RequestParam(value = "documentId", required = true) final BCcDataId aDocumentId) {

		String processId = this.customerSubsidiaryFacade.getImportCustomerSubsidiaryDataAsyncProcess(aCustomerId, aDocumentId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//CUSTOMER SUBSIDIARY DETAIL ------------------------------------------------------------------------------------------------------------

	/**
	 * Get customer subsidiary detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSubsidiaryId identifier of the customer subsidiary
	 */
	@RequestMapping(value = "/readCustomerSubsidiaryDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSubsidiaryDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerSubsidiaryId", required = true) BCcDataId aCustomerSubsidiaryId) {

		BCiCustomerSubsidiaryDetailOTO detail = this.customerSubsidiaryFacade.getCustomerSubsidiaryDetail(aCustomerSubsidiaryId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Get customer subsidiary detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerSubsidiaryDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSubsidiaryDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "customerId",required = false) BCcDataId aCustomerId) {

		BCiCustomerSubsidiaryDetailOTO detail = this.customerSubsidiaryFacade.getCustomerSubsidiaryDetailForNew(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Create customer subsidiary.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerSubsidiaryITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerSubsidiary" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createCustomerSubsidiary(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerSubsidiaryITO aNewCustomerSubsidiaryITO,
			BindingResult aBindingResult) {

		BCiCustomerSubsidiaryCreationResultOTO customerSubsidiaryCreationResultOTO = this.customerSubsidiaryFacade.createCustomerSubsidiary(
				aNewCustomerSubsidiaryITO);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerSubsidiaryCreationResultOTO);
	}

	/**
	 * Modify customer subsidiary.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerSubsidiaryITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCustomerSubsidiary" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void modifyCustomerSubsidiary(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerSubsidiaryITO aChangedCustomerSubsidiaryITO,
			BindingResult aBindingResult) {

		this.customerSubsidiaryFacade.modifyCustomerSubsidiary(aChangedCustomerSubsidiaryITO);
	}

	/**
	 * Deletes customer subsidiary detail of a given ID and a changeTimestamp.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSubsidiaryId identifier of the customer subsidiary
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteCustomerSubsidiary" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCustomerSubsidiary(
			ModelMap aModelMap,
			@RequestParam("customerSubsidiaryId") BCcDataId aCustomerSubsidiaryId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		this.customerSubsidiaryFacade.deleteCustomerSubsidiary(aCustomerSubsidiaryId, aChangeTimestamp);
	}

	/**
	 * Gets available customers to assigned as a subsidiary to the given customer
	 *
	 * @param aCustomerId the identifier of the customer
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSearchPattern search pattern
	 * @return customer list
	 */
	@RequestMapping(value = "/readAvailableSubsidiaryList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableSubsidiaryList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "validSince", required = true) Date aValidSince,
			@RequestParam(value = "validUntil", required = true) Date aValidUntil,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiCustomerSubsidiaryKeyValueOTO> list = this.customerSubsidiaryFacade.getAvailableSubsidiaryList(
				aCustomerId,
				aValidSince,
				aValidUntil,
				aSearchPattern);
		this.getJsonSerializer().fillConvertedList(aModelMap, list);
	}
}
