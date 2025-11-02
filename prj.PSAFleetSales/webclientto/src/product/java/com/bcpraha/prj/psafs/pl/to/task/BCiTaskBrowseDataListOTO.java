package com.bcpraha.prj.psafs.pl.to.task;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiTaskBrowseDataListOTO}
 * </p>
 * <p>
 * Description: Extended {@link BCiBaseDataListOTO} for task.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 1.10.2013 15:09:32
 * @version $Rev: $
 */
@PlTO
public interface BCiTaskBrowseDataListOTO<T extends BCiOutputDataObject> extends BCiOutputDataObject, BCiBaseDataListOTO<T> {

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
