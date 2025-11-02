package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collection;
import java.util.Objects;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcAbstractExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.common.splitter.BCcExternalDataSplitter;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.bl.core.sales.BCiSalesCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalCronosImportProvider}
 * </p>
 * <p>
 * Description: External CRONOS import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 14:22
 */
@Service
public class BCcExternalCronosImportProvider extends BCcExternalCommonImportProvider implements BCiExternalCronosImportProvider {

	private static final Integer DELTA_BUFFER_THRESHOLD = 100;

	@Autowired
	private BCcExternalCronosAf1xProvider af1xProvider;

	@Autowired
	private BCcExternalCronosCf1xProvider cf1xProvider;

	@Autowired
	private BCcExternalCronosCf2xProvider cf2xProvider;

	@Autowired
	private BCcExternalCronosCf5xProvider cf5xProvider;

	@Autowired
	private BCcExternalCronosCr1xProvider cr1xProvider;

	@Autowired
	private BCcExternalCronosDp1xProvider dp1xProvider;

	@Autowired
	private BCcExternalCronosDt1xProvider dt1xProvider;

	@Autowired
	private BCcExternalCronosEn1xProvider en1xProvider;

	@Autowired
	private BCcExternalCronosLa1xProvider la1xProvider;

	@Autowired
	private BCcExternalCronosLo1xProvider lo1xProvider;

	@Autowired
	private BCcExternalCronosTi1xProvider ti1xProvider;

	@Autowired
	private BCcExternalCronosVe1xProvider ve1xProvider;

	@Autowired
	private BCcExternalCronosEcdcProvider ecdcProvider;

	@Autowired
	private BCiSalesCoreService salesCoreService;

	@Override
	public BCiExternalImportInitConfiguration<BCiExternalCronosImportResult> resolveImportInitConfiguration() {
		BCcExternalImportInitConfiguration<BCiExternalCronosImportResult> importInitConfiguration = new BCcExternalImportInitConfiguration<>(
				(aExternalSystemLogId, aMetadataResolver) -> {

					validateMetadata(aMetadataResolver);
					return new BCcExternalExternalCronosImportResult(aExternalSystemLogId, getLogger());
				},
				(aInputStream, aProcessTask) -> null);

		return importInitConfiguration;
	}

	private void validateMetadata(BCiExternalImportInitConfiguration.BCiExternalImportSourceMetadataResolver aMetadataResolver) {

		String metadata = aMetadataResolver.resolveMetadata(aInputStream -> {
			BufferedReader reader = new BufferedReader(new InputStreamReader(aInputStream, BCcExternalCronosConfiguration.getEncoding()));
			String line = reader.readLine();
			return line;
		});

		if (StringUtils.isNotEmpty(BCcExternalCronosConfiguration.getHeaderCode())) {
			if (!metadata.contains(BCcExternalCronosConfiguration.getHeaderCode())) {
				throw new BCxInvalidDataException("Ivalid input type!");
			}
		}

	}

	@Override
	public void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalCronosImportResult> aExternalSystemLogCommand,
			BCiExternalCronosImportResult aImportResult) throws Exception {

		BCcExternalDataSplitter<BCnExternalCronosDataType> dataSplitter = new BCcExternalDataSplitter<>();
		dataSplitter.parse(
				BCnExternalCronosDataType::findDataType,
				aInputStream,
				BCcExternalCronosConfiguration.getEncoding(),
				(aDataType, aIs) -> {
					if (!aDataType.isSupported()) {
						return;
					}

					BCiExternalCronosCommonImportProvider<?> importProvider = resolveImportProvider(aDataType);
					if (importProvider == null) {
						aImportResult.appendWarning(null, "Unsupported data type [" + aDataType + "]!");
						return;
					}
					importSplitData(aIs, importProvider, aExternalSystemConfigurationResolver, aExternalSystemLogCommand, aImportResult);

				});

	}

	private BCiExternalCronosCommonImportProvider<?> resolveImportProvider(BCnExternalCronosDataType aExternalCronosDataType) {

		BCiExternalCronosCommonImportProvider<?> importProvider = Stream.of(
				af1xProvider,
				cf1xProvider,
				cf2xProvider,
				cf5xProvider,
				cr1xProvider,
				dp1xProvider,
				dt1xProvider,
				en1xProvider,
				la1xProvider,
				lo1xProvider,
				ti1xProvider,
				ve1xProvider,
				ecdcProvider)
				.filter(e -> BCsObjectUtils.objectsEqual(
						e.getDataType(),
						aExternalCronosDataType))
				.findAny().orElse(null);

		return importProvider;
	}

	private <T extends BCiExternalMarketMandantDependantData> void importSplitData(
			InputStream aInputStream,
			BCiExternalCronosCommonImportProvider<T> aImportProvider,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCiExternalImportLogCommand<BCiExternalCronosImportResult> aExternalSystemLogCommand,
			BCiExternalCronosImportResult aImportResult) {

		BCiCsvParser<T, ?> parser = aImportProvider.createCsvParser();

		parser.parse(
				aInputStream,
				DELTA_BUFFER_THRESHOLD,
				null,
				aBuffer -> {
					getTransactionalConcurrencyMediator().execute(
							() -> {

								BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
								BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
										aImportResult.getExternalSystemLogId(),
										LockMode.NONE);

								for (T record : aBuffer) {
									aImportProvider.importData(record, aExternalSystemConfigurationResolver, externalSystemLogEO, aImportResult);
								}

							},
							BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
							"Arcad assigment import - " + aImportProvider.getDataType());

					aImportResult.incrementProcessedRecordCount(aBuffer.size());
					aExternalSystemLogCommand.logImport(aImportResult, false);
				}
		);

		if (parser.getFailedLineNumbers() != null && parser.getFailedLineNumbers().length > 0) {
			aImportResult.appendViolation(null, aImportProvider.getDataType().toString(), StringUtils.join(parser.getFailedLineNumbers(), ","));
		}

	}

	@Override
	public void afterImport(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection) {

		executeBatchImport(
				(externalSystemLogIdCollection, lastCronosCf1xId, recordCount, violationCollector) -> BCsCommonUtils.logExecutionTime(
						() -> salesCoreService.updateSales(
								aMarketMandantId,
								externalSystemLogIdCollection,
								lastCronosCf1xId,
								recordCount,
								violationCollector),
						"Cronos after import batch processing [" + aMarketMandantId + "]. Last id [" + lastCronosCf1xId + "]",
						getLogger()),
				aExternalSystemLogIdCollection,
				20);
	}

	private static final class BCcExternalExternalCronosImportResult
			extends BCcAbstractExternalImportResult<BCiExternalCronosImportResultContext>
			implements BCiExternalCronosImportResult {

		/**
		 * @param aExternalLogId log id
		 * @param aLogger logger
		 */
		private BCcExternalExternalCronosImportResult(BCcDataId aExternalLogId, Logger aLogger) {
			super(aExternalLogId, aLogger);
		}

		@Override
		public BCiExternalCronosImportResultContext resolveResultContext(
				BCcDataId aMarketId,
				BCcDataId aMarketMandantId,
				String aDataContextCode) {

			if (aMarketId != null && aMarketMandantId == null) {
				throw new IllegalArgumentException("Invalid data context!");
			}

			BCnExternalCronosDataType cronosDataType;
			if (aDataContextCode == null) {
				cronosDataType = null;
			}
			else {
				cronosDataType = BCnExternalCronosDataType.valueOf(aDataContextCode);
			}

			return resolveResultContext(aMarketMandantId, cronosDataType);
		}

		@Override
		public BCiExternalCronosImportResultContext resolveResultContext(BCcDataId aMarketMandantId, BCnExternalCronosDataType aDataType) {
			BCcExternalCronosImportProvider.BCcExternalCronosImportResultContext resultContext = new BCcExternalCronosImportProvider.BCcExternalCronosImportResultContext(
					aMarketMandantId,
					aDataType,
					aDataType != null ? aDataType.toString() : null);
			return resultContext;
		}

		@Override
		protected BCiExternalCronosImportResultContext createTotalContext() {
			return resolveResultContext(null, null);
		}

	}

	private static final class BCcExternalCronosImportResultContext implements BCiExternalCronosImportResultContext {

		private final BCnExternalCronosDataType dataType;
		private final BCcDataId marketMandantId;
		private final String dataContextCode;

		private BCcExternalCronosImportResultContext(
				BCcDataId aMarketMandantId,
				BCnExternalCronosDataType aDataType,
				String aDataContextCode) {
			dataType = aDataType;
			marketMandantId = aMarketMandantId;
			dataContextCode = aDataContextCode;
		}

		@Override
		public BCnExternalCronosDataType getDataType() {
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
			BCcExternalCronosImportProvider.BCcExternalCronosImportResultContext that = (BCcExternalCronosImportProvider.BCcExternalCronosImportResultContext) aOther;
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
