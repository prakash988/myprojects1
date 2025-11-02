package com.bcpraha.prj.sdbp.bl.core.extsys.common;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalCommonProvider}
 * </p>
 * <p>
 * Description: External common provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 10:36
 */
public interface BCiExternalCommonProvider {

	/**
	 * Gets the identifier of the external system
	 *
	 * @return the identifier of the external system
	 */
	BCcDataId getExternalSystemId();

}
