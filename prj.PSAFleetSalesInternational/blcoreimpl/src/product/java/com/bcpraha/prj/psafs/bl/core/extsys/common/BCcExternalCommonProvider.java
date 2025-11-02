package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.apache.commons.compress.utils.FileNameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.exception.BCxDataParserException;
import com.bcpraha.common.util.datamng.exception.BCxDataProcessorException;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customer.psa.incidmgmt.reporting.BCiPsaIncidentReporter;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCcgdExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCigdExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.BCiParallelStreamProvider;
import com.bcpraha.prj.psafs.bl.core.common.BCiTransactionalOptimisticConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotificationMailService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotificationService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.incident.BCnPsaIncidentMessageDefinition;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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
public abstract class BCcExternalCommonProvider implements BCiExternalCommonProvider, ApplicationContextAware {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiTransactionalOptimisticConcurrencyMediator transactionalOptimisticConcurrencyMediator;

	@Autowired
	private BCiExternalSystemNotificationMailService extsysNotificationMailService;

	@Autowired
	private BCiExternalSystemNotificationService notificationService;

	@Autowired
	private BCiPsaIncidentReporter psaIncidentReporter;

	@Autowired
	private BCiParallelStreamProvider parallelStreamProvider;

	private BCcDataId externalSystemId;

	private ApplicationContext applicationContext;

	@Override
	public final BCcDataId getExternalSystemId() {
		if (externalSystemId == null) {
			throw new IllegalStateException("The external system identifier was not defined for the provider!");
		}

		return externalSystemId;
	}

	@Override
	public boolean resolveIsExternalSystemSupported(BCcDataId aMarketMandantId) {
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
				getExternalSystemId(),
				aMarketMandantId);

		if (externalSystemConfigurationEO == null) {
			return false;
		}

		return externalSystemConfigurationEO.isExternalSystemSupported();
	}

	protected <Result extends BCiExternalImportResult<?>> void importDataFromFile(
			BCiSessionUser aSessionUser,
			final BCcProcessTask<BCcDataId> aProcessTask,
			String aSourcePath,
			String aFilePattern,
			String aArchivePath,
			String aMimeType,
			boolean aUseTempDirectory,
			boolean aRemoveProcessedFile,
			boolean aParallelFileProcessingSupported,
			BCiProgressHolderResolver aProgressHolderResolver,
			BiFunction<BCcDataId, BCiExternalImportInitConfiguration.BCiExternalImportSourceMetadataResolver, Result> aResultResolver,
			BCiDataImportCommand<Result> aImportCommand,
			Consumer<Result> aAfterImportCommand,
			Consumer<Collection<Result>> aBulAfterImportCommand) {

		if (StringUtils.isEmpty(aSourcePath) && StringUtils.isEmpty(aFilePattern)) {
			log.warn("Source path and file pattern for the import are empty!");
			return;
		}

		String operationName = getExternalSystemType() + "-IMPORT";

		Set<Path> pathSet = BCsExternalProviderUtils.resolvePathSet(aSourcePath, aFilePattern);
		pathSet = BCsExternalProviderUtils.prepareInputFiles(
				aUseTempDirectory,
				operationName,
				pathSet,
				!aRemoveProcessedFile,
				aMimeType,
				aThrowable -> sendExceptionNotification(aSessionUser, operationName, aThrowable));

		if (pathSet.isEmpty()) {
			return;
		}

		Path archivePath = StringUtils.isNotEmpty(aArchivePath) ? BCsCommonUtils.getResourcePath(aArchivePath) : null;
		if (aParallelFileProcessingSupported) {

			Map<String, List<Path>> collect = pathSet.stream().collect(Collectors.groupingBy(e -> FileNameUtils.getBaseName(e.getFileName().toString())));

			parallelStreamProvider.executeParallelOperations(collect.entrySet(), aEntry -> {
				BCcProcessTask<BCcDataId> processTask = aProcessTask != null ? aProcessTask.createSubtask(aEntry.getKey()) : null;
				Set<Result> resulSet = new HashSet<>();
				Consumer<Result> afterImportCommand = resolveAfterImportCommand(aAfterImportCommand, aBulAfterImportCommand, resulSet);

				for (Path path : aEntry.getValue()) {
					importFile(
							aSessionUser,
							processTask,
							operationName,
							archivePath,
							aUseTempDirectory,
							aRemoveProcessedFile,
							path,
							aProgressHolderResolver,
							aResultResolver,
							aImportCommand,
							afterImportCommand);
				}

				executeBulkAfterImportCommand(aSessionUser, operationName, aBulAfterImportCommand, resulSet);

			}, aEntry -> operationName + " : " + aEntry.getKey());
		}
		else {
			Set<Result> resulSet = new HashSet<>();
			Consumer<Result> afterImportCommand = resolveAfterImportCommand(aAfterImportCommand, aBulAfterImportCommand, resulSet);
			for (Path filePath : pathSet) {
				importFile(
						aSessionUser,
						aProcessTask,
						operationName,
						archivePath,
						aUseTempDirectory,
						aRemoveProcessedFile,
						filePath,
						aProgressHolderResolver,
						aResultResolver,
						aImportCommand,
						afterImportCommand);
			}
			executeBulkAfterImportCommand(aSessionUser, operationName, aBulAfterImportCommand, resulSet);
		}
	}

	private <Result extends BCiExternalImportResult<?>> Consumer<Result> resolveAfterImportCommand(
			Consumer<Result> aAfterImportCommand,
			Consumer<Collection<Result>> aBulAfterImportCommand,
			Set<Result> aResultCollector) {

		if (aBulAfterImportCommand == null) {
			return aAfterImportCommand;
		}
		return (aResult -> {
			aResultCollector.add(aResult);
			if (aAfterImportCommand != null) {
				aAfterImportCommand.accept(aResult);
			}
		});
	}

	private <Result extends BCiExternalImportResult<?>> void executeBulkAfterImportCommand(
			BCiSessionUser aSessionUser,
			String aOperationName,
			Consumer<Collection<Result>> aBulkAfterImportCommand,
			Set<Result> aResultSet) {

		if (aBulkAfterImportCommand == null) {
			return;
		}

		String operationName = aOperationName != null ? aOperationName : "";
		operationName += "_After import process!";
		try {
			aBulkAfterImportCommand.accept(aResultSet);
		}
		catch (Throwable aThrowable) {
			sendExceptionNotification(aSessionUser, operationName, aThrowable);
			log.error("Bulg after import operation failed! ", aThrowable);
		}

	}

	private <Result extends BCiExternalImportResult<?>> void importFile(
			BCiSessionUser aSessionUser,
			final BCcProcessTask<BCcDataId> aProcessTask,
			String aOperationName,
			Path aArchivePath,
			boolean aUseTempDirectory,
			boolean aRemoveProcessedFile,
			Path aFilePath,
			BCiProgressHolderResolver aProgressHolderResolver,
			BiFunction<BCcDataId, BCiExternalImportInitConfiguration.BCiExternalImportSourceMetadataResolver, Result> aResultResolver,
			BCiDataImportCommand<Result> aImportCommand,
			Consumer<Result> aAfterImportCommand) {

		importFile(
				aSessionUser,
				aOperationName,
				aArchivePath,
				aUseTempDirectory,
				aRemoveProcessedFile,
				aFilePath,
				aResultResolver, (aPath, aResult) -> {
					try (BufferedInputStream is = new BufferedInputStream(BCsExternalProviderUtils.loadDataStream(aFilePath))) {
						aProcessTask.setMessage(BCsLocalizator.getText(BCrgPSAFSBundle.EXTSYS_MESSAGE_PROCESSINGFILES));
						BCiProgressHolder progressHolder = aProgressHolderResolver.resolveProgressHolder(is, aProcessTask);
						aProcessTask.setMessage(null);
						aImportCommand.processData(is, progressHolder, aResult, this::updateExternalSystemImportLog);
					}
					catch (Throwable aException) {
						throw new BCxDataParserException("Data import failed! See inner exception for details...", aException);
					}
				},
				aAfterImportCommand);
	}

	protected final <Result extends BCiExternalImportResult<?>> void importFile(
			BCiSessionUser aSessionUser,
			String aOperationName,
			Path aArchivePath,
			boolean aUseTempDirectory,
			boolean aRemoveProcessedFile,
			Path aFilePath,
			BiFunction<BCcDataId, BCiExternalImportInitConfiguration.BCiExternalImportSourceMetadataResolver, Result> aResultResolver,
			BiConsumer<Path, Result> aFileConsumer,
			Consumer<Result> aAfterImportCommand) {

		Result result;
		try {
			result = createImportResult(aSessionUser, aFilePath, aResultResolver);
		}
		catch (Throwable aThrowable) {
			sendExceptionNotification(aSessionUser, aOperationName, aThrowable);
			log.error("Import result cration failed! ", aThrowable);
			return;
		}

		Throwable t = null;
		long startMillis = System.currentTimeMillis();

		try {
			aFileConsumer.accept(aFilePath, result);
			updateExternalSystemImportLog(result, true);
			if (aAfterImportCommand != null) {
				aAfterImportCommand.accept(result);
			}

			BCsExternalProviderUtils.archive(aSessionUser, aArchivePath, aFilePath, !aRemoveProcessedFile);
			if ((aUseTempDirectory || aRemoveProcessedFile) && Files.exists(aFilePath)) {
				Files.delete(aFilePath);
			}
		}
		catch (Throwable aThrowable) {
			t = aThrowable;
			throw new BCxDataProcessorException("Data import failed! See inner exception for details...", aThrowable);
		}
		finally {
			long endMillis = System.currentTimeMillis();
			String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);

			sendNotification(
					aOperationName,
					aSessionUser.getUserDisplayName(),
					null,
					t,
					result,
					operationDuration,
					t != null);
		}
	}

	private <Result> Result createImportResult(
			BCiSessionUser aSessionUser,
			Path aFilePath,
			BiFunction<BCcDataId, BCiExternalImportInitConfiguration.BCiExternalImportSourceMetadataResolver, Result> aResultResolver) {

		BCcDataId externalSystemLogId = createExternalSystemLog(
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_IMPORT,
				null,
				null,
				null);

		BCiExternalImportInitConfiguration.BCiExternalImportSourceMetadataResolver metadataResolver = aExternalImportSourceMetadataParser -> {
			try (BufferedInputStream is = new BufferedInputStream(BCsExternalProviderUtils.loadDataStream(aFilePath))) {
				String metadata = aExternalImportSourceMetadataParser.parseMetadata(is);
				return metadata;
			}
			catch (Throwable e) {
				throw new BCxDataParserException("Metadata parsing failed! See inner exception for details...", e);
			}
		};

		Result result = aResultResolver.apply(externalSystemLogId, metadataResolver);
		return result;
	}

	protected void exportData(
			BCiSessionUser aSessionUser,
			boolean aTestOutputPath,
			String aOutputPath,
			BCnExternalSystemDataExportType aDataExportType,
			BCiDataExportCommand aDataExportCommand,
			String aArchivePath) {

		if (aTestOutputPath) {
			if (StringUtils.isEmpty(aOutputPath)) {
				return;
			}

			Path path = Paths.get(aOutputPath);
			if (!Files.isDirectory(path)) {
				getLogger().info("Output path does not exist! [" + aOutputPath + "]");
				return;
			}
		}

		Throwable t = null;
		long startMillis = System.currentTimeMillis();

		Path archivePath = StringUtils.isNotEmpty(aArchivePath) ? BCsCommonUtils.getResourcePath(aArchivePath) : null;
		try {
			BCiExternalExportResult externalExportResult = aDataExportCommand.exportData(this::createExternalSystemLog, aDataExportType);
			if (externalExportResult != null) {
				BCsExternalProviderUtils.archive(aSessionUser, archivePath, externalExportResult.getData());
			}
		}
		catch (Throwable e) {
			t = e;
			throw new BCxInvalidDataException("Data export failed! See inner exception for details...", e);
		}
		finally {
			long endMillis = System.currentTimeMillis();
			String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);

			/* HPTASK simon.kohout 24.10.2020 14:04 add statistics? */
			sendNotification(
					getExternalSystemType() + " EXPORT",
					aSessionUser.getUserDisplayName(),
					null,
					t,
					StringUtils.EMPTY,
					operationDuration,
					false);
		}

	}

	/**
	 * Gets the external system code for the given external system
	 *
	 * @return the external system code
	 */
	protected abstract BCnExternalSystemType getExternalSystemType();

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
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		externalSystemId = getTransactionalConcurrencyMediator().execute(() -> {
			BCnExternalSystemType externalSystemType = getExternalSystemType();
			if (externalSystemType == null) {
				return null;
			}

			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(externalSystemType.getItemCode());
			return externalSystemEO.getExternalSystemId();
		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "External Provider init");

		Set<BCnExternalSystemNotificationType> supportedNotificationTypeSet = getSupportedNotificationTypeSet();
		if (!supportedNotificationTypeSet.isEmpty()) {
			notificationService.subscribe(this);
		}

	}

	@Override
	public void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId) {
	}


	/* Supportive services */

	/**
	 * Logs operation of the external system
	 *
	 * @param aUserId Identifier of the user
	 * @param aOperationType Type of the operation
	 * @param aDataExportType Data export type
	 * @param aRecordCount Number of processed records
	 * @param aDocumentId Identifier of the associated document
	 * @return The identifier of the external system log
	 */
	protected BCcDataId createExternalSystemLog(
			final BCcDataId aUserId,
			final BCnExternalSystemOperationType aOperationType,
			final BCnExternalSystemDataExportType aDataExportType,
			final Integer aRecordCount,
			final BCcDataId aDocumentId) {

		BCcDataId result = transactionalConcurrencyMediator.execute(
				() -> {

					BCiDaoManager daoManager = getDaoManager();

					BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
					BCiSystemDAO systemDAO = daoManager.getSystemDAO();
					BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

					BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(getExternalSystemId());
					BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);
					BCcDocumentEO documentEO = aDocumentId == null ? null : resourceDAO.getDocument(aDocumentId);

					Date currentDate = BCsDateTimeUtils.createCurrentDate();

					BCcExternalSystemLogEO externalSystemLogEO = new BCcExternalSystemLogEO();
					externalSystemLogEO.setExternalSystem(externalSystemEO);
					externalSystemLogEO.setOperationType(aOperationType);
					externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.PROCESS_RUNNING);
					externalSystemLogEO.setStartedAt(currentDate);
					externalSystemLogEO.setPerformedAt(currentDate);
					externalSystemLogEO.setPerformedBy(userEO);
					externalSystemLogEO.setDataExportType(aDataExportType);
					externalSystemLogEO.setProcessedRecordCount(aRecordCount);
					externalSystemLogEO.setDocument(documentEO);

					externalSystemLogEO = externalSystemDAO.insertExternalSystemLog(externalSystemLogEO);
					systemDAO.flush();

					return externalSystemLogEO.getExternalSystemLogId();

				},
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"External provider - log external operation");

		return result;
	}

	protected void updateExternalSystemImportLog(BCiExternalImportResult<?> aExternalImportResult, boolean aIsImportFinished) {
		transactionalConcurrencyMediator.execute(
				() -> {
					if (aExternalImportResult.getExternalSystemLogId() == null) {
						return;
					}

					BCiDaoManager daoManager = getDaoManager();

					BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
					BCiSystemDAO systemDAO = daoManager.getSystemDAO();

					BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
							aExternalImportResult.getExternalSystemLogId(),
							LockMode.PESSIMISTIC_WRITE);

					externalSystemLogEO.setProcessedRecordCount(aExternalImportResult.getProcessedRecordCount());
					externalSystemLogEO.setPerformedAt(BCsDateTimeUtils.createCurrentDate());

					Map<?, BCcExternalSystemLogItemEO> externalSystemLogItemMap = externalSystemLogEO.getExternalSystemLogItemCollection().stream()
							.collect(Collectors.toMap(
									e -> aExternalImportResult.resolveResultContext(
											e.getMarketId(),
											e.getMarketMandantId(),
											e.getDataContextCode()),
									e -> e));

					Set<BCcDataId> usedMarketIdSet = new HashSet<>();
					Set<BCcDataId> usedMarketMandantIdSet = new HashSet<>();

					BCiExternalImportResultContext totalResultContext = aExternalImportResult.getTotalResult() != null
							? aExternalImportResult.getTotalResult().getResultContext()
							: null;

					BCcExternalSystemLogItemEO totalExternalSystemLogItemEO = null;

					for (BCiExternalImportResultItem<?> externalImportResultItem : aExternalImportResult.getResultList(true)) {

						BCiExternalImportResultContext resultContext = externalImportResultItem.getResultContext();

						if (aIsImportFinished) {
							/* Collecting all used markets and mandants only in case when the import has finished */
							if (resultContext.getMarketId() != null) {
								usedMarketIdSet.add(resultContext.getMarketId());
							}
							if (resultContext.getMarketMandantId() != null) {
								usedMarketMandantIdSet.add(resultContext.getMarketMandantId());
							}
						}

						BCcExternalSystemLogItemEO externalSystemLogItemEO = externalSystemLogItemMap.get(resultContext);
						if (externalSystemLogItemEO == null) {

							BCcMarketEO marketEO = null;
							BCcMarketMandantEO marketMandantEO = null;

							if (resultContext.getMarketId() != null) {
								marketEO = systemDAO.getMarket(resultContext.getMarketId());
							}
							if (resultContext.getMarketMandantId() != null) {
								marketMandantEO = systemDAO.getMarketMandant(resultContext.getMarketMandantId());
								if (marketEO == null) {
									marketEO = marketMandantEO.getMarket();
								}
								else if (!BCsObjectUtils.objectsEqual(marketEO, marketMandantEO.getMarket())) {
									throw new IllegalStateException("Invalid market/mandant!");
								}
							}

							externalSystemLogItemEO = new BCcExternalSystemLogItemEO();
							externalSystemLogItemEO.setExternalSystemLog(externalSystemLogEO);
							externalSystemLogItemEO.setMarket(marketEO);
							externalSystemLogItemEO.setMarketMandant(marketMandantEO);
							externalSystemLogItemEO.setDataContextCode(resultContext.getDataContextCode());
						}

						externalSystemLogItemEO.setProcessedRecordCount(externalImportResultItem.getTotalRecordCount());
						externalSystemLogItemEO.setInsertedRecordCount(externalImportResultItem.getInsertedRecordCount());
						externalSystemLogItemEO.setUpdatedRecordCount(externalImportResultItem.getUpdatedRecordCount());
						externalSystemLogItemEO.setFailedRecordCount(externalImportResultItem.getFailedRecordCount());
						externalSystemLogItemEO.setDeletedRecordCount(0);

						externalSystemLogItemEO.setOperationResult(externalImportResultItem.getViolationCollector().toString());
						if (aIsImportFinished) {
							externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.PROCESS_FINISHED);
						}
						else {
							externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.PROCESS_RUNNING);
						}

						if (externalSystemLogItemEO.getExternalSystemLogItemId() == null) {
							externalSystemDAO.insertExternalSystemLogItem(externalSystemLogItemEO);
						}

						if (BCsObjectUtils.objectsEqual(totalResultContext, resultContext)) {
							totalExternalSystemLogItemEO = externalSystemLogItemEO;
						}

					}
					if (aIsImportFinished) {

						if (usedMarketIdSet.size() > 1 || (usedMarketIdSet.isEmpty() && usedMarketMandantIdSet.isEmpty())) {
							return;
						}

						Set<BCcMarketEO> marketSet = usedMarketIdSet.stream().map(e -> systemDAO.getMarket(e, LockMode.NONE)).collect(Collectors.toSet());
						Set<BCcMarketMandantEO> marketMandantSet = new HashSet<>();

						for (BCcDataId marketMandantId : usedMarketMandantIdSet) {

							BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketMandantId);
							marketMandantSet.add(marketMandantEO);
							marketSet.add(marketMandantEO.getMarket());
						}

						if (marketSet.size() != 1) {
							return;
						}

						BCcMarketEO marketEO = marketSet.iterator().next();

						if (externalSystemLogEO.getMarket() == null) {
							externalSystemLogEO.setMarket(marketEO);
						}
						if (totalExternalSystemLogItemEO != null && totalExternalSystemLogItemEO.getMarket() == null) {
							totalExternalSystemLogItemEO.setMarket(marketEO);
						}

						if (marketMandantSet.size() == 1) {

							BCcMarketMandantEO marketMandantEO = marketMandantSet.iterator().next();

							if (externalSystemLogEO.getMandant() == null) {
								externalSystemLogEO.setMandant(marketMandantEO.getMandant());
							}
							if (totalExternalSystemLogItemEO != null && totalExternalSystemLogItemEO.getMarketMandant() == null) {
								totalExternalSystemLogItemEO.setMarketMandant(marketMandantEO);
							}
						}
					}
				},
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"External provider - log external operation");
	}

	protected void sendNotification(
			final String aOperationName,
			String aUserName,
			String aCcField,
			Throwable aThrowable,
			int aEntryCount,
			List<String> aFailedLineList,
			String aAdditionalInfo,
			String aOperationDuration,
			boolean aIsHighPriority) {

		String operationResult = "COUNT:" + aEntryCount + "<br>";
		if (aAdditionalInfo != null) {
			operationResult += "<br>" + aAdditionalInfo + "<br>";
		}
		if (aFailedLineList != null) {
			operationResult += String.join(",", aFailedLineList);
		}

		sendNotification(
				aOperationName,
				aUserName,
				aCcField,
				aThrowable,
				operationResult,
				aOperationDuration,
				aIsHighPriority);

	}

	protected void sendNotification(
			final String aOperationName,
			String aUserName,
			String aCcField,
			Throwable aThrowable,
			BCiExternalImportResult<?> aExternalImportResult,
			String aOperationDuration,
			boolean aIsHighPriority) {

		String operationResult = resoleOperationResultForNotification(aExternalImportResult);
		sendNotification(aOperationName, aUserName, aCcField, aThrowable, operationResult, aOperationDuration, aIsHighPriority);
	}

	protected void sendExceptionNotification(BCiSessionUser aSessionUser, String aOperationName, Throwable aThrowable) {
		sendNotification(aOperationName, aSessionUser.getUserDisplayName(), null, aThrowable, "ERROR!", null, true);
	}

	protected void sendNotification(
			final String aOperationName,
			String aUserName,
			String aCcField,
			Throwable aThrowable,
			String aOperationResult,
			String aOperationDuration,
			boolean aIsHighPriority) {

		try {
			if (aThrowable != null) {
				psaIncidentReporter.reportIncident(
						BCnPsaIncidentMessageDefinition.EXTSYS_PROCESS_FINISH_ERROR_STUDY_NOTIFICATION,
						aOperationName,
						aThrowable.getClass().getName(),
						aOperationResult,
						aOperationDuration,
						aThrowable.getMessage()
				);
			}
		}
		catch (Throwable t) {
			log.error("PSA incident notification failed! OperationName: [" + aOperationName + "]", t);
		}

		final BCigdExternalSystemNotificationEmailDataOTO extsysNotificationEmailDataOTO = new BCcgdExternalSystemNotificationEmailDataOTO();
		extsysNotificationEmailDataOTO.setOperationName(aOperationName);
		extsysNotificationEmailDataOTO.setUserName(aUserName);
		extsysNotificationEmailDataOTO.setCcField(aCcField);
		extsysNotificationEmailDataOTO.setStackTrace(aThrowable == null ? StringUtils.EMPTY : ExceptionUtils.getStackTrace(aThrowable));
		extsysNotificationEmailDataOTO.setOperationResult(aOperationResult);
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

	protected String resoleOperationResultForNotification(BCiExternalImportResult<? extends BCiExternalImportResultContext> aExternalImportResult) {
		String operationResult = aExternalImportResult.getResultList(true).stream()
				.map(e -> {

					String dataContextCode = e.getResultContext().getDataContextCode();
					String info = dataContextCode != null ? dataContextCode : "TOTAL";
					info += "<br/>INSERTED COUNT:" + e.getInsertedRecordCount();
					info += "<br/>UPDATED COUNT:" + e.getUpdatedRecordCount();
					info += "<br/>FAILED COUNT:" + e.getFailedRecordCount();

					info += "<br/><br/>" + e.getViolationCollector().toString().replace("\n", "<br/>");
					return info;
				})
				.collect(Collectors.joining("<br><br>"));

		return operationResult;
	}

	protected BCiExternalSystemConfigurationResolver createExternalSystemConfigurationResolver() {
		BCiExternalSystemConfigurationResolver externalSystemConfigurationResolver = getApplicationContext().getBean(
				BCiExternalSystemConfigurationResolver.class,
				getExternalSystemId());

		return externalSystemConfigurationResolver;

	}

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

	/**
	 * @return the transactionalConcurrencyMediator
	 */
	protected final BCiTransactionalOptimisticConcurrencyMediator getTransactionalOptimisticConcurrencyMediator() {
		return transactionalOptimisticConcurrencyMediator;
	}

	/**
	 * @return parallel stream provider
	 */
	protected final BCiParallelStreamProvider getParallelStreamProvider() {
		return parallelStreamProvider;
	}

	@FunctionalInterface
	protected interface BCiDataImportCommand<Result extends BCiExternalImportResult<?>> {

		void processData(
				InputStream aInputStream,
				BCiProgressHolder aProgressHolder,
				Result aImportResult,
				BCiExternalImportLogCommand<Result> aExternalSystemLogCommand) throws Exception;
	}

	@FunctionalInterface
	protected interface BCiDataExportCommand {

		BCiExternalExportResult exportData(BCiExternalExportLogCommand aExportLogCommand, BCnExternalSystemDataExportType aDataExportType);

	}
}
