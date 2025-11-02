package com.bcpraha.prj.hdsm.bl.core.system;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.prj.hdsm.bl.core.common.command.BCiConfirmTemporalDocumentCommand;
import com.bcpraha.prj.hdsm.common.to.system.BCiDokumentInfoITO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCiDocumentCore}
 * </p>
 * <p>
 * Description: Document core interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev: 9358 $
 * @date 17.12.2010 13:38:24
 */
public interface BCiDocumentCore {

	/**
	 * Insert document - this temporary adds the document into the table
	 * DOKUMENT and signs it as TEMPORAL.
	 *
	 * @param aDocument document to be inserted
	 * @return Id of newly created document
	 */
	Long insertTemporalDocument(BCiDokumentInfoITO aDocument);

	/**
	 * @param aDocumentId the document ID
	 * @return entity object with required document
	 */
	BCcDokumentEO getDocument(Long aDocumentId);

	/**
	 * @param aDocumentId the document ID
	 * @param aCheckTemporalFlag <code>true</code> if the flag {@link BCcDokumentEO#getIstTemporal()}
	 * 		should be checked against <code>true</code>. If so and the document is not temporal then
	 * 		the exception is thrown.
	 * @return entity object with required temporal document. If the document is not temporal or does
	 * 		not belong to the actual user the method throws an exception. The returned document is
	 * 		automatically flagged as <code>istTemporal = false</code>.
	 */
	BCcDokumentEO confirmTemporalDocumentOfActualUser(Long aDocumentId, Boolean aCheckTemporalFlag);

	/**
	 * Update document
	 *
	 * @param aDocument document to be updated
	 */
	void updateDocument(BCcDokumentEO aDocument);

	/**
	 * Save new document.
	 *
	 * @param aDocumentITO Data of new document.
	 * @return ID of new document.
	 */
	Long insertDocument(BCiDocumentITO aDocumentITO);

	/**
	 * Save new document.
	 *
	 * @param aDocumentEntity document entity
	 * @return ID of new document.
	 */
	Long insertDocument(BCcDokumentEO aDocumentEntity);

	/**
	 * @param aDocumentEntity document entity
	 * @return initialized {@link BCiDocumentOTO}
	 */
	BCiDocumentOTO resolveDocumentOto(BCcDokumentEO aDocumentEntity);

	/**
	 * @param aIdDokument Database ID of document.
	 * @return temporal document EO of the actual user with the ID given by the parameter
	 */
	BCcDokumentEO getTemporalDocumentEntity(Long aIdDokument);

	/**
	 *
	 * @param aIdDokument Database ID of document.
	 * @return temporal document TO of the actual user
	 */
	BCiDocumentOTO getTemporalDocument(Long aIdDokument);

	/**
	 * It tries to find a temporal document of the actual user. If it doesn't find it returns null.
	 *
	 * @param aIdDokument ID of the temporal document
	 * @return temporal document TO of the actual user
	 */
	BCiDocumentOTO getTemporalDocumentOrNull(Long aIdDokument);

	/**
	 * @return temporal document TO of the actual user. It calls
	 * 		{@link BCiDocumentCore#confirmTemporalDocumentOfActualUser(Long, Boolean)} internally.
	 */
	BCiConfirmTemporalDocumentCommand getTemporalDocHandlingCommand();
}
