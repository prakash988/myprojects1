package com.bcpraha.prj.psafs.bl.common.to.common;

import com.bcpraha.common.common.datamng.annotation.Nullable;

/**
 * <p>
 * Title: {@link BCiVersionable}
 * </p>
 * <p>
 * Description: Marker interface indicating that the data are under version checking
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 11.2.2013 15:47:29
 * @version $Rev:$
 */
public interface BCiVersionable {

	/**
	 * Gets change timestamp
	 * 
	 * @return change timestamp
	 */
	@Nullable(value = false)
	Long getChangeTimestamp();
}
