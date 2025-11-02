package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.List;
import java.util.function.Predicate;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSimpleDataImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcCsvSimpleReader;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalFpcMarketMandantDependantDataImportProvider}
 * </p>
 * <p>
 * Description: External fpc market mandant dependant data import provider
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
public abstract class BCcExternalFpcMarketMandantDependantDataImportProvider<T extends BCiExternalMarketMandantDependantData, S extends BCcCommonPersistentEO>
		extends BCcExternalSimpleDataImportProvider<T, BCiExternalFpcImportResultContext, BCiExternalFpcImportResult>
		implements BCiExternalFpcMarketMandantDependantDataImportProvider<T> {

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
	protected void importData(
			BCcDataId aMarketMandantId,
			T aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalFpcImportResultContext aImportResultContext,
			BCiExternalFpcImportResult aImportResult) {

		S externalRecordEO = findExternalRecord(aMarketMandantId, aImportData);
		if (externalRecordEO == null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			externalRecordEO = createNewExternalRecord(aImportData, marketMandantEO);

			fillExternalRecord(aImportData, externalRecordEO, aExternalSystemLogEO);

			validateAndInsert(externalRecordEO, aDataIdent, this::insertExternalRecord, aImportResultContext, aImportResult);
		}
		else {
			boolean isChanged = fillExternalRecord(aImportData, externalRecordEO, aExternalSystemLogEO);
			if (isChanged) {
				validateUpdate(externalRecordEO, aDataIdent, aImportResultContext, aImportResult);
			}
		}
	}

	protected abstract S findExternalRecord(BCcDataId aMarketMandantId, T aImportData);

	protected abstract S createNewExternalRecord(T aImportData, BCcMarketMandantEO aMarketMandantEO);

	protected abstract boolean fillExternalRecord(T aSource, S aExternalRecord, BCcExternalSystemLogEO aExternalSystemLogEO);

	protected abstract void insertExternalRecord(S aExternalRecord);


	@Override
	public Predicate<T> createImportFilter() {
		return null;
	}

	@Override
	protected String resolveDataContextCode() {
		return getDataType().toString();
	}

	protected abstract Class<? extends T> getExportDataClass();
}
