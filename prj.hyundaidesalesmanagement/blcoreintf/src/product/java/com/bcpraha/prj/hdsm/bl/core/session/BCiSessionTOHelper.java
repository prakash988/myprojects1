package com.bcpraha.prj.hdsm.bl.core.session;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerManualType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerActionPermissionsOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerLoginPossibilityOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerManualInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerSessionInfoOTO;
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
 * Title: {@link BCiSessionTOHelper}
 * </p>
 * <p>
 * Description: Session TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 16:09:27
 */
public interface BCiSessionTOHelper {
	/**
	 * Fills {@link BCiBenutzerLoginPossibilityOTO}
	 *
	 * @param aUserLoginPossibilityOTO TO to fill
	 * @param aUserRoleEO Source data
	 * @param aMandant mandant
	 * @return Filled TO
	 */
	BCigdBenutzerLoginPossibilityOTO fillUserLoginPossibilityOTO(
			BCigdBenutzerLoginPossibilityOTO aUserLoginPossibilityOTO,
			BCcBenutzerRolleEO aUserRoleEO,
			BCnMandant aMandant);

	/**
	 * Fills {@link BCiBenutzerSessionInfoOTO}
	 *
	 * @param aUserSessionInfoOTO TO to fill
	 * @param aUserId identifier of the user
	 * @param aHaendlerId Haendler ID
	 * @param aDisplayName Current user display name
	 * @param aUserRole Current user role
	 * @param aMandant Current mandant
	 * @param aAvailableUserLoginPossibility Array of available user login possibilities
	 * @param aPortletLayout Portlet layout
	 * @param aUserManualList User manual list
	 * @param aSystemMessageOTO System message
	 * @param aChangeUserLoginPossibilityPermission indicator
	 * @param aUserActionPermissionsOTO User action permissions
	 * @param aRechte User action permission
	 * @return Filled TO
	 */
	BCigdBenutzerSessionInfoOTO fillUserSessionInfoOTO(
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
			Map<String, Map<String, BCiRechtItemOTO>> aRechte);

	/**
	 * Fills {@link BCiBenutzerActionPermissionsOTO}
	 *
	 * @param aUserActionPermissionsOTO TO to fill
	 * @param aViewUserListPermissionLevel Permission level for viewing users
	 * @param aChangeUserRolePermissionLevel Permission level for changing user role
	 * @return Filled TO
	 */
	BCigdBenutzerActionPermissionsOTO fillUserActionPermissionsOTO(
			BCigdBenutzerActionPermissionsOTO aUserActionPermissionsOTO,
			BCnPermissionLevel aViewUserListPermissionLevel,
			BCnPermissionLevel aChangeUserRolePermissionLevel);

	/**
	 * Fills {@link BCiPortletInfoOTO}
	 *
	 * @param aPortletInfoOTO TO to fill
	 * @param aPortletType Portlet type
	 * @return Filled TO
	 */
	BCigdPortletInfoOTO fillPortletInfoOTO(BCigdPortletInfoOTO aPortletInfoOTO, BCnPortletType aPortletType);

	/**
	 * Fills {@link BCigdBenutzerManualInfoOTO}
	 *
	 * @param aUserManualInfoOTO TO to fill
	 * @param aUserManualType User manual type
	 * @return Filled TO
	 */
	BCigdBenutzerManualInfoOTO fillUserManualInfOTO(BCigdBenutzerManualInfoOTO aUserManualInfoOTO, BCnBenutzerManualType aUserManualType);
}
