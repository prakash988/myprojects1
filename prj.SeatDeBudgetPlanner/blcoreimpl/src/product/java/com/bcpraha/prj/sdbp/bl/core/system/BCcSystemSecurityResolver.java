package com.bcpraha.prj.sdbp.bl.core.system;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcSystemSecurityResolver}
 * </p>
 * <p>
 * Description: System security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2017 19:04
 */
@Service
public class BCcSystemSecurityResolver extends BCcCommonSecurityResolver<BCnSystemSecurityAction> implements BCiSystemSecurityResolver {

	@Override
	public Class<BCnSystemSecurityAction> getSecurityActionClass() {
		return BCnSystemSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnSystemSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnSystemSecurityAction aSecurityAction) {
		if (BCnSystemSecurityAction.CLEAN_DATABASE.equals(aSecurityAction)) {
			return resolveDatabaseCleaningPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveDatabaseCleaningPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnSystemSecurityAction.CLEAN_DATABASE);
		return permissionLevel;
	}
}
