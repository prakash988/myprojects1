package com.bcpraha.prj.sdbp.bl.facade.resource;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.resource.BCiVirusScannerProvider;
import com.bcpraha.prj.sdbp.bl.common.resource.BCnVirusScanResultType;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcDocumentTOResolver}
 * </p>
 * <p>
 * Description: Document TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1665 $
 * @date 19.3.2013 22:07:30
 */
@Service
public class BCcDocumentTOResolver extends BCcCommonTOResolver implements BCiDocumentTOResolver {

	@Autowired
	private BCcDocumentTOHelper documentTOHelper;

	@Autowired
	private BCiVirusScannerProvider virusScannerProvider;

	@Override
	public BCiDocumentOTO getDocument(BCcDataId aDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
		BCiDocumentOTO documentOTO = documentTOHelper.fillDocumentOTO(new BCcgdDocumentOTO(), documentEO);

		return documentOTO;
	}

	@Override
	public BCcDataId uploadDocument(BCiDocumentITO aNewDocumentITO, boolean aVirusScanNeeded) {
		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		boolean isScanned = false;
		String virusScanVersion = null;
		BCnVirusScanResultType virusScanResultType = null;
		if (aVirusScanNeeded) {
			BCiVirusScannerProvider.BCiVirusScannerResult virusScannerResult = virusScannerProvider.scanData(aNewDocumentITO.getDocumentData());

			if (BCnVirusScanResultType.OK.equals(virusScannerResult.getResultType())) {
				isScanned = true;
				virusScanVersion = virusScannerResult.getVirusScanVersion();
				virusScanResultType = virusScannerResult.getResultType();
			}
			else if (BCnVirusScanResultType.INFECTED.equals(virusScannerResult.getResultType())) {
				throw localizableException(
						BCsLocalizator.getText(BCrgSDBPBundle.DOCUMENT_FACADE_INFECTEDDOCUMENT),
						BCnMessageType.ERROR);
			}
		}

		BCcDocumentEO documentEO = new BCcDocumentEO();
		documentTOHelper.handleDocumentITO(aNewDocumentITO, documentEO, isScanned, virusScanVersion, virusScanResultType);

		documentEO = resourceDAO.insertDocument(documentEO);
		return documentEO.getDocumentId();
	}
}