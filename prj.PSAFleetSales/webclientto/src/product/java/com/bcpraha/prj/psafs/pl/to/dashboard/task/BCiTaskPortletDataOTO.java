package com.bcpraha.prj.psafs.pl.to.dashboard.task;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.pl.to.dashboard.BCiPortletCountCodeOTO;

/**
 * <p>
 * Title: {@link BCiTaskPortletDataOTO}
 * </p>
 * <p>
 * Description: Task portlet data.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 5.2.2013 17:51:29
 * @version $Rev: 113 $
 */
@PlTO
public interface BCiTaskPortletDataOTO<T> extends BCiOutputDataObject {

	/**
	 * @return count of all tasks with grid configuration code.
	 */
	BCiPortletCountCodeOTO<T> getAllTasks();

	/**
	 * @return count of all red tasks with grid configuration code.
	 */
	BCiPortletCountCodeOTO<T> getRedTasks();

	/**
	 * @return count of all yellow tasks with grid configuration code.
	 */
	BCiPortletCountCodeOTO<T> getYellowTasks();

	/**
	 * @return count of all green tasks with grid configuration code.
	 */
	BCiPortletCountCodeOTO<T> getGreenTasks();
	
	/**
	 * @return Gets user's permission to see tasks other user
	 */
	BCnPermissionLevel getTaskOverviewForOtherUsersPermissionLevel();

}
