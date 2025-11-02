package com.bcpraha.prj.sdsc.bl.core.extsys.sso;

import com.bcpraha.lib.customer.seatde.sso.user.BCiSeatdeSsoUser;
import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSeatdescSsoUser}
 * </p>
 * <p>
 * Description: SSO user representation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 2. 6. 2016 22:04:02
 */
public interface BCiSeatdescSsoUser extends BCiSeatdeSsoUser<BCnUserRole> {
	/**
	 * Gets salutation type
	 *
	 * @return salutation type
	 */
	BCnSalutationType getSalutationType();

	/**
	 * Gets array of region codes where the user is responsible for
	 *
	 * @return array of region codes
	 */
	String[] getRegionCodes();

	/**
	 * Gets array of district codes where the user is responsible for
	 *
	 * @return array of district codes
	 */
	String[] getDistrictCodes();
}