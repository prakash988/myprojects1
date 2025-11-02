package com.bcpraha.prj.sdsc.bl.core.competition;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.community.BCcCommunitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcTrophySecurityResolver}
 * </p>
 * <p>
 * Description: Trophy security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.05.2019 13:24
 */
@Service
public class BCcTrophySecurityResolver extends BCcCommunitySecurityResolver<BCnTrophySecurityAction>
		implements BCiTrophySecurityResolver {

	@Override
	public Class<BCnTrophySecurityAction> getSecurityActionClass() {
		return BCnTrophySecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnTrophySecurityAction aSecurityAction) {

		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnTrophySecurityAction aSecurityAction) {

		if (BCnTrophySecurityAction.VIEW_TROPHIES.equals(aSecurityAction)) {
			return resolveTrophiesViewingPermissionLevel(aSessionUser);
		}
		else if (BCnTrophySecurityAction.VIEW_TROPHY_OVERVIEW.equals(aSecurityAction)) {
			return resolveTrophyOverviewViewingPermissionLevel(aSessionUser);
		}
		else if (BCnTrophySecurityAction.VIEW_TROPHY_LIST.equals(aSecurityAction)) {
			return resolveTrophyListViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	@Override
	public BCnPermissionLevel resolveTrophiesViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnTrophySecurityAction.VIEW_TROPHIES);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTrophyOverviewViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnTrophySecurityAction.VIEW_TROPHY_OVERVIEW);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);

		if (salesmanEO != null) {
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTrophyListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnTrophySecurityAction.VIEW_TROPHY_LIST);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSalesmanEO salesmanEO = resolveCurrentSalesman(aSessionUser, false);

		if (salesmanEO != null) {
			permissionLevel = validateSalesmanAccess(aSessionUser, salesmanEO, false);
		}

		return permissionLevel;
	}
}
