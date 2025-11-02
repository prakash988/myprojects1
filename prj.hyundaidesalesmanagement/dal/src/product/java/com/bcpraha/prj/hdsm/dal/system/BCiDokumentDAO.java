package com.bcpraha.prj.hdsm.dal.system;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiDokumentInfoITO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCiDokumentDAO}
 * </p>
 * <p>
 * Description: Interface for document data access object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.krcmar
 * @date 17.12.2010 13:42:36
 * @version $Rev$
 */
public interface BCiDokumentDAO {

	/**
	 * Insert document of GS Vorgang Bemerkung - this will temporary add the document into table
	 * DOKUMENT and signs it as TEMPORAL. If the user commits the saving the final save (removal of
	 * TEMPORARY sign) is done via
	 * {@link BCiAbstractVorgangFacade#insertVorgangComment(BCiCommonCommentInfoITO)}.
	 *
	 * @param aDocument document to be inserted
	 * @return Id of newly created document
	 */
	Long insertTemporalDocument(final BCiDokumentInfoITO aDocument);

	/**
	 * @param aDocumentId the document ID
	 * @return entity object with required document
	 */
	BCcDokumentEO getDocument(final Long aDocumentId);

	/**
	 * Update document and removes all old temporal documents
	 * 
	 * @param aDocument document to be updated
	 */
	void updateDocument(final BCcDokumentEO aDocument);

	/**
	 * Insert new document.
	 * 
	 * @param aDocumentITO Data of document.
	 * @return New ID document.
	 */
	Long insertDocument(final BCiDocumentITO aDocumentITO);

	/**
	 * Insert new document.
	 * 
	 * @param aDocumentEntity document entity
	 * @return New ID document.
	 */
	Long insertDocument(final BCcDokumentEO aDocumentEntity);
}
