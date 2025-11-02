package com.bcpraha.prj.psafs.bl.core.task.dummy;

import java.io.Serializable;
import java.util.Comparator;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.task.BCcTaskManager;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskDetail;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskExecutorEO;

/**
 * <p>
 * Title: {@link BCcDummyTaskManager}
 * </p>
 * <p>
 * Description: Dummy task manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 01.03.2024 10:01
 */
public class BCcDummyTaskManager extends BCcTaskManager {

	@Override
	public <T extends Serializable> BCcDataId scheduleTask(BCiSessionUser aSessionUser, BCiTaskDetail<T> aTaskDetail, T aTaskParameter) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId taskId = super.scheduleTask(aSessionUser, aTaskDetail, aTaskParameter);
		systemDAO.flush();

		BCcTaskEO taskEO = systemDAO.getTask(taskId, LockMode.NONE);
		taskEO.setTaskState(BCnTaskState.WAITING);
		taskEO.setScheduledAt(BCsDateTimeUtils.createCurrentDate());
		systemDAO.flush();

		executeTask(taskId);
		/* DAO clean might have been called, so we have to reload the EO */
		taskEO = systemDAO.getTask(taskId, LockMode.NONE);
		if (BCnTaskState.ERROR.equals(taskEO.getTaskState())) {
			throw new IllegalStateException("Task execution failed. " + taskEO.getTaskResult() + taskEO.getTaskResult());
		}

		return taskId;
	}

	@Override
	protected synchronized void initExecutor() {

		BCcTaskExecutorEO taskExecutorEO = getTaskExecutor();
		setTaskExecutorId(taskExecutorEO.getTaskExecutorId());

	}

	private BCcTaskExecutorEO getTaskExecutor() {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcTaskExecutorEO> taskExecutorList = systemDAO.getTaskExecutorList(null);

		if (taskExecutorList.isEmpty()) {
			throw new IllegalStateException("No task executors found! Dummy task manager initialization failed.");
		}

		return taskExecutorList.stream().min(Comparator.comparing(BCcTaskExecutorEO::getTaskExecutorId)).get();
	}
}
