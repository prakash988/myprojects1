package com.bcpraha.prj.psafs.bl.core.extsys;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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
 * @version $Rev$
 * @date 2. 4. 2014 11:37:46
 */
@Service
public class BCcExternalSystemCoreService extends BCcCommonCoreService implements BCiExternalSystemCoreService {

	@Override
	public BCcDataId logExternalSystemOperation(
			BCcDataId aExternalSystemId,
			BCcDataId aUserId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType,
			int aRecordCount,
			BCcDataId aDocumentId) {

		if (aRecordCount < 0) {
			return null;
		}

		BCiDaoManager daoManager = getDaoManager();

		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(aExternalSystemId);
		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);
		BCcDocumentEO documentEO = aDocumentId == null ? null : resourceDAO.getDocument(aDocumentId);

		BCcExternalSystemLogEO externalSystemLogEO = new BCcExternalSystemLogEO();
		externalSystemLogEO.setExternalSystem(externalSystemEO);
		externalSystemLogEO.setOperationType(aOperationType);
		externalSystemLogEO.setPerformedAt(BCsDateTimeUtils.createCurrentDate());
		externalSystemLogEO.setPerformedBy(userEO);
		externalSystemLogEO.setDataExportType(aDataExportType);
		externalSystemLogEO.setProcessedRecordCount(aRecordCount);
		externalSystemLogEO.setDocument(documentEO);

		externalSystemLogEO = externalSystemDAO.insertExternalSystemLog(externalSystemLogEO);
		return externalSystemLogEO.getExternalSystemLogId();
	}

}
