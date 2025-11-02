package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;

/**
 * <p>
 * Title: {@link BCiExternalCronosImportResultContext}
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
public interface BCiExternalCronosImportResultContext extends BCiExternalImportResultContext {

	/**
	 * @return data type
	 */
	BCnExternalCronosDataType getDataType();
}
