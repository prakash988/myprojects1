package com.bcpraha.prj.psafs.pl.wsfs.authentication;

import java.util.Arrays;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionInternalFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCnRestOperationType;

/**
 * <p>
 * Title: {@link BCcRestLdapAuthenticationSuccessHandler}
 * </p>
 * <p>
 * Description: Ldap Authentication Success Handler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.02.2023 09:30
 */
public class BCcRestLdapAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

	private static final Map<BCnRestOperationType, BCnUserRole> REST_OPERATION_TYPE_MAP = Map.of(
			BCnRestOperationType.CONSULTATION_4_SOLICITATION,
			BCnUserRole.WS_C1ST_CONSULT_SOLICITATION,
			BCnRestOperationType.PROTOCOL_CONDITIONS_FOR_VERSIONS,
			BCnUserRole.WS_OMNI_PROTOCOL_CAR_MODEL_VERSION_LIST);

	@Autowired
	private BCiSessionInternalFacade sessionFacade;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest aRequest, HttpServletResponse aResponse, Authentication aAuthentication) {

		BCnRestOperationType restOperationType = resolveOperationType(aRequest);

		if (restOperationType == null) {
			throw new InternalAuthenticationServiceException("Operation type not supported by this filter");
		}

		BCnUserRole userRole = resolveUserRole(restOperationType);

		if (userRole == null) {
			throw new InternalAuthenticationServiceException("User role not found for the operation type: " + restOperationType);
		}

		try {
			sessionFacade.login(
					userRole,
					BCsCommonConsts.INTERNATIONAL_MARKET_CODE,
					null);
		}
		catch (Throwable e) {
			throw new AccessDeniedException("An error occured during logging into the application", e);
		}
	}

	private BCnUserRole resolveUserRole(BCnRestOperationType aRestOperationType) {
		return REST_OPERATION_TYPE_MAP.get(aRestOperationType);
	}

	private BCnRestOperationType resolveOperationType(HttpServletRequest aRequest) {
		String uri = aRequest.getRequestURI();

		return Arrays.stream(BCnRestOperationType.values())
				.filter(e -> uri.endsWith(e.getUrl()))
				.findFirst()
				.orElse(null);

	}
}
