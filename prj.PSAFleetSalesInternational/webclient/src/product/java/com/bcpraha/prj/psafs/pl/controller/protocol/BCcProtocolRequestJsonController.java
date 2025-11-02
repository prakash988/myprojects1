package com.bcpraha.prj.psafs.pl.controller.protocol;

import java.math.BigDecimal;
import java.util.Date;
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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelOptionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestCarModelVersionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolRequestGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestAssignmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDefinitionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelStateSwitchingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestResponsibilityOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestScoringAdoptionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnOwnerAssignmentFilterType;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestJsonController}
 * </p>
 * <p>
 * Description: Protocol Request
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 20-11-2020 12:32
 */

@Controller
@RequestMapping(value = "/protocolRequest")
public class BCcProtocolRequestJsonController extends BCcAbstractJsonController {
	@Autowired
	private BCiProtocolRequestFacade protocolRequestFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Creates the protocol request for given protocol
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aValidSince valid since
	 */
	@RequestMapping(value = "/createProtocolRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProtocolRequest(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "validSince", required = false) Date aValidSince) {

		BCiProtocolRequestCreationResultOTO data = protocolRequestFacade.createProtocolRequest(aProtocolId, aValidSince);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Creates the protocol request for given protocol
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId the identifier of the protocol
	 */
	@RequestMapping(value = "/createProtocolCancellationRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProtocolRequest(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId) {

		BCiProtocolRequestCreationResultOTO data = protocolRequestFacade.createProtocolCancellationRequest(aProtocolId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Reads the protocol request data for given protocol
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId the identifier of the protocol
	 * @param aDataCorrection flag, "true" = server side manages a data correction/update and the method returns corrected/updated data
	 */
	@RequestMapping(value = "/readProtocolRequestData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId,
			@RequestParam(value = "dataCorrection", required = false) boolean aDataCorrection) {

		if (aDataCorrection) {
			try {
				protocolRequestFacade.initializeProtocolRequest(aProtocolRequestId);
			}
			catch (Throwable aThrowable) {
				getLog().error(
						"Silent protocol request update for [" + aProtocolRequestId + "] failed. Protocol change request is inconsistent!",
						aThrowable);
			}
		}
		BCiProtocolRequestDataOTO data = protocolRequestFacade.getProtocolRequestData(aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Deletes the protocol request
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteProtocolRequest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteProtocolRequest(
			ModelMap aModelMap,
			@RequestParam("protocolRequestId") BCcDataId aProtocolRequestId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		this.protocolRequestFacade.deleteProtocolRequest(aProtocolRequestId, aChangeTimestamp);
	}

	// RESPONSIBLE USER ------------------------------------------------------------------------------------------------------

	/**
	 * Modifies the responsible user for the protocol request
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aResponsibleUserGroup the identifier of the responsible user group
	 * @param aChangeTimestamp the change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolRequestResponsibleUserGroup" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolRequestResponsibleUser(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId,
			@RequestParam(value = "responsibleUserGroup", required = true) BCnProtocolRequestResponsibleUserGroup aResponsibleUserGroup,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {

		protocolRequestFacade.modifyProtocolRequestResponsibleUserGroup(
				aProtocolRequestId,
				aResponsibleUserGroup,
				aChangeTimestamp);
	}

	// FINANCING TYPE----------------------------------------------------------------------------------------------------------

	/**
	 * Modifies the responsible user for the protocol request
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId the identifier of the protocol request
	 * @param aProtocolFinancingType the identifier of the responsible user
	 * @param aChangeTimestamp the change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolRequestFinancingType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolRequestFinancingType(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId,
			@RequestParam(value = "protocolFinancingType", required = true) BCnProtocolFinancingType aProtocolFinancingType,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {

		protocolRequestFacade.modifyProtocolRequestFinancingType(aProtocolRequestId, aProtocolFinancingType, aChangeTimestamp);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId the identifier of the protocol  request
	 */
	@RequestMapping(value = "/readAvailableProtocolFinancingTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolStateList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId) {
		List<BCnProtocolFinancingType> list = protocolRequestFacade.getAvailableProtocolFinancingTypeList(aProtocolRequestId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	// VALID SINCE ----------------------------------------------------------------------------------------------------------

	/**
	 * Modifies the protocol request "valid since"
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aValidSince the new valid since
	 * @param aChangeTimestamp the change timestamp
	 * @param aForceUpdate Indicates whether the change can be performed without showing any warning
	 */
	@RequestMapping(value = "/modifyProtocolRequestValidSince" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolRequestValidSince(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId,
			@RequestParam(value = "validSince", required = true) Date aValidSince,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp,
			@RequestParam(value = "forceUpdate", required = false) boolean aForceUpdate) {

		BCiModificationResultOTO result = protocolRequestFacade.modifyProtocolRequestValidSince(
				aProtocolRequestId,
				null, aValidSince,
				aChangeTimestamp,
				aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	// PROTOCOL REQUEST - CAR MODEL -------------------------------------------------------------------------------------------

	/**
	 * Read Protocol Request browse.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId identifier of the protocol request,
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolRequestCarModelBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestCarModelBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolRequestCarModelBrowseViewOTO protocolRequestBrowseViewOTO = this.protocolRequestFacade.getProtocolRequestCarModelBrowseView(
				aProtocolRequestId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolRequestBrowseViewOTO);
	}

	/**
	 * Information for setting protocol Request grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId identifier of the protocol request
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolRequestCarModelBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolRequestCarModelBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolRequestCarModelGridViewType protocolRequestCarModelGridViewType = BCnProtocolRequestCarModelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolRequestCarModelGridViewType);
		configuration = protocolRequestFacade.modifyProtocolRequestCarModelGridConfiguration(
				aProtocolRequestId,
				protocolRequestCarModelGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Request data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId identifier of the protocol request
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolRequestCarModelBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCarModelBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolRequestFacade.getProtocolRequestCarModelBrowseExportAsyncProcess(aProtocolRequestId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets Car Model Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestCarModelId protocol request car model id
	 */
	@RequestMapping(value = "/getCarModelDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getCarModelDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestCarModelId") BCcDataId aProtocolRequestCarModelId) {

		BCiCarModelDetailOTO carModelDetailOTO = protocolRequestFacade.getCarModelDetail(aProtocolRequestCarModelId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelDetailOTO);
	}

	/**
	 * Gets Car Model Detail for New
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId protocol request id
	 */
	@RequestMapping(value = "/getCarModelDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getCarModelDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {

		BCiCarModelDetailOTO carModelDetailOTO = protocolRequestFacade.getCarModelDetailForNew(aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelDetailOTO);
	}

	/**
	 * Gets available car model list
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId protocol id
	 * @param aOnlyOpenCarModels Boolean
	 * @param aOnlySignificantCarModels Boolean
	 * @param aSearchPattern String
	 */
	@RequestMapping(value = "/readAvailableCarModelList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId,
			@RequestParam(value = "onlyOpenCarModels", required = false) Boolean aOnlyOpenCarModels,
			@RequestParam(value = "onlySignificantCarModels", required = false) Boolean aOnlySignificantCarModels,
			@RequestParam(value = "searchPattern", required = false) String aSearchPattern) {

		List<BCiProtocolBaseConditionCarModelOTO> availableCarModelList = protocolRequestFacade.getAvailableCarModelList(
				aProtocolRequestId,
				aOnlyOpenCarModels,
				aOnlySignificantCarModels,
				aSearchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, availableCarModelList);
	}

	/**
	 * Add car model
	 *
	 * @param aModelMap model map
	 * @param aProtocolRequestId protocol id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 */
	@RequestMapping(value = "/addCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId,
			@RequestParam(value = "protocolBaseConditionCarModelId") BCcDataId aProtocolBaseConditionCarModelId) {

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = protocolRequestFacade.addCarModel(
				aProtocolRequestId,
				aProtocolBaseConditionCarModelId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolRequestCarModelModificationResultOTO);
	}

	/**
	 * Replace car model
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/replaceCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void replaceCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestCarModelId") BCcDataId aProtocolRequestCarModelId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = protocolRequestFacade.replaceCarModel(
				aProtocolRequestCarModelId,
				aChangeTimestamp);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolRequestCarModelModificationResultOTO);
	}

	/**
	 * Modifies car model
	 *
	 * @param aModelMap model map
	 * @param aProtocolRequestCarModelId protocol id
	 * @param aChangeTimestamp timestamp
	 * @param aCarModelITO car model ITO
	 * @param aCarModelChangeTimestamp timestamp
	 * 		* @param aDataFilter data filter
	 * @param aDataFilter data filter
	 * @param aForceUpdate force update
	 */
	@RequestMapping(value = "/modifyCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolRequestCarModelId,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp,
			@RequestParam(value = "carModel") BCiCarModelITO aCarModelITO,
			@RequestParam(value = "carModelChangeTimestamp", required = false) Long aCarModelChangeTimestamp,
			@RequestParam(value = "forceUpdate") boolean aForceUpdate,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolRequestCarModelDefinitionModificationResultOTO resultOTO = protocolRequestFacade.modifyCarModel(
				aProtocolRequestCarModelId,
				aChangeTimestamp,
				aCarModelITO,
				aCarModelChangeTimestamp,
				aDataFilter,
				aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Creates car model
	 *
	 * @param aModelMap model map
	 * @param aProtocolRequestId protocol id
	 * @param aCarModelITO car model ITO
	 */
	@RequestMapping(value = "/createCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId,
			@RequestParam(value = "carModel") BCiCarModelITO aCarModelITO) {
		BCiProtocolRequestCarModelModificationResultOTO resultOTO = protocolRequestFacade.createCarModel(aProtocolRequestId, aCarModelITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Protocol Request Car Model Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestCarModelId identifier of the protocol request car model
	 * @param aProtocolRequestCarModelITO the input data for changed car model
	 */
	@RequestMapping(value = "/readProtocolRequestCarModelDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestCarModelDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestCarModelId") BCcDataId aProtocolRequestCarModelId,
			@RequestParam(value = "protocolRequestCarModel", required = false) BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO) {

		BCiProtocolRequestCarModelDetailOTO result = protocolRequestFacade.getProtocolRequestCarModelDetail(
				aProtocolRequestCarModelId,
				aProtocolRequestCarModelITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * modifies Protocol Request Car Model Data (base data)
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestCarModelITO the input data for changed car model
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyProtocolRequestCarModelData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolRequestCarModelData(
			ModelMap aModelMap,
			@Valid BCcgdProtocolRequestCarModelITO aProtocolRequestCarModelITO,
			BindingResult aBindingResult) {

		BCiProtocolRequestCarModelModificationResultOTO result = protocolRequestFacade.modifyProtocolRequestCarModelData(
				aProtocolRequestCarModelITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Resets car model
	 *
	 * @param aModelMap model map
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/resetProtocolRequestCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void resetProtocolRequestCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestCarModelId") BCcDataId aProtocolRequestCarModelId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		BCiProtocolRequestCarModelModificationResultOTO resultOTO = protocolRequestFacade.resetProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Bulk Approve of car models
	 *
	 * @param aModelMap model map
	 * @param aProtocolRequestId protocol id
	 */
	@RequestMapping(value = "/bulkApproveProtocolRequestCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void bulkApproveProtocolRequestCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId) {
		BCiModificationResultOTO resultOTO = protocolRequestFacade.bulkApproveProtocolRequestCarModel(aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Bulk Reject of car models
	 *
	 * @param aModelMap model map
	 * @param aProtocolRequestId protocol id
	 */
	@RequestMapping(value = "/bulkRejectProtocolRequestCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void bulkRejectProtocolRequestCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId) {
		BCiModificationResultOTO resultOTO = protocolRequestFacade.bulkRejectProtocolRequestCarModel(aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Switch Protocol Request Car Model State
	 *
	 * @param aModelMap model map
	 * @param aProtocolRequestCarModelId protocol request car model
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/switchProtocolRequestCarModelState" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void switchProtocolRequestCarModelState(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestCarModelId") BCcDataId aProtocolRequestCarModelId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		BCiProtocolRequestCarModelStateSwitchingResultOTO resultOTO = protocolRequestFacade.switchProtocolRequestCarModelState(
				aProtocolRequestCarModelId,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Protocol Read Request Assignment
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId identifier of the protocol request
	 */
	@RequestMapping(value = "/readProtocolRequestAssignment" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestAssignment(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {
		BCiProtocolRequestAssignmentOTO result = protocolRequestFacade.getProtocolRequestAssignment(aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Protocol Modify Request Assignment
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestAssignmentITO (modified) Request Assignment ITO object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyProtocolRequestAssignment" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolRequestAssignment(
			ModelMap aModelMap,
			@Valid BCcgdProtocolRequestAssignmentITO aProtocolRequestAssignmentITO,
			BindingResult aBindingResult) {

		BCiProtocolRequestAssignmentModificationResultOTO result = protocolRequestFacade.modifyProtocolRequestAssignment(
				aProtocolRequestAssignmentITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read available Protocol type List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId Protocol Request Id
	 */
	@RequestMapping(value = "/readAvailableProtocolTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {
		List<BCiProtocolTypeKeyValueOTO> protocolTypeList = protocolRequestFacade.getAvailableProtocolTypeList(aProtocolRequestId);
		getJsonSerializer().fillConvertedList(aModelMap, protocolTypeList);
	}

	/**
	 * Read available Car Model Set List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId Protocol Request Id
	 * @param aProtocolTypeId Protocol Type Id
	 */
	@RequestMapping(value = "/readAvailablePromoCodeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePromoCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId,
			@RequestParam(value = "protocolTypeId") BCcDataId aProtocolTypeId) {

		List<BCiKeyValueOTO<BCcDataId, String>> promoCodeList = protocolRequestFacade.getAvailablePromoCodeList(
				aProtocolRequestId,
				aProtocolTypeId);
		getJsonSerializer().fillConvertedList(aModelMap, promoCodeList);
	}

	/**
	 * Reads the protocol request detail for given protocol
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId the identifier of the protocol
	 */
	@RequestMapping(value = "/readProtocolRequestDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId) {

		BCiProtocolRequestDetailOTO data = protocolRequestFacade.getProtocolRequestDetail(aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modifies protocol request state
	 *
	 * @param aModelMap model map
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolRequestState request state
	 * @param aResponsibleUserGroup responsible user group
	 * @param aComment the comment
	 * @param aOpportunityId the opportunity id
	 * @param aChangeTimestamp timestamp
	 */
	@RequestMapping(value = "/modifyProtocolRequestState" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolRequestState(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId,
			@RequestParam(value = "protocolRequestState") BCnProtocolRequestState aProtocolRequestState,
			@RequestParam(value = "responsibleUserGroup", required = false) BCnProtocolRequestResponsibleUserGroup aResponsibleUserGroup,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp,
			@RequestParam(value = "comment", required = false) String aComment,
			@RequestParam(value = "opportunityId",required = false) BCcDataId aOpportunityId,
			@RequestParam(value = "skippedValidationMessageList", required = false) List<String> aSkippedValidationMessageList) {

		BCiProtocolRequestStateModificationResultOTO result = this.protocolRequestFacade.modifyProtocolRequestState(
				aProtocolRequestId,
				aProtocolRequestState,
				aResponsibleUserGroup,
				aComment,
				aOpportunityId,
				aChangeTimestamp,
				aSkippedValidationMessageList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Gets Available Car Model Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId protocol request id
	 */
	@RequestMapping(value = "/getAvailableCarModelDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getAvailableCarModelDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolRequestId) {

		BCiAvailableProtocolBaseConditionCarModelDetailOTO result = protocolRequestFacade.getAvailableCarModelDetail(aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Add Car Model List
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolBaseConditionCarModelIdList aProtocolBaseConditionCarModelIdList
	 */
	@RequestMapping(value = "/addCarModelList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void addCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolRequestId,
			@RequestParam(value = "protocolBaseConditionCarModelIdList") List<BCcDataId> aProtocolBaseConditionCarModelIdList) {

		BCiModificationResultOTO result = protocolRequestFacade.addCarModelList(aProtocolRequestId, aProtocolBaseConditionCarModelIdList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	// PROTOCOL REQUEST - BROWSE VIEW -------------------------------------------------------------------------------------------

	/**
	 * Read Protocol Request browse.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer,
	 * @param aProtocolId identifier of the protocol,
	 * @param aResponsibleUserId aResponsibleUserId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolRequestBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "responsibleUserId", required = false) BCcDataId aResponsibleUserId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolRequestBrowseViewOTO protocolRequestBrowseViewOTO = this.protocolRequestFacade.getProtocolRequestBrowseView(
				aCustomerId,
				aProtocolId,
				aResponsibleUserId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolRequestBrowseViewOTO);
	}

	/**
	 * Information for setting protocol Request grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer,
	 * @param aProtocolId identifier of the protocol request
	 * @param aCustomerCareUserRole customer care user role
	 * @param aProtocolRequestState identifier of the protocol request state
	 * @param aOwnerAssignmentFilterType identifier of ownerAssignmentFilterType
	 * @param aOwnerUserId identifier of ownerUser
	 * @param aOwnerAreaId identifier of ownerArea
	 * @param aResponsibleUserId identifier of responsible user
	 * @param aBindingResult result of the validation process
	 * @param aDataFilter data filter
	 */
	@RequestMapping(value = "/readProtocolRequestBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolRequestBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "customerCareUserRole", required = false) BCnCustomerCareUserRole aCustomerCareUserRole,
			@RequestParam(value = "state", required = false) BCnProtocolRequestState aProtocolRequestState,
			@RequestParam(value = "ownerAssignmentFilterType", required = false) BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			@RequestParam(value = "ownerUserId", required = false) BCcDataId aOwnerUserId,
			@RequestParam(value = "ownerAreaId", required = false) BCcDataId aOwnerAreaId,
			@RequestParam(value = "protocolIdFilter", required = false) BCcDataId aProtocolIdFilter,
			@Deprecated
			@RequestParam(value = "responsibleUserId", required = false) BCcDataId aResponsibleUserId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolRequestGridViewType protocolRequestGridViewType = BCnProtocolRequestGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolRequestGridViewType);
		configuration = protocolRequestFacade.modifyProtocolRequestGridConfiguration(
				aCustomerId,
				aProtocolId,
				protocolRequestGridViewType,
				configuration,
				aCustomerCareUserRole,
				aProtocolRequestState,
				aOwnerAssignmentFilterType,
				aOwnerUserId,
				aOwnerAreaId,
				aProtocolIdFilter);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Request data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer,
	 * @param aProtocolId identifier of the protocol
	 * @param aResponsibleUserId aResponsibleUserId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolRequestBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "responsibleUserId", required = false) BCcDataId aResponsibleUserId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolRequestFacade.getProtocolRequestBrowseExportAsyncProcess(
				aCustomerId,
				aProtocolId,
				aResponsibleUserId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Find Responsible Users.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search query
	 */
	@RequestMapping(value = "/findResponsibleUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findResponsibleUsers(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = false) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableFilterMarketNameList = this.protocolRequestFacade.findResponsibleUsers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.protocolRequestFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read AvailableFilterMandantList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableFilterMarketNameList = this.protocolRequestFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read Available Filter owner area type List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterOwnerAreaTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterOwnerAreaTypeList(ModelMap aModelMap) {
		List<BCnOwnerAreaType> availableFilterOwnerAreaTypeList = this.protocolRequestFacade.getAvailableFilterOwnerAreaTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterOwnerAreaTypeList);
	}

	/**
	 * Read available customer business type list for filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterPaymentTermLeadTimeTypeNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterPaymentTermLeadTimeTypeNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.protocolRequestFacade.getAvailableFilterPaymentTermLeadTimeTypeNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Protocol Request Overview.
	 *
	 * @param aModelMap map with output data
	 * @param aOwnerAssignmentFilterITO filter ITO
	 */
	@RequestMapping(value = "/readProtocolRequestOverview" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestOverview(
			ModelMap aModelMap,
			@RequestParam(value = "filter", required = true) BCiOwnerAssignmentFilterITO aOwnerAssignmentFilterITO,

			@RequestParam(value = "useDefault", required = false) boolean aUseDefault) {

		BCiProtocolRequestOverviewOTO protocolRequestOverviewOTO = this.protocolRequestFacade.getProtocolRequestOverview(
				aOwnerAssignmentFilterITO,
				aUseDefault);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolRequestOverviewOTO);
	}

	/**
	 * Filter type list
	 */
	@RequestMapping(value = "/readAvailableProtocolRequestOverviewFilterList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolRequestOverviewFilterList(ModelMap aModelMap) {
		List<BCiOwnerAssignmentFilterOTO> list = this.protocolRequestFacade.getAvailableProtocolRequestOverviewFilterList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets available Protocol Request Overview Users
	 *
	 * @param aModelMap map with output data
	 * @param aOwnerAssignmentFilterType the customer care user role
	 * @param aSearchPattern String
	 */
	@RequestMapping(value = "/findProtocolRequestOverviewUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findProtocolRequestOverviewUsers(
			ModelMap aModelMap,
			@RequestParam(value = "filterType", required = true) BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			@RequestParam(value = "query", required = false) final String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> userList = this.protocolRequestFacade.findProtocolRequestOverviewUsers(
				aOwnerAssignmentFilterType,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * Finds owner areas for given filter type
	 *
	 * @param aOwnerAssignmentFilterType the customer care user role
	 */
	@RequestMapping(value = "/findProtocolRequestOverviewOwnerAreas" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findProtocolRequestOverviewOwnerAreas(
			ModelMap aModelMap,
			@RequestParam(value = "filterType", required = true) BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			@RequestParam(value = "query", required = false) final String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = this.protocolRequestFacade.findProtocolRequestOverviewOwnerAreas(
				aOwnerAssignmentFilterType,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	//protocol request responsibility overview portlet

	/**
	 * Read Protocol Request Responsibility Overview.
	 *
	 * @param aModelMap map with output data
	 * @param aResponsibleUserId identifier of the responsible user,
	 */
	@RequestMapping(value = "/readProtocolRequestResponsibilityOverview" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestResponsibilityOverview(
			ModelMap aModelMap,
			@RequestParam(value = "responsibleUserId", required = false) BCcDataId aResponsibleUserId) {
		BCiProtocolRequestResponsibilityOverviewOTO protocolRequestResponsibilityOverviewOTO = this.protocolRequestFacade.getProtocolRequestResponsibilityOverview(
				aResponsibleUserId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolRequestResponsibilityOverviewOTO);
	}

	/**
	 * Gets available Protocol Request responsibility Users
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern String
	 */
	@RequestMapping(value = "/readProtocolRequestResponsibilityOverviewUsers" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolRequestResponsibilityOverviewUsers(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = false) final String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = this.protocolRequestFacade.findProtocolRequestResponsibilityOverviewUsers(
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	// CarModelOptionAssignmentDialog --------------------------------------------

	/**
	 * Gets Protocol Car Model Option Assignment Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId car model id
	 */
	@RequestMapping(value = "/getProtocolCarModelOptionAssignmentDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getProtocolCarModelOptionAssignmentDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId) {

		BCiCarModelOptionAssignmentDetailOTO data = protocolRequestFacade.getProtocolRequestCarModelOptionAssignmentDetail(aProtocolCarModelId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Information for setting grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCarModelOptionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCarModelOptionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolRequestCarModelOptionAssignmentGridViewType protocolCarModelGridViewType = BCnProtocolRequestCarModelOptionAssignmentGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolCarModelGridViewType);
		configuration = protocolRequestFacade.modifyProtocolRequestCarModelOptionGridConfiguration(
				aProtocolCarModelId,
				protocolCarModelGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Discount browse.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 * @param aTransactionId reference of transaction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCarModelOptionBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolCarModelOptionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId", required = false) BCcDataId aTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiCarModelOptionAssignmentBrowseViewOTO protocolBrowseViewOTO = protocolRequestFacade.getProtocolRequestCarModelOptionBrowseView(
				aProtocolCarModelId,
				aTransactionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBrowseViewOTO);
	}

	/**
	 * Read Protocol discount data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 * @param aTransactionId reference of transaction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolCarModelOptionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCarModelOptionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolRequestFacade.getProtocolRequestCarModelOptionBrowseExportAsyncProcess(
				aProtocolCarModelId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Commit Protocol Car Model Option Assignment Transaction
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/commitProtocolCarModelOptionAssignmentTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void commitProtocolCarModelOptionAssignmentTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aTransactionId,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {

		BCiProtocolRequestCarModelModificationResultOTO result = protocolRequestFacade.commitProtocolRequestCarModelOptionAssignmentTransaction(
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Protocol Car Model Option Discount
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aCarModelOptionId car Model Option Id
	 * @param aTransactionId transaction id
	 * @param aIsSelected selection
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelOptionSelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelOptionSelection(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionId") BCcDataId aCarModelOptionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aTransactionId,
			@RequestParam(value = "isSelected") boolean aIsSelected,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelOptionAssignmentModificationResultOTO result = protocolRequestFacade.modifyProtocolRequestCarModelOptionSelection(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aIsSelected,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Protocol Car Model Option Discount
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aCarModelOptionId car Model Option Id
	 * @param aTransactionId transaction id
	 * @param aDiscount discount percentage amount
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelOptionDiscount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelOptionDiscount(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionId") BCcDataId aCarModelOptionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aTransactionId,
			@RequestParam(value = "discount", required = false) BigDecimal aDiscount,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelOptionAssignmentModificationResultOTO result = protocolRequestFacade.modifyProtocolRequestCarModelOptionDiscount(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aDiscount,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Protocol Car Model Option Discount Amount
	 *
	 * @param aModelMap model map
	 * @param aCarModelOptionId car Model Option Id
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aDiscountAmount discount amount
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelOptionDiscountAmount" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolCarModelOptionDiscountAmount(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionId") BCcDataId aCarModelOptionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aTransactionId,
			@RequestParam(value = "discountAmount", required = false) BigDecimal aDiscountAmount,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelOptionAssignmentModificationResultOTO result = protocolRequestFacade.modifyProtocolRequestCarModelOptionDiscountAmount(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aDiscountAmount,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Rollback Protocol Car Model Option Assignment Transaction
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 */
	@RequestMapping(value = "/rollbackProtocolCarModelOptionAssignmentTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackProtocolCarModelOptionAssignmentTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aTransactionId) {

		protocolRequestFacade.rollbackProtocolRequestCarModelOptionAssignmentTransaction(
				aProtocolCarModelId,
				aTransactionId);
	}

	// CarModelVersionDialog --------------------------------------------

	/**
	 * Gets Protocol Car Model Version Assignment Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId car model id
	 */
	@RequestMapping(value = "/getProtocolCarModelVersionAssignmentDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getProtocolCarModelVersionAssignmentDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId) {

		BCiCarModelVersionAssignmentDetailOTO data = protocolRequestFacade.getProtocolRequestCarModelVersionAssignmentDetail(aProtocolCarModelId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Information for setting grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCarModelVersionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCarModelVersionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolRequestCarModelVersionAssignmentGridViewType protocolCarModelGridViewType = BCnProtocolRequestCarModelVersionAssignmentGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolCarModelGridViewType);
		configuration = protocolRequestFacade.modifyProtocolRequestCarModelVersionGridConfiguration(
				aProtocolCarModelId,
				protocolCarModelGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Discount browse.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 * @param aTransactionId reference of transaction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCarModelVersionBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolCarModelVersionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId", required = false) BCcDataId aTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiCarModelVersionAssignmentBrowseViewOTO protocolBrowseViewOTO = protocolRequestFacade.getProtocolRequestCarModelVersionBrowseView(
				aProtocolCarModelId,
				aTransactionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBrowseViewOTO);
	}

	/**
	 * Read Protocol discount data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 * @param aTransactionId reference of transaction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolCarModelVersionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCarModelVersionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolRequestFacade.getProtocolRequestCarModelVersionBrowseExportAsyncProcess(
				aProtocolCarModelId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Commit Protocol Car Model Version Assignment Transaction
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aChangeTimestamp change timestamp
	 * @param aForceUpdate force update flag
	 */
	@RequestMapping(value = "/commitProtocolCarModelVersionAssignmentTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void commitProtocolCarModelVersionAssignmentTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId") BCcDataId aTransactionId,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp,
			@RequestParam(value = "forceUpdate") boolean aForceUpdate) {

		BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO protocolRequestCarModelVersionAssignmentCommitResultOTO = protocolRequestFacade.commitProtocolRequestCarModelVersionAssignmentTransaction(
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolRequestCarModelVersionAssignmentCommitResultOTO);
	}

	/**
	 * Modify Protocol Car Model Version Car Count
	 *
	 * @param aModelMap model map
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aCarCount changed data
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelVersionCarCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelVersionCarCount(
			ModelMap aModelMap,
			@RequestParam(value = "carModelVersionId") BCcDataId aCarModelVersionId,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carCount", required = false) Integer aCarCount,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelVersionAssignmentModificationResultOTO result = protocolRequestFacade.modifyProtocolRequestCarModelVersionCarCount(
				aProtocolCarModelId,
				aCarModelVersionId,
				aTransactionId,
				aCarCount,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Protocol Car Model Version Selection
	 *
	 * @param aModelMap model map
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aIsSelected changed data
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelVersionSelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelVersionSelection(
			ModelMap aModelMap,
			@RequestParam(value = "carModelVersionId") BCcDataId aCarModelVersionId,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId") BCcDataId aTransactionId,
			@RequestParam(value = "isSelected") boolean aIsSelected,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelVersionAssignmentModificationResultOTO result = protocolRequestFacade.modifyProtocolRequestCarModelVersionSelection(
				aProtocolCarModelId,
				aCarModelVersionId,
				aTransactionId,
				aIsSelected,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Rrollback Protocol Car Model Version Assignment Transaction
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 */
	@RequestMapping(value = "/rollbackProtocolCarModelVersionAssignmentTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackProtocolCarModelVersionAssignmentTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId") BCcDataId aTransactionId) {

		protocolRequestFacade.rollbackProtocolRequestCarModelVersionAssignmentTransaction(
				aProtocolCarModelId,
				aTransactionId);
	}

	/**
	 * Read Profitability Study Car Model Detail.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 */
	@RequestMapping(value = "/readProfitabilityStudyCarModelDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProfitabilityStudyCarModelDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId) {
		BCiProfitabilityStudyCarModelDetailOTO data = protocolRequestFacade.getProfitabilityStudyCarModelDetail(
				aProtocolCarModelId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	//Protocol Request - Protocol data

	/**
	 * Gets protocol request protocol data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId identifier
	 */
	@RequestMapping(value = "/readProtocolRequestProtocolData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestProtocolData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {
		BCiProtocolRequestProtocolDataOTO data = protocolRequestFacade.getProtocolRequestProtocolData(aProtocolRequestId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets protocol request protocol data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestProtocolITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyProtocolRequestProtocolData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolRequestProtocolData(
			ModelMap aModelMap,
			@Valid BCcgdProtocolRequestProtocolITO aProtocolRequestProtocolITO,
			BindingResult aBindingResult) {

		protocolRequestFacade.modifyProtocolRequestProtocolData(aProtocolRequestProtocolITO);
	}

	/**
	 * Read available Car Model Set List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId Protocol Request Id
	 */
	@RequestMapping(value = "/readProtocolDataAvailablePromoCodeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePromoCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {

		List<BCiProtocolPromoCodeOTO> promoCodeList = protocolRequestFacade.getAvailablePromoCodeList(aProtocolRequestId);
		getJsonSerializer().fillConvertedList(aModelMap, promoCodeList);
	}

	/**
	 * Gets Available Protocol Benefit List
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId identifier
	 */
	@RequestMapping(value = "/readAvailableProtocolBenefitList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolBenefitList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {
		List<com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO> data = protocolRequestFacade.getAvailableProtocolBenefitList(
				aProtocolRequestId);

		getJsonSerializer().fillConvertedList(aModelMap, data);
	}

	//Protocol Request - CONTRIB

	/**
	 * Read Profitability Study Data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId identifier
	 */
	@RequestMapping(value = "/readProfitabilityStudyData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProfitabilityStudyData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {
		BCiProfitabilityStudyDataOTO data = protocolRequestFacade.getProfitabilityStudyData(aProtocolRequestId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	//Protocol Request - Solicitation

	/**
	 * Read protocol request solicitation data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId identifier
	 */
	@RequestMapping(value = "/readProtocolRequestSolicitationData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolRequestSolicitationData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {
		BCiProtocolRequestSolicitationDataOTO data = protocolRequestFacade.getProtocolRequestSolicitationData(aProtocolRequestId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	//Protocol Request - Solicitation - CarPoolTotalCount dialog

	/**
			*Modifies the responsible user for the protocol request
	 * @param aModelMap model map
	 * @param aProtocolRequestId the identifier of the protocol  request
	 * @param aCarPoolTotalCount car pool total count
	 * @param aChangeTimestamp change timestamp
	 */

	@RequestMapping(value = "/modifyProtocolRequestSolicitationCarPoolTotalCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolRequestSolicitationCarPoolTotalCount(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId", required = true) BCcDataId aProtocolRequestId,
			@RequestParam(value = "carPoolTotalCount", required = true) Integer aCarPoolTotalCount,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
		protocolRequestFacade.modifyProtocolRequestSolicitationCarPoolTotalCount(aProtocolRequestId, aCarPoolTotalCount, aChangeTimestamp);
	}

	//Protocol Request - Scoring Points --------------------------------------------------------------------------------
	/**
	 * Adopt Protocol Request Solicitation Scoring
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolRequestId Protocol Request Id
	 */
	@RequestMapping(value = "/adoptProtocolRequestSolicitationScoring" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void adoptProtocolRequestSolicitationScoring(
			ModelMap aModelMap,
			@RequestParam(value = "protocolRequestId") BCcDataId aProtocolRequestId) {

		BCiProtocolRequestScoringAdoptionResultOTO result = protocolRequestFacade.adoptProtocolRequestSolicitationScoring(
				aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}
}
