package com.bcpraha.prj.psafs.pl.controller.protocol;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBusinessRuleType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolStateModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdChangedProtocolBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdNewProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCcgdChangedProtocolDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCcgdChangedProtocolLeaserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcProtocolJsonController}
 * </p>
 * <p>
 * Description: Json controller for protocol
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vivek.gn
 * @date 24-08-2020 10:00 PM
 */

@Controller
@RequestMapping(value = "/protocol")
public class BCcProtocolJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiProtocolFacade protocolFacade;

	// PROTOCOL BROWSE ---------------------------------------------------------------

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read Protocol browse.
	 *
	 * @param aModelMap      map with output data
	 * @param aCustomerId    identifier of the customer
	 * @param aDataFilter    filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiProtocolBrowseViewOTO protocolBrowseViewOTO = this.protocolFacade.getProtocolBrowseView(aCustomerId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolBrowseViewOTO);
	}

	/**
	 * Read customer count.
	 *
	 * @param aModelMap      map with output data
	 * @param aDataFilter    filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBrowseTotalCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBrowseTotalCount(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		Long protocolBrowseTotalCount = this.protocolFacade.getProtocolBrowseTotalCount(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "totalCount", protocolBrowseTotalCount);

	}

	/**
	 * Information for setting protocol browse grid.
	 *
	 * @param aModelMap             map with output data
	 * @param aCustomerId           identifier of the customer
	 * @param aCustomerCareUserRole the customer care user role
	 * @param aProtocolState        the protocol state
	 * @param aResponsibleUserGroup the responsible user group
	 * @param aOwnerUserId          the owner user name
	 * @param aDataFilter           filter with given fields
	 * @param aBindingResult        result of the validation process
	 */
	@RequestMapping(value = "/readProtocolBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "customerCareUserRole", required = false) BCnCustomerCareUserRole aCustomerCareUserRole,
			@RequestParam(value = "protocolState", required = false) BCnProtocolState aProtocolState,
			@RequestParam(value = "responsibleUserGroup", required = false) BCnProtocolResponsibleUserGroup aResponsibleUserGroup,
			@RequestParam(value = "ownerUserId", required = false) BCcDataId aOwnerUserId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnProtocolGridViewType protocolGridViewType = BCnProtocolGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(protocolGridViewType);
		configuration = protocolFacade.modifyProtocolGridConfiguration(
				aCustomerId,
				protocolGridViewType,
				configuration,
				aCustomerCareUserRole,
				aProtocolState,
				aResponsibleUserGroup,
				aOwnerUserId);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Protocol Code data export.
	 *
	 * @param aModelMap      map with output data
	 * @param aCustomerId    identifier of the customer
	 * @param aDataFilter    filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readProtocolBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolFacade.getProtocolBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available mandant names.
	 *
	 * @param aModelMap      map with output data
	 * @param aSearchPattern Search pattern
	 */
	@RequestMapping(value = "/readAvailableFilterProtocolTypeNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterProtocolTypeNameList(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<String, String>> mandantList = this.protocolFacade.getAvailableFilterProtocolTypeNameList(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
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
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.protocolFacade.getAvailableFilterPaymentTermLeadTimeTypeNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available Filter Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.protocolFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read Available Filter Mandant List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableFilterMarketNameList = this.protocolFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read Available Filter owner area type List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterOwnerAreaTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterOwnerAreaTypeList(ModelMap aModelMap) {
		List<BCnOwnerAreaType> availableFilterOwnerAreaTypeList = this.protocolFacade.getAvailableFilterOwnerAreaTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterOwnerAreaTypeList);
	}

	/**
	 * Get Protocol Car Model Overlapping Report Async Process
	 *
	 * @param aModelMap      map with output data
	 * @param aCustomerId    customer Id
	 * @param aDataFilter    Data Filter
	 * @param aBindingResult Binding Result
	 */
	@RequestMapping(value = "/getProtocolCarModelOverlappingReportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getProtocolCarModelOverlappingReportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = protocolFacade.getProtocolCarModelOverlappingReportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// PROTOCOL DETAIL ---------------------------------------------------------------------------------------------------------------------

	/**
	 * Get protocol detail by a given ID.
	 *
	 * @param aModelMap          map with output data
	 * @param aProtocolId        data ID identifying a required protocol
	 * @param aProtocolRequestId ID of a required protocol that should be available for the user (protocol detail doesn't show closed protocol requests by default)
	 */
	@RequestMapping(value = "/readProtocolDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolDetail(
			ModelMap aModelMap,
			@RequestParam("protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "protocolRequestId", required = false) BCcDataId aProtocolRequestId
	) {

		BCiProtocolDetailOTO protocolDetail = this.protocolFacade.getProtocolDetail(aProtocolId, aProtocolRequestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolDetail);
	}

	/**
	 * Get data for new protocol detail for a given customer.
	 *
	 * @param aModelMap   map with output data
	 * @param aCustomerId data ID identifying a required customer
	 */
	@RequestMapping(value = "/readProtocolDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolDetailForNew(ModelMap aModelMap, @RequestParam("customerId") BCcDataId aCustomerId) {
		BCiProtocolDetailOTO protocolDetail = this.protocolFacade.getProtocolDetailForNew(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolDetail);
	}

	/**
	 * Deletes the protocol
	 *
	 * @param aModelMap        map with output data
	 * @param aProtocolId      the identifier of the protocol
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteProtocol" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteProtocol(
			ModelMap aModelMap,
			@RequestParam("protocolId") BCcDataId aProtocolId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		this.protocolFacade.deleteProtocol(aProtocolId, aChangeTimestamp);
	}

	// PROTOCOL DETAIL - BASE DATA --------------------------------------------------------------------------------------------

	/**
	 * Gets the protocol base data
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId the identifier of the protocol
	 */
	@RequestMapping(value = "/readProtocolBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId) {

		BCiProtocolBaseDataOTO data = protocolFacade.getProtocolBaseData(aProtocolId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets the protocol base data
	 *
	 * @param aModelMap   map with output data
	 * @param aCustomerId the identifier of the customer
	 */
	@RequestMapping(value = "/readProtocolBaseDataForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBaseDataForNew(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId) {

		BCiProtocolBaseDataOTO data = protocolFacade.getProtocolBaseDataForNew(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Modifies existing protocol (base data)
	 *
	 * @param aModelMap                   map with output data
	 * @param aChangedProtocolBaseDataITO the input data for changed protocol
	 * @param aBindingResult              result of the validation process
	 */
	@RequestMapping(value = "/updateProtocolBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateProtocolBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "skippedProtocolBusinessRuleValidationList", required = false) List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList,
			@Valid BCcgdChangedProtocolBaseDataITO aChangedProtocolBaseDataITO,
			BindingResult aBindingResult) {

		BCiProtocolModificationResultOTO result = protocolFacade.modifyProtocolBaseData(
				aChangedProtocolBaseDataITO,
				aSkippedProtocolBusinessRuleValidationList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Creates new protocol
	 *
	 * @param aModelMap       map with output data
	 * @param aNewProtocolITO the input data for new protocol
	 * @param aBindingResult  result of the validation process
	 */
	@RequestMapping(value = "/createProtocol" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createProtocol(
			ModelMap aModelMap,
			@Valid BCcgdNewProtocolITO aNewProtocolITO,
			BindingResult aBindingResult) {

		BCiProtocolCreationResultOTO data = protocolFacade.createProtocol(aNewProtocolITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read Available Mandant List.
	 *
	 * @param aModelMap   map with output data
	 * @param aCustomerId the identifier of the customer
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId) {
		List<BCiMandantKeyValueOTO> list = this.protocolFacade.getAvailableMandantList(aCustomerId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Mandant List.
	 *
	 * @param aModelMap      map with output data
	 * @param aCustomerId    the identifier of the customer
	 * @param aMandantId     Identifier of the mandant
	 * @param aProtocolId    The identifier of the protocol or <code>null</code> if the	protocol is being created
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readAvailableProtocolOwnerAreaList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolOwnerAreaList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "query", required = false) String aSearchPattern
	) {
		List<BCiAreaAssigmentOTO> list = this.protocolFacade.getAvailableProtocolOwnerAreaList(
				aCustomerId,
				aMandantId,
				aProtocolId,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Protocol Type List.
	 *
	 * @param aModelMap           map with output data
	 * @param aCustomerId         the identifier of the customer
	 * @param aMandantId          Identifier of the mandant
	 * @param aProtocolId         The identifier of the protocol or <code>null</code> if the	protocol still doesn't exist
	 * @param aProtocolValidSince protocol valid since
	 */
	@RequestMapping(value = "/readAvailableProtocolTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "validSince", required = true) Date aProtocolValidSince) {

		List<BCiProtocolTypeKeyValueOTO> list = this.protocolFacade.getAvailableProtocolTypeList(
				aCustomerId,
				aMandantId,
				aProtocolId,
				aProtocolValidSince);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available Protocol's promo code List.
	 *
	 * @param aModelMap       map with output data
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aValidSince     protocol valid since
	 * @param aIsDefault      the "default" flag
	 */
	@RequestMapping(value = "/readAvailablePromoCodeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailablePromoCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "aProtocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolTypeId", required = true) BCcDataId aProtocolTypeId,
			@RequestParam(value = "validSince", required = true) Date aValidSince,
			@RequestParam(value = "defaultPromoCodeIdList", required = false) List<BCcDataId> aDefaultPromoCodeIdList,
			@RequestParam(value = "isDefault", required = false) boolean aIsDefault) {

		List<BCiProtocolPromoCodeOTO> list = this.protocolFacade.getAvailablePromoCodeList(
				aProtocolId,
				aProtocolTypeId,
				aValidSince,
				aDefaultPromoCodeIdList, aIsDefault);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Protocol State List.
	 *
	 * @param aModelMap      map with output data
	 * @param aCustomerId    The identifier of the customer
	 * @param aMandantId     The identifier of the mandant
	 * @param aProtocolId    The identifier of the protocol or <code>null</code> if the	protocol still doesn't exist
	 * @param aValidSince    Valid since date
	 * @param aValidUntil    Valid until date
	 * @param aPromoCodeList The list of promo code identifiers
	 */
	@RequestMapping(value = "/readAvailableProtocolStateList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolStateList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "validSince", required = true) Date aValidSince,
			@RequestParam(value = "validUntil", required = true) Date aValidUntil,
			@RequestParam(value = "promoCodeList", required = true) List<BCcDataId> aPromoCodeList) {
		List<BCiProtocolStateOTO> list = this.protocolFacade.getAvailableProtocolStateList(
				aCustomerId,
				aMandantId,
				aProtocolId,
				aValidSince,
				aValidUntil,
				aPromoCodeList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * @param aModelMap   map with output data
	 * @param aCustomerId The identifier of the customer
	 * @param aMandantId  The identifier of the mandant
	 * @param aProtocolId The identifier of the protocol or <code>null</code> if the	protocol still doesn't exist
	 */
	@RequestMapping(value = "/readAvailableProtocolFinancingTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolFinancingTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId) {
		List<BCnProtocolFinancingType> list = protocolFacade.getAvailableProtocolFinancingTypeList(
				aCustomerId,
				aMandantId,
				aProtocolId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * @param aModelMap           map with output data
	 * @param aCustomerId         The identifier of the customer
	 * @param aProtocolTypeId     aProtocolTypeId
	 * @param aProtocolValidSince aProtocolValidSince
	 */
	@RequestMapping(value = "/readAvailableCashCcbCodeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCashCcbCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "aProtocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolTypeId") BCcDataId aProtocolTypeId,
			@RequestParam(value = "protocolValidSince") Date aProtocolValidSince) {
		List<BCiKeyValueOTO<String, String>> list = protocolFacade.getAvailableCashCcbCodeList(
				aCustomerId,
				aProtocolId,
				aProtocolTypeId, aProtocolValidSince);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * @param aModelMap           map with output data
	 * @param aCustomerId         The identifier of the customer
	 * @param aProtocolTypeId     aProtocolTypeId
	 * @param aProtocolValidSince aProtocolValidSince
	 */
	@RequestMapping(value = "/readAvailableLeaserCcbCodeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableLeaserCcbCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "aProtocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolTypeId") BCcDataId aProtocolTypeId,
			@RequestParam(value = "protocolValidSince") Date aProtocolValidSince) {
		List<BCiKeyValueOTO<String, String>> list = protocolFacade.getAvailableLeaserCcbCodeList(
				aCustomerId,
				aProtocolId,
				aProtocolTypeId, aProtocolValidSince);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * @param aModelMap           map with output data
	 * @param aProtocolTypeId     aProtocolTypeId
	 * @param aProtocolValidSince aProtocolValidSince
	 */
	@RequestMapping(value = "/readAvailableTcoCodeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableTcoCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "aProtocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolTypeId", required = true) BCcDataId aProtocolTypeId,
			@RequestParam(value = "protocolValidSince", required = true) Date aProtocolValidSince) {
		List<BCiKeyValueOTO<String, String>> list = protocolFacade.getAvailableTcoCodeList(
				aProtocolId,
				aProtocolTypeId,
				aProtocolValidSince);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Protocol State List.
	 *
	 * @param aModelMap       map with output data
	 * @param aCustomerId     The identifier of the customer
	 * @param aMandantId      The identifier of the mandant
	 * @param aProtocolId     The identifier of the protocol or <code>null</code> if the	protocol still doesn't exist
	 * @param aValidSince     Valid since date
	 * @param aValidUntil     Valid until date
	 * @param aProtocolTypeId Identifier of the protocol type
	 * @param aPromoCodeList  the list of promo code identifiers
	 * @param aProtocolState  The current protocol state
	 * @param aIsConfidential is confidential
	 */
	@RequestMapping(value = "/readValidateProtocolAttributes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readValidateProtocolAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId,
			@RequestParam(value = "protocolBaseConditionId", required = false) BCcDataId aProtocolBaseConditionId,
			@RequestParam(value = "validSince", required = true) Date aValidSince,
			@RequestParam(value = "validUntil", required = true) Date aValidUntil,
			@RequestParam(value = "protocolTypeId", required = true) BCcDataId aProtocolTypeId,
			@RequestParam(value = "promoCodeList", required = true) List<BCcDataId> aPromoCodeList,
			@RequestParam(value = "protocolState", required = false) BCnProtocolState aProtocolState,
			@RequestParam(value = "protocolOwnerAreaId", required = false) BCcDataId aProtocolOwnerAreaId,
			@RequestParam(value = "protocolFinancingType", required = false) BCnProtocolFinancingType aProtocolFinancingType,
			@RequestParam(value = "isConfidential", required = false) boolean aIsConfidential,
			@RequestParam(value = "tcoCode", required = false) String aTcoCode,
			@RequestParam(value = "cashCcbCode", required = false) String aCashCcbCode,
			@RequestParam(value = "leaserCcbCode", required = false) String aLeaserCcbCode,
			@RequestParam(value = "changeTimestamp", required = false) Long aChangeTimestamp) {

		BCiProtocolValidationResultOTO data = this.protocolFacade.validateProtocolAttributes(
				aCustomerId,
				aMandantId,
				aProtocolId,
				aProtocolBaseConditionId,
				aValidSince,
				aValidUntil,
				aProtocolTypeId,
				aPromoCodeList,
				aProtocolState,
				aProtocolOwnerAreaId,
				aProtocolFinancingType,
				aIsConfidential,
				aTcoCode,
				aCashCcbCode,
				aLeaserCcbCode,
				aChangeTimestamp);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	//PROTOCOL DEALER ACCESS DATA -----------------------------------------------------------------------------------------------------

	/**
	 * Read protocol's dealer access data.
	 *
	 * @param aModelMap   model map to fill in
	 * @param aProtocolId identifier of the customer
	 */
	@RequestMapping(value = "/readProtocolDealerAccessData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolDealerAccessData(ModelMap aModelMap, @RequestParam(value = "protocolId") BCcDataId aProtocolId) {

		BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = this.protocolFacade.getProtocolDealerAccessData(aProtocolId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolDealerAccessDataOTO);
	}

	/**
	 * Update protocol's dealer access data.
	 *
	 * @param aModelMap                        model map to fill in
	 * @param aChangedProtocolDealerAccessData data to be modified
	 * @param aBindingResult                   result of the validation process
	 * @param aForceUpdate                     force update
	 */
	@RequestMapping(value = "/updateProtocolDealerAccessData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateProtocolDealerAccessData(
			ModelMap aModelMap,
			@Valid BCcgdChangedProtocolDealerAccessDataITO aChangedProtocolDealerAccessData,
			BindingResult aBindingResult,
			@RequestParam(value = "forceUpdate", required = false) boolean aForceUpdate) {

		BCiModificationResultOTO data = this.protocolFacade.modifyProtocolDealerAccessData(aChangedProtocolDealerAccessData, aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read protocol's dealers by a given search pattern.
	 *
	 * @param aModelMap             map with output data
	 * @param aProtocolId           identifier of the protocol dealer
	 * @param aExcludedDealerIdList list of excluded dealer IDs
	 * @param aSearchPattern        search pattern for matching dealers
	 */
	@RequestMapping(value = "/readProtocolDealers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolDealers(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) final BCcDataId aProtocolId,
			@RequestParam(value = "excludedDealerIdList", required = false) final List<BCcDataId> aExcludedDealerIdList,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> dealers = this.protocolFacade.findDealers(
				aProtocolId,
				aSearchPattern,
				aExcludedDealerIdList);
		getJsonSerializer().fillConvertedList(aModelMap, dealers);
	}

	/**
	 * Gets the protocol base data
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aDealerId   the identifier of the dealer
	 */
	@RequestMapping(value = "/readProtocolDealerAccessItemForNewDealerAccess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolDealerAccessItemForNewDealerAccess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "dealerId", required = true) BCcDataId aDealerId) {

		BCiProtocolDealerAccessItemOTO data = protocolFacade.getProtocolDealerAccessItemForNewDealerAccess(aProtocolId, aDealerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read protocol's dealer item for deactivated dealer
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aDealerId   the identifier of the dealer
	 */
	@RequestMapping(value = "/readProtocolDealerAccessItemForDeactivatedDealerAccess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolDealerAccessItemForDeactivatedDealerAccess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "dealerId", required = true) BCcDataId aDealerId) {

		BCiProtocolDealerAccessItemOTO data = protocolFacade.getProtocolDealerAccessItemForDeactivatedDealerAccess(aProtocolId, aDealerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read protocol's dealer item for modified dealer
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aDealerId   the identifier of the dealer
	 * @param aValidSince date valid since
	 * @param aValidUntil date valid until
	 */
	@RequestMapping(value = "/readProtocolDealerAccessItemForModifiedDealerAccess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolDealerAccessItemForModifiedDealerAccess(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "dealerId") BCcDataId aDealerId,
			@RequestParam(value = "validSince", required = false) Date aValidSince,
			@RequestParam(value = "validUntil", required = false) Date aValidUntil) {

		BCiProtocolDealerAccessItemOTO data = this.protocolFacade.getProtocolDealerAccessItemForModifiedDealerAccess(
				aProtocolId,
				aDealerId,
				aValidSince,
				aValidUntil);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	//PROTOCOL LEASER  ---------------------------------------------------------

	/**
	 * Read protocol's leaser data.
	 *
	 * @param aModelMap   model map to fill in
	 * @param aProtocolId identifier of the customer
	 */
	@RequestMapping(value = "/readProtocolLeaserData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolLeaserData(ModelMap aModelMap, @RequestParam(value = "protocolId") BCcDataId aProtocolId) {

		BCiProtocolLeaserDataOTO protocolLeaserDataOTO = this.protocolFacade.getProtocolLeaserData(aProtocolId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolLeaserDataOTO);
	}

	/**
	 * Gets the protocol base data
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aLeaserId   the identifier of the leaser
	 */
	@RequestMapping(value = "/readProtocolLeaserForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolLeaserForNew(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "leaserId", required = true) BCcDataId aLeaserId) {

		BCiProtocolLeaserItemOTO data = protocolFacade.getProtocolLeaserItemForNewLeaser(aProtocolId, aLeaserId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read protocol's leaser item for deactivated leaser
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aLeaserId   the identifier of the leaser
	 */
	@RequestMapping(value = "/readProtocolLeaserItemForDeactivatedLeaser" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readProtocolLeaserItemForDeactivatedLeaser(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId,
			@RequestParam(value = "leaserId", required = true) BCcDataId aLeaserId) {

		BCiProtocolLeaserItemOTO data = protocolFacade.getProtocolLeaserItemForDeactivatedLeaser(aProtocolId, aLeaserId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Update protocol's Leaser data.
	 *
	 * @param aModelMap                     model map to fill in
	 * @param aChangedProtocolLeaserDataITO data to be modified
	 * @param aBindingResult                result of the validation process
	 * @param aForceUpdate                  force update
	 */
	@RequestMapping(value = "/updateProtocolLeaserData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateProtocolLeaserData(
			ModelMap aModelMap,
			@Valid BCcgdChangedProtocolLeaserDataITO aChangedProtocolLeaserDataITO,
			BindingResult aBindingResult,
			@RequestParam(value = "forceUpdate", required = false) boolean aForceUpdate) {

		BCiModificationResultOTO data = this.protocolFacade.modifyProtocolLeaserData(aChangedProtocolLeaserDataITO, aForceUpdate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read protocol's leaser item for modified leaser
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId the identifier of the protocol
	 * @param aLeaserId   the identifier of the leaser
	 * @param aValidSince date valid since
	 * @param aValidUntil date valid until
	 */
	@RequestMapping(value = "/readProtocolLeaserItemForModifiedLeaser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolLeaserItemForModifiedLeaser(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId,
			@RequestParam(value = "leaserId") BCcDataId aLeaserId,
			@RequestParam(value = "validSince", required = false) Date aValidSince,
			@RequestParam(value = "validUntil", required = false) Date aValidUntil) {

		BCiProtocolLeaserItemOTO leaser = this.protocolFacade.getProtocolLeaserItemForModifiedLeaser(
				aProtocolId,
				aLeaserId,
				aValidSince,
				aValidUntil);
		getJsonSerializer().fillConvertedBasicData(aModelMap, leaser);
	}

	/**
	 * Read protocol's leaser by a given search pattern.
	 *
	 * @param aModelMap               map with output data
	 * @param aProtocolId             identifier of the protocol leaser
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @param aSearchPattern          search pattern for matching dealers
	 */
	@RequestMapping(value = "/readProtocolLeasers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolLeasers(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) final BCcDataId aProtocolId,
			@RequestParam(value = "excludedCustomerIdList", required = false) List<BCcDataId> aExcludedCustomerIdList,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiCustomerKeyValueOTO> leasers = this.protocolFacade.findLeasers(
				aProtocolId,
				aSearchPattern,
				aExcludedCustomerIdList);
		getJsonSerializer().fillConvertedList(aModelMap, leasers);
	}

	//PROTOCOL OVERVIEW PORTLET  ---------------------------------------------------------

	/**
	 * Read Protocol Overview
	 *
	 * @param aModelMap             map with output data
	 * @param aCustomerCareUserRole customer care user role
	 * @param aOwnerUserId          owner user id
	 * @param aUseDefault           boolean value, should be true only on initialization
	 */
	@RequestMapping(value = "/readProtocolOverview" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolOverview(
			ModelMap aModelMap,
			@RequestParam(value = "customerCareUserRole", required = false) BCnCustomerCareUserRole aCustomerCareUserRole,
			@RequestParam(value = "ownerUserId", required = false) BCcDataId aOwnerUserId,
			@RequestParam(value = "useDefault", required = false) boolean aUseDefault) {

		BCiProtocolOverviewOTO protocolOverview = this.protocolFacade.getProtocolOverview(aCustomerCareUserRole, aOwnerUserId, aUseDefault);
		getJsonSerializer().fillConvertedBasicData(aModelMap, protocolOverview);
	}

	/**
	 * Read Protocol overview users
	 *
	 * @param aModelMap             map with output data
	 * @param aCustomerCareUserRole customer care user role
	 * @param aSearchPattern        search pattern for matching users
	 */
	@RequestMapping(value = "/readProtocolOverviewUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolOverviewUsers(
			ModelMap aModelMap,
			@RequestParam(value = "customerCareUserRole") BCnCustomerCareUserRole aCustomerCareUserRole,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> users = this.protocolFacade.findProtocolOverviewUsers(aCustomerCareUserRole, aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, users);
	}

	/**
	 * Read Available Protocol Benefit List.
	 *
	 * @param aModelMap   map with output data
	 * @param aCustomerId the identifier of the customer
	 * @param aProtocolId identifier of the protocol
	 */
	@RequestMapping(value = "/readAvailableProtocolBenefitList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolBenefitList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "protocolId", required = false) BCcDataId aProtocolId) {
		List<BCiProtocolBenefitOTO> list = this.protocolFacade.getAvailableProtocolBenefitList(aCustomerId, aProtocolId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	//PROTOCOL STATE MODIFICATION ---------------------------------------------------------

	/**
	 * Read Protocol State Modification Data
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId identifier of the protocol
	 */
	@RequestMapping(value = "/readProtocolStateModificationData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolStateModificationData(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId") BCcDataId aProtocolId) {

		BCiProtocolStateModificationDataOTO data = this.protocolFacade.getProtocolStateModificationData(aProtocolId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read Available Protocol State List
	 *
	 * @param aModelMap   map with output data
	 * @param aProtocolId identifier of the protocol
	 */
	@RequestMapping(value = "/readAvailableProtocolStateModificationList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProtocolStateModificationList(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) BCcDataId aProtocolId) {
		List<BCiProtocolStateOTO> list = this.protocolFacade.getAvailableProtocolStateList(aProtocolId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Modifies Protocol State
	 *
	 * @param aModelMap                         map with output data
	 * @param aProtocolStateModificationDataITO the input data for changed data
	 * @param aBindingResult                    result of the validation process
	 */
	@RequestMapping(value = "/updateProtocolState" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateProtocolState(
			ModelMap aModelMap,
			@RequestParam(value = "skippedProtocolBusinessRuleValidationList", required = false) List<BCnProtocolBusinessRuleType> aSkippedProtocolBusinessRuleValidationList,
			@Valid BCcgdProtocolStateModificationDataITO aProtocolStateModificationDataITO,
			BindingResult aBindingResult) {

		BCiProtocolStateModificationResultOTO result = protocolFacade.modifyProtocolState(
				aProtocolStateModificationDataITO,
				aSkippedProtocolBusinessRuleValidationList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	// PROTOCOL FIX ---------------------------------------------------------------

	/**
	 * Read Protocol Overlapping Fix Configuration
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readProtocolOverlappingFixConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolOverlappingFixConfiguration(
			ModelMap aModelMap) {

		BCiProtocolOverlappingFixConfigurationOTO data = this.protocolFacade.getProtocolOverlappingFixConfiguration();
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Fixes the overlapping protocols and returns the Excel file with results
	 *
	 * @param aMarketId   the identifier of the market
	 * @param aMandantId  the identifier of the mandant
	 * @param aCustomerId customer
	 */
	@RequestMapping(value = "/readFixOverlappingProtocolsAsyncProcess" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFixOverlappingProtocolsAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId) {

		String processId = protocolFacade.getFixOverlappingProtocolsAsyncProcess(aMarketId, aMandantId, aCustomerId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Returns a preview of the fixing overlapping
	 *
	 * @param aMarketId   the identifier of the market
	 * @param aMandantId  the identifier of the mandant
	 * @param aCustomerId customer
	 */
	@RequestMapping(value = "/readFixOverlappingProtocolsPreviewAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readFixOverlappingProtocolsPreviewAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId) {

		String processId = protocolFacade.getFixOverlappingProtocolsPreviewAsyncProcess(aMarketId, aMandantId, aCustomerId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap   model map
	 * @param aProtocolId protocol id
	 */
	@RequestMapping(value = "/scheduleExternalSystemProtocolDataExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void scheduleExternalSystemProtocolDataExport(
			ModelMap aModelMap,
			@RequestParam(value = "protocolId", required = true) final BCcDataId aProtocolId) {

		protocolFacade.scheduleExternalSystemProtocolDataExport(aProtocolId);
	}
}
