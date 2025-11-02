package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;

/**
 * <p>
 * Title: {@link BCiExternalGeosImportResult}
 * </p>
 * <p>
 * Description: Geos import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2018 13:19
 */
public interface BCiExternalGeosImportResult extends BCiExternalImportResult<BCiExternalGeosImportResultContext> {

	/**
	 * @return import date
	 */
	Date getImportDate();

	/**
	 * Resolves result context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aDataType the data type
	 * @return the result context
	 */
	BCiExternalGeosImportResultContext resolveResultContext(BCcDataId aMarketMandantId, BCnExternalGeosDataType aDataType);

}
