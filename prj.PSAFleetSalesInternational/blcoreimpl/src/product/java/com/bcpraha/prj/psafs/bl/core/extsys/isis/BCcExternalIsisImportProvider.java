package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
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
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcAbstractExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.common.splitter.BCcExternalDataSplitter;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCnExternalIsisDataType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalIsisImportProvider}
 * </p>
 * <p>
 * Description: External ISIS import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 3:21 PM
 */
@Service
public class BCcExternalIsisImportProvider extends BCcExternalCommonImportProvider implements BCiExternalIsisImportProvider {

	private static final Integer DELTA_BUFFER_THRESHOLD = 100;

	@Autowired
	private BCcExternalIsisCoftProvider coftProvider;

	@Autowired
	private BCcExternalIsisEfftProvider efftProvider;

	@Override
	public BCiExternalImportInitConfiguration<BCiExternalIsisImportResult> resolveImportInitConfiguration() {
		BCcExternalImportInitConfiguration<BCiExternalIsisImportResult> importInitConfiguration = new BCcExternalImportInitConfiguration<>(
				(aExternalSystemLogId, aMetadataResolver) -> {

					validateMetadata(aMetadataResolver);
					return new BCcExternalIsisImportProvider.BCcExternalExternalIsisImportResult(aExternalSystemLogId, getLogger());
				},
				(aInputStream, aProcessTask) -> null);

		return importInitConfiguration;
	}

	private void validateMetadata(BCiExternalImportInitConfiguration.BCiExternalImportSourceMetadataResolver aMetadataResolver) {

		String metadata = aMetadataResolver.resolveMetadata(aInputStream -> {
			BufferedReader reader = new BufferedReader(new InputStreamReader(aInputStream, BCcExternalIsisConfiguration.getEncoding()));
			String line = reader.readLine();
			return line;
		});

		if (StringUtils.isNotEmpty(BCcExternalIsisConfiguration.getHeaderCode())) {
			if (!metadata.contains(BCcExternalIsisConfiguration.getHeaderCode())) {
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
			BCiExternalImportLogCommand<BCiExternalIsisImportResult> aExternalSystemLogCommand,
			BCiExternalIsisImportResult aImportResult) throws Exception {

		BCcExternalDataSplitter<BCnExternalIsisDataType> dataSplitter = new BCcExternalDataSplitter<>();
		dataSplitter.parse(
				BCnExternalIsisDataType::findDataType,
				aInputStream,
				BCcExternalIsisConfiguration.getEncoding(),
				(aDataType, aIs) -> {
					if (!aDataType.isSupported()) {
						return;
					}

					BCiExternalIsisCommonImportProvider<?> importProvider = resolveImportProvider(aDataType);
					if (importProvider == null) {
						aImportResult.appendWarning(null, "Unsupported data type [" + aDataType + "]!");
						return;
					}
					importSplitData(aIs, importProvider, aExternalSystemConfigurationResolver, aExternalSystemLogCommand, aImportResult);

				});

	}

	private BCiExternalIsisCommonImportProvider<?> resolveImportProvider(BCnExternalIsisDataType aExternalIsisDataType) {

		BCiExternalIsisCommonImportProvider<?> importProvider = Stream.of(
						coftProvider,
						efftProvider)
				.filter(e -> BCsObjectUtils.objectsEqual(
						e.getDataType(),
						aExternalIsisDataType))
				.findAny().orElse(null);

		return importProvider;
	}

	private <T extends BCiExternalMarketMandantDependantData> void importSplitData(
			InputStream aInputStream,
			BCiExternalIsisCommonImportProvider<T> aImportProvider,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCiExternalImportLogCommand<BCiExternalIsisImportResult> aExternalSystemLogCommand,
			BCiExternalIsisImportResult aImportResult) {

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
							"ISIS import- " + aImportProvider.getDataType());

					aImportResult.incrementProcessedRecordCount(aBuffer.size());
					aExternalSystemLogCommand.logImport(aImportResult, false);
				}
		);

		if (parser.getFailedLineNumbers() != null && parser.getFailedLineNumbers().length > 0) {
			aImportResult.appendViolation(null, aImportProvider.getDataType().toString(), StringUtils.join(parser.getFailedLineNumbers(), ","));
		}

	}

	@Override
	public void afterImport(BCiSessionUser aSessionUser, BCiExternalIsisImportResult aIsisImportResult) {

//		BCcDataId externalSystemLogId = aIsisImportResult.getExternalSystemLogId();
//		executeBatchImport(salesCoreService::updateSales, externalSystemLogId, 1000);
	}

	private static final class BCcExternalExternalIsisImportResult
			extends BCcAbstractExternalImportResult<BCiExternalIsisImportResultContext>
			implements BCiExternalIsisImportResult {

		/**
		 * @param aExternalLogId log id
		 * @param aLogger logger
		 */
		private BCcExternalExternalIsisImportResult(BCcDataId aExternalLogId, Logger aLogger) {
			super(aExternalLogId, aLogger);
		}

		@Override
		public BCiExternalIsisImportResultContext resolveResultContext(
				BCcDataId aMarketId,
				BCcDataId aMarketMandantId,
				String aDataContextCode) {

			if (aMarketId != null && aMarketMandantId == null) {
				throw new IllegalArgumentException("Invalid data context!");
			}

			BCnExternalIsisDataType isisDataType;
			if (aDataContextCode == null) {
				isisDataType = null;
			}
			else {
				isisDataType = BCnExternalIsisDataType.valueOf(aDataContextCode);
			}

			return resolveResultContext(aMarketMandantId, isisDataType);
		}

		@Override
		public BCiExternalIsisImportResultContext resolveResultContext(BCcDataId aMarketMandantId, BCnExternalIsisDataType aDataType) {
			BCcExternalIsisImportProvider.BCcExternalIsisImportResultContext resultContext = new BCcExternalIsisImportProvider.BCcExternalIsisImportResultContext(
					aMarketMandantId,
					aDataType,
					aDataType != null ? aDataType.toString() : null);
			return resultContext;
		}

		@Override
		protected BCiExternalIsisImportResultContext createTotalContext() {
			return resolveResultContext(null, null);
		}

	}

	private static final class BCcExternalIsisImportResultContext implements BCiExternalIsisImportResultContext {

		private final BCnExternalIsisDataType dataType;
		private final BCcDataId marketMandantId;
		private final String dataContextCode;

		private BCcExternalIsisImportResultContext(
				BCcDataId aMarketMandantId,
				BCnExternalIsisDataType aDataType,
				String aDataContextCode) {
			dataType = aDataType;
			marketMandantId = aMarketMandantId;
			dataContextCode = aDataContextCode;
		}

		@Override
		public BCnExternalIsisDataType getDataType() {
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
			BCcExternalIsisImportProvider.BCcExternalIsisImportResultContext that = (BCcExternalIsisImportProvider.BCcExternalIsisImportResultContext) aOther;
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
