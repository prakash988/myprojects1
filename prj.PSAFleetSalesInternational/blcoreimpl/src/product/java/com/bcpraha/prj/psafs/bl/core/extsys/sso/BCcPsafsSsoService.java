package com.bcpraha.prj.psafs.bl.core.extsys.sso;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.lib.customer.psa.sso.BCcPsaSsoAbstractService;
import com.bcpraha.lib.customer.psa.sso.BCnPsaSsoDataType;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUserBase;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUserContext;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUserMandantContext;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUserMarketContext;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiPsafsSsoMandant;

/**
 * <p>
 * Title: {@link BCcPsafsSsoService}
 * </p>
 * <p>
 * Description: PSAFS SSO Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2020 15:30
 */
public class BCcPsafsSsoService extends BCcPsaSsoAbstractService<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO>
		implements BCiPsafsSsoService {

	private static final List<BCnUserRole> MARKET_MANDANT_INDEPENDENT_USER_ROLE_LIST = List.of(
			BCnUserRole.SUPERVISOR,
			BCnUserRole.SUPERVISOR_READONLY,
			BCnUserRole.SUPERVISOR_FA,
			BCnUserRole.SUPERVISOR_CONFIDENTIAL,
			BCnUserRole.WS_SDH,
			BCnUserRole.WS_C1ST_CONSULT_SOLICITATION,
			BCnUserRole.WS_CONTRIB_RENTABILITY,
			BCnUserRole.WS_CONTRIB_COMMERCIAL,
			BCnUserRole.WS_CONTRIB_PROTOCOL_INFO,
			BCnUserRole.WS_OMNI_PROTOCOL_CAR_MODEL_VERSION_LIST);

	private static final List<BCnUserRole> MARKET_MANDANT_DEPENDENT_USER_ROLE_LIST = List.of(
			BCnUserRole.DEALER,
			BCnUserRole.NATIONAL_HEAD_OF_ZONE_MANAGER,
			BCnUserRole.NATIONAL_ZONE_MANAGER,
			BCnUserRole.NATIONAL_MARKETING,
			BCnUserRole.NATIONAL_F2M_LEASER,
			BCnUserRole.NATIONAL_F2M_FINANCIAL_PARTNER,
			BCnUserRole.NATIONAL_READ_ONLY,
			BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE,
			BCnUserRole.NATIONAL_F2M_CONTROLLER,
			BCnUserRole.NATIONAL_F2M_SALES,
			BCnUserRole.NATIONAL_USED_CAR_DIRECTOR,
			BCnUserRole.NATIONAL_B2B_DIRECTOR,
			BCnUserRole.NATIONAL_BRAND_DIRECTOR,
			BCnUserRole.NATIONAL_FINANCE_DIRECTOR,
			BCnUserRole.NATIONAL_MANAGING_DIRECTOR,
			BCnUserRole.INTERNATIONAL_USED_CAR_DIRECTOR,
			BCnUserRole.INTERNATIONAL_F2M_LEASER,
			BCnUserRole.INTERNATIONAL_B2B_RAC_FINANCE,
			BCnUserRole.INTERNATIONAL_B2B_SALES,
			BCnUserRole.INTERNATIONAL_RAC_SALES,
			BCnUserRole.INTERNATIONAL_LCV_DIRECTOR,
			BCnUserRole.INTERNATIONAL_BRAND_LEADER,
			BCnUserRole.INTERNATIONAL_MARKET_MANDANT_READ_ONLY);

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	protected BCcUserRoleDefinitionEO resolveUserRole(String aExternalSsoUserRoleCode) throws BCxDataNotFoundException {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(aExternalSsoUserRoleCode);

		return userRoleDefinitionEO;
	}

	@Override
	protected BCiPsafsSsoMandant resolveMandant(BCcMarketEO aMarket, String aExternalSsoMandantCode, BCnPsaSsoDataType aPsaSsoDataType) throws BCxDataNotFoundException {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarket.getMarketId(), aExternalSsoMandantCode);
		return marketMandantEO;

	}

	@Override
	protected BCcMarketEO resolveMarket(String aExternalSsoMarketCode, BCnPsaSsoDataType aPsaSsoDataType) throws BCxDataNotFoundException {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO;
		if (BCnPsaSsoDataType.MY_PEOPLE.equals(aPsaSsoDataType)) {
			BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

			BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(BCnExternalSystemType.MY_PEOPLE.getItemCode());
			BCcExternalMarketEO externalMarketEO = systemDAO.findExternalMarket(externalSystemEO.getExternalSystemId(), aExternalSsoMarketCode);
			if (externalMarketEO == null) {
				throw new BCxDataNotFoundException("External market not found for ident: " + aExternalSsoMarketCode);
			}
			marketEO = externalMarketEO.getMarket();
		}
		else {
			marketEO = systemDAO.getMarketByCountryIso2Code(aExternalSsoMarketCode);
		}

		return marketEO;
	}

	@Override
	protected Collection<BCcUserRoleDefinitionEO> getIdpUserRoles() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		List<BCcUserRoleDefinitionEO> userRoleDefinitionList = systemDAO.getUserRoleDefinitionList(false);

		return userRoleDefinitionList;
	}

	@Override
	protected Collection<BCcUserRoleDefinitionEO> getDealerIdpUserRoles() {
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		List<BCcUserRoleDefinitionEO> userRoleDefinitionList = systemDAO.getUserRoleDefinitionList(false);

		return userRoleDefinitionList.stream()
				.filter(userRoleDefinitionEO -> BCnUserRoleGroup.DEALER.equals(userRoleDefinitionEO.getUserRole().getUserRoleGroup()))
				.collect(Collectors.toList());
	}

	@Override
	protected boolean isUserContextValid(
			BCiPsaSsoUserBase aPsaSsoUserBase,
			BCiPsaSsoUserContext<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> aUserContext) {

		if (aUserContext == null) {
			return false;
		}
		BCcUserRoleDefinitionEO userRoleDefinitionEO = aUserContext.getUserRole();
		if (userRoleDefinitionEO == null) {
			return false;
		}

		BCnUserRole userRole = userRoleDefinitionEO.getUserRole();
		if (BCnUserRole.AUTHORIZED_USER.equals(userRoleDefinitionEO.getUserRole())) {
			return false;
		}

		if (MARKET_MANDANT_INDEPENDENT_USER_ROLE_LIST.contains(userRole)) {
			return aUserContext.getMarketContextList() == null || aUserContext.getMarketContextList().isEmpty();
		}
		else if (MARKET_MANDANT_DEPENDENT_USER_ROLE_LIST.contains(userRole)) {
			boolean isDealer = BCnUserRole.DEALER.equals(userRoleDefinitionEO.getUserRole());
			boolean rrdiFound = false;

			List<BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO>> marketContextList = aUserContext.getMarketContextList();
			if (marketContextList.isEmpty()) {
				return false;
			}
			for (BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO> marketContext : marketContextList) {
				List<BCiPsaSsoUserMandantContext<BCiPsafsSsoMandant>> mandantContextList = marketContext.getMandantContextList();
				if (mandantContextList.isEmpty()) {
					return false;
				}
				if (isDealer) {
					for (BCiPsaSsoUserMandantContext<BCiPsafsSsoMandant> mandantContext : mandantContextList) {
						if (mandantContext.getRrdiList() != null && !mandantContext.getRrdiList().isEmpty()) {
							rrdiFound = true;
							break;
						}
					}
				}
			}

			if (isDealer) {
				if (StringUtils.isEmpty(aPsaSsoUserBase.getRrdi()) && !rrdiFound) {
					return false;
				}
			}

			return true;
		}
		else { // dependent on market only
			List<BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO>> marketContextList = aUserContext.getMarketContextList();
			if (marketContextList.isEmpty()) {
				return false;
			}
			for (BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO> marketContext : marketContextList) {
				List<BCiPsaSsoUserMandantContext<BCiPsafsSsoMandant>> mandantContextList = marketContext.getMandantContextList();
				if (!mandantContextList.isEmpty()) {
					return false;
				}
			}
			return true;
		}

	}

}
