package com.bcpraha.prj.psafs.bl.facade.to.task;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;


/**
 * <p>Title: {@link BCiTaskStateOTO}</p>
 * <p>Description: Task state OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 6.3.2013 18:36:08
 * @version $Rev$
 *
 */
@PlTO
public interface BCiTaskStateOTO extends BCiOutputDataObject {

	/**
	 * @return task state
	 */
	BCnTaskState getState();
	
	/**
	 * @return permission level for the task state
	 */
	BCnPermissionLevel getPermissionLevel();
	
}
