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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolSolicitationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCommentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelDataModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiScoringGroupKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationJsonController}
 * </p>
 * <p>
 * Description: Json controller for protocol solicitation tab
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 24.05.2021 16:37
 */
@Controller
@RequestMapping(value = "/protocolSolicitation")
public class BCcProtocolSolicitationJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProtocolSolicitationFacade protocolSolicitationFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Protocol Solicitation Data For New
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aDealerId Dealer Id
	 */
	@RequestMapping(value = "/readProtocolSolicitationDataForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolSolicitationDataForNew(
			ModelMap aModelMap,
			@RequestParam("customerId") BCcDataId aCustomerId,
			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId
	) {

		BCiProtocolSolicitationDataOTO detail = this.protocolSolicitationFacade.getProtocolSolicitationDataForNew(aCustomerId, aDealerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Read Available Protocol Type List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId protocol Solicitation Id
	 */
	@RequestMapping(value = "/readAvailableProtocolTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolTypeList(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.protocolSolicitationFacade.getAvailableProtocolTypeList(
				aProtocolSolicitationId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Scoring Group List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId protocol Solicitation Id
	 */
	@RequestMapping(value = "/readAvailableScoringGroupList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringGroup(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId) {
		List<BCiScoringGroupKeyValueOTO> list = this.protocolSolicitationFacade.getAvailableScoringGroupList(
				aProtocolSolicitationId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Protocol Type List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId protocol Solicitation Id
	 * @param aProtocolTypeId protocol Type Id
	 * @param aScoringGroupId scoring group id
	 */
	@RequestMapping(value = "/readAvailablePromoCodeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePromoCodeList(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam(value = "protocolTypeId", required = false) BCcDataId aProtocolTypeId,
			@RequestParam(value = "scoringGroupId", required = false) BCcDataId aScoringGroupId) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.protocolSolicitationFacade.getAvailablePromoCodeList(
				aProtocolSolicitationId,
				aProtocolTypeId,
				aScoringGroupId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Apply Protocol Solicitation Data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationITO data object
	 * @param aBindingResult Binding Result
	 */
	@RequestMapping(value = "/applyProtocolSolicitationData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void applyProtocolSolicitationData(
			ModelMap aModelMap,
			@Valid BCcgdProtocolSolicitationITO aProtocolSolicitationITO,
			BindingResult aBindingResult) {

		BCiProtocolSolicitationModificationResultOTO data = this.protocolSolicitationFacade.applyProtocolSolicitationSelectionData(
				aProtocolSolicitationITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read Protocol Solicitation Car Pool Data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId aProtocolSolicitationId
	 * @param aTransactionId aTransactionId
	 */
	@RequestMapping(value = "/readProtocolSolicitationCarPoolData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolSolicitationCarPoolData(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam("transactionId") BCcDataId aTransactionId) {

		BCiProtocolSolicitationCarPoolDataOTO data = this.protocolSolicitationFacade.getProtocolSolicitationCarPoolData(
				aProtocolSolicitationId,
				aTransactionId
		);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify Protocol Solicitation Car Pool
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId protocol solicitation id
	 * @param aTransactionId transaction id
	 * @param aCarPoolType carpool type
	 * @param aResetCarPool reset carpool
	 */
	@RequestMapping(value = "/modifyProtocolSolicitationCarPool" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolSolicitationCarPool(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("carPoolType") BCnProtocolSolicitationCarPoolType aCarPoolType,
			@RequestParam(value = "resetCarPool") boolean aResetCarPool) {

		BCiProtocolSolicitationCarPoolModificationResultOTO data = this.protocolSolicitationFacade.modifyProtocolSolicitationCarPool(
				aProtocolSolicitationId,
				aTransactionId,
				aCarPoolType,
				aResetCarPool);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify Protocol Solicitation Car Pool Car Count
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId aProtocolSolicitationId
	 * @param aTransactionId aTransactionId
	 * @param aCarSegmentId aCarSegmentId
	 * @param aBrandIdent aBrandIdent
	 * @param aCarCount aCarCount
	 */
	@RequestMapping(value = "/modifyProtocolSolicitationCarPoolCarCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolSolicitationCarPoolCarCount(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("carSegmentId") BCcDataId aCarSegmentId,
			@RequestParam("brandIdent") String aBrandIdent,
			@RequestParam(value = "carCount", required = false) Integer aCarCount) {

		BCiProtocolSolicitationCarPoolModificationResultOTO data = this.protocolSolicitationFacade.modifyProtocolSolicitationCarPoolCarCount(
				aProtocolSolicitationId,
				aTransactionId,
				aCarSegmentId,
				aBrandIdent,
				aCarCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify Requested Car Model Car Count
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId aProtocolBaseConditionCarModelId
	 * @param aProtocolSolicitationId aProtocolSolicitationId
	 * @param aTransactionId aTransactionId
	 * @param aCarCount aCarCount
	 * @param aDataFilter aDataFilter
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/modifyRequestedCarModelCarCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyRequestedCarModelCarCount(
			ModelMap aModelMap,
			@RequestParam("carModelId") BCcDataId aCarModelId,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carCount", required = false) Integer aCarCount,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolSolicitationCarModelModificationResultOTO data = this.protocolSolicitationFacade.modifyRequestedCarModelCarCount(
				aCarModelId,
				aProtocolSolicitationId,
				aTransactionId,
				aCarCount,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify Requested Car Model Car Count
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId aProtocolSolicitationId
	 * @param aTransactionId aTransactionId
	 * @param aCarCount aCarCount
	 * @param aDataFilter aDataFilter
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/modifyRequestedOtherCarModelsCarCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyRequestedOtherCarModelsCarCount(
			ModelMap aModelMap,
			@RequestParam("carModelId") BCcDataId aCarModelId,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carCount", required = false) Integer aCarCount,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolSolicitationCarModelModificationResultOTO data = this.protocolSolicitationFacade.modifyRequestedOtherCarModelsCarCount(
				aProtocolSolicitationId,
				aTransactionId,
				aCarCount,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify Requested Car Model Comment
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId the identifier of the car model
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aComment the new premium comment
	 * @param aDataFilter aDataFilter
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/modifyRequestedCarModelComment" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyRequestedCarModelComment(
			ModelMap aModelMap,
			@RequestParam("carModelId") BCcDataId aCarModelId,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "comment", required = false) String aComment,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolSolicitationCarModelModificationResultOTO data = this.protocolSolicitationFacade.modifyRequestedCarModelComment(
				aCarModelId,
				aProtocolSolicitationId,
				aTransactionId,
				aComment,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modify Requested Car Model Discount
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId the identifier of the car model
	 * @param aProtocolSolicitationId the identifier of the protocol solicitation
	 * @param aTransactionId the identifier of the transaction
	 * @param aDiscount the new discount
	 * @param aDataFilter the current protocol car model browse filter
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/modifyRequestedCarModelDiscount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyRequestedCarModelDiscount(
			ModelMap aModelMap,
			@RequestParam("carModelId") BCcDataId aCarModelId,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "discount", required = false) BigDecimal aDiscount,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolSolicitationCarModelModificationResultOTO data = this.protocolSolicitationFacade.modifyRequestedCarModelDiscount(
				aCarModelId,
				aProtocolSolicitationId,
				aTransactionId,
				aDiscount,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read Protocol Solicitation Car Model Browse.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId protocol Solicitation Id
	 * @param aTransactionId Transaction Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolSolicitationCarModelBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolSolicitationCarModelBrowse(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolSolicitationCarModelBrowseViewOTO browseViewOTO = this.protocolSolicitationFacade.getProtocolSolicitationCarModelBrowseView(
				aProtocolSolicitationId,
				aTransactionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseViewOTO);
	}

	/**
	 * Information for setting  browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId protocol Solicitation Id
	 * @param aTransactionId Transaction Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolSolicitationCarModelBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolSolicitationCarModelBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolSolicitationCarModelGridViewType protocolGridViewType = BCnProtocolSolicitationCarModelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolGridViewType);
		configuration = protocolSolicitationFacade.modifyProtocolSolicitationCarModelGridConfiguration(
				aProtocolSolicitationId,
				aTransactionId,
				protocolGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Code data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId protocol Solicitation Id
	 * @param aTransactionId Transaction Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolSolicitationCarModelBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolSolicitationCarModelBrowseExport(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolSolicitationFacade.getProtocolSolicitationCarModelBrowseExportAsyncProcess(
				aProtocolSolicitationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Apply Protocol Solicitation Car Pool Data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId aProtocolSolicitationId
	 * @param aTransactionId aTransactionId
	 * @param aConfirmedMessageCodeList confirmed message code list
	 */
	@RequestMapping(value = "/applyProtocolSolicitationCarPoolData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void applyProtocolSolicitationCarPoolData(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "confirmedMessageCodeList", required = false) List<String> aConfirmedMessageCodeList) {

		BCiProtocolSolicitationCarPoolModificationResultOTO data = this.protocolSolicitationFacade.applyProtocolSolicitationCarPoolData(
				aProtocolSolicitationId,
				aTransactionId,
				aConfirmedMessageCodeList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Apply Protocol Solicitation Car Pool Data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId aProtocolSolicitationId
	 * @param aTransactionId aTransactionId
	 * @param aProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/applyProtocolSolicitationCarModelData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void applyProtocolSolicitationCarModelData(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO,
			BindingResult aBindingResult) {

		BCiProtocolSolicitationCarModelDataModificationResultOTO data = this.protocolSolicitationFacade.applyProtocolSolicitationCarModelData(
				aProtocolSolicitationId,
				aTransactionId,
				aProtocolSolicitationCommentDataITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Commit Protocol Solicitation Transaction
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId aProtocolSolicitationId
	 * @param aTransactionId aTransactionId
	 * @param aProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/submitProtocolSolicitationTransaction" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void submitProtocolSolicitationTransaction(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdProtocolSolicitationCommentDataITO aProtocolSolicitationCommentDataITO,
			BindingResult aBindingResult) {

		BCcDataId data = this.protocolSolicitationFacade.submitProtocolSolicitation(
				aProtocolSolicitationId,
				aTransactionId,
				aProtocolSolicitationCommentDataITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, data);
	}

	/**
	 * Rollback Protocol Solicitation Transaction
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolSolicitationId aProtocolSolicitationId
	 * @param aTransactionId aTransactionId
	 */
	@RequestMapping(value = "/rollbackProtocolSolicitationTransaction" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void rollbackProtocolSolicitationTransaction(
			ModelMap aModelMap,
			@RequestParam("protocolSolicitationId") BCcDataId aProtocolSolicitationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		this.protocolSolicitationFacade.rollbackProtocolSolicitationTransaction(aProtocolSolicitationId, aTransactionId);
	}
}
