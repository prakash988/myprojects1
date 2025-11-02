package com.bcpraha.prj.psafs.pl.controller.car;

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
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.spring.web.controller.converter.filter.BCiFilterCriteriaTreeTO;
import com.bcpraha.common.spring.web.controller.converter.filter.BCsCriteriaAFTConverter;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationAdvertisingSubsidyGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalCarGridViewType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.car.BCiCarFacade;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdChangedCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdNewCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationPaymentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiExternalCarBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCnRetailCarOverviewType;
import com.bcpraha.prj.psafs.pl.to.car.BCcgdRetailCarOverviewITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCarJsonController}
 * </p>
 * <p>
 * Description: Json controller for cars
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 27. 2. 2014 13:57:31
 */

@Controller
@RequestMapping(value = "/car")
public class BCcCarJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCarFacade carFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Information for car's portlet.
	 *
	 * @param aModelMap map with output data
	 * @param aRetailCarOverviewITO retail car data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRetailCarPortletData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readRetailCarPortletData(
			ModelMap aModelMap,
			@Valid BCcgdRetailCarOverviewITO aRetailCarOverviewITO,
			BindingResult aBindingResult) {
		BCiRetailCarOverviewOTO retailCarOverview = this.carFacade.getRetailCarOverview(
				aRetailCarOverviewITO.getRetailCarOverviewType(),
				aRetailCarOverviewITO.getRegionId(),
				aRetailCarOverviewITO.getDealerId());
		getJsonSerializer().fillConvertedBasicData(aModelMap, retailCarOverview);
	}

	/**
	 * Gets supported retail car portlet types.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readRetailCarPortletTypes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readRetailCarPortletTypes(ModelMap aModelMap) {
		BCnRetailCarOverviewType[] retailCarOverviewTypes = this.carFacade.getRetailCarOverviewTypes();
		getJsonSerializer().fillConvertedArray(aModelMap, retailCarOverviewTypes);
	}

	/**
	 * Find dealers by search pattern for retail car overview.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readRetailCarOverviewDealers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readRetailCarOverviewDealers(ModelMap aModelMap, @RequestParam(value = "query", required = true) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = this.carFacade.findRetailCarOverviewDealers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * Finds regions for the car portlet.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableRetailCarOverviewRegions" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableRetailCarOverviewRegions(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> regionList = carFacade.getAvailableRetailCarOverviewRegionList();
		getJsonSerializer().fillConvertedList(aModelMap, regionList);
	}

	/**
	 * Read car model applications.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer ID
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarBonusApplicationBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBonusApplicationBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "carBonusApplicationId", required = false) final BCcDataId aCarBonusApplicationId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCarBonusApplicationBrowseViewOTO carBonusApplicationBrowseViewOTO = this.carFacade.getCarBonusApplicationBrowseView(
				aCustomerId,
				aCarBonusApplicationId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, carBonusApplicationBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer ID
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aSalesContractDateFrom date from
	 * @param aSalesContractDateTo date to @param aDataFilter filter with given fields
	 * @param aDealerId the dealer identifier
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarBonusApplicationBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarBonusApplicationBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@RequestParam(value = "carBonusApplicationId", required = false) final BCcDataId aCarBonusApplicationId,
			@RequestParam(value = "salesContractDateFrom", required = false) final Date aSalesContractDateFrom,
			@RequestParam(value = "salesContractDateTo", required = false) final Date aSalesContractDateTo,
			@RequestParam(value = "dealerId", required = false) final BCcDataId aDealerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();
		if (gridConfigCode == null) {
			gridConfigCode = BCnCarBonusApplicationGridViewType.DEFAULT.getProgramCode();
		}

		BCnCarBonusApplicationGridViewType viewType = BCnCarBonusApplicationGridViewType.valueOf(gridConfigCode);
		BCigdGridConfigurationOTO configuration = (BCigdGridConfigurationOTO) this.configurationManager.loadSimpleConfiguration(viewType);
		carFacade.modifyCarBonusApplicationGridConfiguration(
				aCustomerId,
				viewType,
				configuration,
				aSalesContractDateFrom,
				aSalesContractDateTo,
				aDealerId);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		if (aCarBonusApplicationId != null) {
			BCiRecordPositionInResultSetOTO carBonusApplicationPosition = this.carFacade.getCarBonusApplicationPositionByFilter(
					aCustomerId,
					aCarBonusApplicationId,
					BCsGridUtils.convert2DataFilterITO(mergedConfiguration));
			if (!carBonusApplicationPosition.getIsRecordFound()) {
				configuration.setSimpleCriteria(null);
				configuration.setAdvancedCriteria(null);
			}
		}

		getJsonSerializer().fillConvertedBasicData(aModelMap, configuration);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aViewType grid view type
	 * @param aCustomerId customer ID
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aSalesContractDateFrom date from
	 * @param aSalesContractDateTo date to
	 */
	@RequestMapping(value = "/readCarBonusApplicationFilter" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBonusApplicationFilter(
			ModelMap aModelMap,
			@RequestParam("viewType") final BCnCarBonusApplicationGridViewType aViewType,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@RequestParam(value = "carBonusApplicationId", required = false) final BCcDataId aCarBonusApplicationId,
			@RequestParam(value = "salesContractDateFrom", required = false) final Date aSalesContractDateFrom,
			@RequestParam(value = "salesContractDateTo", required = false) final Date aSalesContractDateTo) {

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(aViewType);
		carFacade.modifyCarBonusApplicationGridConfiguration(
				aCustomerId,
				aViewType,
				configuration,
				aSalesContractDateFrom,
				aSalesContractDateTo,
				null);

		BCiFilterCriteriaTreeTO criteria = BCsCriteriaAFTConverter.convertAFT2Criteria(configuration.getSimpleCriteria());
		getJsonSerializer().fillConvertedObject(aModelMap, criteria);

	}

	/**
	 * Read car bonus application data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer or <code>null</code>
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarBonusApplicationBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBonusApplicationBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.carFacade.getCarBonusApplicationBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read car bonus application detail
	 *
	 * @param aModelMap model map
	 * @param aCarBonusApplicationId entity ID
	 */
	@RequestMapping(value = "/readCarBonusApplicationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBonusApplicationDetail(
			ModelMap aModelMap,
			@RequestParam(value = "carBonusApplicationId", required = true) BCcDataId aCarBonusApplicationId) {

		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carFacade.getCarBonusApplicationDetail(aCarBonusApplicationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carBonusApplicationDetailOTO);
	}

	/**
	 * Read car bonus application detail for new car bonus application
	 *
	 * @param aModelMap model map
	 * @param aCustomerId customer ID
	 * @param aOpvDataITO the OPV data ITO
	 */
	@RequestMapping(value = "/readCarBonusApplicationDetailForNewCarBonusApplication" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarBonusApplicationDetailForNewCarBonusApplication(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "opvData", required = false) BCiCarBonusApplicationOpvDataITO aOpvDataITO) {
		/* HPTASK simon.kohout 19.12.2018 15:13  */
		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carFacade.getCarBonusApplicationDetailForNewCarBonusApplication(
				aCustomerId,
				aOpvDataITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carBonusApplicationDetailOTO);
	}

	/**
	 * Create car bonus application.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCarBonusApplicationITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCarBonusApplication" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createCarBonusApplication(
			ModelMap aModelMap,
			@Valid BCcgdNewCarBonusApplicationITO aNewCarBonusApplicationITO,
			BindingResult aBindingResult) {

		BCcDataId carBonusApplicationId = this.carFacade.createCarBonusApplication(aNewCarBonusApplicationITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, carBonusApplicationId);
	}

	/**
	 * Create car bonus application.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarBonusApplicationITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCarBonusApplication" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void modifyCarBonusApplication(
			ModelMap aModelMap,
			@Valid BCcgdChangedCarBonusApplicationITO aChangedCarBonusApplicationITO,
			BindingResult aBindingResult) {

		this.carFacade.modifyCarBonusApplication(aChangedCarBonusApplicationITO);
	}

	/**
	 * Deletes a car bonus application
	 *
	 * @param aModelMap model map
	 * @param aCarBonusApplicationId car bonus application ID
	 */
	@RequestMapping(value = "/deleteCarBonusApplication" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCarBonusApplication(
			ModelMap aModelMap,
			@RequestParam(value = "carBonusApplicationId") BCcDataId aCarBonusApplicationId) {
		carFacade.deleteCarBonusApplication(aCarBonusApplicationId);
	}

	/**
	 * Read car bonus application payment list
	 *
	 * @param aModelMap model map
	 * @param aCarBonusApplicationId car bonus application ID
	 * @param aPaymentType the payment type
	 */
	@RequestMapping(value = "/readCarBonusApplicationPaymentList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBonusApplicationPaymentList(
			ModelMap aModelMap,
			@RequestParam(value = "carBonusApplicationId") BCcDataId aCarBonusApplicationId,
			@RequestParam(value = "paymentType") BCnCarBonusApplicationPaymentType aPaymentType) {

		List<BCiCarBonusApplicationPaymentOTO> carBonusApplicationPaymentList = carFacade.getCarBonusApplicationPaymentList(
				aCarBonusApplicationId, aPaymentType);
		getJsonSerializer().fillConvertedList(aModelMap, carBonusApplicationPaymentList);
	}

	/**
	 * Calculates bonus
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractCarModelId car model ID
	 * @param aDiscount discount
	 */
	@RequestMapping(value = "/calculateCustomerContractCarModelBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void calculateCustomerContractCarModelBonus(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractCarModelId") BCcDataId aCustomerContractCarModelId,
			@RequestParam(value = "discount") BigDecimal aDiscount) {

		BigDecimal carModelBonus = carFacade.calculateCustomerContractCarModelBonus(aCustomerContractCarModelId, aDiscount);
		aModelMap.put("bonus", carModelBonus);
	}

	/**
	 * Calculates bonus
	 *
	 * @param aModelMap model map
	 * @param aCarBonusApplicationId car bonus application ID
	 */
	@RequestMapping(value = "/generateCarBonusApplicationReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCarBonusApplicationReport(
			ModelMap aModelMap,
			@RequestParam(value = "carBonusApplicationId") BCcDataId aCarBonusApplicationId) {

		String processId = carFacade.getCarBonusApplicationReportAsyncProcess(aCarBonusApplicationId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read customer's dealers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search pattern for matching dealers
	 */
	@RequestMapping(value = "/readCarBonusApplicationDealers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarBonusApplicationDealers(ModelMap aModelMap, @RequestParam(value = "query") String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> dealers = this.carFacade.findCarBonusApplicationDealers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, dealers);
	}

	/**
	 * Validates the car bonus application
	 *
	 * @param aModelMap map with output data
	 * @param aCarBonusApplicationId Identifier of the car bonus application (optional)
	 * @param aCustomerId Identifier of the customer
	 * @param aDealerId Identifier of the dealer (optional)
	 * @param aOrderNumber The order number
	 * @param aBankProductNumber The bank product number
	 * @param aOpvDataITO the OPV data
	 */
	@RequestMapping(value = "/validateCarBonusApplication" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateCarBonusApplication(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "dealerId") BCcDataId aDealerId,
			@RequestParam(value = "carBonusApplicationId") BCcDataId aCarBonusApplicationId,
			@RequestParam(value = "orderNumber") String aOrderNumber,
			@RequestParam(value = "bankProductNumber", required = false) String aBankProductNumber,
			@RequestParam(value = "opvData") BCiCarBonusApplicationOpvDataITO aOpvDataITO) {

		BCiCarBonusApplicationValidationResultOTO carBonusApplicationValidationResultOTO = this.carFacade.validateCarBonusApplication(
				aCarBonusApplicationId, aCustomerId,
				aDealerId,
				aOrderNumber,
				aBankProductNumber,
				aOpvDataITO);

		getJsonSerializer().fillConvertedObject(aModelMap, carBonusApplicationValidationResultOTO);
	}

	/**
	 * Read customer's dealers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the customer identifier
	 * @param aDealerId the dealer identifier
	 * @param aSearchPattern the search pattern
	 */
	@RequestMapping(value = "/findCarBonusApplicationOrders" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findCarBonusApplicationOrders(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "dealerId") BCcDataId aDealerId,
			@RequestParam(value = "searchPattern") String aSearchPattern
	) {
		List<BCiKeyValueOTO<String, String>> carBonusApplicationOrders = this.carFacade.findCarBonusApplicationOrders(
				aCustomerId,
				aDealerId,
				aSearchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, carBonusApplicationOrders);
	}

	/**
	 * Read customer's dealers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId the dealer identifier
	 */
	@RequestMapping(value = "/getCarBonusApplicationOverview" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getCarBonusApplicationOverview(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId") BCcDataId aDealerId
	) {
		BCiCarBonusApplicationOverviewOTO carBonusApplicationOverviewOTO = carFacade.getCarBonusApplicationOverview(
				aDealerId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, carBonusApplicationOverviewOTO);
	}

	/**
	 * Read customer's dealers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the search pattern
	 */
	@RequestMapping(value = "/findCarBonusApplicationDealers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findCarBonusApplicationDealers(
			ModelMap aModelMap,
			@RequestParam(value = "searchPattern") String aSearchPattern
	) {

		List<BCiKeyValueOTO<BCcDataId, String>> carBonusApplicationDealers = this.carFacade.findCarBonusApplicationDealers(
				aSearchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, carBonusApplicationDealers);
	}

	/**
	 * Read customer's dealers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the customer identifier
	 * @param aDataFilter the data filter
	 */
	@RequestMapping(value = "/readApplicationAdvertisingSubsidyBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarBonusApplicationAdvertisingSubsidyBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter
	) {
		BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO applicationAdvertisingSubsidyBrowseView = carFacade.getCarBonusApplicationAdvertisingSubsidyBrowseView(
				aCustomerId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, applicationAdvertisingSubsidyBrowseView);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the customer identifier
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readApplicationAdvertisingSubsidyBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readApplicationAdvertisingSubsidyBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarBonusApplicationAdvertisingSubsidyGridViewType aViewType = BCnCarBonusApplicationAdvertisingSubsidyGridViewType.valueOf(
				aConfigCode);

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(aViewType);

		carFacade.modifyCarBonusApplicationAdvertisingSubsidyGridConfiguration(
				aCustomerId,
				aViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId the customer identifier
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readApplicationAdvertisingSubsidyBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readApplicationAdvertisingSubsidyBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = carFacade.getCarBonusApplicationAdvertisingSubsidyBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalCarBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalCarBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnExternalCarGridViewType viewType = BCnExternalCarGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		carFacade.modifyExternalCarGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalCarBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalCarBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiExternalCarBrowseViewOTO externalCarBrowseView = carFacade.getExternalCarBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, externalCarBrowseView);
	}

	/**
	 * Find users by search pattern for customers performance overview.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalCarBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalCarBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = carFacade.getExternalCarBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
}