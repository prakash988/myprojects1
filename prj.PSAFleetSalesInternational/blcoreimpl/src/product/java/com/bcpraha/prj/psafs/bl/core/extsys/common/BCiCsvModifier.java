package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.InputStream;
import java.io.OutputStream;

/**
 * <p>
 * Title: {@link BCiCsvModifier}
 * </p>
 * <p>
 * Description: CSV Modifier
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23.12.2021 14:05
 */
public interface BCiCsvModifier {

	/**
	 * Processes CSV data.
	 *
	 * @param aInputStream input stream
	 * @param aOutputStream output stream
	 */
	void processCsvData(
			InputStream aInputStream,
			OutputStream aOutputStream);
}