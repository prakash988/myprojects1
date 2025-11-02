package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.common.common.BCiDocumentOTO;

/**
 * <p>
 * Title: {@link BCiExternalCommonExportProvider}
 * </p>
 * <p>
 * Description: External common export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 12. 2. 2014 12:25:41
 * @version $Rev$
 */
public interface BCiExternalCommonExportProvider {

	/**
	 * @param aData data
	 * @param aDataExtension extension
	 * @return document OTO
	 */
	BCiDocumentOTO createDocumentOTO(byte[] aData, String aDataExtension);
}
