package com.bcpraha.prj.sdsc.dal.dao.resource;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnSystemImageType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcSystemImageEO;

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

	/* Document */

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

	/* Image */

	/**
	 * Gets image
	 *
	 * @param aImageId Identifier of the image
	 * @return the image
	 */
	BCcImageEO getImage(BCcDataId aImageId);

	/**
	 * Tries to find the Image by the ImageId
	 *
	 * @param aImageId image Id
	 * @return ImageEO or null
	 */
	BCcImageEO findImage(BCcDataId aImageId);

	/**
	 * Inserts new image
	 *
	 * @param aImageEO New image EO
	 * @return new image
	 */
	BCcImageEO insertImage(BCcImageEO aImageEO);

	/**
	 * Deletes image
	 *
	 * @param aImageEO Image EO
	 */
	void deleteImage(BCcImageEO aImageEO);

	/**
	 * Inserts new responsive image
	 *
	 * @param aResponsiveImageEO New responsive image EO
	 * @return new responsive image
	 */
	BCcResponsiveImageEO insertResponsiveImage(BCcResponsiveImageEO aResponsiveImageEO);

	/**
	 * Gets list of images
	 *
	 * @param aCreateStartDate Create start date
	 * @param aCreateEndDate Create end date
	 * @param aIsTemporal Indicates whether the temporal or persistent images are resolved
	 * @param aUnusedImages Indicates whether also unused images will be resolved
	 * @return list of images
	 */
	List<BCcImageEO> getImageList(Date aCreateStartDate, Date aCreateEndDate, Boolean aIsTemporal, Boolean aUnusedImages);

	/**
	 * Gets list of system images
	 *
	 * @param aSystemImageTypes Array of the system image types
	 * @return list of system images
	 */
	List<BCcSystemImageEO> getSystemImageList(BCnSystemImageType... aSystemImageTypes);

	/**
	 * Finds system image
	 *
	 * @param aSystemImageType System image type
	 * @return system image
	 */
	BCcSystemImageEO findSystemImage(BCnSystemImageType aSystemImageType);

}
