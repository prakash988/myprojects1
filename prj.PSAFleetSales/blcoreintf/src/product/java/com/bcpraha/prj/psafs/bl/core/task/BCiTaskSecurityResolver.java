package com.bcpraha.prj.psafs.bl.core.task;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiTaskSecurityResolver}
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
 * @date 9.2.2013 18:55:13
 * @version $Rev$
 */
public interface BCiTaskSecurityResolver extends BCiCommonSecurityResolver<BCnTaskSecurityAction> {

	/**
	 * Resolves permission level for task overview viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for task overview viewing
	 */
	BCnPermissionLevel resolveTaskOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for task list viewing
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for task list viewing
	 */
	BCnPermissionLevel resolveTaskListViewingPermissionLevel(BCiSessionUser aSessionUser);
	
	/**
	 * Resolves permission level for task list exporting
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for task list export
	 */
	BCnPermissionLevel resolveTaskListExportPermissionLevel(BCiSessionUser aSessionUser);
	
	/**
	 * Resolves permission level for task viewing
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskId Identifier of the task or <code>null</code> for all tasks
	 * @return permission level for task viewing
	 */
	BCnPermissionLevel resolveTaskViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId);

	/**
	 * Resolves permission level for task creation
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for task creation
	 */
	BCnPermissionLevel resolveTaskCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for task modification
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskId Identifier of the task
	 * @return permission level for task modification
	 */
	BCnPermissionLevel resolveTaskModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId);

	/**
	 * Resolves permission level for task deletion
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskId Identifier of the task
	 * @return permission level for task deletion
	 */
	BCnPermissionLevel resolveTaskDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId);

	/**
	 * Resolves permission level for modification of the task dealer field
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskId Identifier of the task
	 * @return permission level for modification of the task dealer field
	 */
	BCnPermissionLevel resolveTaskDealerModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId);

	/**
	 * Resolves permission level for modification of the task category field
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskId Identifier of the task
	 * @return permission level for modification of the task category field
	 */
	BCnPermissionLevel resolveTaskCategoryModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId);

	/**
	 * Resolves permission level for modification of the task deadline field
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskId Identifier of the task
	 * @return permission level for modification of the task deadline field
	 */
	BCnPermissionLevel resolveTaskDeadlineModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId);

	/**
	 * Resolves permission level for modification of the task state field
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskId Identifier of the task
	 * @return permission level for modification of the task state field
	 */
	BCnPermissionLevel resolveTaskStateModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId);

	/**
	 * Resolves permission level for modification of the task description field
	 * 
	 * @param aSessionUser Session user
	 * @param aTaskId Identifier of the task
	 * @return permission level for modification of the task description field
	 */
	BCnPermissionLevel resolveTaskDescriptionModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTaskId);

	/**
	 * Resolves permission level for task overview whether the context can be switched to another user
	 * 
	 * @param aSessionUser Session user
	 * @return permission level for task overview
	 */
	BCnPermissionLevel resolveTaskOverviewForOtherUsersPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves whether user can be task responsibel user
	 * 
	 * @param aSessionUser Session user
	 * @param aUserId Identifier of the user
	 * @return <code>true</code> if the user is valid task responsible user; otherwise
	 *         <code>false</code>
	 */
	boolean resolveIsValidTaskResponsibleUser(BCiSessionUser aSessionUser, BCcDataId aUserId);

}
