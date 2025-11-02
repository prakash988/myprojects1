package com.bcpraha.prj.sdbp.bl.core.extsys.common;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datamng.exception.BCxDataParserException;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.sdbp.bl.common.to.extsys.BCcgdExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.sdbp.bl.common.to.extsys.BCigdExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.sdbp.bl.core.extsys.BCiExternalSystemCoreService;
import com.bcpraha.prj.sdbp.bl.core.extsys.BCiExternalSystemNotificationMailService;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonProvider}
 * </p>
 * <p>
 * Description: External common provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 10:38
 */
public abstract class BCcExternalCommonProvider implements BCiExternalCommonProvider, ApplicationContextAware {

	protected static final String TIME_FORMAT = "HH:mm:ss";

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiExternalSystemNotificationMailService extsysNotificationMailService;

	@Autowired
	private BCiExternalSystemCoreService externalSystemCoreService;

	private BCcDataId externalSystemId;

	private ApplicationContext applicationContext;

	@Override
	public final BCcDataId getExternalSystemId() {
		return externalSystemId;
	}

	/**
	 * Gets the external system code
	 *
	 * @return the external system code
	 */
	protected abstract BCnExternalSystemType getExternalSystemType();

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		this.applicationContext = aApplicationContext;
	}

	/**
	 * @return the applicationContext
	 */
	protected final ApplicationContext getApplicationContext() {
		return applicationContext;
	}

	/**
	 * Initializes the external system provider
	 */
	@PostConstruct
	protected void initialize() {
		initializeProvider();
	}

	/**
	 * Initializes the external system provider
	 */
	protected void initializeProvider() {

		externalSystemId = getTransactionalConcurrencyMediator().execute(() -> {
			BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
			BCnExternalSystemType externalSystemType = getExternalSystemType();
			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(externalSystemType);
			return externalSystemEO.getExternalSystemId();

		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "External provider init");

	}

	protected void sendNotificationEmail(
			final String aOperationName,
			String aUserName,
			String aCcField,
			Throwable aThrowable,
			int aEntryCount,
			String[] aFailedLines,
			String aAdditionalInfo,
			Long aOperationStartMillis,
			Long aOperationEndMillis,
			boolean aIsHighPriority) {

		final BCigdExternalSystemNotificationEmailDataOTO extsysNotificationEmailDataOTO = new BCcgdExternalSystemNotificationEmailDataOTO();
		extsysNotificationEmailDataOTO.setOperationName(aOperationName);
		extsysNotificationEmailDataOTO.setUserName(aUserName);
		extsysNotificationEmailDataOTO.setCcField(aCcField);
		extsysNotificationEmailDataOTO.setStackTrace(aThrowable == null ? StringUtils.EMPTY : ExceptionUtils.getStackTrace(aThrowable));
		extsysNotificationEmailDataOTO.setSuccessfulEntryCount(String.valueOf(aEntryCount));
		extsysNotificationEmailDataOTO.setFailedLineNumbers(aFailedLines);
		extsysNotificationEmailDataOTO.setAdditionalInformation(aAdditionalInfo);
		extsysNotificationEmailDataOTO.setOperationDuration(formatOperationDuration(aOperationStartMillis, aOperationEndMillis));
		extsysNotificationEmailDataOTO.setHighPriority(aIsHighPriority);

		try {
			transactionalConcurrencyMediator.execute(() -> {
				getLogger().info("Sending notification email...");
				extsysNotificationMailService.sendEmail(() -> extsysNotificationEmailDataOTO);

			}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, aOperationName + " - email notification");
		}
		catch (Throwable t) {
			log.error("Sending of the extsys notification email has failed! OperationName: [" + aOperationName + "]", t);
		}
	}

	/**
	 * Formats the duration of the operation (mi:ss,zzz)
	 *
	 * @param aStartMillis start (in milliseconds)
	 * @param aEndMillis end (in milliseconds)
	 * @return formatted operation duration
	 */
	private String formatOperationDuration(Long aStartMillis, Long aEndMillis) {
		if (aStartMillis == null || aEndMillis == null) {
			return null;
		}

		long durationMillis = aEndMillis - aStartMillis;
		long allSeconds = TimeUnit.MILLISECONDS.toSeconds(durationMillis);

		long minutes = TimeUnit.MILLISECONDS.toMinutes(durationMillis);
		long seconds = allSeconds - TimeUnit.MINUTES.toSeconds(minutes);
		long milliseconds = durationMillis - (TimeUnit.SECONDS.toMillis(allSeconds));

		String operationDurationString = String.format("%d:%02d,%03d", minutes, seconds, milliseconds);

		return operationDurationString;
	}

	/**
	 * Gets the logger
	 *
	 * @return the logger
	 */
	protected final Logger getLogger() {
		return log;
	}

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	/* Supportive services */

	/**
	 * Logs operation of the external system
	 *
	 * @param aExternalSystemId Identifier of the external system
	 * @param aUserId Identifier of the user
	 * @param aOperationType Type of the operation
	 * @param aOperationResult Operation result
	 * @param aDocumentId Identifier of the associated document
	 * @return The identifier of the external system log
	 */
	protected BCcDataId logExternalSystemOperation(
			final BCcDataId aExternalSystemId,
			final BCcDataId aUserId,
			final BCnExternalSystemOperationType aOperationType,
			final String aOperationResult,
			final BCcDataId aDocumentId) {

		BCcDataId result = getTransactionalConcurrencyMediator().execute(
				() -> externalSystemCoreService.logExternalSystemOperation(
						aExternalSystemId,
						aUserId,
						aOperationType,
						aOperationResult,
						aDocumentId),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"External provider - log external operation");

		return result;
	}

	protected void updateExternalSystemLog(
			final BCcDataId aExternalSystemLogId,
			final String aOperationResult,
			final String aOperationUserFriendlyResult) {

		if (StringUtils.isEmpty(aOperationResult)) {
			return;
		}

		getTransactionalConcurrencyMediator().execute(
				() -> externalSystemCoreService.updateExternalSystemLog(
						aExternalSystemLogId,
						aOperationResult,
						aOperationUserFriendlyResult),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"External provider - update external system log");
	}

	protected StringBuilder appendMessage(StringBuilder aViolationCollector, String aMsg) {

		if (aViolationCollector.length() > 0) {
			aViolationCollector.append("\n\n");
		}

		//@formatter:off
		aViolationCollector
				.append(BCsCommonUtils.formatDateTime(new Date(), TIME_FORMAT, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()))
				.append(" ")
				.append(aMsg);
		//@formatter:on

		return aViolationCollector;
	}

	protected <T, V extends BCiExternalDataIdentifier> void importExternalPageableData(
			final BCiSessionUser aSessionUser,
			BCcProcessTask<BCcDataId> aProcessTask,
			final BCcDataId aExternalSystemLogId,
			Long aDataSize,
			final BCiExternalCommonPageableImportProvider<T, V> aExternalCommonPageableImportProvider,
			final StringBuilder aViolationCollector,
			final String aPageCommandDescription) {

		final BCiPlanningParameterResolver planningParameterResolver = getApplicationContext().getBean(
				BCiPlanningParameterResolver.class);

		final BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, aDataSize);
		final AtomicReference<V> externalDataIdentifierReference = new AtomicReference<>(null);
		if (aProcessTask != null) {
			aProcessTask.setMessage(null);
		}

		try {

			int i = 0;
			boolean someDataImported;
			do {
				someDataImported = importExternalDataPage(
						aSessionUser,
						aExternalCommonPageableImportProvider,
						planningParameterResolver,
						aExternalSystemLogId,
						aViolationCollector,
						progressHolder,
						externalDataIdentifierReference);
				if (someDataImported) {
					appendMessage(aViolationCollector, "Page [" + i++ + "] finished!");
					updateExternalSystemLog(aExternalSystemLogId, aViolationCollector.toString(), null);
				}
			}
			while (someDataImported);

			Long processedCarCount = getTransactionalConcurrencyMediator().execute(
					() -> externalSystemCoreService.countProcessedCars(aExternalSystemLogId),
					BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"External data import - after import data analysis");

			appendMessage(aViolationCollector, "Import done! [" + processedCarCount
					+ "] entries have been processed.\n\t Engaging after-import operation...");

			getTransactionalConcurrencyMediator().execute(
					() -> aExternalCommonPageableImportProvider.afterImport(aViolationCollector),
					BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					aPageCommandDescription + " - after import");

		}
		catch (Throwable e) {
			handleException("The import has failed! See inner exception for detail...", e, aViolationCollector, false);
		}
		finally {
			appendMessage(aViolationCollector, "Done!");
			updateExternalSystemLog(aExternalSystemLogId, aViolationCollector.toString(), null);
		}
	}

	private <T, V extends BCiExternalDataIdentifier> Boolean importExternalDataPage(
			BCiSessionUser aSessionUser,
			BCiExternalCommonPageableImportProvider<T, V> aExternalCommonPageableImportProvider,
			BCiPlanningParameterResolver aPlanningParameterResolver,
			final BCcDataId aExternalSystemLogId,
			StringBuilder aViolationCollector,
			BCiProgressHolder aProgressHolder,
			AtomicReference<V> aDataIdentifierReference) {


		V externalDataIdentifier = aExternalCommonPageableImportProvider.importExternalData(
				aSessionUser,
				aPlanningParameterResolver,
				aExternalSystemLogId,
				aViolationCollector,
				aProgressHolder,
				aDataIdentifierReference.get());

		aDataIdentifierReference.set(externalDataIdentifier);
		return externalDataIdentifier != null;
	}

	protected void handleException(String aMsg, Throwable aE, StringBuilder aViolationCollector, boolean aThrowLocalizibleException)
			throws BCxDataParserException {

		//@formatter:off
		aViolationCollector
				.append("\n\n")
				.append(BCsCommonUtils.formatDateTime(new Date(), TIME_FORMAT, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()))
				.append(" [FATAL] ")
				.append(aMsg)
				.append("\n")
				.append(aE.toString());
		//@formatter:on

		if (aThrowLocalizibleException) {
			throw BCsExceptionFactory.localizableException(aMsg, (Exception) aE);
		}
		else {
			throw new BCxDataParserException(aMsg, aE);
		}
	}

}
