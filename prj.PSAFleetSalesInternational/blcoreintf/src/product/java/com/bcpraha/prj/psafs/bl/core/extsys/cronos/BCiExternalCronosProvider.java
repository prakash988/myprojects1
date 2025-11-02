package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalCronosProvider}
 * </p>
 * <p>
 * Description: External cronos provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 11:59
 */
public interface BCiExternalCronosProvider extends BCiExternalCommonProvider {

	/**
	 * Executes after import
	 *
	 * @param aSessionUser session user
	 */
	void executeAfterImportOperation(BCiSessionUser aSessionUser);

}
