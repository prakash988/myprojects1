package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCnExternalIsisDataType;

/**
 * <p>
 * Title: {@link BCiExternalIsisImportResult}
 * </p>
 * <p>
 * Description: external Isis import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 2:11 PM
 */
public interface BCiExternalIsisImportResult extends BCiExternalImportResult<BCiExternalIsisImportResultContext> {

	/**
	 * Resolves result context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aDataType the data type
	 * @return the result context
	 */
	BCiExternalIsisImportResultContext resolveResultContext(BCcDataId aMarketMandantId, BCnExternalIsisDataType aDataType);
}
