package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalAOProvider}
 * </p>
 * <p>
 * Description: External AO provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2018 14:10
 */
public interface BCiExternalAOProvider extends BCiExternalCommonProvider {

	/**
	 * Download data from external system
	 *
	 * @param aSessionUser the session user
	 */
	void downloadExternalData(BCiSessionUser aSessionUser);

}
