package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;

/**
 * <p>
 * Title: {@link BCiExternalGeosImportResultContext}
 * </p>
 * <p>
 * Description: Geos import result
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
public interface BCiExternalGeosImportResultContext extends BCiExternalImportResultContext {

	/**
	 * @return data type
	 */
	BCnExternalGeosDataType getDataType();
}
