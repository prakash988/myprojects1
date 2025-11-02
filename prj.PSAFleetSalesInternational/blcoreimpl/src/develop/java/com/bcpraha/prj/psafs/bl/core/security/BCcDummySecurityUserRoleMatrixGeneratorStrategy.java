package com.bcpraha.prj.psafs.bl.core.security;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.system.BCnSystemSecurityAction;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcDummySecurityUserRoleMatrixGeneratorStrategy}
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
 * @date 17.07.2023 15:36
 */
public class BCcDummySecurityUserRoleMatrixGeneratorStrategy implements BCiSecurityUserRoleMatrixGeneratorStrategy {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public boolean isSecurityUserRoleMatrixGenerationOnInitEnabled() {
		return false;
	}

	@Override
	public Collection<Class<? extends BCiSecurityAction>> getSecurityActionCollection() {
		return List.of(BCnSystemSecurityAction.class);
	}

	@Override
	public List<BCcUserRoleDefinitionEO> getUserRoleDefinitionCollection() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserRoleDefinitionEO userRoleDefinition = systemDAO.getUserRoleDefinition(BCnUserRole.SUPERVISOR);
		return List.of(userRoleDefinition);
	}
}
