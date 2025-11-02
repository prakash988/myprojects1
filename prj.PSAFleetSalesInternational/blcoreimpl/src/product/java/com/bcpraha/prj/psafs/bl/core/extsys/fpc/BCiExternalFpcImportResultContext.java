package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;

/**
 * <p>
 * Title: {@link BCiExternalFpcImportResultContext}
 * </p>
 * <p>
 * Description: FPC import result context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 13:29
 */
public interface BCiExternalFpcImportResultContext extends BCiExternalImportResultContext {

	/**
	 * @return data type
	 */
	BCnExternalFpcDataType getDataType();

}
