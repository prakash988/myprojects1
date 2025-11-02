package com.bcpraha.prj.psafs.pl.controller.paymentterm;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdChangedCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdNewCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcPaymentTermJsonController}
 * </p>
 * <p>
 * Description: Json controller for contact
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 11.10.2013 13:23:57
 */

@Controller
@RequestMapping(value = "/paymentTerm")
public class BCcPaymentTermJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCustomerPaymentTermFacade paymentTermFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* BROWSE */

	/**
	 * Read contacts.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer or <code>null</code>
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPaymentTermBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPaymentTermBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCustomerPaymentTermBrowseViewOTO browseView = this.paymentTermFacade.getCustomerPaymentTermBrowseView(aCustomerId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer or <code>null</code>
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readCustomerPaymentTermBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPaymentTermBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@RequestParam(value = "gridConfigCode", required = true) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerPaymentTermGridViewType viewType = BCnCustomerPaymentTermGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		paymentTermFacade.modifyCustomerPaymentTermGridConfiguration(aCustomerId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read contact data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer or <code>null</code>
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPaymentTermBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPaymentTermBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.paymentTermFacade.getCustomerPaymentTermBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Cancel Customer Payment Term.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermId Customer Payment Term Id
	 * @param aChangeTimestamp aChangeTimestamp
	 */
	@RequestMapping(value = "/cancelCustomerPaymentTerm" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void cancelCustomerPaymentTerm(ModelMap aModelMap,
			@RequestParam("customerPaymentTermId") BCcDataId aCustomerPaymentTermId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		this.paymentTermFacade.cancelCustomerPaymentTerm(aCustomerPaymentTermId, aChangeTimestamp);
	}

	/**
	 * Terminate Customer Payment Term.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermId Customer Payment Term Id
	 * @param aChangeTimestamp aChangeTimestamp
	 * @param aTerminationDate aTerminationDate
	 */
	@RequestMapping(value = "/terminateCustomerPaymentTerm" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void terminateCustomerPaymentTerm(ModelMap aModelMap,
			@RequestParam("customerPaymentTermId") BCcDataId aCustomerPaymentTermId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp,
			@RequestParam("terminationDate") Date aTerminationDate) {

		this.paymentTermFacade.terminateCustomerPaymentTerm(aCustomerPaymentTermId, aChangeTimestamp, aTerminationDate);
	}

	/**
	 * Release Customer Payment Term.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermId Customer Payment Term Id
	 * @param aChangeTimestamp aChangeTimestamp
	 */
	@RequestMapping(value = "/releaseCustomerPaymentTerm" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void releaseCustomerPaymentTerm(ModelMap aModelMap,
			@RequestParam("customerPaymentTermId") BCcDataId aCustomerPaymentTermId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		this.paymentTermFacade.releaseCustomerPaymentTerm(aCustomerPaymentTermId, aChangeTimestamp);
	}

	/* DIALOG */

	/**
	 * Get detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermId Customer Payment Term Id
	 */
	@RequestMapping(value = "/readCustomerPaymentTermDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPaymentTermDetail(
			ModelMap aModelMap,
			@RequestParam("customerPaymentTermId") BCcDataId aCustomerPaymentTermId) {
		BCiCustomerPaymentTermDetailOTO detailOTO = this.paymentTermFacade.getCustomerPaymentTermDetail(aCustomerPaymentTermId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detailOTO);
	}

	/**
	 * Create new.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId aCustomerId
	 */
	@RequestMapping(value = "/readCustomerPaymentTermDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPaymentTermDetailForNew(
			ModelMap aModelMap,
			@RequestParam("customerId") BCcDataId aCustomerId) {
		BCiCustomerPaymentTermDetailOTO detailOTO = this.paymentTermFacade.getCustomerPaymentTermDetailForNew(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detailOTO);
	}

	/**
	 * Update data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedCustomerPaymentTermITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCustomerPaymentTerm" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCustomerPaymentTerm(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerPaymentTermITO aChangedCustomerPaymentTermITO,
			BindingResult aBindingResult) {
		this.paymentTermFacade.modifyCustomerPaymentTerm(aChangedCustomerPaymentTermITO);
	}

	/**
	 * Create.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerPaymentTermITO aNewCustomerPaymentTermITO
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/createCustomerPaymentTerm" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerPaymentTerm(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerPaymentTermITO aNewCustomerPaymentTermITO,
			BindingResult aBindingResult) {

		BCcDataId id = paymentTermFacade.createCustomerPaymentTerm(aNewCustomerPaymentTermITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 */
	@RequestMapping(value = "/readAvailablePaymentTermLeadTimeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePaymentTermLeadTimeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId) {

		List<BCiKeyValueOTO<BCcDataId, Integer>> list = this.paymentTermFacade.getAvailablePaymentTermLeadTimeList(aCustomerId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 */
	@RequestMapping(value = "/readAvailablePaymentTermLeadTimeTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePaymentTermLeadTimeTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = this.paymentTermFacade.getAvailablePaymentTermLeadTimeTypeList(aCustomerId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}
}
