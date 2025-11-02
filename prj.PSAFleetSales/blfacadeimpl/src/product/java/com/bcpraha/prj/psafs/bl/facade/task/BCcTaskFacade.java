package com.bcpraha.prj.psafs.bl.facade.task;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.grid.BCnTaskGridViewType;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.task.BCiTaskItemOTO;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdTaskBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdTaskDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdTaskHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdTaskOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdTaskOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCcgdTaskStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiChangedTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiNewTaskITO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdTaskOverviewOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.task.BCiTaskDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskDocumentHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskHistoryEO;

/**
 * <p>
 * Title: {@link BCcTaskFacade}
 * </p>
 * <p>
 * Description: Task facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 4.2.2013 11:15:54
 * @version $Rev$
 */

@Service
public class BCcTaskFacade extends BCcCommonFacade implements BCiTaskFacade {

	private static final String TASK_ID_PARAM_NAME = "aTaskId";

	@Autowired
	private BCiTaskSecurityResolver taskSecurityResolver;

	@Autowired
	private BCcTaskTOHelper taskTOHelper;

	// @Autowired
	// private BCiTaskCoreService taskCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.VIEW_TASK_LIST)
	public BCiRecordPositionInResultSetOTO getTaskPositionByFilter(
			BCcDataId aDealerId,
			BCcDataId aTaskId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiRecordPositionInResultSetOTO recordPositionByFilterOTO = daoManager.getTaskDAO().getTaskPositionByFilter(
				sessionUser.getCurrentMandantId(),
				aDealerId,
				aTaskId,
				aDataFilter);

		return recordPositionByFilterOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.VIEW_TASK_LIST)
	public BCiTaskBrowseViewOTO getTaskBrowseView(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiBaseDataListOTO<BCiTaskItemOTO> taskBrowseData = daoManager.getTaskDAO().getTaskBrowseData(
				sessionUser.getCurrentMandantId(),
				aDealerId,
				aDataFilter);

		BCnPermissionLevel taskCreationPermissionLevel = taskSecurityResolver.resolveTaskCreationPermissionLevel(sessionUser);
		BCnPermissionLevel taskListExportPermissionLevel = taskSecurityResolver.resolveTaskListExportPermissionLevel(sessionUser);

		BCiTaskBrowseViewOTO taskBrowseViewOTO = taskTOHelper.fillTaskBrowseViewOTO(
				new BCcgdTaskBrowseViewOTO(),
				taskBrowseData,
				taskCreationPermissionLevel,
				taskListExportPermissionLevel);

		return taskBrowseViewOTO;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.EXPORT_TASK_LIST)
	public String getTaskBrowseExportAsyncProcess(final BCcDataId aDealerId, final BCiExportDataFilterITO<?> aFilter) {
		String pId = this.getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createTaskBrowseExport(aDealerId, aFilter, aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.EXPORT_TASK_LIST)
	public BCcDataId getTaskBrowseExport(BCcDataId aDealerId, BCiExportDataFilterITO<?> aFilter) {
		return createTaskBrowseExport(aDealerId, aFilter, null);
	}

	/**
	 * Task browse data resolver.
	 */
	private BCcDataId createTaskBrowseExport(
			final BCcDataId aDealerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiTaskDAO taskDAO = getDaoManager().getTaskDAO();
		final BCcDataId mandantId = getSessionUser().getCurrentMandantId();

		BCcDataId exportDocId = this.getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return taskDAO.getTaskBrowseData(mandantId, aDealerId, aFilter).getData();
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return 0L;
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.VIEW_TASK_LIST)
	public BCiAbstractFilterNode modifyTaskFilter(
			BCnTaskGridViewType aViewType,
			BCiAbstractFilterNode aGridFilter,
			String aResponsibleUserName) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

		boolean addResponsibleUserField = true;
		boolean addUnresolvedField = false;

		switch (aViewType) {
		case DEALER:
			addResponsibleUserField = false;
		case ALL:
			addUnresolvedField = true;
			break;
		case GREEN:
			BCcFilterBinaryCondition<BCnTaskTrafficLight> tlGreenCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.TASK_TASK_ITEM_OTO.TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					BCnTaskTrafficLight.GREEN);
			logicalNode.getChildList().add(tlGreenCondition);
			break;
		case YELLOW:
			BCcFilterBinaryCondition<BCnTaskTrafficLight> tlYellowCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.TASK_TASK_ITEM_OTO.TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					BCnTaskTrafficLight.YELLOW);
			logicalNode.getChildList().add(tlYellowCondition);
			break;
		case RED:
			BCcFilterBinaryCondition<BCnTaskTrafficLight> tlRedCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.TASK_TASK_ITEM_OTO.TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					BCnTaskTrafficLight.RED);
			logicalNode.getChildList().add(tlRedCondition);
			break;
		default:
			break;
		}

		if (addResponsibleUserField) {
			BCcFilterBinaryCondition<String> responsibleCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.TASK_TASK_ITEM_OTO.RESPONSIBLE_USER_NAME,
					BCnComparisonOperator.STARTS_WITH,
					StringUtils.isEmpty(aResponsibleUserName) ? getSessionUser().getUserDisplayName() : aResponsibleUserName);
			logicalNode.getChildList().add(responsibleCondition);
		}

		if (addUnresolvedField) {
			BCcFilterBinaryCondition<BCnTaskTrafficLight> tlUnresolvedCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.TASK_TASK_ITEM_OTO.TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					BCnTaskTrafficLight.UNRESOLVED);
			logicalNode.getChildList().add(tlUnresolvedCondition);
		}

		return aGridFilter;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.VIEW_TASK_OVERVIEW)
	public BCiTaskOverviewOTO getUserTaskOverview(BCcDataId aResponsibleUserId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiTaskDAO taskDAO = daoManager.getTaskDAO();

		BCcDataId responsibleUserId = aResponsibleUserId == null ? sessionUser.getUserId() : aResponsibleUserId;

		BCnPermissionLevel taskOverviewForOtherUsersPermissionLevel = taskSecurityResolver.resolveTaskOverviewForOtherUsersPermissionLevel(sessionUser);
		if (!BCsObjectUtils.objectsEqual(responsibleUserId, sessionUser.getUserId())
				&& !BCnPermissionLevel.ENABLED.equals(taskOverviewForOtherUsersPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to see tasks of another user!");
		}

		Map<BCnTaskTrafficLight, Integer> taskOverviewMap = taskDAO.getTaskOverviewMap(sessionUser.getCurrentMandantId(), responsibleUserId);

		int totalTaskCount = 0;

		Integer taskCount = taskOverviewMap.get(BCnTaskTrafficLight.GREEN);
		totalTaskCount = totalTaskCount + (taskCount == null ? 0 : taskCount);
		BCiTaskOverviewItemOTO greenTaskOverviewItemOTO = taskTOHelper.fillTaskOverviewItemOTO(
				new BCcgdTaskOverviewItemOTO(),
				BCnTaskTrafficLight.GREEN,
				taskCount,
				BCnTaskGridViewType.GREEN);

		taskCount = taskOverviewMap.get(BCnTaskTrafficLight.YELLOW);
		totalTaskCount = totalTaskCount + (taskCount == null ? 0 : taskCount);
		BCiTaskOverviewItemOTO yellowTaskOverviewItemOTO = taskTOHelper.fillTaskOverviewItemOTO(
				new BCcgdTaskOverviewItemOTO(),
				BCnTaskTrafficLight.YELLOW,
				taskCount,
				BCnTaskGridViewType.YELLOW);

		taskCount = taskOverviewMap.get(BCnTaskTrafficLight.RED);
		totalTaskCount = totalTaskCount + (taskCount == null ? 0 : taskCount);
		BCiTaskOverviewItemOTO redTaskOverviewItemOTO = taskTOHelper.fillTaskOverviewItemOTO(
				new BCcgdTaskOverviewItemOTO(),
				BCnTaskTrafficLight.RED,
				taskCount,
				BCnTaskGridViewType.RED);

		BCiTaskOverviewItemOTO totalTaskOverviewItemOTO = taskTOHelper.fillTaskOverviewItemOTO(
				new BCcgdTaskOverviewItemOTO(),
				null,
				totalTaskCount,
				BCnTaskGridViewType.ALL);

		BCigdTaskOverviewOTO taskOverviewOTO = taskTOHelper.fillTaskOverviewOTO(
				new BCcgdTaskOverviewOTO(),
				totalTaskOverviewItemOTO,
				greenTaskOverviewItemOTO,
				yellowTaskOverviewItemOTO,
				redTaskOverviewItemOTO,
				taskOverviewForOtherUsersPermissionLevel);

		return taskOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.VIEW_TASK, paramName = TASK_ID_PARAM_NAME)
	public BCiTaskDetailOTO getTaskDetail(BCcDataId aTaskId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiTaskDAO taskDAO = daoManager.getTaskDAO();

		BCcTaskEO taskEO = taskDAO.getTask(aTaskId, LockMode.NONE);
		BCcTaskHistoryEO lastTaskHistoryEO = taskEO.getLastTaskHistory();
		Collection<BCcTaskHistoryEO> taskHistoryCollection = taskEO.getTaskHistoryCollection();

		List<BCiTaskHistoryItemOTO> taskHistoryList = new ArrayList<>(taskHistoryCollection.size());
		for (BCcTaskHistoryEO taskHistoryEO : taskHistoryCollection) {
			BCiTaskHistoryItemOTO taskHistoryItemOTO = taskTOHelper.fillTaskHistoryItemOTO(new BCcgdTaskHistoryItemOTO(), taskHistoryEO);
			taskHistoryList.add(taskHistoryItemOTO);
		}

		BCnPermissionLevel taskModificationPermissionLevel = taskSecurityResolver.resolveTaskModificationPermissionLevel(
				sessionUser,
				aTaskId);
		BCnPermissionLevel taskDeletionPermissionLevel = taskSecurityResolver.resolveTaskDeletionPermissionLevel(sessionUser, aTaskId);
		BCnPermissionLevel dealerModificationPermissionLevel = taskSecurityResolver.resolveTaskDealerModificationPermissionLevel(
				sessionUser,
				aTaskId);
		BCnPermissionLevel taskCategoryModificationPermissionLevel = taskSecurityResolver.resolveTaskCategoryModificationPermissionLevel(
				sessionUser,
				aTaskId);
		BCnPermissionLevel deadlineModificationPermissionLevel = taskSecurityResolver.resolveTaskDeadlineModificationPermissionLevel(
				sessionUser,
				aTaskId);
		BCnPermissionLevel stateModificationPermissionLevel = taskSecurityResolver.resolveTaskStateModificationPermissionLevel(
				sessionUser,
				aTaskId);
		BCnPermissionLevel descriptionModificationPermissionLevel = taskSecurityResolver.resolveTaskDescriptionModificationPermissionLevel(
				sessionUser,
				aTaskId);

		boolean taskCreator = BCsObjectUtils.objectsEqual(sessionUser.getUserId(), taskEO.getTaskCreatedBy().getUserId());

		BCiTaskStateOTO[] availableStates = resolveAvailableTaskStates(
				lastTaskHistoryEO.getState(),
				stateModificationPermissionLevel,
				taskCreator);
		BCnTaskState stateForModification = resolveTaskStateForModification(
				lastTaskHistoryEO.getState(),
				stateModificationPermissionLevel,
				taskCreator);

		Date minimalDeadline = resolveMinimalDeadline(sessionUser, taskEO);

		BCiTaskDetailOTO taskDetailOTO = taskTOHelper.fillTaskDetailOTO(
				new BCcgdTaskDetailOTO(),
				taskEO,
				taskHistoryList,
				taskModificationPermissionLevel,
				taskDeletionPermissionLevel,
				dealerModificationPermissionLevel,
				taskCategoryModificationPermissionLevel,
				deadlineModificationPermissionLevel,
				descriptionModificationPermissionLevel,
				availableStates,
				stateForModification,
				minimalDeadline);

		return taskDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.CREATE_TASK)
	public BCiTaskDetailOTO getTaskDetailForNewTask(BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcDealerEO dealerEO;
		if (aDealerId == null) {
			dealerEO = null;
		}
		else {
			dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
		}
		BCnTaskState taskState = BCnTaskState.OPEN;

		BCnPermissionLevel taskModificationPermissionLevel = taskSecurityResolver.resolveTaskCreationPermissionLevel(sessionUser);
		BCnPermissionLevel taskDeletionPermissionLevel = BCnPermissionLevel.DISABLED;
		BCnPermissionLevel dealerModificationPermissionLevel;
		if (aDealerId == null) {
			dealerModificationPermissionLevel = taskModificationPermissionLevel;
		}
		else {
			dealerModificationPermissionLevel = BCnPermissionLevel.DISABLED;
		}

		BCnPermissionLevel stateModificationPermissionLevel = BCnPermissionLevel.DISABLED;

		BCiTaskStateOTO[] availableStates = resolveAvailableTaskStates(taskState, stateModificationPermissionLevel, true);

		Date minimalDeadline = resolveMinimalDeadline(sessionUser, null);

		BCiTaskDetailOTO taskDetailOTO = taskTOHelper.fillTaskDetailOTOForNewTask(
				new BCcgdTaskDetailOTO(),
				dealerEO,
				userEO,
				taskState,
				taskModificationPermissionLevel,
				taskDeletionPermissionLevel,
				dealerModificationPermissionLevel,
				taskModificationPermissionLevel,
				taskModificationPermissionLevel,
				taskModificationPermissionLevel,
				availableStates,
				minimalDeadline);

		return taskDetailOTO;
	}

	/**
	 * Resolves array of available task states
	 * 
	 * @param aState Task state
	 * @param aStateModificationPermissionLevel Permission level for modification of the state field
	 * @param aTaskCreator Indicates whether the data are prepared for the task creator
	 * @return available task states
	 */
	private BCiTaskStateOTO[] resolveAvailableTaskStates(
			BCnTaskState aState,
			BCnPermissionLevel aStateModificationPermissionLevel,
			boolean aTaskCreator) {

		BCnTaskState[] values = BCnTaskState.values();

		BCiTaskStateOTO[] taskStates = new BCiTaskStateOTO[values.length];
		for (int i = 0; i < values.length; i++) {
			BCnTaskState state = values[i];
			BCnPermissionLevel permissionLevel = aStateModificationPermissionLevel;

			if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				if (BCnTaskState.OPEN.equals(state)) {
					if (!aTaskCreator || (!BCnTaskState.OPEN.equals(aState))) {
						permissionLevel = BCnPermissionLevel.DISABLED;
					}
				}
				else if (BCnTaskState.CANCELED.equals(state)) {
					if (!aTaskCreator) {
						permissionLevel = BCnPermissionLevel.DISABLED;
					}
				}
			}

			taskStates[i] = taskTOHelper.fillTaskStateOTO(new BCcgdTaskStateOTO(), state, permissionLevel);
		}

		return taskStates;
	}

	/**
	 * Resolves predefined task state value for modification
	 * 
	 * @param aState Task state
	 * @param aStateModificationPermissionLevel Permission level for modification of the state field
	 * @param aTaskCreator Indicates whether the data are prepared for the task creator
	 * @return predefined task state value for modification
	 */
	private BCnTaskState resolveTaskStateForModification(
			BCnTaskState aState,
			BCnPermissionLevel aStateModificationPermissionLevel,
			boolean aTaskCreator) {

		if (BCnPermissionLevel.DISABLED.equals(aStateModificationPermissionLevel)) {
			return aState;
		}

		if (aTaskCreator) {
			return aState;
		}
		else {
			if (BCnTaskState.OPEN.equals(aState)) {
				return BCnTaskState.IN_PROGRESS;
			}

			return aState;
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.CREATE_TASK)
	public BCcDataId createTask(BCiNewTaskITO aNewTaskITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiTaskDAO taskDAO = daoManager.getTaskDAO();

		/* Data loading */
		BCcMandantEO mandantEO = systemDAO.getMandant(sessionUser.getCurrentMandantId());
		BCcDealerEO dealerEO = aNewTaskITO.getDealerId() == null ? null : dealerDAO.getDealer(aNewTaskITO.getDealerId(), LockMode.NONE);
		BCcTaskCategoryEO taskCategoryEO = taskDAO.getTaskCategory(aNewTaskITO.getTaskCategoryId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcUserEO responsibleUserEO = systemDAO.getUser(aNewTaskITO.getResponsibleUserId(), LockMode.NONE);

		/* Data validation */
		validateDealer(dealerEO, null, mandantEO, BCnPermissionLevel.ENABLED);
		validateTaskCategory(taskCategoryEO, null, mandantEO, BCnPermissionLevel.ENABLED);
		validateTaskDeadline(sessionUser, aNewTaskITO.getDeadline(), null, BCnPermissionLevel.ENABLED);
		validateTaskResponsibleUser(sessionUser, responsibleUserEO, BCnTaskState.OPEN);
		validateTaskDescription(aNewTaskITO.getDescription(), null, BCnPermissionLevel.ENABLED);

		/* New entities */
		BCcTaskEO newTaskEO = new BCcTaskEO();
		newTaskEO.setMandant(mandantEO);
		newTaskEO.setDealer(dealerEO);
		newTaskEO.setTaskCategory(taskCategoryEO);
		newTaskEO.setTaskCreatedAt(currentDate);
		newTaskEO.setTaskCreatedBy(currentUserEO);
		newTaskEO.setDescription(aNewTaskITO.getDescription());

		BCcTaskHistoryEO newTaskHistoryEO = new BCcTaskHistoryEO();
		newTaskHistoryEO.setDeadline(aNewTaskITO.getDeadline());
		newTaskHistoryEO.setState(BCnTaskState.OPEN);
		newTaskHistoryEO.setStateChangedAt(currentDate);
		newTaskHistoryEO.setStateChangedBy(currentUserEO);
		newTaskHistoryEO.setResponsibleUser(responsibleUserEO);
		newTaskHistoryEO.setComment(null);

		newTaskEO = taskDAO.insertTask(newTaskEO, newTaskHistoryEO);

		insertTaskDocumentHistory(newTaskHistoryEO, aNewTaskITO.getDocumentId());

		checkAndNotifyTaskChanges(sessionUser, false, null, newTaskHistoryEO);

		return newTaskEO.getTaskId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.MODIFY_TASK, paramName = "aChangedTaskITO.taskId")
	public void modifyTask(BCiChangedTaskITO aChangedTaskITO) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiTaskDAO taskDAO = daoManager.getTaskDAO();

		BCcDataId taskId = aChangedTaskITO.getTaskId();

		/* Securities */
		BCnPermissionLevel dealerModificationPermissionLevel = taskSecurityResolver.resolveTaskDealerModificationPermissionLevel(
				sessionUser,
				taskId);
		BCnPermissionLevel taskCategoryModificationPermissionLevel = taskSecurityResolver.resolveTaskCategoryModificationPermissionLevel(
				sessionUser,
				taskId);
		BCnPermissionLevel deadlineModificationPermissionLevel = taskSecurityResolver.resolveTaskDeadlineModificationPermissionLevel(
				sessionUser,
				taskId);
		BCnPermissionLevel stateModificationPermissionLevel = taskSecurityResolver.resolveTaskStateModificationPermissionLevel(
				sessionUser,
				taskId);
		BCnPermissionLevel descriptionModificationPermissionLevel = taskSecurityResolver.resolveTaskDescriptionModificationPermissionLevel(
				sessionUser,
				taskId);

		/* Data loading */
		BCcTaskEO taskEO = taskDAO.getTask(taskId, LockMode.PESSIMISTIC_WRITE);
		BCcTaskHistoryEO lastTaskHistoryEO = taskEO.getLastTaskHistory();

		BCcMandantEO mandantEO = systemDAO.getMandant(sessionUser.getCurrentMandantId());
		BCcDealerEO dealerEO = aChangedTaskITO.getDealerId() == null ? null : dealerDAO.getDealer(
				aChangedTaskITO.getDealerId(),
				LockMode.NONE);
		BCcTaskCategoryEO taskCategoryEO = taskDAO.getTaskCategory(aChangedTaskITO.getTaskCategoryId(), LockMode.NONE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcUserEO responsibleUserEO = aChangedTaskITO.getResponsibleUserId() == null ? null : systemDAO.getUser(
				aChangedTaskITO.getResponsibleUserId(),
				LockMode.NONE);

		boolean taskCreator = BCsObjectUtils.objectsEqual(currentUserEO, taskEO.getTaskCreatedBy());

		/* Data validation */
		validateDealer(dealerEO, taskEO.getDealer(), mandantEO, dealerModificationPermissionLevel);
		validateTaskCategory(taskCategoryEO, taskEO.getTaskCategory(), mandantEO, taskCategoryModificationPermissionLevel);
		validateTaskDeadline(sessionUser, aChangedTaskITO.getDeadline(), taskEO, deadlineModificationPermissionLevel);
		validateTaskState(aChangedTaskITO.getState(), lastTaskHistoryEO.getState(), stateModificationPermissionLevel, taskCreator);
		validateTaskResponsibleUser(sessionUser, responsibleUserEO, aChangedTaskITO.getState());
		validateTaskDescription(aChangedTaskITO.getDescription(), taskEO.getDescription(), descriptionModificationPermissionLevel);

		/* Update entities */
		boolean taskDefinitionChanged = false;
		taskEO.setChangeTimestamp(aChangedTaskITO.getChangeTimestamp());
		if (BCnPermissionLevel.ENABLED.equals(dealerModificationPermissionLevel)) {
			taskDefinitionChanged = BCsObjectUtils.objectsEqual(dealerEO, taskEO.getDealer());
			taskEO.setDealer(dealerEO);
		}
		if (BCnPermissionLevel.ENABLED.equals(taskCategoryModificationPermissionLevel)) {
			taskDefinitionChanged = taskDefinitionChanged || BCsObjectUtils.objectsEqual(taskCategoryEO, taskEO.getTaskCategory());
			taskEO.setTaskCategory(taskCategoryEO);
		}
		if (BCnPermissionLevel.ENABLED.equals(descriptionModificationPermissionLevel)) {
			taskDefinitionChanged = taskDefinitionChanged
					|| BCsObjectUtils.objectsEqual(aChangedTaskITO.getDescription(), taskEO.getDescription());
			taskEO.setDescription(aChangedTaskITO.getDescription());
		}

		/* New entities */
		BCcTaskHistoryEO newTaskHistoryEO = new BCcTaskHistoryEO();
		newTaskHistoryEO.setDeadline(aChangedTaskITO.getDeadline());
		newTaskHistoryEO.setState(aChangedTaskITO.getState());
		if (BCsObjectUtils.objectsEqual(aChangedTaskITO.getState(), lastTaskHistoryEO.getState())) {
			newTaskHistoryEO.setStateChangedAt(lastTaskHistoryEO.getStateChangedAt());
			newTaskHistoryEO.setStateChangedBy(lastTaskHistoryEO.getStateChangedBy());
		}
		else {
			newTaskHistoryEO.setStateChangedAt(currentDate);
			newTaskHistoryEO.setStateChangedBy(currentUserEO);
		}
		newTaskHistoryEO.setResponsibleUser(responsibleUserEO);
		newTaskHistoryEO.setComment(aChangedTaskITO.getComment());

		taskDAO.updateTask(taskEO, newTaskHistoryEO);

		insertTaskDocumentHistory(newTaskHistoryEO, aChangedTaskITO.getDocumentId());

		checkAndNotifyTaskChanges(sessionUser, taskDefinitionChanged, lastTaskHistoryEO, newTaskHistoryEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.TASK_SECURITY_ACTION.DELETE_TASK, paramName = TASK_ID_PARAM_NAME)
	public void deleteTask(BCcDataId aTaskId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiTaskDAO taskDAO = daoManager.getTaskDAO();

		/* Data loading */
		BCcTaskEO taskEO = taskDAO.getTask(aTaskId, LockMode.PESSIMISTIC_WRITE);

		taskDAO.deleteTask(taskEO);
	}

	/**
	 * Inserts task documents
	 * 
	 * @param aTaskHistoryEO Task history EO
	 * @param aDocumentId Identifier of the document
	 */
	private void insertTaskDocumentHistory(BCcTaskHistoryEO aTaskHistoryEO, BCcDataId aDocumentId) {

		if (aDocumentId == null) {
			return;
		}

		BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();

		Collection<BCcTaskDocumentHistoryEO> taskDocumentHistoryCollection = aTaskHistoryEO.getTaskDocumentHistoryCollection();
		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		BCcTaskDocumentHistoryEO newTaskDocumentHistoryEO = new BCcTaskDocumentHistoryEO();
		newTaskDocumentHistoryEO.setTaskHistory(aTaskHistoryEO);
		newTaskDocumentHistoryEO.setDocument(documentEO);

		documentEO.setTemporal(false);

		taskDocumentHistoryCollection.add(newTaskDocumentHistoryEO);
	}

	/**
	 * Validates task category whether the task category is connected to the required mandant
	 * 
	 * @param aNewTaskCategoryEO New task category data
	 * @param aOldTaskCategoryEO Old task category data
	 * @param aMandantEO Mandant data
	 * @param aTaskCategoryPermissionLevel Permission level for task category modification
	 */
	private void validateTaskCategory(
			BCcTaskCategoryEO aNewTaskCategoryEO,
			BCcTaskCategoryEO aOldTaskCategoryEO,
			BCcMandantEO aMandantEO,
			BCnPermissionLevel aTaskCategoryPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aTaskCategoryPermissionLevel)) {
			if (aNewTaskCategoryEO == null) {
				throw new BCxInvalidDataException("Task category is required!");
			}

			if (!BCsObjectUtils.objectsEqual(aNewTaskCategoryEO.getMandant(), aMandantEO)) {
				throw new BCxInvalidDataException("Task category " + aNewTaskCategoryEO.getTaskCategoryName()
						+ " is not connected to the mandant " + aMandantEO.getMandantName() + "!");
			}
		}
		else {
			if (!BCsObjectUtils.objectsEqual(aNewTaskCategoryEO, aOldTaskCategoryEO)) {
				throw new BCxInvalidDataException("Task category can't be modified!");
			}
		}
	}

	/**
	 * Validates task deadline
	 * 
	 * @param aSessionUser Session user
	 * @param aDeadline New deadline value
	 * @param aTaskEO Task EO or <code>null</code> (for new task)
	 * @param aDeadlinePermissionLevel Deadline permission level
	 */
	private void validateTaskDeadline(
			BCiSessionUser aSessionUser,
			Date aDeadline,
			BCcTaskEO aTaskEO,
			BCnPermissionLevel aDeadlinePermissionLevel) {
		if (aDeadline == null) {
			throw new BCxInvalidDataException("Task deadline is required!");
		}

		if (BCnPermissionLevel.ENABLED.equals(aDeadlinePermissionLevel)) {
			Date minimalDeadline = resolveMinimalDeadline(aSessionUser, aTaskEO);

			if (aDeadline.before(minimalDeadline)) {
				throw new BCxInvalidDataException("Task deadline ["
						+ BCsCommonUtils.formatShortDate(aDeadline, aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale())
						+ "] can't be less than "
						+ BCsCommonUtils.formatShortDate(
								minimalDeadline,
								aSessionUser.getCurrentTimeZone(),
								aSessionUser.getCurrentLocale()) + "!");
			}
		}
		else {
			BCcTaskHistoryEO lastTaskHistoryEO = aTaskEO.getLastTaskHistory();
			if (!BCsObjectUtils.objectsEqual(aDeadline, lastTaskHistoryEO.getDeadline())) {
				throw new BCxInvalidDataException("Task deadline can't be modified!");
			}
		}
	}

	/**
	 * Validates task state
	 * 
	 * @param aNewState New state value
	 * @param aOldState Old state value
	 * @param aStatePermissionLevel State permission level
	 * @param aTaskCreator Indicates whether the data are prepared for the task creator
	 */
	private void validateTaskState(
			BCnTaskState aNewState,
			BCnTaskState aOldState,
			BCnPermissionLevel aStatePermissionLevel,
			boolean aTaskCreator) {
		if (aNewState == null) {
			throw new BCxInvalidDataException("Task state is required!");
		}

		if (BCnPermissionLevel.ENABLED.equals(aStatePermissionLevel)) {
			BCiTaskStateOTO[] availableTaskStates = resolveAvailableTaskStates(aOldState, aStatePermissionLevel, aTaskCreator);

			for (BCiTaskStateOTO taskStateOTO : availableTaskStates) {
				if (BCsObjectUtils.objectsEqual(aNewState, taskStateOTO.getState())) {
					if (BCnPermissionLevel.ENABLED.equals(taskStateOTO.getPermissionLevel())) {
						return;
					}
					else {
						break;
					}
				}
			}

			throw new BCxInvalidDataException("Task state can't be set to [" + aNewState + "]!");
		}
		else {
			if (!BCsObjectUtils.objectsEqual(aNewState, aOldState)) {
				throw new BCxInvalidDataException("Task state can't be modified!");
			}
		}
	}

	/**
	 * Validates task responsible user
	 * 
	 * @param aSessionUser Session user
	 * @param aResponsibleUser Responsible user
	 * @param aState Task state
	 */
	private void validateTaskResponsibleUser(BCiSessionUser aSessionUser, BCcUserEO aResponsibleUser, BCnTaskState aState) {
		if (BCnTaskState.OPEN.equals(aState) || BCnTaskState.IN_PROGRESS.equals(aState)) {
			if (aResponsibleUser == null) {
				throw new BCxInvalidDataException("Responsible user can't be empty for the task state [" + aState + "]!");
			}

			boolean validTaskResponsibleUser = taskSecurityResolver.resolveIsValidTaskResponsibleUser(
					aSessionUser,
					aResponsibleUser.getUserId());
			if (!validTaskResponsibleUser) {
				throw new BCxInvalidDataException("The user ["
						+ BCsCommonUtils.resolveDisplayName(aResponsibleUser.getFirstName(), aResponsibleUser.getLastName())
						+ "] can't be resposible user for the task!");
			}
		}
		else if (BCnTaskState.DONE.equals(aState) || BCnTaskState.CANCELED.equals(aState)) {
			if (aResponsibleUser != null) {
				throw new BCxInvalidDataException("Responsible user has to be empty for the task state [" + aState + "]!");
			}
		}
		else {
			throw new IllegalArgumentException("Unknown task state [" + aState + "]!");
		}
	}

	/**
	 * Validates task description whether the task description is properly set
	 * 
	 * @param aNewTaskDescriptionEO New task description data
	 * @param aOldTaskDescriptionEO Old task description data
	 * @param aTaskCategoryPermissionLevel Permission level for task description modification
	 */
	private void validateTaskDescription(
			String aNewTaskDescriptionEO,
			String aOldTaskDescriptionEO,
			BCnPermissionLevel aTaskCategoryPermissionLevel) {
		if (BCnPermissionLevel.ENABLED.equals(aTaskCategoryPermissionLevel)) {
			if (aNewTaskDescriptionEO == null) {
				throw new BCxInvalidDataException("Task description is required!");
			}
		}
		else {
			if (!BCsObjectUtils.objectsEqual(aNewTaskDescriptionEO, aOldTaskDescriptionEO)) {
				throw new BCxInvalidDataException("Task description can't be modified!");
			}
		}
	}

	/**
	 * Resolves minimal deadline
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskEO Task EO or <code>null</code> (for new task)
	 * @return minimal deadline
	 */
	private Date resolveMinimalDeadline(BCiSessionUser aSessionUser, BCcTaskEO aTaskEO) {

		Date minimalDeadline = BCsDateTimeUtils.createCurrentDate();
		if (aTaskEO != null) {
			Date firstDeadline = null;
			Collection<BCcTaskHistoryEO> taskHistoryCollection = aTaskEO.getTaskHistoryCollection();
			for (BCcTaskHistoryEO taskHistoryEO : taskHistoryCollection) {
				firstDeadline = taskHistoryEO.getDeadline();
			}

			if ((firstDeadline != null) && (firstDeadline.before(minimalDeadline))) {
				minimalDeadline = firstDeadline;
			}

		}

		minimalDeadline = BCsDateTimeUtils.resolveStartOfDay(
				minimalDeadline,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		return minimalDeadline;
	}

	/**
	 * Checks whether the task has been changed and if so, the notofication email has been sent
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskDefinitionChanged Indicates whether the general task definition has been changed
	 * @param aOldTaskHistoryEO The old task history record
	 * @param aNewTaskHistoryEO The new task history record
	 */
	private void checkAndNotifyTaskChanges(
			BCiSessionUser aSessionUser,
			boolean aTaskDefinitionChanged,
			BCcTaskHistoryEO aOldTaskHistoryEO,
			BCcTaskHistoryEO aNewTaskHistoryEO) {

		/* Nothing to do at the moment */

		// if (aNewTaskHistoryEO == null) {
		// throw new IllegalArgumentException("New task history is not specified");
		// }
		//
		// BCcUserEO responsibleUserEO = aNewTaskHistoryEO.getResponsibleUser();
		// if (responsibleUserEO == null) {
		// /* The task is not assigned to any user. The notification doesn't make sense */
		// return;
		// }
		// if (BCsObjectUtils.objectsEqual(responsibleUserEO, aNewTaskHistoryEO.getChangeUser())) {
		// /* The task is has been changed by responsible user. The notification doesn't make sense
		// */
		// return;
		// }
		//
		// boolean taskChanged = aTaskDefinitionChanged || (aOldTaskHistoryEO == null);
		// if (!taskChanged) {
		// if (!BCsObjectUtils.objectsEqual(aOldTaskHistoryEO.getComment(),
		// aNewTaskHistoryEO.getComment())) {
		// taskChanged = true;
		// }
		// if (!BCsObjectUtils.objectsEqual(aOldTaskHistoryEO.getDeadline(),
		// aNewTaskHistoryEO.getDeadline())) {
		// taskChanged = true;
		// }
		// if (!BCsObjectUtils.objectsEqual(aOldTaskHistoryEO.getResponsibleUser(),
		// aNewTaskHistoryEO.getResponsibleUser())) {
		// taskChanged = true;
		// }
		// if (!BCsObjectUtils.objectsEqual(aOldTaskHistoryEO.getState(),
		// aNewTaskHistoryEO.getState())) {
		// taskChanged = true;
		// }
		// }
		//
		// if (taskChanged) {
		// taskCoreService.notifyUserWithChangedTask(aSessionUser,
		// aNewTaskHistoryEO.getTask().getTaskId());
		// }
	}

	/* Support */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableTaskCategoryList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		List<BCcTaskCategoryEO> taskCategoryList = daoManager.getTaskDAO().getTaskCategoryList(sessionUser.getCurrentMandantId());
		List<BCiKeyValueOTO<BCcDataId, String>> availableTaskCategoryList = new ArrayList<>(
				taskCategoryList.size());

		for (BCcTaskCategoryEO taskCategoryEO : taskCategoryList) {
			BCiKeyValueOTO<BCcDataId, String> taskCategoryOTO = taskTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					taskCategoryEO.getTaskCategoryId(),
					taskCategoryEO.getTaskCategoryName());
			availableTaskCategoryList.add(taskCategoryOTO);
		}

		return availableTaskCategoryList;
	}
}
