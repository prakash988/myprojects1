package com.bcpraha.prj.psafs.dal.eo.extsys;

/**
 * <p>
 * Title: {@link BCiExternalSystemExportableDataEO}
 * </p>
 * <p>
 * Description: External system exportable data EO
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
public interface BCiExternalSystemExportableDataEO<T extends BCiExternalSystemDataLogEO> extends BCiExternalSystemDataEO<T> {

	/**
	 * @return the exportRequired
	 */
	boolean isExportRequired();

	/**
	 * @param aExportRequired the exportRequired
	 */
	void setExportRequired(boolean aExportRequired);

	/**
	 * @return last external export log
	 */
	T getLastExternalExportLog();

	/**
	 * @param aLastExternalExportLog the lastExternalExportLog
	 */
	void setLastExternalExportLog(T aLastExternalExportLog);

}
