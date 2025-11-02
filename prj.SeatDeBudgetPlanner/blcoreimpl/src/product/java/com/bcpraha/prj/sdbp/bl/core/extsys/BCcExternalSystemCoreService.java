package com.bcpraha.prj.sdbp.bl.core.extsys;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemCoreService}
 * </p>
 * <p>
 * Description: External system core service implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 7:24 AM
 */
@Service
public class BCcExternalSystemCoreService extends BCcCommonCoreService implements BCiExternalSystemCoreService {

	@Override
	public BCcDataId logExternalSystemOperation(
			BCcDataId aExternalSystemId,
			BCcDataId aUserId,
			BCnExternalSystemOperationType aOperationType,
			String aOperationResult,
			BCcDataId aDocumentId) {

		BCiDaoManager daoManager = getDaoManager();

		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(aExternalSystemId);

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		BCcDocumentEO documentEO = aDocumentId == null ? null : resourceDAO.getDocument(aDocumentId);
		if (documentEO != null) {
			documentEO.setTemporal(false);
		}

		BCcExternalSystemLogEO externalSystemLogEO = new BCcExternalSystemLogEO();
		externalSystemLogEO.setExternalSystem(externalSystemEO);
		externalSystemLogEO.setOperationType(aOperationType);
		externalSystemLogEO.setOperationResult(aOperationResult);
		externalSystemLogEO.setPerformedAt(BCsDateTimeUtils.createCurrentDate());
		externalSystemLogEO.setPerformedBy(userEO);
		externalSystemLogEO.setDocument(documentEO);

		externalSystemLogEO = externalSystemDAO.insertExternalSystemLog(externalSystemLogEO);
		return externalSystemLogEO.getExternalSystemLogId();
	}

	@Override
	public void updateExternalSystemLog(BCcDataId aExternalSystemLogId, String aOperationResult, String aOperationUserFriendlyResult) {

		BCcExternalSystemLogEO externalSystemLog = getDaoManager().getExternalSystemDAO().getExternalSystemLog(
				aExternalSystemLogId,
				LockMode.PESSIMISTIC_WRITE);
		externalSystemLog.setOperationResult(aOperationResult);
		externalSystemLog.setOperationUserFriendlyResult(aOperationUserFriendlyResult);
	}

	@Override
	public Long countProcessedCars(BCcDataId aExternalSystemLogId) {

		Long count = getDaoManager().getCarDAO().countExternalCarLogs(aExternalSystemLogId);

		return count;
	}

}
