package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.lib.customer.psa.ws.BCnBcDefServiceOperationType;
import com.bcpraha.lib.customer.psa.ws.BCnPsaDefServiceOperationType;
import com.bcpraha.lib.ws.BCiWsOperationType;
import com.bcpraha.lib.ws.BCiWsServiceType;
import com.bcpraha.lib.ws.rdh.BCiWsRequestDataHandlerAuthenticationDataToListDataResolutionOutput;
import com.bcpraha.lib.ws.rdh.BCiWsRequestDataHandlerId;
import com.bcpraha.lib.ws.security.BCiWsSecurityFacade;
import com.bcpraha.lib.ws.security.BCxWsSecurityException;
import com.bcpraha.lib.ws.spring.soap.rdh.BCsWsSpringSoapBasicRequestDataHandlerIdSetSupplier;
import com.bcpraha.lib.ws.to.security.BCiWsClientAuthenticationDataTO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionInternalFacade;
import com.bcpraha.prj.psafs.bl.facade.system.ldap.BCcLdapAuthenticationProvider;

/**
 * <p>
 * Title: {@link BCcPsaWsSecurityFacade}
 * </p>
 * <p>
 * Description: Implements the general system service facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author linhart1
 * @date 05.12.20 15:36
 */
@Service
@SuppressWarnings("rawtypes")
public class BCcPsaWsSecurityFacade<WSST extends BCiWsServiceType<WSST>> implements BCiWsSecurityFacade<WSST, BCiWsOperationType<WSST>> {

	private static final Map<BCnPsaDefServiceOperationType, BCnUserRole> PSA_WS_OPERATION_TYPE_MAP = Map.of(
			BCnPsaDefServiceOperationType.PSSS_SUBMIT_SOLICITATIONS,
			BCnUserRole.WS_SDH,
			BCnPsaDefServiceOperationType.PSQS_QUERY_SOLICITATIONS,
			BCnUserRole.WS_SDH,
			BCnPsaDefServiceOperationType.PPSSSC_SUBMIT_PROFITABILITY_STUDY,
			BCnUserRole.WS_CONTRIB_RENTABILITY,
			BCnPsaDefServiceOperationType.PPSPISC_QUERY_PROFITABILITY_STUDY_PROTOCOL_DATA,
			BCnUserRole.WS_CONTRIB_PROTOCOL_INFO,
			BCnPsaDefServiceOperationType.PPSCMISC_QUERY_PROFITABILITY_STUDY_CAR_MODEL_DATA,
			BCnUserRole.WS_CONTRIB_COMMERCIAL);

	private static final Map<BCnBcDefServiceOperationType, BCnUserRole> BC_WS_OPERATION_TYPE_MAP = Map.of(
			BCnBcDefServiceOperationType.PMS4PMS_DEALER_QUERY_FOR_CUSTOMER_PROTOCOL_CHANGES,
			BCnUserRole.WS_SDH,
			BCnBcDefServiceOperationType.PMS4PPAS_GET_CAR_MODEL_VERSION_DETAILS,
			BCnUserRole.WS_CONTRIB_RENTABILITY,
			BCnBcDefServiceOperationType.PMS4PPAS_SUBMIT_PROTOCOL_PROFITABILITY_STUDY,
			BCnUserRole.WS_CONTRIB_RENTABILITY);

	@Autowired
	private BCiSessionInternalFacade sessionFacade;

	@Autowired
	private BCcLdapAuthenticationProvider ldapAuthenticationProvider;

	/**
	 * Gets the identifications of the request data handlers, needed to be used to resolve the data by the security facade for its checking
	 * purposes. The handlers identified by the identifications should implement the interface
	 * {@link BCiWsRequestDataHandlerAuthenticationDataToListDataResolutionOutput} to return as the result a {@link List} of the type
	 * {@link BCiWsClientAuthenticationDataTO}
	 *
	 * @return Identifications of the authentication data handlers needed for the security checks by the security facade
	 */
	@Override
	public Set<BCiWsRequestDataHandlerId> getHandlerIdsForRequiredData() {
		return Set.of(BCsWsSpringSoapBasicRequestDataHandlerIdSetSupplier.AUTHENTICATION_DATA_TO_LIST_IN_STANDARD_SECURITY_SOAP_HEADER);
	}

	@Override
	public void checkOperationSecurity(BCiWsOperationType<WSST> aWsOperationType, @NotNull Map<BCiWsRequestDataHandlerId, Object> aMap)
			throws BCxWsSecurityException {

		List<BCiWsClientAuthenticationDataTO> locPsaServiceAuthenticationDataTOList =
				(List<BCiWsClientAuthenticationDataTO>) aMap.get(
						BCsWsSpringSoapBasicRequestDataHandlerIdSetSupplier.AUTHENTICATION_DATA_TO_LIST_IN_STANDARD_SECURITY_SOAP_HEADER);

		if (locPsaServiceAuthenticationDataTOList == null || locPsaServiceAuthenticationDataTOList.isEmpty()) {
			throw new BCxWsSecurityException("Authentication failed", aWsOperationType);
		}
		BCiWsClientAuthenticationDataTO locPsaServiceAuthenticationDataTO = locPsaServiceAuthenticationDataTOList.get(0);
		Authentication locToken = new UsernamePasswordAuthenticationToken(
				locPsaServiceAuthenticationDataTO.getUsername(),
				locPsaServiceAuthenticationDataTO.getPassword());
		Authentication authentication = ldapAuthenticationProvider.authenticate(locToken);

		if (authentication == null) {
			throw new BCxWsSecurityException("Authentication failed", aWsOperationType);
		}

		SecurityContextHolder.getContext().setAuthentication(authentication);

		BCnUserRole userRole = resolveUserRole(aWsOperationType);

		sessionFacade.login(
				userRole,
				BCsCommonConsts.INTERNATIONAL_MARKET_CODE,
				null);
	}

	private BCnUserRole resolveUserRole(BCiWsOperationType<?> aWsOperationType) {

		BCnUserRole userRole;
		if (aWsOperationType instanceof BCnPsaDefServiceOperationType) {
			userRole = PSA_WS_OPERATION_TYPE_MAP.get(aWsOperationType);
		}
		else if (aWsOperationType instanceof BCnBcDefServiceOperationType) {
			userRole = BC_WS_OPERATION_TYPE_MAP.get(aWsOperationType);
		}
		else {
			userRole = null;
		}

		if (userRole == null) {
			throw new IllegalStateException("Unknown Service Type Operation: " + aWsOperationType.toString());
		}
		return userRole;
	}

}
