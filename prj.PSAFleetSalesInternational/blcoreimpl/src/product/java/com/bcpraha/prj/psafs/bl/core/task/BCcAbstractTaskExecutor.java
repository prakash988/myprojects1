package com.bcpraha.prj.psafs.bl.core.task;

import java.util.concurrent.atomic.AtomicBoolean;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskEO;

/**
 * <p>
 * Title: {@link BCcAbstractTaskExecutor}
 * </p>
 * <p>
 * Description: Abstract task executor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.02.2024 15:46
 */
public abstract class BCcAbstractTaskExecutor implements BCiTaskExecutor {

	@Autowired
	private BCiTaskManager taskManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public void executeScheduledTasks() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		AtomicBoolean skip = new AtomicBoolean(false);

		BCsConcurrencyUtils.executeInPagedBatch(
				(BCcDataId aLastTaskId, Integer aRecordCount) -> systemDAO.getTaskIdList(null, BCnTaskState.CREATED, aLastTaskId, aRecordCount),
				(aTaskId) -> {

					if (skip.get()) {
						return;
					}

					BCcTaskEO taskEO = systemDAO.getTask(aTaskId, LockMode.PESSIMISTIC_WRITE);
					if (!BCnTaskState.CREATED.equals(taskEO.getTaskState())) {
						return;
					}

					boolean offerResult = offerTask(aTaskId);
					if (offerResult) {
						taskEO.setScheduledAt(BCsDateTimeUtils.createCurrentDate());
						taskEO.setTaskState(BCnTaskState.WAITING);
					} else {
						skip.set(true);
					}

				},
				100,
				//create one transaction for each item
				1,
				transactionalConcurrencyMediator,
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND
		);

	}

	protected abstract boolean offerTask(BCcDataId aTaskId);

	protected void executeTask(BCcDataId aTaskId) {
		taskManager.executeTask(aTaskId);
	}

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	/**
	 * @return the daoManager
	 */
	protected BCiDaoManager getDaoManager() {
		return daoManager;
	}
}
