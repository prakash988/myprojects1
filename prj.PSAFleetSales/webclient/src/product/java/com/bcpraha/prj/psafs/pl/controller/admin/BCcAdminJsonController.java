package com.bcpraha.prj.psafs.pl.controller.admin;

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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarModelSetGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractConditionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerInterestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalSystemLogGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiAdminFacade;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCustomerContractConditionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCarModelSetITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelSetValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdCarModelSetConditionTemplateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemLogBrowseViewOTO;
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
	private BCiCarModelFacade carModelFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Modify user password.
	 *
	 * @param aModelMap map with output data
	 * @param aUserId identifier of the user
	 * @param aPassword a new password
	 */
	@RequestMapping(value = "/updateUserPassword" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateUserPassword(
			ModelMap aModelMap,
			@RequestParam(value = "userId") BCcDataId aUserId,
			@RequestParam(value = "password") String aPassword) {
		this.adminFacade.changeUserPassword(aUserId, aPassword);
	}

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
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnUserGridViewType viewType = BCnUserGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		adminFacade.modifyUserGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read user data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = this.adminFacade.getUserBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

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
	 * Gets available sales list area by mandant and user
	 *
	 * @param aModelMap map with output data
	 * @param aMandant mandant
	 * @param aUserRole user role
	 * @param aExcludedSalesAreaIds array of the excluded sales area identifiers
	 */
	@RequestMapping(value = "/readAvailableSalesAreaList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableSalesAreaList(
			ModelMap aModelMap,
			@RequestParam(value = "mandant") BCnMandant aMandant,
			@RequestParam(value = "userRole") BCnUserRole aUserRole,
			@RequestParam(value = "excludedSalesAreaIds", required = false) List<BCcDataId> aExcludedSalesAreaIds) {

		BCcDataId[] salesAreaIds;

		if (aExcludedSalesAreaIds == null) {
			salesAreaIds = new BCcDataId[0];
		}
		else {
			salesAreaIds = aExcludedSalesAreaIds.toArray(new BCcDataId[0]);
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availableSalesAreas = this.adminFacade.getAvailableSalesAreaList(
				aMandant,
				aUserRole,
				salesAreaIds);
		getJsonSerializer().fillConvertedList(aModelMap, availableSalesAreas);
	}

	/**
	 * Gets available user roles for user
	 *
	 * @param aModelMap map with output data
	 * @param aMandant mandant
	 * @param aUserId User id
	 */
	@RequestMapping(value = "/readUserRole" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserRole(
			ModelMap aModelMap,
			@RequestParam(value = "mandant") BCnMandant aMandant,
			@RequestParam(value = "userId") BCcDataId aUserId) {

		List<BCnUserRole> availableUserRoleList = this.adminFacade.getAvailableUserRoleList(aMandant, aUserId);

		getJsonSerializer().fillConvertedList(aModelMap, availableUserRoleList);

	}

	/**
	 * Gets all visible user roles
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAllVisibleUserRoles" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAllVisibleUserRoles(ModelMap aModelMap) {

		List<BCnUserRole> availableUserRoleList = this.adminFacade.getVisibleUserRoleList();

		getJsonSerializer().fillConvertedList(aModelMap, availableUserRoleList);

	}

	/**
	 * Gets allowable user roles for user
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readVisibleUserRole" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readVisibleUserRole(ModelMap aModelMap) {

		List<BCnUserRole> availableUserRoleList = this.adminFacade.getVisibleUserRoleList();

		getJsonSerializer().fillConvertedList(aModelMap, availableUserRoleList);

	}

	/**
	 * Create a new user.
	 *
	 * @param aModelMap map with output data
	 * @param aNewUserITO a new user data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createUser(ModelMap aModelMap, @Valid BCcgdNewUserITO aNewUserITO, BindingResult aBindingResult) {
		BCcDataId dataId = this.adminFacade.createUser(aNewUserITO);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "id", dataId.getValue());
	}

	/**
	 * Delete user
	 *
	 * @param aModelMap map with output data
	 * @param aUserId identifier of the user
	 */
	@RequestMapping(value = "/deleteUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteUser(ModelMap aModelMap, @RequestParam(value = "userId") BCcDataId aUserId) {
		this.adminFacade.deleteUser(aUserId);
	}

	/**
	 * Modify user.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedUserITO user with modified data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateUser(ModelMap aModelMap, @Valid BCcgdChangedUserITO aChangedUserITO, BindingResult aBindingResult) {
		this.adminFacade.modifyUser(aChangedUserITO);
	}

	/**
	 * Merge users.
	 *
	 * @param aModelMap map with output data
	 * @param aSourceUserId ID of the user that is to be overridden
	 * @param aTargetUserId ID of the target
	 */
	@RequestMapping(value = "/mergeUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void mergeUsers(
			ModelMap aModelMap,
			@RequestParam(value = "sourceUserId") BCcDataId aSourceUserId,
			@RequestParam(value = "targetUserId") BCcDataId aTargetUserId) {

		adminFacade.mergeUsers(aSourceUserId, aTargetUserId);
	}

	/**
	 * Find users by search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUsers(ModelMap aModelMap, @RequestParam(value = "query", required = true) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = adminFacade.findUsers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/importArcadData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void importArcadData(ModelMap aModelMap) {
		String processId = this.adminFacade.getImportArcadDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/importSsoData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void importSsoData(ModelMap aModelMap) {
		String processId = this.adminFacade.getImportSsoDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportBkoData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void exportBkoData(ModelMap aModelMap) {
		String processId = this.adminFacade.getExportBkoDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/importEssorData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void importEssorData(ModelMap aModelMap) {
		String processId = this.adminFacade.getImportEssorDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportEssorCarBonusApplicationData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void exportEssorCarBonusApplicationData(ModelMap aModelMap) {
		String processId = this.adminFacade.getExportEssorCarBonusApplicationDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportEssorSpecialBonusData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void exportEssorSpecialBonusData(ModelMap aModelMap) {
		String processId = this.adminFacade.getExportEssorSpecialBonusDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportEssorAdvertisingSubsidyInitialPaymentData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void exportEssorAdvertisingSubsidyData(ModelMap aModelMap) {
		String processId = this.adminFacade.getExportEssorAdvertisingSubsidyInitialPaymentDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/exportEssorAdvertisingSubsidyAdditionalPaymentData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void exportEssorAdvertisingSubsidySurchargeData(ModelMap aModelMap) {
		String processId = this.adminFacade.getExportEssorAdvertisingSubsidyAdditionalPaymentDataAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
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

		BCiExternalSystemLogBrowseViewOTO externalSystemLogBrowseViewOTO = this.adminFacade.getEssorExportLogBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, externalSystemLogBrowseViewOTO);
	}

	/**
	 * Information for setting external system log browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalSystemLogBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalSystemLogBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnExternalSystemLogGridViewType viewType = BCnExternalSystemLogGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		adminFacade.modifyEssorExportLogGridConfiguration(viewType, configuration);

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

		String processId = this.adminFacade.getEssorExportLogBrowseExportAsyncProcess(aDataFilter);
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
	public void generateUserLoginStatisticsReport(ModelMap aModelMap, @RequestParam(value = "userRole") BCnUserRole aUserRole) {

		BCiUserLoginStatisticsConfigOTO userLoginStatisticsConfigOTO = adminFacade.getUserLoginStatisticsConfig(aUserRole);
		getJsonSerializer().fillConvertedBasicData(aModelMap, userLoginStatisticsConfigOTO);

	}

	/**
	 * Validate customer contract condition data
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractConditionImportDataITO contact frequency report filter ITO
	 */
	@RequestMapping(value = "/validateCustomerContractConditionData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateCustomerContractConditionData(
			ModelMap aModelMap,
			@Valid BCcgdCustomerContractConditionImportDataITO aCustomerContractConditionImportDataITO) {

		String processId = adminFacade.getCustomerContractConditionImportValidationReportAsyncProcess(aCustomerContractConditionImportDataITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Import customer contract condition data
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractConditionImportDataITO contact frequency report filter ITO
	 */
	@RequestMapping(value = "/importCustomerContractConditionData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void importCustomerContractConditionData(
			ModelMap aModelMap,
			@Valid BCcgdCustomerContractConditionImportDataITO aCustomerContractConditionImportDataITO) {

		adminFacade.importCustomerContractConditions(aCustomerContractConditionImportDataITO);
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
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerInterestBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerInterestBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerInterestGridViewType viewType = BCnCustomerInterestGridViewType.valueOf(aConfigCode);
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
	 * Read count of customer contract periods that need to be split.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractTypeId customer contract type ID
	 */
	@RequestMapping(value = "/readCustomerContractPeriodsToSplitCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractPeriodsToSplitCount(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractTypeId") BCcDataId aCustomerContractTypeId) {

		int periodCount = adminFacade.getCustomerContractPeriodsToSplitCount(aCustomerContractTypeId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "periodCount", periodCount);
	}

	/**
	 * Read count of customer contract periods that need to be split.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/splitCustomerContractPeriods" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void splitCustomerContractPeriods(ModelMap aModelMap) {
		adminFacade.splitCustomerContractPeriods(
				null,
				BCnCustomerContractPeriodSplitStrategyType.COPY_PREVIOUS_BETTER_MANUALLY_CHANGED_CONTRACT_CONDITIONS,
				null);
	}

	/**
	 * Read count of customer contract periods that need to be split.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractTypeId customer contract type Id
	 * @param aCustomerContractPeriodSplitStrategyType BCnCustomerContractPeriodSplitStrategyType
	 * @param aCarModelMapping car model mapping
	 */
	@RequestMapping(value = "/readSplitCustomerContractPeriodsAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void splitCustomerContractPeriodsAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractTypeId") BCcDataId aCustomerContractTypeId,
			@RequestParam(value = "customerContractPeriodSplitStrategyType") BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType,
			@RequestParam(value = "carModelMapping") String aCarModelMapping) {

		String processId = adminFacade.getSplitCustomerContractPeriodsAsyncProcess(
				aCustomerContractTypeId,
				aCustomerContractPeriodSplitStrategyType,
				aCarModelMapping);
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
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelSetBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelSetBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarModelSetGridViewType viewType = BCnCarModelSetGridViewType.valueOf(aConfigCode);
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
	 * car model set data excel export.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelSetConditionTemplateDataITO data for template generation
	 */
	@RequestMapping(value = "/generateCarModelSetConditionTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCarModelSetConditionTemplate(
			ModelMap aModelMap,
			@Valid BCcgdCarModelSetConditionTemplateDataITO aCarModelSetConditionTemplateDataITO) {

		String processId = carModelFacade.getCarModelSetConditionTemplateAsyncProcess(aCarModelSetConditionTemplateDataITO);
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
	 * @param aCarModelSetId car model set id
	 */
	@RequestMapping(value = "/readCarModelSetDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelSetDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "carModelSetId", required = false) BCcDataId aCarModelSetId) {

		BCiCarModelSetDetailOTO carModelSetDetailOTO = carModelFacade.getCarModelSetDetailForNew(aCarModelSetId);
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
	public void modifyCarModelSet(ModelMap aModelMap, @Valid BCcgdChangedCarModelSetITO aChangedCarModelSetITO, BindingResult aBindingResult) {
		carModelFacade.modifyCarModelSet(aChangedCarModelSetITO);
	}

	/**
	 * Gets available car model list
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern query strings
	 * @param aYear selected year
	 * @param aExcludedCarModelIdList excluded car model id list
	 */
	@RequestMapping(value = "/readAvailableCarModelList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = false) String aSearchPattern,
			@RequestParam(value = "year", required = false) Integer aYear,
			@RequestParam(value = "excludedCarModelIdList", required = false) List<BCcDataId> aExcludedCarModelIdList) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarModelList = carModelFacade.getAvailableCarModelList(
				aYear,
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
	 * @param aSearchPattern query strings
	 */
	@RequestMapping(value = "/readAvailableCarModelLineList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelLineList(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarLineList = carModelFacade.getAvailableCarLineList(aSearchPattern);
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
	public void readCarModelBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCarModelBrowseViewOTO carModelBrowseView = carModelFacade.getCarModelBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCarModelBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCarModelBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCarModelGridViewType viewType = BCnCarModelGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		carModelFacade.modifyCarModelGridConfiguration(viewType, configuration);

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
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = carModelFacade.getCarModelBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * car model Affected Lcdv Codes Report excel export.
	 *
	 * @param aModelMap map with output data
	 * @param aCarModelId car model id
	 */
	@RequestMapping(value = "/generateAffectedLcdvCodesReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateAffectedLcdvCodesReport(ModelMap aModelMap, @RequestParam(value = "carModelId") BCcDataId aCarModelId) {

		String processId = carModelFacade.getAffectedLcdvCodesReportAsyncProcess(aCarModelId);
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
	 */
	@RequestMapping(value = "/readCarModelDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelDetailForNew(ModelMap aModelMap, @RequestParam(value = "carModelId", required = false) BCcDataId aCarModelId) {

		BCiCarModelDetailOTO carModelDetailOTO = carModelFacade.getCarModelDetailForNew(aCarModelId);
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
			@RequestParam(value = "updateUsedCarModel", required = true) boolean aUpdateUsedCarModel,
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
	 * @param aCarLineId car line id
	 */
	@RequestMapping(value = "/readAvailableCarModelAttributeValueList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelAttributeValueList(
			ModelMap aModelMap,
			@RequestParam(value = "carModelAttributeType", required = true) BCnCarModelAttributeType aCarModelAttributeType,
			@RequestParam(value = "carLineId", required = false) BCcDataId aCarLineId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<String, String>> availableCarModelList = carModelFacade.getAvailableCarModelAttributeValueList(
				aCarModelAttributeType,
				aCarLineId,
				aSearchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, availableCarModelList);
	}

	/**
	 * Gets Available Customer Contract Type List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerContractTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerContractTypeList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableCustomerContractTypeList = carModelFacade.getAvailableCustomerContractTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerContractTypeList);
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

		List<BCiLocalizedEnumOTO> availableCarModelTypeListForFilter = carModelFacade.getAvailableCarModelTypeListForFilter();
		getJsonSerializer().fillConvertedList(aModelMap, availableCarModelTypeListForFilter);
	}

	/**
	 * Gets available year list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerContractConditionTemplateTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableCustomerContractConditionTemplateTypeList(
			ModelMap aModelMap) {

		List<BCnCustomerContractConditionTemplateType> list = carModelFacade.getAvailableCustomerContractConditionTemplateTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerContractConditionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractConditionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerContractConditionGridViewType viewType = BCnCustomerContractConditionGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		adminFacade.modifyCustomerContractConditionGridConfiguration(viewType, configuration);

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
	@RequestMapping(value = "/readCustomerContractConditionBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractConditionBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCustomerContractConditionBrowseViewOTO customerContractConditionBrowseView = this.adminFacade.getCustomerContractConditionBrowseView(
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractConditionBrowseView);
	}

	/**
	 * Find users by search pattern for customers performance overview.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter the data filter
	 * @param aBindingResult the binding result
	 */
	@RequestMapping(value = "/readCustomerContractConditionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractConditionBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = adminFacade.getCustomerContractConditionBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Downloading base conditions as excel file .
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractConditionId contract condition ID
	 */
	@RequestMapping(value = "/readCustomerContractConditionBrowseViewExportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractConditionBrowseViewExportAsyncProcess(
			ModelMap aModelMap, @RequestParam(value = "customerContractConditionId", required = true) BCcDataId aCustomerContractConditionId) {

		String processId = adminFacade.getCustomerContractConditionDataExportAsyncProcess(aCustomerContractConditionId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
}
