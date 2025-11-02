package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.io.BCiTemporaryFileManager;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCcCarModelHelper;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalDefaultExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalMarketMandantExportContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSystemMandantDataConfigurationKey;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.data.BCcDialogD5gf031;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.data.BCiDialogD5gf031;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.data.BCnExternalDialogDataIdentificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.data.BCnExternalDialogDataOperationType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcExternalCronosSaleEO;

/**
 * <p>
 * Title: {@link BCcExternalDialogExportProvider}
 * </p>
 * <p>
 * Description: BCcExternalDialogD5gf031ExportProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12.01.2023 9:48
 */
@Service
public class BCcExternalDialogExportProvider extends BCcExternalCommonExportProvider implements
		BCiExternalDialogExportProvider {

	private static final String DATA_EXTENSION = "txt";
	private static final int BATCH_SIZE = 1000;

	@Autowired
	private BCcCarModelHelper carModelHelper;

	@Override
	public BCiExternalExportResult exportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCiExternalDialogExportContextHolder exportContextHolder = resolveExportContextHolder(
				aSessionUser,
				aMarketMandantId,
				aExternalSystemId,
				aExportType,
				aExportLogCommand);

		if (exportContextHolder == null) {
			return null;
		}

		BCiTemporaryFileManager temporaryFileManager = createTemporaryFileManager(
				"dialog",
				aMarketMandantId,
				BCcExternalDialogConfiguration.getTempDirectoryPath());

		File tempFile;
		try {
			tempFile = temporaryFileManager.createTemporaryFile();
			try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(tempFile))) {
				generateFileMetadata(bos, exportContextHolder);

				BCiCsvSerializer<BCiDialogD5gf031> csvSerializer = createCsvSerializer();
				exportContextHolder.getMarketMandantIdSet().forEach(e -> exportMarketMandantData(
						e,
						bos,
						csvSerializer,
						exportContextHolder));
			}
			catch (Throwable aException) {
				throw new RuntimeException("Dialog export failed!", aException);
			}

		}
		catch (IOException aException) {
			throw new RuntimeException("Dialog export failed!", aException);
		}

		BCiExternalExportResult exportResult = createResult(tempFile, exportContextHolder);
		try {
			File exportFile = createExportFile(
					BCcExternalDialogConfiguration.getOutputPath(),
					exportContextHolder.getExportFileNamePattern());
			FileUtils.copyFile(tempFile, exportFile);
			FileUtils.deleteQuietly(tempFile);
		}
		catch (IOException aE) {
			throw new RuntimeException(aE);
		}

		return exportResult;
	}

	private void exportMarketMandantData(
			BCcDataId aMarketMandantId,
			OutputStream aOutputStream,
			BCiCsvSerializer<BCiDialogD5gf031> aCsvSerializer,
			BCiExternalDialogExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();

		AtomicReference<BCcDataId> lastCronosCf1xId = new AtomicReference<>(null);
		do {
			getTransactionalConcurrencyMediator().execute(
					() -> {
						List<BCcExternalCronosSaleEO> externalCronosSaleList = cronosDAO.getExternalCronosSaleList(
								aMarketMandantId,
								aExportContextHolder.getRelevantExternalSystemLogIdCollection(),
								true,
								aExportContextHolder.getSaleDate(),
								null,
								true,
								lastCronosCf1xId.get(),
								BATCH_SIZE);
						lastCronosCf1xId.set(null);
						try {
							aCsvSerializer.serialize(aOutputStream, externalCronosSaleList, aExternalCronosSaleEO -> {
								lastCronosCf1xId.set(aExternalCronosSaleEO.getCronosCf1xId());
								aExportContextHolder.incrementExportedDataCount(1);
								return convertRecord(aExternalCronosSaleEO, aMarketMandantId, aExportContextHolder);
							});
						}
						catch (Exception aException) {
							throw new RuntimeException(aException);
						}

					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"EXPORT");
		}
		while (lastCronosCf1xId.get() != null);
	}

	private BCiDialogD5gf031 convertRecord(
			BCcExternalCronosSaleEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalDialogExportContextHolder aExportContextHolder) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		String dealerNumber = aDataEO.getDealerNumber();
		if (StringUtils.isEmpty(dealerNumber)) {
			dealerNumber = StringUtils.substring(aDataEO.getDealerRrdi(), 0, 6);
		}

		BCcExternalCarModelVersionEO externalCarModelVersionEO =
				aDataEO.getCarModelVersionCode() != null ? carModelDAO.findExternalCarModelVersion(
						aMarketMandantId,
						aDataEO.getCarModelVersionCode()) : null;

		BCcDialogD5gf031 dialog = new BCcDialogD5gf031();
		if (StringUtils.isEmpty(aDataEO.getVin())) {
			dialog.setDataIdentificationType(BCnExternalDialogDataIdentificationType.NO_VIN);
			dialog.setCarIdentification(aDataEO.getCaf());
		}
		else {
			dialog.setDataIdentificationType(BCnExternalDialogDataIdentificationType.VIN);
			dialog.setCarIdentification(aDataEO.getVin());
		}
		dialog.setOperationType(BCnExternalDialogDataOperationType.UPDATE);

		String carLineCode;
		String carBodyCode;
		String carDesignCode;
		String carEngineCode;
		String carGearBoxCode;
		String carCountryCode;
		String carCustomerSegmentCode;
		String carModelYearCode;
		String carModelYearVersionCode;

		if (externalCarModelVersionEO != null) {
			carLineCode = externalCarModelVersionEO.getCarLineCode();
			carBodyCode = externalCarModelVersionEO.getCarBodyCode();
			carDesignCode = externalCarModelVersionEO.getCarDesignCode();
			carEngineCode = externalCarModelVersionEO.getCarEngineCode();
			carGearBoxCode = externalCarModelVersionEO.getCarGearBoxCode();
			carCountryCode = externalCarModelVersionEO.getCarCountryCode();
			carCustomerSegmentCode = externalCarModelVersionEO.getCarCustomerSegmentCode();
			carModelYearCode = externalCarModelVersionEO.getCarModelYearCode();
			carModelYearVersionCode = externalCarModelVersionEO.getCarModelYearVersionCode();
		}
		else {
			Map<BCnCarModelAttributeType, String> carModelAttributeMap = carModelHelper.parseCarModelAttributesFromLcdvCode(
					aMarketMandantId,
					aDataEO.getCarModelVersionCode());
			if (carModelAttributeMap == null) {
				carModelAttributeMap = Collections.emptyMap();
			}

			carLineCode = carModelAttributeMap.get(BCnCarModelAttributeType.CAR_LINE);
			carBodyCode = carModelAttributeMap.get(BCnCarModelAttributeType.BODY);
			carDesignCode = carModelAttributeMap.get(BCnCarModelAttributeType.DESIGN);
			carEngineCode = carModelAttributeMap.get(BCnCarModelAttributeType.ENGINE);
			carGearBoxCode = carModelAttributeMap.get(BCnCarModelAttributeType.GEAR_BOX);
			carCountryCode = carModelAttributeMap.get(BCnCarModelAttributeType.COUNTRY);
			carCustomerSegmentCode = carModelAttributeMap.get(BCnCarModelAttributeType.CUSTOMER_SEGMENT);
			String carModelYear = carModelAttributeMap.get(BCnCarModelAttributeType.MODEL_YEAR);
			carModelYearCode = StringUtils.substring(carModelYear, 0, 1);
			carModelYearVersionCode = StringUtils.substring(carModelYear, 1, 2);
		}

		BCcExternalCarLineEO externalCarLineEO;
		if (StringUtils.isNotEmpty(carLineCode)) {
			externalCarLineEO = carModelDAO.findExternalCarLine(aMarketMandantId, carLineCode);
		}
		else {
			externalCarLineEO = null;
		}

		dialog.setCarLineCode(carLineCode);
		dialog.setCarBodyCode(carBodyCode);
		dialog.setCarDesignCode(carDesignCode);
		dialog.setCarEngineType(carEngineCode);
		dialog.setCarGearType(carGearBoxCode);
		dialog.setCarCountryCode(carCountryCode);
		dialog.setCarCustomerSegment(carCustomerSegmentCode);
		dialog.setCarModelYear(carModelYearCode);
		dialog.setCarModelYearVersion(carModelYearVersionCode);
		dialog.setCarExternalEquipment(null);
		dialog.setCarExternalColourCode(null);
		dialog.setCarInternalEquipment(null);
		dialog.setCarInternalColourCode(null);

		dialog.setOrderNumber(aDataEO.getCar());
		dialog.setOrderDate(aDataEO.getOrderCreateDate());
		dialog.setSalesContractNumber(aDataEO.getOrderNumber());
		dialog.setSalesContractDate(aDataEO.getSalesCreateDate());
		dialog.setProductionOrderNumber(aDataEO.getCaf());
		dialog.setFirstRegistrationDate(aDataEO.getRegistrationDate());

		dialog.setCarLineName(externalCarLineEO == null ? null : StringUtils.substring(externalCarLineEO.getCarLineName(), 0, 10));
		dialog.setCarModelVersion(
				externalCarModelVersionEO == null ? null : StringUtils.substring(externalCarModelVersionEO.getCarModelVersionName(), 0, 20));
		dialog.setCarExternalEquipmentName(null);
		dialog.setCarExternalColourName(null);
		dialog.setCarInternalEquipmentName(null);
		dialog.setCarInternalColourName(null);

		dialog.setCarLicencePlate(aDataEO.getRegistrationNumber());

		dialog.setDealerNumber(dealerNumber);
		dialog.setSalesmanNumber(null);

		return dialog;
	}

	private BCiExternalExportResult createResult(File aExportFile, BCiExternalDialogExportContextHolder aExportContextHolder) {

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

	private BCiExternalDialogExportContextHolder resolveExportContextHolder(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemId,
			BCnExternalSystemDataExportType aExportType,
			BCiExternalExportLogCommand aExportLogCommand) {

		BCiExternalDialogExportContextHolder exportContextHolder = getTransactionalConcurrencyMediator().execute(() -> {

			BCcExternalSystemConfigurationEO externalSystemConfigurationEO = resolveExternalSystemConfigurationForExport(
					aMarketMandantId,
					aExternalSystemId);

			if (StringUtils.isEmpty(externalSystemConfigurationEO.getExportFileNamePattern())) {
				return null;
			}

			Map<BCcExternalSystemMandantDataConfigurationKey, String> mandantCodeMap = new HashMap<>();
			Set<BCcDataId> marketMandantIdSet = new HashSet<>();

			resolveMarketMandantScope(externalSystemConfigurationEO, marketMandantIdSet, mandantCodeMap, null);
			String marketCountryCode = externalSystemConfigurationEO.getMarket().getMarketCountryCollection().stream()
					.map(e -> e.getCountry().getExternalCountryCode()).findFirst().orElse(null);

			BCiDaoManager daoManager = getDaoManager();
			BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

			BCcExternalSystemLogEO lastExternalSystemLogEO = externalSystemDAO.findLastExternalSystemLog(
					aExternalSystemId,
					BCnExternalSystemOperationType.DATA_EXPORT,
					aExportType,
					null);

			Date previousExportDate = lastExternalSystemLogEO != null ? lastExternalSystemLogEO.getPerformedAt() : null;

			Date saleStarDate = BCsCommonUtils.parseShortDate(
					"01.01.2021",
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());
			Date saleEndDate = BCsCommonUtils.parseShortDate(
					"31.12.2022",
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			BCcDateRange saleDate = BCcDateRange.of(
					BCsCommonUtils.normalizeValidSince(saleStarDate),
					BCsCommonUtils.normalizeValidUntil(saleEndDate));

			List<BCcDataId> externalSystemLogIdList = externalSystemDAO.getExternalSystemLogIdList(
					BCnExternalSystemType.CRONOS.getItemCode(),
					BCnExternalSystemOperationType.DATA_IMPORT,
					Set.of(
							BCnExternalSystemOperationState.PROCESS_FINISHED,
							BCnExternalSystemOperationState.AFTER_PROCESS_READY_TO_START,
							BCnExternalSystemOperationState.AFTER_PROCESS_RUNNING,
							BCnExternalSystemOperationState.AFTER_PROCESS_FINISHED),
					BCcDateRange.of(previousExportDate, null),
					marketMandantIdSet);

			if (externalSystemLogIdList.isEmpty()) {
				return null;
			}

			BCcDataId externalSystemLogId = aExportLogCommand.logExport(
					aSessionUser.getUserId(),
					BCnExternalSystemOperationType.DATA_EXPORT,
					aExportType,
					0,
					null);

			return new BCcExternalDialogExportContextHolder(
					externalSystemLogId,
					aMarketMandantId,
					marketMandantIdSet,
					externalSystemConfigurationEO.getMarketId(),
					externalSystemConfigurationEO.getExternalMarketCode(),
					marketCountryCode,
					externalSystemConfigurationEO.getMandant().getMandant(),
					mandantCodeMap,
					externalSystemConfigurationEO.getExportFileNamePattern(),
					BCsDateTimeUtils.createCurrentDate(),
					lastExternalSystemLogEO != null ? lastExternalSystemLogEO.getPerformedAt() : null,
					saleDate,
					externalSystemLogIdList);

		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "DIALOG export - init");

		return exportContextHolder;
	}

	protected String resolveExportName(BCiSessionUser aSessionUser, BCiExternalDialogExportContextHolder aExportContextHolder) {
		String date = BCsCommonUtils.formatDateTime(
				BCsDateTimeUtils.createCurrentDate(),
				"YYYYMMdd",
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		return date + "_" + "DIALOG" + "_" + aExportContextHolder.resolveMandantCode(null, null)
				+ aExportContextHolder.resolveMarketCode(null)
				+ ".csv";
	}

	private void generateFileMetadata(OutputStream aOutputStream, BCiExternalDialogExportContextHolder aContextHolder) throws IOException {

		BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(
				aOutputStream,
				Charset.forName(BCcExternalDialogConfiguration.getEncoding())));

		Date exportDate = aContextHolder.getExportDate();
		String formattedExportDate = BCsCommonUtils.formatDateTime(
				exportDate,
				"yyyyMMdd",
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		bufferedWriter.write("D5GF03100V                 ");
		bufferedWriter.write(formattedExportDate);
		bufferedWriter.write(StringUtils.CR + StringUtils.LF);
		bufferedWriter.flush();

	}

	private BCiCsvSerializer<BCiDialogD5gf031> createCsvSerializer() {

		BCcCsvAnnotationTranslateMappingStrategy<BCiDialogD5gf031> strategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				BCiDialogD5gf031.class);

		BCiCsvSerializer<BCiDialogD5gf031> serializer = new BCcCsvSerializer<>(
				strategy,
				BCcCsvFixedLengthWriter.class,
				Charset.forName(BCcExternalDialogConfiguration.getEncoding()));

		DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(BCcExternalDialogConfiguration.getLocale());
		decimalFormatSymbols.setDecimalSeparator('.');

		serializer.registerSerializer(Boolean.class, (aValue, aMetadata) -> {
					if (aValue == null) {
						return StringUtils.EMPTY;
					}
					else {
						return aValue ? "1" : "0";
					}
				}
		);

		serializer.registerSerializer(String.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			return aValue.replace("\n", " ");
		});

		serializer.registerSerializer(BigDecimal.class, (aValue, aMetadata) -> {
			if (aMetadata == null || aMetadata.length < 1 || StringUtils.isEmpty(aMetadata[0])) {
				return StringUtils.EMPTY;
			}
			NumberFormat decimalFormat = new DecimalFormat(aMetadata[0], decimalFormatSymbols);

			String formattedValue = decimalFormat.format(aValue);
			return formattedValue;
		});
		serializer.registerSerializer(BCnExternalDialogDataIdentificationType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			return aValue.getItemCode();
		});
		serializer.registerSerializer(BCnExternalDialogDataOperationType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			return aValue.getItemCode();
		});

		return serializer;
	}

	private static final class BCcExternalDialogExportContextHolder extends BCcExternalMarketMandantExportContextHolder
			implements BCiExternalDialogExportContextHolder {

		private final String exportFileNamePattern;
		private final Date exportDate;
		private final Date previousExportDate;
		private final BCcDateRange saleDate;
		private final Collection<BCcDataId> relevantExternalSystemLogIdCollection;

		/**
		 * External dialog export context holder
		 *
		 * @param aExternalSystemLogId external system log id
		 * @param aPrimaryMarketMandantId market mandant id
		 * @param aMarketMandantIdSet market mandant id set
		 * @param aMarketId market id
		 * @param aMarketCode market code
		 * @param aCountryCode market country name
		 * @param aPrimaryMandant primary mandant
		 * @param aMandantCodeMap mandant code map
		 * @param aExportFileNamePattern file name pattern
		 * @param aExportDate export date
		 * @param aPreviousExportDate previous export date
		 * @param aSaleDateRange sale date range
		 * @param aRelevantExternalSystemLogIdCollection relevant id collection
		 */
		private BCcExternalDialogExportContextHolder(
				BCcDataId aExternalSystemLogId,
				BCcDataId aPrimaryMarketMandantId,
				Set<BCcDataId> aMarketMandantIdSet,
				BCcDataId aMarketId,
				String aMarketCode,
				String aCountryCode,
				BCnMandant aPrimaryMandant,
				Map<BCcExternalSystemMandantDataConfigurationKey, String> aMandantCodeMap,
				String aExportFileNamePattern,
				Date aExportDate,
				Date aPreviousExportDate,
				BCcDateRange aSaleDateRange,
				Collection<BCcDataId> aRelevantExternalSystemLogIdCollection) {
			super(
					aExternalSystemLogId,
					aPrimaryMarketMandantId,
					aMarketMandantIdSet,
					aMarketId,
					aMarketCode,
					aCountryCode,
					aPrimaryMandant,
					aMandantCodeMap);
			exportFileNamePattern = aExportFileNamePattern;
			exportDate = aExportDate;
			previousExportDate = aPreviousExportDate;
			saleDate = aSaleDateRange;
			relevantExternalSystemLogIdCollection = aRelevantExternalSystemLogIdCollection;
		}

		@Override
		public String getExportFileNamePattern() {
			return exportFileNamePattern;
		}

		@Override
		public Date getExportDate() {
			return exportDate;
		}

		@Override
		public Date getPreviousExportDate() {
			return previousExportDate;
		}

		public BCcDateRange getSaleDate() {
			return saleDate;
		}

		@Override
		public Collection<BCcDataId> getRelevantExternalSystemLogIdCollection() {
			return relevantExternalSystemLogIdCollection;
		}
	}
}
