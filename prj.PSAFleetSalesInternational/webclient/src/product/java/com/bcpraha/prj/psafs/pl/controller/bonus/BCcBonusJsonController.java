package com.bcpraha.prj.psafs.pl.controller.bonus;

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
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentExportSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBonusPaymentGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.bonus.BCiBonusFacade;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdChangedBonusBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdNewBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdChangedBonusConfigurationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiAvailableBonusCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCcgdChangedBonusCustomerRecipientDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerRecipientDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdChangedBonusExclusionsDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCcgdChangedBonusPaymentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentExportSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcBonusJsonController}
 * </p>
 * <p>
 * Description: Bonus Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 28.07.2021 15:33
 */
@Controller
@RequestMapping(value = "/bonus")
public class BCcBonusJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiBonusFacade bonusFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	//-------------------------BROWSE--------------------------------------

	/**
	 * Read browse.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBonusBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiBonusBrowseViewOTO protocolBrowseViewOTO = this.bonusFacade.getBonusBrowseView(aCustomerId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBonusBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBonusBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnBonusGridViewType protocolGridViewType = BCnBonusGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolGridViewType);
		configuration = bonusFacade.modifyBonusGridConfiguration(protocolGridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Bonus list export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readBonusBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = bonusFacade.getBonusBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available mandant names.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId) {

		List<BCiMandantKeyValueOTO> mandantList = this.bonusFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
	}

	/**
	 * Read Available Bonus State List
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId bonus id
	 * @param aBonusOwnerAreaId bonus owner area id
	 * @param aBonusType bonus type
	 */
	@RequestMapping(value = "/readAvailableBonusStateList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableBonusStateList(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@RequestParam(value = "bonusOwnerAreaId", required = false) BCcDataId aBonusOwnerAreaId,
			@RequestParam(value = "bonusType") BCnBonusType aBonusType) {

		List<BCnBonusState> list = this.bonusFacade.getAvailableBonusStateList(aBonusId, aBonusOwnerAreaId, aBonusType);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available customer for new bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @param aSearchPattern Search pattern
	 */
	@RequestMapping(value = "/readCustomerForNewBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerForNewBonus(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId", required = false) final BCcDataId aBonusId,
			@RequestParam(value = "excludedCustomerIdList", required = false) List<BCcDataId> aExcludedCustomerIdList,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiCustomerKeyValueOTO> list = this.bonusFacade.findCustomers(aBonusId, aSearchPattern, aExcludedCustomerIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	// DETAIL ---------------------------------------------------------------------------------------------------------------------

	/**
	 * Get detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId data ID identifying
	 */
	@RequestMapping(value = "/readBonusDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusDetail(
			ModelMap aModelMap,
			@RequestParam("bonusId") BCcDataId aBonusId
	) {
		BCiBonusDetailOTO detail = this.bonusFacade.getBonusDetail(aBonusId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Get data for new detail.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId data ID identifying a required customer
	 */
	@RequestMapping(value = "/readBonusDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusDetailForNew(ModelMap aModelMap, @RequestParam("customerId") BCcDataId aCustomerId) {
		BCiBonusDetailOTO detail = this.bonusFacade.getBonusDetailForNew(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Get data for new detail.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId identifier of the bonus
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteBonus(
			ModelMap aModelMap,
			@RequestParam("bonusId") BCcDataId aBonusId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {
		BCiBonusModificationResultOTO result = this.bonusFacade.deleteBonus(aBonusId, aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	// BONUS DETAIL - BASE DATA --------------------------------------------------------------------------------------------

	/**
	 * Gets the base data
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 */
	@RequestMapping(value = "/readBonusBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") BCcDataId aBonusId) {

		BCiBonusBaseDataOTO data = bonusFacade.getBonusBaseData(aBonusId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets the base data
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the identifier of the customer
	 */
	@RequestMapping(value = "/readBonusBaseDataForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusBaseDataForNew(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId) {

		BCiBonusBaseDataOTO data = bonusFacade.getBonusBaseDataForNew(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read available Bonus Owners.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aBonusPerimeter bonus perimeter
	 * @param aBonusId Identifier of the bonus
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readAvailableBonusOwnerAreaList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableBonusOwnerAreaList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId,
			@RequestParam(value = "bonusPerimeter") BCnBonusPerimeter aBonusPerimeter,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiAreaAssigmentOTO> list = this.bonusFacade.getAvailableBonusOwnerAreaList(
				aMarketId,
				aMandantId,
				aBonusPerimeter,
				aBonusId,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Validate Bonus Attributes
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId Identifier of the market
	 * @param aMandantId Identifier of the mandant
	 * @param aBonusId Identifier of the bonus
	 * @param aBonusOwnerAreaId The identifier of the bonus owner area
	 * @param aBonusType the bonus type
	 * @param aBonusState the bonus state
	 */
	@RequestMapping(value = "/validateBonusAttributes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateBonusAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId,
			@RequestParam(value = "mandantId") BCcDataId aMandantId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@RequestParam(value = "bonusOwnerAreaId", required = false) BCcDataId aBonusOwnerAreaId,
			@RequestParam(value = "bonusType") BCnBonusType aBonusType,
			@RequestParam(value = "bonusState", required = false) BCnBonusState aBonusState) {

		BCiBonusValidationResultOTO data = bonusFacade.validateBonusAttributes(
				aMarketId,
				aMandantId,
				aBonusId,
				aBonusOwnerAreaId,
				aBonusType,
				aBonusState);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Creates new bonus
	 *
	 * @param aModelMap map with output data
	 * @param aNewBonusITO the input data for new bonus
	 * @param aBindingResult result of the validation bonus
	 */
	@RequestMapping(value = "/createBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createBonus(
			ModelMap aModelMap,
			@Valid BCcgdNewBonusITO aNewBonusITO,
			BindingResult aBindingResult) {

		BCiBonusCreationResultOTO data = bonusFacade.createBonus(aNewBonusITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modifies existing bonus (base data)
	 *
	 * @param aModelMap map with output data
	 * @param aChangedBonusBaseDataITO the input data for changed bonus
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateBonusBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateBonusBaseData(
			ModelMap aModelMap,
			@Valid BCcgdChangedBonusBaseDataITO aChangedBonusBaseDataITO,
			BindingResult aBindingResult) {
		BCiBonusModificationResultOTO result = bonusFacade.modifyBonusBaseData(aChangedBonusBaseDataITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);

	}

	/**
	 * Get data for customerRecipient.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId data ID identifying
	 */
	@RequestMapping(value = "/readBonusCustomerRecipientData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusCustomerRecipientData(ModelMap aModelMap, @RequestParam("bonusId") BCcDataId aBonusId) {
		BCiBonusCustomerRecipientDataOTO detail = this.bonusFacade.getBonusCustomerRecipientData(aBonusId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Update customerRecipient data.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedBonusCustomerRecipientData data to be modified
	 * @param aBindingResult
	 */
	@RequestMapping(value = "/updateBonusCustomerRecipientData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateBonusCustomerRecipientData(
			ModelMap aModelMap,
			@Valid BCcgdChangedBonusCustomerRecipientDataITO aChangedBonusCustomerRecipientData,
			BindingResult aBindingResult
	) {

		BCiBonusModificationResultOTO result = this.bonusFacade.modifyBonusCustomerRecipientData(aChangedBonusCustomerRecipientData);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Gets the protocol base data
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the protocol
	 * @param aProtocolId the identifier of the dealer
	 */
	@RequestMapping(value = "/getBonusProtocolItemForNewProtocol" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getBonusProtocolItemForNewProtocol(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId", required = true) BCcDataId aBonusId,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId) {

		BCiBonusProtocolItemOTO data = this.bonusFacade.getBonusProtocolItemForNewProtocol(aBonusId, aProtocolId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read available protocols for new bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the protocol
	 * @param aExcludedProtocolIdList excluded protocol id list
	 * @param aCustomerIdList customer ids
	 */
	@RequestMapping(value = "/readProtocolForNewBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolForNewBonus(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "excludedProtocolIdList", required = false) List<BCcDataId> aExcludedProtocolIdList,
			@RequestParam(value = "customerIdList") List<BCcDataId> aCustomerIdList) {

		List<BCiProtocolKeyValueOTO> list = this.bonusFacade.findProtocols(aBonusId, aCustomerIdList, aExcludedProtocolIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets the customer item for new Customer
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the protocol
	 */
	@RequestMapping(value = "/getBonusCustomerItemForNewCustomer" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getBonusCustomerItemForNewCustomer(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId", required = true) BCcDataId aBonusId,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId) {
		BCiBonusCustomerItemOTO data = this.bonusFacade.getBonusCustomerItemForNewCustomer(aBonusId, aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	// PAYMENT ---------------------------------------------------------------------------------------------------------------------

	/**
	 * Get detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId data ID identifying
	 */
	@RequestMapping(value = "/readBonusPaymentDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusPaymentDetail(
			ModelMap aModelMap,
			@RequestParam("bonusId") BCcDataId aBonusId
	) {
		BCiBonusPaymentDataOTO detail = this.bonusFacade.getBonusPaymentData(aBonusId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Update payment.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedBonusPayment data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePaymentData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updatePaymentDate(
			ModelMap aModelMap,
			@Valid BCcgdChangedBonusPaymentDataITO aChangedBonusPayment,
			BindingResult aBindingResult) {
		BCiBonusModificationResultOTO result = this.bonusFacade.modifyBonusPaymentData(aChangedBonusPayment);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Get data for exclusions.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId data ID identifying
	 */
	@RequestMapping(value = "/readBonusExclusionsData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusExclusionsData(ModelMap aModelMap, @RequestParam("bonusId") BCcDataId aBonusId) {
		BCiBonusExclusionsDataOTO detail = this.bonusFacade.getBonusExclusionsData(aBonusId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Update exclusions data.
	 *
	 * @param aModelMap
	 * @param aChangedBonusExclusionsData data to be modified
	 * @param aBindingResult
	 */
	@RequestMapping(value = "/updateBonusExclusionsData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateBonusExclusionsData(
			ModelMap aModelMap,
			@Valid BCcgdChangedBonusExclusionsDataITO aChangedBonusExclusionsData,
			BindingResult aBindingResult
	) {
		BCiBonusModificationResultOTO result = this.bonusFacade.modifyBonusExclusionsData(aChangedBonusExclusionsData);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read available customer subsidiaries.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aExcludedIdList excluded customer id list
	 * @param aSearchPattern Search pattern
	 */
	@RequestMapping(value = "/readCustomerSubsidiaries" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSubsidiaries(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "excludedIdList", required = false) List<BCcDataId> aExcludedIdList,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiCustomerKeyValueOTO> list = this.bonusFacade.findCustomerSubsidiaries(aBonusId, aSearchPattern, aExcludedIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available customer for new bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aExcludedIdList excluded customer id list
	 * @param aSearchPattern Search pattern
	 */
	@RequestMapping(value = "/readLeasers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readLeasers(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "excludedIdList", required = false) List<BCcDataId> aExcludedIdList,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiCustomerKeyValueOTO> list = this.bonusFacade.findLeasers(aBonusId, aSearchPattern, aExcludedIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Customer For Exclusion.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aExcludedIdList excluded customer id list
	 * @param aSearchPattern Search pattern
	 */
	@RequestMapping(value = "/readCustomerForExclusion" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerForExclusion(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "excludedIdList", required = false) List<BCcDataId> aExcludedIdList,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiCustomerKeyValueOTO> list = this.bonusFacade.findCustomerForExclusion(aBonusId, aSearchPattern, aExcludedIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available customer for new bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aExcludedIdList list of excluded car model ids
	 * @param aSearchPattern Search pattern
	 */
	@RequestMapping(value = "/readCarModels" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModels(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "excludedIdList", required = false) List<BCcDataId> aExcludedIdList,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = this.bonusFacade.findCarModels(aBonusId, aSearchPattern, aExcludedIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available customer for new bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aCustomerId the identifier of the customer
	 * @param aDescription description
	 */
	@RequestMapping(value = "/readCustomerSubsidiaryExclusionItemForNewExclusion" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerSubsidiaryExclusionItemForNewExclusion(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "customerId") final BCcDataId aCustomerId,
			@RequestParam(value = "description", required = false) String aDescription) {

		BCiCustomerSubsidiaryExclusionItemOTO newExclusion = this.bonusFacade.getCustomerSubsidiaryExclusionItemForNewExclusion(
				aBonusId,
				aCustomerId,
				aDescription);
		getJsonSerializer().fillConvertedObject(aModelMap, newExclusion);
	}

	/**
	 * Read available customer for new bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aCustomerId the identifier of the customer
	 * @param aDescription description
	 */
	@RequestMapping(value = "/readCustomerExclusionItemForNewExclusion" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerExclusionItemForNewExclusion(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "customerId") final BCcDataId aCustomerId,
			@RequestParam(value = "description", required = false) String aDescription) {

		BCiCustomerExclusionItemOTO newExclusion = this.bonusFacade.getCustomerExclusionItemForNewExclusion(
				aBonusId,
				aCustomerId,
				aDescription);
		getJsonSerializer().fillConvertedObject(aModelMap, newExclusion);
	}

	/**
	 * Read available customer for new bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aLeaserId the identifier of the leaser
	 * @param aDescription description
	 */
	@RequestMapping(value = "/readLeaserExclusionItemForNewExclusion" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readLeaserExclusionItemForNewExclusion(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "leaserId") final BCcDataId aLeaserId,
			@RequestParam(value = "description", required = false) String aDescription) {

		BCiLeaserExclusionItemOTO newExclusion = this.bonusFacade.getLeaserExclusionItemForNewExclusion(aBonusId, aLeaserId, aDescription);
		getJsonSerializer().fillConvertedObject(aModelMap, newExclusion);
	}

	/**
	 * Read available customer for new bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aCarModelId the identifier of the car
	 * @param aDescription description
	 */
	@RequestMapping(value = "/readCarModelExclusionItemForNewExclusion" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelExclusionItemForNewExclusion(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") final BCcDataId aBonusId,
			@RequestParam(value = "carModelId") final BCcDataId aCarModelId,
			@RequestParam(value = "description", required = false) String aDescription) {

		BCiCarModelExclusionItemOTO newExclusion = this.bonusFacade.getCarModelExclusionItemForNewExclusion(
				aBonusId,
				aCarModelId,
				aDescription);
		getJsonSerializer().fillConvertedObject(aModelMap, newExclusion);
	}
// CONFIGURATION ---------------------------------------------------------------------------------------------------------------------

	/**
	 * Get detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId data ID identifying
	 */
	@RequestMapping(value = "/readBonusConfigurationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusConfigurationDetail(
			ModelMap aModelMap,
			@RequestParam("bonusId") BCcDataId aBonusId
	) {
		BCiBonusConfigurationDataOTO detail = this.bonusFacade.getBonusConfigurationData(aBonusId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Validate Bonus Configuration Attributes
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId data ID identifying
	 * @param aBonusCalculationType calculation type
	 */
	@RequestMapping(value = "/validateBonusConfigurationAttributes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateBonusConfigurationAttributes(
			ModelMap aModelMap,
			@RequestParam("bonusId") BCcDataId aBonusId,
			@RequestParam("bonusCalculationType") BCnBonusCalculationType aBonusCalculationType
	) {
		BCiBonusConfigurationValidationResultOTO result = this.bonusFacade.validateBonusConfigurationAttributes(
				aBonusId,
				aBonusCalculationType);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

//	/**
//	 * Get detail by a given ID.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aBonusId data ID identifying
//	 */
//	@RequestMapping(value = "/readBonusConfigurationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readBonusConfigurationDetail(
//			ModelMap aModelMap,
//			@RequestParam("bonusId") BCcDataId aBonusId
//	) {
//		BCiBonusConfigurationDataOTO detail = this.bonusFacade.get getBonusConfigurationData(aBonusId);
//		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
//	}

	/**
	 * Get Available Calculation Type List
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the protocol
	 */
	@RequestMapping(value = "/getAvailableCalculationTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCalculationTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId", required = true) BCcDataId aBonusId) {

		List<BCnBonusCalculationType> list = this.bonusFacade.getAvailableCalculationTypeList(aBonusId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Get Available Bonus Car Model List
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the protocol
	 * @param aSearchPattern the search pattern
	 * @param aExcludedCarModelIdList excluded car model id list
	 */
	@RequestMapping(value = "/getAvailableBonusCarModelList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableBonusCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId", required = true) BCcDataId aBonusId,
			@RequestParam(value = "query", required = false) String aSearchPattern,
			@RequestParam(value = "excludedCarModelIdList", required = false) List<BCcDataId> aExcludedCarModelIdList) {

		List<BCiAvailableBonusCarModelOTO> list = this.bonusFacade.getAvailableBonusCarModelList(
				aBonusId,
				aSearchPattern,
				aExcludedCarModelIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Get Bonus Car Model Item For New Car Model
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aCarModelId the new car model id
	 * @param aBonusLevelList bonus level list
	 * @param aCarModelIdList other car model ids
	 */
	@RequestMapping(value = "/getBonusCarModelItemForNewCarModel" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getBonusCarModelItemForNewCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") BCcDataId aBonusId,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "bonusLevelList") List<BCiBonusLevelITO> aBonusLevelList,
			@RequestParam(value = "carModelIdList") List<BCcDataId> aCarModelIdList) {

		BCiBonusCarModelAdditionResultOTO carModel = this.bonusFacade.getBonusCarModelItemForNewCarModel(
				aBonusId,
				aCarModelId,
				aBonusLevelList,
				aCarModelIdList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModel);
	}

	/**
	 * Get Bonus Level For New.
	 *
	 * @param aModelMap map with output data
	 * @param aBonusId the identifier of the bonus
	 * @param aMaxBonusLevel max bonus level
	 */
	@RequestMapping(value = "/getBonusLevelForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getBonusLevelForNew(
			ModelMap aModelMap,
			@RequestParam(value = "bonusId") BCcDataId aBonusId,
			@RequestParam(value = "maxBonusLevel") Integer aMaxBonusLevel) {

		BCiBonusLevelOTO newBonus = this.bonusFacade.getBonusLevelForNew(aBonusId, aMaxBonusLevel);
		getJsonSerializer().fillConvertedBasicData(aModelMap, newBonus);
	}

	/**
	 * Update payment.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedBonusConfigurationDataITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateConfigurationData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateConfigurationData(
			ModelMap aModelMap,
			@Valid BCcgdChangedBonusConfigurationDataITO aChangedBonusConfigurationDataITO,
			BindingResult aBindingResult) {
		BCiBonusModificationResultOTO result = this.bonusFacade.modifyBonusConfigurationData(aChangedBonusConfigurationDataITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

// BONUS PAYMENT BROWSE ---------------------------------------------------------------------------------------------------------------------

	/**
	 * Read Bonus Payment Browse.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId protocol id
	 * @param aCustomerId identifier of the customer
	 * @param aBonusId bonus id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBonusPaymentBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusPaymentBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiBonusPaymentBrowseViewOTO BrowseViewOTO = this.bonusFacade.getBonusPaymentBrowseView(
				aCustomerId,
				aProtocolId,
				aBonusId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, BrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBonusPaymentBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBonusPaymentBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnBonusPaymentGridViewType gridViewType = BCnBonusPaymentGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = bonusFacade.modifyBonusPaymentGridConfiguration(null, null, null, gridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Bonus payment list export.
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId protocol id
	 * @param aCustomerId identifier of the customer
	 * @param aBonusId bonus id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readBonusPaymentBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusPaymentBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = bonusFacade.getBonusPaymentBrowseExportAsyncProcess(aCustomerId, aProtocolId, aBonusId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Mark Bonus Payment As Paid
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/getMarkBonusPaymentAsPaid" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getMarkBonusPaymentAsPaid(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = bonusFacade.getMarkBonusPaymentAsPaidAsyncProcess(aCustomerId, aProtocolId, aBonusId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Mark Bonus Payment As Unpaid
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/getMarkBonusPaymentAsUnpaid" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getMarkBonusPaymentAsUnpaid(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = bonusFacade.getMarkBonusPaymentAsUnpaidAsyncProcess(aCustomerId, aProtocolId, aBonusId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Prepare Bonus Payment Export Selection
	 *
	 * @param aModelMap map with output data
	 * @param aProtocolId protocol id
	 * @param aCustomerId identifier of the customer
	 * @param aBonusId bonus id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/prepareBonusPaymentExportSelectionAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void prepareBonusPaymentExportSelectionAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = bonusFacade.getPrepareBonusPaymentExportSelectionAsyncProcess(aCustomerId, aProtocolId, aBonusId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read Bonus Payment Export Selection Browse View
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aTransactionId transaction Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBonusPaymentExportSelectionBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusPaymentExportSelectionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiBonusPaymentExportSelectionBrowseViewOTO BrowseViewOTO = this.bonusFacade.getBonusPaymentExportSelectionBrowseView(
				aCustomerId,
				aProtocolId,
				aBonusId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, BrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBonusPaymentExportSelectionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBonusPaymentExportSelectionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnBonusPaymentExportSelectionGridViewType gridViewType = BCnBonusPaymentExportSelectionGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = bonusFacade.modifyBonusPaymentExportSelectionGridConfiguration(
				aCustomerId,
				aProtocolId,
				aBonusId,
				gridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Bonus payment Export Selection list export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aTransactionId transaction Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readBonusPaymentExportSelectionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBonusPaymentExportSelectionBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = bonusFacade.getBonusPaymentExportSelectionBrowseExportAsyncProcess(
				aCustomerId,
				aProtocolId,
				aBonusId,
				aTransactionId,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Bonus Payment Export Async Process
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aProtocolId protocol id
	 * @param aBonusId bonus id
	 * @param aTransactionId transaction Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/getBonusPaymentExportAsyncProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getBonusPaymentExportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "bonusId", required = false) BCcDataId aBonusId,
			@RequestParam(value = "transactionId") BCcDataId aTransactionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = bonusFacade.getBonusPaymentExportAsyncProcess(aCustomerId, aProtocolId, aBonusId, aTransactionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

}