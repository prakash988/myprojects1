package com.bcpraha.prj.hdsm.bl.core.session;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.hibernate.eo.BCsEntityUtils;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.bl.core.system.BCcSecurityManager;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerSessionDAO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerSessionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;

/**
 * <p>
 * Title: {@link BCcSession}
 * </p>
 * <p>
 * Description: Core session
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 586 $
 * @date 2.2.2013 13:38:00
 */
public class BCcSession implements BCiSession, Serializable {

	private BCiSessionBenutzer sessionBenutzer;
	private Date lastBenutzerSessionUpdateAt;

	/**
	 * Constructs {@link BCcSession}
	 */
	public BCcSession() {
		super();
		logout();
	}

	@Override
	public Object clone() {
		try {
			BCcSession clone = (BCcSession) super.clone();
			clone.sessionBenutzer = (BCiSessionBenutzer) sessionBenutzer.clone();
			return clone;
		}
		catch (CloneNotSupportedException ex) {
			throw new InternalError("Clone has failed!");
		}
	}

	@Override
	public final BCiSessionBenutzer getSessionBenutzer() {
		return this.sessionBenutzer;
	}

	@Override
	public final void login(
			Long aIdBenutzer,
			BCnBenutzerRolle aBenutzerRolle,
			Long aIdHaendler,
			Locale aLocale,
			TimeZone aTimeZone) {
		login(aIdBenutzer, aBenutzerRolle, aIdHaendler, aLocale, aTimeZone, false);
	}

	@Override
	public final synchronized void login(
			Long aIdBenutzer,
			BCnBenutzerRolle aBenutzerRolle,
			Long aIdHaendler,
			Locale aLocale,
			TimeZone aTimeZone,
			boolean aForceLogout) {
		if (aIdBenutzer == null) {
			throw new IllegalArgumentException("The user identifier has to be specified [null]!");
		}
		if (aBenutzerRolle == null) {
			throw new IllegalArgumentException("The user role has to be specified [null]!");
		}
		if (aLocale == null) {
			throw new IllegalArgumentException("The locale has to be specified [null]!");
		}
		if (aTimeZone == null) {
			throw new IllegalArgumentException("The time zone has to be specified [null]!");
		}

		if (aForceLogout) {
			logout();
		}

		Map<BCnMandant, BCiSessionBenutzerContext> newBenutzerContextMap = new HashMap<>();
		BCiSessionBenutzerContext primaryBenutzerContext;
		Long BenutzerSessionId;
		if (sessionBenutzer.isLogged()) {
			if (!BCsObjectUtils.objectsEqual(aIdBenutzer, sessionBenutzer.getIdBenutzer())) {
				throw new IllegalStateException("The session is already connected with different user [" + sessionBenutzer.getIdBenutzer()
						+ "]. The user [" + aIdBenutzer + "] can't be logged it!");
			}

			Map<BCnMandant, BCiSessionBenutzerContext> benutzerContextMap = sessionBenutzer.getBenutzerContextMap();
			BCiSessionBenutzerContext benutzerContext = benutzerContextMap.get(BCnMandant.HYUNDAI);
			if (benutzerContext != null) {
				throw new IllegalStateException("The user is already logged in the context of the mandant [" + BCnMandant.HYUNDAI + "]!");
			}

			newBenutzerContextMap.putAll(benutzerContextMap);
			primaryBenutzerContext = sessionBenutzer.getPrimaryBenutzerContext();

			BenutzerSessionId = sessionBenutzer.getBenutzerSessionId();
		}
		else {
			primaryBenutzerContext = null;
			BenutzerSessionId = null;
		}

		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
		BCcBenutzerEO benutzerEO = benutzerDAO.getBenutzer(aIdBenutzer);

		BCiSessionBenutzerContext sessionBenutzerContext = createSessionBenutzerContext(benutzerEO,
				aBenutzerRolle, BCnMandant.HYUNDAI, aIdHaendler, aLocale, aTimeZone);
		newBenutzerContextMap.put(BCnMandant.HYUNDAI, sessionBenutzerContext);

		if (primaryBenutzerContext == null) {
			primaryBenutzerContext = sessionBenutzerContext;
		}

		if (BenutzerSessionId == null) {
			BCcBenutzerSessionEO benutzerSessionEO = createBenutzerSession(benutzerEO, primaryBenutzerContext);
			BenutzerSessionId = benutzerSessionEO.getIdBenutzerSession();
		}

		String benutzerDisplayName = BCsCommonUtils.resolveDisplayName(benutzerEO.getVorName(), benutzerEO.getNachName());

		this.sessionBenutzer = new BCcSessionBenutzer(benutzerEO.getIdBenutzer(), BenutzerSessionId, benutzerDisplayName, newBenutzerContextMap, primaryBenutzerContext);
	}

	@Override
	public final synchronized void logout() {
		updateBenutzerSessionActivity(true);

		if ((this.sessionBenutzer != null) && (this.sessionBenutzer.isLogged())) {
			Locale currentLocale = sessionBenutzer.getCurrentLocale();
			if (StringUtils.isNotEmpty(currentLocale.getVariant())) {
				/* Remove the Variant from the locale */

				Locale locale = new Locale(currentLocale.getCountry(), currentLocale.getLanguage());
				LocaleContextHolder.setLocale(locale, true);
			}
		}

		// create empty session user object
		this.sessionBenutzer = BCcSessionBenutzer.NOT_LOGGED_BENUTZER;
	}

	@Override
	public final synchronized void updateUserActivity() {
		updateBenutzerSessionActivity(false);
	}

	/**
	 * Creates session user context
	 *
	 * @param aBenutzerEO User data
	 * @param aBenutzerRolle User role
	 * @param aMandant Mandant
	 * @param aDealerId Identifier of the haendler
	 * @param aLocale Locale
	 * @param aTimeZone Time zone
	 * @return session user context
	 */
	private BCiSessionBenutzerContext createSessionBenutzerContext(
			BCcBenutzerEO aBenutzerEO,
			BCnBenutzerRolle aBenutzerRolle,
			BCnMandant aMandant,
			Long aDealerId,
			Locale aLocale,
			TimeZone aTimeZone) {

		if ((aLocale.getLanguage() == null) || (aLocale.getCountry() == null)) {
			throw new IllegalArgumentException("Invalid locale [" + aLocale + "]. Both language and country has to be filled!");
		}

		Locale benutzerContextLocale = BCsCommonUtils.resolveLocale(aLocale, aMandant);

		boolean benutzerRoleFound = false;

		Collection<BCcBenutzerRolleEO> locBenutzerRolleCollection = aBenutzerEO.getBenutzerRolleCollection();
		for (BCcBenutzerRolleEO locBenutzerRolleEO : locBenutzerRolleCollection) {
			BCcRolleEO locRolleEO = locBenutzerRolleEO.getBenutzerRolle();

			if (BCsObjectUtils.objectsEqual(locRolleEO.getBenutzerRolle(), aBenutzerRolle)) {
				benutzerRoleFound = true;
				break;
			}
		}

		Long idBenutzer = aBenutzerEO.getIdBenutzer();

		if (!benutzerRoleFound) {
			throw new BCxInvalidDataException("The combination of user role [" + aBenutzerRolle + "] and mandant [" + aMandant
					+ "] is not valid for the user [" + idBenutzer + "]!");
		}

		Long dealerId = aBenutzerEO.getIdHandler();
		Long[] mainAndSubsidiaryDealerIds;

		if (aBenutzerRolle.isHaendlerBenutzerRolle()) {
			BCiHaendlerDAO dealerDAO = getDaoManager().getHaendlerDAO();

			BCcHaendlerEO dealerEO;
			if (aDealerId != null) {
				if (aDealerId.equals(aBenutzerEO.getIdHandler())) {
					dealerEO = dealerDAO.getHaendler(aDealerId);
				}
				else {
					throw new IllegalArgumentException("No connection between the haendler [" + aDealerId + "] and the user [" + idBenutzer
							+ "] has been found!");
				}
			}
			else {
				dealerEO = dealerDAO.getHaendler(dealerId);
			}

			if (dealerEO == null) {
					throw new IllegalArgumentException("No haendler entity has been found for the user [" + idBenutzer + "]!");
			}

			int jahr = Calendar.getInstance().get(Calendar.YEAR); // for the current year find dealer group
			List<BCcHaendlerEO> dealerList = BCsCommonDaoUtils.resolveMainAndSubsidiaryDealerList(dealerEO, jahr);
			mainAndSubsidiaryDealerIds = BCsEntityUtils.resolveBusinessKeyValues(dealerList, Long.class);
		}
		else {
			if (aDealerId != null) {
				throw new IllegalArgumentException("The haendler has to be specified only for a haendler user role!");
			}
			dealerId = null;
			mainAndSubsidiaryDealerIds = null;
		}

		BCcSecurityManager securityManager = new BCcSecurityManager(
				aBenutzerRolle,
				aMandant,
				aBenutzerEO
		);

		BCcSessionBenutzerContext sessionBenutzerContext = new BCcSessionBenutzerContext(
				aBenutzerRolle,
				null,
				aMandant,
				dealerId,
				mainAndSubsidiaryDealerIds,
				benutzerContextLocale,
				aTimeZone,
				securityManager);
		return sessionBenutzerContext;
	}

	/**
	 * Creates user session
	 *
	 * @param aBenutzerEO User EO
	 * @param aSessionBenutzerContext Session user context
	 * @return user session
	 */
	private BCcBenutzerSessionEO createBenutzerSession(BCcBenutzerEO aBenutzerEO, BCiSessionBenutzerContext aSessionBenutzerContext) {

		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
		BCiBenutzerSessionDAO benutzerSessionDAO = getDaoManager().getBenutzerSessionDAO();
		BCiHaendlerDAO haendlerDAO = getDaoManager().getHaendlerDAO();

		BCcRolleEO rolleEO = benutzerDAO.getBenutzerRolleDefinition(aSessionBenutzerContext.getBenutzerRolle());
		BCcHaendlerEO dealerEO;
		if (aSessionBenutzerContext.getIdHaendler() == null) {
			dealerEO = null;
		}
		else {
			dealerEO = haendlerDAO.getHaendler(aSessionBenutzerContext.getIdHaendler());
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcBenutzerSessionEO benutzerSessionEO = new BCcBenutzerSessionEO();
		benutzerSessionEO.setBenutzerRole(rolleEO);
		benutzerSessionEO.setLoginDatum(currentDate);
		benutzerSessionEO.setLetzteAktivitaetDatum(currentDate);
		benutzerSessionEO.setLogoutDatum(null);
		benutzerSessionEO.setBenutzer(aBenutzerEO);
		// This is only exception that we set CREATE_USER and CHANGE_USER from code, usually this two system fields are set by triggers from DB
		benutzerSessionEO.setCreateUser(aBenutzerEO);
		benutzerSessionEO.setChangeUser(aBenutzerEO);

		benutzerSessionEO = benutzerSessionDAO.insertBenutzerSession(benutzerSessionEO);

		lastBenutzerSessionUpdateAt = currentDate;

		return benutzerSessionEO;
	}

	/**
	 * Updates user session activity
	 *
	 * @param aLogout Indicates whether the logout is called
	 */
	private void updateBenutzerSessionActivity(boolean aLogout) {
		if ((sessionBenutzer != null) && (sessionBenutzer.isLogged())) {

			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (aLogout || (lastBenutzerSessionUpdateAt == null)
					|| (BCsDateTimeUtils.dateDifference(currentDate, lastBenutzerSessionUpdateAt) >= BCsCommonConsts.BENUTZER_SESSION_UPDATE_PERIOD_MILLIS)) {

				BCiBenutzerSessionDAO benutzerSessionDAO = getDaoManager().getBenutzerSessionDAO();
				BCcBenutzerSessionEO benutzerSessionEO;

				if (aLogout) {
					benutzerSessionEO = benutzerSessionDAO.findBenutzerSession(sessionBenutzer.getBenutzerSessionId());
				}
				else {
					benutzerSessionEO = benutzerSessionDAO.getBenutzerSession(sessionBenutzer.getBenutzerSessionId());
				}

				if (benutzerSessionEO != null) {
					benutzerSessionEO.setLetzteAktivitaetDatum(currentDate);
					if (aLogout) {
						benutzerSessionEO.setLogoutDatum(currentDate);
					}

					lastBenutzerSessionUpdateAt = currentDate;
				}
			}
		}
	}

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	private BCiDaoManager getDaoManager() {
		BCiDaoManager locDaoManager = BCsApplicationContext.getApplicationContext().getBean(BCiDaoManager.class);
		return locDaoManager;
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	static final long serialVersionUID = 1L;

}
