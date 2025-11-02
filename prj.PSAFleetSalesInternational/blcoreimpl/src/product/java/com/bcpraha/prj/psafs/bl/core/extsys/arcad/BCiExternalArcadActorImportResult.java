package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;

/**
 * <p>
 * Title: {@link BCiExternalArcadActorImportResult}
 * </p>
 * <p>
 * Description: Arcad import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.10.2020 23:45
 */
public interface BCiExternalArcadActorImportResult extends BCiExternalImportResult<BCiExternalImportResultContext> {

	/**
	 * Resolves result context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @return the result context
	 */
	BCiExternalImportResultContext resolveResultContext(BCcDataId aMarketMandantId);

}
