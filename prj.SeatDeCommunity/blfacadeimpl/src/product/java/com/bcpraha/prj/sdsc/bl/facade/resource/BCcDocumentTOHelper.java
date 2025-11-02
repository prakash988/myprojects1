package com.bcpraha.prj.sdsc.bl.facade.resource;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResourceDataEO;

/**
 * <p>
 * Title: {@link BCcDocumentTOHelper}
 * </p>
 * <p>
 * Description: Document TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1502 $
 * @date 7.2.2013 14:28:50
 */
@Service
public class BCcDocumentTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiDocumentOTO}
	 *
	 * @param aDocumentOTO TO to fill
	 * @param aDocumentEO Document data
	 * @return Filled TO
	 */
	public BCigdDocumentOTO fillDocumentOTO(BCigdDocumentOTO aDocumentOTO, BCcDocumentEO aDocumentEO) {

		byte[] documentBytes = BCsCommonDaoUtils.decodeResourceBinaryData(aDocumentEO.getResourceData());

		aDocumentOTO.setDocumentName(aDocumentEO.getDocumentName());
		aDocumentOTO.setDocumentExtension(aDocumentEO.getFileName());
		aDocumentOTO.setDocumentData(documentBytes);

		return aDocumentOTO;
	}

	/**
	 * Fills {@link BCiDocumentOTO}
	 *
	 * @param aDocumentOTO TO to fill
	 * @param aDocumentName document name
	 * @param aDocumentExtension document extension
	 * @param aDocumentData document data
	 * @return Filled TO
	 */
	public BCigdDocumentOTO fillDocumentOTO(
			BCigdDocumentOTO aDocumentOTO,
			String aDocumentName,
			String aDocumentExtension,
			byte[] aDocumentData) {

		aDocumentOTO.setDocumentName(aDocumentName);
		aDocumentOTO.setDocumentExtension(aDocumentExtension);
		aDocumentOTO.setDocumentData(aDocumentData);

		return aDocumentOTO;

	}

	/**
	 * Handles {@link BCiDocumentITO}
	 *
	 * @param aNewDocumentITO Data to store
	 * @param aNewDocumentEO Stored data
	 */
	public void handleDocumentITO(BCiDocumentITO aNewDocumentITO, BCcDocumentEO aNewDocumentEO) {

		byte[] resourceBytes = aNewDocumentITO.getDocumentData();

		BCcResourceDataEO resourceDataEO = new BCcResourceDataEO();
		BCsCommonDaoUtils.encodeBinaryData(resourceDataEO, resourceBytes);

		aNewDocumentEO.setDocumentName(aNewDocumentITO.getDocumentName());
		aNewDocumentEO.setFileName(aNewDocumentITO.getDocumentExtension());
		aNewDocumentEO.setResourceData(resourceDataEO);
		aNewDocumentEO.setTemporal(aNewDocumentITO.isTemporary());
	}

}
