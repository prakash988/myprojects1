package com.bcpraha.prj.sdsc.pl.controller.admin;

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
import org.springframework.web.multipart.MultipartFile;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCcgdQuartzJobITO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobBrowseViewOTO;
import com.bcpraha.lib.quartz.bl.facade.to.job.BCiQuartzJobDetailOTO;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnMailingListGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnUserAccountGroupGridViewType;
import com.bcpraha.prj.sdsc.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.admin.BCiAdminFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCcgdAdministrationConsoleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCcgdUserAccountGroupCreationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.competition.BCiCustomWidgetConfigurationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportDataTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.pl.common.BCsControllerHelper;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescDataFilterITO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescExportDataFilterITO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p> Title: {@link BCcAdminJsonController} </p>
 *
 * <p> Description: Admin json controller </p>
 *
 * <p> Copyright: Copyright (c) 2017 Baader Computer </p>
 *
 * <p> Company: Baader Computer </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 15:33
 */

@Controller
@RequestMapping(value = "/admin")
public class BCcAdminJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiAdminFacade adminFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	// --------------------------------------------------------------------------------
	//  USER ACCOUNT GROUP LIST
	// --------------------------------------------------------------------------------

	/**
	 * Reads the the view configuration for the user account group list view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readUserAccountGroupListViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserAccountGroupListViewConfiguration(ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.USER_ACCOUNT_GROUP_LIST);

		adminFacade.modifyUserAccountGroupListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the user account group list browse view
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserAccountGroupListBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserAccountGroupListBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiUserAccountGroupBrowseViewOTO userAccountGroupBrowseViewOTO = adminFacade.getUserAccountGroupBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedObject(aModelMap, userAccountGroupBrowseViewOTO);
	}

	/**
	 * Reads the user account group list browse view
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserAccountGroupListBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserAccountGroupListBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = adminFacade.getUserAccountGroupBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);

	}

	/**
	 * Information for the user list grid-settings.
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readUserAccountGroupListBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserAccountGroupListBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnUserAccountGroupGridViewType viewType = BCnUserAccountGroupGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		adminFacade.modifyUserAccountGroupGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads available salesman List
	 *
	 * @param aModelMap model map
	 * @param aQuery - search pattern
	 * @param aActive - only active (boolean)
	 */
	@RequestMapping(value = "/readUserAccountGroupCreationAvailableSalesmanList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readUserAccountGroupCreationAvailableSalesmanList(
			ModelMap aModelMap,
			@RequestParam(value = "searchPattern", required = false) BCiAbstractFilterNode aQuery,
			@RequestParam(value = "active", required = false) Boolean aActive) {

		String searchPattern = BCsControllerHelper.decodeSearchPattern(aQuery);
		List<BCiKeyValueOTO<BCcDataId, String>> availableSalesmanList = adminFacade.getUserAccountGroupCreationAvailableSalesmanList(
				searchPattern,
				aActive);

		getJsonSerializer().fillConvertedList(aModelMap, availableSalesmanList);
	}

	/**
	 * Creates a user account group
	 *
	 * @param aModelMap model map
	 * @param aUserAccountGroupCreationDataITO new user account group
	 */
	@RequestMapping(value = "/createUserAccountGroup" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createUserAccountGroup(ModelMap aModelMap, BCcgdUserAccountGroupCreationDataITO aUserAccountGroupCreationDataITO) {

		String processId = adminFacade.getUserAccountCreationAsyncProcess(aUserAccountGroupCreationDataITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Deletes a user account group
	 *
	 * @param aModelMap model map
	 * @param aUserAccountGroupId user account group ID
	 */
	@RequestMapping(value = "/deleteUserAccountGroup" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteUserAccountGroup(
			ModelMap aModelMap,
			@RequestParam(value = "userAccountGroupId") BCcDataId aUserAccountGroupId) {

		String processId = adminFacade.getUserAccountDeletionAsyncProcess(aUserAccountGroupId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Reads the activity browse view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readAdministrationConsole" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAdminConsoleView(ModelMap aModelMap) {

		BCiAdministrationConsoleOTO administrationConsoleOTO = adminFacade.getAdministrationConsole();

		getJsonSerializer().fillConvertedBasicData(aModelMap, administrationConsoleOTO);
	}

	/**
	 * Perform administration console actions
	 *
	 * @param aModelMap model map
	 * @param aAdministrationConsoleITO input data
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/performAdministrationConsoleAction" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void performAdministrationConsoleAction(
			ModelMap aModelMap,
			@Valid BCcgdAdministrationConsoleITO aAdministrationConsoleITO, BindingResult aBindingResult) {

		String processId = adminFacade.getAdministrationConsoleActionPerformAsyncProcess(aAdministrationConsoleITO);

		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * enerates the data for the forum topic article report
	 *
	 * @param aModelMap model map
	 * @param aStartDate forum ID
	 * @param aEndDate change timestamp
	 */
	@RequestMapping(value = "/forumTopicArticleReportData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void toggleForumVisibility(
			ModelMap aModelMap,
			@RequestParam(value = "startDate") Date aStartDate,
			@RequestParam(value = "endDate") Date aEndDate) {

		BCiForumTopicArticleReportDataTO data = adminFacade.getForumTopicArticleReportData(aStartDate, aEndDate);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Generates the data for the forum topic article report
	 *
	 * @param aModelMap model map
	 * @param aStartDate forum ID
	 * @param aEndDate change timestamp
	 */
	@RequestMapping(value = "/generateForumTopicArticleReport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	@Deprecated
	public void readForumTopicReport(
			ModelMap aModelMap,
			@RequestParam(value = "startDate") Date aStartDate,
			@RequestParam(value = "endDate") Date aEndDate) {

		String processId = adminFacade.getForumTopicArticleReportAsyncProcess(null, aStartDate, aEndDate);

		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Reads the activity browse view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readWidgetPosition" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readWidgetPosition(
			ModelMap aModelMap) {

		throw new UnsupportedOperationException("The custom widget is no longer supported!");
	}

	/**
	 * modifies custom widget configuration including image
	 *
	 * @param aCustomWidgetConfigurationITO modified widget config
	 * @param aImage changed image
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/modifyCustomWidgetConfigurationWithImage" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCustomWidgetConfigurationWithImage(
			ModelMap aModelMap,
			@RequestParam(value = "image") MultipartFile aImage,
			@RequestParam(value = "customWidgetConfiguration") BCiCustomWidgetConfigurationITO aCustomWidgetConfigurationITO) {

		throw new UnsupportedOperationException("The custom widget is no longer supported!");
	}

	/**
	 * modifies custom widget configuration without image
	 *
	 * @param aCustomWidgetConfigurationITO modified widget config
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/modifyCustomWidgetConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCustomWidgetConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customWidgetConfiguration") BCiCustomWidgetConfigurationITO aCustomWidgetConfigurationITO) {

		throw new UnsupportedOperationException("The custom widget is no longer supported!");
	}

	/**
	 * Reads the available custom widget competition list
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readAvailableCustomWidgetCompetitionList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableCustomWidgetCompetitions(ModelMap aModelMap) {

		throw new UnsupportedOperationException("The custom widget is no longer supported!");
	}

	/* Community Notification Mailing List */

	/**
	 * Modifies the view configuration
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readCommunityNotificationMailingListViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCommunityNotificationMailingListViewConfiguration(ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.COMMUNITY_NOTIFICATION_MAILING_LIST);
		adminFacade.modifyCommunityNotificationMailingListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Gets mailing list browse view OTO
	 *
	 * @param aMailingListId mailing list id
	 * @param aDataFilter data filter
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readMailingListBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMailingListBrowseView(
			ModelMap aModelMap,
			@RequestParam("mailingListId") BCcDataId aMailingListId,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter) {
		BCiMailingListBrowseViewOTO mailingListBrowseViewOTO = adminFacade.getMailingListBrowseView(aMailingListId, aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mailingListBrowseViewOTO);
	}

	/**
	 * Modify grid configuration according to given view type.
	 *
	 * @param aModelMap model map
	 * @param aMailingListId mailing list id
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMailingListBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMailingListBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam("mailingListId") BCcDataId aMailingListId,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnMailingListGridViewType viewType = BCnMailingListGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		adminFacade.modifyMailingListGridConfiguration(aMailingListId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads the user account group list browse view
	 *
	 * @param aModelMap model map
	 * @param aMailingListId mailing list id
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMailingListBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readMailingListBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam("mailingListId") BCcDataId aMailingListId,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = adminFacade.getMailingListBrowseExportAsyncProcess(aMailingListId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);

	}

	/**
	 * Creates mailing list item
	 *
	 * @param aModelMap model map
	 * @param aMailingListId mailing list id
	 * @param aEmail email
	 */
	@RequestMapping(value = "/createMailingListItem" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createMailingListItem(
			ModelMap aModelMap,
			@RequestParam("mailingListId") BCcDataId aMailingListId,
			@RequestParam("email") String aEmail) {

		BCcDataId itemId = adminFacade.createMailingListItem(aMailingListId, aEmail);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, itemId);
	}

	/**
	 * Modifies the quartz job
	 *
	 * @param aModelMap model map
	 * @param aMailingListItemId mailing list item id
	 * @param aEmail email
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/modifyMailingListItem" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyMailingListItem(
			ModelMap aModelMap,
			@RequestParam("mailingListItemId") BCcDataId aMailingListItemId,
			@RequestParam("email") String aEmail,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		adminFacade.modifyMailingListItem(aMailingListItemId, aEmail, aChangeTimestamp);
	}

	/**
	 * Deletes mailing list item
	 *
	 * @param aModelMap model map
	 * @param aMailingListItemId mailing list item id
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteMailingListItem" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteMailingListItem(
			ModelMap aModelMap,
			@RequestParam(value = "mailingListItemId") BCcDataId aMailingListItemId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		adminFacade.deleteMailingListItem(aMailingListItemId, aChangeTimestamp);
	}

	/* Quartz job */

	/**
	 * Reads the the view configuration for the member list view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readQuartzJobViewConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readQuartzJobListViewConfiguration(ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.QUARTZ_JOB_LIST);
		adminFacade.modifyQuartzJobListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the quartz job browse view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readQuartzJobBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readQuartzJobBrowseView(
			ModelMap aModelMap) {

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
	public void readQuartzJobDetail(
			ModelMap aModelMap, @RequestParam("quartzJobId") BCcDataId aQuartzJobId) {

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
	 * Reads the quartz job detail
	 *
	 * @param aModelMap model map
	 * @param aQuartzJobId job id
	 */
	@RequestMapping(value = "/executeQuartzJob" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void executeQuartzJob(
			ModelMap aModelMap, @RequestParam("quartzJobId") BCcDataId aQuartzJobId) {

		adminFacade.executeQuartJob(aQuartzJobId);
	}
}
