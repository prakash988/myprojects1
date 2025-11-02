package com.bcpraha.prj.sdbp.bl.core.common;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcDefaultSecurityResolver}
 * </p>
 * <p>
 * Description: Default security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 9.9.2013 12:06:07
 * @version $Rev: 38 $
 */
@Service
public class BCcDefaultSecurityResolver extends BCcCommonSecurityResolver<BCnDefaultSecurityAction> implements BCiDefaultSecurityResolver {

	@Override
	public Class<BCnDefaultSecurityAction> getSecurityActionClass() {
		return BCnDefaultSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnDefaultSecurityAction aSecurityAction) {
		if (BCnDefaultSecurityAction.MANUAL_CHECK.equals(aSecurityAction)) {
			return BCnPermissionLevel.ENABLED;
		}
		else if (BCnDefaultSecurityAction.PERMIT_ALL.equals(aSecurityAction)) {
			return BCnPermissionLevel.ENABLED;
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnDefaultSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

}
