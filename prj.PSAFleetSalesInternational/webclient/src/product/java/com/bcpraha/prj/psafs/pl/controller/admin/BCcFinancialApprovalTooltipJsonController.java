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

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTooltipGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiFinancialApprovalTooltipFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCcgdChangedFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCcgdNewFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTooltipJsonController}
 * </p>
 * <p>
 * Description: Financial Approval Tooltip Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 11.10.2022 15:45
 */
@Controller
@RequestMapping(value = "/admin/financialApproval/tooltip")
public class BCcFinancialApprovalTooltipJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiFinancialApprovalTooltipFacade tooltipFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* BROWSE ==================================================================================*/

	/**
	 * Gets financial approval document type browse view
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTooltipBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readTooltipBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalTooltipBrowseViewOTO browseView = tooltipFacade.getFinancialApprovalTooltipBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTooltipBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTooltipBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalTooltipGridViewType viewType = BCnFinancialApprovalTooltipGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		// the order is important: first call "merge" then "modify" otherwise the "merge" filters out properties added by the "modify" method
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		BCiGridConfigurationOTO modifiedConfiguration = tooltipFacade.modifyFinancialApprovalTooltipGridConfiguration(
				viewType,
				mergedConfiguration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, modifiedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTooltipBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readTooltipBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = tooltipFacade.getFinancialApprovalTooltipBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/* DETAIL ==================================================================================*/

	/**
	 * Gets detail
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTooltipId the identifier
	 */
	@RequestMapping(value = "/readFinancialApprovalTooltipDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalTooltipDetail(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTooltipId", required = true) BCcDataId aFinancialApprovalTooltipId) {

		BCiFinancialApprovalTooltipDetailOTO detail = tooltipFacade.getFinancialApprovalTooltipDetail(
				aFinancialApprovalTooltipId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail for new
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readFinancialApprovalTooltipDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancialApprovalTooltipDetailForNew(ModelMap aModelMap) {

		BCiFinancialApprovalTooltipDetailOTO detail = tooltipFacade.getFinancialApprovalTooltipDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates financial approval
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalTooltipITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createFinancialApprovalTooltip" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createFinancialApprovalTooltip(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdNewFinancialApprovalTooltipITO aNewFinancialApprovalTooltipITO,
			BindingResult aBindingResult) {

		BCcDataId dataId = tooltipFacade.createFinancialApprovalTooltip(
				aNewFinancialApprovalTooltipITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, dataId);
	}

	/**
	 * Modifies financial approval
	 *
	 * @param aModelMap map with output data
	 * @param aChangedFinancialApprovalTooltipITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyFinancialApprovalTooltip" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyFinancialApprovalTooltip(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdChangedFinancialApprovalTooltipITO aChangedFinancialApprovalTooltipITO,
			BindingResult aBindingResult) {

		tooltipFacade.modifyFinancialApprovalTooltip(aChangedFinancialApprovalTooltipITO);
	}

	/**
	 * Deletes
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTooltipId the identifier
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteFinancialApprovalTooltip" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteFinancialApprovalTooltip(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTooltipId", required = true) BCcDataId aFinancialApprovalTooltipId,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
		{
			tooltipFacade.deleteFinancialApprovalTooltip(
					aFinancialApprovalTooltipId, aChangeTimestamp);
		}
	}

	/**
	 * Gets available list
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalTooltipId the identifier
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalFieldTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFinancialApprovalFieldTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "financialApprovalTooltipId", required = false) BCcDataId aFinancialApprovalTooltipId) {

		List<BCnFinancialApprovalFieldType> list = tooltipFacade.getAvailableFinancialApprovalFieldTypeList(aFinancialApprovalTooltipId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

}
