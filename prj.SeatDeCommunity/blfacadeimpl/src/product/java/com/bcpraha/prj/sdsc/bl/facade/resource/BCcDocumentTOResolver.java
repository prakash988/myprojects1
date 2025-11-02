package com.bcpraha.prj.sdsc.bl.facade.resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;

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
 * @date 19.3.2013 22:07:30
 * @version $Rev: 1665 $
 */
@Service
public class BCcDocumentTOResolver extends BCcCommonTOResolver implements BCiDocumentTOResolver {

	@Autowired
	private BCcDocumentTOHelper documentTOHelper;

	@Override
	public BCiDocumentOTO getDocument(BCcDataId aDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
		BCiDocumentOTO documentOTO = documentTOHelper.fillDocumentOTO(new BCcgdDocumentOTO(), documentEO);

		return documentOTO;
	}

	@Override
	public BCcDataId uploadDocument(BCiDocumentITO aNewDocumentITO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDocumentEO documentEO = new BCcDocumentEO();
		documentTOHelper.handleDocumentITO(aNewDocumentITO, documentEO);

		documentEO = resourceDAO.insertDocument(documentEO);
		return documentEO.getDocumentId();
	}
}
