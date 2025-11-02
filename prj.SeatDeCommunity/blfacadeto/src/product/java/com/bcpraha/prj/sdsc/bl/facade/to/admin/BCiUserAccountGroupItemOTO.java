package com.bcpraha.prj.sdsc.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiUserAccountGroupFlatItemOTO;

/**
 * <p>
 * Title: {@link BCiUserAccountGroupItemOTO}
 * </p>
 * <p>
 * Description: Accoutn group item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2019 12:05
 */
@PlTO(idProperty = "userAccountGroupId")
@BlTO
public interface BCiUserAccountGroupItemOTO extends BCiUserAccountGroupFlatItemOTO {

	/**
	 * @return user account group deletion permission level
	 */
	BCnPermissionLevel getUserAccountGroupDeletionPermissionLevel();
}
