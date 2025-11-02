package com.bcpraha.prj.psafs.bl.core.task;

import com.hazelcast.core.HazelcastInstance;

/**
 * <p>
 * Title: {@link BCcTaskExecutorFactory}
 * </p>
 * <p>
 * Description: Task executor factory
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2024 11:20
 */
public class BCcTaskExecutorFactory {

	private final int threadCount;
	private final HazelcastInstance hazelcastInstance;
	private final boolean isCusterTaskExecutionEnabled;

	/**
	 * @param aThreadCount thread count
	 * @param aHazelcastInstance hazelcast instance
	 * @param aIsCusterTaskExecutionEnabled is cluster task execution enabled
	 */
	public BCcTaskExecutorFactory(int aThreadCount, HazelcastInstance aHazelcastInstance, boolean aIsCusterTaskExecutionEnabled) {
		threadCount = aThreadCount;
		hazelcastInstance = aHazelcastInstance;
		isCusterTaskExecutionEnabled = aIsCusterTaskExecutionEnabled;
	}

	/**
	 * @return task executor
	 */
	public BCiTaskExecutor createInstance() {

		if (isCusterTaskExecutionEnabled) {
			return new BCcHazelcastTaskExecutor(hazelcastInstance, threadCount);
		}
		else {
			return new BCcSimpleTaskExecutor(threadCount);
		}

	}
}
