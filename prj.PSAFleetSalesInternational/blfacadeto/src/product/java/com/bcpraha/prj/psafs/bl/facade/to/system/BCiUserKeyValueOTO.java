package com.bcpraha.prj.psafs.bl.facade.to.system;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiUserKeyValueOTO}
 * </p>
 * <p>
 * Description: The user key/value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 9. 9. 2015 9:04:41
 * @version $Rev$
 */
@PlTO (idProperty = "id")
public interface BCiUserKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the first name
	 */
	String getFirstName();

	/**
	 * @return the last name
	 */
	String getLastName();

	/**
	 * @return the user role
	 */
	BCnUserRole getUserRole();

}
