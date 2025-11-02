package com.bcpraha.prj.psafs.dal.dao.resource;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCiResourceDAO}
 * </p>
 * <p>
 * Description: Resource DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 10.2.2013 14:47:03
 * @version $Rev$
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
	 * @return list of documents
	 */
	List<BCcDocumentEO> getDocumentList(Date aCreateStartDate, Date aCreateEndDate, Boolean aIsTemporal, Boolean aUnusedDocuments);

}
