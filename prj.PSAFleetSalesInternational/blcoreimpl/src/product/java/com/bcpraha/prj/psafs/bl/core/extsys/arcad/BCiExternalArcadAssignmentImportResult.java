package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCnExternalArcadAssignmentDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;

/**
 * <p>
 * Title: {@link BCiExternalArcadAssignmentImportResult}
 * </p>
 * <p>
 * Description: External arcad assignment import
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 13:29
 */
public interface BCiExternalArcadAssignmentImportResult extends BCiExternalImportResult<BCiExternalArcadAssignmentImportResultContext> {

	/**
	 * Resolves result context
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aDataType the data type
	 * @return the result context
	 */
	BCiExternalArcadAssignmentImportResultContext resolveResultContext(
			BCcDataId aMarketMandantId,
			BCnExternalArcadAssignmentDataType aDataType);

}
