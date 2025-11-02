package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.common.BCiParallelStreamProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcAbstractExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonCarImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultItem;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.common.splitter.BCcExternalDataSplitter;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcImportProvider}
 * </p>
 * <p>
 * Description: FPC import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 14:03
 */
@Service
public class BCcExternalFpcImportProvider extends BCcExternalCommonCarImportProvider implements BCiExternalFpcImportProvider {

	private static final Integer DELTA_BUFFER_THRESHOLD = 1000;

	@Autowired
	private List<BCiExternalFpcCommonImportProvider<?>> importProviderList;

	@Autowired
	private BCcExternalFpcCarModelVersionImportProvider carModelVersionImportProvider;

	@Autowired
	private BCcExternalFpcCarModelAttributeImportProvider carModelAttributeImportProvider;

	@Autowired
	private BCcExternalFpcCarLineImportProvider carLineImportProvider;

	@Autowired
	private BCcExternalFpcVehicleTypeImportProvider vehicleTypeImportProvider;

	@Autowired
	private BCcExternalFpcCommercialModelImportProvider commercialModelImportProvider;

	@Autowired
	private BCcExternalFpcCommercialVersionImportProvider commercialVersionImportProvider;

	@Autowired
	private BCcExternalFpcLogisticCarModelVersionImportProvider logisticCarModelVersionImportProvider;

	@Autowired
	private BCcExternalFpcCarModelSerieImportProvider carModelSerieImportProvider;

	@Autowired
	private BCcExternalFpcCarModelSpecialSerieImportProvider carModelSpecialSerieImportProvider;

	@Autowired
	private BCcExternalFpcOptionalCategoryDataImportProvider optionalCategoryDataImportProvider;

	@Autowired
	private BCcExternalFpcCarModelOptionImportProvider carModelOptionImportProvider;

	@Autowired
	private BCcExternalFpcCarModelVersionOptionImportProvider carModelVersionOptionImportProvider;

	@Autowired
	private BCiParallelStreamProvider parallelStreamProvider;

	@Override
	public BCiExternalImportInitConfiguration<BCiExternalFpcImportResult> resolveImportInitConfiguration() {
		BCcExternalImportInitConfiguration<BCiExternalFpcImportResult> importInitConfiguration = new BCcExternalImportInitConfiguration<>(
				(aExternalSystemLogId, aMetadataResolver) -> new BCcExternalExternalFpcImportResult(aExternalSystemLogId, getLogger()),
				(aInputStream, aProcessTask) -> null);

		return importInitConfiguration;
	}

	@Override
	public void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalFpcImportResult> aExternalSystemLogCommand,
			BCiExternalFpcImportResult aImportResult) throws Exception {

		BCcExternalDataSplitter<BCnExternalFpcDataType> dataSplitter = new BCcExternalDataSplitter<>();
		dataSplitter.setBufferSize(DELTA_BUFFER_THRESHOLD);
		dataSplitter.parse(
				BCnExternalFpcDataType::findDataType,
				aInputStream,
				BCcExternalFpcConfiguration.getEncoding(),
				(aDataType, aIs) -> {
					if (!aDataType.isSupported()) {
						return;
					}

					BCiExternalFpcCommonImportProvider<?> importProvider = resolveImportProvider(aDataType);
					if (importProvider == null) {
						aImportResult.appendWarning(null, "Unsupported data type [" + aDataType + "]!");
						return;
					}
					importSplitData(
							aIs,
							importProvider,
							aExternalSystemConfigurationResolver,
							aExternalSystemLogCommand,
							aImportResult);
				});

	}

	private <T> void importSplitData(
			InputStream aInputStream,
			BCiExternalFpcCommonImportProvider<T> aImportProvider,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCiExternalImportLogCommand<BCiExternalFpcImportResult> aExternalSystemLogCommand,
			BCiExternalFpcImportResult aImportResult) {

		BCiCsvParser<T, ?> parser = aImportProvider.createCsvParser();
		Predicate<T> importFilter = aImportProvider.createImportFilter();

		parser.parse(
				aInputStream,
				DELTA_BUFFER_THRESHOLD,
				importFilter,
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

	private BCiExternalFpcCommonImportProvider<?> resolveImportProvider(BCnExternalFpcDataType aExternalFpcDataType) {

		BCiExternalFpcCommonImportProvider<?> importProvider = importProviderList.stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getDataType(), aExternalFpcDataType))
				.findAny()
				.orElse(null);

		return importProvider;
	}

	@Override
	public void afterImport(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId,
			Collection<BCiExternalFpcImportResult> aFpcImportResultCollection,
			Supplier<BCcDataId> aExternalSystemLogProvider) {

		Set<BCcDataId> externalSystemLogIdSet = aFpcImportResultCollection.stream()
				.map(BCiExternalImportResult::getExternalSystemLogId).collect(Collectors.toSet());

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();

		Set<BCcDataId> marketMandantIdSet = getTransactionalConcurrencyMediator().execute(
				() -> aFpcImportResultCollection.stream().flatMap(e -> e.getResultList(false).stream())
						.map(BCiExternalImportResultItem::getResultContext).flatMap(e -> {

							if (e.getMarketMandantId() != null) {
								return Stream.of(e.getMarketMandantId());
							}
							if (e.getMarketId() != null) {
								List<BCcExternalSystemConfigurationEO> externalSystemConfigurationList = externalSystemDAO.getExternalSystemConfigurationList(
										aExternalSystemId,
										e.getMarketId(),
										null, null,
										true);
								return externalSystemConfigurationList.stream().map(BCiMarketMandantDependentEO::getMarketMandantId);
							}

							return null;
						}).filter(Objects::nonNull).collect(Collectors.toSet()),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"FPC after import scope resolving");

		List<BCiExternalFpcAfterImportConfiguration> importConfigurationList = getTransactionalConcurrencyMediator().execute(
				() -> resolveAfterImportConfigurations(aExternalSystemId, marketMandantIdSet),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"FPC after import scope resolving");

		parallelStreamProvider.executeParallelOperations(importConfigurationList, aConfiguration -> {

			BCcDataId externalSystemLogId = aExternalSystemLogProvider.get();

			processImportedData(aConfiguration, externalSystemLogId, externalSystemLogIdSet);
			processOutdatedData(aConfiguration, externalSystemLogId);

			updateCarModelSets(aSessionUser, aConfiguration.getMarketMandantId());
			updateCarModels(aConfiguration.getMarketMandantId(), Set.of(externalSystemLogId));

		}, aMarketMandantId -> "FPC after import - " + aMarketMandantId);

	}

	private List<BCiExternalFpcAfterImportConfiguration> resolveAfterImportConfigurations(
			BCcDataId aExternalSystemId,
			Set<BCcDataId> aMarketMandantIdSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		List<BCiExternalFpcAfterImportConfiguration> configurationList = new ArrayList<>();
		Set<BCcDataId> fiatProMarkets = new HashSet<>();
		for (BCcDataId marketMandantId : aMarketMandantIdSet) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(marketMandantId);

			BCnMandant mandant = marketMandantEO.getMandant().getMandant();
			BCcExternalFpcAfterImportConfiguration configuration;
			if (BCnMandant.FIAT_PRO.equals(mandant)) {
				fiatProMarkets.add(marketMandantEO.getMarketId());
				continue;
			}
			else if (BCnMandant.FIAT.equals(mandant)) {
				fiatProMarkets.add(marketMandantEO.getMarketId());

				configuration = new BCcExternalFpcAfterImportConfiguration(
						marketMandantId,
						marketMandantId,
						BCnCarUtilizationType.PASSENGER_CAR);
			}
			else {
				configuration = new BCcExternalFpcAfterImportConfiguration(
						marketMandantId,
						marketMandantId,
						null);
			}

			configurationList.add(configuration);
		}

		BCcMandantEO fiatProMandantEO = systemDAO.getMandant(BCnMandant.FIAT_PRO);
		for (BCcDataId marketId : fiatProMarkets) {
			List<BCcExternalSystemConfigurationEO> externalSystemConfigurationList = externalSystemDAO.getExternalSystemConfigurationList(
					aExternalSystemId,
					marketId,
					fiatProMandantEO.getMandantId(),
					null,
					true);

			for (BCcExternalSystemConfigurationEO externalSystemConfigurationEO : externalSystemConfigurationList) {
				BCcMarketMandantEO marketMandantEO = systemDAO.findMarketMandant(marketId, BCnMandant.FIAT);

				BCcExternalFpcAfterImportConfiguration configuration = new BCcExternalFpcAfterImportConfiguration(
						externalSystemConfigurationEO.getMarketMandantId(),
						marketMandantEO.getMarketMandantId(),
						BCnCarUtilizationType.COMMERCIAL_CAR);

				configurationList.add(configuration);
			}
		}

		return configurationList;
	}

	private void processImportedData(
			BCiExternalFpcAfterImportConfiguration aConfiguration,
			BCcDataId aExternalSystemLogId,
			Set<BCcDataId> aExternalSystemLogIdSet) {
		StringBuilder sb = new StringBuilder();
		try {
			Stream.of(
							carModelVersionImportProvider,
							carLineImportProvider,
							vehicleTypeImportProvider,
							carModelAttributeImportProvider,
							commercialModelImportProvider,
							commercialVersionImportProvider,
							logisticCarModelVersionImportProvider,
							carModelSerieImportProvider,
							carModelSpecialSerieImportProvider,
							optionalCategoryDataImportProvider,
							carModelOptionImportProvider,
							carModelVersionOptionImportProvider)
					.forEach(e -> e.processImportedData(aConfiguration, aExternalSystemLogId, aExternalSystemLogIdSet, sb));
		}
		catch (Throwable aException) {
			getLogger().error("FPC after import failed! [" + aConfiguration.getMarketMandantId() + "]!", aException);
			sb.append(ExceptionUtils.getStackTrace(aException));
		}

		updateExternalSystemAfterImportLog(aExternalSystemLogId, aConfiguration.getMarketMandantId(), sb);
	}

	private void updateExternalSystemAfterImportLog(
			BCcDataId aExternalSystemLogId,
			BCcDataId aMarketMandantId,
			StringBuilder aViolationCollector) {

		getTransactionalConcurrencyMediator().execute(
				() -> {

					BCiDaoManager daoManager = getDaoManager();

					BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
					BCiSystemDAO systemDAO = daoManager.getSystemDAO();

					BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
							aExternalSystemLogId,
							LockMode.PESSIMISTIC_WRITE);

					BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

					BCcExternalSystemLogItemEO externalSystemLogItemEO = new BCcExternalSystemLogItemEO();
					externalSystemLogItemEO.setExternalSystemLog(externalSystemLogEO);
					externalSystemLogItemEO.setMarket(marketMandantEO.getMarket());
					externalSystemLogItemEO.setMarketMandant(marketMandantEO);
					externalSystemLogItemEO.setDataContextCode("FPC_AFTER_PROCESS");

					externalSystemLogItemEO.setProcessedRecordCount(0);
					externalSystemLogItemEO.setInsertedRecordCount(0);
					externalSystemLogItemEO.setUpdatedRecordCount(0);
					externalSystemLogItemEO.setFailedRecordCount(0);
					externalSystemLogItemEO.setDeletedRecordCount(0);

					externalSystemLogItemEO.setOperationResult(aViolationCollector.toString());
					externalSystemLogEO.setOperationState(BCnExternalSystemOperationState.AFTER_PROCESS_FINISHED);

					externalSystemDAO.insertExternalSystemLogItem(externalSystemLogItemEO);

				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"External provider - log external operation");
	}

	private void processOutdatedData(BCiExternalFpcAfterImportConfiguration aConfiguration, BCcDataId aExternalSystemLogId) {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		updateCarModelVersionStates(aConfiguration, aExternalSystemLogId, currentDate, BCnCarModelAttributeState.NEVER_OPENED);
		updateCarModelVersionStates(aConfiguration, aExternalSystemLogId, currentDate, BCnCarModelAttributeState.OPEN);
		updateCarModelVersionStates(aConfiguration, aExternalSystemLogId, currentDate, BCnCarModelAttributeState.DEPRECATED);
		updateCarModelVersionStates(aConfiguration, aExternalSystemLogId, currentDate, BCnCarModelAttributeState.CLOSED);
	}

	private void updateCarModelVersionStates(
			BCiExternalFpcAfterImportConfiguration aConfiguration,
			BCcDataId aExternalSystemLogId,
			Date aCurrentDate,
			BCnCarModelAttributeState aCarModelAttributeState) {

		BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcDateRange fpcStartDateOrder;
		Boolean fpcStartDateOrderNullable;
		BCcDateRange fpcEndDateOrder;
		Boolean fpcEndDateOrderNullable;
		BCcDateRange fpcStartDateSales;
		Boolean fpcStartDateSalesNullable;
		BCcDateRange fpcEndDateSales;
		Boolean fpcEndDateSalesNullable;

		Set<BCnCarModelAttributeState> otherAttributeStates = Stream.of(BCnCarModelAttributeState.values())
				.filter(e -> !BCsObjectUtils.objectsEqual(e, aCarModelAttributeState))
				.collect(Collectors.toSet());

		if (BCnCarModelAttributeState.NEVER_OPENED.equals(aCarModelAttributeState)) {
			fpcStartDateOrder = BCcDateRange.of(aCurrentDate, null);
			fpcEndDateOrder = null;
			fpcStartDateSales = BCcDateRange.of(aCurrentDate, null);
			fpcEndDateSales = null;

			fpcStartDateOrderNullable = true;
			fpcEndDateOrderNullable = null;
			fpcStartDateSalesNullable = true;
			fpcEndDateSalesNullable = null;

		}
		else if (BCnCarModelAttributeState.OPEN.equals(aCarModelAttributeState)) {
			fpcStartDateOrder = BCcDateRange.of(null, aCurrentDate);
			fpcEndDateOrder = BCcDateRange.of(aCurrentDate, null);
			fpcStartDateSales = BCcDateRange.of(null, aCurrentDate);
			fpcEndDateSales = BCcDateRange.of(aCurrentDate, null);

			fpcStartDateOrderNullable = false;
			fpcEndDateOrderNullable = true;
			fpcStartDateSalesNullable = false;
			fpcEndDateSalesNullable = true;
		}
		else if (BCnCarModelAttributeState.DEPRECATED.equals(aCarModelAttributeState)) {
			fpcStartDateOrder = null;
			fpcEndDateOrder = BCcDateRange.of(null, aCurrentDate);
			fpcStartDateSales = BCcDateRange.of(null, aCurrentDate);
			fpcEndDateSales = BCcDateRange.of(aCurrentDate, null);

			fpcStartDateOrderNullable = null;
			fpcEndDateOrderNullable = false;
			fpcStartDateSalesNullable = false;
			fpcEndDateSalesNullable = true;

		}
		else if (BCnCarModelAttributeState.CLOSED.equals(aCarModelAttributeState)) {
			fpcStartDateOrder = null;
			fpcEndDateOrder = null;
			fpcStartDateSales = null;
			fpcEndDateSales = BCcDateRange.of(null, aCurrentDate);

			fpcStartDateOrderNullable = null;
			fpcEndDateOrderNullable = null;
			fpcStartDateSalesNullable = null;
			fpcEndDateSalesNullable = false;

		}
		else {
			throw new IllegalArgumentException("Unsupported attribute state!");
		}

		executeBatchImport((externalSystemLogIdCollection, lastCronosCf1xId, recordCount, violationCollector) -> {

			List<BCcExternalCarModelVersionEO> externalCarModelVersionList = carModelDAO.getExternalCarModelVersionList(
					aConfiguration.getMarketMandantId(),
					aConfiguration.getFpcMarketMandantId(),
					BCnCarModelDefinitionType.FCA,
					fpcStartDateOrder,
					fpcStartDateOrderNullable,
					fpcEndDateOrder,
					fpcEndDateOrderNullable,
					fpcStartDateSales,
					fpcStartDateSalesNullable,
					fpcEndDateSales,
					fpcEndDateSalesNullable,
					otherAttributeStates,
					lastCronosCf1xId, recordCount);
			BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(aExternalSystemLogId, LockMode.NONE);

			BCcDataId lastExternalCarModelVersionId = null;
			for (BCcExternalCarModelVersionEO externalCarModelVersionEO : externalCarModelVersionList) {
				externalCarModelVersionEO.setState(aCarModelAttributeState);
				externalCarModelVersionEO.setLastExternalSystemLog(externalSystemLogEO);

				lastExternalCarModelVersionId = externalCarModelVersionEO.getExternalCarModelVersionId();
			}
			if (recordCount == null || recordCount == 0 || externalCarModelVersionList.size() < recordCount) {
				lastExternalCarModelVersionId = null;
			}

			return lastExternalCarModelVersionId;
		}, aExternalSystemLogId, DELTA_BUFFER_THRESHOLD);
	}

	private static final class BCcExternalExternalFpcImportResult extends BCcAbstractExternalImportResult<BCiExternalFpcImportResultContext>
			implements BCiExternalFpcImportResult {

		/**
		 * @param aExternalLogId external log id
		 * @param aLogger logger
		 */
		private BCcExternalExternalFpcImportResult(BCcDataId aExternalLogId, Logger aLogger) {
			super(aExternalLogId, aLogger);
		}

		@Override
		public BCiExternalFpcImportResultContext resolveResultContext(
				BCcDataId aMarketId,
				BCcDataId aMarketMandantId,
				String aDataContextCode) {

			BCnExternalFpcDataType fpcDataType;
			if (aDataContextCode == null) {
				fpcDataType = null;
			}
			else {
				fpcDataType = BCnExternalFpcDataType.valueOf(aDataContextCode);
			}

			if (aMarketMandantId != null) {
				return resolveResultContextForMarketMandant(aMarketMandantId, fpcDataType);
			}
			return resolveResultContextForMarket(aMarketId, fpcDataType);
		}

		@Override
		public BCiExternalFpcImportResultContext resolveResultContextForMarketMandant(
				BCcDataId aMarketMandantId,
				BCnExternalFpcDataType aDataType) {
			BCcExternalFpcImportProvider.BCcExternalFpcImportResultContext resultContext = new BCcExternalFpcImportProvider.BCcExternalFpcImportResultContext(
					null,
					aMarketMandantId,
					aDataType,
					aDataType != null ? aDataType.toString() : null);
			return resultContext;
		}

		@Override
		public BCiExternalFpcImportResultContext resolveResultContextForMarket(
				BCcDataId aMarketId, BCnExternalFpcDataType aDataType) {
			BCcExternalFpcImportProvider.BCcExternalFpcImportResultContext resultContext = new BCcExternalFpcImportProvider.BCcExternalFpcImportResultContext(
					aMarketId, null,
					aDataType,
					aDataType != null ? aDataType.toString() : null);
			return resultContext;
		}

		@Override
		protected BCiExternalFpcImportResultContext createTotalContext() {
			BCcExternalFpcImportProvider.BCcExternalFpcImportResultContext resultContext = new BCcExternalFpcImportProvider.BCcExternalFpcImportResultContext(
					null,
					null,
					null,
					null);
			return resultContext;
		}

	}

	private static final class BCcExternalFpcImportResultContext implements BCiExternalFpcImportResultContext {

		private final BCnExternalFpcDataType dataType;
		private final BCcDataId marketId;
		private final BCcDataId marketMandantId;
		private final String dataContextCode;

		private BCcExternalFpcImportResultContext(
				BCcDataId aMarketId,
				BCcDataId aMarketMandantId,
				BCnExternalFpcDataType aDataType,
				String aDataContextCode) {
			dataType = aDataType;
			marketMandantId = aMarketMandantId;
			marketId = aMarketId;
			dataContextCode = aDataContextCode;
		}

		@Override
		public BCnExternalFpcDataType getDataType() {
			return dataType;
		}

		@Override
		public BCcDataId getMarketId() {
			return marketId;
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
			BCcExternalFpcImportProvider.BCcExternalFpcImportResultContext that = (BCcExternalFpcImportProvider.BCcExternalFpcImportResultContext) aOther;
			return dataType == that.dataType
					&& Objects.equals(marketMandantId, that.marketMandantId)
					&& Objects.equals(dataContextCode, that.dataContextCode);
		}

		@Override
		public int hashCode() {
			return Objects.hash(dataType, marketMandantId, dataContextCode);
		}
	}

	private static final class BCcExternalFpcAfterImportConfiguration implements BCiExternalFpcAfterImportConfiguration {

		private final BCcDataId marketMandantId;
		private final BCcDataId fpcMarketMandantId;
		private final BCnCarUtilizationType carUtilizationType;

		private BCcExternalFpcAfterImportConfiguration(
				BCcDataId aMarketMandantId,
				BCcDataId aFpcMarketMandantId,
				BCnCarUtilizationType aCarUtilizationType) {
			marketMandantId = aMarketMandantId;
			fpcMarketMandantId = aFpcMarketMandantId;
			carUtilizationType = aCarUtilizationType;
		}

		@Override
		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		@Override
		public BCcDataId getFpcMarketMandantId() {
			return fpcMarketMandantId;
		}

		@Override
		public BCnCarUtilizationType getCarUtilizationType() {
			return carUtilizationType;
		}
	}
}
