package com.bcpraha.prj.psafs.pl.controller.task;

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
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnTaskGridViewType;
import com.bcpraha.prj.psafs.bl.common.to.task.BCiTaskItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.task.BCiTaskFacade;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdChangedTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdNewTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewOTO;
import com.bcpraha.prj.psafs.pl.to.dashboard.BCcgdPortletCountCodeOTO;
import com.bcpraha.prj.psafs.pl.to.dashboard.BCigdPortletCountCodeOTO;
import com.bcpraha.prj.psafs.pl.to.dashboard.task.BCcgdTaskPortletDataOTO;
import com.bcpraha.prj.psafs.pl.to.dashboard.task.BCigdTaskPortletDataOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.task.BCcgdTaskBrowseDataListOTO;
import com.bcpraha.prj.psafs.pl.to.task.BCigdTaskBrowseDataListOTO;

/**
 * <p>
 * Title: {@link BCcTaskJsonController}
 * </p>
 * <p>
 * Description: Task-specific controller handlers.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 584 $
 * @date 3.2.2013 23:51:50
 */
@Controller
@RequestMapping(value = "/task")
public class BCcTaskJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiTaskFacade taskFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

//	/* DEALER TASKS */
//
//	/**
//	 * Read task list of dealer.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aDataFilter filter with given fields
//	 * @param aBindingResult result of the validation process
//	 * @param aDealerId dealer ID narrows the scope of tasks
//	 * @param aTaskId task ID aims which configuration is used (based on a task position with respect
//	 *        to the filter)
//	 * @throws Exception exception
//	 */
//	@RequestMapping(value = "/readDealerTaskList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readDealerTaskList(
//			ModelMap aModelMap,
//			@Valid BCcgdLdscDataFilterITO aDataFilter,
//			BindingResult aBindingResult,
//			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId,
//			@RequestParam(value = "taskId", required = false) BCcDataId aTaskId) throws Exception {
//
//		// result object with default values for task position
//		int page = -1;
//		int rowIndex = -1;
//
//		/* GET TASK POSITION */
//
//		// if a task is passed, we need to detect a position
//		if (aTaskId != null) {
//			// find task position by given filter
//			BCiRecordPositionInResultSetOTO taskPosition = taskFacade.getTaskPositionByFilter(aDealerId, null, aTaskId, aDataFilter);
//			if (taskPosition.getIsRecordFound()) {
//				aDataFilter.setStartIndex((taskPosition.getPage() - 1) * aDataFilter.getRecordCount());
//				page = taskPosition.getPage();
//				rowIndex = taskPosition.getRowIndex();
//			}
//		}
//
//		/* BUILD RESULT */
//
//		BCiTaskBrowseViewOTO taskBrowseView = taskFacade.getTaskBrowseView(aDealerId, null, aDataFilter);
//		BCigdDealerTaskBrowseDataListOTO<BCiTaskItemOTO> dataListOTO = new BCcgdDealerTaskBrowseDataListOTO<BCiTaskItemOTO>();
//		dataListOTO.setPage(page);
//		dataListOTO.setRowIndex(rowIndex);
//		dataListOTO.setData(taskBrowseView.getTaskBrowseData().getData());
//		dataListOTO.setTotalCount(taskBrowseView.getTaskBrowseData().getTotalCount());
//		dataListOTO.setTaskCreationPermissionLevel(taskBrowseView.getTaskCreationPermissionLevel());
//
//		getJsonSerializer().fillConvertedObjectFields(aModelMap, dataListOTO);
//	}

//	/**
//	 * Information for setting dealer task grid.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aDataFilter filter with given fields
//	 * @param aBindingResult result of the validation process
//	 * @param aDealerId dealer ID narrows the scope of tasks
//	 * @param aTaskId task ID aims which configuration is used (based on a task position with respect
//	 *        to the filter)
//	 * @throws Exception exception
//	 */
//	@RequestMapping(value = "/readDealerTaskListDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readDealerTaskListDefaultGridConfiguration(
//			ModelMap aModelMap,
//			@Valid BCcgdLdscDataFilterITO aDataFilter,
//			BindingResult aBindingResult,
//			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId,
//			@RequestParam(value = "taskId", required = false) BCcDataId aTaskId) throws Exception {
//
//		/* LOAD CONFIGURATION */
//
//		BCigdGridConfigurationOTO configuration = (BCigdGridConfigurationOTO) this.configurationManager.loadConfigurationAndFilterSeparately(
//				BCnGridLocation.TASK_GRID,
//				BCnTaskGridViewType.DEALER.getProgramCode(),
//				new BCiFilterCallback<BCnTaskGridViewType>() {
//
//					@Override
//					public BCiAbstractFilterNode modifyFilter(BCnTaskGridViewType aViewType, BCiAbstractFilterNode aFilter) {
//						return taskFacade.modifyTaskFilter(aViewType, aFilter, null);
//					}
//
//				});
//
//		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
//
//		/* CHECK TASK */
//
//		// if a task is passed, we need to detect a position
//		if (aTaskId != null) {
//			BCiRecordPositionInResultSetOTO taskPosition = taskFacade.getTaskPositionByFilter(
//					aDealerId,
//					null,
//					aTaskId,
//					BCsGridUtils.convert2DataFilterITO(mergedConfiguration));
//			if (!taskPosition.getIsRecordFound()) {
//				configuration.setSimpleCriteria(null);
//				configuration.setAdvancedCriteria(null);
//			}
//		}
//
//		getJsonSerializer().fillConvertedBasicData(aModelMap, configuration);
//	};

//	/**
//	 * Read dealer task data export.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aDataFilter filter with given fields
//	 * @param aBindingResult result of the validation process
//	 * @param aDealerId dealer ID narrows the scope of tasks
//	 * @throws Exception exception
//	 */
//	@RequestMapping(value = "/readDealerTaskListExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readDealerTaskListExport(
//			ModelMap aModelMap,
//			@Valid BCcgdLdscExportDataFilterITO aDataFilter,
//			BindingResult aBindingResult,
//			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId) throws Exception {
//
//		String processId = this.taskFacade.getTaskBrowseExportAsyncProcess(aDealerId, null, aDataFilter);
//		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
//	}

//	/* CONTACT TASKS */
//
//	/**
//	 * Read task list of dealer for contact.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aDataFilter filter with given fields
//	 * @param aBindingResult result of the validation process
//	 * @param aDealerId dealer ID narrows the scope of tasks
//	 * @throws Exception exception
//	 */
//	@RequestMapping(value = "/readContactTaskList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readContactTaskList(
//			ModelMap aModelMap,
//			@Valid BCcgdLdscDataFilterITO aDataFilter,
//			BindingResult aBindingResult,
//			@RequestParam(value = "dealerId") BCcDataId aDealerId) throws Exception {
//
//		if(aDealerId == null) {
//			throw new BCxInvalidDataException("DealerId is not specified.");
//		}
//
//		/* BUILD RESULT */
//		BCiTaskBrowseViewOTO taskBrowseView = taskFacade.getTaskBrowseView(aDealerId, null, aDataFilter);
//		BCigdTaskBrowseDataListOTO<BCiTaskItemOTO> dataListOTO = new BCcgdTaskBrowseDataListOTO<BCiTaskItemOTO>();
//		dataListOTO.setData(taskBrowseView.getTaskBrowseData().getData());
//		dataListOTO.setTotalCount(taskBrowseView.getTaskBrowseData().getTotalCount());
//		dataListOTO.setTaskCreationPermissionLevel(taskBrowseView.getTaskCreationPermissionLevel());
//
//		getJsonSerializer().fillConvertedObjectFields(aModelMap, dataListOTO);
//	}
//
//	/**
//	 * Information for setting contact task grid.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aDataFilter filter with given fields
//	 * @param aBindingResult result of the validation process
//	 * @throws Exception exception
//	 */
//	@RequestMapping(value = "/readContactTaskListDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readContactTaskListDefaultGridConfiguration(
//			ModelMap aModelMap,
//			@Valid BCcgdLdscDataFilterITO aDataFilter,
//			BindingResult aBindingResult) throws Exception {
//
//		/* LOAD CONFIGURATION */
//
//		BCigdGridConfigurationOTO configuration = (BCigdGridConfigurationOTO) this.configurationManager.loadConfigurationAndFilterSeparately(
//				BCnGridLocation.TASK_GRID,
//				BCnTaskGridViewType.CONTACT.getProgramCode(),
//				new BCiFilterCallback<BCnTaskGridViewType>() {
//
//					@Override
//					public BCiAbstractFilterNode modifyFilter(BCnTaskGridViewType aViewType, BCiAbstractFilterNode aFilter) {
//						return taskFacade.modifyTaskFilter(aViewType, aFilter, null);
//					}
//
//				});
//
//		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
//		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
//	};
//
//	/**
//	 * Read contact task data export.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aDataFilter filter with given fields
//	 * @param aBindingResult result of the validation process
//	 * @param aDealerId dealer ID narrows the scope of tasks
//	 * @throws Exception exception
//	 */
//	@RequestMapping(value = "/readContactTaskListExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readContactTaskListExport(
//			ModelMap aModelMap,
//			@Valid BCcgdLdscExportDataFilterITO aDataFilter,
//			BindingResult aBindingResult,
//			@RequestParam(value = "dealerId") BCcDataId aDealerId) throws Exception {
//
//		String processId = this.taskFacade.getTaskBrowseExportAsyncProcess(aDealerId, null, aDataFilter);
//		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
//	}

	/* SINGLE TASKS */

	/**
	 * Read task browse.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aResponsibleUserName responsible user name for filter condition
	 */
	@RequestMapping(value = "/readTaskBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readTaskBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult,
			@RequestParam(value = "responsibleUserName", required = false) final String aResponsibleUserName) {

		BCiTaskBrowseViewOTO taskBrowseView = taskFacade.getTaskBrowseView(null, aDataFilter);
		BCigdTaskBrowseDataListOTO<BCiTaskItemOTO> dataListOTO = new BCcgdTaskBrowseDataListOTO<>();
		dataListOTO.setData(taskBrowseView.getTaskBrowseData().getData());
		dataListOTO.setTotalCount(taskBrowseView.getTaskBrowseData().getTotalCount());
		dataListOTO.setTaskCreationPermissionLevel(taskBrowseView.getTaskCreationPermissionLevel());
		dataListOTO.setTaskListExportPermissionLevel(taskBrowseView.getTaskListExportPermissionLevel());

		getJsonSerializer().fillConvertedObjectFields(aModelMap, dataListOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aResponsibleUserName responsible user name for filter condition
	 */
	@RequestMapping(value = "/readTaskBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readTaskBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult,
			@RequestParam(value = "responsibleUserName", required = false) final String aResponsibleUserName) {

		BCnTaskGridViewType viewType = BCnTaskGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		taskFacade.modifyTaskFilter(viewType, configuration.getSimpleCriteria(), aResponsibleUserName);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read task data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTaskBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readTaskBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = this.taskFacade.getTaskBrowseExportAsyncProcess(null, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Information for task portlet.
	 *
	 * @param aModelMap map with output data
	 * @param aUserId identifier of the user
	 */
	@RequestMapping(value = "/readTaskPortletData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readTaskPortletData(ModelMap aModelMap, @RequestParam(value = "userId", required = false) BCcDataId aUserId) {

		BCiTaskOverviewOTO userTaskOverviewTO = taskFacade.getUserTaskOverview(aUserId);
		BCiTaskOverviewItemOTO totalTaskOverviewItemTO = userTaskOverviewTO.getTotalTasks();
		BCiTaskOverviewItemOTO greenTaskOverviewItemTO = userTaskOverviewTO.getGreenTasks();
		BCiTaskOverviewItemOTO yellowTaskOverviewItemTO = userTaskOverviewTO.getYellowTasks();
		BCiTaskOverviewItemOTO redTaskOverviewItemTO = userTaskOverviewTO.getRedTasks();
		BCnPermissionLevel taskOverviewForOtherUsersPermissionLevel = userTaskOverviewTO.getTaskOverviewForOtherUsersPermissionLevel();

		BCigdTaskPortletDataOTO<BCnTaskGridViewType> portletData = new BCcgdTaskPortletDataOTO<>();

		BCigdPortletCountCodeOTO<BCnTaskGridViewType> allCountCode = new BCcgdPortletCountCodeOTO<>();
		allCountCode.setCount(totalTaskOverviewItemTO.getTaskCount());
		allCountCode.setGridConfigCode(totalTaskOverviewItemTO.getTaskGridViewType());
		portletData.setAllTasks(allCountCode);

		BCigdPortletCountCodeOTO<BCnTaskGridViewType> redCountCode = new BCcgdPortletCountCodeOTO<>();
		redCountCode.setCount(redTaskOverviewItemTO.getTaskCount());
		redCountCode.setGridConfigCode(redTaskOverviewItemTO.getTaskGridViewType());
		portletData.setRedTasks(redCountCode);

		BCigdPortletCountCodeOTO<BCnTaskGridViewType> yellowCountCode = new BCcgdPortletCountCodeOTO<>();
		yellowCountCode.setCount(yellowTaskOverviewItemTO.getTaskCount());
		yellowCountCode.setGridConfigCode(yellowTaskOverviewItemTO.getTaskGridViewType());
		portletData.setYellowTasks(yellowCountCode);

		BCigdPortletCountCodeOTO<BCnTaskGridViewType> greenCountCode = new BCcgdPortletCountCodeOTO<>();
		greenCountCode.setCount(greenTaskOverviewItemTO.getTaskCount());
		greenCountCode.setGridConfigCode(greenTaskOverviewItemTO.getTaskGridViewType());
		portletData.setGreenTasks(greenCountCode);

		portletData.setTaskOverviewForOtherUsersPermissionLevel(taskOverviewForOtherUsersPermissionLevel);

		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}

	/**
	 * Get task detail data.
	 *
	 * @param aModelMap map with output data
	 * @param aDataId data ID identifying a required task
	 */
	@RequestMapping(value = "/readTaskDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readTaskDetail(ModelMap aModelMap, @RequestParam("dataId") BCcDataId aDataId) {
		BCiTaskDetailOTO taskDetail = taskFacade.getTaskDetail(aDataId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, taskDetail);
	}

	/**
	 * Get available task categories.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readTaskCategories" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readTaskCategories(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> categoryList = taskFacade.getAvailableTaskCategoryList();
		getJsonSerializer().fillConvertedList(aModelMap, categoryList);
	}

	/**
	 * Modify an actual task.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedTask data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateTask" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateTask(ModelMap aModelMap, @Valid BCcgdChangedTaskITO aChangedTask, BindingResult aBindingResult) {
		taskFacade.modifyTask(aChangedTask);
	}

	/**
	 * Create a new task.
	 *
	 * @param aModelMap map with output data
	 * @param aNewTask data to be created
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createTask" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createTask(ModelMap aModelMap, @Valid BCcgdNewTaskITO aNewTask, BindingResult aBindingResult) {
		BCcDataId dataId = taskFacade.createTask(aNewTask);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "id", dataId.getValue());
	}

	/**
	 * Delete a task.
	 *
	 * @param aModelMap map with output data
	 * @param aTaskId task to delete
	 */
	@RequestMapping(value = "/deleteTask" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteTask(ModelMap aModelMap, @RequestParam("taskId") BCcDataId aTaskId) {
		taskFacade.deleteTask(aTaskId);
	}

	/**
	 * Get task detail template for a new task.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId dealer ID to get a template in his context
	 */
	@RequestMapping(value = "/readNewTaskTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readNewTaskTemplate(ModelMap aModelMap, @RequestParam(value = "dealerId", required = false) BCcDataId aDealerId) {
		BCiTaskDetailOTO detailForNewTask = taskFacade.getTaskDetailForNewTask(aDealerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detailForNewTask);
	}

}
