package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalSimpleDataImportProvider}
 * </p>
 * <p>
 * Description: Simple data import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 16:18
 */
public abstract class BCcExternalSimpleDataImportProvider<Data extends BCiExternalMarketMandantDependantData, ResultContext extends BCiExternalImportResultContext, Result extends BCiExternalImportResult<ResultContext>>
		extends BCcExternalCommonImportProvider
		implements BCiExternalSimpleDataImportProvider<Data, ResultContext, Result> {

	@Override
	public void importData(
			Data aImportData,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			Result aImportResult) {

		BCiExternalSystemConfiguration externalSystemConfiguration = aExternalSystemConfigurationResolver.resolveExternalSystemConfiguration(
				aImportData.getMarketCode(),
				aImportData.getMandantCode(),
				null);

		List<String> dataIdent = resolveDataIdent(aImportData);

		if (!externalSystemConfiguration.isValidConfiguration()) {
			aImportResult.incrementFailedRecordCount(null);
			aImportResult.appendViolation(null, dataIdent.toString(), "Invalid system configuration!");
			return;
		}

		boolean importSupported = resolveIsImportSupported(aImportData, externalSystemConfiguration);
		if (!importSupported) {
			return;
		}

		ResultContext resultContext = aImportResult.resolveResultContext(
				externalSystemConfiguration.getMarketId(),
				externalSystemConfiguration.getMarketMandantId(),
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

		importData(
				externalSystemConfiguration.getMarketMandantId(),
				aImportData,
				dataIdent,
				aExternalSystemLogEO,
				resultContext,
				aImportResult);

	}

	protected abstract Map<String, Function<Data, Object>> getMandatoryFieldMap(Data aImportData);

	protected boolean resolveIsImportSupported(Data aImportData, BCiExternalSystemConfiguration aExternalSystemConfiguration) {
		if (!aExternalSystemConfiguration.isImportSupported()) {
			return false;
		}

		if (aImportData instanceof BCiExternalLanguageDependantData) {
			String languageCode = ((BCiExternalLanguageDependantData) aImportData).getLanguageCode();
			if (!StringUtils.equalsIgnoreCase(languageCode, aExternalSystemConfiguration.getLanguageCode())) {
				return false;
			}
		}
		return true;
	}

	protected abstract void importData(
			BCcDataId aMarketMandantId,
			Data aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			ResultContext aImportResultContext,
			Result aImportResult);

	protected List<String> resolveDataIdent(Data aImportData) {
		Map<String, Function<Data, Object>> mandatoryFieldMap = getMandatoryFieldMap(aImportData);
		List<String> dataIdent = mandatoryFieldMap.values().stream()
				.map(e -> e.apply(aImportData))
				.filter(Objects::nonNull)
				.map(Object::toString)
				.collect(Collectors.toList());
		return dataIdent;
	}

	protected List<String> validateData(Data aImportData) {
		Map<String, Function<Data, Object>> mandatoryFieldMap = getMandatoryFieldMap(aImportData);
		List<String> msgList = mandatoryFieldMap.entrySet().stream()
				.filter(e -> e.getValue().apply(aImportData) == null)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
		return msgList;
	}

	protected abstract String resolveDataContextCode();
}
