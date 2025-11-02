package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSecurityActionFieldDefinition}
 * </p>
 * <p>
 * Description: Security Action Field Definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18.04.2023 14:40
 */

public interface BCiSecurityActionFieldDefinition {
	/**
	 * @return the field identification
	 */
	String getFieldIndent();

	/**
	 * @return the identifier of the user role definition
	 */
	BCcDataId getUserRoleDefinitionId();

	/**
	 * @return name of user role
	 */
	BCnUserRole getUserRole();
}
