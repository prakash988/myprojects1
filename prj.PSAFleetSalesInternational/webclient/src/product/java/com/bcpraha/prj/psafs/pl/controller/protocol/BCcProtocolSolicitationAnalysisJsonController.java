package com.bcpraha.prj.psafs.pl.controller.protocol;

import java.math.BigDecimal;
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
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationAnalysisCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisTreeItemType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolSolicitationAnalysisFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestExecutionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisJsonController}
 * </p>
 * <p>
 * Description: Json controller for protocol solicitation analysis tab
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ilja.meleskevic
 * @date 15/11/2023 14:12
 */

@Controller
@RequestMapping(value = "/protocolSolicitationAnalysis")
public class BCcProtocolSolicitationAnalysisJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProtocolSolicitationAnalysisFacade protocolSolicitationAnalysisFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read Protocol solicitation analysis filter
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationAnalysisFilterITO filter with given fields
	 */
	@RequestMapping(value = "/readProtocolSolicitationAnalysisFilter" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolSolicitationAnalysisFilter(
			ModelMap aModelMap,
			@RequestParam(value = "filter", required = false) BCiProtocolSolicitationAnalysisFilterITO aProtocolSolicitationAnalysisFilterITO) {

		BCiProtocolSolicitationAnalysisFilterOTO result = protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisFilter(
				aProtocolSolicitationAnalysisFilterITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);

	}

	/**
	 * Read Protocol solicitation analysis data.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request (optional)
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolSolicitationAnalysisBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolSolicitationAnalysisBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam(value = "scoringGroupChangeRequestId", required = false) BCcDataId aScoringGroupChangeRequestId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO result = this.protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisCarModelBrowseView(
				aScoringGroupId,
				aScoringGroupChangeRequestId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read Protocol Solicitation Analysis data export.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request (optional)
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolSolicitationAnalysisCarModelBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolSolicitationAnalysisCarModelBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam(value = "scoringGroupChangeRequestId", required = false) BCcDataId aScoringGroupChangeRequestId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisCarModelBrowseExportAsyncProcess(
				aScoringGroupId,
				aScoringGroupChangeRequestId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Information for setting  browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request (optional)
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolSolicitationAnalysisBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolSolicitationAnalysisBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam(value = "scoringGroupChangeRequestId", required = false) BCcDataId aScoringGroupChangeRequestId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolSolicitationAnalysisCarModelGridViewType viewType = BCnProtocolSolicitationAnalysisCarModelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(viewType);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		configuration = protocolSolicitationAnalysisFacade.modifyProtocolSolicitationAnalysisCarModelGridConfiguration(
				aScoringGroupId,
				aScoringGroupChangeRequestId,
				viewType,
				mergedConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, configuration);
	}

	/**
	 * Read Protocol Solicitation Analysis export.
	 *
	 * @param aModelMap map with output data`
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request (optional)
	 * @param aFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolSolicitationAnalysisBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolSolicitationAnalysisBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam(value = "scoringGroupChangeRequestId", required = false) BCcDataId aScoringGroupChangeRequestId,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisCarModelBrowseExportAsyncProcess(
				aScoringGroupId,
				aScoringGroupChangeRequestId,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get market list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> result = protocolSolicitationAnalysisFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Get mandant list.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId) {

		List<BCiMandantKeyValueOTO> result = protocolSolicitationAnalysisFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Get Available Scoring Group List
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId the market id
	 * @param aMandantId the mandant id
	 */
	@RequestMapping(value = "/readAvailableScoringGroupList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableScoringGroupList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId) {

		List<BCiKeyValueOTO<BCcDataId, String>> result = protocolSolicitationAnalysisFacade.getAvailableScoringGroupList(aMarketId, aMandantId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/* Tree analysis */

	/**
	 * Gets protocol solicitation analysis tree data
	 * @param aModelMap map with output data
	 * @param aScoringGroupId the scoring group id
	 */
	@RequestMapping(value = "/readProtocolSolicitationAnalysisTreeData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolSolicitationAnalysisTreeData(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId) {

		BCiProtocolSolicitationAnalysisTreeDataOTO result = this.protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisTreeData(
				aScoringGroupId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Gets protocol solicitation analysis tree item
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId the scoring group id
	 * @param aCarModelId car model id
	 * @param aParentItemType parent item type (parent type - it defines the item entity)
	 * @param aParentItemId parent item id (id of related entity)
	 */
	@RequestMapping(value = "/readProtocolSolicitationAnalysisTreeItemList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolSolicitationAnalysisTreeItemList(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "parentItemType") BCnProtocolSolicitationAnalysisTreeItemType aParentItemType,
			@RequestParam(value = "parentItemId") BCcDataId aParentItemId) {

		List<BCiProtocolSolicitationAnalysisTreeItemOTO> result = this.protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisTreeItemList(
				aScoringGroupId,
				aCarModelId,
				aParentItemType,
				aParentItemId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/* Scoring group change request */

	/**
	 * Creates scoring group change request
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupChangeRequestITO the scoring group change request data
	 */
	@RequestMapping(value = "/createScoringGroupChangeRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createScoringGroupChangeRequest(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupChangeRequestITO") BCiScoringGroupChangeRequestITO aScoringGroupChangeRequestITO) {

		BCcDataId scoringGroupChangeRequestId = protocolSolicitationAnalysisFacade.createScoringGroupChangeRequest(
				aScoringGroupChangeRequestITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, scoringGroupChangeRequestId);

	}

	/**
	 * Deletes scoring group change request
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/cancelScoringGroupChangeRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void cancelScoringGroupChangeRequest(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupChangeRequestId") BCcDataId aScoringGroupChangeRequestId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		this.protocolSolicitationAnalysisFacade.cancelScoringGroupChangeRequest(
				aScoringGroupChangeRequestId, aChangeTimestamp);
	}

	//

	/**
	 * Get Available Scoring Group List
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId the identifier of the scoring group
	 */
	@RequestMapping(value = "/readAvailableCarModelSetList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelSetList(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId) {

		List<BCiKeyValueOTO<BCcDataId, String>> result = protocolSolicitationAnalysisFacade.getAvailableCarModelSetList(aScoringGroupId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets data for change request approval
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group
	 */

	@RequestMapping(value = "/readScoringGroupChangeRequestExecutionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readScoringGroupChangeRequestExecutionData(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupChangeRequestId") BCcDataId aScoringGroupChangeRequestId) {

		BCiScoringGroupChangeRequestExecutionDataOTO result = this.protocolSolicitationAnalysisFacade.getScoringGroupChangeRequestExecutionData(
				aScoringGroupChangeRequestId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Approve scoring group change request
	 * @param aModelMap map with output data
	 * @param aScoringGroupChangeRequestExecutionDataITO scoring group change request approval data ITO
	 */

	@RequestMapping(value = "/executeScoringGroupChangeRequest" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void executeScoringGroupChangeRequest(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupChangeRequestExecutionDataITO") BCiScoringGroupChangeRequestExecutionDataITO aScoringGroupChangeRequestExecutionDataITO) {

		BCiModificationResultOTO result = this.protocolSolicitationAnalysisFacade.executeScoringGroupChangeRequest(
				aScoringGroupChangeRequestExecutionDataITO);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modifies scoring group change request car model discount
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupChangeRequestId the identifier of the scoring group change request
	 * @param aScoringGroupProtocolTypeId the identifier of the scoring group protocol type id
	 * @param aCarModelId the identifier of the car model
	 * @param aDiscount discount
	 * @param aChangeTimestamp change timestamp
	 */

	@RequestMapping(value = "/modifyScoringGroupChangeRequestCarModelDiscount" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyScoringGroupChangeRequestCarModelDiscount(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupChangeRequestId") BCcDataId aScoringGroupChangeRequestId,
			@RequestParam(value = "scoringGroupProtocolTypeId") BCcDataId aScoringGroupProtocolTypeId,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "discount", required = false) BigDecimal aDiscount,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {

		BCiScoringGroupChangeRequestCarModelModificationResultOTO result = this.protocolSolicitationAnalysisFacade.modifyScoringGroupChangeRequestCarModelDiscount(
				aScoringGroupChangeRequestId,
				aScoringGroupProtocolTypeId,
				aCarModelId,
				aDiscount,
				aChangeTimestamp);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}
}
