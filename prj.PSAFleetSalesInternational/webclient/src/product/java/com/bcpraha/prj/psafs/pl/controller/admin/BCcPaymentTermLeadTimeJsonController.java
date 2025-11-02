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
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdChangedPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdNewPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeJsonController}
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
@RequestMapping(value = "/paymentTermLeadTime")
public class BCcPaymentTermLeadTimeJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPaymentTermFacade paymentTermFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read grid data.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPaymentTermLeadTimeBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {
		BCiPaymentTermLeadTimeBrowseViewOTO browseViewOTO = paymentTermFacade.getPaymentTermLeadTimeBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPaymentTermLeadTimeBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode") String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnPaymentTermLeadTimeGridViewType viewType = BCnPaymentTermLeadTimeGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		paymentTermFacade.modifyPaymentTermLeadTimeConfiguration(viewType, configuration);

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
	@RequestMapping(value = "/readPaymentTermLeadTimeBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {
		String processId = paymentTermFacade.getPaymentTermLeadTimeBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = paymentTermFacade.getAvailableFilterMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aPaymentTermLeadTimeId ID
	 */
	@RequestMapping(value = "/readPaymentTermLeadTimeDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeDetail(
			ModelMap aModelMap,
			@RequestParam(value = "paymentTermLeadTimeId", required = true) final BCcDataId aPaymentTermLeadTimeId) {

		BCiPaymentTermLeadTimeDetailOTO detailOTO = paymentTermFacade.getPaymentTermLeadTimeDetail(aPaymentTermLeadTimeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detailOTO);
	}

	/**
	 * Gets template for a creation.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPaymentTermLeadTimeDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPaymentTermLeadTimeDetailForNew(ModelMap aModelMap) {
		BCiPaymentTermLeadTimeDetailOTO detailOTO = paymentTermFacade.getPaymentTermLeadTimeDetailForNew();
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, detailOTO);
	}

	/**
	 * Create
	 *
	 * @param aModelMap map with output data
	 * @param aNewPaymentTermLeadTimeITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createPaymentTermLeadTime" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createPaymentTermLeadTime(ModelMap aModelMap, @Valid BCcgdNewPaymentTermLeadTimeITO aNewPaymentTermLeadTimeITO, BindingResult aBindingResult) {

		BCcDataId dealerDocumentId = paymentTermFacade.createPaymentTermLeadTime(aNewPaymentTermLeadTimeITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, dealerDocumentId);
	}

	/**
	 * Update
	 *
	 * @param aModelMap map with output data
	 * @param aChangedPaymentTermLeadTimeITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePaymentTermLeadTime" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updatePaymentTermLeadTime(
			ModelMap aModelMap,
			@Valid BCcgdChangedPaymentTermLeadTimeITO aChangedPaymentTermLeadTimeITO,
			BindingResult aBindingResult) {

		paymentTermFacade.modifyPaymentTermLeadTime(aChangedPaymentTermLeadTimeITO);
	}

	/**
	 * Delete
	 *
	 * @param aModelMap map with output data
	 * @param aChangeTimestamp change timestamp
	 * @param aPaymentTermLeadTimeId ID to delete
	 */
	@RequestMapping(value = "/deletePaymentTermLeadTime" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deletePaymentTermLeadTime(ModelMap aModelMap,
			@RequestParam(value = "paymentTermLeadTimeId") final BCcDataId aPaymentTermLeadTimeId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {

		paymentTermFacade.deletePaymentTermLeadTime(aPaymentTermLeadTimeId, aChangeTimestamp);
	}
}
