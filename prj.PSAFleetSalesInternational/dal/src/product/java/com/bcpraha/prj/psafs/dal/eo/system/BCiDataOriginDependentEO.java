package com.bcpraha.prj.psafs.dal.eo.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;

/**
 * <p>
 * Title: {@link BCiDataOriginDependentEO}
 * </p>
 * <p>
 * Description: The data origin dependent EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 15.6.2021 10:46:56
 */
public interface BCiDataOriginDependentEO {

	/**
	 * Gets the origin type
	 *
	 * @return the origin type
	 */
	BCnDataOriginType getOriginType();

}
