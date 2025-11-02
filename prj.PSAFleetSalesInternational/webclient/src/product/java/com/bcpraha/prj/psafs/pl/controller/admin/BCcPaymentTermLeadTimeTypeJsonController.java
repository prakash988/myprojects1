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
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdChangedPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdNewPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcPaymentTermLeadTimeTypeJsonController}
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
@RequestMapping(value = "/paymentTermLeadTimeType")
public class BCcPaymentTermLeadTimeTypeJsonController extends BCcAbstractJsonController {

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
	@RequestMapping(value = "/readPaymentTermLeadTimeTypeBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeTypeBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {
		BCiPaymentTermLeadTimeTypeBrowseViewOTO browseViewOTO = paymentTermFacade.getPaymentTermLeadTimeTypeBrowseView(aDataFilter);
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
	@RequestMapping(value = "/readPaymentTermLeadTimeTypeBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeTypeBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode") String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnPaymentTermLeadTimeTypeGridViewType viewType = BCnPaymentTermLeadTimeTypeGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		paymentTermFacade.modifyPaymentTermLeadTimeTypeConfiguration(viewType, configuration);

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
	@RequestMapping(value = "/readPaymentTermLeadTimeTypeBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeTypeBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {
		String processId = paymentTermFacade.getPaymentTermLeadTimeTypeBrowseExportAsyncProcess(aDataFilter);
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
	 * @param aPaymentTermLeadTimeTypeId ID
	 */
	@RequestMapping(value = "/readPaymentTermLeadTimeTypeDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPaymentTermLeadTimeTypeDetail(
			ModelMap aModelMap,
			@RequestParam(value = "paymentTermLeadTimeTypeId", required = true) final BCcDataId aPaymentTermLeadTimeTypeId) {

		BCiPaymentTermLeadTimeTypeDetailOTO detailOTO = paymentTermFacade.getPaymentTermLeadTimeTypeDetail(aPaymentTermLeadTimeTypeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detailOTO);
	}

	/**
	 * Gets template for a creation.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPaymentTermLeadTimeTypeDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPaymentTermLeadTimeTypeDetailForNew(ModelMap aModelMap) {
		BCiPaymentTermLeadTimeTypeDetailOTO detailOTO = paymentTermFacade.getPaymentTermLeadTimeTypeDetailForNew();
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, detailOTO);
	}

	/**
	 * Create
	 *
	 * @param aModelMap map with output data
	 * @param aNewPaymentTermLeadTimeTypeITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createPaymentTermLeadTimeType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createPaymentTermLeadTimeType(ModelMap aModelMap, @Valid BCcgdNewPaymentTermLeadTimeTypeITO aNewPaymentTermLeadTimeTypeITO, BindingResult aBindingResult) {

		BCcDataId dealerDocumentId = paymentTermFacade.createPaymentTermLeadTimeType(aNewPaymentTermLeadTimeTypeITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, dealerDocumentId);
	}

	/**
	 * Update
	 *
	 * @param aModelMap map with output data
	 * @param aChangedPaymentTermLeadTimeTypeITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePaymentTermLeadTimeType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updatePaymentTermLeadTimeType(
			ModelMap aModelMap,
			@Valid BCcgdChangedPaymentTermLeadTimeTypeITO aChangedPaymentTermLeadTimeTypeITO,
			BindingResult aBindingResult) {

		paymentTermFacade.modifyPaymentTermLeadTimeType(aChangedPaymentTermLeadTimeTypeITO);
	}

	/**
	 * Delete
	 *
	 * @param aModelMap map with output data
	 * @param aChangeTimestamp change timestamp
	 * @param aPaymentTermLeadTimeTypeId ID to delete
	 */
	@RequestMapping(value = "/deletePaymentTermLeadTimeType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deletePaymentTermLeadTimeType(ModelMap aModelMap,
			@RequestParam(value = "paymentTermLeadTimeTypeId") final BCcDataId aPaymentTermLeadTimeTypeId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {

		paymentTermFacade.deletePaymentTermLeadTimeType(aPaymentTermLeadTimeTypeId, aChangeTimestamp);
	}
}
