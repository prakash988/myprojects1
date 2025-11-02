package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.common.common.BCiDocumentOTO;

/**
 * <p>
 * Title: {@link BCiExternalExportResult}
 * </p>
 * <p>
 * Description: External common export result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 31. 3. 2014 12:46:06
 * @version $Rev$
 */
public interface BCiExternalExportResult {

	/**
	 * @return data to be exported
	 */
	BCiDocumentOTO getData();

	/**
	 * @return number of exported entries
	 */
	int getEntryCount();
}
