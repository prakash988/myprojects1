package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;

/**
 * <p>
 * Title: {@link BCiExternalFpcImportResult}
 * </p>
 * <p>
 * Description: FPC import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 13:52
 */
public interface BCiExternalFpcImportResult extends BCiExternalImportResult<BCiExternalFpcImportResultContext> {

	/**
	 * Resolves result context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aDataType the data type
	 * @return the result context
	 */
	BCiExternalFpcImportResultContext resolveResultContextForMarketMandant(BCcDataId aMarketMandantId, BCnExternalFpcDataType aDataType);

	/**
	 * Resolves result context
	 *
	 * @param aMarketId the marketid
	 * @param aDataType the data type
	 * @return the result context
	 */
	BCiExternalFpcImportResultContext resolveResultContextForMarket(BCcDataId aMarketId, BCnExternalFpcDataType aDataType);
}
