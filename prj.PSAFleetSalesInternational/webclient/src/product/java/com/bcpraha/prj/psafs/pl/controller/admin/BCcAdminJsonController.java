package com.bcpraha.prj.psafs.pl.controller.admin;

import java.util.Collections;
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
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCcgdQuartzJobITO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnBenefitGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelHistoryGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelVersionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerInterestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemLogGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiAdminFacade;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiBenefitFacade;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelHistoryBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserKamDistrictKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelDefinitionTypeFilter;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCcgdChangedBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCcgdNewBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiBenefitDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcAdminJsonController}
 * </p>
 * <p>
 * Description: Controller for administration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:07:52
 */

@Controller
@RequestMapping(value = "/admin")
public class BCcAdminJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiAdminFacade adminFacade;

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Autowired
	private BCiCarModelFacade carModelFacade;

	@Autowired
	private BCiBenefitFacade benefitFacade;

	@Autowired
	private BCiProtocolFacade protocolFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read users.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiUserBrowseViewOTO userBrowseView = this.adminFacade.getUserBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, userBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnUserGridViewType viewType = BCnUserGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		adminFacade.modifyUserGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read user-list data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readUserBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = adminFacade.getUserBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//DETAIL ----------------------------------------------------------------------------------------------------------------

	/**
	 * Get admin detail.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAdminDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAdminDetail(ModelMap aModelMap) {

		BCiAdminManagementPermissionOTO adminViewsPermissionLevel = adminFacade.getAdminViewsPermissionLevel();
		getJsonSerializer().fillConvertedBasicData(aModelMap, adminViewsPermissionLevel);
	}

	/**
	 * Get user detail
	 *
	 * @param aModelMap map with output data
	 * @param aUserId user ID
	 */
	@RequestMapping(value = "/readUserDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserDetail(ModelMap aModelMap, @RequestParam(value = "userId") BCcDataId aUserId) {
		BCiUserDetailOTO userDetailOTO = this.adminFacade.getUserDetail(aUserId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, userDetailOTO);
	}

	/**
	 * Modify user details
	 *
	 * @param aModelMap map with output data
	 * @param aChangedUserITO user details modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyUserDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyUserDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedUserITO aChangedUserITO,
			BindingResult aBindingResult) {
		this.adminFacade.modifyUser(aChangedUserITO);
	}

	/**
	 * Get Available Sales Area List
	 *
	 * @param aModelMap map with output data
	 * @param aMandant the mandant
	 * @param aUserRoleId user role id
	 */
	@RequestMapping(value = "/readAvailableSalesAreaList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableSalesAreaList(
			ModelMap aModelMap,
			@RequestParam(value = "mandant") BCnMandant aMandant,
			@RequestParam(value = "userRoleId") BCcDataId aUserRoleId) {
		List<BCiKeyValueOTO<BCcDataId, String>> salesAreaList = this.adminFacade.getAvailableSalesAreaList(aMandant, aUserRoleId);
		getJsonSerializer().fillConvertedList(aModelMap, salesAreaList);
	}

	/**
	 * Get Available Sales Area List
	 *
	 * @param aModelMap map with output data
	 * @param aUserRoleId user role id
	 */
	@RequestMapping(value = "/readAvailableKamDistrictList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableKamDistrictList(ModelMap aModelMap, @RequestParam(value = "userRoleId") BCcDataId aUserRoleId) {
		List<BCiUserKamDistrictKeyValueOTO> kamDistrictList = this.adminFacade.getAvailableKamDistrictList(aUserRoleId);
		getJsonSerializer().fillConvertedList(aModelMap, kamDistrictList);
	}

	/**
	 * Gets all visible user roles
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAllVisibleUserRoles" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAllVisibleUserRoles(ModelMap aModelMap) {

		List<BCnUserRole> availableUserRoleList = Collections.emptyList();

		getJsonSerializer().fillConvertedList(aModelMap, availableUserRoleList);

	}

	/**
	 * Find users by search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUsers(ModelMap aModelMap, @RequestParam(value = "query", required = false) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = adminFacade.findUsers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/importEssorData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void importEssorData(ModelMap aModelMap) {

		throw new UnsupportedOperationException("ESSOR system is no longer supported!");
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportEssorCarBonusApplicationData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void exportEssorCarBonusApplicationData(ModelMap aModelMap) {
		throw new UnsupportedOperationException("ESSOR system is no longer supported!");
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportEssorSpecialBonusData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void exportEssorSpecialBonusData(ModelMap aModelMap) {
		throw new UnsupportedOperationException("ESSOR system is no longer supported!");
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportEssorAdvertisingSubsidyInitialPaymentData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void exportEssorAdvertisingSubsidyData(ModelMap aModelMap) {
		throw new UnsupportedOperationException("ESSOR system is no longer supported!");
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportEssorAdvertisingSubsidyAdditionalPaymentData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void exportEssorAdvertisingSubsidySurchargeData(ModelMap aModelMap) {
		throw new UnsupportedOperationException("ESSOR system is no longer supported!");
	}

	/**
	 * Read export log.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalSystemLogBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readExportLogBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiExternalSystemLogBrowseViewOTO externalSystemLogBrowseViewOTO = externalSystemFacade.getExternalSystemLogBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, externalSystemLogBrowseViewOTO);
	}

	/**
	 * Information for setting external system log browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalSystemLogBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalSystemLogBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnExternalSystemLogGridViewType viewType = BCnExternalSystemLogGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		externalSystemFacade.modifyExternalSystemLogGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read export log data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalSystemLogBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readExternalSystemLogBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = externalSystemFacade.getExternalSystemLogBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets ExternalSystemDataExportType for external system id
	 *
	 * @param aModelMap map with output data
	 * @param aExternalSystemId External system id
	 */
	@RequestMapping(value = "/readExternalSystemDataExportType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readExternalSystemDataExportType(ModelMap aModelMap, @RequestParam(value = "externalSystemId") BCcDataId aExternalSystemId) {

		List<BCnExternalSystemDataExportType> availableExternalSystemDataExportTypeList = this.adminFacade.getAvailableExternalSystemDataExportTypeList(
				aExternalSystemId);

		getJsonSerializer().fillConvertedList(aModelMap, availableExternalSystemDataExportTypeList);

	}

	/**
	 * Read external system log operation result.
	 *
	 * @param aModelMap map with output data
	 * @param aExternalSystemLogItemId external system log ID
	 */
	@RequestMapping(value = "/readExternalSystemLogOperationResult" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readExternalSystemLogBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "externalSystemLogItemId") BCcDataId aExternalSystemLogItemId) {

		String operationResult = externalSystemFacade.getExternalSystemLogItemOperationResult(aExternalSystemLogItemId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "operationResult", operationResult);
	}

	/**
	 * Get Available Market List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketListExternalSystemLog" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterMarketListExternalSystemLog(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> marketList = this.externalSystemFacade.getAvailableFilterMarketNameListForExternalSystemLog();
		getJsonSerializer().fillConvertedList(aModelMap, marketList);
	}

	/**
	 * Get Available Mandant List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantListExternalSystemLog" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterMandantListExternalSystemLog(
			ModelMap aModelMap) {
		List<BCnMandant> mandantList = externalSystemFacade.getAvailableFilterMandantListExternalSystemLog();
		getJsonSerializer().fillConvertedList(aModelMap, mandantList);
	}

	/**
	 * Generate user login statistics report
	 *
	 * @param aModelMap model map
	 * @param aUserLoginStatisticsDataITO user login statistics data ITO
	 */
	@RequestMapping(value = "/generateUserLoginStatisticsReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateUserLoginStatisticsReport(
			ModelMap aModelMap,
			@Valid BCcgdUserLoginStatisticsReportFilterITO aUserLoginStatisticsDataITO) {

		String processId = adminFacade.getUserLoginStatisticsReportAsyncProcess(aUserLoginStatisticsDataITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read user's first logged login date
	 *
	 * @param aModelMap model map
	 * @param aUserRole user ID
	 */
	@RequestMapping(value = "/readUserRoleFirstLoginDate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateUserLoginStatisticsReport(
			ModelMap aModelMap,
			@RequestParam(value = "userRole", required = false) BCnUserRole aUserRole) {

		BCiUserLoginStatisticsConfigOTO userLoginStatisticsConfigOTO = adminFacade.getUserLoginStatisticsConfig(aUserRole);
		getJsonSerializer().fillConvertedBasicData(aModelMap, userLoginStatisticsConfigOTO);

	}

	/**
	 * Read users.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerInterestBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerInterestBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCustomerInterestBrowseViewOTO customerInterestBrowseView = this.adminFacade.getCustomerInterestBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerInterestBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerInterestBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerInterestBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerInterestGridViewType viewType = BCnCustomerInterestGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		adminFacade.modifyCustomerInterestConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Gets customer interest groups
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerInterestType customer interest type
	 */
	@RequestMapping(value = "/readCustomerInterestGroups" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerInterestGroups(
			ModelMap aModelMap,
			@RequestParam(value = "customerInterestType") BCnCustomerInterestType aCustomerInterestType) {

		List<BCiKeyValueOTO<BCcDataId, String>> customerInterestGroupList = this.adminFacade.getCustomerInterestGroupList(aCustomerInterestType);
		getJsonSerializer().fillConvertedList(aModelMap, customerInterestGroupList);
	}

	/**
	 * Gets customer interest detail
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerInterestId customer interest ID
	 */
	@RequestMapping(value = "/readCustomerInterestDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerInterestDetail(ModelMap aModelMap, @RequestParam(value = "customerInterestId") BCcDataId aCustomerInterestId) {

		BCiCustomerInterestDetailOTO customerInterestDetailOTO = this.adminFacade.getCustomerInterestDetail(aCustomerInterestId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerInterestDetailOTO);
	}

	/**
	 * Modifies customer interest
	 *
	 * @param aModelMap model map
	 * @param aChangedCustomerInterestITO changed customer interest ITO
	 */
	@RequestMapping(value = "/modifyCustomerInterest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCustomerInterest(ModelMap aModelMap, BCcgdChangedCustomerInterestITO aChangedCustomerInterestITO) {
		adminFacade.modifyCustomerInterest(aChangedCustomerInterestITO);
	}

	/**
	 * Creates customer interest
	 *
	 * @param aModelMap model map
	 * @param aNewCustomerInterestITO changed customer interest ITO
	 */
	@RequestMapping(value = "/createCustomerInterest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerInterest(ModelMap aModelMap, BCcgdNewCustomerInterestITO aNewCustomerInterestITO) {
		BCcDataId interestId = adminFacade.createCustomerInterest(aNewCustomerInterestITO);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "id", interestId.getValue());
	}

	/**
	 * Deletes customer interest
	 *
	 * @param aModelMap model map
	 * @param aCustomerInterestId customer interest ID
	 */
	@RequestMapping(value = "/deleteCustomerInterest" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerInterest(ModelMap aModelMap, @RequestParam(value = "customerInterestId") BCcDataId aCustomerInterestId) {
		adminFacade.deleteCustomerInterest(aCustomerInterestId);
	}

	/**
	 * Read user data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerInterestBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerInterestBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.adminFacade.getCustomerInterestBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read car model sets.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelSetBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelSetBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCarModelSetBrowseViewOTO carModelBrowseView = carModelFacade.getCarModelSetBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelSetBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelSetBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarModelSetGridViewType viewType = BCnCarModelSetGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		carModelFacade.modifyCarModelSetGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read car model sets data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelSetBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelSetBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = carModelFacade.getCarModelSetBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets Car Model Set Detail
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelSetId car model set ID
	 */
	@RequestMapping(value = "/readCarModelSetDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelSetDetail(ModelMap aModelMap, @RequestParam(value = "carModelSetId") BCcDataId aCarModelSetId) {

		BCiCarModelSetDetailOTO carModelSetDetailOTO = carModelFacade.getCarModelSetDetail(aCarModelSetId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelSetDetailOTO);
	}

	/**
	 * Gets Car Model Set Detail for New
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market Id
	 * @param aMandantId mandant Id
	 * @param aCarModelSetId car model set id
	 */
	@RequestMapping(value = "/readCarModelSetDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelSetDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = false) BCcDataId aMandantId,
			@RequestParam(value = "carModelSetId", required = false) BCcDataId aCarModelSetId) {

		BCiCarModelSetDetailOTO carModelSetDetailOTO = carModelFacade.getCarModelSetDetailForNew(aMarketId, aMandantId, aCarModelSetId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelSetDetailOTO);
	}

	/**
	 * Gets available year list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableYearList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableYearList(
			ModelMap aModelMap) {

		List<Integer> availableYearList = carModelFacade.getAvailableYearList();
		getJsonSerializer().fillConvertedList(aModelMap, availableYearList);
	}

	/**
	 * Validate customer contract condition data
	 *
	 * @param aModelMap model map
	 * @param aCarModelIdList list of car model ids
	 */
	@RequestMapping(value = "/validateCarModelSet" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateCarModelSet(
			ModelMap aModelMap,
			@RequestParam(value = "carModelIdList") List<BCcDataId> aCarModelIdList) {

		BCiCarModelSetValidationResultOTO result = carModelFacade.validateCarModelSet(aCarModelIdList);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * Create a new user.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCarModelSetITO a new car model set data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCarModelSet" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCarModelSet(ModelMap aModelMap, @Valid BCcgdNewCarModelSetITO aNewCarModelSetITO, BindingResult aBindingResult) {
		BCcDataId dataId = carModelFacade.createCarModelSet(aNewCarModelSetITO);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "id", dataId.getValue());
	}

	/**
	 * Delete a car model set
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelSetId identifier of the car model set
	 */
	@RequestMapping(value = "/deleteCarModelSet" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCarModelSet(ModelMap aModelMap, @RequestParam(value = "carModelSetId") BCcDataId aCarModelSetId) {
		carModelFacade.deleteCarModelSet(aCarModelSetId);
	}

	/**
	 * Modify a car model set
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarModelSetITO car model set with modified data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCarModelSet" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCarModelSet(
			ModelMap aModelMap,
			@Valid BCcgdChangedCarModelSetITO aChangedCarModelSetITO,
			BindingResult aBindingResult) {
		carModelFacade.modifyCarModelSet(aChangedCarModelSetITO);
	}

	/**
	 * Publish a car model set
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelSetId the identifier of the car model set
	 * @param aForcePublishing force publishing - boolean
	 */
	@RequestMapping(value = "/publishCarModelSet" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void publishCarModelSet(
			ModelMap aModelMap,
			@RequestParam(value = "carModelSetId") BCcDataId aCarModelSetId,
			@RequestParam(value = "forcePublishing") boolean aForcePublishing) {
		BCiModificationResultOTO resultOTO = carModelFacade.publishCarModelSet(aCarModelSetId, aForcePublishing);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Gets available car model list
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 * @param aMandantId mandant Id
	 * @param aSearchPattern query strings
	 * @param aYear selected year
	 * @param aExcludedCarModelIdList excluded car model id list
	 */
	@RequestMapping(value = "/readAvailableCarModelList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "carModelSetId", required = false) BCcDataId aCarModelSetId,
			@RequestParam(value = "query", required = false) String aSearchPattern,
			@RequestParam(value = "year", required = true) Integer aYear,
			@RequestParam(value = "excludedCarModelIdList", required = false) List<BCcDataId> aExcludedCarModelIdList) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarModelList = carModelFacade.getAvailableCarModelList(
				aYear,
				aMarketId,
				aMandantId,
				aCarModelSetId,
				aSearchPattern,
				aExcludedCarModelIdList);

		getJsonSerializer().fillConvertedList(aModelMap, availableCarModelList);
	}

	/**
	 * Gets new car model list member
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aSortOrder sort order
	 */
	@RequestMapping(value = "/readNewCarModelSetMember" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readNewCarModelSetMember(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId,
			@RequestParam(value = "sortOrder") Integer aSortOrder) {

		BCiCarModelSetMemberItemOTO newMember = carModelFacade.getNewCarModelSetMember(aCarModelId, aSortOrder);

		getJsonSerializer().fillConvertedObject(aModelMap, newMember);
	}

	/**
	 * Gets available car model line list
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId map with output data
	 * @param aMandantId map with output data
	 * @param aOriginType origin type
	 * @param aSearchPattern query strings
	 */
	@RequestMapping(value = "/readAvailableCarModelLineList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelLineList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "originType", required = true) BCnDataOriginType aOriginType,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarLineList = carModelFacade.getAvailableCarLineList(
				aMarketId,
				aMandantId,
				aOriginType,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, availableCarLineList);
	}

	/**
	 * Read car model list.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "carModelDefinitionType", required = false) BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			@Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {
		BCiCarModelBrowseViewOTO carModelBrowseView = carModelFacade.getCarModelBrowseView(aCarModelDefinitionTypeFilter, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "carModelDefinitionType", required = false) BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarModelGridViewType viewType = BCnCarModelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		carModelFacade.modifyCarModelGridConfiguration(viewType, configuration, aCarModelDefinitionTypeFilter);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read car model data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "carModelDefinitionType") BCnCarModelDefinitionTypeFilter aCarModelDefinitionTypeFilter,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = carModelFacade.getCarModelBrowseExportAsyncProcess(aCarModelDefinitionTypeFilter, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * car model Affected Lcdv Codes Report excel export.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 */
	@RequestMapping(value = "/generateAffectedCarModelVersionCodesReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateAffectedCarModelVersionCodesReport(ModelMap aModelMap, @RequestParam(value = "carModelId") BCcDataId aCarModelId) {

		String processId = carModelFacade.getAffectedCarModelVersionCodesReportAsyncProcess(aCarModelId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets Car Model Detail
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model ID
	 */
	@RequestMapping(value = "/readCarModelDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelDetail(ModelMap aModelMap, @RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId) {

		BCiCarModelDetailOTO carModelDetailOTO = carModelFacade.getCarModelDetail(aCarModelId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelDetailOTO);
	}

	/**
	 * Gets Car Model Detail for New
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aMarketId Market Id
	 * @param aMandantId Mandant Id
	 */
	@RequestMapping(value = "/readCarModelDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = false) BCcDataId aCarModelId,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = false) BCcDataId aMandantId) {

		BCiCarModelDetailOTO carModelDetailOTO = carModelFacade.getCarModelDetailForNew(aCarModelId, aMarketId, aMandantId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelDetailOTO);
	}

	/**
	 * Create a new car model.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCarModelITO a new car model data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCarModel(ModelMap aModelMap, @Valid BCcgdNewCarModelITO aNewCarModelITO, BindingResult aBindingResult) {
		BCcDataId dataId = carModelFacade.createCarModel(aNewCarModelITO);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "id", dataId.getValue());
	}

	/**
	 * Delete a car model
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId identifier of the car model
	 */
	@RequestMapping(value = "/deleteCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCarModel(ModelMap aModelMap, @RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId) {
		carModelFacade.deleteCarModel(aCarModelId);
	}

	/**
	 * Modify a car model
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCarModelITO car model with modified data
	 * @param aUpdateUsedCarModel boolean
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "updateUsedCarModel", required = false) boolean aUpdateUsedCarModel,
			@Valid BCcgdChangedCarModelITO aChangedCarModelITO,
			BindingResult aBindingResult) {

		BCiCarModelModificationResultOTO resultOTO = carModelFacade.modifyCarModel(aChangedCarModelITO, aUpdateUsedCarModel);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Gets available car model list
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern query strings
	 * @param aCarModelAttributeType car model attribute type
	 * @param aMarketId car line id
	 * @param aMandantId car line id
	 * @param aOriginType origin type
	 * @param aCarLineId car line id
	 */
	@RequestMapping(value = "/readAvailableCarModelAttributeValueList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelAttributeValueList(
			ModelMap aModelMap,
			@RequestParam(value = "carModelAttributeType", required = true) BCnCarModelAttributeType aCarModelAttributeType,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId,
			@RequestParam(value = "originType", required = true) BCnDataOriginType aOriginType,
			@RequestParam(value = "carLineId", required = true) BCcDataId aCarLineId,
			@RequestParam(value = "carModelId", required = false) BCcDataId aCarModelId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<String, String>> availableCarModelList = carModelFacade.getAvailableCarModelAttributeValueList(
				aCarModelAttributeType,
				aMarketId,
				aMandantId,
				aOriginType,
				aCarLineId,
				aCarModelId,
				aSearchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, availableCarModelList);
	}

	/**
	 * Gets Default Car Utilization
	 *
	 * @param aModelMap map with output data
	 * @param aCarLineId car line ID
	 */
	@RequestMapping(value = "/readDefaultCarUtilization" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDefaultCarUtilization(ModelMap aModelMap, @RequestParam(value = "carLineId", required = true) BCcDataId aCarLineId) {

		BCiKeyValueOTO<String, String> carUtilizationOTO = carModelFacade.getDefaultCarUtilization(aCarLineId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carUtilizationOTO);
	}

	/**
	 * Gets available car model type list for column filter
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCarModelTypeListForFilter" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelTypeListForFilter(
			ModelMap aModelMap) {

		List<BCiLocalizedEnumOTO> availableCarModelTypeListForFilter = carModelFacade.getAvailableFilterCarModelTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCarModelTypeListForFilter);
	}

	//CAR MODEL SET MARKET AND MANDANT

	/**
	 * Gets Available Market Name Type List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameListForCarModelSet" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterMarketNameListForCarModelSet(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameListForCarModelSet = carModelFacade.getAvailableFilterMarketNameListForCarModelSet();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameListForCarModelSet);
	}

	/**
	 * Gets Available Mandant List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantListForCarModelSet" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterMandantListForCarModelSet(
			ModelMap aModelMap) {

		List<BCnMandant> availableFilterMandantListForCarModelSet = carModelFacade.getAvailableFilterMandantListForCarModelSet();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMandantListForCarModelSet);
	}

	/**
	 * Gets Available New Market Name Type List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketListForNewCarModelSet" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketListForNewCarModelSet(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketListForNewCarModelSet = carModelFacade.getAvailableMarketListForNewCarModelSet();
		getJsonSerializer().fillConvertedList(aModelMap, availableMarketListForNewCarModelSet);
	}

	/**
	 * Gets Available New Mandant List
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market ID
	 */
	@RequestMapping(value = "/readAvailableMandantListForNewCarModelSet" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantListForNewCarModelSet(
			ModelMap aModelMap, @RequestParam(value = "marketId", required = true) BCcDataId aMarketId) {

		List<BCiMandantKeyValueOTO> availableMandantListForNewCarModelSet = carModelFacade.getAvailableMandantListForNewCarModelSet(
				aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, availableMandantListForNewCarModelSet);
	}

	//CAR MODEL MARKET AND MANDANT

	/**
	 * Gets Available Market Name Type List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameListForCarModel" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterMarketNameListForCarModel(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameListForCarModel = carModelFacade.getAvailableFilterMarketNameListForCarModel();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameListForCarModel);
	}

	/**
	 * Gets Available Mandant List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantListForCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantListForCarModel(
			ModelMap aModelMap) {

		/* HPTASK simon.kohout 05.01.2023 15:36 filter */
		List<BCnMandant> availableFilterMandantListForCarModel = carModelFacade.getAvailableFilterMandantListForCarModel();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMandantListForCarModel);
	}

	/**
	 * Gets Available New Market Name Type List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketListForNewCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketListForNewCarModel(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketListForNewCarModel = carModelFacade.getAvailableMarketListForNewCarModel();
		getJsonSerializer().fillConvertedList(aModelMap, availableMarketListForNewCarModel);
	}

	/**
	 * Gets Available New Mandant List
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market ID
	 */
	@RequestMapping(value = "/readAvailableMandantListForNewCarModel" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantListForNewCarModel(
			ModelMap aModelMap, @RequestParam(value = "marketId", required = true) BCcDataId aMarketId) {

		List<BCiMandantKeyValueOTO> availableMandantListForNewCarModel = carModelFacade.getAvailableMandantListForNewCarModel(
				aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, availableMandantListForNewCarModel);
	}

	//Quartz jobs

	/**
	 * Reads the quartz job browse view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readQuartzJobBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readQuartzJobBrowseView(ModelMap aModelMap) {

		BCiQuartzJobBrowseViewOTO quartzJobBrowseViewOTO = adminFacade.getQuartzJobBrowseView();
		getJsonSerializer().fillConvertedBasicData(aModelMap, quartzJobBrowseViewOTO);

	}

	/**
	 * Reads the quartz job detail
	 *
	 * @param aModelMap model map
	 * @param aQuartzJobId job id
	 */
	@RequestMapping(value = "/readQuartzJobDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readQuartzJobDetail(ModelMap aModelMap, @RequestParam("quartzJobId") BCcDataId aQuartzJobId) {

		BCiQuartzJobDetailOTO quartzJobDetailOTO = adminFacade.getQuartzJobDetail(aQuartzJobId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, quartzJobDetailOTO);

	}

	/**
	 * Modifies the quartz job
	 *
	 * @param aModelMap model map with data
	 * @param aQuartzJobITO modified quartz job data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyQuartzJob" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyQuartzJob(ModelMap aModelMap, @Valid BCcgdQuartzJobITO aQuartzJobITO, BindingResult aBindingResult) {
		adminFacade.modifyQuartJob(aQuartzJobITO);
	}

	/**
	 * Executes the quartz job
	 *
	 * @param aModelMap model map
	 * @param aQuartzJobId job id
	 */
	@RequestMapping(value = "/executeQuartzJob" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void executeQuartzJob(ModelMap aModelMap, @RequestParam("quartzJobId") BCcDataId aQuartzJobId) {
		adminFacade.executeQuartJob(aQuartzJobId);
	}

	/**
	 * Gets car model history data.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelHistoryBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelHistoryBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = false) BCcDataId aCarModelId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCarModelHistoryBrowseViewOTO carModelHistoryBrowse = carModelFacade.getCarModelHistoryBrowseView(aCarModelId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelHistoryBrowse);
	}

	/**
	 * Information for setting car model history browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelHistoryBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelHistoryBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarModelHistoryGridViewType viewType = BCnCarModelHistoryGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		carModelFacade.modifyCarModelHistoryGridConfiguration(aCarModelId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read car model history data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelHistoryBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelHistoryBrowseExport(
			ModelMap aModelMap,
			@RequestParam("carModelId") BCcDataId aCarModelId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = carModelFacade.getCarModelHistoryBrowseExportAsyncProcess(aCarModelId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBenefitBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenefitBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiBenefitBrowseViewOTO benefitBrowseView = benefitFacade.getBenefitBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, benefitBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBenefitBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenefitBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnBenefitGridViewType viewType = BCnBenefitGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		benefitFacade.modifyBenefitGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Find users by search pattern for customers performance overview.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBenefitBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenefitBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = benefitFacade.getBenefitBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.benefitFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Gets the kamDistrict Detail
	 *
	 * @param aModelMap map with output data
	 * @param aBenefitId the identifier of the kam district
	 */
	@RequestMapping(value = "/readBenefitDetailData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBenefitDetailData(
			ModelMap aModelMap,
			@RequestParam(value = "benefitId", required = true) BCcDataId aBenefitId) {

		BCiBenefitDetailOTO data = benefitFacade.getBenefitDetail(aBenefitId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets the KamDistrict Detail For New
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBenefitDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBenefitDetailForNew(
			ModelMap aModelMap) {

		BCiBenefitDetailOTO data = benefitFacade.getBenefitDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = this.benefitFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, availableMarketList);
	}

	/**
	 * Creates kamDistrict.
	 *
	 * @param aModelMap map with output data
	 * @param aNewBenefitITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createBenefit" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createBenefit(
			ModelMap aModelMap,
			@Valid BCcgdNewBenefitITO aNewBenefitITO,
			BindingResult aBindingResult) {
		BCcDataId benefitId = benefitFacade.createBenefit(aNewBenefitITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, benefitId);
	}

	/**
	 * Modifies Benefit Detail Data
	 *
	 * @param aModelMap map with output data
	 * @param aChangedBenefitITO the input data for changed benefit
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateBenefitData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateBenefitData(
			ModelMap aModelMap,
			@Valid BCcgdChangedBenefitITO aChangedBenefitITO,
			BindingResult aBindingResult) {
		benefitFacade.modifyBenefit(aChangedBenefitITO);
	}

	/**
	 * Delete Benefit
	 *
	 * @param aModelMap map with output data
	 * @param aBenefitId identifier of the benefit
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteBenefit" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteBenefit(
			ModelMap aModelMap,
			@RequestParam(value = "benefitId", required = true) BCcDataId aBenefitId,
			@RequestParam(value = "changeTimestamp", required = true) final Long aChangeTimestamp) {
		benefitFacade.deleteBenefit(aBenefitId, aChangeTimestamp);
	}

	/**
	 * Read available Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketNameList = benefitFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, availableMarketNameList);
	}

	/**
	 * Gets Available Mandant List for the Protocol Commercial Policy;
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMandantListForProtocolCommercialPolicy" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableMandantListForProtocolCommercialPolicy(
			ModelMap aModelMap) {

		List<BCiMandantKeyValueOTO> list = adminFacade.getAvailableMandantListForProtocolCommercialPolicy();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Bulk Schedule External System Protocol
	 *
	 * @param aModelMap map with output data
	 * @param aDocumentId the document id
	 */
	@RequestMapping(value = "/bulkScheduleExternalSystemProtocol" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void bulkScheduleExternalSystemProtocol(
			ModelMap aModelMap,
			@RequestParam(value = "documentId", required = true) final BCcDataId aDocumentId) {

		String processId = protocolFacade.getBulkScheduleExternalSystemProtocolDataExportAsyncProcess(aDocumentId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 * @param aMandantId the mandant id
	 */
	@RequestMapping(value = "/readExportProtocolCommercialPolicyDataAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getExportProtocolCommercialPolicyDataAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "mandantId", required = true) final BCcDataId aMandantId) {

		String processId = adminFacade.getExportProtocolCommercialPolicyDataAsyncProcess(aMandantId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 * @param aMandantId the mandant id
	 * @param aDocumentId the document id
	 */
	@RequestMapping(value = "/readImportProtocolCommercialPolicyDataAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getImportProtocolCommercialPolicyDataAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "mandantId", required = true) final BCcDataId aMandantId,
			@RequestParam(value = "documentId", required = true) final BCcDataId aDocumentId) {

		String processId = adminFacade.getImportProtocolCommercialPolicyDataAsyncProcess(aMandantId, aDocumentId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//Car Model Version List Dialog--------------------------------------------------------------------------------

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 */
	@RequestMapping(value = "/readCarModelVersionListDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionListDetail(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId") BCcDataId aCarModelId) {

		BCiCarModelVersionListDetailOTO browseView = carModelFacade.getCarModelVersionListDetail(aCarModelId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelVersionBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCarModelVersionBrowseViewOTO browseView = carModelFacade.getCarModelVersionBrowseView(aCarModelId, aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelVersionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarModelVersionGridViewType viewType = BCnCarModelVersionGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		carModelFacade.modifyCarModelVersionGridConfiguration(aCarModelId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Export browse.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelVersionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelVersionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = carModelFacade.getCarModelVersionBrowseExportAsyncProcess(aCarModelId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Modify Default Car Model Version
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 * @param aCarModelVersionId car model version id
	 */
	@RequestMapping(value = "/modifyDefaultCarModelVersion" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyDefaultCarModelVersion(
			ModelMap aModelMap,
			@RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId,
			@RequestParam(value = "carModelVersionId", required = false) BCcDataId aCarModelVersionId) {
		this.carModelFacade.modifyDefaultCarModelVersion(aCarModelId, aCarModelVersionId);
	}

	/**
	 * Schedules external system export
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readImportExternalFadDataAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readScheduleExternalFadDataExportAsyncProcess(
			ModelMap aModelMap) {

		String processId = externalSystemFacade.getImportExternalFadDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Export data.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerCareType care type
	 * @param aIsOnlyActiveOrApprovedProtocols boolean
	 */
	@RequestMapping(value = "/readExportC1stInitData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExportC1stInitData(
			ModelMap aModelMap,
			@RequestParam(value = "customerCareType", required = false) BCnCustomerCareType aCustomerCareType,
			@RequestParam(value = "isOnlyActiveOrApprovedProtocols", required = false) boolean aIsOnlyActiveOrApprovedProtocols) {

		String processId = externalSystemFacade.getExportC1stInitDataAsyncProcess(aCustomerCareType, aIsOnlyActiveOrApprovedProtocols);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

}
