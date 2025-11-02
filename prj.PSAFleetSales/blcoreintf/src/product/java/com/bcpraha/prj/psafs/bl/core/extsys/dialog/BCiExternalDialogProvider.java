package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;

/**
 * <p>
 * Title: {@link BCiExternalDialogProvider}
 * </p>
 * <p>
 * Description: External DIALOG provider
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
 * @date 13. 2. 2014 13:14:51
 */
public interface BCiExternalDialogProvider extends BCiExternalCommonProvider {

	/**
	 * Checks import data reception
	 */
	void checkImportDataReception();

}
