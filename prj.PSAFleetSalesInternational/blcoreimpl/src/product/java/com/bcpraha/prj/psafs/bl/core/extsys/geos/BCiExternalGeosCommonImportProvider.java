package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;
import java.util.List;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.data.BCiCommonGeosData;

/**
 * <p>
 * Title: {@link BCiExternalGeosCommonImportProvider}
 * </p>
 * <p>
 * Description: External Geos common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 14:35
 */
public interface BCiExternalGeosCommonImportProvider<T extends BCiCommonGeosData> extends BCiExternalCommonImportProvider {

	/**
	 * Creates csv parser
	 *
	 * @return csv parser
	 */
	BCiCsvParser<T, ?> createCsvParser();

	/**
	 * Imports data
	 *
	 * @param aDataList import data list
	 * @param aExternalSystemConfigurationResolver market mandant context cache
	 * @param aImportDate import date
	 * @param aImportResult import result
	 */
	void importData(
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			List<T> aDataList,
			Date aImportDate,
			BCiExternalGeosImportResult aImportResult);

	/**
	 * Executes after import operations
	 *
	 * @param aMarketMandantIdSet market mandant id set
	 * @param aImportDate import date
	 */
	void afterImport(Set<BCcDataId> aMarketMandantIdSet, Date aImportDate);

	/**
	 * @return data type
	 */
	BCnExternalGeosDataType getDataType();

}
