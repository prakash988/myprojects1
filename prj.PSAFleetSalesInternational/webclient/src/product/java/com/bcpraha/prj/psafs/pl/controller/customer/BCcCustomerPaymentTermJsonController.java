package com.bcpraha.prj.psafs.pl.controller.customer;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdCustomerPaymentTermApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermApprovalGridConfigurationOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermJsonController}
 * </p>
 * <p>
 * Description: Controller for Payment Term Lead Time
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 06.05.2021 13:09
 */
@Controller
@RequestMapping(value = "/customer/paymentTerm")
public class BCcCustomerPaymentTermJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCustomerPaymentTermFacade customerPaymentTermFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read grid data.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermApprovalId aCustomerPaymentTermApprovalId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPaymentTermApprovalBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerPaymentTermApprovalId", required = false) BCcDataId aCustomerPaymentTermApprovalId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiCustomerPaymentTermApprovalBrowseViewOTO browseViewOTO = customerPaymentTermFacade.getCustomerPaymentTermApprovalBrowseView(
				aCustomerPaymentTermApprovalId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermApprovalId aCustomerPaymentTermApprovalId
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPaymentTermApprovalBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerPaymentTermApprovalGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerPaymentTermApprovalId", required = false) BCcDataId aCustomerPaymentTermApprovalId,
			@RequestParam(value = "gridConfigCode", required = true) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerPaymentTermApprovalGridViewType viewType = BCnCustomerPaymentTermApprovalGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		// the order is important: first call "merge" then "modify" otherwise the "merge" filters out properties added by the "modify" method
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		BCiCustomerPaymentTermApprovalGridConfigurationOTO modifiedConfiguration = customerPaymentTermFacade.modifyCustomerPaymentTermApprovalGridConfiguration(
				aCustomerPaymentTermApprovalId,
				viewType,
				mergedConfiguration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, modifiedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermApprovalId aCustomerPaymentTermApprovalId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPaymentTermApprovalBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPaymentTermLeadTimeBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerPaymentTermApprovalId", required = false) BCcDataId aCustomerPaymentTermApprovalId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult
			aBindingResult) {
		String processId = customerPaymentTermFacade.getCustomerPaymentTermApprovalBrowseExportAsyncProcess(
				aCustomerPaymentTermApprovalId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Modifies customer payment term approval authorization.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermApprovalAuthorizationDetailITO the input data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCustomerPaymentTermApprovalAuthorization" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCustomerPaymentTermApprovalAuthorization(
			ModelMap aModelMap,
			@Valid BCcgdCustomerPaymentTermApprovalAuthorizationITO aCustomerPaymentTermApprovalAuthorizationDetailITO,
			BindingResult aBindingResult) {

		customerPaymentTermFacade.modifyCustomerPaymentTermApprovalAuthorization(aCustomerPaymentTermApprovalAuthorizationDetailITO);
	}

	/**
	 * Gets customer payment term approval authorization detail.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPaymentTermApprovalAuthorizationId customer payment term approval authorization id
	 */
	@RequestMapping(value = "/readCustomerPaymentTermApprovalDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPaymentTermApprovalDetail(
			ModelMap aModelMap,
			@RequestParam(value = "authorizationId", required = true) BCcDataId aCustomerPaymentTermApprovalAuthorizationId
	) {

		BCiCustomerPaymentTermApprovalAuthorizationDetailOTO detail = customerPaymentTermFacade.getCustomerPaymentTermApprovalDetail(
				aCustomerPaymentTermApprovalAuthorizationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}
}
