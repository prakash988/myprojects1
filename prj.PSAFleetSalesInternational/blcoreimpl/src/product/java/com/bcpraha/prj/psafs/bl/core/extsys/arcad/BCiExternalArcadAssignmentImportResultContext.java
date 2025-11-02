package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCnExternalArcadAssignmentDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;

/**
 * <p>
 * Title: {@link BCiExternalArcadAssignmentImportResultContext}
 * </p>
 * <p>
 * Description: Arcad assignment import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.10.2020 19:26
 */
public interface BCiExternalArcadAssignmentImportResultContext extends BCiExternalImportResultContext {

	/**
	 * @return data type
	 */
	BCnExternalArcadAssignmentDataType getDataType();
}
