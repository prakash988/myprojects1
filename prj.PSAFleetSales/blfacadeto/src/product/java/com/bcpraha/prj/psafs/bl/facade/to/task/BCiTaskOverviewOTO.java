package com.bcpraha.prj.psafs.bl.facade.to.task;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.enums.BCnPermissionLevel;


/**
 * <p>Title: {@link BCiTaskOverviewOTO}</p>
 * <p>Description: Task overview OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 *
 */
public interface BCiTaskOverviewOTO extends BCiOutputDataObject {

	/**
	 * Gets total tasks overview item
	 * @return total tasks overview item
	 */
	@Valid
	BCiTaskOverviewItemOTO getTotalTasks(); 
	
	/**
	 * Gets green tasks overview item
	 * @return green tasks overview item
	 */
	@Valid
	BCiTaskOverviewItemOTO getGreenTasks(); 
	
	/**
	 * Gets yellow tasks overview item
	 * @return yellow tasks overview item
	 */
	@Valid
	BCiTaskOverviewItemOTO getYellowTasks();
	
	/**
	 * Gets red tasks overview item
	 * @return red tasks overview item
	 */
	@Valid
	BCiTaskOverviewItemOTO getRedTasks(); 
	
	
	/* Action permissions */
	
	/**
	 * Indicates whether task overview can be switched to the context of another user
	 * @return permission level for the task overview
	 */
	BCnPermissionLevel getTaskOverviewForOtherUsersPermissionLevel();
	
}
