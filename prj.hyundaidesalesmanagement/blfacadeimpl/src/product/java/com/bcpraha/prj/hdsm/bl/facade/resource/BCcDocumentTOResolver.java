package com.bcpraha.prj.hdsm.bl.facade.resource;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.hdsm.bl.core.resource.BCiDocumentTOHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.hdsm.common.to.common.BCiDataDokumentItemITO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.system.BCiDokumentDAO;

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
 * @version $Rev: 3409 $
 */
@Service
public class BCcDocumentTOResolver extends BCcCommonTOResolver implements BCiDocumentTOResolver {

	@Autowired
	private BCiDocumentTOHelper documentTOHelper;

	@Override
	public BCiDocumentOTO getDocument(Long aDocumentId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiDokumentDAO resourceDAO = daoManager.getDokumentDAO();

		BCcDokumentEO documentEO = resourceDAO.getDocument(aDocumentId);
		BCiDocumentOTO documentOTO = documentTOHelper.fillDocumentOTO(new BCcgdDocumentOTO(), documentEO);

		return documentOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public Long uploadDocument(BCiDocumentITO aNewDocumentITO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiDokumentDAO resourceDAO = daoManager.getDokumentDAO();

		BCcDokumentEO documentEO = new BCcDokumentEO();
		documentTOHelper.handleDocumentITO(aNewDocumentITO, documentEO);

		Long idDokument = resourceDAO.insertDocument(documentEO);
		return idDokument;
	}

	@Override
	public <DataEO extends BCcCommonPersistentEO, DataDocumentEO extends BCiDataDocumentEO> void updateDataDocuments(
			DataEO aDataEO,
			List<BCiDataDokumentItemITO> aDataDocumentList,
			BCiUpdateDataDocumentCommand<DataEO, DataDocumentEO> aUpdateDataDocumentCommand,
			boolean aUpdateDataDocumentCollection) {

		if (aDataDocumentList == null) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiDokumentDAO resourceDAO = daoManager.getDokumentDAO();

		Collection<DataDocumentEO> dataDocumentCollection = aUpdateDataDocumentCommand.getDataDocumentCollection(aDataEO);

		int lastSortOrder = 0;
		Map<Long, DataDocumentEO> dataDocumentMap = new HashMap<>();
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
		for (BCiDataDokumentItemITO dataDocumentItemITO : aDataDocumentList) {
			Long dataDocumentId = dataDocumentItemITO.getDataIdDokument();
			lastSortOrder++;

			Long documentId = dataDocumentItemITO.getIdDokument();
			BCcDokumentEO documentEO;
			if (documentId == null) {
				documentEO = null;
			}
			else {
				documentEO = resourceDAO.getDocument(documentId);
				documentEO.setIstTemporal(false);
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
