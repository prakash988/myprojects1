package com.bcpraha.prj.psafs.dal.eo.extsys;

/**
 * <p>
 * Title: {@link BCiExternalSystemImportableDataEO}
 * </p>
 * <p>
 * Description: External system importable data EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 11:00
 */
public interface BCiExternalSystemImportableDataEO<T extends BCiExternalSystemDataLogEO> extends BCiExternalSystemDataEO<T> {

	/**
	 * @return last external import log
	 */
	T getLastExternalImportLog();

	/**
	 * @param aLastExternalImportLog the lastExternalImportLog
	 */
	void setLastExternalImportLog(T aLastExternalImportLog);

}
