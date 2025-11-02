package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.core.common.BCiParallelStreamProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcAbstractExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonCarImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultItem;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.common.splitter.BCcExternalDataSplitter;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiCommonGeosData;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;

/**
 * <p>
 * Title: {@link BCcExternalGeosImportProvider}
 * </p>
 * <p>
 * Description: External GEOS import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.10.2020 17:07
 */
@Service
public class BCcExternalGeosImportProvider extends BCcExternalCommonCarImportProvider implements BCiExternalGeosImportProvider {

	private static final Integer DELTA_BUFFER_THRESHOLD = 250;

	@Autowired
	private BCiExternalGeosCarModelVersionImportProvider carModelVersionImportProvider;

	@Autowired
	private BCiExternalGeosCarModelOptionImportProvider carModelOptionImportProvider;

	@Autowired
	private BCiExternalGeosCarModelOptionCategoryImportProvider carModelOptionCategoryImportProvider;

	@Autowired
	private BCiExternalGeosCarModelVersionOptionImportProvider carModelVersionOptionImportProvider;

	@Autowired
	private BCiExternalGeosCarModelVersionPaintAndTrimImportProvider carModelVersionPaintAndTrimImportProvider;

	@Autowired
	private BCiExternalGeosCarModelVersionOptionPriceImportProvider carModelVersionOptionPriceImportProvider;

	@Autowired
	private BCiExternalGeosCarLineImportProvider carLineImportProvider;

	@Autowired
	private BCiExternalGeosCarBodyImportProvider carBodyImportProvider;

	@Autowired
	private BCiExternalGeosCarCountryImportProvider carCountryImportProvider;

	@Autowired
	private BCiExternalGeosCarCustomerSegmentImportProvider carCustomerSegmentImportProvider;

	@Autowired
	private BCiExternalGeosCarDesignImportProvider carDesignImportProvider;

	@Autowired
	private BCiExternalGeosCarEngineImportProvider carEngineImportProvider;

	@Autowired
	private BCiExternalGeosCarFuelImportProvider carFuelImportProvider;

	@Autowired
	private BCiExternalGeosCarGearBoxImportProvider carGearBoxImportProvider;

	@Autowired
	private BCiExternalGeosCarTaxImportProvider carTaxImportProvider;

	@Autowired
	private BCiExternalGeosCarUtilizationImportProvider carUtilizationImportProvider;

	@Autowired
	private BCiExternalGeosCapReferenceImportProvider capReferenceImportProvider;

	@Autowired
	private BCiParallelStreamProvider parallelStreamProvider;

	@Override
	public BCiExternalImportInitConfiguration<BCiExternalGeosImportResult> resolveImportInitConfiguration(BCiSessionUser aSessionUser) {
		BCiExternalImportInitConfiguration<BCiExternalGeosImportResult> externalImportInitConfiguration = new BCcExternalImportInitConfiguration<>(
				(aExternalSystemLogId, aMetadataResolver) -> new BCcExternalExternalGeosImportResult(
						aExternalSystemLogId,
						parseImportMetadata(aSessionUser, aMetadataResolver),
						getLog()),
				(aInputStream, aProcessTask) -> null);

		return externalImportInitConfiguration;
	}

	@Override
	public void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalGeosImportResult> aExternalSystemLogCommand,
			BCiExternalGeosImportResult aImportResult) throws Exception {

		Date importDate = aImportResult.getImportDate();

		BCcExternalDataSplitter<BCnExternalGeosDataType> dataSplitter = new BCcExternalDataSplitter<>();
		dataSplitter.setBufferSize(DELTA_BUFFER_THRESHOLD);
		dataSplitter.parse(
				BCnExternalGeosDataType::findDataType,
				aInputStream,
				BCcExternalGeosConfiguration.getEncoding(),
				(aDataType, aIs) -> {
					if (!aDataType.isSupported()) {
						return;
					}

					BCiExternalGeosCommonImportProvider<?> importProvider = resolveImportProvider(aDataType);
					if (importProvider == null) {
						aImportResult.appendWarning(null, "Unsupported data type [" + aDataType + "]!");
						return;
					}
					importSplitData(
							aIs,
							importProvider,
							aExternalSystemConfigurationResolver,
							aExternalSystemLogCommand,
							importDate,
							aImportResult);
				});

		Map<BCnExternalGeosDataType, Set<BCcDataId>> datatypeResult = resolveDataTypeMarketMandantIdMap(aImportResult);
		for (Map.Entry<BCnExternalGeosDataType, Set<BCcDataId>> entry : datatypeResult.entrySet()) {
			BCiExternalGeosCommonImportProvider<?> importProvider = resolveImportProvider(entry.getKey());
			if (importProvider != null) {
				importProvider.afterImport(entry.getValue(), importDate);
			}
		}
	}

	private Date parseImportMetadata(
			BCiSessionUser aSessionUser,
			BCiExternalImportInitConfiguration.BCiExternalImportSourceMetadataResolver aMetadataResolver) {

		String metadata = aMetadataResolver.resolveMetadata(aInputStream -> {
			BufferedReader reader = new BufferedReader(new InputStreamReader(aInputStream, BCcExternalGeosConfiguration.getEncoding()));
			String line = reader.readLine();
			return line;
		});

		if (StringUtils.isNotEmpty(BCcExternalGeosConfiguration.getHeaderCode())) {
			if (!metadata.contains(BCcExternalGeosConfiguration.getHeaderCode())) {
				throw new BCxInvalidDataException("Ivalid input type!");
			}
		}

		Date date = resolveImportDate(aSessionUser, metadata);
		return date;
	}

	private Date resolveImportDate(BCiSessionUser aSessionUser, String aLine) {
		Date importDate = null;
		try {
			importDate = parseImportDate(aLine);
		}
		catch (ParseException aException) {
			getLog().error("Invalid import date!", aException);
		}

		if (importDate == null) {
			getLog().warn("Invalid import date! Current date is used instead!");
			importDate = BCsDateTimeUtils.getStartOfDay(Calendar.getInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()));
		}
		return importDate;
	}

	private Date parseImportDate(String aLine) throws ParseException {

		if (StringUtils.isEmpty(aLine)) {
			return null;
		}

		String dateInString = StringUtils.trim(aLine);
		getLog().info("GEOS Import metadata : [" + aLine + "]");
		if (dateInString.length() < 8) {
			return null;
		}

		dateInString = StringUtils.substring(dateInString, dateInString.length() - 8);
		getLog().info("GEOS Import date : [" + dateInString + "]");
		SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");

		Date date = formatter.parse(dateInString);

		return date;
	}

	private <T extends BCiCommonGeosData> void importSplitData(
			InputStream aInputStream,
			BCiExternalGeosCommonImportProvider<T> aImportProvider,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCiExternalImportLogCommand<BCiExternalGeosImportResult> aExternalSystemLogCommand,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		BCiCsvParser<T, ?> parser = aImportProvider.createCsvParser();

		parser.parse(
				aInputStream,
				DELTA_BUFFER_THRESHOLD,
				null,
				aBuffer -> {
					getTransactionalConcurrencyMediator().execute(
							() -> aImportProvider.importData(aExternalSystemConfigurationResolver, aBuffer, aImportDate, aImportResult),
							BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
							"GEOS import - " + aImportProvider.getDataType());

					aImportResult.incrementProcessedRecordCount(aBuffer.size());
					aExternalSystemLogCommand.logImport(aImportResult, false);
				}
		);

		if (parser.getFailedLineNumbers() != null && parser.getFailedLineNumbers().length > 0) {
			aImportResult.appendViolation(null, aImportProvider.getDataType().toString(), StringUtils.join(parser.getFailedLineNumbers(), ","));
		}

	}

	@Override
	public void afterImport(BCiSessionUser aSessionUser, Collection<BCiExternalGeosImportResult> aGeosImportResultCollection) {

		Set<BCcDataId> externalSystemLogIdSet = aGeosImportResultCollection.stream()
				.map(BCiExternalImportResult::getExternalSystemLogId).collect(Collectors.toSet());

		Set<BCcDataId> marketMandantIdSet = aGeosImportResultCollection.stream().flatMap(e -> e.getResultList(false).stream())
				.map(BCiExternalImportResultItem::getResultContext)
				.map(BCiExternalImportResultContext::getMarketMandantId)
				.filter(Objects::nonNull)
				.collect(Collectors.toSet());

		parallelStreamProvider.executeParallelOperations(marketMandantIdSet, aMarketMandantId -> {
			clearIncompleteData(aMarketMandantId);
			updateCarModelSets(aSessionUser, aMarketMandantId);
			updateCarModels(aMarketMandantId, externalSystemLogIdSet);
		}, aMarketMandantId -> "Geos after import - " + aMarketMandantId);

	}

	private void clearIncompleteData(BCcDataId aMarketMandantId) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		clearIncompleteData(
				() -> carModelDAO.getExternalCarLineList(
						aMarketMandantId,
						null,
						null,
						null,
						true,
						null,
						null),
				carModelDAO::deleteExternalCarLine, "External car line");
		clearIncompleteData(
				() -> carModelDAO.getExternalCarModelOptionCategoryList(
						aMarketMandantId,
						true),
				carModelDAO::deleteExternalCarModelOptionCategory, "External car model option category");
		clearIncompleteData(
				() -> carModelDAO.getExternalCarModelOptionList(
						aMarketMandantId,
						null,
						true),
				carModelDAO::deleteExternalCarModelOption, "Extenral car model option");
		clearIncompleteData(
				() -> carModelDAO.getExternalCarModelVersionList(
						aMarketMandantId,
						null,
						null,
						null,
						true,
						null),
				carModelDAO::deleteExternalCarModelVersion, "External car model version");
		clearIncompleteData(
				() -> carModelDAO.getExternalCarModelVersionOptionList(aMarketMandantId, null, null, null, null, true, null),
				carModelDAO::deleteExternalCarModelVersionOption, "External car model version");

	}

	private <T> void clearIncompleteData(Supplier<List<T>> aDataProvider, Consumer<T> aDataDeletionConsumer, String aDescription) {
		getTransactionalConcurrencyMediator().execute(
				() -> {
					List<T> dataList = aDataProvider.get();
					getLog().info("Deleting incomplate record [" + aDescription + "] - " + dataList.size() + " records for deletion!");
					for (T data : dataList) {
						aDataDeletionConsumer.accept(data);
					}
				},
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Clean incomplete data");
	}

	private BCiExternalGeosCommonImportProvider<?> resolveImportProvider(BCnExternalGeosDataType aExternalGeosDataType) {

		BCiExternalGeosCommonImportProvider<?> importProvider = Stream.of(
				carModelVersionImportProvider,
				carModelOptionImportProvider,
				carModelOptionCategoryImportProvider,
				carModelVersionOptionImportProvider,
				carModelVersionPaintAndTrimImportProvider,
				carModelVersionOptionPriceImportProvider,
				carLineImportProvider,
				carBodyImportProvider,
				carCountryImportProvider,
				carCustomerSegmentImportProvider,
				carDesignImportProvider,
				carEngineImportProvider,
				carFuelImportProvider,
				carGearBoxImportProvider,
				carTaxImportProvider,
				carUtilizationImportProvider,
				capReferenceImportProvider).filter(e -> BCsObjectUtils.objectsEqual(
				e.getDataType(),
				aExternalGeosDataType)).findAny().orElse(null);

		return importProvider;
	}

	private Map<BCnExternalGeosDataType, Set<BCcDataId>> resolveDataTypeMarketMandantIdMap(BCiExternalGeosImportResult aGeosImportResult) {

		Collection<BCiExternalImportResultItem<BCiExternalGeosImportResultContext>> resultCollection = aGeosImportResult.getResultList(false);

		Map<BCnExternalGeosDataType, Set<BCcDataId>> dataTypeResult = resultCollection.stream()
				.map(BCiExternalImportResultItem::getResultContext)
				.filter(e -> e.getDataType() != null && e.getMarketMandantId() != null)
				.collect(Collectors.groupingBy(
						BCiExternalGeosImportResultContext::getDataType,
						Collectors.mapping(BCiExternalImportResultContext::getMarketMandantId, Collectors.toSet())));

		return dataTypeResult;
	}

	private static final class BCcExternalExternalGeosImportResult extends BCcAbstractExternalImportResult<BCiExternalGeosImportResultContext>
			implements BCiExternalGeosImportResult {

		private final Date importDate;

		/**
		 * @param aExternalLogId external log id
		 * @param aImportDate import date
		 * @param aLogger logger
		 */
		private BCcExternalExternalGeosImportResult(BCcDataId aExternalLogId, Date aImportDate, Logger aLogger) {
			super(aExternalLogId, aLogger);
			importDate = aImportDate;
		}

		@Override
		public BCiExternalGeosImportResultContext resolveResultContext(
				BCcDataId aMarketId,
				BCcDataId aMarketMandantId,
				String aDataContextCode) {

			if (aMarketId != null && aMarketMandantId == null) {
				throw new IllegalArgumentException("Invalid data context!");
			}

			BCnExternalGeosDataType geosDataType;
			if (aDataContextCode == null) {
				geosDataType = null;
			}
			else {
				geosDataType = BCnExternalGeosDataType.valueOf(aDataContextCode);
			}

			return resolveResultContext(aMarketMandantId, geosDataType);
		}

		@Override
		public BCiExternalGeosImportResultContext resolveResultContext(BCcDataId aMarketMandantId, BCnExternalGeosDataType aDataType) {
			BCcExternalGeosImportResultContext resultContext = new BCcExternalGeosImportResultContext(
					aMarketMandantId,
					aDataType,
					aDataType != null ? aDataType.toString() : null);
			return resultContext;
		}

		@Override
		protected BCiExternalGeosImportResultContext createTotalContext() {
			return resolveResultContext(null, null);
		}

		@Override
		public Date getImportDate() {
			return importDate;
		}
	}

	private static final class BCcExternalGeosImportResultContext implements BCiExternalGeosImportResultContext {

		private final BCnExternalGeosDataType dataType;
		private final BCcDataId marketMandantId;
		private final String dataContextCode;

		private BCcExternalGeosImportResultContext(
				BCcDataId aMarketMandantId,
				BCnExternalGeosDataType aDataType,
				String aDataContextCode) {
			dataType = aDataType;
			marketMandantId = aMarketMandantId;
			dataContextCode = aDataContextCode;
		}

		@Override
		public BCnExternalGeosDataType getDataType() {
			return dataType;
		}

		@Override
		public BCcDataId getMarketId() {
			return null;
		}

		@Override
		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		@Override
		public String getDataContextCode() {
			return dataContextCode;
		}

		@Override
		public boolean equals(Object aOther) {
			if (this == aOther) {
				return true;
			}
			if (aOther == null || getClass() != aOther.getClass()) {
				return false;
			}
			BCcExternalGeosImportResultContext that = (BCcExternalGeosImportResultContext) aOther;
			return dataType == that.dataType
					&& Objects.equals(marketMandantId, that.marketMandantId)
					&& Objects.equals(dataContextCode, that.dataContextCode);
		}

		@Override
		public int hashCode() {
			return Objects.hash(dataType, marketMandantId, dataContextCode);
		}
	}

}
