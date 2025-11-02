package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.util.function.Predicate;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCiExternalFpcCommonImportProvider}
 * </p>
 * <p>
 * Description: FPC common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 14:50
 */
public interface BCiExternalFpcCommonImportProvider<Data> {

	/**
	 * Imports data
	 *
	 * @param aImportData import data
	 * @param aExternalSystemConfigurationResolver configuration resolver
	 * @param aExternalSystemLogEO external system log
	 * @param aImportResult import result
	 */
	void importData(
			Data aImportData,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalFpcImportResult aImportResult);

	/**
	 * Creates csv parser
	 *
	 * @return csv parser
	 */
	BCiCsvParser<Data, ?> createCsvParser();

	/**
	 * @return import filter
	 */
	Predicate<Data> createImportFilter();

	/**
	 * @return data type
	 */
	BCnExternalFpcDataType getDataType();

}
