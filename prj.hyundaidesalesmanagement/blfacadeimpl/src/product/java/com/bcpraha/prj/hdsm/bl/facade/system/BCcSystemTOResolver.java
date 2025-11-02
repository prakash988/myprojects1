package com.bcpraha.prj.hdsm.bl.facade.system;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.system.BCiSystemTOHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.hdsm.common.to.system.BCcgdSystemMessageOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcSystemMessageUserRoleEO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcUserSystemMessageEO;

/**
 * <p>
 * Title: {@link BCcSystemTOResolver}
 * </p>
 * <p>
 * Description: System TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 25. 1. 2014 18:40:00
 */
@Service
public class BCcSystemTOResolver extends BCcCommonTOResolver implements BCiSystemTOResolver {

	@Autowired
	private BCiSystemTOHelper systemTOHelper;

	@Override
	public BCiSystemMessageOTO resolveSystemMessage(BCiSessionBenutzer aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnBenutzerRolle currentUserRole = aSessionUser.getCurrentBenutzerRole();

		List<BCcSystemMessageEO> systemMessageList = systemDAO.getSystemMessageList(aSessionUser.getCurrentMandantId(), true);
		if (systemMessageList.isEmpty()) {
			return null;
		}

		BCiSystemMessageOTO systemMessageOTO = null;

		for (BCcSystemMessageEO systemMessageEO : systemMessageList) {
			BCcUserSystemMessageEO userSystemMessageEO = systemDAO.findUserSystemMessage(
					systemMessageEO.getSystemMessageId(),
					aSessionUser.getIdBenutzer());
			if (userSystemMessageEO != null) {
				continue;
			}

			Collection<BCcSystemMessageUserRoleEO> systemMessageUserRoleCollection = systemMessageEO.getSystemMessageUserRoleCollection();
			if (!systemMessageUserRoleCollection.isEmpty()) {
				boolean found = false;
				for (BCcSystemMessageUserRoleEO systemMessageUserRoleEO : systemMessageUserRoleCollection) {
					BCcRolleEO userRoleDefinitionEO = systemMessageUserRoleEO.getUserRoleDefinition();
					if (BCsObjectUtils.objectsEqual(currentUserRole, userRoleDefinitionEO.getBenutzerRolle())) {
						found = true;
						break;
					}
				}
				if (!found) {
					continue;
				}
			}

			if (systemMessageOTO != null) {
				throw new IllegalStateException("Only one system message can be active!");
			}

			systemMessageOTO = systemTOHelper.fillSystemMessageOTO(new BCcgdSystemMessageOTO(), systemMessageEO);
		}

		return systemMessageOTO;
	}

}
