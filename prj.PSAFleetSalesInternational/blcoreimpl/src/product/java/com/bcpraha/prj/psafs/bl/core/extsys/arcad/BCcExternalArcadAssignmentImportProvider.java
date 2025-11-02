package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.io.InputStream;
import java.util.Objects;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiCommonArcadAssigmentData;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCnExternalArcadAssignmentDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcAbstractExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.common.splitter.BCcExternalDataSplitter;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalArcadAssignmentImportProvider}
 * </p>
 * <p>
 * Description: External arcad assignment import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 13:53
 */
@Service
public class BCcExternalArcadAssignmentImportProvider extends BCcExternalArcadCommonImportProvider
		implements BCiExternalArcadAssignmentImportProvider {

	private static final Integer DELTA_BUFFER_THRESHOLD = 100;

	@Autowired
	private BCiExternalArcadZoneImportProvider actorZoneImportProvider;

	@Autowired
	private BCiExternalArcadRegionImportProvider arcadRegionImportProvider;

	@Autowired
	private BCiExternalArcadActorZoneImportProvider arcadActorZoneImportProvider;

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger log = LoggerFactory.getLogger(BCcExternalArcadAssignmentImportProvider.class);

	@Override
	public BCiExternalImportInitConfiguration<BCiExternalArcadAssignmentImportResult> resolveImportInitConfiguration() {
		BCcExternalImportInitConfiguration<BCiExternalArcadAssignmentImportResult> importInitConfiguration = new BCcExternalImportInitConfiguration<>(
				(aExternalSystemLogId, aMetadataResolver) -> new BCcExternalExternalArcadAssignmentImportResult(aExternalSystemLogId, log),
				(aInputStream, aProcessTask) -> null);

		return importInitConfiguration;
	}

	@Override
	public void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalArcadAssignmentImportResult> aExternalSystemLogCommand,
			BCiExternalArcadAssignmentImportResult aImportResult) throws Exception {

		BCcExternalDataSplitter<BCnExternalArcadAssignmentDataType> dataSplitter = new BCcExternalDataSplitter<>();

		dataSplitter.parse(
				BCnExternalArcadAssignmentDataType::findDataType,
				aInputStream,
				BCcExternalArcadConfiguration.getEncoding(),
				(aDataType, aIs) -> {
					if (!aDataType.isSupported()) {
						return;
					}

					BCiExternalArcadCommonAssignmentImportProvider<?> importProvider = resolveImportProvider(aDataType);
					if (importProvider == null) {
						aImportResult.appendWarning(null, "Unsupported data type [" + aDataType + "]!");
						return;
					}

					importSplitData(aIs, importProvider, aExternalSystemConfigurationResolver, aExternalSystemLogCommand, aImportResult);
				});

	}

	private <T extends BCiCommonArcadAssigmentData> void importSplitData(
			InputStream aInputStream,
			BCiExternalArcadCommonAssignmentImportProvider<T> aImportProvider,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCiExternalImportLogCommand<BCiExternalArcadAssignmentImportResult> aExternalSystemLogCommand,
			BCiExternalArcadAssignmentImportResult aImportResult) {

		BCiCsvParser<T, ?> parser = aImportProvider.createCsvParser();

		parser.parse(
				aInputStream,
				DELTA_BUFFER_THRESHOLD,
				null,
				aBuffer -> {
					getTransactionalConcurrencyMediator().execute(
							() -> {

								BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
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
	public void afterImport(BCiSessionUser aSessionUser, BCiExternalArcadAssignmentImportResult aImportResult) {
		BCcDataId externalSystemLogId = aImportResult.getExternalSystemLogId();

		executeMarketMandantDependentArcadOperation(externalSystemLogId, aImportResult, (aMarketMandantId) -> {
			updateRegions(aMarketMandantId, externalSystemLogId);
			updateSalesAreas(aMarketMandantId, externalSystemLogId);
			updateDealerSalesAreaAssignments(aSessionUser, aMarketMandantId, externalSystemLogId);
		});

	}

	private BCiExternalArcadCommonAssignmentImportProvider<? extends BCiCommonArcadAssigmentData> resolveImportProvider(
			BCnExternalArcadAssignmentDataType aDataType) {

		BCiExternalArcadCommonAssignmentImportProvider<?> importProvider = Stream.of(
						actorZoneImportProvider,
						arcadRegionImportProvider,
						arcadActorZoneImportProvider)
				.filter(e -> BCsObjectUtils.objectsEqual(e.getDataType(), aDataType))
				.findAny()
				.orElse(null);

		return importProvider;
	}

	private static final class BCcExternalExternalArcadAssignmentImportResult
			extends BCcAbstractExternalImportResult<BCiExternalArcadAssignmentImportResultContext>
			implements BCiExternalArcadAssignmentImportResult {

		private static final String DATA_CONTEXT_CODE = "ARCAD_ASSIGMENT";

		/**
		 * @param aExternalLogId external log id
		 * @param aLogger logger
		 */
		private BCcExternalExternalArcadAssignmentImportResult(BCcDataId aExternalLogId, Logger aLogger) {
			super(aExternalLogId, aLogger);
		}

		@Override
		public BCiExternalArcadAssignmentImportResultContext resolveResultContext(
				BCcDataId aMarketId,
				BCcDataId aMarketMandantId,
				String aDataContextCode) {

			if (aMarketId != null && aMarketMandantId == null) {
				throw new IllegalArgumentException("Invalid data context!");
			}

			BCnExternalArcadAssignmentDataType arcadAssignmentDataType;
			if (DATA_CONTEXT_CODE.equals(aDataContextCode)) {
				arcadAssignmentDataType = null;
			}
			else {
				arcadAssignmentDataType = BCnExternalArcadAssignmentDataType.valueOf(aDataContextCode);
			}

			return resolveResultContext(aMarketMandantId, arcadAssignmentDataType);
		}

		@Override
		public BCiExternalArcadAssignmentImportResultContext resolveResultContext(
				BCcDataId aMarketMandantId,
				BCnExternalArcadAssignmentDataType aDataType) {
			BCcExternalArcadAssignmentImportProvider.BCcExternalArcadAssignmentImportResultContext resultContext = new BCcExternalArcadAssignmentImportProvider.BCcExternalArcadAssignmentImportResultContext(
					aMarketMandantId,
					aDataType,
					aDataType != null ? aDataType.toString() : DATA_CONTEXT_CODE);
			return resultContext;
		}

		@Override
		protected BCiExternalArcadAssignmentImportResultContext createTotalContext() {
			return resolveResultContext(null, null);
		}
	}

	private static final class BCcExternalArcadAssignmentImportResultContext implements BCiExternalArcadAssignmentImportResultContext {

		private final BCnExternalArcadAssignmentDataType dataType;
		private final BCcDataId marketMandantId;
		private final String dataContextCode;

		private BCcExternalArcadAssignmentImportResultContext(
				BCcDataId aMarketMandantId,
				BCnExternalArcadAssignmentDataType aDataType,
				String aDataContextCode) {
			dataType = aDataType;
			marketMandantId = aMarketMandantId;
			dataContextCode = aDataContextCode;
		}

		@Override
		public BCnExternalArcadAssignmentDataType getDataType() {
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
			BCcExternalArcadAssignmentImportProvider.BCcExternalArcadAssignmentImportResultContext that = (BCcExternalArcadAssignmentImportProvider.BCcExternalArcadAssignmentImportResultContext) aOther;
			return dataType == that.dataType && Objects.equals(marketMandantId, that.marketMandantId)
					&& Objects.equals(dataContextCode, that.dataContextCode);
		}

		@Override
		public int hashCode() {
			return Objects.hash(dataType, marketMandantId, dataContextCode);
		}
	}

}
