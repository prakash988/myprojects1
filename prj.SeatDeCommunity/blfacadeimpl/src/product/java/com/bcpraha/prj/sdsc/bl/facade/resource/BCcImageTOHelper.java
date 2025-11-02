package com.bcpraha.prj.sdsc.bl.facade.resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;

/**
 * <p>
 * Title: {@link BCcImageTOHelper}
 * </p>
 * <p>
 * Description: Image TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1502 $
 * @date 19.10.2016 16:15:50
 */
@Service
public class BCcImageTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiDocumentOTO}
	 *
	 * @param aImageOTO OTO to fill
	 * @param aResponsiveImageEO Responsive image data
	 * @return Filled OTO
	 */
	public BCigdDocumentOTO fillDocumentOTO(BCigdDocumentOTO aImageOTO, BCcResponsiveImageEO aResponsiveImageEO) {

		BCcImageEO imageEO = aResponsiveImageEO.getImage();

		byte[] documentBytes = BCsCommonDaoUtils.decodeResourceBinaryData(aResponsiveImageEO.getResourceData());

		String fullFileName = imageEO.getFileName();
		String fileName = BCsFileUtils.getFileName(fullFileName);
		String extension = BCsFileUtils.getFileExtension(fullFileName);

		aImageOTO.setDocumentName(fileName);
		aImageOTO.setDocumentExtension(StringUtils.isEmpty(extension) ? fileName : extension);
		aImageOTO.setDocumentData(documentBytes);

		return aImageOTO;
	}

	/**
	 * Fills {@link BCiDocumentOTO}
	 *
	 * @param aImageOTO OTO to fill
	 * @param aImageName document name
	 * @param aImageExtension document extension
	 * @param aImageData document data
	 * @return Filled TO
	 */
	public BCigdDocumentOTO fillDocumentOTO(
			BCigdDocumentOTO aImageOTO,
			String aImageName,
			String aImageExtension,
			byte[] aImageData) {

		aImageOTO.setDocumentName(aImageName);
		aImageOTO.setDocumentExtension(aImageExtension);
		aImageOTO.setDocumentData(aImageData);

		return aImageOTO;
	}

	/**
	 * Handles the responsive image
	 *
	 * @param aNewResponsiveImageEO Stored data
	 * @param aImageType the image type
	 * @param aImageData the image data (byte array)
	 * @param aImageWidth the image width
	 * @param aImageHeight the image height
	 */
	public void handleResponsiveImage(
			BCcResponsiveImageEO aNewResponsiveImageEO,
			BCnImageType aImageType,
			byte[] aImageData,
			Integer aImageWidth,
			Integer aImageHeight) {

		BCcResourceDataEO resourceDataEO = new BCcResourceDataEO();
		BCsCommonDaoUtils.encodeBinaryData(resourceDataEO, aImageData);

		aNewResponsiveImageEO.setImageType(aImageType);
		aNewResponsiveImageEO.setWidth(aImageWidth);
		aNewResponsiveImageEO.setHeight(aImageHeight);
		aNewResponsiveImageEO.setResourceData(resourceDataEO);
	}

}
