package com.bcpraha.prj.psafs.bl.facade.to.task;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.task.BCiTaskItemOTO;

/**
 * <p>
 * Title: {@link BCiTaskBrowseViewOTO}
 * </p>
 * <p>
 * Description: Task browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 11.2.2013 14:04:34
 * @version $Rev$
 */
public interface BCiTaskBrowseViewOTO extends BCiOutputDataObject {

	/**
	 * Get list of currently filtered tasks and total count of available tasks.
	 * 
	 * @return list of task items
	 */
	BCiBaseDataListOTO<BCiTaskItemOTO> getTaskBrowseData();

	/* Action permissions */

	/**
	 * Indicates whether a new task can be created or not
	 * 
	 * @return permission level for the task creation
	 */
	BCnPermissionLevel getTaskCreationPermissionLevel();
	
	/**
	 * Indicates whether a task list can be exported
	 * 
	 * @return permission level for the task list export
	 */
	BCnPermissionLevel getTaskListExportPermissionLevel();
}
