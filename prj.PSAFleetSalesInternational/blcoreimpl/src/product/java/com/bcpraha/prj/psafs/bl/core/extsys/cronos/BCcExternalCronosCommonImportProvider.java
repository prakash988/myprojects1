package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSimpleDataImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcPercentageCsvTypeConverter;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCommonCronosC39Data;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;

/**
 * <p>
 * Title: {@link BCcExternalCronosCommonImportProvider}
 * </p>
 * <p>
 * Description: External CRONOS common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 15:50
 */
public abstract class BCcExternalCronosCommonImportProvider<T extends BCiExternalMarketMandantDependantData> extends
		BCcExternalSimpleDataImportProvider<T, BCiExternalCronosImportResultContext, BCiExternalCronosImportResult>
		implements BCiExternalCronosCommonImportProvider<T> {

	@Override
	public BCiCsvParser<T, ?> createCsvParser() {

		BCiCsvParser<T, ?> parser = createDefaultCsvParser(
				new BCcCsvAnnotationTranslateMappingStrategy<>(getExportDataClass()),
				BCcExternalCronosConfiguration.getEncoding(),
				BCcCsvFixedLengthReader.class,
				BCsLocaleContextHolder.getLocale());

		parser.registerConverter(BCnExternalCronosDataType.class, (aValue, aMetadata) -> {
			BCnExternalCronosDataType dataType = BCnExternalCronosDataType.findDataType(aValue);
			if (dataType == null) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
						+ BCnExternalCronosDataType.class.getSimpleName() + "!", null);
			}
			return dataType;
		});
		parser.registerConverter(BigDecimal.class, new BCcPercentageCsvTypeConverter());

		return parser;
	}

	protected <S extends BCiCommonCronosC39Data> boolean resolveIsDeletedFlag(S aData) {
		return StringUtils.equalsIgnoreCase("S", aData.getAction());
	}

	@Override
	protected String resolveDataContextCode() {
		return getDataType().toString();
	}

	protected boolean validateExportDate(
			Date aLastExportDate,
			BCiCommonCronosC39Data aData,
			List<String> aDataIdent,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		Date exportDate = aData.getDateExtraction();
		if (aLastExportDate != null && exportDate != null && aLastExportDate.after(exportDate)) {
			String msg = "The imported data are older then the already existing data!\n" + "The last export date [ " + aLastExportDate
					+ "] is newer than [" + exportDate + "]!";

			aImportResult.appendViolation(
					aImportResultContext,
					aDataIdent.toString(),
					msg);
			aImportResult.incrementFailedRecordCount(aImportResultContext);
			return false;
		}

		return true;
	}

	protected abstract Class<? extends T> getExportDataClass();
}
