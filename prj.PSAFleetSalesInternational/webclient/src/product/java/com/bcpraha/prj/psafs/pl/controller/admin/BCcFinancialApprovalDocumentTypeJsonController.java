package com.bcpraha.prj.psafs.pl.controller.admin;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalDocumentTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiFinancialApprovalDocumentTypeFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCcgdChangedFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCcgdNewFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDocumentTypeJsonController}
 * </p>
 * <p>
 * Description: Financial Approval Document Type - JsonController
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 17.08.2022 16:14
 */
@Controller
@RequestMapping(value = "/admin/financialApproval/documentType")
public class BCcFinancialApprovalDocumentTypeJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiFinancialApprovalDocumentTypeFacade documentTypeFacade;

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
	@RequestMapping(value = "/readDocumentTypeBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDocumentTypeBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalDocumentTypeBrowseViewOTO browseView = documentTypeFacade.getFinancialApprovalDocumentTypeBrowseView(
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
	@RequestMapping(value = "/readDocumentTypeBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readDocumentTypeBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalDocumentTypeGridViewType viewType = BCnFinancialApprovalDocumentTypeGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		// the order is important: first call "merge" then "modify" otherwise the "merge" filters out properties added by the "modify" method
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		BCiGridConfigurationOTO modifiedConfiguration = documentTypeFacade.modifyFinancialApprovalDocumentTypeGridConfiguration(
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
	@RequestMapping(value = "/readDocumentTypeBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDocumentTypeBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = documentTypeFacade.getFinancialApprovalDocumentTypeBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}


	/* DETAIL ==================================================================================*/

	/**
	 * Gets financial approval document type detail
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalDocumentTypeId the identifier of the financial approval type
	 */
	@RequestMapping(value = "/readDocumentTypeDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDocumentTypeDetail(
			ModelMap aModelMap,
			@RequestParam(value = "documentTypeId", required = true) BCcDataId aFinancialApprovalDocumentTypeId) {

		BCiFinancialApprovalDocumentTypeDetailOTO detail = documentTypeFacade.getFinancialApprovalDocumentTypeDetail(
				aFinancialApprovalDocumentTypeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets financial approval document type detail for new
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readDocumentTypeDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDocumentTypeDetailForNew(ModelMap aModelMap) {

		BCiFinancialApprovalDocumentTypeDetailOTO detail = documentTypeFacade.getFinancialApprovalDocumentTypeDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates financial approval document type
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalDocumentTypeITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createDocumentType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createDocumentType(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdNewFinancialApprovalDocumentTypeITO aNewFinancialApprovalDocumentTypeITO,
			BindingResult aBindingResult) {

		BCcDataId dataId = documentTypeFacade.createFinancialApprovalDocumentType(
				aNewFinancialApprovalDocumentTypeITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, dataId);
	}

	/**
	 * Modifies financial approval document type
	 *
	 * @param aModelMap map with output data
	 * @param aChangedFinancialApprovalDocumentTypeITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyDocumentType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyDocumentType(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdChangedFinancialApprovalDocumentTypeITO aChangedFinancialApprovalDocumentTypeITO,
			BindingResult aBindingResult) {

		documentTypeFacade.modifyFinancialApprovalDocumentType(aChangedFinancialApprovalDocumentTypeITO);
	}

	/**
	 * Deletes financial approval authorization rule
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalDocumentTypeId the identifier of the financial approval authorization rule
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteDocumentType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteDocumentType(
			ModelMap aModelMap,
			@RequestParam(value = "documentTypeId", required = true) BCcDataId aFinancialApprovalDocumentTypeId,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
		{

			documentTypeFacade.deleteFinancialApprovalDocumentType(
					aFinancialApprovalDocumentTypeId, aChangeTimestamp);
		}
	}

}
