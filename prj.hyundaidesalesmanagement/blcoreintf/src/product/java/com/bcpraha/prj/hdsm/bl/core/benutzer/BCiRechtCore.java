package com.bcpraha.prj.hdsm.bl.core.benutzer;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;

/**
 * <p>
 * Title: {@link BCiRechtCore}
 * </p>
 * <p>
 * Description: Interface which define methods for getting of right permission for session.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/8/2019 12:44 PM
 */
public interface BCiRechtCore {

	/**
	 * @param aModuleName
	 * @param aRechtCode code of the right in the database (see {@link BCiRecht})
	 * @param aSessionBenutzer user session
	 * @return filled {@link BCiRechtItemOTO} that is sent to PL with information about rights to the
	 * 		given functionality
	 */
	BCiRechtItemOTO resolvePermissionLevel(
			String aModuleName,
			String aRechtCode,
			BCiSessionBenutzer aSessionBenutzer);

	/**
	 * @param aModuleName
	 * @param aRechtCode code of the right in the database (see {@link BCiRecht})
	 * @return {@link BCnPermissionLevel} for the given right
	 */
	BCnPermissionLevel resolvePermissionLevelEnum(String aModuleName, String aRechtCode, BCiSessionBenutzer aSessionBenutzer);
	/**
	 * @param aPermissionLevel if true then use BCnPermissionLevel.ENABLED otherwise
	 * 		BCnPermissionLevel.DISABLED and re-mapped it into {@link BCnPermissionLevel} for PL
	 * @return transfer object for PL
	 */
	BCnPermissionLevel resolvePermissionLevel(BCnPermissionLevel aPermissionLevel);

	/**
	 * @param aEnabled if true then use BCnPermissionLevel.ENABLED otherwise
	 * 		BCnPermissionLevel.DISABLED and re-mapped it into {@link BCnPermissionLevel} for PL
	 * @return transfer object for PL
	 */
	BCnPermissionLevel resolveEnabledDisabledPermissionLevel(boolean aEnabled);

	/**
	 * @param aEnabled if true then use BCnPermissionLevel.ENABLED otherwise BCnPermissionLevel.HIDDEN
	 * 		and re-mapped it into {@link BCnPermissionLevel} for PL
	 * @return transfer object for PL
	 */
	BCnPermissionLevel resolveEnabledHiddenPermissionLevel(boolean aEnabled);

}
