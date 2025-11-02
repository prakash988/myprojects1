package com.bcpraha.prj.psafs.bl.facade.resource;

import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiDataDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiImageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCigdDataDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCigdDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCigdImageOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceDataEO;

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
 * @version $Rev$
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

	/**
	 * Fills {@link BCiDataDocumentItemOTO}
	 *
	 * @param <T> document item type
	 * @param aDataDocumentBrowseViewOTO TO to fill
	 * @param aDataDocumentItemList Browse data for the "data" document
	 * @param aTotalCount total count
	 * @param aDataDocumentCreationPermissionLevel Document creation permission level
	 * @param aDataDocumentListExportPermissionLevel Document list export permission level
	 * @return Filled TO
	 */
	public <T extends BCiDataDocumentItemOTO> BCigdDataDocumentBrowseViewOTO<T> fillDataDocumentBrowseViewOTO(
			BCigdDataDocumentBrowseViewOTO<T> aDataDocumentBrowseViewOTO,
			List<T> aDataDocumentItemList,
			Long aTotalCount, BCnPermissionLevel aDataDocumentCreationPermissionLevel,
			BCnPermissionLevel aDataDocumentListExportPermissionLevel) {

		fillBaseDataList(aDataDocumentBrowseViewOTO, aDataDocumentItemList, aTotalCount);
		aDataDocumentBrowseViewOTO.setDataDocumentCreationPermissionLevel(aDataDocumentCreationPermissionLevel);
		aDataDocumentBrowseViewOTO.setDataDocumentListExportPermissionLevel(aDataDocumentListExportPermissionLevel);

		return aDataDocumentBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiDataDocumentDetailOTO}
	 *
	 * @param aDataDocumentDetailOTO TO to fill
	 * @param aDataDocumentEO Data document EO
	 * @param aDataDocumentModificationPermissionLevel Permission level
	 * @param aDataDocumentDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDataDocumentDetailOTO fillDataDocumentDetailOTO(
			BCigdDataDocumentDetailOTO aDataDocumentDetailOTO,
			BCiDataDocumentEO aDataDocumentEO,
			BCnPermissionLevel aDataDocumentModificationPermissionLevel,
			BCnPermissionLevel aDataDocumentDeletionPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> documentDescriptor = createDocumentDescriptionOTO(aDataDocumentEO.getDocument(), false);

		aDataDocumentDetailOTO.setDataDocumentId(aDataDocumentEO.getDataDocumentId());
		aDataDocumentDetailOTO.setKeyword(aDataDocumentEO.getKeyword());
		aDataDocumentDetailOTO.setDescription(aDataDocumentEO.getDescription());
		aDataDocumentDetailOTO.setDocument(documentDescriptor);
		aDataDocumentDetailOTO.setChangeTimestamp(aDataDocumentEO.getChangeTimestamp());

		aDataDocumentDetailOTO.setDataDocumentModificationPermissionLevel(aDataDocumentModificationPermissionLevel);
		aDataDocumentDetailOTO.setDataDocumentDeletionPermissionLevel(aDataDocumentDeletionPermissionLevel);

		return aDataDocumentDetailOTO;
	}

	/**
	 * Fills {@link BCiDataDocumentDetailOTO}
	 *
	 * @param aDataDocumentDetailOTO TO to fill
	 * @param aDataDocumentModificationPermissionLevel Permission level
	 * @param aDataDocumentDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdDataDocumentDetailOTO fillDataDocumentDetailOTOForNewDataDocument(
			BCigdDataDocumentDetailOTO aDataDocumentDetailOTO,
			BCnPermissionLevel aDataDocumentModificationPermissionLevel,
			BCnPermissionLevel aDataDocumentDeletionPermissionLevel) {

		aDataDocumentDetailOTO.setDataDocumentId(null);
		aDataDocumentDetailOTO.setKeyword(null);
		aDataDocumentDetailOTO.setDescription(null);
		aDataDocumentDetailOTO.setDocument(null);
		aDataDocumentDetailOTO.setChangeTimestamp(null);

		aDataDocumentDetailOTO.setDataDocumentModificationPermissionLevel(aDataDocumentModificationPermissionLevel);
		aDataDocumentDetailOTO.setDataDocumentDeletionPermissionLevel(aDataDocumentDeletionPermissionLevel);

		return aDataDocumentDetailOTO;
	}

	/**
	 * Fills {@link BCiImageOTO}
	 *
	 * @param aImageOTO TO to fill
	 * @param aImageTitle Image title
	 * @param aImageAlternativeText Image alternative text
	 * @param aDocumentEO Document EO
	 * @return Filled TO
	 */
	public BCigdImageOTO fillImageOTO(BCigdImageOTO aImageOTO, String aImageTitle, String aImageAlternativeText, BCcDocumentEO aDocumentEO) {

		byte[] imageBytes = BCsCommonDaoUtils.decodeResourceBinaryData(aDocumentEO.getResourceData());
		String imageBase64Data = Base64.encodeBase64String(imageBytes);

		aImageOTO.setImageTitle(aImageTitle);
		aImageOTO.setImageAlternativeText(aImageAlternativeText);
		aImageOTO.setImageExtension(aDocumentEO.getFileName());
		aImageOTO.setImageBase64Data(imageBase64Data);

		return aImageOTO;

	}
}
