package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSimpleDataImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;

/**
 * <p>
 * Title: {@link BCiExternalCronosCommonImportProvider}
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
 * @date 01.02.2021 15:34
 */
public interface BCiExternalCronosCommonImportProvider<T extends BCiExternalMarketMandantDependantData>
		extends BCiExternalSimpleDataImportProvider<T, BCiExternalCronosImportResultContext, BCiExternalCronosImportResult> {

	/**
	 * Creates csv parser
	 *
	 * @return csv parser
	 */
	BCiCsvParser<T, ?> createCsvParser();

	/**
	 * @return data type
	 */
	BCnExternalCronosDataType getDataType();

}
