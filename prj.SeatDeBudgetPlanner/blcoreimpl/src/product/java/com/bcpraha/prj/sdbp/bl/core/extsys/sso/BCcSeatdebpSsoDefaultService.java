package com.bcpraha.prj.sdbp.bl.core.extsys.sso;

import com.bcpraha.lib.customer.seatde.sso.BCcSeatdeSsoDefaultService;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSeatdebpSsoDefaultService}
 * </p>
 * <p>
 * Description: Default SSO service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 16. 2. 2016 16:37:31
 * @version $Rev$
 */
public class BCcSeatdebpSsoDefaultService extends BCcSeatdeSsoDefaultService<BCnUserRole, BCiSeatdebpSsoUser> implements
		BCiSeatdebpSsoService{

	@Override
	protected BCnUserRole[] createUserRoleArray(int aSize) {
		return new BCnUserRole[aSize];
	}

	@Override
	protected BCnUserRole findUserRole(String aUserRoleCode) {
		return BCnUserRole.findItem(aUserRoleCode);
	}

	@Override
	protected BCiSeatdebpSsoUser createDefaultSeatSsoUser() {
		return BCcgSeatdebpSsoUser.getDefaultSsoUser();
	}

}
