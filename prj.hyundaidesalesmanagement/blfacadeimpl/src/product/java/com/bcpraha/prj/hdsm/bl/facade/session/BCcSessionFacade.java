package com.bcpraha.prj.hdsm.bl.facade.session;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.stream.Collectors;

import com.bcpraha.prj.hdsm.bl.common.system.BCnAnfrageAnlassRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAnfrageRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnKulanzquoteRecht;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageAnlassSecurityResolver;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.lib.customers.hyundaide.sso.BCxHyundaideSsoServiceBusinessException;
import com.bcpraha.lib.customers.hyundaide.sso.BCxHyundaideSsoServiceConnectionException;
import com.bcpraha.lib.customers.hyundaide.sso.enums.BCnHyundaideSsoApplication;
import com.bcpraha.lib.customers.hyundaide.sso.enums.BCnHyundaideSsoUserRole;
import com.bcpraha.lib.customers.hyundaide.sso.user.BCiHyundaideSsoUserProfile;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.sso.BCiSsoBenutzerResolver;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusstellungsfahrzeugPlanerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerManualType;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBluelinkAktivierungsrateRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnFbcVfwPlanerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnHaendlerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnKundenauftragsbankRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnLwPlanerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMeineFahrzeugeRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnPenetrationsRateRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportArchivRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnRetailForecastLimitZielRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnRetailForecastErfassungRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnRetailForecastUebersichRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnRetailForecastVertriebKanalRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnSsoBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnVbMonitorRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnVfwFillialenPlanerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnVfwPlanerRecht;
import com.bcpraha.prj.hdsm.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.benutzer.BCiRechtCore;
import com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank.BCiKundenauftragsbankSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.meinefzg.BCiMeineFzgSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.penetrationsRate.BCiPenetrationsRateSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.reportarchiv.BCiReportArchivSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCiRetailForecastSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzerContext;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionTOHelper;
import com.bcpraha.prj.hdsm.bl.core.session.BCsSessionUtils;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCcVfwFillialenPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.hdsm.common.to.session.BCcgdBenutzerActionPermissionsOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCcgdBenutzerLoginPossibilityOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCcgdBenutzerManualInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCcgdBenutzerSessionInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCcgdPortletInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerActionPermissionsOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerLoginPossibilityOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerManualInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerSessionInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCnPortletType;
import com.bcpraha.prj.hdsm.common.to.system.BCcgdRechtItemOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerSsoRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCcSessionFacade}
 * </p>
 * <p>
 * Description: Session facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky, Stefan Felber
 * @version $Rev: 4536 $
 * @date 4.2.2013 11:15:54
 */

@Service
public class BCcSessionFacade extends BCcCommonFacade implements BCiSessionFacade {

	@Autowired
	private BCiKundenauftragsbankSecurityResolver kundenauftragsbankSecurityResolver;

	@Autowired
	private BCiBluelinkAktivierungsrateSecurityResolver bluelinkaktivierungsrateSecurityResolver;

	@Autowired
	private BCiAnfrageAnlassSecurityResolver anfrageAnlassSecurityResolver;

	@Autowired
	private BCiAnfrageSecurityResolver anfrageSecurityResolver;

	@Autowired
	private BCiPenetrationsRateSecurityResolver penetrationsRateSecurityResolver;

	@Autowired
	private BCiSessionTOHelper sessionTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiReportArchivSecurityResolver reportArchivSecurityResolver;

	@Autowired
	private BCiRetailForecastSecurityResolver retailForecastSecurityResolver;

	@Autowired
	private BCiMeineFzgSecurityResolver reportMeineFahrzeugeSecurityResolver;

	@Autowired
	@Qualifier("hdsmSession")
	private BCiSession session;

	@Autowired
	@Qualifier("hyundaiSsoService")
	private BCiSsoBenutzerResolver ssoService;

	@Autowired
	private BCiRechtCore rechtCore;

	/**
	 * It returns information whether user with such a dealer number is an internal user.
	 */
	private static boolean isInternalUser(Integer aHaendlerNummer) {

		// 9999 are internal HMD users, 9135 are KDS users
		return (new Integer(9999).equals(aHaendlerNummer))
				   || (new Integer(9135).equals(aHaendlerNummer));
	}

	@Override
	@Transactional(readOnly = true)
	public Long authenticateBenutzer(String aLoginName, String aPassword) {

		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();

		BCcBenutzerEO userEO = benutzerDAO.findBenutzer(aLoginName, true);
		if (userEO == null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.SESSION_FACADE_INVALIDAUTHENTICATION), null);
		}

		String encryptedPassword = BCsCommonUtils.encryptPassword(aPassword);

		if (!userEO.getPassword().equalsIgnoreCase(encryptedPassword)) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.SESSION_FACADE_INVALIDAUTHENTICATION), null);
		}

		return userEO.getIdBenutzer();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public Long authenticateBenutzer(String aSsoTicketId) {

		BCiHyundaideSsoUserProfile hyundaiSsoUser;
		try {
			if (getLog().isTraceEnabled()) {
				getLog().trace(String.format("Calling SSO service to get user data from SSO TicketId [%s]", aSsoTicketId));
			}

			hyundaiSsoUser = ssoService.resolveUserProfile(BCnHyundaideSsoApplication.KDS_SMS, aSsoTicketId);

			if (getLog().isTraceEnabled()) {
				getLog().trace(String.format("SSO service successfully return user with ProtalId [%s] and PortalAccountId [%s]",
						hyundaiSsoUser.getPortalUserId(), hyundaiSsoUser.getPortalUserAccountId()));
			}
		}
		catch (BCxHyundaideSsoServiceBusinessException | BCxHyundaideSsoServiceConnectionException aE) {
			getLog().error(String.format("Received exception from SSO service, SSO TicketId [%s]", aSsoTicketId));
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.SESSION_FACADE_SSOTOKENINVALID), aE);
		}

		if (hyundaiSsoUser.getDealerCode() == null || !hyundaiSsoUser.getDealerCode().toString().equals(
				hyundaiSsoUser.getPortalUserAccountId().substring(hyundaiSsoUser.getPortalUserAccountId().length() - 4))) {
			throw new BCxLocalizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.SESSION_FACADE_SSOHAENDLERNUMMERMISHMASH),
					null);
		}

		if (!isInternalUser(hyundaiSsoUser.getDealerCode())) {
			Set<BCnHyundaideSsoUserRole> roles = new HashSet<>(Arrays.asList(hyundaiSsoUser.getUserRoles()));

			if (!roles.contains(BCnHyundaideSsoUserRole.GESCHAEFTSFUEHRUNG)
					&& !roles.contains(BCnHyundaideSsoUserRole.VERKAUF_MANAGER)
					&& !roles.contains(BCnHyundaideSsoUserRole.VERKAUF_LEITER)) {
				throw new BCxLocalizableException(BCsLocalizator.getText(BCrgHDSMBundle.SIE_HABEN_KEINE_BERECHTIGUNG_ZUM_START_DER_ANWENDUNG_), null);
			}
		}

		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
		var ssoBenutzerDAO = getDaoManager().getRetailForecastingDAO();

		BCcSsoBenutzerEO ssoBenutzerEO = benutzerDAO.findSsoBenutzer(hyundaiSsoUser.getPortalUserAccountId());

		boolean newBenutzer = false;
		BCcBenutzerEO benutzerEO;

		if (ssoBenutzerEO == null) {
			benutzerEO = new BCcBenutzerEO();

			ssoBenutzerEO = new BCcSsoBenutzerEO();
			ssoBenutzerEO.setGuid(hyundaiSsoUser.getPortalUserId());
			ssoBenutzerEO.setSsoUserName(hyundaiSsoUser.getPortalUserAccountId());

			newBenutzer = true;
		}
		else {
			benutzerEO = ssoBenutzerEO.getBenutzer();
		}

		ssoBenutzerEO.setVorName(hyundaiSsoUser.getFirstName());
		ssoBenutzerEO.setNachName(hyundaiSsoUser.getLastName());
		ssoBenutzerEO.setEmail(hyundaiSsoUser.getEmail());
		ssoBenutzerEO.setTelefon(hyundaiSsoUser.getTelefon());
		ssoBenutzerEO.setFunktionCode(hyundaiSsoUser.getUserPositionId());
		ssoBenutzerEO.setFunktionBezeichnung(hyundaiSsoUser.getUserPositionName());
		ssoBenutzerEO.setHaendlerNummer(hyundaiSsoUser.getDealerCode().toString());
		ssoBenutzerEO.setErstellungDatum(hyundaiSsoUser.getPortalUserCreateDate());
		ssoBenutzerEO.setAenderungDatum(hyundaiSsoUser.getPortalUserChangeDate());

		BCiHaendlerDAO haendlerDAO = getDaoManager().getHaendlerDAO();
		BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerByNummer(hyundaiSsoUser.getDealerCode().toString());

		if (!isInternalUser(hyundaiSsoUser.getDealerCode()) && haendlerEO == null) {
			throw new BCxLocalizableException(
					BCsLocalizator.getText(BCrgHDSMBundle.SESSION_FACADE_SSOHAENDLERNONEXISTS),
					null);
		}

		benutzerEO.setVorName(ssoBenutzerEO.getVorName());
		benutzerEO.setNachName(ssoBenutzerEO.getNachName());
		benutzerEO.setHandler(haendlerEO);

		if (newBenutzer) {

			BCnBenutzerRolle defaultBenutzerRolleEnum;
			if (isInternalUser(hyundaiSsoUser.getDealerCode())) {
				defaultBenutzerRolleEnum = BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY;
			}
			else {
				defaultBenutzerRolleEnum = BCnBenutzerRolle.DEALER;
			}

			BCcBenutzerRolleEO defaultBenutzerRolle = new BCcBenutzerRolleEO();
			BCcRolleEO benutzerRolle = benutzerDAO.getBenutzerRolle(defaultBenutzerRolleEnum);

			benutzerEO = benutzerDAO.insertBenutzer(benutzerEO);

			ssoBenutzerEO.setBenutzer(benutzerEO);
			ssoBenutzerEO = benutzerDAO.insertSsoBenutzer(ssoBenutzerEO);

			defaultBenutzerRolle.setBenutzer(benutzerEO);
			defaultBenutzerRolle.setBenutzerRolle(benutzerRolle);

			benutzerDAO.insertBenutzerRolle(defaultBenutzerRolle);
		}
		else {
			ssoBenutzerEO.getBenutzer().setVorName(ssoBenutzerEO.getVorName());
			ssoBenutzerEO.getBenutzer().setNachName(ssoBenutzerEO.getNachName());
			ssoBenutzerEO.getBenutzer().setHandler(haendlerEO);
		}

		Set<BCcSsoRolleEO> currentSsoRolles = new HashSet<>(benutzerDAO.getSsoRollenForSsoBenutzer(ssoBenutzerEO.getIdSsoBenutzerName()));

		Set<Long> hyundaiRolles = new HashSet<>();
		Arrays.asList(hyundaiSsoUser.getUserRoles()).forEach((e) -> hyundaiRolles.add((long) e.getId()));

		// add new roles
		for (Long hyundaiRolle : hyundaiRolles) {

			BCcSsoRolleEO ssoRolle = benutzerDAO.getSsoRolle(hyundaiRolle);

			if (currentSsoRolles.contains(ssoRolle)) {
				continue;
			}

			// If SSO Role does not exist yet, create it
			if (ssoRolle == null) {
				ssoRolle = new BCcSsoRolleEO();

				BCnSsoBenutzerRolle ssoBenutzerRolle = BCnSsoBenutzerRolle.findItem(hyundaiRolle.toString());
				if (ssoBenutzerRolle == null) {
					ssoRolle.setSsoId(hyundaiRolle);
					ssoRolle.setProgramCode(null);
					ssoRolle.setBezeichnung(Long.toString(hyundaiRolle));
				}
				else {
					ssoRolle.setSsoId(ssoBenutzerRolle.getItemCodeAsLong());
					ssoRolle.setProgramCode(ssoBenutzerRolle.getProgramCode());
					ssoRolle.setBezeichnung(ssoBenutzerRolle.getBezeichnung());
				}
				benutzerDAO.insertSsoRolle(ssoRolle);
			}

			BCcSsoBenutzerSsoRolleEO newSsoBenutzerRolle = new BCcSsoBenutzerSsoRolleEO();

			newSsoBenutzerRolle.setSsoBenutzer(ssoBenutzerEO);
			newSsoBenutzerRolle.setSsoBenutzerRolle(ssoRolle);

			benutzerDAO.insertSsoBenutzerRolle(newSsoBenutzerRolle);
		}

		// remove rolle if it is not valid anymore
		for (BCcSsoRolleEO currentRolle : currentSsoRolles) {
			BCcSsoBenutzerSsoRolleEO ssoBenutzerRolle = benutzerDAO.getSsoBenutzerRolle(currentRolle, ssoBenutzerEO);

			if (!hyundaiRolles.contains(currentRolle.getSsoId())) {
				benutzerDAO.deleteSsoBenutzerRolle(ssoBenutzerRolle);
			}
		}

		return benutzerEO.getIdBenutzer();
	}

	@Override
	public List<BCiKeyValueOTO> getSsoTickets() {
		List<BCiKeyValueOTO> ssoTicketList = new ArrayList<>();
		ssoService.getUserMap().forEach((key, benutzer) -> {
			BCigdKeyValueOTO<String, String> keyValueOTO = new BCcgdKeyValueOTO<>();
			keyValueOTO.setId(key);
			keyValueOTO.setText(benutzer.getFirstName() + " " + benutzer.getLastName());
			ssoTicketList.add(keyValueOTO);
		});
		return ssoTicketList;
	}

	@Override
	public String getUrlLoginPage() {
		if (this.ssoService != null) {
			return this.ssoService.getUrlLoginPage();
		}
		return null;
	}

	@Override
	public boolean isHyundaiSso() {
		return this.ssoService.isHyundaiSso();
	}

	@Override
	@Transactional(readOnly = true)
	public BCiBenutzerLoginPossibilityOTO[] getBenutzerLoginPossibilities(Long aIdBenutzer) {

		List<BCiBenutzerLoginPossibilityOTO> locUserLoginPossibilityList = resolveUserLoginPossibilitiesList(aIdBenutzer, BCnMandant.HYUNDAI);

		return locUserLoginPossibilityList.toArray(new BCiBenutzerLoginPossibilityOTO[0]);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void login(
			Long aIdBenutzer,
			BCnBenutzerRolle aBenutzerRolle,
			Locale aBenutzerLocale,
			TimeZone aBenutzerTimeZone,
			boolean aForceLogout) {

		session.login(aIdBenutzer, aBenutzerRolle, null, aBenutzerLocale, aBenutzerTimeZone, aForceLogout);

		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void reloadLoggedUser() {

		BCiSessionBenutzer sessionUser = getSessionBenutzer();

		session.login(
				sessionUser.getIdBenutzer(),
				sessionUser.getCurrentBenutzerRole(),
				sessionUser.getCurrentIdHaendler(),
				sessionUser.getCurrentLocale(),
				sessionUser.getCurrentTimeZone(),
				true);

		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void logout() {
		session.logout();
		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	public void updateSession(String aBenutzerContextCode) {
		BCiSessionBenutzer sessionUser = session.getSessionBenutzer();

		if (sessionUser.isLogged()) {
			sessionUser.changeBenutzerContext(aBenutzerContextCode);
		}

		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void updateBenutzerActivity() {
		BCiSessionBenutzer sessionUser = session.getSessionBenutzer();

		if (sessionUser.isLogged()) {
			session.updateUserActivity();
		}
	}

	@Override
	public boolean checkBenutzerAuthorization() {

		BCiSessionBenutzer sessionUser = this.session.getSessionBenutzer();

		Map<BCnMandant, BCiSessionBenutzerContext> userContextMap = sessionUser.getBenutzerContextMap();

		return userContextMap.containsKey(BCnMandant.HYUNDAI);
	}

	@Override
	@Transactional(readOnly = true)
	public BCiBenutzerSessionInfoOTO getBenutzerSessionInfo() {
		BCiSessionBenutzer sessionUser = session.getSessionBenutzer();

		Long userId = sessionUser.getIdBenutzer();
		BCiSessionBenutzerContext primaryUserContext = sessionUser.getPrimaryBenutzerContext();

		Long haendlerId = sessionUser.getCurrentIdHaendler();

		BCnMandant primaryMandant = primaryUserContext.getMandant();
		BCnBenutzerRolle primaryUserRole = primaryUserContext.getBenutzerRolle();

		List<BCiBenutzerLoginPossibilityOTO> userLoginPossibilityList = resolveUserLoginPossibilitiesList(userId, BCnMandant.HYUNDAI);
		List<BCiBenutzerLoginPossibilityOTO> availableUserLoginPossibilityList = new ArrayList<>();

		/* prepare available user login possibilities */
		for (BCiBenutzerLoginPossibilityOTO locUserLoginPossibility : userLoginPossibilityList) {
			if (!(primaryMandant.equals(locUserLoginPossibility.getMandant())
					&& primaryUserRole.equals(locUserLoginPossibility.getBenutzerRolle()))) {
				availableUserLoginPossibilityList.add(locUserLoginPossibility);
			}
		}

		BCiBenutzerLoginPossibilityOTO[] availableUserLoginPossibilities = availableUserLoginPossibilityList.toArray(new BCiBenutzerLoginPossibilityOTO[0]);

		BCnPermissionLevel changeUserLoginPossibilityPermission;

		if (availableUserLoginPossibilities.length > 0) {
			changeUserLoginPossibilityPermission = BCnPermissionLevel.ENABLED;
		}
		else {
			changeUserLoginPossibilityPermission = BCnPermissionLevel.HIDDEN;
		}

		Map<String, Map<String, BCiRechtItemOTO>> rechte = resolveMainAccessRights();

		BCiSystemMessageOTO systemMessageOTO = systemTOResolver.resolveSystemMessage(sessionUser);

		BCnPermissionLevel viewUserListPermissionLevel = this.adminSecurityResolver.resolveBenutzerListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel changeUserRolePermissionLevel = changeUserLoginPossibilityPermission;

		BCiBenutzerActionPermissionsOTO userActionPermissionsOTO = sessionTOHelper.fillUserActionPermissionsOTO(
				new BCcgdBenutzerActionPermissionsOTO(),
				viewUserListPermissionLevel,
				changeUserRolePermissionLevel
		);

		BCiPortletInfoOTO[][] portletLayout = resolvePortletLayout(sessionUser);

		List<BCiBenutzerManualInfoOTO> userManualList = resolveUserManualList(sessionUser);

		return sessionTOHelper.fillUserSessionInfoOTO(
				new BCcgdBenutzerSessionInfoOTO(),
				userId,
				haendlerId,
				sessionUser.getBenutzerDisplayName(),
				primaryUserRole,
				primaryMandant,
				availableUserLoginPossibilities,
				portletLayout,
				userManualList,
				systemMessageOTO,
				changeUserLoginPossibilityPermission,
				userActionPermissionsOTO,
				rechte
		);

	}

	/**
	 * Non transactional method. It does not work with the database.
	 * @return
	 */
	@Override
	public String getCurrentBenutzerDisplayName() {

		BCiSessionBenutzer sessionUser = session.getSessionBenutzer();
		if (sessionUser.isLogged()) {
			return sessionUser.getBenutzerDisplayName();
		}
		else {
			return StringUtils.EMPTY;
		}
	}

	@Override
	public boolean isBenutzerLogged() {

		if (this.session == null) {
			return false;
		}

		if (this.session.getSessionBenutzer() == null) {
			return false;
		}

		return this.session.getSessionBenutzer().isLogged();
	}

	/**
	 * Gets list of the user login possibilities
	 *
	 * @param aUserId the identifier of the user
	 * @param aMandant the required context of the mandant or <code>null</code> if context of the
	 * 		mandant is independent
	 * @return the array of user login possibilities
	 */
	private List<BCiBenutzerLoginPossibilityOTO> resolveUserLoginPossibilitiesList(Long aUserId, BCnMandant aMandant) {
		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();

		BCcBenutzerEO userEO = benutzerDAO.getBenutzer(aUserId);

		List<BCcBenutzerRolleEO> userRoleList = userEO.getBenutzerRolleCollection().stream()
				.sorted(Comparator.comparing(e -> e.getBenutzerRolle().getPrioritaetIndex(), new Comparator<Integer>() {
					@Override
					public int compare(Integer o1, Integer o2) {
						return o2.compareTo(o1); // Higher priority first
					}
				}))
				.collect(Collectors.toList());

		List<BCiBenutzerLoginPossibilityOTO> userLoginPossibilityList = new ArrayList<>();
		for (BCcBenutzerRolleEO userRoleEO : userRoleList) {

			BCiBenutzerLoginPossibilityOTO userLoginPossibilityOTO = sessionTOHelper.fillUserLoginPossibilityOTO(
					new BCcgdBenutzerLoginPossibilityOTO(),
					userRoleEO,
					aMandant);

			userLoginPossibilityList.add(userLoginPossibilityOTO);
		}
		return userLoginPossibilityList;

	}

	/**
	 * Resolves layout of the portlets for the user
	 *
	 * @param aSessionUser Session user
	 * @return portlet layout
	 */
	private BCiPortletInfoOTO[][] resolvePortletLayout(BCiSessionBenutzer aSessionUser) {

		/* HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: RESOLVE THIS CODE for installing fbcVfw planer to prod enviroment portletColumnCount = 3 for  */
		final int portletColumnCount = 3;

		List<BCnPortletType> portletTypeList = new ArrayList<>();
		portletTypeList.add(BCnPortletType.LW_PLANER);
		portletTypeList.add(BCnPortletType.VFW_PLANER);

		if (!BCcVfwFillialenPlanerFacade.DisableFilialenPlanner) {
			portletTypeList.add(BCnPortletType.VFW_FILIALEN_PLANER);
		}

		/* HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment */
		portletTypeList.add(BCnPortletType.FBC_VFW_PLANER);
		//portletTypeList.add(BCnPortletType.RETAIL_FORECASTING);

		// Resolve view permission level for report archiv portlet
		BCnPermissionLevel viewRetailForecastPortletPermissionLevel = retailForecastSecurityResolver.resolveRetailForecastPortletPermissionLevel(aSessionUser);
		if (viewRetailForecastPortletPermissionLevel == BCnPermissionLevel.ENABLED) {
			portletTypeList.add(BCnPortletType.RETAIL_FORECASTING);
		}

		// Resolve view permission level for report archiv portlet
		BCnPermissionLevel viewReportArchivPortletPermissionLevel = reportArchivSecurityResolver.resolveReportArchivPortletPermissionLevel(aSessionUser);
		if (viewReportArchivPortletPermissionLevel == BCnPermissionLevel.ENABLED) {
			portletTypeList.add(BCnPortletType.REPORT_ARCHIVE);
		}

		// Resolve view permission level for meine fahrzeuge portlet
		BCnPermissionLevel viewMeineFahrzeugePortletPermissionLevel = reportMeineFahrzeugeSecurityResolver.resolveMeineFahrzeugePortletPermissionLevel(aSessionUser);
		if (viewMeineFahrzeugePortletPermissionLevel == BCnPermissionLevel.ENABLED) {
			portletTypeList.add(BCnPortletType.MEINE_FAHRZEUGE);
		}

		BCnPermissionLevel kundenauftragsbankFahrzeugeListExportPermissionLevel = kundenauftragsbankSecurityResolver.resolveKundenauftragsbankViewingPermissionLevel(aSessionUser);
		if (kundenauftragsbankFahrzeugeListExportPermissionLevel == BCnPermissionLevel.ENABLED)
		{
			portletTypeList.add(BCnPortletType.KUNDENAUFTRAGS_BANK);
		}

//		BCnPermissionLevel anfrageAnlassListExportPermissonLevel = anfrageAnlassSecurityResolver.resolveAnfrageAnlassViewingPermissionLevel(aSessionUser);
//		if (anfrageAnlassListExportPermissonLevel == BCnPermissionLevel.ENABLED)
//		{
//			portletTypeList.add(BCnPortletType.ANFRAGE_ANLASS);
//		}

		BCnPermissionLevel anfrageListExportPermissonLevel = anfrageSecurityResolver.resolveAnfrageViewingPermissionLevel(aSessionUser);
		if (anfrageListExportPermissonLevel == BCnPermissionLevel.ENABLED)
		{
			portletTypeList.add(BCnPortletType.MEINE_ANFRAGEN);
		}

		BCnPermissionLevel bluelinkaktivierungsrateFahrzeugeListExportPermissionLevel = bluelinkaktivierungsrateSecurityResolver.resolveBluelinkAktivierungsrateViewingPermissionLevel(aSessionUser);
		if (bluelinkaktivierungsrateFahrzeugeListExportPermissionLevel == BCnPermissionLevel.ENABLED)
		{
			portletTypeList.add(BCnPortletType.BLUELINKAKTIVIERUNGSRATE);
		}

		BCnPermissionLevel penetrationsRateFahrzeugeListExportPermissionLevel = penetrationsRateSecurityResolver.resolvePenetrationsRateViewingPermissionLevel(aSessionUser);
		if (penetrationsRateFahrzeugeListExportPermissionLevel == BCnPermissionLevel.ENABLED)
		{
			portletTypeList.add(BCnPortletType.PENETRATIONSRATE);
		}

		List<List<BCiPortletInfoOTO>> portletColumnList = new ArrayList<>();

		int currentColumn = 0;
		for (BCnPortletType portletType : portletTypeList) {
			BCiPortletInfoOTO portletInfoOTO = this.sessionTOHelper.fillPortletInfoOTO(new BCcgdPortletInfoOTO(), portletType);

			List<BCiPortletInfoOTO> portletList;
			if (portletColumnList.size() > currentColumn) {
				portletList = portletColumnList.get(currentColumn);
			}
			else {
				portletList = new ArrayList<>();
				portletColumnList.add(portletList);
			}

			portletList.add(portletInfoOTO);

			currentColumn++;
			if (currentColumn >= portletColumnCount) {
				currentColumn = 0;
			}
		}

		BCiPortletInfoOTO[][] portletLayout = new BCiPortletInfoOTO[portletColumnList.size()][];
		int i = 0;
		for (List<BCiPortletInfoOTO> portletList : portletColumnList) {
			BCiPortletInfoOTO[] portlets = new BCiPortletInfoOTO[portletList.size()];

			int j = 0;
			for (BCiPortletInfoOTO portletInfoOTO : portletList) {
				portlets[j] = portletInfoOTO;
				j++;
			}

			portletLayout[i] = portlets;

			i++;
		}

		return portletLayout;
	}

	private List<BCiBenutzerManualInfoOTO> resolveUserManualList(BCiSessionBenutzer aSessionUser) {

		List<BCiBenutzerManualInfoOTO> userManualList = new ArrayList<>();
		for (BCnBenutzerManualType userManualType : BCnBenutzerManualType.values()) {
			BCiBenutzerManualInfoOTO userManuaInfoOTO = sessionTOHelper.fillUserManualInfOTO(new BCcgdBenutzerManualInfoOTO(), userManualType);
			userManualList.add(userManuaInfoOTO);
		}

		return userManualList;
	}

	/**
	 * @return map with common rights for the actually logged in user
	 */
	private Map<String, Map<String, BCiRechtItemOTO>> resolveMainAccessRights() {
		Map<String, Map<String, BCiRechtItemOTO>> result = new HashMap<>();

		result.put(
				BCnBenutzerRecht.getRechtModuleType(),
				resolveModuleRight(BCnBenutzerRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnBenutzerRecht.ACCESS.getItemCode(), BCnBenutzerRecht.BROWSE.getItemCode()));

		result.put(
				BCnHaendlerRecht.getRechtModuleType(),
				resolveModuleRight(BCnHaendlerRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnHaendlerRecht.ACCESS.getItemCode(), BCnHaendlerRecht.BROWSE.getItemCode()));

		result.put(
				BCnLwPlanerRecht.getRechtModuleType(),
				resolveModuleRight(BCnLwPlanerRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnLwPlanerRecht.ACCESS.getItemCode(), BCnLwPlanerRecht.BROWSE.getItemCode()));

		result.put(
				BCnAusstellungsfahrzeugPlanerRecht.getRechtModuleType(),
				resolveModuleRight(BCnAusstellungsfahrzeugPlanerRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnAusstellungsfahrzeugPlanerRecht.ACCESS.getItemCode(), BCnAusstellungsfahrzeugPlanerRecht.BROWSE.getItemCode()));

		result.put(
				BCnVfwPlanerRecht.getRechtModuleType(),
				resolveModuleRight(BCnVfwPlanerRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnVfwPlanerRecht.ACCESS.getItemCode(), BCnVfwPlanerRecht.BROWSE.getItemCode()));

		result.put(
				BCnFbcVfwPlanerRecht.getRechtModuleType(),
				resolveModuleRight(BCnFbcVfwPlanerRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnFbcVfwPlanerRecht.ACCESS.getItemCode(), BCnFbcVfwPlanerRecht.BROWSE.getItemCode()));

		result.put(
				BCnVbMonitorRecht.getRechtModuleType(),
				resolveModuleRight(BCnVbMonitorRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnVbMonitorRecht.ACCESS.getItemCode(), BCnVbMonitorRecht.BROWSE.getItemCode()));

		var filialenPlannerMap= resolveModuleRight(BCnVfwFillialenPlanerRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnVfwFillialenPlanerRecht.ACCESS.getItemCode(), BCnVfwFillialenPlanerRecht.BROWSE.getItemCode());

		if (BCcVfwFillialenPlanerFacade.DisableFilialenPlanner) {
			for (Map.Entry<String, BCiRechtItemOTO> entry : filialenPlannerMap.entrySet()) {
				var val = (BCcgdRechtItemOTO) entry.getValue();
				val.setPermissionLevel(BCnPermissionLevel.HIDDEN);
			}
		}

		result.put(BCnVfwFillialenPlanerRecht.getRechtModuleType(),filialenPlannerMap);

		result.put(
				BCnReportArchivRecht.getRechtModuleType(),
				resolveModuleRight(BCnReportArchivRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnReportArchivRecht.ACCESS.getItemCode(), BCnReportArchivRecht.BROWSE.getItemCode()));

		result.put(
				BCnMeineFahrzeugeRecht.getRechtModuleType(),
				resolveModuleRight(BCnMeineFahrzeugeRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnMeineFahrzeugeRecht.ACCESS.getItemCode(), BCnMeineFahrzeugeRecht.BROWSE.getItemCode()));

		result.put(
				BCnRetailForecastVertriebKanalRecht.getRechtModuleType(),
				resolveModuleRight(BCnRetailForecastVertriebKanalRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnRetailForecastVertriebKanalRecht.ACCESS.getItemCode(),
						BCnRetailForecastVertriebKanalRecht.BROWSE.getItemCode()));

		result.put(
				BCnRetailForecastUebersichRecht.getRechtModuleType(),
				resolveModuleRight(
						BCnRetailForecastUebersichRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnRetailForecastUebersichRecht.BROWSE.getItemCode()));

		result.put(
				BCnKundenauftragsbankRecht.getRechtModuleType(),
				resolveModuleRight(BCnKundenauftragsbankRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnKundenauftragsbankRecht.BROWSE.getItemCode()));

		result.put(
				BCnRetailForecastErfassungRecht.getRechtModuleType(),
				resolveModuleRight(
						BCnRetailForecastErfassungRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnRetailForecastErfassungRecht.ACCESS.getItemCode(),
						BCnRetailForecastErfassungRecht.BROWSE.getItemCode()));
						/*
						BCnRetailForecastErfassungRecht.ABGABE_DLV.getItemCode(),
						BCnRetailForecastErfassungRecht.ZURUECK_DLV.getItemCode(),
						BCnRetailForecastErfassungRecht.ABGABE_RL.getItemCode(),
						BCnRetailForecastErfassungRecht.ZURUECK_RL.getItemCode(),
						BCnRetailForecastErfassungRecht.ABSCHLIESSEN.getItemCode()));*/

		result.put(
				BCnRetailForecastLimitZielRecht.getRechtModuleType(),
				resolveModuleRight(BCnRetailForecastLimitZielRecht.getRechtModuleType(), session.getSessionBenutzer(), BCnRetailForecastLimitZielRecht.ACCESS.getItemCode(), BCnRetailForecastLimitZielRecht.BROWSE.getItemCode()));

		result.put(
				BCnAnfrageRecht.getRechtModuleType(),
				resolveModuleRight(BCnAnfrageRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnAnfrageRecht.BROWSE.getItemCode()));

		result.put(
				BCnAnfrageAnlassRecht.getRechtModuleType(),
				resolveModuleRight(BCnAnfrageAnlassRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnAnfrageAnlassRecht.BROWSE.getItemCode()));

		result.put(
				BCnKulanzquoteRecht.getRechtModuleType(),
				resolveModuleRight(BCnKulanzquoteRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnKulanzquoteRecht.BROWSE.getItemCode()));

		result.put(
				BCnBluelinkAktivierungsrateRecht.getRechtModuleType(),
				resolveModuleRight(BCnBluelinkAktivierungsrateRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnBluelinkAktivierungsrateRecht.BROWSE.getItemCode()));

		result.put(
				BCnPenetrationsRateRecht.getRechtModuleType(),
				resolveModuleRight(BCnPenetrationsRateRecht.getRechtModuleType(), session.getSessionBenutzer(),
						BCnPenetrationsRateRecht.BROWSE.getItemCode()));

		return result;
	}

	private Map<String, BCiRechtItemOTO> resolveModuleRight(final String aModuleName, BCiSessionBenutzer aSessionBenutzer, final String... aModuleRights) {

		Map<String, BCiRechtItemOTO> result = new HashMap<>();

		for (String right : aModuleRights) {
			result.put(right, this.rechtCore.resolvePermissionLevel(aModuleName, right, aSessionBenutzer));
		}

		return result;
	}
}
