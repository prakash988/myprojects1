package com.bcpraha.prj.psafs.bl.core.task;

import java.io.Serializable;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;

/**
 * <p>
 * Title: {@link BCiTaskDetail}
 * </p>
 * <p>
 * Description: Task detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.02.2024 14:26
 */
public interface BCiTaskDetail<T extends Serializable> {

	/**
	 * @return task type
	 */
	BCnTaskType getScheduledTaskType();

	/**
	 * Executes task
	 *
	 * @param aTaskParameter task parameter
	 */
	void executeTask(T aTaskParameter);

	/**
	 * @return task parameter class
	 */
	Class<T> getTaskParameterClass();

}
