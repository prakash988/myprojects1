package com.bcpraha.prj.hdsm.bl.core.resource;

import com.bcpraha.common.common.BCiDocumentTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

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
	public static Long insertDocument(BCiDaoManager aDaoManager, BCiDocumentTO aDocumentTO, boolean aIsTemporal) {

		byte[] data = aDocumentTO.getDocumentData();
		BCcDokumentEO dokumentEO = new BCcDokumentEO();
		BCsCommonDaoUtils.encodeBinaryData(dokumentEO, data);

		dokumentEO.setDokName(aDocumentTO.getDocumentName());
		dokumentEO.setIstTemporal(aIsTemporal);
		dokumentEO.setErweiterung(aDocumentTO.getDocumentExtension());

		Long idDokument = aDaoManager.getDokumentDAO().insertDocument(dokumentEO);

		return idDokument;
	}

}
