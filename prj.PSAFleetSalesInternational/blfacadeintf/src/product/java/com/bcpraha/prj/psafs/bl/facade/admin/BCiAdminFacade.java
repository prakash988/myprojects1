package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobITO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerInterestGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserKamDistrictKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserLoginStatisticsConfigOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCiAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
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
 * @date 22.10.2013 13:12:14
 */

@Validated
public interface BCiAdminFacade {

	/* User management */

	/**
	 * @return admin management permission OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiAdminManagementPermissionOTO getAdminViewsPermissionLevel();

	/**
	 * Gets browse view for the users
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the users
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserBrowseViewOTO getUserBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify user grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyUserGridConfiguration(
			@NotNull BCnUserGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getUserBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail of the user
	 *
	 * @param aUserId Identifier of the user
	 * @return user detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserDetailOTO getUserDetail(@NotNull BCcDataId aUserId);

	/**
	 * Modifies user data
	 *
	 * @param aChangedUserITO Changed user data
	 */
	void modifyUser(@NotNull @Valid @ValidTO BCiChangedUserITO aChangedUserITO);

	/**
	 * Finds users according to search pattern. At least three characters have to be entered. The
	 * method tries to find the user according to the first name or last name
	 *
	 * @param aSearchPattern Search pattern
	 * @return List of found users
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> findUsers(String aSearchPattern);

	/**
	 * Gets list of available sales areas for the mandant
	 *
	 * @param aMandant the mandant
	 * @param aUserRoleId user role id
	 * @return list of available sales areas for the mandant
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesAreaList(
			@NotNull BCnMandant aMandant,
			@NotNull BCcDataId aUserRoleId);

	/**
	 * Gets list of available kam districts
	 *
	 * @param aUserRoleId user role id
	 * @return list of available kam districts
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiUserKamDistrictKeyValueOTO> getAvailableKamDistrictList(@NotNull BCcDataId aUserRoleId);

	/* Customer interest management */

	/**
	 * Gets browse view for the customer interests
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the customer interests
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerInterestBrowseViewOTO getCustomerInterestBrowseView(@NotNull @Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify filter according to given view type.
	 *
	 * @param aViewType task view type
	 * @param aGridConfigurationOTO grid filter to be modified
	 * @return modified grid filter
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyCustomerInterestConfiguration(
			@NotNull BCnCustomerInterestGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfigurationOTO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getCustomerInterestBrowseExportAsyncProcess(@NotNull @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets detail of the customer interest
	 *
	 * @param aCustomerInterestId Identifier of the customer interest
	 * @return customer interest detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiCustomerInterestDetailOTO getCustomerInterestDetail(@NotNull BCcDataId aCustomerInterestId);

	/**
	 * Creates new customer interest
	 *
	 * @param aNewCustomerInterestITO Source data
	 * @return Identifier of new created customer interest
	 */
	@NotNull
	BCcDataId createCustomerInterest(@NotNull @Valid @ValidTO BCiNewCustomerInterestITO aNewCustomerInterestITO);

	/**
	 * Modifies customer interest data
	 *
	 * @param aChangedCustomerInterestITO Changed customer interest data
	 */
	void modifyCustomerInterest(@NotNull @Valid @ValidTO BCiChangedCustomerInterestITO aChangedCustomerInterestITO);

	/**
	 * Deletes customer interest
	 *
	 * @param aCustomerInterestId identifier of the customer interest
	 */
	void deleteCustomerInterest(@NotNull BCcDataId aCustomerInterestId);

	/**
	 * Gets the list of customer interest groups
	 *
	 * @param aCustomerInterestType The customer interest type
	 * @return the list of customer interest groups
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerInterestGroupList(@NotNull BCnCustomerInterestType aCustomerInterestType);

	/* External system */

	/**
	 * Gets available data export types for given external system
	 *
	 * @param aExternalSystemId The identifier of the external system
	 * @return available data export types for given external system
	 */
	@NotNull
	List<BCnExternalSystemDataExportType> getAvailableExternalSystemDataExportTypeList(@NotNull BCcDataId aExternalSystemId);

	/**
	 * Gets the first login date of any user of the provided user role
	 *
	 * @param aUserRole user role
	 * @return user login statistics config OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserLoginStatisticsConfigOTO getUserLoginStatisticsConfig(BCnUserRole aUserRole);

	/**
	 * @param aUserLoginStatisticsDataITO user login statistics data ITO
	 * @return process ID
	 */
	@NotNull
	@Valid
	@ValidTO
	String getUserLoginStatisticsReportAsyncProcess(@Valid @ValidTO BCiUserLoginStatisticsReportFilterITO aUserLoginStatisticsDataITO);

	/* Protocol commercial policy */

	/**
	 * @param aMandantId the mandant id
	 * @return process ID
	 */
	@NotNull
	String getExportProtocolCommercialPolicyDataAsyncProcess(@NotNull BCcDataId aMandantId);

	/**
	 * @param aMandantId the mandant id
	 * @param aDocumentId the document id
	 * @return process ID
	 */
	@NotNull
	String getImportProtocolCommercialPolicyDataAsyncProcess(@NotNull BCcDataId aMandantId, @NotNull BCcDataId aDocumentId);

	/**
	 * @return available mandant list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiMandantKeyValueOTO> getAvailableMandantListForProtocolCommercialPolicy();

	/* Quartz jobs */

	/**
	 * Gets quartz job browse view
	 *
	 * @return quartz job browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiQuartzJobBrowseViewOTO getQuartzJobBrowseView();

	/**
	 * Gets quartz job detail
	 *
	 * @param aQuartzJobId the identifier of the job
	 * @return job detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiQuartzJobDetailOTO getQuartzJobDetail(@NotNull BCcDataId aQuartzJobId);

	/**
	 * Modifies quartz job
	 *
	 * @param aQuartzJobITO quartz job ITO
	 */
	void modifyQuartJob(@NotNull @Valid @ValidTO BCiQuartzJobITO aQuartzJobITO);

	/**
	 * Executes quartz job
	 *
	 * @param aQuartzJobId the identifier of the job
	 */
	void executeQuartJob(@NotNull BCcDataId aQuartzJobId);

}