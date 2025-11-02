package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;

/**
 * <p>
 * Title: {@link BCiExternalCronosImportResult}
 * </p>
 * <p>
 * Description: Cronos import result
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
public interface BCiExternalCronosImportResult extends BCiExternalImportResult<BCiExternalCronosImportResultContext> {

	/**
	 * Resolves result context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aDataType the data type
	 * @return the result context
	 */
	BCiExternalCronosImportResultContext resolveResultContext(BCcDataId aMarketMandantId, BCnExternalCronosDataType aDataType);

}
