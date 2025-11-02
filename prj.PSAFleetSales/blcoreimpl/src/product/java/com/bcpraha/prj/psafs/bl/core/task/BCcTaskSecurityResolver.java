package com.bcpraha.prj.psafs.bl.core.task;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.psafs.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.task.BCiTaskDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskHistoryEO;

/**
 * <p>
 * Title: {@link BCcTaskSecurityResolver}
 * </p>
 * <p>
 * Description: Task security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 9.2.2013 19:08:38
 */
@Service
public class BCcTaskSecurityResolver extends BCcCommonSecurityResolver<BCnTaskSecurityAction> implements BCiTaskSecurityResolver {

	@Override
	public Class<BCnTaskSecurityAction> getSecurityActionClass() {
		return BCnTaskSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnTaskSecurityAction aSecurityAction) {
		if (BCnTaskSecurityAction.VIEW_TASK.equals(aSecurityAction)) {
			return resolveTaskViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnTaskSecurityAction.MODIFY_TASK.equals(aSecurityAction)) {
			return resolveTaskModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnTaskSecurityAction.DELETE_TASK.equals(aSecurityAction)) {
			return resolveTaskDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnTaskSecurityAction aSecurityAction) {
		if (BCnTaskSecurityAction.VIEW_TASK_OVERVIEW.equals(aSecurityAction)) {
			return resolveTaskOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnTaskSecurityAction.VIEW_TASK_LIST.equals(aSecurityAction)) {
			return resolveTaskListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnTaskSecurityAction.EXPORT_TASK_LIST.equals(aSecurityAction)) {
			return resolveTaskListExportPermissionLevel(aSessionUser);
		}
		else if (BCnTaskSecurityAction.CREATE_TASK.equals(aSecurityAction)) {
			return resolveTaskCreationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveTaskOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.VIEW_TASK_OVERVIEW);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.VIEW_TASK_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.EXPORT_TASK_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.VIEW_TASK);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcTaskEO taskEO = resolveTask(aTaskId);
		permissionLevel = validateTaskAccess(aSessionUser, taskEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.CREATE_TASK);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.MODIFY_TASK);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcTaskEO taskEO = resolveTask(aTaskId);
		BCcTaskHistoryEO lastTaskHistoryEO = taskEO.getLastTaskHistory();

		permissionLevel = validateTaskAccess(aSessionUser, taskEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnTaskState state = lastTaskHistoryEO.getState();
		if (BCnTaskState.OPEN.equals(state) || BCnTaskState.IN_PROGRESS.equals(state)) {
			return BCnPermissionLevel.ENABLED;
		}

		BCcDataId taskCreatedByUserId = taskEO.getTaskCreatedByUserId();
		if (BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), taskCreatedByUserId)) {
			return BCnPermissionLevel.ENABLED;
		}

		return BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveTaskDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.DELETE_TASK);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		BCcTaskEO taskEO = resolveTask(aTaskId);
		BCcTaskHistoryEO lastTaskHistoryEO = taskEO.getLastTaskHistory();

		permissionLevel = validateTaskAccess(aSessionUser, taskEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnTaskState state = lastTaskHistoryEO.getState();
		if (!BCnTaskState.OPEN.equals(state)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcDataId taskCreatedByUserId = taskEO.getTaskCreatedByUserId();
		if (BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), taskCreatedByUserId)) {
			return BCnPermissionLevel.ENABLED;
		}
		else {
			return BCnPermissionLevel.DISABLED;
		}
	}

	@Override
	public BCnPermissionLevel resolveTaskDealerModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveTaskNonHistoryFieldModificationPermissionLevel(aSessionUser, aTaskId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskCategoryModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveTaskNonHistoryFieldModificationPermissionLevel(aSessionUser, aTaskId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskDeadlineModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveTaskModificationPermissionLevel(aSessionUser, aTaskId);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcTaskEO taskEO = resolveTask(aTaskId);

		BCcDataId taskCreatedByUserId = taskEO.getTaskCreatedByUserId();
		if (BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), taskCreatedByUserId)) {
			return BCnPermissionLevel.ENABLED;
		}

		return BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveTaskStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveTaskModificationPermissionLevel(aSessionUser, aTaskId);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTaskDescriptionModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveTaskNonHistoryFieldModificationPermissionLevel(aSessionUser, aTaskId);
		return permissionLevel;
	}

	/**
	 * Resolves general permission level form modification of non history task field
	 *
	 * @param aSessionUser Session
	 * @param aTaskId Identifier of the task
	 * @return permission level form modification of non history task field
	 */
	private BCnPermissionLevel resolveTaskNonHistoryFieldModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.MODIFY_TASK);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}
		BCcTaskEO taskEO = resolveTask(aTaskId);
		BCcTaskHistoryEO lastTaskHistoryEO = taskEO.getLastTaskHistory();

		permissionLevel = validateTaskAccess(aSessionUser, taskEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnTaskState state = lastTaskHistoryEO.getState();
		if (!BCnTaskState.OPEN.equals(state)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcDataId taskCreatedByUserId = taskEO.getTaskCreatedByUserId();
		if (BCsObjectUtils.objectsEqual(aSessionUser.getUserId(), taskCreatedByUserId)) {
			return BCnPermissionLevel.ENABLED;
		}
		else {
			return BCnPermissionLevel.DISABLED;
		}
	}

	@Override
	public BCnPermissionLevel resolveTaskOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnTaskSecurityAction.OVERVIEW_TASKS_OF_OTHER_USERS);
		return permissionLevel;
	}

	@Override
	public boolean resolveIsValidTaskResponsibleUser(BCiSessionUser aSessionUser, BCcDataId aUserId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		boolean userHasMandantRole = resolveUserHasMandantRole(userEO, aSessionUser.getCurrentMandant());
		return userHasMandantRole;
	}

	/**
	 * Validates whether the task is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aTaskEO Tested task
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateTaskAccess(BCiSessionUser aSessionUser, BCcTaskEO aTaskEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateMandantDependentDataAccess(aSessionUser, aTaskEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves task according to the task identifier
	 *
	 * @param aTaskId Task identifier
	 * @return task
	 */
	private BCcTaskEO resolveTask(BCcDataId aTaskId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiTaskDAO taskDAO = daoManager.getTaskDAO();

		BCcTaskEO taskEO = taskDAO.getTask(aTaskId, LockMode.NONE);

		return taskEO;
	}

}
