package com.bcpraha.prj.sdsc.bl.core.extsys.sso;

import de.seat.CentralServices.P2062Services.UserInformationType;
import de.seat.Util.Benutzer;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;

import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.lib.customer.seatde.sso.BCcSeatdeSsoSeatService;
import com.bcpraha.lib.customer.seatde.sso.district.BCiSeatdeSsoDistrict;
import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSeatdescSsoSeatService}
 * </p>
 * <p>
 * Description: SEAT SSO service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 16. 2. 2016 16:35:57
 */
public class BCcSeatdescSsoSeatService extends BCcSeatdeSsoSeatService<BCnUserRole, BCiSeatdescSsoUser> implements BCiSeatdescSsoService {

	@AutowiredLogger
	private Logger log;

	@Override
	protected int getApplicationId() {
		return 79;
	}

	@Override
	protected BCnUserRole[] createUserRoleArray(int aSize) {
		return new BCnUserRole[aSize];
	}

	@Override
	protected BCnUserRole findUserRole(String aUserRoleCode) {
		return BCnUserRole.findItem(aUserRoleCode);
	}

	@Override
	protected BCiSeatdescSsoUser createSeatSsoUser(Benutzer aBenutzer, BCnUserRole[] aUserRoles) {

		String anredeID = aBenutzer.getAnredeID();

		BCnSalutationType salutationType = resolveSalutationType(anredeID);

		if ((anredeID != null) && (salutationType == null)) {
			log.warn(
					"The anredeID [" + anredeID + "] couldn't be translated into the salutationType for the user [" + aBenutzer.getUserID() + "]!");
		}

		BCiSeatdeSsoDistrict[] ssoDistricts = resolveLeitendeRegionen(aBenutzer);
		String[] regionCodes = Arrays.stream(ssoDistricts).map(BCiSeatdeSsoDistrict::getCode).toArray(String[]::new);

		ssoDistricts = resolveLeitendeBezirke(aBenutzer);
		Set<String> districtCodeSet = Arrays.stream(ssoDistricts).map(BCiSeatdeSsoDistrict::getCode).collect(Collectors.toSet());
		ssoDistricts = resolveLeitendeGrosskundenBezirke(aBenutzer);
		districtCodeSet.addAll(Arrays.stream(ssoDistricts).map(BCiSeatdeSsoDistrict::getCode).collect(Collectors.toSet()));
		ssoDistricts = resolveLeitendeVertriebsbezirke(aBenutzer);
		districtCodeSet.addAll(Arrays.stream(ssoDistricts).map(BCiSeatdeSsoDistrict::getCode).collect(Collectors.toSet()));

		String[] districtCodes = districtCodeSet.toArray(new String[0]);

		BCcgSeatdescSsoUser ssoUser = new BCcgSeatdescSsoUser();
		ssoUser.setDealerCode(aBenutzer.getOrganisation());
		ssoUser.setFirstName(aBenutzer.getVorname());
		ssoUser.setLastName(aBenutzer.getZuname());
		ssoUser.setLoginName(aBenutzer.getLoginname());
		ssoUser.setPortalUserId(aBenutzer.getUserID());
		ssoUser.setSeatUser(true);
		ssoUser.setUserRoles(aUserRoles);
		ssoUser.setSalutationType(salutationType);
		ssoUser.setRegionCodes(regionCodes);
		ssoUser.setDistrictCodes(districtCodes);

		log.debug("UserName: [" + ssoUser.getFirstName() + " " + ssoUser.getLastName() + "], LoginName: [" + ssoUser.getLoginName()
				+ "], PortalUserId: [" + ssoUser.getPortalUserId() + "], userRoles: ["
				+ StringUtils.join(aBenutzer.getApplikationsrollen(this.getApplicationId()), ", ") + "]");

		return ssoUser;
	}

	@Override
	protected BCiSeatdescSsoUser createSeatSsoUser(UserInformationType aUserInformation) {
		throw new UnsupportedOperationException("Method createSeatSsoUser not yet implemented.");
	}

	@Override
	protected BCiSeatdescSsoUser createDefaultSeatSsoUser() {
		return BCcgSeatdescSsoUser.getDefaultSsoUser();
	}

	@Override
	protected boolean isThrowExceptionEnabled() {
		return false;
	}

	/**
	 * Resolves the salutation type
	 *
	 * @param aExternalSsoSalutationId the external SSO salutation identifier
	 * @return the salutation type
	 */
	private BCnSalutationType resolveSalutationType(String aExternalSsoSalutationId) {

		if (aExternalSsoSalutationId == null) {
			return null;
		}

		int externalSsoSalutationId;
		try {
			externalSsoSalutationId = Integer.parseInt(aExternalSsoSalutationId);
		}
		catch (Exception ex) {
			return null;
		}

		BCnSalutationType salutationType = BCnSalutationType.findItem(externalSsoSalutationId);
		return salutationType;
	}

}
