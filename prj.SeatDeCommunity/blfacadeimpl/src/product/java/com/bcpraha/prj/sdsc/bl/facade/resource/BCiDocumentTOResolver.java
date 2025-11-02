package com.bcpraha.prj.sdsc.bl.facade.resource;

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
 * @date 16.2.2016 21:30:41
 * @version $Rev: 163 $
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
	 * @return the uploaded document id
	 */
	BCcDataId uploadDocument(BCiDocumentITO aNewDocumentITO);

}
