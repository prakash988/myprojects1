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

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelOptionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolCarModelVersionAssignmentGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolDiscountFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelVersionAssignmentCommitResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolDiscountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelRemovalType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolDiscountJsonController}
 * </p>
 * <p>
 * Description: Protocol Discount
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author priyanka.khatawate
 * @date 05-11-2020 13:11
 */

@Controller
@RequestMapping(value = "/protocolDiscount")
public class BCcProtocolDiscountJsonController extends BCcAbstractJsonController {
	@Autowired
	private BCiProtocolDiscountFacade protocolDiscountFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read protocol's discount data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aProtocolId identifier of the customer
	 */
	@RequestMapping(value = "/readProtocolDiscountData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolDiscountData(ModelMap aModelMap, @RequestParam(value = "protocolId") BCcDataId aProtocolId) {

		BCiProtocolDiscountDataOTO protocolDiscountDataOTO = this.protocolDiscountFacade.getProtocolDiscountData(aProtocolId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolDiscountDataOTO);
	}

	/**
	 * Read Protocol Discount browse.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId identifier of the protocol,
	 * @param aReferenceDate reference date
	 * @param aTransactionId reference of transaction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCarModelBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolCarModelBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "referenceDate",required = false) Date aReferenceDate,
			@RequestParam(value = "transactionId",required = false) BCcDataId aTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolCarModelBrowseViewOTO protocolBrowseViewOTO = this.protocolDiscountFacade.getProtocolCarModelBrowseView(
				aProtocolId,
				aReferenceDate,
				aTransactionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBrowseViewOTO);
	}

	/**
	 * Information for setting protocol car model grid.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId identifier of the protocol
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCarModelBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCarModelBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolCarModelGridViewType protocolCarModelGridViewType = BCnProtocolCarModelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolCarModelGridViewType);
		configuration = protocolDiscountFacade.modifyProtocolCarModelGridConfiguration(
				aProtocolId,
				protocolCarModelGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol discount data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId identifier of the protocol
	 * @param aReferenceDate filter with date
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolCarModelBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolCarModelBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "referenceDate", required = false) Date aReferenceDate,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolDiscountFacade.getProtocolCarModelBrowseExportAsyncProcess(
				aProtocolId,
				aReferenceDate,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * start Protocol CarModel Transaction.
	 *
	 * @param aModelMap model map to fill in
	 * @param aProtocolId identifier of the customer
	 */
	@RequestMapping(value = "/startProtocolCarModelTransaction" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void startProtocolCarModelTransaction(ModelMap aModelMap, @RequestParam(value = "protocolId") BCcDataId aProtocolId) {

		BCiProtocolCarModelStartTransactionResultOTO startTransactionResultOTO = this.protocolDiscountFacade.startProtocolCarModelTransaction(
				aProtocolId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, startTransactionResultOTO);
	}

	/**
	 * commit Protocol CarModel Transaction
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId identifier of the transaction
	 */
	@RequestMapping(value = "/commitProtocolCarModelTransaction" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void commitProtocolCarModelTransaction(
			ModelMap aModelMap,
			@RequestParam("protocolId") BCcDataId aProtocolId,
			@RequestParam("transactionId") BCcDataId aTransactionId) {
		BCiProtocolCarModelTransactionResultOTO commitProtocolCarModelTransactionOTO = this.protocolDiscountFacade.commitProtocolCarModelTransaction(
				aProtocolId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, commitProtocolCarModelTransactionOTO);
	}

	/**
	 * rollback Protocol CarModel Transaction
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aTransactionId identifier of the transaction
	 */
	@RequestMapping(value = "/rollbackProtocolCarModelTransaction" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void rollbackProtocolCarModelTransaction(
			ModelMap aModelMap,
			@RequestParam("protocolId") BCcDataId aProtocolId,
			@RequestParam("transactionId") BCcDataId aTransactionId) {

		this.protocolDiscountFacade.rollbackProtocolCarModelTransaction(aProtocolId, aTransactionId);
	}

	// CAR MODEL --------------------------------------------------------

	/**
	 * Gets Car Model Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId car model id
	 * @param aTransactionId car model id
	 */
	@RequestMapping(value = "/getCarModelDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getCarModelDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId",required = false) BCcDataId aTransactionId) {

		BCiCarModelDetailOTO carModelDetailOTO = protocolDiscountFacade.getCarModelDetail(aProtocolCarModelId, aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelDetailOTO);
	}

	/**
	 * Gets Car Model Detail for New
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId car model id
	 * @param aTransactionId car model id
	 */
	@RequestMapping(value = "/getCarModelDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getCarModelDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		BCiCarModelDetailOTO carModelDetailOTO = protocolDiscountFacade.getCarModelDetailForNew(aProtocolId, aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelDetailOTO);
	}

	/**
	 * Creates car model
	 *
	 * @param aModelMap model map
	 * @param aProtocolId protocol id
	 * @param aTransactionId transaction id
	 * @param aCarModelITO car model ITO
	 */
	@RequestMapping(value = "/createCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModel") BCiCarModelITO aCarModelITO) {
		BCiProtocolCarModelModificationResultOTO resultOTO = protocolDiscountFacade.createCarModel(aProtocolId, aTransactionId, aCarModelITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Creates car model
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aChangeTimestamp timestamp
	 * @param aCarModelITO car model ITO
	 * @param aCarModelChangeTimestamp timestamp
	 * @param aDataFilter data filter
	 */
	@RequestMapping(value = "/modifyCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp,
			@RequestParam(value = "carModel") BCiCarModelITO aCarModelITO,
			@RequestParam(value = "carModelChangeTimestamp",required = false) Long aCarModelChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolCarModelModificationResultOTO resultOTO = protocolDiscountFacade.modifyCarModel(
				aProtocolCarModelId,
				aTransactionId,
				aChangeTimestamp,
				aCarModelITO,
				aCarModelChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Add car model
	 *
	 * @param aModelMap model map
	 * @param aProtocolId protocol id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aTransactionId transaction id
	 */
	@RequestMapping(value = "/addCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "protocolBaseConditionCarModelId") BCcDataId aProtocolBaseConditionCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = protocolDiscountFacade.addCarModel(
				aProtocolId,
				aProtocolBaseConditionCarModelId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolCarModelModificationResultOTO);
	}

	/**
	 * Creates car model
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 */
	@RequestMapping(value = "/removeCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = protocolDiscountFacade.removeCarModel(
				aProtocolCarModelId,
				aTransactionId,
				BCnProtocolCarModelRemovalType.DELETION);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolCarModelModificationResultOTO);
	}

	/**
	 * Gets available car model list
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId protocol id
	 * @param aTransactionId transaction Id
	 * @param aOnlyOpenCarModels Boolean
	 * @param aOnlySignificantCarModels Boolean
	 * @param aSearchPattern String
	 */
	@RequestMapping(value = "/readAvailableCarModelList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "onlyOpenCarModels",required = false) Boolean aOnlyOpenCarModels,
			@RequestParam(value = "onlySignificantCarModels",required = false) Boolean aOnlySignificantCarModels,
			@RequestParam(value = "searchPattern",required = false) String aSearchPattern) {

		List<BCiProtocolBaseConditionCarModelOTO> availableCarModelList = protocolDiscountFacade.getAvailableCarModelList(
				aProtocolId,
				aTransactionId,
				aOnlyOpenCarModels,
				aOnlySignificantCarModels,
				aSearchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, availableCarModelList);
	}

	/**
	 * Gets Available Car Model Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId protocol id
	 * @param aTransactionId car model id
	 */
	@RequestMapping(value = "/getAvailableCarModelDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getAvailableCarModelDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId) {

		BCiAvailableProtocolBaseConditionCarModelDetailOTO result = protocolDiscountFacade.getAvailableCarModelDetail(
				aProtocolId,
				aTransactionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Add Car Model List
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId protocol id
	 * @param aProtocolBaseConditionCarModelIdList aProtocolBaseConditionCarModelIdList
	 * @param aTransactionId car model id
	 */
	@RequestMapping(value = "/addCarModelList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void addCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "protocolBaseConditionCarModelIdList") List<BCcDataId> aProtocolBaseConditionCarModelIdList) {

		BCiModificationResultOTO result = protocolDiscountFacade.addCarModelList(
				aProtocolId,
				aTransactionId,
				aProtocolBaseConditionCarModelIdList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	// CELL EDITING --------------------------------------------

	/**
	 * modify Protocol CarModel car count
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarCount car count
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter filter with given fields
	 */
	@RequestMapping(value = "/modifyProtocolCarModelCarCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelCarCount(
			ModelMap aModelMap,
			@RequestParam("protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carCount",required = false) Integer aCarCount,
			@RequestParam(value = "changeTimestamp",required = false) Long aChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = this.protocolDiscountFacade.modifyProtocolCarModelCarCount(
				aProtocolCarModelId,
				aTransactionId,
				aCarCount,
				aChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolCarModelModificationResultOTO);
	}

	/**
	 * modify Protocol CarModel discount
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aDiscount discount
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter filter with given fields
	 */
	@RequestMapping(value = "/modifyProtocolCarModelDiscount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelDiscount(
			ModelMap aModelMap,
			@RequestParam("protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "discount",required = false) BigDecimal aDiscount,
			@RequestParam(value = "changeTimestamp",required = false) Long aChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = this.protocolDiscountFacade.modifyProtocolCarModelDiscount(
				aProtocolCarModelId,
				aTransactionId,
				aDiscount,
				aChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolCarModelModificationResultOTO);
	}

	/**
	 * modify Protocol CarModel discount type
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aDiscountType discount type
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter filter with given fields
	 */
	@RequestMapping(value = "/modifyProtocolCarModelDiscountType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelDiscountType(
			ModelMap aModelMap,
			@RequestParam("protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("discountType") BCnDiscountType aDiscountType,
			@RequestParam(value = "changeTimestamp",required = false) Long aChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = this.protocolDiscountFacade.modifyProtocolCarModelDiscountType(
				aProtocolCarModelId,
				aTransactionId,
				aDiscountType,
				aChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolCarModelModificationResultOTO);
	}

	/**
	 * modify Protocol CarModel comment
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aCarModelComment car model comment
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter filter with given fields
	 */
	@RequestMapping(value = "/modifyProtocolCarModelCarModelComment" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelCarModelComment(
			ModelMap aModelMap,
			@RequestParam("protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelComment",required = false) String aCarModelComment,
			@RequestParam(value = "changeTimestamp",required = false) Long aChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = this.protocolDiscountFacade.modifyProtocolCarModelCarModelComment(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelComment,
				aChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolCarModelModificationResultOTO);
	}

	/**
	 * modify Protocol CarModel comment
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId the identifier of the protocol
	 * @param aTransactionId the identifier of the transaction
	 * @param aPremiumComment comment
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter filter with given fields
	 */
	@RequestMapping(value = "/modifyProtocolCarModelPremiumComment" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelPremiumComment(
			ModelMap aModelMap,
			@RequestParam("protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "premiumComment",required = false) String aPremiumComment,
			@RequestParam(value = "changeTimestamp",required = false) Long aChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = this.protocolDiscountFacade.modifyProtocolCarModelPremiumComment(
				aProtocolCarModelId,
				aTransactionId,
				aPremiumComment,
				aChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolCarModelModificationResultOTO);
	}

	// CarModelOptionAssignmentDialog --------------------------------------------

	/**
	 * Gets Protocol Car Model Option Assignment Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId car model id
	 * @param aTransactionId car model id
	 */
	@RequestMapping(value = "/getProtocolCarModelOptionAssignmentDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getProtocolCarModelOptionAssignmentDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId",required = false) BCcDataId aTransactionId) {

		BCiCarModelOptionAssignmentDetailOTO data = protocolDiscountFacade.getProtocolCarModelOptionAssignmentDetail(
				aProtocolCarModelId,
				aTransactionId);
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

		BCnProtocolCarModelOptionAssignmentGridViewType protocolCarModelGridViewType = BCnProtocolCarModelOptionAssignmentGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolCarModelGridViewType);
		configuration = protocolDiscountFacade.modifyProtocolCarModelOptionGridConfiguration(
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
	 * @param aCarModelOptionAssignmentTransactionId Car Model Option Assignment Transaction Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCarModelOptionBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolCarModelOptionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId", required = false) BCcDataId aCarModelOptionAssignmentTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiCarModelOptionAssignmentBrowseViewOTO protocolBrowseViewOTO = this.protocolDiscountFacade.getProtocolCarModelOptionBrowseView(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBrowseViewOTO);
	}

	/**
	 * Read Protocol discount data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 * @param aTransactionId reference of transaction
	 * @param aCarModelOptionAssignmentTransactionId Car Model Option Assignment Transaction Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolCarModelOptionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCarModelOptionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId", required = false) BCcDataId aCarModelOptionAssignmentTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolDiscountFacade.getProtocolCarModelOptionBrowseExportAsyncProcess(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Commit Protocol Car Model Option Assignment Transaction
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aCarModelOptionAssignmentTransactionId Car Model Option Assignment Transaction Id
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/commitProtocolCarModelOptionAssignmentTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void commitProtocolCarModelOptionAssignmentTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aCarModelOptionAssignmentTransactionId,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolCarModelModificationResultOTO result = protocolDiscountFacade.commitProtocolCarModelOptionAssignmentTransaction(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
				aChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Protocol Car Model Option Discount
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aCarModelOptionId car Model Option Id
	 * @param aTransactionId transaction id
	 * @param aCarModelOptionAssignmentTransactionId Car Model Option Assignment Transaction Id
	 * @param aIsSelected option selection
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelOptionSelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelOptionSelection(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionId") BCcDataId aCarModelOptionId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aCarModelOptionAssignmentTransactionId,
			@RequestParam(value = "isSelected") boolean aIsSelected,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelOptionAssignmentModificationResultOTO result = this.protocolDiscountFacade.modifyProtocolCarModelOptionSelection(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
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
	 * @param aCarModelOptionAssignmentTransactionId Car Model Option Assignment Transaction Id
	 * @param aDiscount discount percentage amount
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelOptionDiscount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelOptionDiscount(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "carModelOptionId") BCcDataId aCarModelOptionId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aCarModelOptionAssignmentTransactionId,
			@RequestParam(value = "discount", required = false) BigDecimal aDiscount,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelOptionAssignmentModificationResultOTO result = this.protocolDiscountFacade.modifyProtocolCarModelOptionDiscount(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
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
	 * @param aCarModelOptionAssignmentTransactionId Car Model Option Assignment Transaction Id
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
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aCarModelOptionAssignmentTransactionId,
			@RequestParam(value = "discountAmount", required = false) BigDecimal aDiscountAmount,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelOptionAssignmentModificationResultOTO result = this.protocolDiscountFacade.modifyProtocolCarModelOptionDiscountAmount(
				aProtocolCarModelId,
				aCarModelOptionId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId,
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
	 * @param aCarModelOptionAssignmentTransactionId Car Model Option Assignment Transaction Id
	 */
	@RequestMapping(value = "/rollbackProtocolCarModelOptionAssignmentTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackProtocolCarModelOptionAssignmentTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelOptionAssignmentTransactionId") BCcDataId aCarModelOptionAssignmentTransactionId) {

		protocolDiscountFacade.rollbackProtocolCarModelOptionAssignmentTransaction(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelOptionAssignmentTransactionId);
	}

	// CarModelVersionDialog --------------------------------------------

	/**
	 * Gets Protocol Car Model Version Assignment Detail
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId car model id
	 * @param aTransactionId car model id
	 */
	@RequestMapping(value = "/getProtocolCarModelVersionAssignmentDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getProtocolCarModelVersionAssignmentDetail(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId",required = false) BCcDataId aTransactionId) {

		BCiCarModelVersionAssignmentDetailOTO data = protocolDiscountFacade.getProtocolCarModelVersionAssignmentDetail(
				aProtocolCarModelId,
				aTransactionId);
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

		BCnProtocolCarModelVersionAssignmentGridViewType protocolCarModelGridViewType = BCnProtocolCarModelVersionAssignmentGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolCarModelGridViewType);
		configuration = protocolDiscountFacade.modifyProtocolCarModelVersionGridConfiguration(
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
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolCarModelVersionBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolCarModelVersionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId", required = false) BCcDataId aCarModelVersionAssignmentTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiCarModelVersionAssignmentBrowseViewOTO protocolBrowseViewOTO = this.protocolDiscountFacade.getProtocolCarModelVersionBrowseView(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBrowseViewOTO);
	}

	/**
	 * Read Protocol discount data export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolCarModelId identifier
	 * @param aTransactionId reference of transaction
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolCarModelVersionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolCarModelVersionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId", required = false) BCcDataId aCarModelVersionAssignmentTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolDiscountFacade.getProtocolCarModelVersionBrowseExportAsyncProcess(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Commit Protocol Car Model Version Assignment Transaction
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aChangeTimestamp change timestamp
	 * @param aForceUpdate force update flag
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/commitProtocolCarModelVersionAssignmentTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void commitProtocolCarModelVersionAssignmentTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId") BCcDataId aCarModelVersionAssignmentTransactionId,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp,
			@RequestParam(value = "forceUpdate") boolean aForceUpdate,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiProtocolCarModelVersionAssignmentCommitResultOTO protocolCarModelVersionAssignmentCommitResultOTO = protocolDiscountFacade.commitProtocolCarModelVersionAssignmentTransaction(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId,
				aChangeTimestamp,
				aDataFilter,
				aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolCarModelVersionAssignmentCommitResultOTO);
	}

	/**
	 * Modify Protocol Car Model Version Car Count
	 *
	 * @param aModelMap model map
	 * @param aCarModelVersionId the identifier of the car model version
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aCarCount changed data
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelVersionCarCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelVersionCarCount(
			ModelMap aModelMap,
			@RequestParam(value = "carModelVersionId") BCcDataId aCarModelVersionId,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId") BCcDataId aCarModelVersionAssignmentTransactionId,
			@RequestParam(value = "carCount", required = false) Integer aCarCount,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelVersionAssignmentModificationResultOTO result = this.protocolDiscountFacade.modifyProtocolCarModelVersionCarCount(
				aProtocolCarModelId,
				aCarModelVersionId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId,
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
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 * @param aIsSelected changed data
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyProtocolCarModelVersionSelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelVersionSelection(
			ModelMap aModelMap,
			@RequestParam(value = "carModelVersionId") BCcDataId aCarModelVersionId,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId") BCcDataId aCarModelVersionAssignmentTransactionId,
			@RequestParam(value = "isSelected") boolean aIsSelected,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {
		BCiCarModelVersionAssignmentModificationResultOTO result = this.protocolDiscountFacade.modifyProtocolCarModelVersionSelection(
				aProtocolCarModelId,
				aCarModelVersionId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId,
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
	 * @param aCarModelVersionAssignmentTransactionId the identifier of the car model version assignment transaction
	 */
	@RequestMapping(value = "/rollbackProtocolCarModelVersionAssignmentTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackProtocolCarModelVersionAssignmentTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "carModelVersionAssignmentTransactionId") BCcDataId aCarModelVersionAssignmentTransactionId) {

		protocolDiscountFacade.rollbackProtocolCarModelVersionAssignmentTransaction(
				aProtocolCarModelId,
				aTransactionId,
				aCarModelVersionAssignmentTransactionId);
	}

	/**
	 * Modify Protocol Car Model Dealer Rest Margin
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aDealerRestMargin dealer Rest Margin
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter aDataFilter
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/modifyProtocolCarModelDealerRestMargin" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyProtocolCarModelDealerRestMargin(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "dealerRestMargin",required = false) BigDecimal aDealerRestMargin,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolCarModelModificationResultOTO result = protocolDiscountFacade.modifyProtocolCarModelDealerRestMargin(
				aProtocolCarModelId,
				aTransactionId,
				aDealerRestMargin,
				aChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Modify Protocol Car Model Dealer Rest Margin Amount
	 *
	 * @param aModelMap model map
	 * @param aProtocolCarModelId protocol id
	 * @param aTransactionId transaction id
	 * @param aDealerRestMarginAmount dealer Rest Margin Amount
	 * @param aChangeTimestamp change timestamp
	 * @param aDataFilter aDataFilter
	 * @param aBindingResult aBindingResult
	 */
	@RequestMapping(value = "/modifyProtocolCarModelDealerRestMarginAmount" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyProtocolCarModelDealerRestMarginAmount(
			ModelMap aModelMap,
			@RequestParam(value = "protocolCarModelId") BCcDataId aProtocolCarModelId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@RequestParam(value = "dealerRestMarginAmount",required = false) BigDecimal aDealerRestMarginAmount,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolCarModelModificationResultOTO result = protocolDiscountFacade.modifyProtocolCarModelDealerRestMarginAmount(
				aProtocolCarModelId,
				aTransactionId,
				aDealerRestMarginAmount,
				aChangeTimestamp,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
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
		BCiProfitabilityStudyCarModelDetailOTO data = protocolDiscountFacade.getProfitabilityStudyCarModelDetail(
				aProtocolCarModelId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}
}
