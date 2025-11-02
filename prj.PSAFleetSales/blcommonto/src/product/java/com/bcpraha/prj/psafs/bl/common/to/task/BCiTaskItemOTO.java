package com.bcpraha.prj.psafs.bl.common.to.task;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;

/**
 * <p>
 * Title: {@link BCiTaskItemOTO}
 * </p>
 * <p>
 * Description: A basic task TO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 3.2.2013 22:45:34
 * @version $Rev$
 */
@PlTO
@BlTO
public interface BCiTaskItemOTO extends BCiOutputDataObject {

	/**
	 * @return task identifier
	 */
	BCcDataId getTaskId();

	/**
	 * @return name of responsible user
	 */
	String getResponsibleUserName();

	/**
	 * @return task category
	 */
	String getTaskCategoryName();

	/**
	 * @return task description
	 */
	String getDescription();

	/**
	 * @return identifier of the dealer
	 */
	BCcDataId getDealerId();

	/**
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * @return dealer name, when a task is assigned to any dealer
	 */
	String getDealerName();

	/**
	 * @return date the task was created on
	 */
	Date getTaskCreatedAt();

	/**
	 * @return name the task was created by
	 */
	String getTaskCreatedByUserName();

	/**
	 * @return deadline date
	 */
	Date getDeadline();

	/**
	 * @return last saved task state
	 */
	BCnTaskState getState();

	/**
	 * @return date the last task state was saved on
	 */
	Date getStateChangedAt();

	/**
	 * @return name of user the last task state was saved by
	 */
	String getStateChangedByUserName();

	/**
	 * @return comment text
	 */
	String getComment();

	/**
	 * @return task traffic light
	 */
	BCnTaskTrafficLight getTrafficLight();

}
