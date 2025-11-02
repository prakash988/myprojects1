package com.bcpraha.prj.psafs.bl.core.task;

import java.util.Objects;
import java.util.concurrent.ExecutorService;

import javax.annotation.PreDestroy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * <p>
 * Title: {@link BCcCommonPooledTaskExecutor}
 * </p>
 * <p>
 * Description: Common abstract task executor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 19.02.2024 13:36
 */
public abstract class BCcCommonPooledTaskExecutor extends BCcAbstractTaskExecutor implements BCiTaskExecutor {

	private final int threadCount;
	private final ExecutorService executorService;
	private final Logger log = LoggerFactory.getLogger(BCcCommonPooledTaskExecutor.class);

	/**
	 * Constructs {@link BCcAbstractTaskExecutor}
	 *
	 * @param aThreadCount thread count
	 */
	public BCcCommonPooledTaskExecutor(Integer aThreadCount) {

		threadCount = Objects.requireNonNullElseGet(aThreadCount, () -> Math.max(1, Runtime.getRuntime().availableProcessors() - 1));
		executorService = createExecutorService();
	}

	@PreDestroy
	protected void shutdownExecutorService() {
		log.debug("The shutdown of the executor service starts");
		executorService.shutdown();
		log.debug("The executor service was shutdown");
	}

	/**
	 * Creates execution service
	 *
	 * @return execution service
	 */
	protected abstract ExecutorService createExecutorService();

	/**
	 * @return the threadCount
	 */
	protected final int getThreadCount() {
		return threadCount;
	}

	/**
	 * @return the log
	 */
	protected final Logger getLog() {
		return log;
	}

	/**
	 * @return the executorService
	 */
	protected final ExecutorService getExecutorService() {
		return executorService;
	}

}
