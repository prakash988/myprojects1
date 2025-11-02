package com.bcpraha.prj.sdsc.bl.facade.admin;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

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
import com.bcpraha.prj.sdsc.bl.common.grid.BCnMailingListGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnUserAccountGroupGridViewType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupCreationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportDataTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;

/**
 * <p>
 * Title: {@link BCiAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 13:46
 */
@Validated
public interface BCiAdminFacade {

	/* Account group management */

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyUserAccountGroupListViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets account group browse view
	 *
	 * @param aDataFilter data filter
	 * @return browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserAccountGroupBrowseViewOTO getUserAccountGroupBrowseView(
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyUserAccountGroupGridConfiguration(
			@NotNull BCnUserAccountGroupGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getUserAccountGroupBrowseExportAsyncProcess(
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets async process for the user account group creation
	 *
	 * @param aUserAccountGroupCreationDataITO account group creation data
	 * @return process identifier.
	 */
	@NotNull
	String getUserAccountCreationAsyncProcess(@NotNull @Valid @ValidTO BCiUserAccountGroupCreationDataITO aUserAccountGroupCreationDataITO);

	/**
	 * Gets async process for the user account group deletion
	 *
	 * @param aUserAccountGroupId the account group identifier
	 * @return process identifier.
	 */
	@NotNull
	String getUserAccountDeletionAsyncProcess(@NotNull BCcDataId aUserAccountGroupId);

	/**
	 * Gets available salesman list for account group creation
	 *
	 * @param aSearchPattern the search pattern
	 * @param aActive active salesman
	 * @return salesman list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getUserAccountGroupCreationAvailableSalesmanList(String aSearchPattern, Boolean aActive);


	/* Administration console */

	/**
	 * @return Administration console
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiAdministrationConsoleOTO getAdministrationConsole();

	/**
	 * Performs selected administration console actions
	 *
	 * @param aAdministrationConsoleITO administration console ITO
	 * @return process id
	 */
	String getAdministrationConsoleActionPerformAsyncProcess(@NotNull @Valid @ValidTO BCiAdministrationConsoleITO aAdministrationConsoleITO);

	/* Forum topic article report */

	/**
	 * Generates  the forum topic article report.
	 *
	 * @param aDepartmentId department id
	 * @param aStartDate the start date
	 * @param aEndDate the end date
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getForumTopicArticleReport(
			BCcDataId aDepartmentId,
			@NotNull Date aStartDate,
			@NotNull Date aEndDate);

	/**
	 * Generates  the forum topic article report.
	 *
	 * @param aDepartmentId department id
	 * @param aStartDate the start date
	 * @param aEndDate the end date
	 * @return process identifier.
	 */
	@NotNull
	String getForumTopicArticleReportAsyncProcess(
			BCcDataId aDepartmentId,
			@NotNull Date aStartDate,
			@NotNull Date aEndDate);

	/**
	 * Generates the data for the forum topic article report. The report contains all articles with a
	 * creation/change date corresponding to the set filter rules.
	 *
	 * @param aStartDate the start date
	 * @param aEndDate the end date
	 * @return the report data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiForumTopicArticleReportDataTO getForumTopicArticleReportData(@NotNull Date aStartDate, @NotNull Date aEndDate);

	/* Mailing list */

	/**
	 * Modifies the view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyCommunityNotificationMailingListViewConfiguration(@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

	/**
	 * Gets mailing list browse view OTO
	 *
	 * @param aMailingListId mailing list id
	 * @param aDataFilter data filter
	 * @return mailing list browse view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMailingListBrowseViewOTO getMailingListBrowseView(
			@NotNull BCcDataId aMailingListId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aMailingListId mailing list id
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyMailingListGridConfiguration(
			@NotNull BCcDataId aMailingListId,
			@NotNull BCnMailingListGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aMailingListId mailing list id
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getMailingListBrowseExportAsyncProcess(@NotNull BCcDataId aMailingListId, @Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Creates mailing list item
	 *
	 * @param aMailingListId mailing list id
	 * @param aEmail email
	 * @return id of the new item
	 */
	BCcDataId createMailingListItem(
			@NotNull BCcDataId aMailingListId,
			@Size(max = BCcgTOConstraintMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_LENGTH) String aEmail);

	/**
	 * Modifies mailing list item
	 *
	 * @param aMailingListItemId mailing list item id
	 * @param aEmail email
	 * @param aChangeTimestamp change timestamp
	 */
	void modifyMailingListItem(
			@NotNull BCcDataId aMailingListItemId,
			@Size(max = BCcgTOConstraintMetadata.DSY_MAILING_LIST_ITEM_ENTITY.EMAIL_LENGTH) String aEmail,
			@NotNull Long aChangeTimestamp);

	/**
	 * Deletes mailing list item
	 *
	 * @param aMailingListItemId mailing list item id
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteMailingListItem(@NotNull BCcDataId aMailingListItemId, @NotNull Long aChangeTimestamp);


	/* Quartz jobs */

	/**
	 * Modifies the quartz job list view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyQuartzJobListViewConfiguration(
			@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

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
