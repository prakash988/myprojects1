package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.IOException;
import java.io.InputStream;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCiProgressHolder;

/**
 * <p>
 * Title: {@link BCiProgressHolderResolver}
 * </p>
 * <p>
 * Description: Progress holder resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.10.2020 21:56
 */
public interface BCiProgressHolderResolver {

	/**
	 * Resolves progress holder
	 *
	 * @param aInputStream input stream
	 * @param aProcessTask process task
	 * @return progress holder or null
	 * @throws IOException the exception
	 */
	BCiProgressHolder resolveProgressHolder(InputStream aInputStream, BCcProcessTask<BCcDataId> aProcessTask) throws IOException;

}
