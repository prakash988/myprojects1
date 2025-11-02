package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.car.BCcCarModelHelper;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiCommonGeosData;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCiExternalCarModelData;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalGeosCommonImportProvider}
 * </p>
 * <p>
 * Description: External Geos Common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 14:50
 */
public abstract class BCcExternalGeosCommonImportProvider<T extends BCiCommonGeosData, S extends BCiExternalCarModelData>
		extends BCcExternalCommonImportProvider
		implements BCiExternalGeosCommonImportProvider<T> {

	private static final Integer DATA_DURABILITY_IN_DAYS = 30;
	private static final Integer DATA_NOT_UPDATED_FOR_DAYS = 10;

	@Autowired
	private BCcCarModelHelper carModelHelper;

	@Override
	public BCiCsvParser<T, ?> createCsvParser() {

		BCiCsvParser<T, ?> parser = createDefaultCsvParser(
				new BCcCsvAnnotationTranslateMappingStrategy<>(getExportDataClass()),
				BCcExternalGeosConfiguration.getEncoding(),
				BCcCsvFixedLengthReader.class,
				BCsLocaleContextHolder.getLocale());

		parser.registerConverter(BCnExternalGeosDataType.class, (aValue, aMetadata) -> {
			BCnExternalGeosDataType dataType = BCnExternalGeosDataType.findDataType(aValue);
			if (dataType == null) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
						+ BCnExternalGeosDataType.class.getSimpleName() + "!", null);
			}
			return dataType;
		});
		parser.registerConverter(BCnCarModelAttributeState.class, (aValue, aMetadata) -> {
			BCnCarModelAttributeState attributeState = BCnCarModelAttributeState.findItem(aValue);
			if (attributeState == null) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
						+ BCnCarModelAttributeState.class.getSimpleName() + "!", null);
			}
			return attributeState;
		});

		parser.registerConverter(BCnCarModelOptionType.class, (aValue, aMetadata) -> {
			if (StringUtils.equalsIgnoreCase("G", aValue)) {
				return BCnCarModelOptionType.PACKAGE;
			}
			if (StringUtils.equalsIgnoreCase("P", aValue)) {
				return BCnCarModelOptionType.OPTION;
			}
			if (StringUtils.equalsIgnoreCase("B", aValue)) {
				return BCnCarModelOptionType.COLOR_AND_TRIM;
			}
			return null;

		});

		return parser;
	}

	@Override
	public void afterImport(Set<BCcDataId> aMarketMandantIdSet, Date aImportDate) {
		for (BCcDataId marketMandantId : aMarketMandantIdSet) {
			resolveOutdatedData(marketMandantId, aImportDate);
		}
	}

	@Override
	public abstract BCnExternalGeosDataType getDataType();

	@Override
	public void importData(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<T> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult) {

		List<T> dataList = preProcessImportData(aExternalSystemConfigurationResolver, aDataList);
		this.executeImport(aExternalSystemConfigurationResolver, dataList, aImportDate, aImportResult);
	}

	protected List<T> preProcessImportData(BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver, List<T> aDataList) {

		List<T> resultList = new ArrayList<>();
		for (T data : aDataList) {

			Set<String> mandantSubsidiaryCodeSet = aExternalSystemConfigurationResolver.resolveMandantSubsidiaryCodeSet(
					data.getMarketCode(),
					data.getMandantCode());

			if (mandantSubsidiaryCodeSet == null || mandantSubsidiaryCodeSet.isEmpty()) {
				resultList.add(data);
			}
			else {
				boolean duplicationSupported = isDuplicationSupported(data);
				if (duplicationSupported) {
					for (String mandantSubsidiaryCode : mandantSubsidiaryCodeSet) {
						try {
							T record = createRecord();
							BCsBeanUtils.copyObjectProperties(record, data);
							record.setDistributionBrandCode(mandantSubsidiaryCode);
							resultList.add(record);
						}
						catch (InvocationTargetException | IllegalAccessException | NoSuchMethodException | InstantiationException aE) {
							throw new IllegalStateException("Record duplication has failed!", aE);
						}
					}
				}
				else {
					resultList.add(data);
				}
			}

		}
		return resultList;
	}

	protected boolean isDuplicationSupported(T aData) {
		String distributionBrandCode = StringUtils.trim(aData.getDistributionBrandCode());
		if (StringUtils.equalsIgnoreCase("X", distributionBrandCode)) {
			return true;
		}

		return false;
	}

	protected abstract void executeImport(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<T> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult);

	private void resolveOutdatedData(BCcDataId aMarketMandantId, Date aImportDate) {

		boolean outdatedDataDeactivationSupported = isOutdatedDataDeactivationSupported();
		if (!outdatedDataDeactivationSupported) {
			return;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
		calendar.setTime(aImportDate);

		calendar.add(Calendar.DATE, -DATA_DURABILITY_IN_DAYS);
		Date minimalImportDate = calendar.getTime();

		getTransactionalConcurrencyMediator().execute(
				() -> processOutdatedData(aMarketMandantId, minimalImportDate, BCnCarModelAttributeState.CLOSED),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Processing outdated data - " + getDataType());
	}

	protected abstract boolean isOutdatedDataDeactivationSupported();

	protected abstract void processOutdatedData(
			BCcDataId aMarketMandantId,
			Date aMinimalImportDate,
			BCnCarModelAttributeState aOutdatedAttributeState);

	protected final boolean updateImportDate(Date aImportDate, S aExternalCarModelData, boolean aDataChanged) {

		if (aDataChanged || aExternalCarModelData.getImportDate() == null) {
			aExternalCarModelData.setImportDate(aImportDate);
			return true;
		}

		boolean outdatedDataDeactivationSupported = isOutdatedDataDeactivationSupported();
		if (aImportDate == null || !outdatedDataDeactivationSupported) {
			return true;
		}

		LocalDate importDate = BCsCommonUtils.resolveLocalDate(aImportDate);
		LocalDate lastImportDate = BCsCommonUtils.resolveLocalDate(aExternalCarModelData.getImportDate());

		long dayCount = Math.abs(ChronoUnit.DAYS.between(importDate, lastImportDate));

		if (dayCount >= (DATA_NOT_UPDATED_FOR_DAYS)) {
			aExternalCarModelData.setImportDate(aImportDate);
			return true;
		}
		return false;
	}

	protected boolean validateImportDate(
			Date aLastImportDate,
			Date aImportDate,
			final BCcDataIdentifier aDataIdentifier,
			BCiExternalGeosImportResult aImportResult) {

		if (aLastImportDate != null && aImportDate != null && aLastImportDate.after(aImportDate)) {
			String msg = "The imported data are older then the already existing data!\n" + "The last import date [ " + aLastImportDate
					+ "] is newer than [" + aImportDate + "]!";

			aImportResult.appendViolation(aDataIdentifier.getResultContext(), aDataIdentifier.toString(), msg);
			return false;
		}

		return true;
	}

	protected BCcDataIdentifier resolveDataIdentifier(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			T aCommonAOData,
			BCiExternalGeosImportResult aGeosImportResult) {

		String identifier = aCommonAOData.getIdentifier();

		if (StringUtils.isEmpty(identifier)) {
			aGeosImportResult.appendWarning(null, "[SKIPPED] The data identifier is missing!");
			return null;
		}

		BCiExternalSystemConfiguration externalSystemConfiguration = aExternalSystemConfigurationResolver.resolveExternalSystemConfiguration(
				aCommonAOData.getMarketCode(),
				aCommonAOData.getMandantCode(),
				aCommonAOData.getDistributionBrandCode());

		if (!externalSystemConfiguration.isValidConfiguration()) {
			aGeosImportResult.appendViolation(null, identifier, "[SKIPPED] Invalid configurationg!");
			aGeosImportResult.incrementFailedRecordCount(null);
			return null;
		}

		if (!externalSystemConfiguration.isImportSupported()) {
			return null;
		}

		BCcDataId marketMandantId = externalSystemConfiguration.getMarketMandantId();
		List<String> dataIdent = Stream.of(marketMandantId.toString(), identifier).collect(Collectors.toList());

		if (!externalSystemConfiguration.isImportSupported()) {
			aGeosImportResult.appendViolation(null, dataIdent.toString(), "[SKIPPED] Import is not supported!");
			return null;
		}

		BCiExternalGeosImportResultContext importResultContext = aGeosImportResult.resolveResultContext(
				marketMandantId,
				getDataType());
		return new BCcDataIdentifier(marketMandantId, dataIdent, importResultContext);

	}

	protected abstract Class<? extends T> getExportDataClass();

	protected T createRecord() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
		Class<? extends T> exportDataClass = getExportDataClass();
		Constructor<? extends T> constructor = exportDataClass.getConstructor();
		T instance = constructor.newInstance();
		return instance;
	}

	protected BCcExternalCarModelVersionEO resolveExternalCarModelVersion(
			BCcDataId aMarketMandantId,
			String aLcdvCode,
			BCiExternalGeosImportResult aImportResult,
			Date aImportDate,
			BCcGeosDataCache<BCcExternalCarModelVersionEO> aCarModelVersionCache) {

		if (aLcdvCode == null) {
			return null;
		}

		BCcExternalCarModelVersionEO externalCarModelVersionEO = aCarModelVersionCache.computeIfAbsent(aMarketMandantId, aLcdvCode, () -> {
					BCiDaoManager daoManager = getDaoManager();
					BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
					BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
					BCiSystemDAO systemDAO = daoManager.getSystemDAO();

					BCcExternalCarModelVersionEO locExternalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(aMarketMandantId, aLcdvCode);

					if (locExternalCarModelVersionEO == null) {
						Map<BCnCarModelAttributeType, String> carModelAttributeTypeStringMap = carModelHelper.parseCarModelAttributesFromLcdvCode(
								aMarketMandantId,
								aLcdvCode);

						BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
						BCcExternalSystemLogEO externalSystemLogEO = externalSystemDAO.getExternalSystemLog(
								aImportResult.getExternalSystemLogId(),
								LockMode.NONE);

						BCnCarModelDefinitionType carModelDefinitionType = BCnCarModelDefinitionType.resolveCarModelDefinitionType(marketMandantEO.getMandant().getMandant());
						String carModelYear = resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.MODEL_YEAR);
						String carModelYearCode = StringUtils.substring(carModelYear, 0, 1);
						String carModelYearVersionCode = StringUtils.substring(carModelYear, 1, 2);

						locExternalCarModelVersionEO = new BCcExternalCarModelVersionEO();
						locExternalCarModelVersionEO.setIncomplete(true);
						locExternalCarModelVersionEO.setMarketMandant(marketMandantEO);
						locExternalCarModelVersionEO.setCarModelDefinitionType(carModelDefinitionType);
						locExternalCarModelVersionEO.setCarModelVersionCode(aLcdvCode);
						locExternalCarModelVersionEO.setCarLineCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.CAR_LINE));
						locExternalCarModelVersionEO.setCarBodyCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.BODY));
						locExternalCarModelVersionEO.setCarDesignCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.DESIGN));
						locExternalCarModelVersionEO.setCarEngineCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.ENGINE));
						locExternalCarModelVersionEO.setCarGearBoxCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.GEAR_BOX));
						locExternalCarModelVersionEO.setCarCountryCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.COUNTRY));
						locExternalCarModelVersionEO.setCarCustomerSegmentCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.CUSTOMER_SEGMENT));
						locExternalCarModelVersionEO.setCarModelYearCode(StringUtils.isEmpty(carModelYearCode) ? "?" : carModelYearCode);
						locExternalCarModelVersionEO.setCarModelYearVersionCode(StringUtils.isEmpty(carModelYearVersionCode)
								? "?"
								: carModelYearVersionCode);
						locExternalCarModelVersionEO.setCarModelYearName("temp");
						locExternalCarModelVersionEO.setCarUtilizationCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.UTILIZATION));
						locExternalCarModelVersionEO.setCarFuelCode(resolveCarModelAttributeCode(
								carModelAttributeTypeStringMap,
								BCnCarModelAttributeType.FUEL));
						locExternalCarModelVersionEO.setCarModelVersionName(aLcdvCode);
						locExternalCarModelVersionEO.setCarTaxCode(null);
						locExternalCarModelVersionEO.setState(BCnCarModelAttributeState.NEVER_OPENED);
						locExternalCarModelVersionEO.setSignificant(false);
						locExternalCarModelVersionEO.setSortOrder(-1);
						locExternalCarModelVersionEO.setImportDate(aImportDate);
						locExternalCarModelVersionEO.setExternalCapReference(null);
						locExternalCarModelVersionEO.setExternalCapReferenceEffectiveDate(null);
						locExternalCarModelVersionEO.setLastExternalSystemLog(externalSystemLogEO);

						boolean isValid = validateInsert(locExternalCarModelVersionEO, List.of(aLcdvCode), aImportResult.getViolationCollector());
						if (!isValid) {
							return null;
						}
						carModelDAO.insertExternalCarModelVersion(locExternalCarModelVersionEO);
						return locExternalCarModelVersionEO;
					}

					return locExternalCarModelVersionEO;
				}
		);

		return externalCarModelVersionEO;
	}

	private String resolveCarModelAttributeCode(
			Map<BCnCarModelAttributeType, String> aCarModelAttributeTypeStringMap,
			BCnCarModelAttributeType aCarModelAttributeType) {
		return aCarModelAttributeTypeStringMap.getOrDefault(aCarModelAttributeType, "?");
	}

	protected BCcExternalCarModelOptionEO resolveExternalCarModelOption(
			BCcDataId aMarketMandantId,
			String aCarModelOptionCode,
			Date aImportDate,
			BCcGeosDataCache<BCcExternalCarModelOptionEO> aCarModelOptionCache) {

		if (aCarModelOptionCode == null) {
			return null;
		}

		BCcExternalCarModelOptionEO externalCarModelOptionEO = aCarModelOptionCache.computeIfAbsent(
				aMarketMandantId,
				aCarModelOptionCode,
				() -> {
					BCiDaoManager daoManager = getDaoManager();
					BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

					BCcExternalCarModelOptionEO locExternalCarModelOptionEO = carModelDAO.findExternalCarModelOption(
							aMarketMandantId,
							aCarModelOptionCode);

					if (locExternalCarModelOptionEO == null) {
						BCiSystemDAO systemDAO = daoManager.getSystemDAO();
						BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

						locExternalCarModelOptionEO = new BCcExternalCarModelOptionEO();
						locExternalCarModelOptionEO.setIncomplete(true);
						locExternalCarModelOptionEO.setMarketMandant(marketMandantEO);
						locExternalCarModelOptionEO.setImportedManually(false);
						locExternalCarModelOptionEO.setCarModelOptionType(resolveCarModelOptionType(BCnCarModelOptionType.OPTION, aCarModelOptionCode));
						locExternalCarModelOptionEO.setExternalCarModelOptionCategory(null);
						locExternalCarModelOptionEO.setCarModelOptionCode(aCarModelOptionCode);
						locExternalCarModelOptionEO.setCarModelOptionName(aCarModelOptionCode);
						locExternalCarModelOptionEO.setSortOrder(-1);
						locExternalCarModelOptionEO.setImportDate(aImportDate);

						carModelDAO.insertExternalCarModelOption(locExternalCarModelOptionEO);
					}

					return locExternalCarModelOptionEO;
				}
		);

		return externalCarModelOptionEO;
	}

	protected BCnCarModelOptionType resolveCarModelOptionType(BCnCarModelOptionType aCarModelOptionType, String aCarModelOptionCode) {
		if (!BCnCarModelOptionType.COLOR_AND_TRIM.equals(aCarModelOptionType)) {
			return aCarModelOptionType;
		}
		if (BCsCommonDaoConsts.METALLIC_COLOR_OPTION_CODE.equals(aCarModelOptionCode)) {
			return BCnCarModelOptionType.METALLIC_PAINT;
		}
		return BCnCarModelOptionType.COLOR_AND_TRIM;
	}

	protected static final class BCcDataIdentifier {

		private final BCcDataId marketMandantId;
		private final List<String> identifierCode;
		private final BCiExternalGeosImportResultContext resultContext;

		private BCcDataIdentifier(
				BCcDataId aMarketMandantId,
				List<String> aIdentifierCode,
				BCiExternalGeosImportResultContext aResultContext) {

			marketMandantId = aMarketMandantId;
			identifierCode = aIdentifierCode;
			resultContext = aResultContext;
		}

		/**
		 * @return the marketId
		 */
		public BCcDataId getMarketMandantId() {
			return marketMandantId;
		}

		/**
		 * @return the identifierCode
		 */
		public List<String> getIdentifierCode() {
			return identifierCode;
		}

		/**
		 * @return the resultContext
		 */
		public BCiExternalGeosImportResultContext getResultContext() {
			return resultContext;
		}

		public void appendIdentifierCode(String aIdentifierCode) {
			identifierCode.add(aIdentifierCode);
		}
	}

	protected static class BCcSortOrderResolver {

		private final Map<BCcDataId, AtomicInteger> sortOrderMap = new HashMap<>();
		private final Function<BCcDataId, Integer> masSortOrderResolver;

		public BCcSortOrderResolver(Function<BCcDataId, Integer> aMasSortOrderResolver) {
			masSortOrderResolver = aMasSortOrderResolver;
		}

		public Integer getNextSortOrder(BCcDataId aMarketMandantId) {
			AtomicInteger counter = sortOrderMap.computeIfAbsent(aMarketMandantId, (id) -> {
				Integer maxSortOder = BCsCommonUtils.coalesce(masSortOrderResolver.apply(id), 0);
				return new AtomicInteger(maxSortOder);
			});

			return counter.incrementAndGet();
		}
	}

	protected static final class BCcGeosDataCache<T extends BCcCommonPersistentEO> {

		private final Map<BCcDataId, Map<String, T>> dataMap = new HashMap<>();

//		public T get(BCcDataId aMarketMandantId, String aCode) {
//			Map<String, T> innerMap = dataMap.get(aMarketMandantId);
//			if (innerMap == null) {
//				return null;
//			}
//			return innerMap.get(aCode);
//		}
//
//		public T put(BCcDataId aMarketMandantId, String aCode, T aData) {
//
//			Map<String, T> innerMap = dataMap.computeIfAbsent(aMarketMandantId, aDataId -> new HashMap<>());
//			innerMap.put(aCode, aData);
//			return aData;
//		}

		/**
		 * @param aMarketMandantId market mandant id
		 * @param aCode code
		 * @param aDataResolver data resolver
		 * @return data
		 */
		public T computeIfAbsent(BCcDataId aMarketMandantId, String aCode, Supplier<T> aDataResolver) {
			Map<String, T> innerMap = dataMap.computeIfAbsent(aMarketMandantId, aDataId -> new HashMap<>());
			return innerMap.computeIfAbsent(aCode, e -> aDataResolver.get());

		}

	}
}
