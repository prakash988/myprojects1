package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.io.FileUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.io.BCcTemporaryFileManagerSettings;
import com.bcpraha.common.resmng.io.BCiTemporaryFileManager;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalDefaultExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalMarketMandantExportContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSystemMandantDataConfigurationKey;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbExportProvider}
 * </p>
 * <p>
 * Description: External ifdb export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 9:41
 */
@Service
public class BCcExternalIfdbExportProvider extends BCcExternalCommonExportProvider implements BCiExternalIfdbExportProvider {

	@Autowired
	private BCiExternalIfdbCustomerExportProvider customerExportProvider;

	@Autowired
	private BCiExternalIfdbProtocolExportProvider protocolExportProvider;

	@Autowired
	private BCiExternalIfdbProtocolCarModelExportProvider protocolCarModelExportProvider;

	@Autowired
	private BCiExternalIfdbProtocolCarModelOptionExportProvider protocolCarModelOptionExportProvider;

	@Autowired
	private BCiExternalIfdbProtocolLeaserExportProvider protocolLeaserExportProvider;

	@Autowired
	private BCiExternalIfdbCustomerLeaserExportProvider customerLeaserExportProvider;

	@Autowired
	private BCiExternalIfdbProtocolAccountingExportProvider protocolAccountingExportProvider;

	@Autowired
	private BCiExternalIfdbProtocolPromoCodeExportProvider protocolPromoCodeExportProvider;

	@Autowired
	private BCiExternalIfdbProtocolDealerAccessExportProvider protocolDealerAccessExportProvider;

	@Autowired
	private BCiExternalIfdbCarModelExportProvider carModelExportProvider;

	@Autowired
	private BCiExternalIfdbCarModelVersionExportProvider carModelVersionExportProvider;

	@Autowired
	private BCiExternalIfdbFleetCodeExportProvider fleetCodeExportProvider;

	@Autowired
	private BCiExternalIfdbUserExportProvider userExportProvider;

	@Autowired
	private BCiExternalIfdbBonusExportProvider bonusExportProvider;

	@Autowired
	private BCiExternalIfdbBonusCarModelExportProvider bonusCarModelExportProvider;

	@Autowired
	private BCiExternalIfdbBonusExcludedCustomerLeaserExportProvider bonusExcludedCustomerLeaserExportProvider;

	@Autowired
	private BCiExternalIfdbBonusExcludedCustomerSubsidiaryExportProvider bonusExcludedCustomerExportProvider;

	@Autowired
	private BCiExternalIfdbBonusProtocolExportProvider bonusProtocolExportProvider;

	@Autowired
	private BCiExternalIfdbBonusInternationalCustomerExportProvider bonusInternationalCustomerExportProvider;

	@Override
	public BCiExternalIfdbExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCiExternalIfdbExportContextHolder exportContextHolder = resolveExportContextHolder(
				aSessionUser,
				aMarketMandantId,
				aExternalSystemId,
				aExportType,
				aExportLogCommand);

		BCiTemporaryFileManager temporaryFileManager = createTemporaryFileManager(
				"ifdb",
				aMarketMandantId,
				BCcExternalIfdbConfiguration.getTempDirectoryPath());
		BCiExternalIfdbExportResult exportResult;
		try {
			Map<BCiExternalIfdbExportMetadata, File> fileMap = createExportProviderStream()
					.map(e -> exportData(
							aSessionUser,
							exportContextHolder,
							e,
							temporaryFileManager))
					.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

			File exportFile = createExportFile(temporaryFileManager, fileMap);
			exportResult = createResult(exportFile, exportContextHolder, fileMap);
			FileUtils.deleteQuietly(exportFile);
		}
		catch (Throwable aException) {
			boolean success = performRollback(exportContextHolder);
			String msg = success ? "Rollback has been successful" : "Rollback has failed. !";
			throw new RuntimeException("Data export has failed!" + msg + " [" + exportContextHolder.getExternalSystemLogId() + "]", aException);
		}

		return exportResult;
	}

	@Override
	protected BCcTemporaryFileManagerSettings createTemporaryFileManagerSettings(String aFilePrefix, String aInitDirectory) {
		// Temp files are deleted manually outside the export provider
		BCcTemporaryFileManagerSettings temporaryFileManagerSettings = new BCcTemporaryFileManagerSettings(
				aFilePrefix,
				null,
				aInitDirectory,
				true,
				true,
				false,
				true,
				true,
				false,
				true);
		return temporaryFileManagerSettings;
	}

	private File createExportFile(BCiTemporaryFileManager aTemporaryFileManager, Map<BCiExternalIfdbExportMetadata, File> aFileMap)
			throws IOException {
		File tempFile = aTemporaryFileManager.createTemporaryFile();
		try (FileOutputStream fos = new FileOutputStream(tempFile);
				ZipOutputStream zos = new ZipOutputStream(fos)) {

			for (Map.Entry<BCiExternalIfdbExportMetadata, File> entry : aFileMap.entrySet()) {
				File file = entry.getValue();
				zos.putNextEntry(new ZipEntry(entry.getKey().getExportName()));
				Files.copy(file.toPath(), zos);
			}
		}
		return tempFile;
	}

	protected BCiExternalIfdbExportResult createResult(
			File aExportFile,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			Map<BCiExternalIfdbExportMetadata, File> aFileMap) {

		BCiDocumentOTO documentOTO = updateExternalSystemExportLog(
				aExportContextHolder.getExternalSystemLogId(),
				aExportFile,
				aExportContextHolder.getExportedDataCount(),
				"zip");

		BCcExternalIfdbExportResult exportResult = new BCcExternalIfdbExportResult(
				aExportContextHolder.getExternalSystemLogId(),
				documentOTO,
				aExportContextHolder.getExportedDataCount(),
				aFileMap);
		return exportResult;
	}

	private Map.Entry<BCiExternalIfdbExportMetadata, File> exportData(
			BCiSessionUser aSessionUser,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
			BCiExternalIfdbCommonExportProvider aExternalIfdbExportProvider,
			BCiTemporaryFileManager aTemporaryFileManager) {

		File tempFile;
		try {
			tempFile = aTemporaryFileManager.createTemporaryFile();
		}
		catch (IOException aException) {
			throw new RuntimeException("Ifdb export failed!", aException);
		}

		BCiExternalIfdbExportMetadata exportMetadata;
		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(tempFile))) {
			exportMetadata = aExternalIfdbExportProvider.exportData(aSessionUser, bos, aExportContextHolder);
		}
		catch (Throwable aException) {
			throw new RuntimeException("Ifdb export failed!", aException);
		}

		return new AbstractMap.SimpleEntry<>(exportMetadata, tempFile);
	}

	private boolean performRollback(BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		try {
			createExportProviderStream().forEach(e -> e.performRollback(aExportContextHolder));

			getTransactionalConcurrencyMediator().execute(
					() -> {
						BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
								aExportContextHolder.getExternalSystemLogId(),
								LockMode.PESSIMISTIC_WRITE);
						externalSystemDAO.deleteExternalSystemLog(externalSystemLogEO);

					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"IFDB EXPORT ROLLBACK");

		}
		catch (Exception aE) {
			getLogger().error("Export data rollback has failed!", aE);
			return false;
		}

		return true;
	}

	private Stream<BCiExternalIfdbCommonExportProvider> createExportProviderStream() {
		Stream<BCiExternalIfdbCommonExportProvider> exportProviderStream = Stream.of(
				customerExportProvider,
				protocolExportProvider,
				protocolCarModelExportProvider,
				protocolCarModelOptionExportProvider,
				protocolLeaserExportProvider,
				customerLeaserExportProvider,
				protocolAccountingExportProvider,
				protocolPromoCodeExportProvider,
				protocolDealerAccessExportProvider,
				carModelExportProvider,
				carModelVersionExportProvider,
				fleetCodeExportProvider,
				userExportProvider,
				bonusExportProvider,
				bonusCarModelExportProvider,
				bonusExcludedCustomerLeaserExportProvider,
				bonusExcludedCustomerExportProvider,
				bonusProtocolExportProvider,
				bonusInternationalCustomerExportProvider);

		return exportProviderStream;
	}

	private BCiExternalIfdbExportContextHolder resolveExportContextHolder(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCcExternalIfdbExportContextHolder exportContextHolder = getTransactionalConcurrencyMediator().execute(() -> {

			BCcExternalSystemConfigurationEO externalSystemConfigurationEO = resolveExternalSystemConfigurationForExport(
					aMarketMandantId,
					aExternalSystemId);
			BCcDataId externalSystemLogId = aExportLogCommand.logExport(
					aSessionUser.getUserId(),
					BCnExternalSystemOperationType.DATA_EXPORT,
					aExportType,
					0,
					null);

			Set<BCcDataId> marketMandantIdSet = new HashSet<>();
			Map<BCcExternalSystemMandantDataConfigurationKey, String> mandantCodeMap = new HashMap<>();

			resolveMarketMandantScope(externalSystemConfigurationEO, marketMandantIdSet, mandantCodeMap, null);

			String marketCountryCode = externalSystemConfigurationEO.getMarket().getMarketCountryCollection().stream().map(e -> e.getCountry().getExternalCountryCode()).findFirst().orElseThrow(
					() -> new IllegalStateException(
							"The market must have defined external country code!"));

			Map<BCcDataId, Map<BCcDataId, Integer>> availableForDealersCarModelMap = resolveAvailableForDealersCarModelMap(marketMandantIdSet);
			return new BCcExternalIfdbExportContextHolder(
					externalSystemLogId,
					aMarketMandantId,
					marketMandantIdSet,
					externalSystemConfigurationEO.getMarketId(),
					externalSystemConfigurationEO.getExternalMarketCode(),
					marketCountryCode,
					externalSystemConfigurationEO.getMandant().getMandant(),
					mandantCodeMap,
					availableForDealersCarModelMap);

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "IFDB export - init");

		return exportContextHolder;
	}

	private Map<BCcDataId, Map<BCcDataId, Integer>> resolveAvailableForDealersCarModelMap(Set<BCcDataId> aMarketMandantIdSet) {

		Map<BCcDataId, Map<BCcDataId, Integer>> map = new HashMap<>();
		for (BCcDataId marketMandantId : aMarketMandantIdSet) {
			Map<BCcDataId, Integer> availableForDealersCarModelMap = resolveAvailableForDealersCarModelMap(marketMandantId);
			map.put(marketMandantId, availableForDealersCarModelMap);
		}

		return map;
	}

	private Map<BCcDataId, Integer> resolveAvailableForDealersCarModelMap(BCcDataId aMarketMandantId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelSetEO carModelSetEO = carModelDAO.findCarModelSetByAvailableForDealers(aMarketMandantId);
		if (carModelSetEO == null) {
			return Collections.emptyMap();
		}

		Map<BCcDataId, Integer> publishCarModelMap = carModelSetEO.getCarModelSetItemCollection().stream()
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), BCcCarModelSetItemEO::getSortOrder));
		return publishCarModelMap;
	}

	private static final class BCcExternalIfdbExportResult extends BCcExternalDefaultExportResult implements BCiExternalIfdbExportResult {

		private final Map<BCiExternalIfdbExportMetadata, File> fileMap;

		/**
		 * Constructs {@link BCcExternalDefaultExportResult}
		 *
		 * @param aExternalSystemLogId log id
		 * @param aData exported data
		 * @param aEntryCount number of exported entries
		 * @param aFileMap file map
		 */
		private BCcExternalIfdbExportResult(
				BCcDataId aExternalSystemLogId,
				BCiDocumentOTO aData,
				int aEntryCount,
				Map<BCiExternalIfdbExportMetadata, File> aFileMap) {
			super(aExternalSystemLogId, aData, aEntryCount);
			fileMap = Collections.unmodifiableMap(aFileMap);
		}

		@Override
		public Map<BCiExternalIfdbExportMetadata, File> getFileMap() {
			return fileMap;
		}
	}

	private static final class BCcExternalIfdbExportContextHolder extends BCcExternalMarketMandantExportContextHolder
			implements BCiExternalIfdbExportContextHolder {

		private final Map<BCcDataId, Map<BCcDataId, Integer>> availableForDealersCarModel;

		/**
		 * External ifdb export context holder
		 *
		 * @param aExternalSystemLogId external system log id
		 * @param aPrimaryMarketMandantId market mandant id
		 * @param aMarketMandantIdSet market mandant id set
		 * @param aMarketId market id
		 * @param aMarketCode market code
		 * @param aCountryCode market country name
		 * @param aPrimaryMandant primary mandant
		 * @param aMandantCodeMap mandant code map
		 * @param aAvailableForDealersCarModel dealer car model map
		 */
		private BCcExternalIfdbExportContextHolder(
				BCcDataId aExternalSystemLogId,
				BCcDataId aPrimaryMarketMandantId,
				Set<BCcDataId> aMarketMandantIdSet,
				BCcDataId aMarketId,
				String aMarketCode,
				String aCountryCode,
				BCnMandant aPrimaryMandant,
				Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantCodeMap,
				Map<BCcDataId, Map<BCcDataId, Integer>> aAvailableForDealersCarModel) {
			super(
					aExternalSystemLogId,
					aPrimaryMarketMandantId,
					aMarketMandantIdSet,
					aMarketId,
					aMarketCode,
					aCountryCode,
					aPrimaryMandant,
					aMandantCodeMap);
			availableForDealersCarModel = Collections.unmodifiableMap(aAvailableForDealersCarModel);
		}

		@Override
		public Map<BCcDataId, Integer> getAvailableForDealersCarModelMap(BCcDataId aMarketMandantId) {
			return availableForDealersCarModel.getOrDefault(aMarketMandantId, Collections.emptyMap());
		}
	}
}
