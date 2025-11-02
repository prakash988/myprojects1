package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;

import javax.annotation.PostConstruct;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.exception.BCxDataParserException;
import com.bcpraha.common.util.datamng.parser.BCiDataParser;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCcgdExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCigdExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotificationMailService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonProvider}
 * </p>
 * <p>
 * Description: External common provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 243 $
 * @date 8.3.2013 11:44:10
 */
public abstract class BCcExternalCommonProvider implements BCiExternalCommonProvider {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiExternalSystemCoreService externalSystemCoreService;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiExternalSystemNotificationMailService extsysNotificationMailService;

	private Map<BCnMandant, BCcDataId> externalSystemMap;

	@Override
	public final BCcDataId getExternalSystemId(BCnMandant aMandant) {
		BCcDataId externalSystemId = externalSystemMap.get(aMandant);
		if (externalSystemId == null) {
			throw new IllegalStateException("The external system identifier was not defined for the mandant [" + aMandant + "]!");
		}

		return externalSystemId;
	}

	/**
	 * @param aSessionUser session user
	 * @param aSourcePath source path
	 * @param aFilePattern file pattern
	 * @param aArchivePath archive path
	 * @param aParser parser
	 * @param aBufferThreshold buffer treshold
	 * @param aStreamLoader stream loader
	 * @param aTotalCountProvider total count provider
	 * @param aDataImporter data importer
	 * @param aExternalSystemOperationLogger external system operation logger
	 * @param aNotificationEmailSender notification email sender
	 * @param aProcessTask process task
	 * @param <S> interface of class that is filled from file
	 */
	protected <S> void importData(
			BCiSessionUser aSessionUser,
			String aSourcePath,
			String aFilePattern,
			String aArchivePath,
			BCiDataParser<S, ?> aParser,
			final int aBufferThreshold,
			Function<Path, InputStream> aStreamLoader,
			Function<Integer, Long> aTotalCountProvider,
			BCiDataImporter<S> aDataImporter,
			Consumer<Integer> aExternalSystemOperationLogger,
			BCiNotificationEmailSender aNotificationEmailSender,
			final BCcProcessTask<BCcDataId> aProcessTask) {

		if (StringUtils.isEmpty(aSourcePath) && StringUtils.isEmpty(aFilePattern)) {
			log.warn("Source path and file pattern for the import are empty!");
			return;
		}

		Set<Path> pathSet = BCsExternalProviderUtils.resolvePathSet(aSourcePath, aFilePattern);
		Path archivePath = StringUtils.isNotEmpty(aArchivePath) ? BCsCommonUtils.getResourcePath(aArchivePath) : null;

		for (Path filePath : pathSet) {

			int entryCount = 0;
			String[] failedLines = new String[0];
			Throwable t = null;
			StringBuilder violationCollector = new StringBuilder();
			long startMillis = System.currentTimeMillis();

			try (BufferedInputStream is = new BufferedInputStream(aStreamLoader.apply(filePath))) {

				aProcessTask.setMessage(BCsLocalizator.getText(BCrgPSAFSBundle.EXTSYS_MESSAGE_PROCESSINGFILES));

				int count = aParser.resolveRecordCount(is);
				Long total = aTotalCountProvider.apply((int) ((count) / (double) aBufferThreshold) + 1);

				BCiProgressHolder progressHolder = new BCcProgressHolder(aProcessTask, total);

				aProcessTask.setMessage(null);

				aDataImporter.doImport(is, aParser, progressHolder, violationCollector);

				entryCount = aParser.getParsedEntryCount();
				failedLines = aParser.getFailedLineNumbers();

				aExternalSystemOperationLogger.accept(entryCount);

			}
			catch (Throwable e) {
				t = e;
				throw new BCxDataParserException("Data import failed! See inner exception for details...", e);
			}
			finally {
				if (t == null) {
					try {
						BCsExternalProviderUtils.archive(aSessionUser, archivePath, filePath);
					}
					catch (Throwable aException) {
						t = aException;
					}
				}

				long endMillis = System.currentTimeMillis();
				String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);
				aNotificationEmailSender.send(
						t,
						entryCount,
						failedLines,
						violationCollector.toString().replace("\n", "<br/>"),
						operationDuration);
			}
		}
	}

	/**
	 * Gets the external system code for the given mandant
	 *
	 * @param aMandant Mandant
	 * @return the external system code
	 */
	protected abstract String getExternalSystemCode(BCnMandant aMandant);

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
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		externalSystemMap = new HashMap<>();

		for (BCnMandant mandant : BCnMandant.values()) {
			String externalSystemCode = getExternalSystemCode(mandant);
			if (externalSystemCode == null) {
				continue;
			}

			BCcMandantEO mandantEO = systemDAO.getMandant(mandant);

			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(mandantEO.getMandantId(), externalSystemCode);
			externalSystemMap.put(mandant, externalSystemEO.getExternalSystemId());
		}
	}

	/* Supportive services */

	/**
	 * Logs operation of the external system
	 *
	 * @param aExternalSystemId Identifier of the external system
	 * @param aUserId Identifier of the user
	 * @param aOperationType Type of the operation
	 * @param aDataExportType Data export type
	 * @param aRecordCount Number of processed records
	 * @param aDocumentId Identifier of the associated document
	 * @return The identifier of the external system log
	 */
	protected BCcDataId logExternalSystemOperation(
			final BCcDataId aExternalSystemId,
			final BCcDataId aUserId,
			final BCnExternalSystemOperationType aOperationType,
			final BCnExternalSystemDataExportType aDataExportType,
			final int aRecordCount,
			final BCcDataId aDocumentId) {

		BCcDataId result = transactionalConcurrencyMediator.execute(
				() -> externalSystemCoreService.logExternalSystemOperation(
						aExternalSystemId,
						aUserId,
						aOperationType,
						aDataExportType,
						aRecordCount,
						aDocumentId),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"External provider - log external operation");

		return result;
	}

	protected void sendNotificationEmail(
			BCnMandant aMandant,
			final String aOperationName,
			String aUserName,
			String aCcField,
			Throwable aThrowable,
			int aEntryCount,
			String[] aFailedLines,
			String aAdditionalInfo,
			String aOperationDuration,
			boolean aIsHighPriority) {

		int peugeotCount;
		int citroenCount;
		int dsCount;
		String[] peugeotFailedLines;
		String[] citroenFailedLines;
		String[] dsFailedLines;

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			peugeotCount = aEntryCount;
			peugeotFailedLines = aFailedLines;
			citroenCount = 0;
			citroenFailedLines = new String[0];
			dsCount = 0;
			dsFailedLines = new String[0];
		}
		else if (BCnMandant.CITROEN.equals(aMandant)) {
			peugeotCount = 0;
			peugeotFailedLines = new String[0];
			citroenCount = aEntryCount;
			citroenFailedLines = aFailedLines;
			dsCount = 0;
			dsFailedLines = new String[0];
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			peugeotCount = 0;
			peugeotFailedLines = new String[0];
			citroenCount = 0;
			citroenFailedLines = new String[0];
			dsCount = aEntryCount;
			dsFailedLines = aFailedLines;
		}
		else {
			throw new IllegalStateException("Unsupported mandant [" + aMandant + "]");
		}

		sendNotificationEmail(
				aOperationName,
				aUserName,
				aCcField,
				aThrowable,
				peugeotCount,
				citroenCount,
				dsCount,
				peugeotFailedLines,
				citroenFailedLines,
				dsFailedLines,
				aAdditionalInfo,
				aOperationDuration,
				aIsHighPriority);

	}

	protected void sendNotificationEmail(
			final String aOperationName,
			String aUserName,
			String aCcField,
			Throwable aThrowable,
			int aPeugeotEntryCount,
			int aCitroenEntryCount,
			int aDsEntryCount, String[] aPeugeotFailedLines,
			String[] aCitroenFailedLines,
			String[] aDsFailedLines,
			String aAdditionalInfo,
			String aOperationDuration,
			boolean aIsHighPriority) {

		final BCigdExternalSystemNotificationEmailDataOTO extsysNotificationEmailDataOTO = new BCcgdExternalSystemNotificationEmailDataOTO();
		extsysNotificationEmailDataOTO.setOperationName(aOperationName);
		extsysNotificationEmailDataOTO.setUserName(aUserName);
		extsysNotificationEmailDataOTO.setCcField(aCcField);
		extsysNotificationEmailDataOTO.setStackTrace(aThrowable == null ? StringUtils.EMPTY : ExceptionUtils.getStackTrace(aThrowable));
		extsysNotificationEmailDataOTO.setPeugeotSuccessfulEntryCount(String.valueOf(aPeugeotEntryCount));
		extsysNotificationEmailDataOTO.setCitroenSuccessfulEntryCount(String.valueOf(aCitroenEntryCount));
		extsysNotificationEmailDataOTO.setDsSuccessfulEntryCount(String.valueOf(aDsEntryCount));
		extsysNotificationEmailDataOTO.setPeugeotFailedLineNumbers(aPeugeotFailedLines);
		extsysNotificationEmailDataOTO.setCitroenFailedLineNumbers(aCitroenFailedLines);
		extsysNotificationEmailDataOTO.setDsFailedLineNumbers(aDsFailedLines);
		extsysNotificationEmailDataOTO.setAdditionalInformation(aAdditionalInfo);
		extsysNotificationEmailDataOTO.setOperationDuration(aOperationDuration);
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
	 * Gets external systemn core service
	 *
	 * @return external systemn core service
	 */
	protected final BCiExternalSystemCoreService getExternalSystemCoreService() {
		return externalSystemCoreService;
	}

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}
}
