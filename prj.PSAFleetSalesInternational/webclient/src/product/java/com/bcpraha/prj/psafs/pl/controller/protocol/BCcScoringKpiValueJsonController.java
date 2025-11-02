package com.bcpraha.prj.psafs.pl.controller.protocol;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringKpiValueGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiScoringKpiFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationAttributesITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCcgdChangedScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCcgdNewScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdChangedProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdNewProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcScoringKpiValueJsonController}
 * </p>
 * <p>
 * Description: Scoring Kpi Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbuja
 * @date 07.09.2023 11:22
 */
@Controller
@RequestMapping(value = "/scoringKpi")
public class BCcScoringKpiValueJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiScoringKpiFacade ScoringKpiValueFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read browse view.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readScoringKpiValueBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringKpiValueBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiScoringKpiValueBrowseViewOTO view = this.ScoringKpiValueFacade.getScoringKpiValueBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, view);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readScoringKpiValueBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readScoringKpiValueBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnScoringKpiValueGridViewType gridViewType = BCnScoringKpiValueGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = ScoringKpiValueFacade.modifyScoringKpiValueGridConfiguration(gridViewType, configuration);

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

	@RequestMapping(value = "/readScoringKpiValueBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringKpiValueBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = ScoringKpiValueFacade.getScoringKpiValueBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available Filter Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.ScoringKpiValueFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	// Scoring KPI Value detail ---------------------------------------------------------------------------------

	/**
	 * Read Sscoring kpi value detail
	 *
	 * @param aModelMap map with output data
	 * @param aScoringKpiValueId Scoring Kpi Value Id
	 */
	@RequestMapping(value = "/readScoringKpiValueDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringKpiValueDetail(
			ModelMap aModelMap,
			@RequestParam(value = "scoringKpiValueId", required = true) BCcDataId aScoringKpiValueId) {
		BCiScoringKpiValueDetailOTO detail = this.ScoringKpiValueFacade.getScoringKpiValueDetail(
				aScoringKpiValueId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Read scoring kpi value detail
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readScoringKpiValueDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringKpiValueDetailForNew(ModelMap aModelMap) {
		BCiScoringKpiValueDetailOTO detail = this.ScoringKpiValueFacade.getScoringKpiValueDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates new scoring kpi value
	 *
	 * @param aModelMap map with output data
	 * @param aNewScoringKpiValueITO the input data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createScoringKpiValue" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createScoringKpiValue(
			ModelMap aModelMap,
			@Valid BCcgdNewScoringKpiValueITO aNewScoringKpiValueITO,
			BindingResult aBindingResult) {
		BCcDataId newKpiValueRuleId = this.ScoringKpiValueFacade.createScoringKpiValue(aNewScoringKpiValueITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, newKpiValueRuleId);
	}

	/**
	 * Modify scoring kpi value
	 *
	 * @param aModelMap map with output data
	 * @param aChangedScoringKpiValueITO the input
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyScoringKpiValue" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyScoringKpiValue(
			ModelMap aModelMap,
			@Valid BCcgdChangedScoringKpiValueITO aChangedScoringKpiValueITO,
			BindingResult aBindingResult) {
		BCcDataId dataId = this.ScoringKpiValueFacade.modifyScoringKpiValue(aChangedScoringKpiValueITO);

		getJsonSerializer().fillConvertedIdentifier(aModelMap, dataId);
	}

	/**
	 * Delete scoring kpi value
	 *
	 * @param aModelMap map with output data
	 * @param aScoringKpiValueId id of scoring kpi value rule to delete
	 * @param aChangeTimestamp timestamp
	 */
	@RequestMapping(value = "/deleteScoringKpiValue" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteScoringKpiValue(
			ModelMap aModelMap,
			@RequestParam(value = "scoringKpiValueId", required = true) BCcDataId aScoringKpiValueId,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
		this.ScoringKpiValueFacade.deleteScoringKpiValue(aScoringKpiValueId, aChangeTimestamp);
	}

	/**
	 * Validation method
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market Id
	 * @param aScoringKpiType scoring type
	 * @param aScoringKpiValueId scoring Kpi value Id
	 * @param aVolumeFrom value From
	 */
	@RequestMapping(value = "/validateScoringKpiValueAttributes" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void validateScoringKpiValueAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "scoringKpiType", required = true) BCnScoringKpiType aScoringKpiType,
			@RequestParam(value = "scoringValueId", required = false) BCcDataId aScoringKpiValueId,
			@RequestParam(value = "volumeFrom", required = false) Integer aVolumeFrom) {
		BCiScoringKpiValueValidationResultOTO result = this.ScoringKpiValueFacade.validateScoringKpiValueAttributes(
				aMarketId,
				aScoringKpiType,
				aScoringKpiValueId,
				aVolumeFrom
		);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read Available Market List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.ScoringKpiValueFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}
}

