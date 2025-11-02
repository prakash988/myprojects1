package com.bcpraha.prj.psafs.bl.core.extsys.common;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.common.LoggerFactory;
import net.schmizz.sshj.sftp.SFTPClient;
import net.schmizz.sshj.transport.verification.PromiscuousVerifier;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeoutException;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;

/**
 * <p>
 * Title: {@link BCsSFTPUtils}
 * </p>
 * <p>
 * Description: SFTP utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 10:18
 */
public class BCsSFTPUtils {

	@FunctionalInterface
	public interface BCiSFTPExecutor<T> {

		/**
		 * @param aSSHClient ssh client
		 * @param aData data
		 * @throws Exception e
		 */
		void execute(SFTPClient aSSHClient, T aData) throws Exception;

	}

	@FunctionalInterface
	public interface BCiSFTPFailureStrategy {

		/**
		 * @param aAttempt previous attempt
		 * @param aException exception
		 * @param aLogger logger
		 * @return whether the failed execution should be repeated
		 * @throws BCxSFTPException sftp exception
		 */
		boolean repeatExecution(int aAttempt, Throwable aException, Logger aLogger) throws BCxSFTPException;

	}

	/**
	 * Execute SFTP operation. The operation must be atomic!
	 *
	 * @param <T> data type
	 * @param aHost host
	 * @param aUserName user name
	 * @param aPassword password
	 * @param aSFTPExecutor the SFTP executor
	 * @param aSFTPFailureStrategy failure strategy
	 * @param aData data - contains unprocessed data
	 * @param aLogger logger
	 * @throws BCxSFTPException sftp exception
	 */
	public static <T> void executeSFTPOperation(
			String aHost,
			String aUserName,
			String aPassword,
			BCiSFTPExecutor<T> aSFTPExecutor,
			BCiSFTPFailureStrategy aSFTPFailureStrategy,
			Collection<T> aData,
			Logger aLogger) throws BCxSFTPException {

		if (aData == null || aData.isEmpty()) {
			return;
		}

		boolean execute = true;
		int attempt = 0;
		while (execute) {
			attempt++;
			try {
				executeSFTPOperation(
						aHost,
						aUserName,
						aPassword,
						aSFTPExecutor,
						aData,
						aLogger);
				execute = false;
			}
			catch (Throwable aException) {
				if (aLogger != null) {
					aLogger.error("The sftp operation has failed! Attempts : " + attempt, aException);
				}

				execute = !aData.isEmpty() && aSFTPFailureStrategy.repeatExecution(attempt, aException, aLogger);
			}
		}
	}

	private static <T> void executeSFTPOperation(
			String aHost,
			String aUserName,
			String aPassword,
			BCiSFTPExecutor<T> aSFTPExecutor,
			Collection<T> aData,
			Logger aLogger) throws Exception {

		try (SSHClient sshClient = new SSHClient()) {

			sshClient.addHostKeyVerifier(new PromiscuousVerifier());
			sshClient.connect(aHost);

			sshClient.authPassword(aUserName, aPassword);
			try (SFTPClient sftp = sshClient.newSFTPClient()) {
				Iterator<T> iterator = aData.iterator();
				while (iterator.hasNext()) {
					aSFTPExecutor.execute(sftp, iterator.next());
					iterator.remove();

					if (aLogger != null) {
						aLogger.info("The sftp operation has been successfully finished!");
					}
				}
			}
		}
	}

	/**
	 * Creates SFTP logger factory
	 *
	 * @param aLogger logger
	 * @return logger factory
	 */
	public static LoggerFactory createSFTPLoggerFactory(Logger aLogger) {

		LoggerFactory loggerFacotry = new LoggerFactory() {
			@Override
			public Logger getLogger(String aName) {
				return aLogger;
			}

			@Override
			public Logger getLogger(Class<?> aClazz) {
				return aLogger;
			}
		};

		return loggerFacotry;
	}

	/**
	 * Gets simple failure strategy
	 *
	 * @param aMaxAttempts max attempts
	 * @return strategy
	 */
	public static BCiSFTPFailureStrategy getSimpleFailureStrategy(int aMaxAttempts) {

		return (aAttempts, aException, aLogger) -> {

			if (aAttempts >= aMaxAttempts) {
				throw new BCxSFTPException("SFTP operation failed! Failed attempt count : [" + aAttempts + "]", aException);
			}

			try {
				Thread.sleep(5000);
				return true;
			}
			catch (InterruptedException aE) {
				Thread.currentThread().interrupt();
				throw new BCxSFTPException("SFTP operation failed! Failed attempt count : [" + aAttempts + "]", aE);
			}
		};

	}

	/**
	 * Gets simple failure strategy
	 *
	 * @param aMaxAttempts max attempts
	 * @return strategy
	 */
	public static BCiSFTPFailureStrategy getDefensiveTimeoutStrategy(int aMaxAttempts) {

		return (aAttempts, aException, aLogger) -> {

			if (aAttempts >= aMaxAttempts) {
				throw new BCxSFTPException("SFTP operation failed! Failed attempt count : [" + aAttempts + "]", aException);
			}

			int i = ExceptionUtils.indexOfType(aException, TimeoutException.class);
			int mills = i > -1 ? aAttempts * 600000 : 5000;

			try {
				Thread.sleep(mills);
				return true;
			}
			catch (InterruptedException aE) {
				Thread.currentThread().interrupt();
				throw new BCxSFTPException("SFTP operation failed! Failed attempt count : [" + aAttempts + "]", aE);
			}
		};

	}

}
