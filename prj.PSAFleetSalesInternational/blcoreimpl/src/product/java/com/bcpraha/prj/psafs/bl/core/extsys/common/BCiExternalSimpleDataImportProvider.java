package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;

/**
 * <p>
 * Title: {@link BCiExternalSimpleDataImportProvider}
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
 * @date 01.02.2021 16:17
 */
public interface BCiExternalSimpleDataImportProvider<Data extends BCiExternalMarketMandantDependantData, ResultContext extends BCiExternalImportResultContext, Result extends BCiExternalImportResult<ResultContext>> {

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
			Result aImportResult);

}
