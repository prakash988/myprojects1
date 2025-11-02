package com.bcpraha.prj.psafs.bl.facade.task;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;

/**
 * <p>
 * Title: {@link BCiTaskTestParameter}
 * </p>
 * <p>
 * Description: Task test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.2.2013 23:32:26
 * @version $Rev$
 */
public interface BCiTaskTestParameter extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * Gets expected number of tasks
	 * 
	 * @return expected number of tasks
	 */
	Integer getExpectedTaskCount();

	/* Task detail and modification */

	/**
	 * Gets task identifier
	 * 
	 * @return task identifier
	 */
	BCcDataId getTaskId();

	/**
	 * Gets deadline for task creation and modification
	 * 
	 * @return new deadline value
	 */
	Date getNewDeadline();

	/**
	 * Gets task state for task modification
	 * 
	 * @return new state value
	 */
	BCnTaskState getNewTaskState();

	/**
	 * Gets responsible user for task creation and modification
	 * 
	 * @return new responsible user value
	 */
	BCcDataId getNewResponsibleUserId();

	/**
	 * Gets size of the new document. It will be generated randomly
	 * 
	 * @return size of the new document
	 */
	Integer getNewDocumentSize();

	/**
	 * Gets dealer for task creation
	 * 
	 * @return dealer identifier
	 */
	BCcDataId getNewTaskDealerId();

	/**
	 * Gets task category for task creation
	 * 
	 * @return task category identifier
	 */
	BCcDataId getNewTaskTaskCategoryId();
}
