package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonExportMetadata;

/**
 * <p>
 * Title: {@link BCiExternalReclidExportMetadata}
 * </p>
 * <p>
 * Description: External reclid export metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 09.01.2024 16:01
 */
public interface BCiExternalReclidExportMetadata extends BCiExternalCommonExportMetadata {

	/**
	 * Gets export name
	 *
	 * @return export name
	 */
	String getExportName();

	/**
	 * Gets relevant data exported
	 *
	 * @return true if relevant data exported, false otherwise
	 */
	boolean isRelevantDataExported();

}
