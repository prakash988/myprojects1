package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonExportMetadata;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;

/**
 * <p>
 * Title: {@link BCiExternalIfdbExportMetadata}
 * </p>
 * <p>
 * Description: External ifdb export metadata
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 9:53
 */
public interface BCiExternalIfdbExportMetadata extends BCiExternalCommonExportMetadata {

	/**
	 * @return data type
	 */
	BCnIfdbDataType getDataType();

	/**
	 * @return external system log item id
	 */
	BCcDataId getExternalSystemLogItemId();

	/**
	 * Gets export name
	 *
	 * @return export name
	 */
	String getExportName();

}
