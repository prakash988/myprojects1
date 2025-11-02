package com.bcpraha.prj.psafs.dal.dao.resource;

import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiDocumentReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiResourceKeyReferenceItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcLocalizedValueEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceBundleEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;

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
 * @version $Rev$
 * @date 10.2.2013 14:47:03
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
	 * @param aStartIndex Start index
	 * @param aRecordCount Record count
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

	/* Resource bundle */

	/**
	 * @return dynamic data resource bundle
	 */
	BCcResourceBundleEO getDynamicDataResourceBundle();

	/* Resource key */

	/**
	 * Gets resource key
	 *
	 * @param aResourceKeyId the resource key id
	 * @param aLockMode lock mode
	 * @return resource key
	 */
	BCcResourceKeyEO getResourceKey(BCcDataId aResourceKeyId, LockMode aLockMode);

	/**
	 * Inserts resource key
	 *
	 * @param aResourceKeyEO EO to insert
	 * @return inserted EO
	 */
	BCcResourceKeyEO insertResourceKey(BCcResourceKeyEO aResourceKeyEO);

	/**
	 * Gets reference list
	 *
	 * @param aResourceKeyId resource key id
	 * @return reference list
	 */
	List<BCiResourceKeyReferenceItemOTO> getResourceKeyReferenceItemList(BCcDataId aResourceKeyId);

	/* Localized value */

	/**
	 * Finds localized value
	 *
	 * @param aResourceKeyId the resource key id
	 * @param aLocaleId the locale id
	 * @return localized value
	 */
	BCcLocalizedValueEO findLocalizedValue(BCcDataId aResourceKeyId, BCcDataId aLocaleId);

	/**
	 * Inserts localized value
	 *
	 * @param aLocalizedValueEO EO to insert
	 * @return inserted EO
	 */
	BCcLocalizedValueEO insertLocalizedValue(BCcLocalizedValueEO aLocalizedValueEO);

	/**
	 * Deletes localized value
	 *
	 * @param aLocalizedValueEO EO to delete
	 */
	void deleteLocalizedValue(BCcLocalizedValueEO aLocalizedValueEO);

}
