package com.bcpraha.prj.sdbp.dal.dao.resource;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.to.resource.BCiDocumentReferenceItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCiResourceDAO}
 * </p>
 * <p>
 * Description: Resource DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 630 $
 * @date 16.2.2016 21:35:03
 */
public interface BCiResourceDAO extends BCiCommonDAO {

	/**
	 * Gets document
	 *
	 * @param aDocumentId Identifier of the document
	 * @return document
	 */
	BCcDocumentEO getDocument(BCcDataId aDocumentId);

	/**
	 * Inserts new document
	 *
	 * @param aDocumentEO New document EO
	 * @return new document
	 */
	BCcDocumentEO insertDocument(BCcDocumentEO aDocumentEO);

	/**
	 * Deletes document
	 *
	 * @param aDocumentEO Document EO
	 */
	void deleteDocument(BCcDocumentEO aDocumentEO);

	/**
	 * Gets list of documents
	 *
	 * @param aCreateStartDate Create start date
	 * @param aCreateEndDate Create end date
	 * @param aIsTemporal Indicates whether the temporal or persistent documents are resolved
	 * @param aUnusedDocuments Indicates whether also unused documents will be resolved
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return list of documents
	 */
	List<BCcDocumentEO> getDocumentList(
			Date aCreateStartDate,
			Date aCreateEndDate,
			Boolean aIsTemporal,
			Boolean aUnusedDocuments,
			Integer aStartIndex,
			Integer aRecordCount);

	/**
	 * Get list of document reference
	 *
	 * @param aDocumentId Identifier of the document
	 * @return document reference list
	 */
	List<BCiDocumentReferenceItemOTO> getDocumentReferenceItemList(BCcDataId aDocumentId);
}
