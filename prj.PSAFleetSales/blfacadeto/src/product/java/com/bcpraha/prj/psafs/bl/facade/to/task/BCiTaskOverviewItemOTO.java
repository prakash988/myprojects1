package com.bcpraha.prj.psafs.bl.facade.to.task;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.grid.BCnTaskGridViewType;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;


/**
 * <p>Title: {@link BCiTaskOverviewItemOTO}</p>
 * <p>Description: Task overview item OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 *
 */
public interface BCiTaskOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * Gets task traffic light type. It can be <code>null</code> for total figures
	 * @return task traffic light type
	 */
	BCnTaskTrafficLight getTaskTrafficLight();
	
	/**
	 * Gets number of tasks
	 * @return number of tasks
	 */
	Integer getTaskCount();

	/**
	 * Gets type of the grid view
	 * @return type of the grid view
	 */
	BCnTaskGridViewType getTaskGridViewType();
	
}
