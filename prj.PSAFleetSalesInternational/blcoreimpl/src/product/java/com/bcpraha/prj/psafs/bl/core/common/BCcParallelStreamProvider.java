package com.bcpraha.prj.psafs.bl.core.common;

import java.time.Duration;
import java.time.Instant;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DurationFormatUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.concurrent.CustomizableThreadFactory;
import org.springframework.security.concurrent.DelegatingSecurityContextExecutor;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * <p>
 * Title: {@link BCcParallelStreamProvider}
 * </p>
 * <p>
 * Description: Parallel stream provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2022 16:08
 */
public class BCcParallelStreamProvider implements BCiParallelStreamProvider {

	private final Logger log = LoggerFactory.getLogger(BCcParallelStreamProvider.class);

	private final static ThreadPoolExecutor THREAD_POOL_EXECUTOR;
	private final static int THREAD_POOL_SIZE;

	static {

		int maxThreadCount = Runtime.getRuntime().availableProcessors() - 1;
		THREAD_POOL_SIZE = Math.max(1, maxThreadCount);

		THREAD_POOL_EXECUTOR = new ThreadPoolExecutor(
				THREAD_POOL_SIZE,
				THREAD_POOL_SIZE,
				5L,
				TimeUnit.SECONDS,
				new LinkedBlockingQueue<>(),
				new CustomizableThreadFactory("Parallel worker - "));
		THREAD_POOL_EXECUTOR.allowCoreThreadTimeOut(true);

	}

	@Override
	public <T> void executeParallelOperations(
			Collection<T> aCollection,
			Consumer<T> aExecutor,
			Function<T, String> aOperationDescriptionResolver) {

		if (aCollection.isEmpty()) {
			return;
		}

		LinkedList<T> taskList = new LinkedList<>(aCollection);
		if (taskList.size() < 2) {
			log.debug("Data is processed in the original thread!");
			taskList.forEach(e -> executeOperation(e, aExecutor, aOperationDescriptionResolver));
			return;
		}

		while (!taskList.isEmpty()) {
			List<CompletableFuture<Object>> completableFutures = submitAsyncTasks(taskList, aExecutor, aOperationDescriptionResolver);
			if (completableFutures != null) {
				completableFutures.forEach(CompletableFuture::join);
				return;
			}
			T task = taskList.poll();
			log.debug("Waiting for work threads. Task is executing in original thread");
			executeOperation(task, aExecutor, aOperationDescriptionResolver);
		}

	}

	private synchronized <T> List<CompletableFuture<Object>> submitAsyncTasks(
			Collection<T> aCollection,
			Consumer<T> aExecutor,
			Function<T, String> aOperationDescriptionResolver) {

		if (THREAD_POOL_EXECUTOR.getActiveCount() >= THREAD_POOL_SIZE /* && THREAD_POOL_EXECUTOR.getQueue().size() >= THREAD_POOL_SIZE*/) {
			return null;
		}
		log.debug("Work thread obtained. Tasks will be executed in parallel threads");
		SecurityContext securityContext = SecurityContextHolder.getContext();
		Executor delegatingExecutor = new DelegatingSecurityContextExecutor(THREAD_POOL_EXECUTOR, securityContext);
		List<CompletableFuture<Object>> futureList = aCollection.stream().map(aData -> CompletableFuture.supplyAsync(() -> {
					executeOperation(aData, aExecutor, aOperationDescriptionResolver);
					return null;
				}, delegatingExecutor))
				.collect(Collectors.toList());
		return futureList;
	}

	private <T> void executeOperation(T aData, Consumer<T> aExecutor, Function<T, String> aOperationDescriptionResolver) {
		if (log.isDebugEnabled()) {
			String operationDescription = aOperationDescriptionResolver != null ? aOperationDescriptionResolver.apply(aData) : null;
			if (StringUtils.isEmpty(operationDescription)) {
				operationDescription = "Anonymous parallel operation";
			}
			String threadName = Thread.currentThread().getName();
			log.debug("Task [" + operationDescription + "] on thread [" + threadName + "] has started.");

			Instant start = Instant.now();
			aExecutor.accept(aData);
			Instant end = Instant.now();

			Duration executionTime = Duration.between(start, end);
			log.debug("Task [" + operationDescription + "] on thread [" + threadName + "] has finished. Execution time ["
					+ DurationFormatUtils.formatDurationHMS(executionTime.toMillis()) + "]");
		}
		else {
			aExecutor.accept(aData);
		}
	}

}
