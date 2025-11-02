package com.bcpraha.prj.psafs.bl.core.task;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSimpleTaskExecutor}
 * </p>
 * <p>
 * Description: Simple task executor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.02.2024 15:51
 */
public class BCcSimpleTaskExecutor extends BCcCommonPooledTaskExecutor implements BCiTaskExecutor {

	/**
	 * thread_count * TASK_QUEUE_CAPACITY_THREAD_COUNT_MULTIPLIER = max_task_queue_capacity
	 */
	private final AtomicInteger activeTasksCount = new AtomicInteger(0);

	/**
	 * Constructs {@link BCcSimpleTaskExecutor}
	 *
	 * @param aThreadCount thread count
	 */
	public BCcSimpleTaskExecutor(Integer aThreadCount) {
		super(aThreadCount);
	}

	@Override
	protected ExecutorService createExecutorService() {
		return Executors.newCachedThreadPool();
	}

	@Override
	protected boolean offerTask(BCcDataId aTaskId) {

		if (activeTasksCount.get() > (getThreadCount())) {
			return false;
		}

		activeTasksCount.incrementAndGet();
		getExecutorService().submit(() -> {
			executeTask(aTaskId);
			activeTasksCount.decrementAndGet();
		});
		return true;
	}

}
