package com.bcpraha.prj.psafs.bl.core.extsys.common;

/**
 * <p>
 * Title: {@link BCiExternalImportLogCommand}
 * </p>
 * <p>
 * Description: Import log command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.10.2020 22:42
 */
public interface BCiExternalImportLogCommand<T extends BCiExternalImportResult<?>> {

	/**
	 * Logs import result
	 *
	 * @param aExternalImportResult import result
	 * @param aIsImportFinished is import finished
	 */
	void logImport(T aExternalImportResult, boolean aIsImportFinished);

}
