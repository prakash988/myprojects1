package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCcgdExternalSystemImportDataReceptionNotificationEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCigdExternalSystemImportDataReceptionNotificationEmailDataOTO;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemImportDataReceptionNotificationMailService;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCsExternalProviderUtils;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.BCiExternalDialogImportService.BCiCustomerContractCarModelBonusesDuplicationSettings;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCcDialogD5df005;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCcDialogD5gf031;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCcDialogD5gf053;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCcGlobalDialogCarData;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCiGlobalDialogCarData;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCnExternalDialogDataIdentificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.car.BCnExternalDialogDataOperationType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalDialogProvider}
 * </p>
 * <p>
 * Description: External DIALOG provider implementation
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
 * @date 13. 2. 2014 13:15:54
 */
@Service
public class BCcExternalDialogProvider extends BCcExternalCommonProvider implements BCiExternalDialogProvider {

	private static final int DELTA_BUFFER_THRESHOLD = 20;

	@Autowired
	private BCiExternalDialogD5df005ImportProvider dialogD5df005ImportProvider;

	@Autowired
	private BCiExternalDialogD5gf031ImportProvider dialogD5gf031ImportProvider;

	@Autowired
	private BCiExternalDialogD5gf053ImportProvider dialogD5gf053ImportProvider;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiExternalDialogImportService externalDialogImportService;

	@Autowired
	private BCiExternalSystemImportDataReceptionNotificationMailService extsysImportDataReceptionNotificationMailService;

	@Override
	protected String getExternalSystemCode(BCnMandant aMandant) {

		switch (aMandant) {
		case PEUGEOT:
			return "DIAAP";
		case CITROEN:
			return "DIAAC";
		case DS:
			return "DIAAD";
		default:
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]!");
		}
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		importData(aSessionUser, BCnMandant.PEUGEOT);
		importData(aSessionUser, BCnMandant.CITROEN);
		importData(aSessionUser, BCnMandant.DS);
	}

	@Override
	public BCiDocumentOTO exportInternalData(
			BCiSessionUser aSessionUser,
			BCnExternalSystemDataExportType aDataExportType,
			BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method exportInternalData not supported!");
	}

	/**
	 * Imports the data for given mandant
	 *
	 * @param aSessionUser the session user
	 * @param aMandant the mandant
	 */
	private void importData(final BCiSessionUser aSessionUser, final BCnMandant aMandant) {

		String sourcePath = BCcExternalDialogConfiguration.getSourcePathFor(aMandant);
		String filePattern = BCcExternalDialogConfiguration.getFilePatternFor(aMandant);
		if (StringUtils.isEmpty(sourcePath) && StringUtils.isEmpty(filePattern)) {
			getLogger().warn("Source path and file pattern for the import are empty! mandant: [" + aMandant.toString() + "]");
			return;
		}

		String archivePathString = BCcExternalDialogConfiguration.getArchivePathFor(aMandant);
		Path archivePath = StringUtils.isNotEmpty(archivePathString) ? BCsCommonUtils.getResourcePath(archivePathString) : null;

		Set<Path> pathSet = BCsExternalProviderUtils.resolvePathSet(sourcePath, filePattern);

		BCcExternalDialogDataParser parser = new BCcExternalDialogDataParser();

		final StringBuilder violationCollector = new StringBuilder();
		final Map<BCnExternalDialogDataType, BCcImportResult> importResultMap = new HashMap<>();
		final Map<BCnExternalDialogDataType, BCiGlobalDialogCarData> globalCarDataMap = new HashMap<>();

		for (Path filePath : pathSet) {
			violationCollector.setLength(0);
			importResultMap.clear();
			globalCarDataMap.clear();

			Throwable t = null;
			long startMillis = System.currentTimeMillis();
			try {
				final String encoding = BCcExternalDialogConfiguration.getEncoding();

				String fileName = filePath.getFileName().toString();
				String filePathString = filePath.toString();
				violationCollector.append("File: ").append(filePathString).append("\n");

				try (InputStream is = BCsStreamUtils.loadStream(null, filePathString, true)) {
					parser.parse(is, encoding, (aDataType, aInputStream) -> {

						switch (aDataType) {
						case D5DF005:
							importData(
									aMandant,
									aDataType,
									aInputStream,
									encoding,
									BCcDialogD5df005.class,
									dialogD5df005ImportProvider,
									violationCollector,
									globalCarDataMap,
									importResultMap);
							break;

						case D5GF031:
							importData(
									aMandant,
									aDataType,
									aInputStream,
									encoding,
									BCcDialogD5gf031.class,
									dialogD5gf031ImportProvider,
									violationCollector,
									globalCarDataMap,
									importResultMap);
							break;

						case D5GF053:
							importData(
									aMandant,
									aDataType,
									aInputStream,
									encoding,
									BCcDialogD5gf053.class,
									dialogD5gf053ImportProvider,
									violationCollector,
									globalCarDataMap,
									importResultMap);
							break;

						default:
							break;
						}
					});
				}

				if (archivePath != null) {
					Files.move(filePath, archivePath.resolve(fileName));
				}

				BCiCarDAO carDAO = getDaoManager().getCarDAO();
				BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

				BCcDataId mandantId = systemDAO.getMandant(aMandant).getMandantId();

				List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
						mandantId,
						null,
						null,
						null,
						null,
						null,
						null,
						false,
						false,
						null,
						null,
						null,
						null,
						false,
						null,
						null);

				String additionalInfo = updateCarBonusApplicationExternalCars(carBonusApplicationList, null);
				if (additionalInfo != null) {
					violationCollector.append("\n");
					violationCollector.append(additionalInfo);
				}

				int totalCount = 0;
				for (BCcImportResult importResult : importResultMap.values()) {
					totalCount = totalCount + importResult.getCount();
				}

				boolean duplicateSimilarLcdv = BCcExternalDialogConfiguration.isDuplicateSimilarLcdvFor(aMandant);
				if (duplicateSimilarLcdv) {
					additionalInfo = duplicateCustomerContractCarModelBonuses(mandantId);
					if (additionalInfo != null) {
						violationCollector.append("\n");
						violationCollector.append(additionalInfo);
					}
				}

				logExternalSystemOperation(
						getExternalSystemId(aMandant),
						aSessionUser.getUserId(),
						BCnExternalSystemOperationType.DATA_IMPORT,
						null,
						totalCount,
						null);
			}
			catch (Exception e) {
				t = e;
				/* Skip the rest of the files and prevent after import from being ran */
				return;
			}
			finally {
				long endMillis = System.currentTimeMillis();
				String operationDuration = BCsExternalProviderUtils.formatOperationDuration(startMillis, endMillis);
				postProcessFileImport(aSessionUser, aMandant, t, violationCollector, importResultMap, operationDuration);
			}
		}
	}

	/**
	 * Imports the DIALOG data
	 *
	 * @param <S> type returned
	 * @param <T> type constructed
	 * @param aMandant the mandant
	 * @param aDataType the data type
	 * @param aInputStream the input stream
	 * @param aCharsetName the name of the charset
	 * @param aBeanClass the bean class
	 * @param aImportProvider the import provider
	 * @param aViolationCollector the violation collector
	 * @param aGlobalCarDataMap the map with the global car data
	 * @param aImportResultMap the map with import results
	 */
	private <S, T extends S> void importData(
			final BCnMandant aMandant,
			BCnExternalDialogDataType aDataType,
			final InputStream aInputStream,
			final String aCharsetName,
			final Class<T> aBeanClass,
			final BCiExternalDialogCommonImportProvider<S> aImportProvider,
			final StringBuilder aViolationCollector,
			Map<BCnExternalDialogDataType, BCiGlobalDialogCarData> aGlobalCarDataMap,
			Map<BCnExternalDialogDataType, BCcImportResult> aImportResultMap) {

		BCiGlobalDialogCarData globalDialogCarData = aGlobalCarDataMap.computeIfAbsent(aDataType, k -> new BCcGlobalDialogCarData());

		BCiCsvParser<S, T> parser = new BCcCsvParser<>(new BCcCsvAnnotationTranslateMappingStrategy<>(aBeanClass));

		parser.setCharset(Charset.forName(aCharsetName));
		parser.setReaderClass(BCcCsvFixedLengthReader.class);
		parser.setBarberCommand(aString -> {

			String s = aString;
			s = StringUtils.defaultIfEmpty(s == null ? null : s.trim(), null);

			return s;
		});

		parser.registerConverter(
				BCnExternalDialogDataIdentificationType.class,
				(aValue, aMetadata) -> {

					BCnExternalDialogDataIdentificationType dataIdentificationType = BCnExternalDialogDataIdentificationType.findItem(aValue);
					if (dataIdentificationType == null) {
						throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
								+ BCnExternalDialogDataIdentificationType.class.getSimpleName() + "!", null);
					}
					return dataIdentificationType;
				});

		parser.registerConverter(BCnExternalDialogDataOperationType.class, (aValue, aMetadata) -> {

			BCnExternalDialogDataOperationType dataOperationType = BCnExternalDialogDataOperationType.findItem(aValue);
			if (dataOperationType == null) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
						+ BCnExternalDialogDataOperationType.class.getSimpleName() + "!", null);
			}
			return dataOperationType;
		});

		parser.parse(
				aInputStream,
				DELTA_BUFFER_THRESHOLD,
				aBuffer -> getTransactionalConcurrencyMediator().execute(() -> aImportProvider.importData(
						aMandant,
						aBuffer,
						globalDialogCarData,
						aViolationCollector),
						BCnCommandType.NO_TRANSACTIONAL_COMMAND, "DIALOG import"));

		int count = parser.getParsedEntryCount();
		String[] failedLines = parser.getFailedLineNumbers();

		BCcImportResult importResult = aImportResultMap.computeIfAbsent(aDataType, k -> new BCcImportResult());

		importResult.append(count, failedLines);
	}

	/**
	 * Post processing of the DIALOG file
	 *
	 * @param aSessionUser the session user
	 * @param aMandant the mandant
	 * @param aException Possible exception
	 * @param aViolationCollector the violation collector
	 * @param aImportResultMap the map with import results
	 * @param aOperationDuration operation duration
	 */
	private void postProcessFileImport(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			Throwable aException,
			StringBuilder aViolationCollector,
			Map<BCnExternalDialogDataType, BCcImportResult> aImportResultMap,
			String aOperationDuration) {

		int totalCount = 0;
		List<String> totalFailedLineList = new ArrayList<>();

		for (Entry<BCnExternalDialogDataType, BCcImportResult> importResultEntry : aImportResultMap.entrySet()) {
			BCnExternalDialogDataType externalDialogDataType = importResultEntry.getKey();
			BCcImportResult importResult = importResultEntry.getValue();

			totalCount = totalCount + importResult.getCount();
			List<String> failedLineList = importResult.getFailedLineList();
			if (!failedLineList.isEmpty()) {
				totalFailedLineList.add(externalDialogDataType.getName());
				totalFailedLineList.addAll(failedLineList);
			}
		}

		sendNotificationEmail(
				aMandant,
				"DIALOG IMPORT",
				aSessionUser.getUserDisplayName(),
				null,
				aException,
				totalCount,
				totalFailedLineList.toArray(new String[0]),
				aViolationCollector.toString().replace("\n", "<br/>"),
				aOperationDuration,
				aException != null);
	}

	private String updateCarBonusApplicationExternalCars(
			List<BCcCarBonusApplicationEO> aCarBonusApplicationList,
			BCiProgressHolder aProgressHolder) {

		List<String> msgList = new LinkedList<>();

		for (final BCcCarBonusApplicationEO carBonusApplicationEO : aCarBonusApplicationList) {

			BCcDataId carBonusApplicationId = carBonusApplicationEO.getCarBonusApplicationId();

			if (aProgressHolder != null) {
				aProgressHolder.update();
			}

			String msg = getTransactionalConcurrencyMediator().execute(
					() -> carCoreService.updateCarBonusApplicationData(carBonusApplicationId),
					BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"DIALOG import - update external car");

			if (StringUtils.isNotEmpty(msg)) {
				msgList.add(msg);
			}
		}

		return StringUtils.join(msgList.toArray(), "<br/>");
	}

	private String duplicateCustomerContractCarModelBonuses(BCcDataId aMandantId) {

		List<String> messageList = new LinkedList<>();

		BCiCustomerContractCarModelBonusesDuplicationSettings settings = getTransactionalConcurrencyMediator().execute(
				() -> externalDialogImportService.getCustomerContractCarModelBonusesDuplicationSettings(aMandantId),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND, "DIALOG import - getCustomerContractCarModelBonusesDuplicationSettings");

		Date startChangeDate = settings.getStartChangeDate();
		Date endChangeDate = settings.getEndChangeDate();
		Date startValidSinceDate = settings.getContractPeriodValidSinceStartDate();
		Date endValidSinceDate = settings.getContractPeriodValidSinceEndDate();

		Map<String, Map<BCcDataId, List<BCcDataId>>> externalCarModelVersionCarModelIdMap = getTransactionalConcurrencyMediator().execute(
				() -> externalDialogImportService.updateExternalCarModelVersionLcdvCodes(
						aMandantId,
						startChangeDate,
						endChangeDate,
						messageList),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"DIALOG import - update external car model version LCDV codes");

		Map<String, Set<BCcDataId>> processedCustomerContractPeriodIdMap = getTransactionalConcurrencyMediator().execute(
				() -> externalDialogImportService.duplicateCustomerContractCarModelBonusesByExternalCarModelVersionChanges(
						aMandantId,
						startValidSinceDate,
						endValidSinceDate,
						externalCarModelVersionCarModelIdMap,
						messageList),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"DIALOG import - duplicate customer contract car model bonuses by external car mode version changes");

		getTransactionalConcurrencyMediator().execute(
				() -> externalDialogImportService.duplicateCustomerContractCarModelBonusesByCustomerContractPeriodChanges(
						aMandantId,
						startValidSinceDate,
						endValidSinceDate,
						startChangeDate,
						endChangeDate,
						processedCustomerContractPeriodIdMap,
						messageList),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"DIALOG import - duplicate customer contract car model bonuses by customer contract period changes");

		return StringUtils.join(messageList.toArray(), "<br/>");
	}

	@Override
	public void checkImportDataReception() {

		Arrays.stream(BCnMandant.values()).forEach(this::checkImportDataReception);
	}

	private void checkImportDataReception(BCnMandant aMandant) {
		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		BCcExternalSystemLogEO lastExternalSystemLog = externalSystemDAO.getLastExternalSystemLog(
				getExternalSystemId(aMandant),
				BCnExternalSystemOperationType.DATA_IMPORT,
				null);

		if (lastExternalSystemLog == null) {
			return;
		}

		Date performedAt = lastExternalSystemLog.getPerformedAt();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date theLowestPerformedDate = BCsDateTimeUtils.add(currentDate, -BCsDateTimeUtils.MILLISECONDS_PER_HOUR * 25);

		if (theLowestPerformedDate.compareTo(performedAt) > 0) {

			String sourcePath = BCcExternalDialogConfiguration.getSourcePathFor(aMandant);
			String filePattern = BCcExternalDialogConfiguration.getFilePatternFor(aMandant);

			String fileName = sourcePath + "/" + filePattern;

			String warningNotifications = getWarningNotifications(aMandant, fileName, performedAt);

			final BCigdExternalSystemImportDataReceptionNotificationEmailDataOTO extsysImportDataReceptionNotificationEmailDataOTO = new BCcgdExternalSystemImportDataReceptionNotificationEmailDataOTO();
			extsysImportDataReceptionNotificationEmailDataOTO.setExternalSystem("DIALOG");
			extsysImportDataReceptionNotificationEmailDataOTO.setWarningNotifications(warningNotifications);

			try {
				getTransactionalConcurrencyMediator().execute(() -> {
					getLogger().info("Sending notification email...");
					extsysImportDataReceptionNotificationMailService.sendEmail(() -> extsysImportDataReceptionNotificationEmailDataOTO);

				}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "WARNING – DIALOG - email notification");
			}
			catch (Throwable t) {
				getLogger().error("Sending of the extsys import data reception notification email has failed!", t);
			}
		}
	}

	private String getWarningNotifications(BCnMandant aMandant, String aFileName, Date aLastExternalSystemLog) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		ArrayList<String> warningNotificationList = new ArrayList<>();

		for (Date i = BCsDateTimeUtils.add(aLastExternalSystemLog, BCsDateTimeUtils.MILLISECONDS_PER_DAY);
				 currentDate.compareTo(i) > 0; i = BCsDateTimeUtils.add(i, BCsDateTimeUtils.MILLISECONDS_PER_DAY)) {
			warningNotificationList.add(aMandant.getText() + ": " + aFileName + " " + BCsDateUtils.formatToStringWithoutTime(i));
		}

		return String.join("<br/>", warningNotificationList);
	}

	private static class BCcImportResult {

		private int count;
		private final List<String> failedLineList;

		/**
		 * Constructs {@link BCcImportResult}
		 */
		BCcImportResult() {
			count = 0;
			failedLineList = new ArrayList<>();
		}

		/**
		 * Appends the results
		 *
		 * @param aCount the number of processed records
		 * @param aFailedLines the array of failed lines
		 */
		public void append(int aCount, String[] aFailedLines) {
			count = count + aCount;
			if (aFailedLines != null) {
				failedLineList.addAll(Arrays.asList(aFailedLines));
			}
		}

		/**
		 * @return the count
		 */
		public int getCount() {
			return count;
		}

		/**
		 * @return the failedLineList
		 */
		public List<String> getFailedLineList() {
			return failedLineList;
		}

	}

}
