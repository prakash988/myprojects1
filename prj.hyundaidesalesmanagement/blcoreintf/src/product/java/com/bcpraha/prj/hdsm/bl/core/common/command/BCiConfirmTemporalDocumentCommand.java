/**
 * 
 */
package com.bcpraha.prj.hdsm.bl.core.common.command;

import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCiConfirmTemporalDocumentCommand}
 * </p>
 * <p>
 * Description: Command object for temporal documents confirmation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.krcmar
 * @date 7. 10. 2014 15:06:18
 * @version $Rev: 9358 $
 */
public interface BCiConfirmTemporalDocumentCommand {

	/**
	 * @param aIdDokument document identifier
	 * @param aCheckTemporalFlag <code>true</code> if the flag {@link BCcDokumentEO#getIstTemporal()}
	 *        should be checked against <code>true</code>. If so and the document is not temporal then
	 *        the exception is thrown.
	 * @return entity of the confirmed document or <code>null</code> if the parameter aIdDokument is
	 *         empty
	 */
	BCcDokumentEO getConfirmedTemporalDocument(final Long aIdDokument, final Boolean aCheckTemporalFlag);
}
