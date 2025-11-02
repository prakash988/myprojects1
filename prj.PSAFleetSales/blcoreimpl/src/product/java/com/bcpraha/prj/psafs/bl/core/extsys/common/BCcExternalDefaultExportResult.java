package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.common.common.BCiDocumentOTO;

/**
 * <p>
 * Title: {@link BCcExternalDefaultExportResult}
 * </p>
 * <p>
 * Description: External common export result implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 31. 3. 2014 12:47:36
 * @version $Rev$
 */
public class BCcExternalDefaultExportResult implements BCiExternalExportResult {

	private final BCiDocumentOTO data;
	private final int entryCount;

	/**
	 * Constructs {@link BCcExternalDefaultExportResult}
	 * 
	 * @param aData exported data
	 * @param aEntryCount number of exported entries
	 */
	public BCcExternalDefaultExportResult(BCiDocumentOTO aData, int aEntryCount) {
		this.data = aData;
		this.entryCount = aEntryCount;
	}

	@Override
	public BCiDocumentOTO getData() {
		return data;
	}

	@Override
	public int getEntryCount() {
		return entryCount;
	}

}
