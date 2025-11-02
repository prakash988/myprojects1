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
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalRequestTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiFinancialApprovalRequestTypeFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCcgdChangedFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCcgdNewFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestTypeJsonController}
 * </p>
 * <p>
 * Description: Financial Approval Request Type - JsonController
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 18.08.2022 15:53
 */
	@Controller
	@RequestMapping(value = "/admin/financialApproval/requestType")
	public class BCcFinancialApprovalRequestTypeJsonController extends BCcAbstractJsonController {

		@Autowired
		private BCiFinancialApprovalRequestTypeFacade requestTypeFacade;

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
		@RequestMapping(value = "/readRequestTypeBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void readRequestTypeBrowseView(
				ModelMap aModelMap,
				@Valid BCcgdPsafsDataFilterITO aDataFilter,
				BindingResult aBindingResult) {

			BCiFinancialApprovalRequestTypeBrowseViewOTO browseView = requestTypeFacade.getFinancialApprovalRequestTypeBrowseView(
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
		@RequestMapping(value = "/readRequestTypeBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
				RequestMethod.GET, RequestMethod.POST
		})
		public void readRequestTypeBrowseViewDefaultGridConfiguration(
				ModelMap aModelMap,
				@Valid BCcgdPsafsDataFilterITO aDataFilter,
				BindingResult aBindingResult) {

			BCnFinancialApprovalRequestTypeGridViewType viewType = BCnFinancialApprovalRequestTypeGridViewType.valueOf(aDataFilter.getGridConfigCode());
			BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

			// the order is important: first call "merge" then "modify" otherwise the "merge" filters out properties added by the "modify" method
			BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
			BCiGridConfigurationOTO modifiedConfiguration = requestTypeFacade.modifyFinancialApprovalRequestTypeGridConfiguration(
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
		@RequestMapping(value = "/readRequestTypeBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void readRequestTypeBrowseViewExport(
				ModelMap aModelMap,
				@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
				BindingResult aBindingResult) {

			String processId = requestTypeFacade.getFinancialApprovalRequestTypeBrowseExportAsyncProcess(aDataFilter);
			getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
		}


		/* DETAIL ==================================================================================*/

		/**
		 * Gets financial approval document type detail
		 *
		 * @param aModelMap map with output data
		 * @param aFinancialApprovalRequestTypeId the identifier of the financial approval type
		 */
		@RequestMapping(value = "/readRequestTypeDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void readRequestTypeDetail(
				ModelMap aModelMap,
				@RequestParam(value = "requestTypeId", required = true) BCcDataId aFinancialApprovalRequestTypeId) {

			BCiFinancialApprovalRequestTypeDetailOTO detail = requestTypeFacade.getFinancialApprovalRequestTypeDetail(
					aFinancialApprovalRequestTypeId);
			getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
		}

		/**
		 * Gets financial approval document type detail for new
		 *
		 * @param aModelMap map with output data
		 */
		@RequestMapping(value = "/readRequestTypeDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void readRequestTypeDetailForNew(ModelMap aModelMap) {

			BCiFinancialApprovalRequestTypeDetailOTO detail = requestTypeFacade.getFinancialApprovalRequestTypeDetailForNew();
			getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
		}

		/**
		 * Creates financial approval document type
		 *
		 * @param aModelMap map with output data
		 * @param aNewFinancialApprovalRequestTypeITO data
		 * @param aBindingResult result of the validation process
		 */
		@RequestMapping(value = "/createRequestType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void createRequestType(
				ModelMap aModelMap,
				@Valid @ValidTO BCcgdNewFinancialApprovalRequestTypeITO aNewFinancialApprovalRequestTypeITO,
				BindingResult aBindingResult) {

			BCcDataId dataId = requestTypeFacade.createFinancialApprovalRequestType(
					aNewFinancialApprovalRequestTypeITO);
			getJsonSerializer().fillConvertedIdentifier(aModelMap, dataId);
		}

		/**
		 * Modifies financial approval document type
		 *
		 * @param aModelMap map with output data
		 * @param aChangedFinancialApprovalRequestTypeITO data
		 * @param aBindingResult result of the validation process
		 */
		@RequestMapping(value = "/modifyRequestType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void modifyRequestType(
				ModelMap aModelMap,
				@Valid @ValidTO BCcgdChangedFinancialApprovalRequestTypeITO aChangedFinancialApprovalRequestTypeITO,
				BindingResult aBindingResult) {

			requestTypeFacade.modifyFinancialApprovalRequestType(aChangedFinancialApprovalRequestTypeITO);
		}

		/**
		 * Deletes financial approval authorization rule
		 *
		 * @param aModelMap map with output data
		 * @param aFinancialApprovalRequestTypeId the identifier of the financial approval authorization rule
		 * @param aChangeTimestamp change time stamp
		 */
		@RequestMapping(value = "/deleteRequestType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
		public void deleteRequestType(
				ModelMap aModelMap,
				@RequestParam(value = "requestTypeId", required = true) BCcDataId aFinancialApprovalRequestTypeId,
				@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
			{

				requestTypeFacade.deleteFinancialApprovalRequestType(
						aFinancialApprovalRequestTypeId, aChangeTimestamp);
			}
		}

	}
