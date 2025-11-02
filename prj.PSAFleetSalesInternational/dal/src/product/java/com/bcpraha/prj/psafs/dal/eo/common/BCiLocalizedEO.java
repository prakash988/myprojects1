package com.bcpraha.prj.psafs.dal.eo.common;

import com.bcpraha.prj.psafs.dal.dao.common.BCcDatabaseResourceKey;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;

/**
 * <p>
 * Title: {@link BCiLocalizedEO}
 * </p>
 * <p>
 * Description: Localized EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.06.2023 10:29
 */
public interface BCiLocalizedEO {

	/**
	 * @return database resource key
	 */
	default BCcDatabaseResourceKey getDatabaseResourceKey() {
		return BCcDatabaseResourceKey.createInstance(getResourceKey(), getDefaultLocalizedValue());
	}

	/**
	 * @return resource key
	 */
	BCcResourceKeyEO getResourceKey();

	/**
	 * @return default localized value
	 */
	String getDefaultLocalizedValue();
}
