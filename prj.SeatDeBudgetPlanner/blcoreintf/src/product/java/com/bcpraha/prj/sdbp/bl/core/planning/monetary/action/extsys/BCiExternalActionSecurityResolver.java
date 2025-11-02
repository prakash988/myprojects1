package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalActionSecurityResolver}
 * </p>
 * <p>
 * Description: External action security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:05
 */
public interface BCiExternalActionSecurityResolver extends BCiCommonSecurityResolver<BCnExternalActionSecurityAction> {

	/* External incentive action */

	/**
	 * Resolves permission level for incentive action list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @return permission level for external incentive action list viewing
	 */
	BCnPermissionLevel resolveExternalIncentiveActionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId);

	/**
	 * Resolves permission level for external incentive action list export
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @return permission level for external incentive action list export
	 */
	BCnPermissionLevel resolveExternalIncentiveActionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId);

	/* External bank action */

	/**
	 * Resolves permission level for external bank action list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @return permission level for external bank action list viewing
	 */
	BCnPermissionLevel resolveExternalBankActionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId);

	/**
	 * Resolves permission level for external bank action list export
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @return permission level for external bank action list export
	 */
	BCnPermissionLevel resolveExternalBankActionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId);

	/* Promote action external data */

	/**
	 * Resolves permission level for updating external data
	 *
	 * @param aSessionUser Session user
	 * @param aPromoteActionId Identifier of the promote action
	 * @return permission level for updating external data
	 */
	BCnPermissionLevel resolveExternalActionDataUpdatingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aPromoteActionId);

	/**
	 * Resolves permission level for all external action data updating
	 *
	 * @param aSessionUser Session user
	 * @return permission level for all external action data updating
	 */
	BCnPermissionLevel resolveAllExternalActionDataUpdatingPermissionLevel(BCiSessionUser aSessionUser);

}
