package com.bcpraha.prj.hdsm.bl.core.resource;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCcDocumentTOHelper}
 * </p>
 * <p>
 * Description: Document TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 3127 $
 * @date 7.2.2013 14:28:50
 */
@Service
public class BCcDocumentTOHelper extends BCcCommonTOHelper implements BCiDocumentTOHelper {

	@Override
	public BCigdDocumentOTO fillDocumentOTO(BCigdDocumentOTO aDocumentOTO, BCcDokumentEO aDocumentEO) {

		aDocumentOTO.setDocumentName(aDocumentEO.getDokName());
		aDocumentOTO.setDocumentExtension(aDocumentEO.getErweiterung());
		aDocumentOTO.setDocumentData(aDocumentEO.getDokDatei());

		return aDocumentOTO;
	}

	@Override
	public void handleDocumentITO(BCiDocumentITO aNewDocumentITO, BCcDokumentEO aNewDokumentEO) {

		byte[] resourceBytes = aNewDocumentITO.getDocumentData();
		BCsCommonDaoUtils.encodeBinaryData(aNewDokumentEO, resourceBytes);

		aNewDokumentEO.setDokName(aNewDocumentITO.getDocumentName());
		aNewDokumentEO.setIstTemporal(aNewDocumentITO.isTemporary());
		aNewDokumentEO.setDokDatum(aNewDocumentITO.getCreateDate());
		aNewDokumentEO.setDokDatei(aNewDocumentITO.getDocumentData());
		aNewDokumentEO.setErweiterung(aNewDocumentITO.getDocumentExtension());

	}

}
