package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import org.apache.commons.compress.utils.FileNameUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.io.BCcTemporaryFileManager;
import com.bcpraha.common.resmng.io.BCcTemporaryFileManagerSettings;
import com.bcpraha.common.resmng.io.BCiTemporaryFileManager;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.bl.core.system.BCcSystemConfigurationHelper;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemDataConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalCommonExportProvider}
 * </p>
 * <p>
 * Description: Abstract export provider parent
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 6. 12. 2013 11:36:15
 */
public abstract class BCcExternalCommonExportProvider implements BCiExternalCommonExportProvider {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCcSystemConfigurationHelper systemConfigurationHelper;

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
	 * @return the carCoreService
	 */
	protected final BCiCarCoreService getCarCoreService() {
		return carCoreService;
	}

	/**
	 * @return the system configuration helper
	 */
	protected final BCcSystemConfigurationHelper getSystemConfigurationHelper() {
		return systemConfigurationHelper;
	}

	protected final Logger getLogger() {
		return log;
	}

	protected void createExternalSystemLogItem(
			BCcDataId aExternalSystemLogId,
			BCcDataId aMarketMandantId,
			String aDataContextCode,
			Integer aProcessedRecordCount) {

		transactionalConcurrencyMediator.execute(() -> {

			BCiDaoManager daoManager = getDaoManager();
			BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();

			BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
					aExternalSystemLogId,
					LockMode.PESSIMISTIC_WRITE);

			externalSystemLogEO.setProcessedRecordCount(
					BCsCommonUtils.coalesce(externalSystemLogEO.getProcessedRecordCount(), 0) + aProcessedRecordCount);

			BCcExternalSystemLogItemEO externalSystemLogItemEO = externalSystemLogEO.getExternalSystemLogItemCollection().stream().filter(e ->
							BCsObjectUtils.objectsEqual(aMarketMandantId, e.getMarketMandantId(), true) && BCsObjectUtils.objectsEqual(
									aDataContextCode,
									e.getDataContextCode()))
					.findFirst()
					.orElseGet(() -> {
						BCcMarketMandantEO marketMandantEO = aMarketMandantId != null ? systemDAO.getMarketMandant(aMarketMandantId) : null;

						BCcExternalSystemLogItemEO newExternalSystemLogItemEO = new BCcExternalSystemLogItemEO();
						newExternalSystemLogItemEO.setMarket(marketMandantEO != null ? marketMandantEO.getMarket() : null);
						newExternalSystemLogItemEO.setMarketMandant(marketMandantEO);
						newExternalSystemLogItemEO.setExternalSystemLog(externalSystemLogEO);
						newExternalSystemLogItemEO.setDataContextCode(aDataContextCode);
						return newExternalSystemLogItemEO;
					});

			externalSystemLogItemEO.setProcessedRecordCount(aProcessedRecordCount);
			externalSystemLogItemEO.setInsertedRecordCount(0);
			externalSystemLogItemEO.setUpdatedRecordCount(0);
			externalSystemLogItemEO.setFailedRecordCount(0);
			externalSystemLogItemEO.setDeletedRecordCount(0);

			if (externalSystemLogItemEO.getExternalSystemLogItemId() == null) {
				externalSystemDAO.insertExternalSystemLogItem(externalSystemLogItemEO);
			}

		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Profleet export - storing result file to db");

	}

	protected BCiDocumentOTO updateExternalSystemExportLog(
			BCcDataId aExternalSystemLogId,
			File aFile,
			Integer aProcessedRecordCount,
			String aFileExtension) {

		BCiDocumentOTO documentOTO = getTransactionalConcurrencyMediator().execute(() -> {
			BCiDocumentOTO newDocumentOTO = null;
			BCcDocumentEO documentEO = null;
			if (aFile != null) {
				try {
					byte[] bytes = FileUtils.readFileToByteArray(aFile);
					newDocumentOTO = createDocumentOTO(bytes, aFileExtension);
					documentEO = BCsResourceUtils.insertDocument(getDaoManager(), newDocumentOTO, false);
				}
				catch (IOException aE) {
					getLogger().error("Exported file cant be stored in DB", aE);
				}
			}

			BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
			BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.PESSIMISTIC_WRITE);
			externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.PROCESS_FINISHED);
			externalSystemLogEO.setDocument(documentEO);
			externalSystemLogEO.setProcessedRecordCount(aProcessedRecordCount);

			return newDocumentOTO;

		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "aa");

		return documentOTO;
	}

	protected BCiTemporaryFileManager createTemporaryFileManager(
			String aFilePrefix,
			BCcDataId aMarketMandantId,
			String aInitialDirectory) {

		String contextPrefix = "default";
		if (aMarketMandantId != null) {
			contextPrefix = getTransactionalConcurrencyMediator().execute(() -> {
				BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
				BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
				String marketCode = marketMandantEO.getMarket().getMarketCode();
				BCnMandant mandant = marketMandantEO.getMandant().getMandant();
				return marketCode + mandant.getItemCode();

			}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "File prefix resolver");
		}

		String filePrefix = "tmp" + aFilePrefix + "_" + contextPrefix;
		String initDirectory = aInitialDirectory;
		if (StringUtils.isEmpty(initDirectory)) {
			initDirectory = System.getProperty("java.io.tmpdir");
		}

		BCcTemporaryFileManagerSettings temporaryFileManagerSettings = createTemporaryFileManagerSettings(filePrefix, initDirectory);
		try {
			return new BCcTemporaryFileManager(temporaryFileManagerSettings);
		}
		catch (IOException aE) {
			throw new IllegalStateException("Cant create file manager", aE);
		}
	}

	protected BCcTemporaryFileManagerSettings createTemporaryFileManagerSettings(String aFilePrefix, String aInitDirectory) {
		BCcTemporaryFileManagerSettings temporaryFileManagerSettings = new BCcTemporaryFileManagerSettings(
				aFilePrefix,
				null,
				aInitDirectory,
				true,
				true,
				true,
				true,
				true,
				false,
				true);
		return temporaryFileManagerSettings;
	}

	protected File createExportFile(String aPath, String aFilePattern) throws IOException {
		if (StringUtils.isEmpty(aPath) || StringUtils.isEmpty(aFilePattern)) {
			throw new IllegalStateException("Invalid output path [" + aPath + "/" + aFilePattern);
		}

		File dir = new File(aPath);
		if (!dir.exists() || !dir.isDirectory()) {
			throw new IllegalStateException("Invalid output path [" + aPath + "]");
		}

		int counter = 1;
		File file = null;
		while (file == null || file.exists()) {
			file = new File(dir.getAbsolutePath() + "/" + formatFileName(aFilePattern, counter));
			counter++;
		}
		boolean fileCreated = file.createNewFile();
		if (!fileCreated) {
			throw new IllegalStateException("File could not be created [" + file.getAbsolutePath() + "]");
		}

		return file;
	}

	protected String formatFileName(String aPath, int aCounter) {
		String suffix = String.format("%03d", aCounter);
		return aPath + "." + suffix;
	}

	protected String formatFileNameWithTimestamp(String aFileName, int aCounter) {
		if (aCounter > 1) {
			try {
				Thread.sleep(1000);
			}
			catch (InterruptedException aE) {
				Thread.currentThread().interrupt();
				getLogger().error("File name generation failed!", aE);
			}
		}

		String baseName = FileNameUtils.getBaseName(aFileName);
		String extension = FileNameUtils.getExtension(aFileName);
		String suffix = BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMddHHmmss",
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		String result = "";
		if (baseName != null) {
			result += baseName;
		}
		if (extension != null) {
			result += "." + extension;
		}
		result += "_" + suffix;

		return result;
	}

	@Override
	public BCiDocumentOTO createDocumentOTO(byte[] aData, String aDataExtension) {
		BCigdDocumentOTO newDoc = new BCcgdDocumentOTO();
		newDoc.setDocumentData(aData);
		newDoc.setDocumentExtension(aDataExtension);
		newDoc.setDocumentName(aData == null || aData.length == 0 ? "empty" : "Export_"
				+ BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"yyyyMMdd-HHmmss",
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale()));
		return newDoc;
	}

	protected BCcExternalSystemConfigurationEO resolveExternalSystemConfigurationForExport(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
				aExternalSystemId,
				aMarketMandantId);

		if (externalSystemConfigurationEO == null || !externalSystemConfigurationEO.isExportProcessingSupported()) {
			throw new IllegalStateException("The ifdb export is not supported for [" + aMarketMandantId + "]");
		}

		if (StringUtils.isEmpty(externalSystemConfigurationEO.getExternalMarketCode())
				|| StringUtils.isEmpty(externalSystemConfigurationEO.getExternalMandantCode())) {
			throw new IllegalStateException("Invalid ifdb export configurat! Market/mandant code can not be null!");
		}

		return externalSystemConfigurationEO;
	}

	protected void resolveMarketMandantScope(
			BCcExternalSystemConfigurationEO aExternalSystemConfigurationEO,
			Set<BCcDataId> aMarketMandantIdSet,
			Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantCodeMap,
			Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantSubsidiaryCodeMap) {

		BCcMarketEO marketEO = aExternalSystemConfigurationEO.getMarket();
		BCcMandantEO mandantEO = aExternalSystemConfigurationEO.getMarketMandant().getMandant();

		loadExternalSystemConfiguration(aExternalSystemConfigurationEO, aMarketMandantIdSet, aMandantCodeMap, aMandantSubsidiaryCodeMap);

		if (BCnMandant.CITROEN.equals(mandantEO.getMandant())
				&& StringUtils.isNotEmpty(aExternalSystemConfigurationEO.getExternalMandantSubsidiaryCode())) {

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

			BCcMandantEO dsMandantEO = systemDAO.getMandant(BCnMandant.DS);
			BCcMarketMandantEO dsMarketMandantEO = systemDAO.getMarketMandant(
					marketEO.getMarketId(),
					dsMandantEO.getMandantId());

			BCcExternalSystemConfigurationEO dsExternalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
					aExternalSystemConfigurationEO.getExternalSystem().getExternalSystemId(),
					dsMarketMandantEO.getMarketMandantId());

			if (dsExternalSystemConfigurationEO != null && dsExternalSystemConfigurationEO.isExportSupported()) {
				loadExternalSystemConfiguration(dsExternalSystemConfigurationEO, aMarketMandantIdSet, aMandantCodeMap, aMandantSubsidiaryCodeMap);
			}
		}
	}

	private void loadExternalSystemConfiguration(
			BCcExternalSystemConfigurationEO aExternalSystemConfigurationEO,
			Set<BCcDataId> aMarketMandantIdSet,
			Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantCodeMap,
			Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantSubsidiaryCodeMap) {

		BCcMandantEO mandantEO = aExternalSystemConfigurationEO.getMarketMandant().getMandant();

		aMarketMandantIdSet.add(aExternalSystemConfigurationEO.getMarketMandantId());
		aMandantCodeMap.put(
				new BCcExternalSystemMandantDataConfigurationKey(mandantEO.getMandant()),
				aExternalSystemConfigurationEO.getExternalMandantCode());

		if (aMandantSubsidiaryCodeMap != null) {
			aMandantSubsidiaryCodeMap.put(
					new BCcExternalSystemMandantDataConfigurationKey(mandantEO.getMandant()),
					aExternalSystemConfigurationEO.getExternalMandantSubsidiaryCode() == null
							? aExternalSystemConfigurationEO.getExternalMandantCode()
							: aExternalSystemConfigurationEO.getExternalMandantSubsidiaryCode());
		}

		for (BCcExternalSystemDataConfigurationEO externalSystemDataConfigurationEO : aExternalSystemConfigurationEO.getExternalSystemDataConfigurationCollection()) {
			if (externalSystemDataConfigurationEO.getExternalMandantCode() != null) {
				aMandantCodeMap.put(
						new BCcExternalSystemMandantDataConfigurationKey(
								mandantEO.getMandant(),
								externalSystemDataConfigurationEO.getDataContextCode()),
						externalSystemDataConfigurationEO.getExternalMandantCode());
			}
			if (aMandantSubsidiaryCodeMap != null && externalSystemDataConfigurationEO.getExternalMandantSubsidiaryCode() != null) {
				aMandantSubsidiaryCodeMap.put(
						new BCcExternalSystemMandantDataConfigurationKey(
								mandantEO.getMandant(),
								externalSystemDataConfigurationEO.getDataContextCode()),
						externalSystemDataConfigurationEO.getExternalMandantSubsidiaryCode());
			}
		}

	}

	protected void executeInBatch(Collection<BCcDataId> aDataIdSet, Consumer<List<BCcDataId>> aFunction, int aBufferThreshold) {
		BCsConcurrencyUtils.executeInBatch(
				aDataIdSet,
				aFunction,
				aBufferThreshold,
				getTransactionalConcurrencyMediator(),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND);
	}
}
