package com.bcpraha.prj.sdbp.bl.facade.resource;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiDocumentTOResolver}
 * </p>
 * <p>
 * Description: Document TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 16.2.2016 21:30:41
 */
public interface BCiDocumentTOResolver {

	/**
	 * Gets document
	 *
	 * @param aDocumentId Identifier of the document
	 * @return document
	 */
	BCiDocumentOTO getDocument(BCcDataId aDocumentId);

	/**
	 * Uploads new document
	 *
	 * @param aNewDocumentITO Document data
	 * @param aVirusScanNeeded virus scan needed
	 * @return Identifier of the uploaded document
	 */
	BCcDataId uploadDocument(BCiDocumentITO aNewDocumentITO, boolean aVirusScanNeeded);

}
