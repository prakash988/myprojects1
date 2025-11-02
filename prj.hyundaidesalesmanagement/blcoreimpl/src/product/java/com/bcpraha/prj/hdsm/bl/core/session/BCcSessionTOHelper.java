package com.bcpraha.prj.hdsm.bl.core.session;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerManualType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerActionPermissionsOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerLoginPossibilityOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerManualInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCigdBenutzerActionPermissionsOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCigdBenutzerLoginPossibilityOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCigdBenutzerManualInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCigdBenutzerSessionInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCigdPortletInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCnPortletType;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerRolleEO;

/**
 * <p>
 * Title: {@link BCcSessionTOHelper}
 * </p>
 * <p>
 * Description: Session TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 3678 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcSessionTOHelper extends BCcCommonTOHelper implements BCiSessionTOHelper {

	@Override
	public BCigdBenutzerLoginPossibilityOTO fillUserLoginPossibilityOTO(
			BCigdBenutzerLoginPossibilityOTO aUserLoginPossibilityOTO,
			BCcBenutzerRolleEO aUserRoleEO,
			BCnMandant aMandant) {

		aUserLoginPossibilityOTO.setBenutzerRolle(aUserRoleEO.getBenutzerRolle().getBenutzerRolle());
		aUserLoginPossibilityOTO.setMandant(aMandant);

		return aUserLoginPossibilityOTO;
	}

	@Override
	public BCigdBenutzerSessionInfoOTO fillUserSessionInfoOTO(
			BCigdBenutzerSessionInfoOTO aUserSessionInfoOTO,
			Long aUserId,
			Long aHaendlerId,
			String aDisplayName,
			BCnBenutzerRolle aUserRole,
			BCnMandant aMandant,
			BCiBenutzerLoginPossibilityOTO[] aAvailableUserLoginPossibility,
			BCiPortletInfoOTO[][] aPortletLayout,
			List<BCiBenutzerManualInfoOTO> aUserManualList,
			BCiSystemMessageOTO aSystemMessageOTO,
			BCnPermissionLevel aChangeUserLoginPossibilityPermission,
			BCiBenutzerActionPermissionsOTO aUserActionPermissionsOTO,
			Map<String, Map<String, BCiRechtItemOTO>> aRechte) {

		aUserSessionInfoOTO.setRights(aRechte);
		aUserSessionInfoOTO.setIdBenutzer(aUserId);
		aUserSessionInfoOTO.setIdHaendler(aHaendlerId);
		aUserSessionInfoOTO.setDisplayName(aDisplayName);
		aUserSessionInfoOTO.setBenutzerRolle(aUserRole);
		aUserSessionInfoOTO.setIsHaendlerBenutzer(aUserRole.isHaendlerBenutzerRolle());
		aUserSessionInfoOTO.setIsCustomerBenutzer(false);
		aUserSessionInfoOTO.setIsConsentToPersonalDataProcessingGiven(true);
		aUserSessionInfoOTO.setMandant(aMandant);
		aUserSessionInfoOTO.setAvailableBenutzerLoginPossibilities(aAvailableUserLoginPossibility);
		aUserSessionInfoOTO.setPortletLayout(aPortletLayout);
		aUserSessionInfoOTO.setBenutzerManualList(aUserManualList);
		aUserSessionInfoOTO.setSystemMessage(aSystemMessageOTO);
		aUserSessionInfoOTO.setChangeBenutzerLoginPossibilityPermissionLevel(aChangeUserLoginPossibilityPermission);
		aUserSessionInfoOTO.setBenutzerActionPermissions(aUserActionPermissionsOTO);

		return aUserSessionInfoOTO;
	}

	@Override
	public BCigdBenutzerActionPermissionsOTO fillUserActionPermissionsOTO(
			BCigdBenutzerActionPermissionsOTO aUserActionPermissionsOTO,
			BCnPermissionLevel aViewUserListPermissionLevel,
			BCnPermissionLevel aChangeUserRolePermissionLevel) {

		aUserActionPermissionsOTO.setViewBenutzerListPermissionLevel(aViewUserListPermissionLevel);
		aUserActionPermissionsOTO.setChangeBenutzerRollePermissionLevel(aChangeUserRolePermissionLevel);

		return aUserActionPermissionsOTO;
	}

	@Override
	public BCigdPortletInfoOTO fillPortletInfoOTO(BCigdPortletInfoOTO aPortletInfoOTO, BCnPortletType aPortletType) {

		aPortletInfoOTO.setPortletType(aPortletType);

		return aPortletInfoOTO;
	}

	@Override
	public BCigdBenutzerManualInfoOTO fillUserManualInfOTO(
			BCigdBenutzerManualInfoOTO aUserManualInfoOTO,
			BCnBenutzerManualType aUserManualType) {

		aUserManualInfoOTO.setBenutzerManualType(aUserManualType);

		return aUserManualInfoOTO;
	}

}
