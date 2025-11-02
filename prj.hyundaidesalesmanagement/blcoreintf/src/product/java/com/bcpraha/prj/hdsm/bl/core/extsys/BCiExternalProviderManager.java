package com.bcpraha.prj.hdsm.bl.core.extsys;

import com.bcpraha.prj.hdsm.bl.core.extsys.common.BCiExternalCommonProvider;

/**
 * <p>
 * Title: {@link BCiExternalProviderManager}
 * </p>
 * <p>
 * Description: External system provider manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 4. 4. 2014 10:10:08
 */
public interface BCiExternalProviderManager {

	/**
	 * Gets an external common provider for the given external system ID
	 *
	 * @param aExternalSystemId ID of the external system
	 * @return provider for the given ID (if it exists) or <code>null</code>
	 */
	BCiExternalCommonProvider getProvider(Long aExternalSystemId);

}
