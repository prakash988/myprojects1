package com.bcpraha.prj.sdbp.bl.core.extsys.sso;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.lib.customer.vwg.sso.audide.BCcAudiOidcSsoAbstractService;
import com.bcpraha.lib.customer.vwg.sso.audide.BCnAudiSsoAuthenticationLevel;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;

/**
 * <p>
 * Title: {@link BCcAudiSsoService}
 * </p>
 * <p>
 * Description: Audi Sso Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.03.2022 14:24
 */
@Service
public class BCcAudiSsoService extends BCcAudiOidcSsoAbstractService<BCcUserRoleDefinitionEO> implements BCiAudiSsoService {

	@Autowired
	private BCiDaoManager daoManager;

	private final Set<BCnAudiSsoAuthenticationLevel> supportedAudiSsoAuthenticationLevelSet = Set.of(
			BCnAudiSsoAuthenticationLevel.PKI,
			BCnAudiSsoAuthenticationLevel.TOTP,
			BCnAudiSsoAuthenticationLevel.RSA);

	@Override
	protected BCcUserRoleDefinitionEO resolveUserRole(String aExternalAudiSsoUserRoleCode) {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.findUserRoleDefinition(aExternalAudiSsoUserRoleCode);
		return userRoleDefinitionEO;
	}

	@Override
	protected boolean isAuthenticationLevelSupported(BCnAudiSsoAuthenticationLevel aAudiSsoAuthenticationLevel) {
		if (aAudiSsoAuthenticationLevel == null) {
			return false;
		}
		return supportedAudiSsoAuthenticationLevelSet.contains(aAudiSsoAuthenticationLevel);
	}
}
