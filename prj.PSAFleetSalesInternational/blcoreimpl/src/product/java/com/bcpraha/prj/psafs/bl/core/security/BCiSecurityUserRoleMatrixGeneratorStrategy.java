package com.bcpraha.prj.psafs.bl.core.security;

import java.util.Collection;
import java.util.List;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCiSecurityUserRoleMatrixGeneratorStrategy}
 * </p>
 * <p>
 * Description: Security user role matrix generator strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2023 15:34
 */
public interface BCiSecurityUserRoleMatrixGeneratorStrategy {

	/**
	 * @return is security user role matrix generation on init enabled
	 */
	boolean isSecurityUserRoleMatrixGenerationOnInitEnabled();

	/**
	 * @return security action collection
	 */
	Collection<Class<? extends BCiSecurityAction>> getSecurityActionCollection();

	/**
	 * @return user role definition collection
	 */
	List<BCcUserRoleDefinitionEO> getUserRoleDefinitionCollection();

}
