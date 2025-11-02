package com.bcpraha.prj.hdsm.bl.core.resource;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCiDocumentTOHelper}
 * </p>
 * <p>
 * Description: Document TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 16:10:16
 */
public interface BCiDocumentTOHelper {
	/**
	 * Fills {@link BCiDocumentOTO}
	 *
	 * @param aDocumentOTO TO to fill
	 * @param aDocumentEO Document data
	 * @return Filled TO
	 */
	BCigdDocumentOTO fillDocumentOTO(BCigdDocumentOTO aDocumentOTO, BCcDokumentEO aDocumentEO);

	/**
	 * Handles {@link BCiDocumentITO}
	 *
	 * @param aNewDocumentITO Data to store
	 * @param aNewDokumentEO Stored data
	 */
	void handleDocumentITO(BCiDocumentITO aNewDocumentITO, BCcDokumentEO aNewDokumentEO);
}
