package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalProfleetsProvider}
 * </p>
 * <p>
 * Description: External profleets provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.05.2018 11:35
 */
public interface BCiExternalProfleetsProvider extends BCiExternalCommonProvider {

	/**
	 * Exports internal data
	 *
	 * @param aSessionUser session user
	 */
	void exportInternalData(
			BCiSessionUser aSessionUser);

	/**
	 * Export data to external system
	 *
	 * @param aSessionUser session user
	 */
	void uploadExportedDataToExternalSystem(BCiSessionUser aSessionUser);

}
