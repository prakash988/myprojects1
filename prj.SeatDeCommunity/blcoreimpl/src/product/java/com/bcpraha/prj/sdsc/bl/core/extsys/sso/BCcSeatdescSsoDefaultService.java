package com.bcpraha.prj.sdsc.bl.core.extsys.sso;

import com.bcpraha.lib.customer.seatde.sso.BCcSeatdeSsoDefaultService;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSeatdescSsoDefaultService}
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
public class BCcSeatdescSsoDefaultService extends BCcSeatdeSsoDefaultService<BCnUserRole, BCiSeatdescSsoUser> implements
		BCiSeatdescSsoService {

	@Override
	protected BCnUserRole[] createUserRoleArray(int aSize) {
		return new BCnUserRole[aSize];
	}

	@Override
	protected BCnUserRole findUserRole(String aUserRoleCode) {
		return BCnUserRole.findItem(aUserRoleCode);
	}

	@Override
	protected BCiSeatdescSsoUser createDefaultSeatSsoUser() {
		return BCcgSeatdescSsoUser.getDefaultSsoUser();
	}

}
