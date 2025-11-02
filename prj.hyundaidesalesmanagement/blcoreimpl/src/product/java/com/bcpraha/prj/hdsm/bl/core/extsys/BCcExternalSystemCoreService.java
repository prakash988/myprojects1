package com.bcpraha.prj.hdsm.bl.core.extsys;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonCoreService;

/**
 * <p>
 * Title: {@link BCcExternalSystemCoreService}
 * </p>
 * <p>
 * Description: External system core service implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 2. 4. 2014 11:37:46
 * @version $Rev$
 */
@Service
public class BCcExternalSystemCoreService extends BCcCommonCoreService implements BCiExternalSystemCoreService {

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public Long logExternalSystemOperation(
			Long aExternalSystemId,
			Long aUserId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType,
			int aRecordCount,
			Long aDocumentId) {
		return null;
//
//		if (aRecordCount < 0) {
//			return null;
//		}
//
//		BCiDaoManager daoManager = getDaoManager();
//
//		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
//		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
//		BCiDokumentDAO resourceDAO = daoManager.getDokumentDAO();
//
//		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(aExternalSystemId);
//		BCcBenutzerEO userEO = systemDAO.getBenutzer(aUserId, LockMode.NONE);
//		BCcDokumentEO documentEO = aDocumentId == null ? null : resourceDAO.getDokument(aDocumentId);
//
//		BCcExternalSystemLogEO externalSystemLogEO = new BCcExternalSystemLogEO();
//		externalSystemLogEO.setExternalSystem(externalSystemEO);
//		externalSystemLogEO.setOperationType(aOperationType);
//		externalSystemLogEO.setPerformedAt(BCsDateTimeUtils.createCurrentDate());
//		externalSystemLogEO.setPerformedBy(userEO);
//		externalSystemLogEO.setProcessedRecordCount(aRecordCount);
//		externalSystemLogEO.setDocument(documentEO);
//
//		externalSystemLogEO = externalSystemDAO.insertExternalSystemLog(externalSystemLogEO);
//		return externalSystemLogEO.getExternalSystemLogId();
	}

}
