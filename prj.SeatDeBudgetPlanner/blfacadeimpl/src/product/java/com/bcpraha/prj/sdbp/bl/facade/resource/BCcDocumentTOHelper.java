package com.bcpraha.prj.sdbp.bl.facade.resource;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.resource.BCnVirusScanResultType;
import com.bcpraha.prj.sdbp.bl.common.to.resource.BCiDataDocumentItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCiDataDocumentDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCigdDataDocumentBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCigdDataDocumentDetailOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiDataDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcResourceDataEO;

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
	 * @param aScanned scanned
	 * @param aVirusScanVersion virus scan version
	 * @param aVirusScanResultType virus scan result type
	 */
	public void handleDocumentITO(
			BCiDocumentITO aNewDocumentITO,
			BCcDocumentEO aNewDocumentEO,
			boolean aScanned,
			String aVirusScanVersion,
			BCnVirusScanResultType aVirusScanResultType) {

		BCcResourceDataEO resourceDataEO = new BCcResourceDataEO();
		BCsCommonDaoUtils.encodeBinaryData(resourceDataEO, aNewDocumentITO.getDocumentData());

		aNewDocumentEO.setDocumentName(aNewDocumentITO.getDocumentName());
		aNewDocumentEO.setFileName(aNewDocumentITO.getDocumentExtension());
		aNewDocumentEO.setResourceData(resourceDataEO);
		aNewDocumentEO.setTemporal(aNewDocumentITO.isTemporary());
		aNewDocumentEO.setScanned(aScanned);
		aNewDocumentEO.setVirusScanVersion(aVirusScanVersion);
		aNewDocumentEO.setVirusScanResult(aVirusScanResultType);
	}

	/**
	 * Fills {@link BCiDataDocumentItemOTO}
	 *
	 * @param aDataDocumentBrowseViewOTO TO to fill
	 * @param aData data
	 * @param aTotalCount total count
	 * @param aDataDocumentCreationPermissionLevel Document creation permission level
	 * @param aDataDocumentListExportPermissionLevel Document list export permission level
	 * @param <T> document item type
	 * @return Filled TO
	 */
	public <T extends BCiDataDocumentItemOTO> BCigdDataDocumentBrowseViewOTO<T> fillDataDocumentBrowseViewOTO(
			BCigdDataDocumentBrowseViewOTO<T> aDataDocumentBrowseViewOTO,
			List<T> aData,
			Long aTotalCount,
			BCnPermissionLevel aDataDocumentCreationPermissionLevel,
			BCnPermissionLevel aDataDocumentListExportPermissionLevel) {

		aDataDocumentBrowseViewOTO.setData(aData);
		aDataDocumentBrowseViewOTO.setTotalCount(aTotalCount);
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

		BCiKeyValueOTO<BCcDataId, String> documentDescriptor = createDocumentDescriptionOTO(aDataDocumentEO.getDocument());

		aDataDocumentDetailOTO.setDataDocumentId(aDataDocumentEO.getDataDocumentId());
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
		aDataDocumentDetailOTO.setDescription(null);
		aDataDocumentDetailOTO.setDocument(null);
		aDataDocumentDetailOTO.setChangeTimestamp(null);

		aDataDocumentDetailOTO.setDataDocumentModificationPermissionLevel(aDataDocumentModificationPermissionLevel);
		aDataDocumentDetailOTO.setDataDocumentDeletionPermissionLevel(aDataDocumentDeletionPermissionLevel);

		return aDataDocumentDetailOTO;
	}

}
