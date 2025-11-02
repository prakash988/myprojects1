package com.bcpraha.prj.hdsm.bl.core.common;

import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;

/**
 * <p>
 * Title: {@link BCcCommonConcurrencyAdvisor}
 * </p>
 * <p>
 * Description: Common concurrency advisor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 10. 2. 2014 13:15:45
 */
public abstract class BCcCommonConcurrencyAdvisor implements BCiCommonConcurrencyAdvisor {

	private static final long TIMEOUT_MILLIS = 7000;

	@Override
	public final <T> T executeAdvised(BCiCommonAdvisedCommand<T> aCommand) throws Throwable {

		T result = handleDeadlockConcurrency(aCommand);

		return result;
	}

	/**
	 * @param aCommand a command to execute
	 * @param <T> type of the command
	 * @return a result of the command execution
	 */
	@Override
	public final <T> T executeAdvisedWrapped(BCiCommonAdvisedCommand<T> aCommand) {

		T result;
		try {
			result = executeAdvised(aCommand);
		}
		catch (Throwable t) {
			// BCsLogUtils.logErrorMessage(getClass(), t);
			if (t instanceof RuntimeException) {
				throw (RuntimeException) t;
			}
			throw new RuntimeException(t);
		}

		return result;
	}

	/**
	 * Handles the deadlock concurrency
	 *
	 * @param aCommand the command
	 * @param <T> the parameter
	 * @return the result
	 * @throws Throwable the exception
	 */
	protected <T> T handleDeadlockConcurrency(BCiCommonAdvisedCommand<T> aCommand) throws Throwable {
		T result = BCsConcurrencyUtils.handleDeadlockConcurrency(aCommand, TIMEOUT_MILLIS);
		return result;
	}

}
