package com.bcpraha.prj.psafs.bl.core.common;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.lang.NonNull;

import com.bcpraha.common.spring.common.async.BCcAbstractAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.common.async.BCiAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.async.BCiTransactionalAsyncProcessTaskExecutor;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProcessContext;
import com.bcpraha.common.util.cache.process.BCiProcessCache;
import com.bcpraha.common.util.enums.BCnProcessState;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;

/**
 * <p>
 * Title: {@link BCcDummyAsyncProcessTaskExecutor}
 * </p>
 * <p>
 * Description: Dummy "async" (actually processes are executed synchronously) task executor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2024 12:14
 */
public class BCcDummyAsyncProcessTaskExecutor extends BCcAbstractAsyncProcessTaskExecutor implements
		BCiTransactionalAsyncProcessTaskExecutor, BCiAsyncProcessTaskExecutor,
		ApplicationContextAware {

	private BCiProcessCache<BCcProcessTask<?>> processCache;
	private BCiSystemDAO systemDAO;

	@Override
	protected Class<? extends BCiCommonAsyncProcessTaskExecutor> getExecutorClass() {
		return BCcDummyAsyncProcessTaskExecutor.class;
	}

	@Override
	public void setApplicationContext(@NonNull ApplicationContext aApplicationContext) throws BeansException {

		@SuppressWarnings("unchecked")
		BCiProcessCache<BCcProcessTask<?>> internalProcessCache = aApplicationContext.getBean(BCiProcessCache.class);
		processCache = internalProcessCache;

		systemDAO = aApplicationContext.getBean(BCiSystemDAO.class);

		super.setApplicationContext(aApplicationContext);
	}

	@Override
	public <T> String createAsyncProcessTask(BCiAsyncProcessTaskExecutorCommand<T> aCommand, BCiProcessContext aProcessContext) {
		BCcProcessTask<T> processTask = BCcProcessTask.createInstance(aProcessContext);
		String pId = this.processCache.addProcess(processTask);

		Exception exception = null;
		try {
			systemDAO.flush();
			aCommand.execute(processTask);
			systemDAO.flush();
		}
		catch (Exception aException) {
			exception = aException;
		}
		if (exception != null) {
			processTask.setProcessState(BCnProcessState.FAILED);
			processTask.setException(exception);
		}
		else {
			processTask.setProcessState(BCnProcessState.FINISHED);
		}

		return pId;
	}

	@Override
	public <T> void startAsyncProcessTask(BCcProcessTask<T> aProcessTask, BCiAsyncProcessTaskExecutorCommand<T> aCommand) {
		throw new IllegalArgumentException("Async execution is not supported!");
	}
}
