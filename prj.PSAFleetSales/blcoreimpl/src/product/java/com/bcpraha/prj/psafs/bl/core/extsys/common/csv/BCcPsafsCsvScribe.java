package com.bcpraha.prj.psafs.bl.core.extsys.common.csv;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvScribe;

/**
 * <p>
 * Title: {@link BCcPsafsCsvScribe}
 * </p>
 * <p>
 * Description: PSAFS CSV scribe implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date May 2, 2014 5:16:44 PM
 * @version $Rev$
 */
public class BCcPsafsCsvScribe<T> extends BCcCsvScribe<T> implements BCiPsafsCsvScribe<T> {

	/**
	 * Constructs {@link BCcPsafsCsvScribe}
	 * 
	 * @param aSeparator separator
	 * @param aLineBreak line break
	 */
	public BCcPsafsCsvScribe(String aSeparator, String aLineBreak) {
		super(aSeparator, aLineBreak);
	}

	@Override
	public ByteArrayOutputStream inscribe(Iterable<T> aBeanList, Charset aCharset, BCiProgressHolder aProgressHolder) throws IOException {

		BufferedWriter bw = null;
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try {

			bw = new BufferedWriter(new OutputStreamWriter(baos, aCharset));

			inscribeHeader(bw);

			for (T bean : aBeanList) {

				if (aProgressHolder != null) {
					aProgressHolder.update();
				}

				inscribeLine(bw, bean);
			}
		}
		finally {
			BCsStreamUtils.closeStream(bw);
		}
		return baos;
	}
}
