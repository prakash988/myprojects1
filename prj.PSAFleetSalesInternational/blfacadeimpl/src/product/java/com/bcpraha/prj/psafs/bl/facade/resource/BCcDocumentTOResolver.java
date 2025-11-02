package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataDocumentItemITO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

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
 * @version $Rev$
 * @date 19.3.2013 22:07:30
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

	@Override
	public void updateDocument(BCcDataId aDocumentId, BCiDocumentITO aDocumentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);
		documentTOHelper.handleDocumentITO(aDocumentITO, documentEO);
	}

	@Override
	public <DataEO extends BCcCommonPersistentEO, DataDocumentEO extends BCiDataDocumentEO> void updateDataDocuments(
			DataEO aDataEO,
			List<BCiDataDocumentItemITO> aDataDocumentList,
			BCiUpdateDataDocumentCommand<DataEO, DataDocumentEO> aUpdateDataDocumentCommand,
			boolean aUpdateDataDocumentCollection) {

		if (aDataDocumentList == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		Collection<DataDocumentEO> dataDocumentCollection = aUpdateDataDocumentCommand.getDataDocumentCollection(aDataEO);

		int lastSortOrder = 0;
		Map<BCcDataId, DataDocumentEO> dataDocumentMap = new HashMap<>();
		for (DataDocumentEO dataDocumentEO : dataDocumentCollection) {
			dataDocumentMap.put(dataDocumentEO.getDataDocumentId(), dataDocumentEO);
			Integer sortOrder = dataDocumentEO.getSortOrder();
			if (sortOrder > lastSortOrder) {
				lastSortOrder = sortOrder;
			}
		}
		if (aUpdateDataDocumentCollection) {
			dataDocumentCollection.clear();
		}

		/* Insert or update data documents */
		for (BCiDataDocumentItemITO dataDocumentItemITO : aDataDocumentList) {
			BCcDataId dataDocumentId = dataDocumentItemITO.getDataDocumentId();
			lastSortOrder++;

			BCcDataId documentId = dataDocumentItemITO.getDocumentId();
			BCcDocumentEO documentEO;
			if (documentId == null) {
				documentEO = null;
			}
			else {
				documentEO = resourceDAO.getDocument(documentId);
				documentEO.setTemporal(false);
			}

			DataDocumentEO dataDocumentEO;
			if (dataDocumentId == null) {
				dataDocumentEO = aUpdateDataDocumentCommand.createDataDocumentEO(aDataEO);
			}
			else {
				dataDocumentEO = dataDocumentMap.remove(dataDocumentId);
				if (dataDocumentEO == null) {
					throw new BCxDataNotFoundException("The contact document [" + dataDocumentId + "] was not found!");
				}
			}
			aUpdateDataDocumentCommand.fillDataDocumentEO(dataDocumentEO, documentEO, dataDocumentItemITO, lastSortOrder);

			if (dataDocumentId == null) {
				dataDocumentEO = aUpdateDataDocumentCommand.insertDataDocumentEO(dataDocumentEO);
			}

			if (aUpdateDataDocumentCollection) {
				dataDocumentCollection.add(dataDocumentEO);
			}
		}

		/* Delete unused contact documents */
		for (DataDocumentEO dataDocumentEO : dataDocumentMap.values()) {
			aUpdateDataDocumentCommand.deleteDataDocumentEO(dataDocumentEO);
		}
	}

}
