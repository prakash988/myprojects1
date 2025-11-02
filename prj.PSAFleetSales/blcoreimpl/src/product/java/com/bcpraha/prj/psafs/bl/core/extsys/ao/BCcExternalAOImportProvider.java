package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import net.schmizz.sshj.sftp.RemoteResourceInfo;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerContractConditionCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsSFTPUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalAOImportProvider}
 * </p>
 * <p>
 * Description: External AO Import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 9:48
 */
@Service
public class BCcExternalAOImportProvider implements BCiExternalAOImportProvider {

	private static final Integer SFTP_ATTEMPTS = 3;

	@Autowired
	private BCiExternalAOCarModelVersionImportProvider carModelVersionImportProvider;

	@Autowired
	private BCiExternalAOCarLineImportProvider carLineImportProvider;

	@Autowired
	private BCiExternalAOCarBodyImportProvider carBodyImportProvider;

	@Autowired
	private BCiExternalAOCarCountryImportProvider carCountryImportProvider;

	@Autowired
	private BCiExternalAOCarCustomerSegmentImportProvider carCustomerSegmentImportProvider;

	@Autowired
	private BCiExternalAOCarDesignImportProvider carDesignImportProvider;

	@Autowired
	private BCiExternalAOCarEngineImportProvider carEngineImportProvider;

	@Autowired
	private BCiExternalAOCarFuelImportProvider carFuelImportProvider;

	@Autowired
	private BCiExternalAOCarGearBoxImportProvider carGearBoxImportProvider;

	@Autowired
	private BCiExternalAOCarTaxImportProvider carTaxImportProvider;

	@Autowired
	private BCiExternalAOCarUtilizationImportProvider carUtilizationImportProvider;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiCustomerContractConditionCoreService contractConditionCoreService;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	public void importExternalData(BCnMandant aMandant, BCiAOImportResult aImportResult) {

		String sourcePath = BCcExternalAOConfiguration.getInputPathForMandant(aMandant);
		String archivePathString = BCcExternalAOConfiguration.getArchiveDirectoryPath();
		String filePattern = BCcExternalAOConfiguration.getFilePrefixForMandant(aMandant) + "*";

		if (StringUtils.isEmpty(sourcePath) && StringUtils.isEmpty(filePattern)) {
			getLogger().warn("Source path and file pattern for the import are empty! mandant: [" + aMandant.toString() + "]");
			return;
		}

		Path archivePath = StringUtils.isNotEmpty(archivePathString) ? BCsCommonUtils.getResourcePath(archivePathString) : null;

		Set<Path> pathSet = BCsExternalProviderUtils.resolvePathSet(sourcePath, filePattern);

		aImportResult.setImportDone(!pathSet.isEmpty());

		List<BCiExternalAOCommonImportProvider> providerList = Stream.of(
				carModelVersionImportProvider,
				carLineImportProvider,
				carBodyImportProvider,
				carCountryImportProvider,
				carCustomerSegmentImportProvider,
				carDesignImportProvider,
				carEngineImportProvider,
				carFuelImportProvider,
				carGearBoxImportProvider,
				carTaxImportProvider,
				carUtilizationImportProvider)
				.collect(Collectors.toList());

		for (Path filePath : pathSet) {

			String fileName = filePath.getFileName().toString();
			try (ZipFile zipFile = new ZipFile(filePath.toString())) {

				Set<String> fileNames = zipFile.stream().map(ZipEntry::getName).collect(Collectors.toSet());

				for (BCiExternalAOCommonImportProvider importProvider : providerList) {
					try {
						importDataFromZip(zipFile, fileNames, aMandant, aImportResult, importProvider);
					}
					catch (IOException aE) {
						String msg = "The import of the [" + importProvider.getFilePrefix() + "] has failed.";
						getLogger().error(msg, aE);
						StringBuilder violationCollector = aImportResult.getViolationCollector();
						violationCollector.append("\n[ERROR] ").append(msg).append("\n").append(ExceptionUtils.getStackTrace(aE));
					}
				}

				if (archivePath != null) {
					try {
						zipFile.close();
						Files.move(filePath, archivePath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
					}
					catch (IOException aE) {
						throw new IllegalStateException("File archiving failed!", aE);
					}
				}
			}
			catch (IOException e) {
				throw new IllegalStateException(e);
			}
		}
	}

	private void importDataFromZip(
			ZipFile aZipFile,
			Set<String> aFileNameSet,
			BCnMandant aMandant,
			BCiAOImportResult aImportResult,
			BCiExternalAOCommonImportProvider aExternalAOCommonImportProvider) throws IOException {

		String filePrefix = aExternalAOCommonImportProvider.getFilePrefix();

		List<String> fileNameList = aFileNameSet.stream().filter(e -> StringUtils.startsWith(
				e,
				filePrefix)).collect(Collectors.toList());

		if (fileNameList.size() > 1) {
			throw new IllegalStateException(
					"Thre exist multiple import files for Cant decide correct import provider for [" + filePrefix
							+ "]!");
		}

		if (fileNameList.isEmpty()) {
			getLogger().info("There is no matching file for the [" + filePrefix + "] provider");
		}
		else {
			aFileNameSet.removeAll(fileNameList);

			String fileName = fileNameList.get(0);

			ZipEntry entry = aZipFile.getEntry(fileName);
			InputStream inputStream = aZipFile.getInputStream(entry);

			Date date = resolveImportDate(fileName, filePrefix);
			aExternalAOCommonImportProvider.importData(aMandant, inputStream, date, aImportResult);
		}
	}

	private Date resolveImportDate(String aFileName, String aFilePrefix) {

		String importDateString = StringUtils.remove(aFileName, aFilePrefix + "_");
		importDateString = StringUtils.remove(importDateString, ".txt");
		DateFormat format = new SimpleDateFormat("yyyyMMdd_HHmmss", LocaleContextHolder.getLocale());
		try {
			Date date = format.parse(importDateString);
			return date;
		}
		catch (ParseException aE) {
			getLogger().error(
					"Can not parse the import date [" + aFileName + "] for [" + aFilePrefix + "] provider. The current date is used instead!");
			return BCsDateTimeUtils.createCurrentDate();
		}

	}

	@Override
	public List<String> downloadExternalData() {

		Set<BCcTransferFileInfo> pathPairSet = new HashSet<>();

		addTransferFileInfoForMandant(BCnMandant.PEUGEOT, pathPairSet);
		addTransferFileInfoForMandant(BCnMandant.CITROEN, pathPairSet);
		addTransferFileInfoForMandant(BCnMandant.DS, pathPairSet);

		List<String> fileNameList = new ArrayList<>();

		BCsSFTPUtils.executeSFTPOperation(
				BCcExternalAOConfiguration.getSftpHost(),
				BCcExternalAOConfiguration.getSftpUserName(),
				BCcExternalAOConfiguration.getSftpPassword(),
				(aSFTPClient, aData) -> {
					List<RemoteResourceInfo> remoteResourceInfoList = aSFTPClient.ls(aData.getRemotePath(), e -> {
						String fileName = e.getName();
						return StringUtils.isNotEmpty(fileName) && StringUtils.startsWith(fileName, aData.getFilePrefix());
					});
					for (RemoteResourceInfo resourceInfo : remoteResourceInfoList) {
						aSFTPClient.get(resourceInfo.getPath(), aData.getLocalePath());
						fileNameList.add(resourceInfo.getName());
					}
				},
				BCsSFTPUtils.getSimpleFailureStrategy(SFTP_ATTEMPTS),
				pathPairSet,
				getLogger());

		return fileNameList;
	}

	private void addTransferFileInfoForMandant(BCnMandant aMandant, Set<BCcTransferFileInfo> aTransferFileInfoSet) {

		String sftpPath = BCcExternalAOConfiguration.getSftpPathForMandant(aMandant);
		String inputPath = BCcExternalAOConfiguration.getInputPathForMandant(aMandant);
		String filePrefixForMandant = BCcExternalAOConfiguration.getFilePrefixForMandant(aMandant);

		if (StringUtils.isNotEmpty(sftpPath) && StringUtils.isNotEmpty(inputPath)) {
			aTransferFileInfoSet.add(new BCcTransferFileInfo(sftpPath, inputPath, filePrefixForMandant));
		}
	}

	@Override
	public void afterDownload() {

		String citroenInputPath = BCcExternalAOConfiguration.getCitroenInputPath();
		String citroenFilePrefix = BCcExternalAOConfiguration.getCitroenFilePrefix();
		String dsInputPath = BCcExternalAOConfiguration.getDsInputPath();
		String dsFilePrefix = BCcExternalAOConfiguration.getDsFilePrefix();

		Path sourcePath = BCsCommonUtils.getResourcePath(citroenInputPath);

		try (Stream<Path> paths = Files.walk(sourcePath, 1)) {
			paths
					.filter(Files::isRegularFile)
					.map(Path::toFile)
					.filter(File::isFile)
					.filter(e -> StringUtils.startsWith(e.getName(), citroenFilePrefix))
					.forEach(e -> {

						String extension = FilenameUtils.getExtension(e.getName());
						String outputPath = dsInputPath + "//" + dsFilePrefix + "." + extension;

						try {
							File file = new File(outputPath);
							if (!file.exists()) {
								boolean created = file.createNewFile();
								if (created) {
									FileUtils.copyFile(e, file);
								}
							}
							else {
								getLogger().warn("The AO data for DS already exist!");
							}
						}
						catch (IOException aE) {
							getLogger().error("AO data copying for DS has failed!", aE);
						}

					});
		}
		catch (IOException ex) {
			throw new IllegalStateException(ex);
		}

	}

	@Override
	public void afterImport(BCiSessionUser aSessionUser, BCnMandant aMandant) {

		List<Integer> yearList = resolveCarModelSetYearList(aSessionUser, aMandant);

		for (Integer year : yearList) {
			List<BCcDataId> carModelSetIdList = transactionalConcurrencyMediator.execute(
					() -> carCoreService.updateImportedCarModelSets(
							aSessionUser,
							aMandant,
							year),
					BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Updates imported car model sets");

			for (BCcDataId carModelSetId : carModelSetIdList) {
				transactionalConcurrencyMediator.execute(() -> contractConditionCoreService.updateCustomerContractConditionCarModels(
						aMandant,
						carModelSetId),
						BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Updates customer contract conditions for [" + carModelSetId + "]");

			}
		}
	}

	private List<Integer> resolveCarModelSetYearList(BCiSessionUser aSessionUser, BCnMandant aMandant) {

		List<Integer> carModelSetYearList = transactionalConcurrencyMediator.execute(() -> {
					BCiDaoManager daoManager = getDaoManager();
					BCiSystemDAO systemDAO = daoManager.getSystemDAO();
					BCiCarDAO carDAO = daoManager.getCarDAO();

					BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

					return carDAO.getCarModelSetYearList(
							mandantEO.getMandantId(),
							BCnCarModelType.IMPORT,
							BCnCustomerContractState.ACTIVE);

				},
				BCnCommandType.NO_TRANSACTIONAL_COMMAND, "AO Import");

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		int currentYear = calendar.get(Calendar.YEAR);

		List<Integer> yearList = Stream.of(carModelSetYearList.stream(), Stream.of(currentYear))
				.flatMap(Function.identity())
				.distinct()
				.sorted()
				.collect(Collectors.toList());

		return yearList;

	}

	protected Logger getLogger() {
		return log;
	}

	protected BCiDaoManager getDaoManager() {
		return daoManager;
	}

	private static class BCcTransferFileInfo {

		private final String remotePath;
		private final String localePath;
		private final String filePrefix;

		/**
		 * @param aRemotePath remote path
		 * @param aLocalePath locale path
		 * @param aFilePrefix name pattern
		 */
		BCcTransferFileInfo(String aRemotePath, String aLocalePath, String aFilePrefix) {
			localePath = aLocalePath;
			remotePath = aRemotePath;
			filePrefix = aFilePrefix;
		}

		/**
		 * Gets remotePath
		 *
		 * @return value of remotePath
		 */
		public String getRemotePath() {
			return remotePath;
		}

		/**
		 * Gets localePath
		 *
		 * @return value of localePath
		 */
		public String getLocalePath() {
			return localePath;
		}

		/**
		 * Gets filePrefix
		 *
		 * @return value of filePrefix
		 */
		public String getFilePrefix() {
			return filePrefix;
		}
	}

}
