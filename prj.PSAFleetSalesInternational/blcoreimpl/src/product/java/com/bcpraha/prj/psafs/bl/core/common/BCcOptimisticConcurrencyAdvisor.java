package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Random;

import org.hibernate.exception.LockAcquisitionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.CannotAcquireLockException;
import org.springframework.orm.hibernate5.HibernateOptimisticLockingFailureException;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCsLogUtils;
import com.bcpraha.common.spring.common.aop.BCiCommonAdvisedCommand;
import com.bcpraha.common.spring.orm.concurrency.BCcAbstractConcurrencyAdvisor;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;

/**
 * <p>
 * Title: {@link BCcOptimisticConcurrencyAdvisor}
 * </p>
 * <p>
 * Description: Default concurrency advisor implementation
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
 * @date 10. 2. 2014 13:20:02
 */
@Component
public class BCcOptimisticConcurrencyAdvisor extends BCcAbstractConcurrencyAdvisor {

	private static final Random RND = new Random();

	private final Logger log = LoggerFactory.getLogger(BCcOptimisticConcurrencyAdvisor.class);

	@Override
	protected <T> T handleDeadlockConcurrency(BCiCommonAdvisedCommand<T> aCommand) throws Throwable {
		T result = handleDeadlockConcurrency(aCommand, getTimeoutMillis(), 2);
		return result;
	}

	/**
	 * @param aCommand a command to execute ()
	 * @param aTimeoutMillis a number of milliseconds to timeout in
	 * @param <T> the return type
	 * @return result of the command
	 * @throws Throwable t
	 */
	private <T> T handleDeadlockConcurrency(BCiCommonAdvisedCommand<T> aCommand, long aTimeoutMillis, int aMinimalRepetitionCount)
			throws Throwable {

		int dlCounter = 0;
		long startTime = System.currentTimeMillis();
		long elapsed = 0;
		T result = null;

		while (elapsed < aTimeoutMillis) {
			try {
				result = aCommand.execute();
				break;
			}
			catch (Exception e) {

				// We have to catch both the Spring and the Hibernate exception. Spring usually
				// wraps the Hibernate exception in his own but only if the exception is thrown in
				// @Repository annotated class.
				if (e instanceof CannotAcquireLockException || e instanceof LockAcquisitionException
						|| e instanceof HibernateOptimisticLockingFailureException) {

					elapsed = System.currentTimeMillis() - startTime;
					if (elapsed >= aTimeoutMillis && dlCounter >= aMinimalRepetitionCount) {
						BCsLogUtils.logWarnMessage(BCsConcurrencyUtils.class, "Deadlock concurrent retries timed out! Number of tries: "
								+ dlCounter);
						throw e;
					}
					dlCounter++;
					log.info("Deadlocked on [" + aCommand.getDescription() + "]! Try #" + dlCounter + ", timing out in " + (aTimeoutMillis - elapsed)
							+ " msec");

					try {
						Thread.sleep(RND.nextInt(300));
					}
					catch (InterruptedException e1) {
						Thread.currentThread().interrupt();
						throw new RuntimeException(e1);
					}
				}
				else {
					throw e;
				}
			}
		}

		return result;
	}

}
