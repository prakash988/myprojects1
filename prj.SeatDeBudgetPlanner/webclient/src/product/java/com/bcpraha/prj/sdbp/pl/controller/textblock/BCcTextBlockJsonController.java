package com.bcpraha.prj.sdbp.pl.controller.textblock;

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
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionAvailableTocTextBlockGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTocTextBlockGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTocTextBlockPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdbp.bl.facade.admin.BCiTocTextBlockFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCcgdChangedTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCcgdNewTocTextBlockITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary.BCiTocTextBlockPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCcgdChangedPromoteActionTocDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionAvailableTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpDataFilterITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcTextBlockJsonController}
 * </p>
 * <p>
 * Description: Car Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 15.09.2022 12:00
 */
@Controller
@RequestMapping("textBlock")
public class BCcTextBlockJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiTocTextBlockFacade textBlockFacade;

	@Autowired
	private BCiPromoteActionFacade promoteActionFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Reads browse view.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTocTextBlockBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTocTextBlockBrowse(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiTocTextBlockBrowseViewOTO browseView = this.textBlockFacade.getTocTextBlockBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting the grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTocTextBlockBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTocTextBlockBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnTocTextBlockGridViewType gridViewType = BCnTocTextBlockGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = textBlockFacade.modifyTocTextBlockGridConfiguration(gridViewType, configuration);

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
	@RequestMapping(value = "/readTocTextBlockBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTocTextBlockBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.textBlockFacade.getTocTextBlockBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Available list for filter
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterTocCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterTocCategoryList(ModelMap aModelMap) {

		List<BCiKeyValueOTO<String, String>> d = textBlockFacade.getAvailableFilterTocCategoryList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	// Detail -----------------------------------------------------------------------------------

	/**
	 * Gets detail
	 *
	 * @param aModelMap map with output data
	 * @param aTocTextBlockId Identifier
	 */
	@RequestMapping(value = "/readTocTextBlockDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTocTextBlockDetail(
			ModelMap aModelMap,
			@RequestParam(value = "tocTextBlockId", required = true) final BCcDataId aTocTextBlockId) {
		BCiTocTextBlockDetailOTO detail = textBlockFacade.getTocTextBlockDetail(aTocTextBlockId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail for new
	 *
	 * @param aModelMap map with output data
	 * @param aSourceTocTextBlockId Identifier
	 */
	@RequestMapping(value = "/readTocTextBlockDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTocTextBlockDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "sourceTocTextBlockId", required = false) final BCcDataId aSourceTocTextBlockId) {
		BCiTocTextBlockDetailOTO detail = textBlockFacade.getTocTextBlockDetailForNew(aSourceTocTextBlockId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Create detail
	 *
	 * @param aModelMap map with output data
	 * @param aNewTocTextBlockITO new ITO
	 * @param aBindingResult binding
	 */
	@RequestMapping(value = "/createTocTextBlock" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createTocTextBlock(
			ModelMap aModelMap,
			@Valid BCcgdNewTocTextBlockITO aNewTocTextBlockITO,
			BindingResult aBindingResult) {
		BCcDataId detailId = textBlockFacade.createTocTextBlock(aNewTocTextBlockITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, detailId);
	}

	/**
	 * Modify detail
	 *
	 * @param aModelMap map with output data
	 * @param aChangedTocTextBlockITO changed ITO
	 * @param aBindingResult binding
	 */
	@RequestMapping(value = "/modifyTocTextBlock" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyTocTextBlock(
			ModelMap aModelMap,
			@Valid BCcgdChangedTocTextBlockITO aChangedTocTextBlockITO,
			BindingResult aBindingResult) {
		textBlockFacade.modifyTocTextBlock(aChangedTocTextBlockITO);
	}

	/**
	 * Delete detail
	 *
	 * @param aModelMap map with output data
	 * @param aTocTextBlockId Identifier
	 * @param aChangeTimestamp Change Timestamp
	 */
	@RequestMapping(value = "/deleteTocTextBlock" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteTocTextBlock(
			ModelMap aModelMap,
			@RequestParam(value = "tocTextBlockId", required = true) final BCcDataId aTocTextBlockId,
			@RequestParam(value = "changeTimestamp", required = true) final Long aChangeTimestamp) {
		textBlockFacade.deleteTocTextBlock(aTocTextBlockId, aChangeTimestamp);
	}

	/**
	 * Available list of categories
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableTocCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableTocCategoryList(ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> d = textBlockFacade.getAvailableTocCategoryList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	//Toc TextBlock Promote Action Browse SlaveTab
	/**
	 * Reads browse view.
	 *
	 * @param aModelMap map with output data
	 * @param aTocTextBlockId identifier of the TOC text block
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTocTextBlockPromoteActionBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTocTextBlockPromoteActionBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "tocTextBlockId", required = true) final BCcDataId aTocTextBlockId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiTocTextBlockPromoteActionBrowseViewOTO browseView = this.textBlockFacade.getTocTextBlockPromoteActionBrowseView(aTocTextBlockId, aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}


	/**
	 * Information for setting the grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTocTextBlockPromoteActionBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTocTextBlockPromoteActionBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnTocTextBlockPromoteActionGridViewType gridViewType = BCnTocTextBlockPromoteActionGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = textBlockFacade.modifyTocTextBlockPromoteActionGridConfiguration(gridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aTocTextBlockId identifier of the TOC text block
	 * @param aFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTocTextBlockPromoteActionBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTocTextBlockPromoteActionBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "tocTextBlockId", required = true) final BCcDataId aTocTextBlockId,
			@Valid BCcgdSeatdebpExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = this.textBlockFacade.getTocTextBlockPromoteActionBrowseExportAsyncProcess(aTocTextBlockId, aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//Promote Action Toc Data slave tab

	/* HPTASK simon.kohout 07.10.2022 12:39 these methods should be part of the promoteActionJsonController.... */

	/**
	 * Read Promote Action budget Plan Template export.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId Id
	 * @param aDocumentType document type
	 */
	@RequestMapping(value = "/readPromoteActionTocDocument" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoteActionBudgetPlanTemplateExport(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId") BCcDataId aPromoteActionVersionId,
			@RequestParam(value = "documentType") BCnPromoteActionSectionDocumentType aDocumentType) {

		String processId = promoteActionFacade.getPromoteActionTocDocumentAsyncProcess(aPromoteActionVersionId, aDocumentType);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets tab data
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId Identifier
	 * @return the data
	 */
	@RequestMapping(value = "/readPromoteActionTocData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionTocData(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId", required = true) final BCcDataId aPromoteActionVersionId) {
		BCiPromoteActionTocDataOTO detail = promoteActionFacade.getPromoteActionTocData(aPromoteActionVersionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Reads browse view.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId id
	 * @param aTransactionId id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionAvailableTocTextBlockBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionAvailableTocTextBlockBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId", required = true) final BCcDataId aPromoteActionVersionId,
			@RequestParam(value = "transactionId", required = false) final BCcDataId aTransactionId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiPromoteActionAvailableTocTextBlockBrowseViewOTO browseView = this.promoteActionFacade.getPromoteActionAvailableTocTextBlockBrowseView(
				aPromoteActionVersionId,
				aTransactionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting the grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionAvailableTocTextBlockBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionAvailableTocTextBlockBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId", required = true) final BCcDataId aPromoteActionVersionId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnPromoteActionAvailableTocTextBlockGridViewType gridViewType = BCnPromoteActionAvailableTocTextBlockGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = promoteActionFacade.modifyPromoteActionAvailableTocTextBlockGridConfiguration(
				aPromoteActionVersionId,
				gridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId id
	 * @param aTransactionId id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionAvailableTocTextBlockBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionAvailableTocTextBlockBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId", required = true) final BCcDataId aPromoteActionVersionId,
			@RequestParam(value = "transactionId", required = false) final BCcDataId aTransactionId,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.promoteActionFacade.getPromoteActionAvailableTocTextBlockBrowseExportAsyncProcess(
				aPromoteActionVersionId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Start transaction
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId Identifier
	 * @param aExcludedTocTextBlockIdList id list
	 * @return the data
	 */
	@RequestMapping(value = "/startPromoteActionTocTextBlockSelectionTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startPromoteActionTocTextBlockSelectionTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId") final BCcDataId aPromoteActionVersionId,
			@RequestParam(value = "excludedTocTextBlockIdList") final List<BCcDataId> aExcludedTocTextBlockIdList) {
		BCcDataId id = promoteActionFacade.startPromoteActionTocTextBlockSelectionTransaction(
				aPromoteActionVersionId,
				aExcludedTocTextBlockIdList);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}

	/**
	 * Select
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId Identifier
	 * @param aTransactionId Identifier
	 * @param aTocTextBlockId Identifier
	 * @return the data
	 */
	@RequestMapping(value = "/selectPromoteActionTocTextBlock" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void selectPromoteActionTocTextBlock(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId") final BCcDataId aPromoteActionVersionId,
			@RequestParam(value = "transactionId") final BCcDataId aTransactionId,
			@RequestParam(value = "tocTextBlockId") final BCcDataId aTocTextBlockId) {
		promoteActionFacade.selectPromoteActionTocTextBlock(aPromoteActionVersionId, aTransactionId, aTocTextBlockId);
	}

	/**
	 * Deselect
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId Identifier
	 * @param aTransactionId Identifier
	 * @param aTocTextBlockId Identifier
	 * @return the data
	 */
	@RequestMapping(value = "/deselectPromoteActionTocTextBlock" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deselectPromoteActionTocTextBlock(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId") final BCcDataId aPromoteActionVersionId,
			@RequestParam(value = "transactionId") final BCcDataId aTransactionId,
			@RequestParam(value = "tocTextBlockId") final BCcDataId aTocTextBlockId) {
		promoteActionFacade.deselectPromoteActionTocTextBlock(aPromoteActionVersionId, aTransactionId, aTocTextBlockId);
	}

	/**
	 * Rollback
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId Identifier
	 * @param aTransactionId Identifier
	 * @return the data
	 */
	@RequestMapping(value = "/rollbackPromoteActionTocTextSelectionTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackPromoteActionTocTextSelectionTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId") final BCcDataId aPromoteActionVersionId,
			@RequestParam(value = "transactionId") final BCcDataId aTransactionId) {
		promoteActionFacade.rollbackPromoteActionTocTextSelectionTransaction(aPromoteActionVersionId, aTransactionId);
	}

	/**
	 * Get selected list
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId Identifier
	 * @param aTransactionId Identifier
	 * @return the data
	 */
	@RequestMapping(value = "/getNewPromoteActionTocTextBlockItemList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getNewPromoteActionTocTextBlockItemList(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId") final BCcDataId aPromoteActionVersionId,
			@RequestParam(value = "transactionId") final BCcDataId aTransactionId) {
		List<BCiPromoteActionTocTextBlockItemOTO> list = promoteActionFacade.getNewPromoteActionTocTextBlockItemList(
				aPromoteActionVersionId,
				aTransactionId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Save
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionTocDataITO ITO object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyPromoteActionTocData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyPromoteActionTocData(
			ModelMap aModelMap,
			@Valid BCcgdChangedPromoteActionTocDataITO aPromoteActionTocDataITO,
			BindingResult aBindingResult) {
		promoteActionFacade.modifyPromoteActionTocData(aPromoteActionTocDataITO);
	}
}
