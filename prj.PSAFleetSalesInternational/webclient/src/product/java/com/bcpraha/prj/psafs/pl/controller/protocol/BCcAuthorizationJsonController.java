package com.bcpraha.prj.psafs.pl.controller.protocol;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationRestrictionHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationInconsistencyGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolAuthorizationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdChangedProtocolAuthorizationRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionSearchResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationInconsistencyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationRestrictionType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcAuthorizationJsonController}
 * </p>
 * <p>
 * Description: Authorization Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 12.10.2021 15:18
 */
@Controller
@RequestMapping(value = "/authorization")
public class BCcAuthorizationJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProtocolAuthorizationFacade protocolAuthorizationFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read Authorization data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationId Protocol Authorization Id
	 * @param aProtocolAuthorizationFilterITO filter with given fields
	 */
	@RequestMapping(value = "/readProtocolAuthorizationData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolAuthorizationData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAuthorizationId",required = false) BCcDataId aProtocolAuthorizationId,
			@RequestParam(value = "protocolAuthorizationType") BCnProtocolAuthorizationType aProtocolAuthorizationType,
			@RequestParam(value = "filter",required = false) BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO) {

		BCiProtocolAuthorizationDataOTO result = protocolAuthorizationFacade.getProtocolAuthorizationData(
				aProtocolAuthorizationId,
				aProtocolAuthorizationType,
				aProtocolAuthorizationFilterITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);

	}

	/**
	 * Read Authorization filter data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationFilterITO filter with given fields
	 */
	@RequestMapping(value = "/readProtocolAuthorizationFilter" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolAuthorizationFilter(
			ModelMap aModelMap,
			@RequestParam(value = "filter") BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO) {

		BCiProtocolAuthorizationFilterOTO result = protocolAuthorizationFacade.getProtocolAuthorizationFilter(
				aProtocolAuthorizationFilterITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);

	}

	/**
	 * Get market list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> result = protocolAuthorizationFacade.getAvailableMarketList();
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

		List<BCiMandantKeyValueOTO> result = protocolAuthorizationFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Get discount type list.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 */
	@RequestMapping(value = "/readAvailableDiscountTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableDiscountTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId) {

		List<BCnProtocolAuthorizationRestrictionType> result = protocolAuthorizationFacade.getAvailableDiscountTypeList(aMarketId, aMandantId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationFilterITO filter with given fields
	 * @param aFilter filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readProtocolAuthorizationDataExportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationDataExportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "filter") BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolAuthorizationFacade.getProtocolAuthorizationDataExportAsyncProcess(
				aProtocolAuthorizationFilterITO, aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 * @param aProtocolAuthorizationFilterITO filter with given fields
	 * @param aDocumentId the document id
	 */
	@RequestMapping(value = "/readImportProtocolAuthorizationDataAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readImportProtocolAuthorizationDataAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "filter") BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@RequestParam(value = "documentId") final BCcDataId aDocumentId) {

		String processId = protocolAuthorizationFacade.getImportProtocolAuthorizationDataAsyncProcess(
				aProtocolAuthorizationFilterITO,
				aDocumentId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read Authorization data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationFilterITO filter with given fields
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationCarModelBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationCarModelBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "filter") BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolAuthorizationCarModelBrowseViewOTO result = protocolAuthorizationFacade.getProtocolAuthorizationCarModelBrowseView(
				aProtocolAuthorizationFilterITO,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Information for setting model grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationFilterITO filter with given fields
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationCarModelBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationCarModelBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "filter") BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolAuthorizationCarModelGridViewType protocolAuthorizationCarModelGridViewType = BCnProtocolAuthorizationCarModelGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolAuthorizationCarModelGridViewType);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		configuration = protocolAuthorizationFacade.modifyProtocolAuthorizationCarModelGridConfiguration(
				aProtocolAuthorizationFilterITO,
				protocolAuthorizationCarModelGridViewType,
				mergedConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, configuration);
	}

	/**
	 * Read Protocol Code data export.
	 *
	 * @param aModelMap map with output data`
	 * @param aProtocolAuthorizationFilterITO protocol authorization filter
	 * @param aFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationCarModelBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationCarModelBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "filter") BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolAuthorizationFacade.getProtocolAuthorizationCarModelBrowseExportAsyncProcess(
				aProtocolAuthorizationFilterITO,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get detail info.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationRestrictionId Protocol Authorization Restriction id
	 */
	@RequestMapping(value = "/readProtocolAuthorizationRestrictionDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolAuthorizationRestrictionDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAuthorizationRestrictionId") BCcDataId aProtocolAuthorizationRestrictionId) {

		BCiProtocolAuthorizationRestrictionDetailOTO result = protocolAuthorizationFacade.getProtocolAuthorizationRestrictionDetail(
				aProtocolAuthorizationRestrictionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Search for Protocol Authorization Discount.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationRestrictionId Protocol Authorization Discount id
	 * @param aProtocolAuthorizationFilterITO protocol authorization filter
	 * @param aFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/findProtocolAuthorizationRestriction" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findProtocolAuthorizationRestriction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAuthorizationRestrictionId") BCcDataId aProtocolAuthorizationRestrictionId,
			@RequestParam(value = "filter") BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aFilter,
			BindingResult aBindingResult) {

		BCiProtocolAuthorizationRestrictionSearchResultOTO result = protocolAuthorizationFacade.findProtocolAuthorizationRestriction(
				aProtocolAuthorizationRestrictionId,
				aProtocolAuthorizationFilterITO,
				aFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read Authorization Restriction History data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationRestrictionId Protocol Authorization Restriction id
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationRestrictionHistoryBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationRestrictionDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAuthorizationRestrictionId") BCcDataId aProtocolAuthorizationRestrictionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolAuthorizationRestrictionHistoryBrowseViewOTO result = protocolAuthorizationFacade.getProtocolAuthorizationRestrictionHistoryBrowseView(
				aProtocolAuthorizationRestrictionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Information for setting model grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationRestrictionId Protocol Authorization Restriction id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationRestrictionHistoryBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationRestrictionHistoryBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAuthorizationRestrictionId") BCcDataId aProtocolAuthorizationRestrictionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolAuthorizationRestrictionHistoryGridViewType protocolAuthorizationRestrictionHistoryGridViewType = BCnProtocolAuthorizationRestrictionHistoryGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolAuthorizationRestrictionHistoryGridViewType);
		configuration = protocolAuthorizationFacade.modifyProtocolAuthorizationRestrictionHistoryGridConfiguration(
				aProtocolAuthorizationRestrictionId,
				protocolAuthorizationRestrictionHistoryGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data`
	 * @param aProtocolAuthorizationRestrictionId Protocol Authorization Discount id
	 * @param aFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationRestrictionHistoryBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationRestrictionHistoryBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAuthorizationRestrictionId") BCcDataId aProtocolAuthorizationRestrictionId,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolAuthorizationFacade.getProtocolAuthorizationRestrictionHistoryBrowseExportAsyncProcess(
				aProtocolAuthorizationRestrictionId,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Modifies data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationFilterITO filter with given fields
	 * @param aForceUpdate force update
	 * @param aChangedProtocolAuthorizationRestrictionITO the input data for changed protocol
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateProtocolAuthorizationRestriction" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateProtocolBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "filter") BCiProtocolAuthorizationFilterITO aProtocolAuthorizationFilterITO,
			@RequestParam(value = "forceUpdate") boolean aForceUpdate,
			@Valid BCcgdChangedProtocolAuthorizationRestrictionITO aChangedProtocolAuthorizationRestrictionITO,
			BindingResult aBindingResult) {

		BCiProtocolAuthorizationRestrictionModificationResultOTO data = protocolAuthorizationFacade.modifyProtocolAuthorizationRestriction(
				aChangedProtocolAuthorizationRestrictionITO,
				aProtocolAuthorizationFilterITO,
				aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * it returns available protocol authorization levels
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableProtocolAuthorizationLevelList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolAuthorizationLevelList(ModelMap aModelMap) {

		List<BCnProtocolAuthorizationLevel> result = protocolAuthorizationFacade.getAvailableProtocolAuthorizationLevelList();
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Read Authorization Inconsistency data.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationInconsistencyBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationInconsistencyBrowseView(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolAuthorizationInconsistencyBrowseViewOTO result = protocolAuthorizationFacade.getProtocolAuthorizationInconsistencyBrowseView(
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Information for setting model grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolAuthorizationId Protocol Authorization id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationInconsistencyBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationInconsistencyBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolAuthorizationId",required = false) BCcDataId aProtocolAuthorizationId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolAuthorizationInconsistencyGridViewType protocolAuthorizationInconsistencyGridViewType = BCnProtocolAuthorizationInconsistencyGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolAuthorizationInconsistencyGridViewType);
		configuration = protocolAuthorizationFacade.modifyProtocolAuthorizationInconsistencyGridConfiguration(
				aProtocolAuthorizationId,
				protocolAuthorizationInconsistencyGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolAuthorizationInconsistencyBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolAuthorizationInconsistencyBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolAuthorizationFacade.getProtocolAuthorizationInconsistencyBrowseExportAsyncProcess(
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
}
