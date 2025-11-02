package com.bcpraha.prj.psafs.bl.facade.to.task;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;


/**
 * <p>Title: {@link BCiTaskDetailOTO}</p>
 * <p>Description: Task detail OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 8.2.2013 9:23:01
 * @version $Rev$
 *
 */
@PlTO
public interface BCiTaskDetailOTO extends BCiTaskInfoOTO, BCiVersionable {

	/**
	 * Gets list of all task changes
	 * @return list of all task changes
	 */
	@Valid
	List<BCiTaskHistoryItemOTO> getTaskHistoryList();
	
	
	/* Action permissions */
	
	/**
	 * Indicates whether task can be modified or not
	 * @return permission level for the task modification
	 */
	BCnPermissionLevel getTaskModificationPermissionLevel();

	/**
	 * Indicates whether task can be deleted or not
	 * @return permission level for the task deletion
	 */
	BCnPermissionLevel getTaskDeletionPermissionLevel();
	
	
	/* Field modification permissions */

	/**
	 * Indicates whether dealer can be modified or not
	 * @return permission level for the dealer modification
	 */
	BCnPermissionLevel getDealerModificationPermissionLevel();

	/**
	 * Indicates whether task category can be modified or not
	 * @return permission level for the task category modification
	 */
	BCnPermissionLevel getTaskCategoryModificationPermissionLevel();
	
	/**
	 * Indicates whether deadline value can be modified or not
	 * @return permission level for the deadline modification
	 */
	BCnPermissionLevel getDeadlineModificationPermissionLevel();
	
	/**
	 * Indicates whether description can be modified or not
	 * @return permission level for the task description
	 */
	BCnPermissionLevel getDescriptionModificationPermissionLevel();
	
	/**
	 * Gets available states for modification
	 * @return available states for modification
	 */
	@Valid
	BCiTaskStateOTO[] getAvailableStates();

	/**
	 * Gets predefined state value for modification
	 * @return predefined state value for modification
	 */
	BCnTaskState getStateForModification();
	
	/**
	 * Gets minimal deadline
	 * @return minimal deadline
	 */
	Date getMinimalDeadline();
	
	
	/* Note: responsible user modification permission level depends on the status. It has to be evaluated dynamically on the client side. 
	 * See the specification */
	
}
