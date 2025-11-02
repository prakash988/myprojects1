package com.bcpraha.prj.psafs.bl.core.extsys.common.csv;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;

import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.io.BCiCsvScribe;

/**
 * <p>
 * Title: {@link BCiPsafsCsvScribe}
 * </p>
 * <p>
 * Description: PSAFS CSV scribe
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @param <T> Parameter
 * @author jan.milota
 * @version $Rev$
 * @date May 2, 2014 5:18:29 PM
 */
public interface BCiPsafsCsvScribe<T> extends BCiCsvScribe<T> {

	/**
	 * @param aBeanList a bean list to be inscribed
	 * @param aCharset Character set
	 * @param aProgressHolder progress holder
	 * @return output stream representing the inscription
	 * @throws IOException e
	 */
	ByteArrayOutputStream inscribe(Iterable<T> aBeanList, Charset aCharset, BCiProgressHolder aProgressHolder) throws IOException;

}