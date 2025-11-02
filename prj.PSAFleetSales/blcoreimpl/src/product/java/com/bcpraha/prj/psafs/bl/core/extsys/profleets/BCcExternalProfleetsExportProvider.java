package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import net.schmizz.sshj.sftp.SFTPFileTransfer;
import net.schmizz.sshj.xfer.FileSystemFile;
import net.schmizz.sshj.xfer.LoggingTransferListener;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.io.BCcTemporaryFileManager;
import com.bcpraha.common.resmng.io.BCcTemporaryFileManagerSettings;
import com.bcpraha.common.resmng.io.BCiTemporaryFileManager;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalDefaultExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsSFTPUtils;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsExportProvider}
 * </p>
 * <p>
 * Description: External profleets data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2018 9:42
 */
@Service
public class BCcExternalProfleetsExportProvider extends BCcExternalCommonExportProvider implements BCiExternalProfleetsExportProvider {

	private static final String DATA_EXTENSION = "csv";
	private static final int BUFFER_SIZE = 100;

	private static final Integer SFTP_ATTEMPTS = 3;

	@Autowired
	private BCiExternalProfleetsContractExportProvider contractExportProvider;

	@Autowired
	private BCiExternalProfleetsCustomerExportProvider customerExportProvider;

	@Autowired
	private BCiExternalProfleetsContractTypeExportProvider contractTypeExportProvider;

	@Autowired
	private BCiExternalProfleetsConditionPeriodExportProvider conditionPeriodExportProvider;

	@Autowired
	private BCiExternalProfleetsModelSetExportProvider modelSetExportProvider;

	@Autowired
	private BCiExternalProfleetsUserExportProvider userExportProvider;

	@Autowired
	private BCiExternalProfleetsRequestPremiumExportProvider requestPremiumExportProvider;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Override
	public BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			BCiExternalExportLogCommand aExportLogCommand,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExternalSystemDataExportType) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		Date lastExportPerformedAt = resolveLastExportPerformedAt(aExternalSystemId, aExternalSystemDataExportType);
		BCcDataId externalSystemLogId = aExportLogCommand.logExport(
				aExternalSystemId,
				aSessionUser.getUserId(),
				BCnExternalSystemOperationType.DATA_EXPORT,
				aExternalSystemDataExportType,
				0,
				null);

		BCcExportContextHolder exportDataIdHolder = transactionalConcurrencyMediator.execute(() -> resolveExportDataScope(
				mandantEO,
				lastExportPerformedAt),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Profleet export - init");

		BCiTemporaryFileManager temporaryFileManager = resolveTemporaryFileManager(aMandant);
		File tempFile = createTemporaryFile(temporaryFileManager);

		BCiExternalExportResult externalExportResult;
		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(tempFile))) {
			executeInBatch(
					exportDataIdHolder.getCustomerContractIdSet(),
					(aBuffer) -> contractExportProvider.exportData(bos, aBuffer, exportDataIdHolder, externalSystemLogId));
			executeInBatch(
					exportDataIdHolder.getCustomerIdSet(),
					(aBuffer) -> customerExportProvider.exportData(bos, aBuffer, exportDataIdHolder, externalSystemLogId));
			executeInBatch(
					exportDataIdHolder.getCustomerContractTypeIdSet(),
					(aBuffer) -> contractTypeExportProvider.exportData(bos, aBuffer, exportDataIdHolder, externalSystemLogId));
			executeInBatch(
					exportDataIdHolder.getContractCarModelBonusConditionIdSet(),
					(aBuffer) -> conditionPeriodExportProvider.exportData(bos, aBuffer, exportDataIdHolder, externalSystemLogId));
			executeInBatch(
					exportDataIdHolder.getCarModelIdSet(),
					(aBuffer) -> modelSetExportProvider.exportData(bos, aBuffer, exportDataIdHolder, externalSystemLogId));
			executeInBatch(
					exportDataIdHolder.getUserIdSet(),
					(aBuffer -> userExportProvider.exportData(bos, aBuffer, exportDataIdHolder, externalSystemLogId)));
			executeInBatch(
					exportDataIdHolder.getCarBonusApplicationIdSet(),
					(aBuffer -> requestPremiumExportProvider.exportData(bos, aBuffer, exportDataIdHolder, externalSystemLogId)));

			saveExportedData(tempFile, aMandant);
		}
		catch (Throwable aException) {
			boolean success = performRollback(externalSystemLogId);
			String msg = success ? "Rollback has been successful" : "Rollback has failed. !";
			throw new RuntimeException("Data export has failed!" + msg + " [" + externalSystemLogId + "]", aException);
		}

		externalExportResult = transactionalConcurrencyMediator.execute(() -> updateExternalSystemExportLog(
				externalSystemLogId,
				tempFile,
				exportDataIdHolder
		), BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Profleet export - storing result file to db");

		return externalExportResult;
	}

	private Date resolveLastExportPerformedAt(
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExternalSystemDataExportType) {

		BCcExternalSystemLogEO externalSystemLogEO = transactionalConcurrencyMediator.execute(
				() -> getDaoManager().getExternalSystemDAO().getLastExternalSystemLog(
						aExternalSystemId,
						BCnExternalSystemOperationType.DATA_EXPORT,
						aExternalSystemDataExportType),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Profleet export init");

		return externalSystemLogEO != null ? externalSystemLogEO.getPerformedAt() : null;

	}

	private void executeInBatch(Set<BCcDataId> aDataIdSet, BCiExportExecutor aExportFunction) {

		Consumer<List<BCcDataId>> advisedExportCommand = (aBuffer) ->
				getTransactionalConcurrencyMediator().execute(
						() -> {
							try {
								aExportFunction.executeExport(aBuffer);
							}
							catch (Throwable aException) {
								if (aException instanceof RuntimeException) {
									throw (RuntimeException) aException;
								}
								throw new RuntimeException(aException);
							}
						},
						BCnCommandType.TRANSACTIONAL_COMMAND,
						"PROFLEETS EXPORT");

		List<BCcDataId> buffer = new ArrayList<>(BUFFER_SIZE);
		for (BCcDataId dataId : aDataIdSet) {
			buffer.add(dataId);

			if (buffer.size() >= BUFFER_SIZE) {
				advisedExportCommand.accept(buffer);
				buffer.clear();
			}
		}

		if (buffer.size() > 0) {
			advisedExportCommand.accept(buffer);
		}
	}

	private void saveExportedData(File aTempFile, BCnMandant aMandant) throws IOException {
		String path = BCcExternalProfleetsConfiguration.getOutputPathFor(aMandant);

		if (StringUtils.isEmpty(path)) {
			return;
		}

		File file = new File(path);
		if (!file.exists()) {
			boolean created = file.createNewFile();
			if (!created) {
				getLogger().warn("The file [" + path + "] couldn't be created!");
			}
		}

		FileUtils.copyFile(aTempFile, file);
	}

	private boolean performRollback(BCcDataId aExportLogId) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		try {
			Stream.of(
					contractExportProvider,
					customerExportProvider,
					contractTypeExportProvider,
					conditionPeriodExportProvider,
					modelSetExportProvider,
					userExportProvider,
					requestPremiumExportProvider)
					.forEach(e -> transactionalConcurrencyMediator.execute(
							() -> e.performExportRollback(aExportLogId),
							BCnCommandType.TRANSACTIONAL_COMMAND,
							"PROFLEET EXPORT ROLLBACK"));

			transactionalConcurrencyMediator.execute(() -> {
				BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExportLogId, LockMode.PESSIMISTIC_WRITE);
				externalSystemDAO.deleteExternalSystemLog(externalSystemLogEO);

			}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "PROFLEET EXPORT ROLLBACK");

		}
		catch (Exception aException) {
			getLogger().error("Export data rollback has failed!", aException);
			return false;
		}

		return true;
	}

	private BCiExternalExportResult updateExternalSystemExportLog(
			BCcDataId aExternalSystemLogId,
			File aTempFile,
			BCiExportContextHolder aExportContextHolder) {

		BCiDocumentOTO newDocumentOTO = null;
		BCcDocumentEO documentEO = null;
		try {
			byte[] bytes = FileUtils.readFileToByteArray(aTempFile);
			newDocumentOTO = createDocumentOTO(bytes, DATA_EXTENSION);
			documentEO = BCsResourceUtils.insertDocument(getDaoManager(), newDocumentOTO, false);
		}
		catch (IOException aE) {
			getLogger().error("Exported file cant be stored in DB", aE);
		}

		Integer processedRecordCount = aExportContextHolder.getExportDataIdCount();

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.PESSIMISTIC_WRITE);
		externalSystemLogEO.setDocument(documentEO);
		externalSystemLogEO.setProcessedRecordCount(processedRecordCount);

		return new BCcExternalDefaultExportResult(newDocumentOTO, processedRecordCount);
	}

	private BCcExportContextHolder resolveExportDataScope(BCcMandantEO aMandantEO, Date aLastExportPerformedAt) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMandantEO.getMandantId());
		Date profleetsCarBonusApplicationExportSince = systemConfigurationEO.getProfleetsApplicationExportSince();
		Date profleetsCustomerContractExportSince = systemConfigurationEO.getProfleetsContractExportSince();
		Date profleetsCustomerContractExportUntil = systemConfigurationEO.getProfleetsContractExportUntil();

		if (profleetsCarBonusApplicationExportSince.before(profleetsCustomerContractExportSince)) {
			throw new IllegalStateException("Invalid system configuration !");
		}

		Set<BCcDataId> customerContractIdSet = new HashSet<>();
		Set<BCcDataId> customerIdSet = new HashSet<>();
		Set<BCcDataId> contractCarModelBonusConditionIdSet = new HashSet<>();
		Set<BCcDataId> carModelIdSet = new HashSet<>();

		// temp user id set
		Set<BCcDataId> tempUserIdSet = new HashSet<>();

		List<BCcCustomerContractEO> customerContractList = customerDAO.resolveCustomerContractList(
				aMandantEO.getMandantId(),
				null,
				profleetsCustomerContractExportSince,
				profleetsCustomerContractExportUntil,
				BCnCustomerContractState.ACTIVE,
				BCnCustomerContractState.EXPIRED);

		for (BCcCustomerContractEO customerContractEO : customerContractList) {

			BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
			Date contractStateChangedAt = lastCustomerContractHistoryEO.getContractStateChangedAt();

			boolean updatedContract =
					aLastExportPerformedAt == null || contractStateChangedAt == null || !contractStateChangedAt.before(aLastExportPerformedAt);

			customerContractIdSet.add(customerContractEO.getCustomerContractId());
			tempUserIdSet.add(customerContractEO.getCreateUserId());

			BCcCustomerEO customerEO = customerContractEO.getCustomer();
			customerIdSet.add(customerEO.getCustomerId());
			tempUserIdSet.add(customerEO.getCreateUserId());

			List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = customerContractEO.getCustomerContractPeriodCollection();

			for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {
				BCcCustomerContractConditionEO customerContractConditionEO = customerContractPeriodEO.getCustomerContractCondition();
				if (customerContractConditionEO.getCarModelSet() == null) {
					continue;
				}

				Date customerContractPeriodChangeDate = customerContractPeriodEO.getChangeDate();
				boolean updateContractPeriod =
						updatedContract || customerContractPeriodChangeDate == null || !customerContractPeriodChangeDate.before(aLastExportPerformedAt);

				Collection<BCcCustomerContractCarModelBonusEO> contractCarModelBonusCollection = customerContractPeriodEO.getCustomerContractCarModelBonusCollection();
				for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : contractCarModelBonusCollection) {
					if (customerContractCarModelBonusEO.getDiscount() != null) {
						Date bonusChangeDate = customerContractCarModelBonusEO.getChangeDate();
						if (updateContractPeriod || bonusChangeDate == null || !bonusChangeDate.before(aLastExportPerformedAt)) {
							contractCarModelBonusConditionIdSet.add(customerContractCarModelBonusEO.getCustomerContractCarModelBonusId());
						}

						BCcCarModelEO carModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel();
						carModelIdSet.add(carModelEO.getCarModelId());
					}
				}
			}
		}

		/* Contract type set */
		List<BCcCustomerContractTypeEO> customerContractTypeList = customerDAO.getCustomerContractTypeList(
				aMandantEO.getMandantId(),
				null,
				null,
				null,
				null,
				null);
		Set<BCcDataId> customerContractTypeIdSet = customerContractTypeList.stream().map(BCcCustomerContractTypeEO::getCustomerContractTypeId).collect(
				Collectors.toSet());

		/* Car bonus application */

		Set<BCcDataId> carBonusApplicationIdSet = new HashSet<>();

		BCiCarDAO carDAO = daoManager.getCarDAO();
		List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
				aMandantEO.getMandantId(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnCarBonusApplicationState.PREPARED_FOR_PROFLEETS);

		for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {
			BCcCustomerEO customerEO = carBonusApplicationEO.getCustomer();
			if (customerEO.getMasterCustomer() != null) {
				customerEO = customerEO.getMasterCustomer();
			}

			carBonusApplicationIdSet.add(carBonusApplicationEO.getCarBonusApplicationId());
			customerIdSet.add(customerEO.getCustomerId());
			tempUserIdSet.add(carBonusApplicationEO.getCreateUserId());
		}

		// External user filter

		List<BCcDataId> userIdList = tempUserIdSet.isEmpty()
				? Collections.emptyList()
				: systemDAO.getUserIdList(tempUserIdSet, true, aMandantEO.getMandantId());

		Set<BCcDataId> userIdSet = new HashSet<>(userIdList);

		BCcExportContextHolder dataIdHolder = new BCcExportContextHolder(
				aMandantEO.getMandant(),
				customerContractIdSet,
				customerIdSet,
				customerContractTypeIdSet,
				contractCarModelBonusConditionIdSet,
				carModelIdSet,
				userIdSet,
				carBonusApplicationIdSet);

		return dataIdHolder;
	}

	private File createTemporaryFile(BCiTemporaryFileManager aTemporaryFileManager) {
		try {
			return aTemporaryFileManager.createTemporaryFile();
		}
		catch (IOException aE) {
			throw new IllegalStateException("Cant create temporary file", aE);
		}
	}

	private BCiTemporaryFileManager resolveTemporaryFileManager(BCnMandant aMandant) {

		String filePrefix = "tmp" + aMandant.getItemCode();

		BCcTemporaryFileManagerSettings temporaryFileManagerSettings = new BCcTemporaryFileManagerSettings(
				filePrefix,
				null,
				BCcExternalProfleetsConfiguration.getTempDirectoryPath(),
				true,
				true,
				true,
				true,
				true,
				false,
				true);

		try {
			return new BCcTemporaryFileManager(temporaryFileManagerSettings);
		}
		catch (IOException aE) {
			throw new IllegalStateException("Cant create file manager", aE);
		}
	}

	@Override
	public void uploadExportedDataToExternalSystem() throws IOException {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Logger logger = getLogger();

		List<File> exportedFileList = Stream.of(
				resolveFileForUpload(BCnMandant.PEUGEOT, currentDate),
				resolveFileForUpload(BCnMandant.CITROEN, currentDate))
				.filter(Objects::nonNull).collect(Collectors.toList());
		Set<File> fileProcessQueue = new HashSet<>(exportedFileList);

		try {
			BCsSFTPUtils.executeSFTPOperation(
					BCcExternalProfleetsConfiguration.getSftpHost(),
					BCcExternalProfleetsConfiguration.getSftpUserName(),
					BCcExternalProfleetsConfiguration.getSftpPassword(),
					(aSFTPClient, aFile) -> {
						SFTPFileTransfer fileTransfer = aSFTPClient.getFileTransfer();
						fileTransfer.setTransferListener(new LoggingTransferListener(BCsSFTPUtils.createSFTPLoggerFactory(logger)));
						fileTransfer.upload(new FileSystemFile(aFile), BCcExternalProfleetsConfiguration.getSftpDir());
					},
					BCsSFTPUtils.getDefensiveTimeoutStrategy(SFTP_ATTEMPTS),
					fileProcessQueue,
					logger
			);
		}
		finally {
			archiveExportedFiles(currentDate, exportedFileList, fileProcessQueue);
		}
	}

	private File resolveFileForUpload(BCnMandant aMandant, Date aDate) throws IOException {

		File file = getExportedFile(aMandant);
		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return file;
		}
		else if (BCnMandant.CITROEN.equals(aMandant)) {
			File dsFile = getExportedFile(BCnMandant.DS);

			if (file == null && dsFile == null) {
				return null;
			}
			else if (file == null || dsFile == null) {
				return file == null ? dsFile : file;
			}
			else {
				try (OutputStream os = new FileOutputStream(file, true);
						InputStream is = new FileInputStream(dsFile)) {
					IOUtils.copy(is, os);
					os.flush();
				}
				catch (IOException ex) {
					throw new IllegalStateException(ex);
				}
				archiveExportedFiles(aDate, Collections.singletonList(dsFile), null);

				return file;
			}
		}
		else {
			return null;
		}

	}

	private File getExportedFile(BCnMandant aMandant) {

		String path = BCcExternalProfleetsConfiguration.getOutputPathFor(aMandant);

		File file = new File(path);
		if (file.exists()) {
			return file;
		}

		return null;
	}

	private void archiveExportedFiles(Date aDate, List<File> aFileList, Set<File> aUnprocessedFileSet) throws IOException {
		String archivePath = BCcExternalProfleetsConfiguration.getArchiveDirectoryPath();
		String date = BCsCommonUtils.formatDateTime(
				aDate,
				"yyyy-MM-dd-HH-mm",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		archivePath = archivePath + "//" + date + "//";

		Path path = Paths.get(archivePath);
		if (!Files.exists(path)) {
			path = Files.createDirectories(path);
		}
		for (File file : aFileList) {
			boolean success = aUnprocessedFileSet == null || !aUnprocessedFileSet.contains(file);
			String fileName = success ? file.getName() : "F_" + file.getName();
			Files.move(file.toPath(), path.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
			boolean deleted = file.delete();
			if (!deleted) {
				getLogger().warn("The file [" + file.getName() + "] couldn't be deleted!");
			}
		}
	}

	private static class BCcExportContextHolder implements BCiExportContextHolder {

		private final BCnMandant mandant;
		private final Set<BCcDataId> customerContractIdSet;
		private final Set<BCcDataId> customerIdSet;
		private final Set<BCcDataId> customerContractTypeIdSet;
		private final Set<BCcDataId> contractCarModelBonusConditionIdSet;
		private final Set<BCcDataId> carModelIdSet;
		private final Set<BCcDataId> userIdSet;
		private final Set<BCcDataId> carBonusApplicationIdSet;

		/**
		 * Creates export data id holder
		 *
		 * @param aMandant mandant
		 * @param aCustomerContractIdSet customer contract id set
		 * @param aCustomerIdSet customer id set
		 * @param aCustomerContractTypeIdSet customer contract type id set
		 * @param aContractCarModelBonusConditionIdSet contract car model bonus condition set
		 * @param aCarModelIdSet car mode id set
		 * @param aUserIdSet user id set
		 * @param aCarBonusApplicationIdSet car bonus application id set
		 */
		BCcExportContextHolder(
				BCnMandant aMandant,
				Set<BCcDataId> aCustomerContractIdSet,
				Set<BCcDataId> aCustomerIdSet,
				Set<BCcDataId> aCustomerContractTypeIdSet,
				Set<BCcDataId> aContractCarModelBonusConditionIdSet,
				Set<BCcDataId> aCarModelIdSet,
				Set<BCcDataId> aUserIdSet,
				Set<BCcDataId> aCarBonusApplicationIdSet) {
			mandant = aMandant;

			customerContractIdSet = Collections.unmodifiableSet(aCustomerContractIdSet);
			customerIdSet = Collections.unmodifiableSet(aCustomerIdSet);
			customerContractTypeIdSet = Collections.unmodifiableSet(aCustomerContractTypeIdSet);
			contractCarModelBonusConditionIdSet = Collections.unmodifiableSet(aContractCarModelBonusConditionIdSet);
			carModelIdSet = Collections.unmodifiableSet(aCarModelIdSet);
			userIdSet = Collections.unmodifiableSet(aUserIdSet);
			carBonusApplicationIdSet = Collections.unmodifiableSet(aCarBonusApplicationIdSet);
		}

		@Override
		public BCnMandant getMandant() {
			return mandant;
		}

		@Override
		public Set<BCcDataId> getCustomerContractIdSet() {
			return customerContractIdSet;
		}

		@Override
		public Set<BCcDataId> getCustomerIdSet() {
			return customerIdSet;
		}

		@Override
		public Set<BCcDataId> getCustomerContractTypeIdSet() {
			return customerContractTypeIdSet;
		}

		@Override
		public Set<BCcDataId> getContractCarModelBonusConditionIdSet() {
			return contractCarModelBonusConditionIdSet;
		}

		@Override
		public Set<BCcDataId> getCarModelIdSet() {
			return carModelIdSet;
		}

		@Override
		public Set<BCcDataId> getUserIdSet() {
			return userIdSet;
		}

		@Override
		public Set<BCcDataId> getCarBonusApplicationIdSet() {
			return carBonusApplicationIdSet;
		}

		@Override
		public Integer getExportDataIdCount() {
			return customerContractIdSet.size() + customerIdSet.size() + customerContractTypeIdSet.size()
					+ contractCarModelBonusConditionIdSet.size() + carModelIdSet.size()
					+ userIdSet.size() + carBonusApplicationIdSet.size();
		}
	}

	@FunctionalInterface
	private interface BCiExportExecutor {

		/**
		 * Execute export of buffered data
		 *
		 * @param aBuffer buffer
		 * @throws Exception e
		 */
		void executeExport(List<BCcDataId> aBuffer) throws Throwable;

	}
}
