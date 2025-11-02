package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalFadProvider}
 * </p>
 * <p>
 * Description: External FAD provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 11:35
 */
public interface BCiExternalFadProvider extends BCiExternalCommonProvider {

	/**
	 * Exports FAD data
	 *
	 * @param aSessionUser session user
	 */
	void exportInternalData(BCiSessionUser aSessionUser);

	/**
	 * Imports external data
	 *
	 * @param aSessionUser session user
	 */
	void scheduleInternalDataExport(BCiSessionUser aSessionUser);

}
