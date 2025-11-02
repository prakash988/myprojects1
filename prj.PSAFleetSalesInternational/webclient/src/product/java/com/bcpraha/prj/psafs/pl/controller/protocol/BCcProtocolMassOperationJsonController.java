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
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnAvailableProtocolMassModificationProtocolGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCreationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassModificationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolMassOperationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolModificationDescriptorCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolModificationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolOperationDescriptorGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerCreationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerDefinitionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationInternalCommentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationExecutionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolCreationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationProcessInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolOperationDescriptorBrowseViewOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationJsonController}
 * </p>
 * <p>
 * Description: Protocol Mass Operation Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 23.06.2023 11:01
 */
@Controller
@RequestMapping(value = "/massOperation")
public class BCcProtocolMassOperationJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProtocolMassOperationFacade protocolMassOperationFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId aProtocolBaseConditionId
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCreationDescriptorBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCreationDescriptorBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolCreationDescriptorBrowseViewOTO result = protocolMassOperationFacade.getProtocolCreationDescriptorBrowseView(
				null,
				aProtocolBaseConditionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Information for setting grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId aProtocolBaseConditionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCreationDescriptorBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCreationDescriptorBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolCreationDescriptorGridViewType gridViewType = BCnProtocolCreationDescriptorGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = protocolMassOperationFacade.modifyProtocolCreationDescriptorGridConfiguration(
				null,
				aProtocolBaseConditionId,
				gridViewType,
				configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationContext aProtocolMassOperationContext
	 * @param aProtocolBaseConditionId aProtocolBaseConditionId
	 * @param aFilter filter
	 * @param aBindingResult result
	 */

	@RequestMapping(value = "/readProtocolMassOperationBrowseExportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})

	public void readProtocolMassOperationBrowseExportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationContext") BCnProtocolMassOperationContext aProtocolMassOperationContext,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getProtocolMassOperationBrowseExportAsyncProcess(
				aProtocolMassOperationContext,
				aProtocolBaseConditionId,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationContext aProtocolMassOperationContext
	 * @param aProtocolBaseConditionId aProtocolBaseConditionId
	 * @param aFilter filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readProtocolMassOperationBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassOperationBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationContext") BCnProtocolMassOperationContext aProtocolMassOperationContext,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getProtocolMassOperationBrowseExportAsyncProcess(
				aProtocolMassOperationContext,
				aProtocolBaseConditionId,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Creates the asynchronous process for exporting protocol mass creation data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 */
	@RequestMapping(value = "/protocolMassCreationDataImportTemplate" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getProtocolMassCreationDataImportTemplateAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId) {

		String processId = protocolMassOperationFacade.getProtocolMassCreationDataImportTemplateAsyncProcess(aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Imports the protocol mass creation data
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aDocumentId the document id
	 */
	@RequestMapping(value = "/importProtocolMassCreationDataAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getImportProtocolMassCreationDataAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId") BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "documentId") BCcDataId aDocumentId) {

		String processId = protocolMassOperationFacade.getImportProtocolMassCreationDataAsyncProcess(aProtocolBaseConditionId, aDocumentId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Deletes protocol mass operation
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/rejectProtocolMassOperation" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rejectProtocolMassOperation(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		protocolMassOperationFacade.rejectProtocolMassOperation(aProtocolMassOperationId, aChangeTimestamp);
	}

	/**
	 * Executes protocol mass operation
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 * @param aForceExecution force execution
	 */
	@RequestMapping(value = "/executeProtocolMassOperation" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void executeProtocolMassOperation(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp,
			@RequestParam(value = "forceExecution") boolean aForceExecution) {

		BCiProtocolMassOperationExecutionResultOTO result = protocolMassOperationFacade.executeProtocolMassOperation(
				aProtocolMassOperationId,
				aChangeTimestamp,
				aForceExecution);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Gets protocol mass operation execution process
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aChangeTimestamp change timestamp
	 * @param aForceExecution force execution
	 */
	@RequestMapping(value = "/executeProtocolMassOperationAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void protocolMassOperationExecutionAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp,
			@RequestParam(value = "forceExecution") boolean aForceExecution) {

		String processId = protocolMassOperationFacade.getProtocolMassOperationExecutionAsyncProcess(
				aProtocolMassOperationId,
				aChangeTimestamp,
				aForceExecution);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aProtocolOperationDescriptorId protocol operation descriptor id
	 */
	@RequestMapping(value = "/protocolOperationMessageList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getProtocolOperationMessageList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolDescriptorId") BCcDataId aProtocolOperationDescriptorId) {

		List<BCiMessageOTO> list = protocolMassOperationFacade.getProtocolOperationMessageList(aProtocolOperationDescriptorId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	//Protocol Creation Log file dialog

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationContext aProtocolMassOperationContext
	 * @param aProtocolBaseConditionId aProtocolBaseConditionId
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolMassOperationBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassOperationBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationContext") BCnProtocolMassOperationContext aProtocolMassOperationContext,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolMassOperationBrowseViewOTO result = protocolMassOperationFacade.getProtocolMassOperationBrowseView(
				aProtocolMassOperationContext,
				aProtocolBaseConditionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Information for setting grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationContext aProtocolMassOperationContext
	 * @param aProtocolBaseConditionId aProtocolBaseConditionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolMassOperationBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassOperationBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationContext") BCnProtocolMassOperationContext aProtocolMassOperationContext,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolMassOperationGridViewType gridViewType = BCnProtocolMassOperationGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = protocolMassOperationFacade.modifyProtocolMassOperationGridConfiguration(
				aProtocolMassOperationContext,
				aProtocolBaseConditionId,
				gridViewType, configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Get Available Mandant List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(
			ModelMap aModelMap) {
		List<BCnMandant> mandantList = protocolMassOperationFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.protocolMassOperationFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	///**
	//	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	//	 * @return protocol mass operation process info
	//	 */
	//	@NotNull
	//	@Valid
	//	@ValidTO
	//	BCiProtocolMassOperationProcessInfoOTO getProtocolMassOperationProcessInfo(BCcDataId aProtocolMassOperationId);

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 */
	@RequestMapping(value = "/readProtocolMassOperationProcessInfo" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassOperationProcessInfo(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId", required = true) BCcDataId aProtocolMassOperationId) {

		BCiProtocolMassOperationProcessInfoOTO result = protocolMassOperationFacade.getProtocolMassOperationProcessInfo(
				aProtocolMassOperationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	//Protocol List dialog

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolOperationDescriptorBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolOperationDescriptorBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolOperationDescriptorBrowseViewOTO result = protocolMassOperationFacade.getProtocolOperationDescriptorBrowseView(
				aProtocolMassOperationId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Information for setting grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolOperationDescriptorBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolOperationDescriptorBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolOperationDescriptorGridViewType gridViewType = BCnProtocolOperationDescriptorGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = protocolMassOperationFacade.modifyProtocolOperationDescriptorGridConfiguration(
				aProtocolMassOperationId,
				gridViewType,
				configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/* Modification operation */

	/**
	 * @param aModelMap ap with output data
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 */
	@RequestMapping(value = "/readProtocolMassModificationCreationData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassModificationCreationData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId) {

		BCiProtocolMassModificationCreationDataOTO result = protocolMassOperationFacade.getProtocolMassModificationCreationData(
				aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Creates new protocol mass modification
	 *
	 * @param aModificationType modification type
	 * @param aProtocolBaseConditionId the identifier of the protocol base condition
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/createProtocolMassModification" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProtocolMassModification(
			ModelMap aModelMap,
			@RequestParam(value = "modificationType") BCnProtocolMassOperationType aModificationType,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId) {

		BCcDataId protocolMassOperationId = protocolMassOperationFacade.createProtocolMassModification(
				aModificationType,
				aProtocolBaseConditionId);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, protocolMassOperationId);
	}

	/* Protocol Mass Modification Detail */

	/**
	 * Returns data for Tqb Header
	 *
	 * @param aModelMap ap with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 */
	@RequestMapping(value = "/readProtocolMassModificationDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassModificationDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId) {

		BCiProtocolMassOperationDetailOTO result = protocolMassOperationFacade.getProtocolMassOperationDetail(
				aProtocolMassOperationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Get list of currently filtered protocol modification descriptors and their total count.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolModificationDescriptorBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolModificationDescriptorBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolModificationDescriptorBrowseViewOTO result = protocolMassOperationFacade.getProtocolModificationDescriptorBrowseView(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Information for setting grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolModificationDescriptorBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolModificationDescriptorBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolModificationDescriptorGridViewType gridViewType = BCnProtocolModificationDescriptorGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = protocolMassOperationFacade.modifyProtocolModificationDescriptorGridConfiguration(
				aProtocolMassOperationId,
				gridViewType,
				configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aTransactionId aTransactionId
	 * @param aFilter filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readProtocolModificationDescriptorBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolModificationDescriptorBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getProtocolModificationDescriptorBrowseExportAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read Available Protocol Mass Modification LeaserList.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 */
	@RequestMapping(value = "/readAvailableProtocolMassModificationLeaserList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolMassModificationLeaserList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId) {
		List<BCiProtocolMassModificationLeaserKeyValueOTO> availableProtocolMassModificationLeaserList = this.protocolMassOperationFacade.getAvailableProtocolMassModificationLeaserList(
				aProtocolMassOperationId
		);
		getJsonSerializer().fillConvertedList(aModelMap, availableProtocolMassModificationLeaserList);
	}

	/**
	 * Start Protocol Modification Descriptor Transaction
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 */
	@RequestMapping(value = "/startProtocolModificationDescriptorTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startProtocolModificationDescriptorTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId) {

		BCcDataId transactionId = protocolMassOperationFacade.startProtocolModificationDescriptorTransaction(
				aProtocolMassOperationId);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, transactionId);
	}

	/**
	 * Select Protocol Modification Descriptor
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId aTransactionId
	 */
	@RequestMapping(value = "/selectProtocolModificationDescriptor" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void selectProtocolModificationDescriptor(
			ModelMap aModelMap,
			@RequestParam(value = "protocolModificationDescriptorId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolMassOperationFacade.selectProtocolModificationDescriptor(aProtocolMassOperationId, aTransactionId);
	}

	/**
	 * Deselect Protocol Modification Descriptor
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId aTransactionId
	 */
	@RequestMapping(value = "/deselectProtocolModificationDescriptor" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deselectProtocolModificationDescriptor(
			ModelMap aModelMap,
			@RequestParam(value = "protocolModificationDescriptorId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolMassOperationFacade.deselectProtocolModificationDescriptor(aProtocolMassOperationId, aTransactionId);
	}

	/* Protocol Mass Modification Detail Grid Toolbox Buttons */

	/**
	 * Selects the protocol modification descriptors
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter aFilter data filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readSelectAllProtocolModificationDescriptors" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSelectAllProtocolModificationDescriptors(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getSelectAllProtocolModificationDescriptorsAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Deselects the protocol modification descriptors
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter aFilter data filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readDeselectAllProtocolModificationDescriptors" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readDeselectAllProtocolModificationDescriptors(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getDeselectAllProtocolModificationDescriptorsAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Inverts existing selection of the protocol modification descriptors
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter aFilter data filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readInvertProtocolModificationDescriptorSelection" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readInvertProtocolModificationDescriptorSelection(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getInvertProtocolModificationDescriptorSelectionAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Rollbacks protocol modification descriptor transaction
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/rollbackProtocolModificationDescriptorTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackProtocolModificationDescriptorTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolMassOperationFacade.rollbackProtocolModificationDescriptorTransaction(
				aProtocolMassOperationId,
				aTransactionId);
	}

	/**
	 * Modifies protocol mass modification
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassModificationITO modification data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyProtocolMassModification" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolMassModification(
			ModelMap aModelMap,
			@Valid BCcgdProtocolMassOperationITO aProtocolMassModificationITO,
			BindingResult aBindingResult) {
		BCiProtocolMassOperationModificationResultOTO result = protocolMassOperationFacade.modifyProtocolMassOperation(
				aProtocolMassModificationITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);

	}

	/**
	 * Read readProtocolModificationDescriptorMessageList.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolModificationDescriptorId Protocol modification descriptor id
	 */
	@RequestMapping(value = "/readProtocolModificationDescriptorMessageList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolModificationDescriptorMessageList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolDescriptorId") BCcDataId aProtocolModificationDescriptorId) {
		List<BCiMessageOTO> ProtocolModificationDescriptorMessageList = this.protocolMassOperationFacade.getProtocolModificationDescriptorMessageList(
				aProtocolModificationDescriptorId);
		getJsonSerializer().fillConvertedList(aModelMap, ProtocolModificationDescriptorMessageList);
	}

	/* Mass Operation AddProtocol Dialog */

	/**
	 * Get list of currently filtered protocol modification descriptors and their total count.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAvailableProtocolMassModificationProtocolBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolMassModificationProtocolBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiAvailableProtocolMassModificationProtocolBrowseViewOTO result = protocolMassOperationFacade.getAvailableProtocolMassModificationProtocolBrowseView(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify protocol modification descriptor grid configuration according to given view type.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAvailableProtocolMassModificationProtocolBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolMassModificationProtocolBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnAvailableProtocolMassModificationProtocolGridViewType gridViewType = BCnAvailableProtocolMassModificationProtocolGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = protocolMassOperationFacade.modifyAvailableProtocolMassModificationProtocolGridConfiguration(
				aProtocolMassOperationId,
				gridViewType,
				configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aTransactionId aTransactionId
	 * @param aFilter filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readAvailableProtocolMassModificationProtocolBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolMassModificationProtocolBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getAvailableProtocolMassModificationProtocolBrowseExportAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Select Available Protocol
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId id
	 * @param aProtocolId the identifier of the protocol modification descriptor
	 * @param aTransactionId the identifier of the transaction
	 */
	@RequestMapping(value = "/selectAvailableProtocolMassModificationProtocol" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void selectAvailableProtocolMassModificationProtocol(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolMassOperationFacade.selectAvailableProtocolMassModificationProtocol(aProtocolMassOperationId, aProtocolId, aTransactionId);
	}

	/**
	 * Deselect Protocol Modification Descriptor
	 *
	 * @param aModelMap aModelMap
	 * @param aProtocolMassOperationId id
	 * @param aProtocolId the identifier of the protocol modification descriptor
	 * @param aTransactionId the identifier of the transaction
	 */
	@RequestMapping(value = "/deselectAvailableProtocolMassModificationProtocol" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deselectAvailableProtocolMassModificationProtocol(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolMassOperationFacade.deselectAvailableProtocolMassModificationProtocol(aProtocolMassOperationId, aProtocolId, aTransactionId);
	}

	/**
	 * Selects the protocol modification descriptors
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter aFilter data filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readSelectAllAvailableProtocolMassModificationProtocolsAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSelectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getSelectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Deselects the protocol modification descriptors
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter aFilter data filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Inverts existing selection of the protocol modification descriptors
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter aFilter data filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Rollbacks available protocol mass modification protocol transaction
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/rollbackAvailableProtocolMassModificationProtocolTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackAvailableProtocolMassModificationProtocolTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolMassOperationFacade.rollbackAvailableProtocolMassModificationProtocolTransaction(
				aProtocolMassOperationId,
				aTransactionId);
	}

	/**
	 * Dummy method to fulfill bcTransactionSelectionGridPlugin.urlCloseTransaction property
	 */
	@RequestMapping(value = "/closeProtocolModificationDescriptorTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void closeProtocolModificationDescriptorTransaction() {
	}

	/**
	 * Creates new protocol mass modification
	 *
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aTransactionId aTransactionId
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/createProtocolModificationDescriptorsAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createProtocolModificationDescriptorsAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		String processId = protocolMassOperationFacade.getCreateProtocolModificationDescriptorsAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Removes protocol modification descriptors
	 *
	 * @param aProtocolMassOperationId id
	 * @param aTransactionId the identifier of the transaction
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/deleteProtocolModificationDescriptorsAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteProtocolModificationDescriptorsAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {
		String processId = protocolMassOperationFacade.getDeleteProtocolModificationDescriptorsAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/* Mass Operation Update Car Model Rules Dialog */

	/**
	 * Get list of currently filtered car model rules.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aTransactionId aTransactionId
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolMassModificationCarModelBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassModificationCarModelBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolMassModificationCarModelBrowseViewOTO result = protocolMassOperationFacade.getProtocolMassModificationCarModelBrowseView(
				aProtocolMassOperationId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify protocol mass modification car model rule grid configuration
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolMassModificationCarModelBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassModificationCarModelBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolMassModificationCarModelGridViewType gridViewType = BCnProtocolMassModificationCarModelGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = protocolMassOperationFacade.modifyProtocolMassModificationCarModelGridConfiguration(
				aProtocolMassOperationId,
				gridViewType,
				configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aTransactionId aTransactionId
	 * @param aFilter filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readProtocolMassModificationCarModelBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassModificationCarModelBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getProtocolMassModificationCarModelBrowseExportAsyncProcess(
				aProtocolMassOperationId,
				aTransactionId,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Modify protocol mass modification car model update rule
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @param aProtocolMassModificationCarModelUpdateRule protocol mass modification car model update rule
	 */
	@RequestMapping(value = "/modifyProtocolMassModificationCarModelUpdateRule" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolMassModificationCarModelUpdateRule(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "protocolMassModificationCarModelId") BCcDataId aProtocolMassModificationCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "protocolMassModificationCarModelUpdateRule", required = false) BCnProtocolMassModificationCarModelUpdateRule aProtocolMassModificationCarModelUpdateRule) {

		BCiProtocolMassModificationCarModelModificationResultOTO result = protocolMassOperationFacade.modifyProtocolMassModificationCarModelUpdateRule(
				aProtocolMassOperationId,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				aProtocolMassModificationCarModelUpdateRule);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify protocol mass modification car model discount basis type
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @param aProtocolMassModificationCarModelDiscountBasisType protocol mass modification discount basis type
	 */
	@RequestMapping(value = "/modifyProtocolMassModificationCarModelDiscountBasisType" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolMassModificationCarModelDiscountBasisType(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "protocolMassModificationCarModelId") BCcDataId aProtocolMassModificationCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "protocolMassModificationCarModelDiscountBasisType", required = false) BCnProtocolMassModificationCarModelDiscountBasisType aProtocolMassModificationCarModelDiscountBasisType) {

		BCiProtocolMassModificationCarModelModificationResultOTO result = protocolMassOperationFacade.modifyProtocolMassModificationCarModelDiscountBasisType(
				aProtocolMassOperationId,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				aProtocolMassModificationCarModelDiscountBasisType);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify protocol mass modification car model discount
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolMassModificationCarModelId protocol mass modification car model id
	 * @param aTransactionId transaction id
	 * @param aDiscount discount
	 */
	@RequestMapping(value = "/modifyProtocolMassModificationCarModelDiscount" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolMassModificationCarModelDiscount(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "protocolMassModificationCarModelId") BCcDataId aProtocolMassModificationCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "discount", required = false) BigDecimal aDiscount) {

		BCiProtocolMassModificationCarModelModificationResultOTO result = protocolMassOperationFacade.modifyProtocolMassModificationCarModelDiscount(
				aProtocolMassOperationId,
				aProtocolMassModificationCarModelId,
				aTransactionId,
				aDiscount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Start protocol mass modification car model rule transaction
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 */
	@RequestMapping(value = "/startProtocolMassModificationCarModelTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startProtocolMassModificationCarModelTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId) {

		BCcDataId transactionId = protocolMassOperationFacade.startProtocolMassModificationCarModelTransaction(
				aProtocolMassOperationId);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, transactionId);
	}

	/**
	 * Commit protocol mass modification car model rule transaction
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 */
	@RequestMapping(value = "/commitProtocolMassModificationCarModelTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void commitProtocolMassModificationCarModelTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		BCiProtocolMassOperationModificationResultOTO result = protocolMassOperationFacade.commitProtocolMassModificationCarModelTransaction(
				aProtocolMassOperationId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/* Mass Operation Update Car Model Rules Dialog */

	/**
	 * Rollback protocol mass modification car model rule transaction
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aTransactionId transaction id
	 */
	@RequestMapping(value = "/rollbackProtocolMassModificationCarModelTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackProtocolMassModificationCarModelTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		protocolMassOperationFacade.rollbackProtocolMassModificationCarModelTransaction(
				aProtocolMassOperationId, aTransactionId);
	}
	/* Internal Comment Dialog*/

	/**
	 * Read Internal Comment Data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 */
	@RequestMapping(value = "/readProtocolMassModificationInternalCommentData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassModificationInternalCommentData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId) {

		BCiProtocolMassModificationInternalCommentDataOTO result = protocolMassOperationFacade.getProtocolMassModificationInternalCommentData(
				aProtocolMassOperationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Internal Comment.
	 *
	 * @param aModelMap map with output data
	 * @param aBCiProtocolMassModificationInternalCommentITO aBCiProtocolMassModificationInternalCommentITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyProtocolMassModificationInternalComment" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolMassModificationInternalComment(
			ModelMap aModelMap,
			@Valid BCcgdProtocolMassModificationInternalCommentITO aBCiProtocolMassModificationInternalCommentITO,
			BindingResult aBindingResult) {

		protocolMassOperationFacade.modifyProtocolMassModificationInternalComment(aBCiProtocolMassModificationInternalCommentITO);
	}

	/* Execute Update Process Dialog*/

	/**
	 * Read Protocol Mass Operation Execution Data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 */
	@RequestMapping(value = "/readProtocolMassOperationExecutionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassOperationExecutionData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId) {

		BCiProtocolMassOperationExecutionDataOTO result = protocolMassOperationFacade.getProtocolMassOperationExecutionData(
				aProtocolMassOperationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Execute Protocol Mass Operation.
	 *
	 * @param aModelMap map with output data
	 * @param aBCiProtocolMassOperationExecutionITO aBCiProtocolMassOperationExecutionITO
	 * @param aBindingResult result of the validation process
	 * @param aConfirmedMessageCodeList aConfirmedMessageCodeList
	 */
	@RequestMapping(value = "/executeProtocolMassOperationDialog" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void executeProtocolMassOperationDialog(
			ModelMap aModelMap,
			@Valid BCcgdProtocolMassOperationExecutionITO aBCiProtocolMassOperationExecutionITO,
			BindingResult aBindingResult,
			@RequestParam(value = "confirmedMessageCodeList", required = false) List<String> aConfirmedMessageCodeList) {

		BCiProtocolMassOperationExecutionResultOTO result = protocolMassOperationFacade.executeProtocolMassOperation(
				aBCiProtocolMassOperationExecutionITO,
				aConfirmedMessageCodeList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Cancel Scheduled Protocol Mass Operation Execution.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aChangeTimestamp aChangeTimestamp
	 */
	@RequestMapping(value = "/cancelScheduledProtocolMassOperationExecution" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void cancelScheduledProtocolMassOperationExecution(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {

		BCiModificationResultOTO result = protocolMassOperationFacade.cancelScheduledProtocolMassOperationExecution(
				aProtocolMassOperationId,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/* Overlapping Models Dialog */

	/**
	 * Read data.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolModificationDescriptorId aProtocolModificationDescriptorId
	 * @param aDataFilter protocol request data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolModificationDescriptorCarModelBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolModificationDescriptorCarModelBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolModificationDescriptorId") BCcDataId aProtocolModificationDescriptorId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolModificationDescriptorCarModelBrowseViewOTO result = protocolMassOperationFacade.getProtocolModificationDescriptorCarModelBrowseView(
				aProtocolModificationDescriptorId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Information for setting grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolModificationDescriptorId aProtocolModificationDescriptorId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolModificationDescriptorCarModelBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolModificationDescriptorCarModelBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolModificationDescriptorId") BCcDataId aProtocolModificationDescriptorId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolModificationDescriptorCarModelGridViewType gridViewType = BCnProtocolModificationDescriptorCarModelGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = protocolMassOperationFacade.modifyProtocolModificationDescriptorCarModelGridConfiguration(
				aProtocolModificationDescriptorId,
				gridViewType,
				configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolModificationDescriptorId aProtocolModificationDescriptorId
	 * @param aFilter filter
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/readProtocolModificationDescriptorCarModelBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})

	public void readProtocolModificationDescriptorCarModelBrowseExportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolModificationDescriptorId") BCcDataId aProtocolModificationDescriptorId,
			@Valid BCcgdPsafsExportDataFilterITO aFilter,
			BindingResult aBindingResult) {

		String processId = protocolMassOperationFacade.getProtocolModificationDescriptorCarModelBrowseExportAsyncProcess(
				aProtocolModificationDescriptorId,
				aFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/* Ready 4 Execution */

	/**
	 * Mark Protocol Mass Operation As Ready For Execution
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aChangeTimestamp aChangeTimestamp
	 */
	@RequestMapping(value = "/markProtocolMassOperationAsReadyForExecution" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void markProtocolMassOperationAsReadyForExecution(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		BCiModificationResultOTO result = protocolMassOperationFacade.markProtocolMassOperationAsReadyForExecution(
				aProtocolMassOperationId,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/* Reopen 4 Editing */

	/**
	 * Unmark Protocol Mass Operation As Ready For Execution
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aChangeTimestamp aChangeTimestamp
	 */
	@RequestMapping(value = "/unmarkProtocolMassOperationAsReadyForExecution" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void unmarkProtocolMassOperationAsReadyForExecution(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		BCiModificationResultOTO result = protocolMassOperationFacade.unmarkProtocolMassOperationAsReadyForExecution(
				aProtocolMassOperationId,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/* Delete mass operation */

	/**
	 * Delete Protocol Mass Operation
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId aProtocolMassOperationId
	 * @param aChangeTimestamp aChangeTimestamp
	 */
	@RequestMapping(value = "/deleteProtocolMassOperation" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteProtocolMassOperation(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		protocolMassOperationFacade.deleteProtocolMassOperation(
				aProtocolMassOperationId,
				aChangeTimestamp);
	}

	/* Mass creation for customer*/

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerId the customer identifier
	 */
	@RequestMapping(value = "/readProtocolMassCreationForCustomerCreationData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassCreationForCustomerCreationData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId) {

		BCiProtocolMassCreationForCustomerCreationDataOTO result = protocolMassOperationFacade.getProtocolMassCreationForCustomerCreationData(
				aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aProtocolMassCreationForCustomerCreationDataITO the creation data ITO
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/createProtocolMassCreationForCustomer" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProtocolMassCreationForCustomer(
			ModelMap aModelMap,
			@Valid BCcgdProtocolMassCreationForCustomerCreationDataITO aProtocolMassCreationForCustomerCreationDataITO,
			BindingResult aBindingResult) {

		/* HPTASK ilja.meleskevic 18/09/2024 12:00  uncomment once ready on BL */

		BCcDataId protocolMassOperationId = protocolMassOperationFacade.createProtocolMassCreationForCustomer(
				aProtocolMassCreationForCustomerCreationDataITO);

		getJsonSerializer().fillConvertedIdentifier(aModelMap, protocolMassOperationId);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 */
	@RequestMapping(value = "/readProtocolMassCreationForCustomerDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolMassCreationForCustomerDefinitionData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolMassOperationId") BCcDataId aProtocolMassOperationId) {

		/* HPTASK ilja.meleskevic 18/09/2024 12:00  uncomment once ready on BL */

//		BCiProtocolMassCreationForCustomerDefinitionDataOTO result = protocolMassOperationFacade.getProtocolMassCreationForCustomerDefinitionData(
//				aCustomerId);
//		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aProtocolMassCreationForCustomerDefinitionDataITO definition data
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/modifyProtocolMassCreationForCustomerDefinition" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolMassCreationForCustomerDefinition(
			ModelMap aModelMap,
			@Valid BCcgdProtocolMassCreationForCustomerDefinitionDataITO aProtocolMassCreationForCustomerDefinitionDataITO,
			BindingResult aBindingResult) {

		/* HPTASK ilja.meleskevic 18/09/2024 12:00  uncomment once ready on BL */

//		BCiProtocolMassOperationModificationResultOTO result = protocolMassOperationFacade.modifyProtocolMassCreationForCustomerDefinition(
//				aProtocolMassCreationForCustomerDefinitionDataITO);
//		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerId the customer identifier
	 * @param aProtocolMassOperationId the identifier of the protocol mass operation
	 * @param aProtocolMassCreationForCustomerDefinitionITO definition data
	 */
	@RequestMapping(value = "/validateProtocolMassCreationForCustomerDefinition" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void validateProtocolMassCreationForCustomerDefinition(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolMassOperationId", required = false) BCcDataId aProtocolMassOperationId,
			@Valid BCcgdProtocolMassCreationForCustomerDefinitionITO aProtocolMassCreationForCustomerDefinitionITO,
			BindingResult aBindingResult) {

		BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO result = protocolMassOperationFacade.validateProtocolMassCreationForCustomerDefinition(
				aCustomerId,
				aProtocolMassOperationId,
				aProtocolMassCreationForCustomerDefinitionITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read Available Protocol Type List
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Identifier of the customer
	 * @param aMandantId Identifier of the mandant
	 * @param aProtocolMassOperationId Identifier of the protocol mass operation id
	 * @param aValidSince valid since
	 */
	@RequestMapping(value = "/readAvailableProtocolTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolMassOperationId", required = false) BCcDataId aProtocolMassOperationId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId,
			@RequestParam(value = "validSince") Date aValidSince
	) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableProtocolTypeList = this.protocolMassOperationFacade.getAvailableProtocolTypeList(
				aCustomerId,
				aProtocolMassOperationId,
				aMandantId,
				aValidSince
		);
		getJsonSerializer().fillConvertedList(aModelMap, availableProtocolTypeList);
	}

	/**
	 * Read Available PromoCode List.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aValidSince valid since
	 */
	@RequestMapping(value = "/readAvailablePromoCodeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailablePromoCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolTypeId") BCcDataId aProtocolTypeId,
			@RequestParam(value = "validSince") Date aValidSince
	) {
		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeList = this.protocolMassOperationFacade.getAvailablePromoCodeList(
				aProtocolTypeId,
				aValidSince
		);
		getJsonSerializer().fillConvertedList(aModelMap, availablePromoCodeList);
	}

}
