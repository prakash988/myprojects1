package com.bcpraha.prj.hdsm.bl.core.system;

import static com.bcpraha.common.util.common.BCsExceptionFactory.illegalStateException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.core.BCcAbstractCommonCore;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.core.common.command.BCiConfirmTemporalDocumentCommand;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.common.to.system.BCiDokumentInfoITO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.system.BCiDokumentDAO;

/**
 * <p>
 * Title: {@link BCcDocumentCore}
 * </p>
 * <p>
 * Description: Implementation of the document core object
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.krcmar
 * @version $Rev$
 * @date 17.12.2010 13:41:05
 */
@Service
public class BCcDocumentCore extends BCcAbstractCommonCore implements BCiDocumentCore {

	@Autowired
	private BCiDokumentDAO documentDao;

	@Autowired
	private BCiSession session;

	@Override
	public Long insertTemporalDocument(final BCiDokumentInfoITO aDocument) {
		return this.documentDao.insertTemporalDocument(aDocument);
	}

	@Override
	public BCcDokumentEO getDocument(final Long aDocumentId) {
		return this.documentDao.getDocument(aDocumentId);
	}

	@Override
	public BCcDokumentEO confirmTemporalDocumentOfActualUser(final Long aDocumentId, final Boolean aCheckTemporalFlag) {
		BCcDokumentEO documentEO = this.documentDao.getDocument(aDocumentId);

		boolean temporal = aCheckTemporalFlag ? documentEO.getIstTemporal() : true;

		if (!temporal || !documentEO.getCreateUserId().equals(this.session.getSessionBenutzer().getIdBenutzer())) {

			String developerMassage = "Temporal: " + documentEO.getIstTemporal() + ", documentEO.getSystem().getCreateUserId() = "
					+ documentEO.getCreateUserId();
			throw localizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.SYSTEM_CLASS_DOCUMENT_TEMPORARYFILENOTFOUND),
					illegalStateException(developerMassage, null));
		}
		documentEO.setIstTemporal(false);
		return documentEO;
	}

	@Override
	public void updateDocument(final BCcDokumentEO aDocument) {
		this.documentDao.updateDocument(aDocument);
	}

	@Override
	public Long insertDocument(final BCiDocumentITO aDocumentITO) {
		return this.documentDao.insertDocument(aDocumentITO);
	}

	@Override
	public Long insertDocument(final BCcDokumentEO aDocumentEntity) {
		return this.documentDao.insertDocument(aDocumentEntity);
	}

	@Override
	public BCiDocumentOTO resolveDocumentOto(final BCcDokumentEO aDocumentEntity) {
		if (aDocumentEntity == null) {
			return null;
		}

		// replace all white spaces by underscore character
		String dokName = aDocumentEntity.getDokName();
		if (dokName != null) {
			dokName = dokName.replaceAll("\\s", "_");
		}

		BCigdDocumentOTO result = new BCcgdDocumentOTO();
		result.setDocumentData(aDocumentEntity.getDokDatei());
		result.setDocumentExtension(aDocumentEntity.getErweiterung());
		result.setDocumentName(dokName);

		return result;
	}

	@Override
	public BCcDokumentEO getTemporalDocumentEntity(final Long aIdDokument) {
		BCcDokumentEO document = this.getDocument(aIdDokument);

		if (!document.getIstTemporal() || !document.getCreateUserId().equals(this.session.getSessionBenutzer().getIdBenutzer())) {
			String developerMessage = "Temporal: " + document.getIstTemporal() + ", documentEO.getSystem().getCreateUserId() = "
					+ document.getCreateUserId();
			throw localizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.SYSTEM_CLASS_DOCUMENT_TEMPORARYFILENOTFOUND),
					illegalStateException(developerMessage, null));
		}

		return document;
	}

	@Override
	public BCiDocumentOTO getTemporalDocument(final Long aDocumentId) {
		return this.resolveDocumentOto(getTemporalDocumentEntity(aDocumentId));
	}

	@Override
	public BCiDocumentOTO getTemporalDocumentOrNull(final Long aIdDokument) {
		BCcDokumentEO document = this.getDocument(aIdDokument);

		if ((document.getIstTemporal() && this.session.getSessionBenutzer().getIdBenutzer().equals(document.getCreateUserId()))) {
			return this.resolveDocumentOto(document);
		}
		else {
			return null;
		}
	}

	@Override
	public BCiConfirmTemporalDocumentCommand getTemporalDocHandlingCommand() {
		return new BCiConfirmTemporalDocumentCommand() {

			@Override
			public BCcDokumentEO getConfirmedTemporalDocument(final Long aIdDokument, final Boolean aCheckTemporalFlag) {
				if (aIdDokument == null) {
					return null;
				}

				return confirmTemporalDocumentOfActualUser(aIdDokument, aCheckTemporalFlag);
			}
		};
	}
}
