package com.bcpraha.prj.psafs.bl.core.task.dummy;

import java.util.concurrent.atomic.AtomicBoolean;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.core.task.BCcAbstractTaskExecutor;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcTaskEO;

/**
 * <p>
 * Title: {@link BCcDummyTaskExecutor}
 * </p>
 * <p>
 * Description: Dummy task executor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 27.02.2024 16:30
 */
public class BCcDummyTaskExecutor extends BCcAbstractTaskExecutor {

	@Override
	public void executeScheduledTasks() {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		AtomicBoolean skip = new AtomicBoolean(false);

		BCsConcurrencyUtils.executeInPagedBatch(
				(BCcDataId aLastTaskId, Integer aRecordCount) -> systemDAO.getTaskIdList(null, BCnTaskState.CREATED, aLastTaskId, aRecordCount),
				(aTaskId) -> {

					if (skip.get()) {
						return;
					}
					/* HPTASK simon.kohout 14.03.2024 15:05 Please remind me... Cant we just modify the offerTask, so the rest could be used from parent? */
					BCcTaskEO taskEO = systemDAO.getTask(aTaskId, LockMode.PESSIMISTIC_WRITE);
					if (!BCnTaskState.CREATED.equals(taskEO.getTaskState())) {
						return;
					}

					taskEO.setScheduledAt(BCsDateTimeUtils.createCurrentDate());
					taskEO.setTaskState(BCnTaskState.WAITING);
					boolean offerResult = offerTask(aTaskId);
					if (!offerResult) {
						skip.set(true);
					}

				},
				100,
				//create one transaction for each item
				1,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND
		);

	}

	@Override
	protected boolean offerTask(BCcDataId aTaskId) {
		executeTask(aTaskId);
		return true;
	}
}
