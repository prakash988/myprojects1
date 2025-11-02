package com.bcpraha.prj.psafs.bl.core.security;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.reflections.Reflections;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.prj.psafs.bl.core.common.BCnDefaultSecurityAction;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcSecurityUserRoleMatrixGeneratorStrategy}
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
public class BCcSecurityUserRoleMatrixGeneratorStrategy implements BCiSecurityUserRoleMatrixGeneratorStrategy {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public boolean isSecurityUserRoleMatrixGenerationOnInitEnabled() {
		return true;
	}

	@Override
	public Collection<Class<? extends BCiSecurityAction>> getSecurityActionCollection() {
		Reflections reflections = new Reflections("com.bcpraha");
		Set<Class<? extends BCiSecurityAction>> securityCationClassList = reflections.getSubTypesOf(BCiSecurityAction.class);

		return securityCationClassList.stream()
				.filter(actionClass -> !BCnDefaultSecurityAction.class.equals(actionClass))
				.collect(Collectors.toSet());
	}

	@Override
	public List<BCcUserRoleDefinitionEO> getUserRoleDefinitionCollection() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		List<BCcUserRoleDefinitionEO> userRoleDefinitionList = systemDAO.getUserRoleDefinitionList(null);
		return userRoleDefinitionList;
	}
}
