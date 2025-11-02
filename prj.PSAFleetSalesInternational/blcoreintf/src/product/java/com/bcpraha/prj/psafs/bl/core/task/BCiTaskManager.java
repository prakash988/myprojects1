package com.bcpraha.prj.psafs.bl.core.task;

import java.io.Serializable;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiTaskManager}
 * </p>
 * <p>
 * Description: Scheduled task manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.02.2024 14:25
 */
public interface BCiTaskManager {

	/**
	 * Schedule task execution
	 *
	 * @param <T> task parameter type
	 * @param aSessionUser session user
	 * @param aTaskDetail scheduled task
	 * @param aTaskParameter task parameter
	 * @return task id
	 */
	<T extends Serializable> BCcDataId scheduleTask(
			BCiSessionUser aSessionUser,
			BCiTaskDetail<T> aTaskDetail,
			T aTaskParameter);

	/**
	 * Executes task
	 *
	 * @param aScheduledTaskId task id
	 */
	void executeTask(BCcDataId aScheduledTaskId);

	/**
	 * Executes task recovery
	 */
	void executeTasksRecovery();

}
