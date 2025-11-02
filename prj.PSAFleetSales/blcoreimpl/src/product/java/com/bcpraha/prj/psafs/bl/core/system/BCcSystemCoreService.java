package com.bcpraha.prj.psafs.bl.core.system;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcSystemCoreService}
 * </p>
 * <p>
 * Description: System core service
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
 * @date 16.3.2013 21:00:27
 */
@Service
public class BCcSystemCoreService extends BCcCommonCoreService implements BCiSystemCoreService {

	@Override
	public void cleanDatabase(int aTemporaryDataMaxAge) {

		Date createEndDate = resolveCreateEndDate(aTemporaryDataMaxAge);

		cleanTemporaryDocuments(createEndDate);
	}

	/**
	 * Clean old temporary documents
	 *
	 * @param aCreateEndDate The end date filter
	 */
	private void cleanTemporaryDocuments(Date aCreateEndDate) {

		BCiDaoManager daoManager = getDaoManager();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		List<BCcDocumentEO> documentList = resourceDAO.getDocumentList(null, aCreateEndDate, null, true);
		for (BCcDocumentEO documentEO : documentList) {
			resourceDAO.deleteDocument(documentEO);
		}
	}

	/**
	 * Resolves "create" end date
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 * @return "create" end date
	 */
	private Date resolveCreateEndDate(int aTemporaryDataMaxAge) {
		Date endDate = BCsDateTimeUtils.createCurrentDate();
		endDate = BCsDateTimeUtils.add(endDate, -BCsDateTimeUtils.MILLISECONDS_PER_HOUR * aTemporaryDataMaxAge);
		return endDate;
	}

	@Override
	public BCnUserRole resolveUserRole(BCcDataId aMandantId, BCcDataId aUserId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		BCnUserRole currentUserRole = null;
		Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (BCsObjectUtils.objectsEqual(aMandantId, userRoleEO.getMandantId())) {
				currentUserRole = userRoleEO.getUserRoleDefinition().getUserRole();
				break;
			}
		}

		return currentUserRole;
	}

	@Override
	public boolean resolveUserRoleExists(BCcDataId aMandantId, BCcDataId aUserId, BCnUserRole... aUserRoles) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (!BCsObjectUtils.objectsEqual(aMandantId, userRoleEO.getMandantId())) {
				continue;
			}

			for (BCnUserRole userRole : aUserRoles) {
				if (BCsObjectUtils.objectsEqual(userRole, userRoleEO.getUserRoleDefinition().getUserRole())) {
					return true;
				}
			}
		}

		return false;
	}

}
