package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcCsvSimpleReader;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.data.BCiCommonFpcData;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcCommonImportProvider}
 * </p>
 * <p>
 * Description: External FPC common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 14:47
 */
public abstract class BCcExternalFpcCommonImportProvider<T extends BCiCommonFpcData, S extends BCcCommonPersistentEO>
		extends BCcExternalCommonImportProvider
		implements BCiExternalFpcCommonImportProvider<T> {

	@Override
	public void importData(
			T aImportData,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalFpcImportResult aImportResult) {

		Set<BCcDataId> marketIdSet = aExternalSystemConfigurationResolver.resolveMarketIdSet(aImportData.getMarketCode());

		List<String> dataIdent = resolveDataIdent(aImportData);

		BCcDataId marketId = marketIdSet.stream().findFirst().orElse(null);
		if (marketId == null) {
			aImportResult.incrementFailedRecordCount(null);
			aImportResult.appendViolation(null, dataIdent.toString(), "Invalid system configuration!");
		}
		if (marketIdSet.size() > 1) {
			aImportResult.incrementFailedRecordCount(null);
			aImportResult.appendViolation(null, dataIdent.toString(), "Umbigius market code!");
		}

		if (aImportData instanceof BCiExternalLanguageDependantData) {
			String languageCode = ((BCiExternalLanguageDependantData) aImportData).getLanguageCode();
			if (languageCode == null) {
				return;
			}

			Set<String> languageCodeSet = aExternalSystemConfigurationResolver.resolveLanguageCodeSet(aImportData.getMarketCode());
			if (!languageCodeSet.contains(languageCode)) {
				return;
			}
		}

		BCiExternalFpcImportResultContext resultContext = aImportResult.resolveResultContext(
				marketId,
				null,
				resolveDataContextCode());

		List<String> msgList = validateData(aImportData);

		if (!msgList.isEmpty()) {
			aImportResult.incrementFailedRecordCount(resultContext);
			aImportResult.appendViolation(
					resultContext,
					dataIdent.toString(),
					"Invalid data - missing mandatory fields! [" + String.join(",", msgList) + "]");
			return;
		}

		S externalRecordEO = findExternalRecord(marketId, aImportData);
		if (externalRecordEO == null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcMarketEO marketEO = systemDAO.getMarket(marketId);

			externalRecordEO = createNewExternalRecord(aImportData, marketEO);

			fillExternalRecord(aImportData, externalRecordEO, aExternalSystemLogEO);

			validateAndInsert(externalRecordEO, dataIdent, this::insertExternalRecord, resultContext, aImportResult);
		}
		else {
			boolean isChanged = fillExternalRecord(aImportData, externalRecordEO, aExternalSystemLogEO);
			if (isChanged) {
				validateUpdate(externalRecordEO, dataIdent, resultContext, aImportResult);
			}
		}

	}

	protected abstract S findExternalRecord(BCcDataId aMarketId, T aImportData);

	protected abstract S createNewExternalRecord(T aImportData, BCcMarketEO aMarketEO);

	protected abstract boolean fillExternalRecord(T aSource, S aExternalRecord, BCcExternalSystemLogEO aExternalSystemLogEO);

	protected abstract void insertExternalRecord(S aExternalRecord);

	@Override
	public BCiCsvParser<T, ?> createCsvParser() {

		BCiCsvParser<T, ?> parser = createDefaultCsvParser(
				new BCcCsvAnnotationTranslateMappingStrategy<>(getExportDataClass()),
				BCcExternalFpcConfiguration.getEncoding(),
				BCcCsvSimpleReader.class,
				BCsLocaleContextHolder.getLocale());

		BCsExternalFpcImportUtils.configureCsvParser(parser);

		return parser;
	}

	@Override
	public Predicate<T> createImportFilter() {
		return null;
	}

	protected List<String> resolveDataIdent(T aImportData) {
		Map<String, Function<T, Object>> mandatoryFieldMap = getMandatoryFieldMap(aImportData);
		List<String> dataIdent = mandatoryFieldMap.values().stream()
				.map(e -> e.apply(aImportData))
				.filter(Objects::nonNull)
				.map(Object::toString)
				.collect(Collectors.toList());
		return dataIdent;
	}

	protected List<String> validateData(T aImportData) {
		Map<String, Function<T, Object>> mandatoryFieldMap = getMandatoryFieldMap(aImportData);
		List<String> msgList = mandatoryFieldMap.entrySet().stream()
				.filter(e -> e.getValue().apply(aImportData) == null)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
		return msgList;
	}

	protected abstract Map<String, Function<T, Object>> getMandatoryFieldMap(T aImportData);

	protected String resolveDataContextCode() {
		return getDataType().toString();
	}

	protected abstract Class<? extends T> getExportDataClass();
}
