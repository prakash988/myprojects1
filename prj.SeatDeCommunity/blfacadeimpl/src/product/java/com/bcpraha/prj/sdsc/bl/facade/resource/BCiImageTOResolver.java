package com.bcpraha.prj.sdsc.bl.facade.resource;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;

/**
 * <p>
 * Title: {@link BCiImageTOResolver}
 * </p>
 * <p>
 * Description: Image TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 19.10.2016 16:28:41
 */
public interface BCiImageTOResolver {

	/**
	 * Gets the image
	 *
	 * @param aImageId Identifier of the document
	 * @param aImageType the image type
	 * @return the image
	 */
	BCiDocumentOTO getImage(BCcDataId aImageId, BCnImageType aImageType);

	/**
	 * Uploads new image
	 *
	 * @param aSessionUser the session user
	 * @param aNewImageITO Image data
	 * @param aImageCropDataITO Image crop data
	 * @param aImageTypes Required image types. If <code>null</code> or empty, all image types will be
	 * 		generated
	 * @return the uploaded image (EO)
	 */
	BCcImageEO uploadImage(
			BCiSessionUser aSessionUser,
			BCiDocumentITO aNewImageITO,
			BCiImageCropDataITO aImageCropDataITO,
			BCnImageType... aImageTypes);

	/**
	 * Uploads new image
	 *
	 * @param aBase64ImageData Base64 string data
	 * @param aImageName the image name
	 * @param aImageTypes Required image types. If <code>null</code> or empty, all image types will be
	 * 		generated
	 * @return the uploaded image (EO)
	 */
	BCcImageEO uploadBase64Image(
			String aBase64ImageData,
			String aImageName,
			BCnImageType... aImageTypes);

	/**
	 * Creates thumbnail
	 *
	 * @param aSessionUser the session user
	 * @param aImageEO the image EO
	 * @return the thumbnail image
	 */
	BCcImageEO createThumbnail(BCiSessionUser aSessionUser, BCcImageEO aImageEO);

}
