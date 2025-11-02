package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.io.InputStream;
import java.util.Date;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;

/**
 * <p>
 * Title: {@link BCiExternalAOCommonImportProvider}
 * </p>
 * <p>
 * Description: External AO common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 14:35
 */
public interface BCiExternalAOCommonImportProvider extends BCiExternalCommonImportProvider {

	/**
	 * Imports data
	 *
	 * @param aMandant mandant
	 * @param aInputStream input stream
	 * @param aImportDate import date
	 * @param aImportResult import result
	 */
	void importData(BCnMandant aMandant, InputStream aInputStream, Date aImportDate, BCiAOImportResult aImportResult);

	/**
	 * @return file prefix
	 */
	String getFilePrefix();

}
