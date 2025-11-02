package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import java.math.BigDecimal;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSimpleDataImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcPercentageCsvTypeConverter;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCnExternalIsisDataType;

/**
 * <p>
 * Title: {@link BCcExternalIsisCommonImportProvider}
 * </p>
 * <p>
 * Description: External ISIS common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 2:05 PM
 */
public abstract class BCcExternalIsisCommonImportProvider<T extends BCiExternalMarketMandantDependantData> extends
		BCcExternalSimpleDataImportProvider<T, BCiExternalIsisImportResultContext, BCiExternalIsisImportResult>
		implements BCiExternalIsisCommonImportProvider<T> {

	@Override
	public BCiCsvParser<T, ?> createCsvParser() {

		BCiCsvParser<T, ?> parser = createDefaultCsvParser(
				new BCcCsvAnnotationTranslateMappingStrategy<>(getExportDataClass()),
				BCcExternalIsisConfiguration.getEncoding(),
				BCcCsvFixedLengthReader.class,
				BCsLocaleContextHolder.getLocale());

		parser.registerConverter(BCnExternalIsisDataType.class, (aValue, aMetadata) -> {
			BCnExternalIsisDataType dataType = BCnExternalIsisDataType.findDataType(aValue);
			if (dataType == null) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
						+ BCnExternalIsisDataType.class.getSimpleName() + "!", null);
			}
			return dataType;
		});
		parser.registerConverter(BigDecimal.class, new BCcPercentageCsvTypeConverter());

		return parser;
	}

	@Override
	protected String resolveDataContextCode() {
		return getDataType().toString();
	}

	protected abstract Class<? extends T> getExportDataClass();
}
