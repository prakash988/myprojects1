package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.InputStream;

import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.BCiDataParser;

/**
 * <p>
 * Title: {@link BCiDataImporter}
 * </p>
 * <p>
 * Description: BCiDataImporter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/13/2019 12:41 PM
 */
@FunctionalInterface
public interface BCiDataImporter<S> {

	/**
	 * @param aInputStream input stream
	 * @param aParser parser
	 * @param aProgressHolder progress holder
	 * @param aViolationCollector violation collector
	 */
	void doImport(
			InputStream aInputStream,
			BCiDataParser<S, ?> aParser,
			BCiProgressHolder aProgressHolder,
			StringBuilder aViolationCollector);
}
