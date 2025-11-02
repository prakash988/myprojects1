package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.io.File;
import java.util.Map;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalExportResult;

/**
 * <p>
 * Title: {@link BCiExternalIfdbExportResult}
 * </p>
 * <p>
 * Description: External ifdb export result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 9:36
 */
public interface BCiExternalIfdbExportResult extends BCiExternalExportResult {

	/**
	 * @return file map
	 */
	Map<BCiExternalIfdbExportMetadata, File> getFileMap();

}
