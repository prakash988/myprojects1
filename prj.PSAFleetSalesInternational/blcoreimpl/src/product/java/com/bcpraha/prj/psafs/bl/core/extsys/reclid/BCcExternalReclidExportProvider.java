package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.io.BCiTemporaryFileManager;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalDefaultExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalMarketMandantExportContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSystemMandantDataConfigurationKey;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalReclidExportProvider}
 * </p>
 * <p>
 * Description: External reclid export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 0:18
 */
@Service
public class BCcExternalReclidExportProvider extends BCcExternalCommonExportProvider implements BCiExternalReclidExportProvider {

	private static final String DATA_EXTENSION = "zip";

	@Autowired
	private BCiExternalReclidUserExportProvider userExportProvider;

	@Autowired
	private BCiExternalReclidCustomerExportProvider customerExportProvider;

	@Autowired
	private BCiExternalReclidProtocolExportProvider protocolExportProvider;

	@Autowired
	private BCiExternalReclidProtocolLeaserExportProvider protocolLeaserExportProvider;

	@Override
	public BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand,
			boolean aExportOptimizedData) {

		BCiExternalReclidExportContextHolder exportContextHolder = resolveExportContextHolder(
				aSessionUser,
				aMarketMandantId,
				aExternalSystemId,
				aExportType,
				aExportLogCommand);

		if (exportContextHolder == null) {
			return null;
		}

		BCiTemporaryFileManager temporaryFileManager = createTemporaryFileManager(
				"reclid",
				aMarketMandantId,
				BCcExternalReclidConfiguration.getTempDirectoryPath());
		Map<BCiExternalReclidExportMetadata, File> fileMap = new HashMap<>();
		BCiExternalExportResult exportResult;
		try {
			exportData(aSessionUser, exportContextHolder, userExportProvider, temporaryFileManager, fileMap);
			exportData(aSessionUser, exportContextHolder, customerExportProvider, temporaryFileManager, fileMap);
			exportData(aSessionUser, exportContextHolder, protocolExportProvider, temporaryFileManager, fileMap);
			exportData(aSessionUser, exportContextHolder, protocolLeaserExportProvider, temporaryFileManager, fileMap);

			File exportFile = createExportFile(exportContextHolder, fileMap, aExportOptimizedData);
			if (exportFile != null) {
				exportResult = createResult(exportFile, exportContextHolder);
			}
			else {
				exportResult = null;
				performRollback(exportContextHolder, null);
			}

		}
		catch (Throwable aException) {
			boolean success = performRollback(exportContextHolder, aException);
			String msg = success ? "Rollback has been successful" : "Rollback has failed. !";
			throw new RuntimeException("Data export has failed!" + msg + " [" + exportContextHolder.getExternalSystemLogId() + "]", aException);
		}

		return exportResult;
	}

	private void exportData(
			BCiSessionUser aSessionUser,
			BCiExternalReclidExportContextHolder aExportContextHolder,
			BCiExternalReclidCommonExportProvider aExternalReclidExportProvider,
			BCiTemporaryFileManager aTemporaryFileManager,
			Map<BCiExternalReclidExportMetadata, File> aFileCollector)
			throws IOException {

		File tempFile = aTemporaryFileManager.createTemporaryFile();

		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(tempFile))) {
			BCiExternalReclidExportMetadata externalCommonExportMetadata = aExternalReclidExportProvider.exportData(
					aSessionUser, bos,
					aExportContextHolder
			);
			aFileCollector.put(externalCommonExportMetadata, tempFile);
		}
		catch (Throwable aException) {
			throw new RuntimeException("Reclid export failed! [" + aExternalReclidExportProvider.getClass().getSimpleName() + "]", aException);
		}
	}

	private File createExportFile(
			BCiExternalReclidExportContextHolder aExportContextHolder,
			Map<BCiExternalReclidExportMetadata, File> aFileMap,
			boolean aExportOptimizedData) throws IOException {

		String path = BCcExternalReclidConfiguration.getOutputPath();
		if (StringUtils.isEmpty(path)) {
			return null;
		}

		if (aExportOptimizedData && aFileMap.keySet().stream().noneMatch(BCiExternalReclidExportMetadata::isRelevantDataExported)) {
			return null;
		}

		File file = createExportFile(path, aExportContextHolder.getExportFileNamePattern());

		try (FileOutputStream fos = new FileOutputStream(file);
				ZipOutputStream zos = new ZipOutputStream(fos)) {

			for (Map.Entry<BCiExternalReclidExportMetadata, File> entry : aFileMap.entrySet()) {
				File fileEntry = entry.getValue();
				zos.putNextEntry(new ZipEntry(entry.getKey().getExportName()));
				Files.copy(fileEntry.toPath(), zos);
			}
		}

		return file;
	}

	private BCiExternalExportResult createResult(File aExportFile, BCiExternalReclidExportContextHolder aExportContextHolder) {

		BCiDocumentOTO documentOTO = updateExternalSystemExportLog(
				aExportContextHolder.getExternalSystemLogId(),
				aExportFile,
				aExportContextHolder.getExportedDataCount(),
				DATA_EXTENSION);

		BCcExternalDefaultExportResult exportResult = new BCcExternalDefaultExportResult(
				aExportContextHolder.getExternalSystemLogId(),
				documentOTO,
				aExportContextHolder.getExportedDataCount());
		return exportResult;
	}

	private boolean performRollback(BCiExternalReclidExportContextHolder aExportContextHolder, Throwable aException) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		try {
			Stream.of(
							customerExportProvider,
							protocolExportProvider,
							protocolLeaserExportProvider,
							userExportProvider)
					.forEach(e -> e.performRollback(aExportContextHolder));

			getTransactionalConcurrencyMediator().execute(() -> {
				BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
						aExportContextHolder.getExternalSystemLogId(),
						LockMode.PESSIMISTIC_WRITE);
				/* HPTASK simon.kohout 26.10.2020 22:57 set result message instead of deletion? */
				externalSystemDAO.deleteExternalSystemLog(externalSystemLogEO);

			}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "RECLID EXPORT ROLLBACK");

		}
		catch (Exception aE) {
			getLogger().error("Export data rollback has failed!", aE);
			return false;
		}

		return true;
	}

	private BCiExternalReclidExportContextHolder resolveExportContextHolder(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCiExternalReclidExportContextHolder exportContextHolder = getTransactionalConcurrencyMediator().execute(() -> {

			BCcExternalSystemConfigurationEO externalSystemConfigurationEO = resolveExternalSystemConfigurationForExport(
					aMarketMandantId,
					aExternalSystemId);

			if (StringUtils.isEmpty(externalSystemConfigurationEO.getExportFileNamePattern())) {
				return null;
			}

			BCcDataId externalSystemLogId = aExportLogCommand.logExport(
					aSessionUser.getUserId(),
					BCnExternalSystemOperationType.DATA_EXPORT,
					aExportType,
					0,
					null);

			Set<BCcDataId> marketMandantIdSet = new HashSet<>();
			Map<BCcExternalSystemMandantDataConfigurationKey, String> mandantCodeMap = new HashMap<>();
			Map<BCcExternalSystemMandantDataConfigurationKey, String> mandantSubsidiaryCodeMap = new HashMap<>();

			resolveMarketMandantScope(externalSystemConfigurationEO, marketMandantIdSet, mandantCodeMap, mandantSubsidiaryCodeMap);

			String marketCountryCode = externalSystemConfigurationEO.getMarket().getMarketCountryCollection().stream().map(e -> e.getCountry().getExternalCountryCode()).findFirst().orElseThrow(
					() -> new IllegalStateException(
							"The market must have defined external country code!"));

			return new BCcExternalReclidExportContextHolder(
					externalSystemLogId,
					aMarketMandantId,
					marketMandantIdSet,
					externalSystemConfigurationEO.getMarketId(),
					externalSystemConfigurationEO.getExternalMarketCode(),
					marketCountryCode,
					externalSystemConfigurationEO.getMandant().getMandant(),
					mandantCodeMap,
					mandantSubsidiaryCodeMap,
					externalSystemConfigurationEO.getExportFileNamePattern());

		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "RECLID export - init");

		return exportContextHolder;
	}

	private static final class BCcExternalReclidExportContextHolder extends BCcExternalMarketMandantExportContextHolder
			implements BCiExternalReclidExportContextHolder {

		private final Map<BCcExternalSystemMandantDataConfigurationKey, String> mandantSubsidiaryCodeMap;
		private final String exportFileNamePattern;
		private final Set<Pair<String, String>> exportedCustomerSet;

		/**
		 * External reclid export context holder
		 *
		 * @param aExternalSystemLogId external system log id
		 * @param aPrimaryMarketMandantId market mandant id
		 * @param aMarketMandantIdSet market mandant id set
		 * @param aMarketId market id
		 * @param aMarketCode market code
		 * @param aCountryCode market country name
		 * @param aPrimaryMandant primary mandant
		 * @param aMandantCodeMap mandant code map
		 * @param aMandantSubsidiaryCodeMap mandant subsidiary code map
		 * @param aExportFileNamePattern export file name pattern
		 */
		private BCcExternalReclidExportContextHolder(
				BCcDataId aExternalSystemLogId,
				BCcDataId aPrimaryMarketMandantId,
				Set<BCcDataId> aMarketMandantIdSet,
				BCcDataId aMarketId,
				String aMarketCode,
				String aCountryCode,
				BCnMandant aPrimaryMandant,
				Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantCodeMap,
				Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantSubsidiaryCodeMap,
				String aExportFileNamePattern) {
			super(
					aExternalSystemLogId,
					aPrimaryMarketMandantId,
					aMarketMandantIdSet,
					aMarketId,
					aMarketCode,
					aCountryCode,
					aPrimaryMandant,
					aMandantCodeMap);
			mandantSubsidiaryCodeMap = Collections.unmodifiableMap(aMandantSubsidiaryCodeMap);
			exportFileNamePattern = aExportFileNamePattern;

			/* It activates the customer duplicity checking in case the subsidiary codes are shared among more mandant records */
			Set<String> subsidiaryCodeSet = new HashSet<>(aMandantSubsidiaryCodeMap.values());
			exportedCustomerSet = subsidiaryCodeSet.size() != aMandantSubsidiaryCodeMap.size() ? new HashSet<>() : null;
		}

		@Override
		public String resolveMandantSubsidiaryCode(BCnMandant aMandant, String aDataContextCode) {
			String mandantSubsidiaryCode = mandantSubsidiaryCodeMap.get(new BCcExternalSystemMandantDataConfigurationKey(
					aMandant,
					aDataContextCode));
			if (mandantSubsidiaryCode == null && aDataContextCode != null) {
				mandantSubsidiaryCode = mandantSubsidiaryCodeMap.get(new BCcExternalSystemMandantDataConfigurationKey(aMandant));
			}

			if (mandantSubsidiaryCode == null) {
				throw new IllegalArgumentException("Unsupported mandant [" + aMandant + "]!");
			}

			return mandantSubsidiaryCode;
		}

		@Override
		public String getExportFileNamePattern() {
			return exportFileNamePattern;
		}

		@Override
		public boolean markCustomerAsExported(String aCustomerCode, String aCustomerRrdiNumber) {
			if (exportedCustomerSet == null) {
				return false;
			}

			boolean added = exportedCustomerSet.add(Pair.of(aCustomerCode, aCustomerRrdiNumber));
			return !added;
		}

	}

}
