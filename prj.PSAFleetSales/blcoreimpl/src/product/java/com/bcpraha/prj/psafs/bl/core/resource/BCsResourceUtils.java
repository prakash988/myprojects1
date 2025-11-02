package com.bcpraha.prj.psafs.bl.core.resource;

import com.bcpraha.common.common.BCiDocumentTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceDataEO;

/**
 * <p>
 * Title: {@link BCsResourceUtils}
 * </p>
 * <p>
 * Description: The resource utilities
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 23. 9. 2014 9:29:29
 * @version $Rev$
 */
public final class BCsResourceUtils {

	/**
	 * Inserts document
	 * 
	 * @param aDaoManager The DAO manager
	 * @param aDocumentTO The document data
	 * @param aIsTemporal Indicates whether the document is temporal only
	 * @return The new document
	 */
	public static BCcDocumentEO insertDocument(BCiDaoManager aDaoManager, BCiDocumentTO aDocumentTO, boolean aIsTemporal) {

		byte[] data = aDocumentTO.getDocumentData();

		BCcResourceDataEO resourceDataEO = new BCcResourceDataEO();
		BCsCommonDaoUtils.encodeBinaryData(resourceDataEO, data);

		BCcDocumentEO documentEO = new BCcDocumentEO();
		documentEO.setDocumentName(aDocumentTO.getDocumentName());
		documentEO.setFileName(aDocumentTO.getDocumentExtension());
		documentEO.setResourceData(resourceDataEO);
		documentEO.setTemporal(aIsTemporal);

		documentEO = aDaoManager.getResourceDAO().insertDocument(documentEO);

		return documentEO;
	}

}
