package com.bcpraha.prj.psafs.bl.core.task;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.annotation.PostConstruct;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.hazelcast.collection.IQueue;
import com.hazelcast.core.HazelcastInstance;

/**
 * <p>
 * Title: {@link BCcHazelcastTaskExecutor}
 * </p>
 * <p>
 * Description: Task manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.01.2024 23:12
 */
public class BCcHazelcastTaskExecutor extends BCcCommonPooledTaskExecutor {

	private final IQueue<BCcDataId> queue;

	/**
	 * @param aHazelcastInstance hazelcast instance
	 * @param aThreadCount thread count
	 */
	public BCcHazelcastTaskExecutor(HazelcastInstance aHazelcastInstance, Integer aThreadCount) {
		super(aThreadCount);

		queue = aHazelcastInstance.getQueue(BCsCommonConsts.HAZELCAST_TASK_QUEUE_NAME);
	}

	@Override
	protected ExecutorService createExecutorService() {
		return Executors.newFixedThreadPool(getThreadCount());
	}

	@PostConstruct
	private void init() {
		for (var i = 0; i < getThreadCount(); ++i) {
			getExecutorService().submit(this::consumeTask);
		}
	}

	@Override
	protected boolean offerTask(BCcDataId aTaskId) {
		getLog().info("Offering task: {}", aTaskId);
		return queue.offer(aTaskId);
	}

	/**
	 * Consumes tasks
	 */
	public void consumeTask() {
		while (true) {
			try {
				BCcDataId event = queue.take(); // Will block until an event is available or interrupted
				/* HPTASK simon.kohout 06.02.2024 15:58 get  */
				// Process the event
				getLog().info("EventConsumer::: Processing {} ", event);
				executeTask(event);
				//	demoService.doWork(event);
			}
			catch (InterruptedException e) {
				// Handle InterruptedException as per your application's requirements
				getLog().error("Encountered thread interruption: ", e);
				Thread.currentThread().interrupt();
			}
		}
	}
}
