package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvFixedLengthReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiCommonArcadAssigmentData;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCnExternalArcadAssignmentDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSimpleDataImportProvider;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCcExternalArcadCommonAssigmentImportProvider}
 * </p>
 * <p>
 * Description: External arcad common assigment import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 23:36
 */
public abstract class BCcExternalArcadCommonAssigmentImportProvider<T extends BCiCommonArcadAssigmentData>
		extends BCcExternalSimpleDataImportProvider<T, BCiExternalArcadAssignmentImportResultContext, BCiExternalArcadAssignmentImportResult>
		implements BCiExternalArcadCommonAssignmentImportProvider<T> {

	@Override
	public BCiCsvParser<T, ?> createCsvParser() {

		BCiCsvParser<T, ?> parser = createDefaultCsvParser(
				new BCcCsvAnnotationTranslateMappingStrategy<>(getExportDataClass()),
				BCcExternalArcadConfiguration.getEncoding(),
				BCcCsvFixedLengthReader.class,
				BCsLocaleContextHolder.getLocale());

		parser.registerConverter(BCnExternalArcadAssignmentDataType.class, (aValue, aMetadata) -> {
			BCnExternalArcadAssignmentDataType dataType = BCnExternalArcadAssignmentDataType.findDataType(aValue);
			if (dataType == null) {
				throw new BCxParsingException("The value [" + aValue + "] could not have been parsed as a "
						+ BCnExternalArcadAssignmentDataType.class.getSimpleName() + "!", null);
			}
			return dataType;
		});

		return parser;
	}

	protected boolean isDataRelevant(T aImportData, BCcExternalSystemLogEO aLastExternalSystemLogEO) {
		if (aLastExternalSystemLogEO == null || aImportData.getDateModif() == null) {
			return true;
		}
		return aLastExternalSystemLogEO.getStartedAt().before(aImportData.getDateModif());
	}

	@Override
	protected String resolveDataContextCode() {
		return getDataType().toString();
	}

	protected abstract Class<? extends T> getExportDataClass();
}
