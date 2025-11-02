package com.bcpraha.prj.psafs.bl.common.to.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiSecurityActionUserRoleFlatItemOTO}
 * </p>
 * <p>
 * Description: Security Action Flat Item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 08.05.2023 17:59
 */
@BlTO
public interface BCiSecurityActionUserRoleFlatItemOTO extends BCiOutputDataObject {

	/**
	 * Gets securityActionUserRole id.
	 *
	 * @return the securityActionUserRole id
	 */

	BCcDataId getSecurityActionUserRoleId();

	/**
	 * Gets securityAction id.
	 *
	 * @return the securityAction id
	 */
	BCcDataId getSecurityActionId();

	/**
	 * Gets SecurityActionUserRoleDefinitionId.
	 *
	 * @return the SecurityActionUserRoleDefinitionId
	 */

	BCcDataId getSecurityActionUserRoleDefinitionId();

	/**
	 * Gets is enabled.
	 *
	 * @return boolean value
	 */
	Boolean getIsEnabled();
}
