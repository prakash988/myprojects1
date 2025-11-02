package com.bcpraha.prj.hdsm.bl.facade.anfrage;

import static com.bcpraha.common.util.common.BCsExceptionFactory.illegalStateException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.common.enums.BCnMailContentType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.mail.BCiMailService;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageEmailNotificationType;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.util.BCsMailUtils;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCiAnfrageEmailCore;
import com.bcpraha.prj.hdsm.common.to.anfrage.email.BCcgdAnfrageEmailConfigurationTemplateITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.email.BCiAnfrageEmailConfigurationTemplateITO;
import com.bcpraha.prj.hdsm.common.to.anfrage.email.BCiAnfrageEmailNotificationTO;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEmailBenachrichtEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;

/**
 * <p>
 * Title: {@link BCcAnfrageEmailService}
 * </p>
 * <p>
 * Description: Service for email sending according to events in the Anfrage module.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 11:01
 */

@Service
public class BCcAnfrageEmailService {
	private static final String RECIPIENT = "{KULANZ.RECIPIENT}";

	@Autowired
	private BCiMailService mailService;

//	@Autowired
//	private BCiAnfrageEmailConfigurationTemplateITO emailTemplate;

	@Autowired
	private BCiBenutzerDAO benutzerDAO;

	@Autowired
	private BCiAnfrageEmailCore anfrageEmailCore;

	/**
	 * @param aKulanzEntity Kulanz entity that the users should be informed about
	 * @param aNotificationType email notification type
	 * @throws Exception exception
	 */
	public void sendEmail(final BCcKulanzEO aKulanzEntity, final BCiAnfrageEmailNotificationTO aNotificationType) throws Exception {

		if (CollectionUtils.isEmpty(aNotificationType.getNotificationTypeList())) {
			return;
		}

		// copy properties to local object
		BCcgdAnfrageEmailConfigurationTemplateITO emailConfigurationITO = BCsBeanUtils.copyObjectProperties(
				BCcgdAnfrageEmailConfigurationTemplateITO.class,
				null);

		// prepare parameter map (these parameters will substitute place-holders in defined texts)
		Map<String, Object> paramMap = this.anfrageEmailCore.initializeParamMap(aKulanzEntity);

		// create email configuration
		emailConfigurationITO.setCharset(null);
		emailConfigurationITO.setContentType(BCnMailContentType.HTML);

		for (BCnAnfrageEmailNotificationType notificationType : aNotificationType.getNotificationTypeList()) {
			Set<BCnBenutzerRolle> recipientUserRoles = this.getRecipientUserRoles(notificationType, aKulanzEntity);

			// Notification for the Kulanz of the type Datenkorrektur KFZ might be skipped
			if (CollectionUtils.isEmpty(recipientUserRoles)) {
				continue;
			}

			paramMap.put(RECIPIENT, this.getRecipientText(recipientUserRoles));

			Set<BCnBenutzerRolle> notificationUserRoles = this.removeGlvRlGlgkRecipient(recipientUserRoles);
			if (!CollectionUtils.isEmpty(notificationUserRoles)) {
				this.saveNotificationInDb(notificationUserRoles, aKulanzEntity, emailConfigurationITO, notificationType);
			}

			// if recipient was e.g. only GLGK, no recipient is defined at the moment because GLGK should
			// by notified once a day only (see the previous saving of notifications in the database)
			if (CollectionUtils.isEmpty(recipientUserRoles)) {
				continue;
			}

			// copy properties to local object
			BCcgdAnfrageEmailConfigurationTemplateITO localEmailConfiguration = BCsBeanUtils.copyObjectProperties(
					BCcgdAnfrageEmailConfigurationTemplateITO.class,
					emailConfigurationITO);

			// TO field
			String toAddresses = buildToAddresses(aKulanzEntity, recipientUserRoles, localEmailConfiguration);
			// SEAPR-4437 VKF Mails via BCC - remove to -> bcc
			//emailConfigurationITO.setToField(BCsMailUtils.formatText(toAddresses, paramMap));
			localEmailConfiguration.setToField(null);

			// CC field
			// SEAPR-4437 VKF Mails via BCC - remove cc -> bcc
			//emailConfigurationITO.setCcField(BCsMailUtils.formatText(emailConfigurationITO.getCcField(), paramMap));
			String ccAddresses = localEmailConfiguration.getCcField();
			localEmailConfiguration.setCcField(null);

			// BCC field
			String allAddresses = StringUtils.isNotEmpty(localEmailConfiguration.getBccField())
					? StringUtils.isNotEmpty(toAddresses)
					? toAddresses + ',' + localEmailConfiguration.getBccField()
					: localEmailConfiguration.getBccField()
					: toAddresses;

			allAddresses = StringUtils.isNotEmpty(ccAddresses)
					? StringUtils.isNotEmpty(allAddresses) ? allAddresses + ',' + ccAddresses : ccAddresses
					: allAddresses;

			localEmailConfiguration.setBccField(BCsMailUtils.formatText(allAddresses, paramMap));

			// replace subject parameters
			String subject = composeSubject(localEmailConfiguration, notificationType);
			localEmailConfiguration.setSubject(BCsMailUtils.formatText(subject, paramMap));

			// create message body and replace parameters when exist
			String body = composeBodyText(localEmailConfiguration, notificationType);
			localEmailConfiguration.setBody(BCsMailUtils.formatText(body, paramMap));

			// invoke mail service
			mailService.sendEmail(localEmailConfiguration);
		}
	}

	/**
	 * @param aNotificationUserRoles user roles from the set GLV/GLGK/RL for which the notifications
	 * 		should be saved in DB
	 * @param aKulanzEntity Kulanz entity
	 * @param aTemplate email settings template
	 * @param aNotificationType notification type
	 */
	private void saveNotificationInDb(
			final Set<BCnBenutzerRolle> aNotificationUserRoles,
			final BCcKulanzEO aKulanzEntity,
			final BCiAnfrageEmailConfigurationTemplateITO aTemplate,
			final BCnAnfrageEmailNotificationType aNotificationType) {

		Set<String> emailAddresses = this.getEmailAddresses(aKulanzEntity.getHaendler().getNummer(), aNotificationUserRoles, aTemplate);

		for (String email : emailAddresses) {
			BCcKulanzEmailBenachrichtEO emailEntity = new BCcKulanzEmailBenachrichtEO();
			emailEntity.setBenachrichtigungTyp(aNotificationType);
			emailEntity.setEmail(email);
			emailEntity.setKulanz(aKulanzEntity);

			this.anfrageEmailCore.saveKulanzEmailEntity(emailEntity);
		}
	}

	/**
	 * Remove user roles GLV/RL/GLGK from the list of recipients and return them in a separate
	 * collection
	 *
	 * @param aRecipientUserRoles all users who should get information about the event
	 * @return list of user roles from the set GLV/RL/GLGK which were in the set of user roles in the
	 * 		parameter
	 */
	private Set<BCnBenutzerRolle> removeGlvRlGlgkRecipient(final Set<BCnBenutzerRolle> aRecipientUserRoles) {
		Set<BCnBenutzerRolle> result = new HashSet<>();

		for (BCnBenutzerRolle recipient : aRecipientUserRoles) {
			switch (recipient) {
			case SYS_ADM:
			case REGION_DIRECTOR:
			case DISTRICT_DIRECTOR:
			case INTERNAL_DEPARTMENTS_ADMIN:
			case INTERNAL_DEPARTMENTS_PRAEMIEN:
			case INTERNAL_DEPARTMENTS_READ_ONLY:
			case DEALER:
				result.add(recipient);
				break;
			default:
				break;
			}
		}

		aRecipientUserRoles.removeAll(result);

		return result;
	}

	/**
	 * @param aEmailTemplate template for Kulanz email notification
	 * @param aNotificationType notification type
	 * @return email subject
	 */
	private String composeSubject(
			final BCiAnfrageEmailConfigurationTemplateITO aEmailTemplate,
			final BCnAnfrageEmailNotificationType aNotificationType) {

		switch (aNotificationType) {
		case FREIGABE:
			return aEmailTemplate.getSubjectFreigabe();
		case ABLEHNUNG:
			return aEmailTemplate.getSubjectAblehnung();
		case GELOESCHT:
			return aEmailTemplate.getSubjectGeloescht();
		case UMGESETZT:
			return aEmailTemplate.getSubjectUmgesetzt();
		default:
			throw illegalStateException("Unsupported type.", null);
		}
	}

	/**
	 * @param aNotificationType notification type
	 * @param aKulanzEntity Kulanz entity
	 * @return set of user roles that should get the email for the given notification type
	 */
	private Set<BCnBenutzerRolle> getRecipientUserRoles(final BCnAnfrageEmailNotificationType aNotificationType, final BCcKulanzEO aKulanzEntity) {
		Set<BCnBenutzerRolle> result = new HashSet<>();

		BCcKulanzAnlassEO kulanzAnlass = aKulanzEntity.getKulanzAnlass();
		BCcKulanzTypEO kulanzTyp = kulanzAnlass.getKulanzTyp();

		if (BCnAnfrageTypProgramCode.PRAEMIENANTRAG.equals(kulanzTyp.getProgramCode())) {
			if (BCnAnfrageEmailNotificationType.FREIGABE.equals(aNotificationType)) {
				result.add(BCnBenutzerRolle.SYS_ADM);
			}

			return result;
		}

		switch (aNotificationType) {
		case UMGESETZT:
			if (BCnAnfrageTypProgramCode.LW_HALTUNG.equals(kulanzTyp.getProgramCode())) {
				result.add(BCnBenutzerRolle.SYS_ADM);
			}
			break;
		case ABLEHNUNG:
		case FREIGABE:
			if (!BCnAnfrageTypProgramCode.VFW_HALTUNG.equals(kulanzTyp.getProgramCode())) {
				result.add(BCnBenutzerRolle.SYS_ADM);
			}
		case GELOESCHT:
			//BCnAnfrageAnlassBereich bereich = kulanzAnlass.getBereich();

//			if (BCnKulanzAnlassBereich.HAENDLER_EIGENGESCHAEFT.equals(bereich)) {
//				result.add(BCnUserRole.REGIO_LTG);
//				result.add(BCnUserRole.GLV);
//			}
//			else if (BCnKulanzAnlassBereich.GROSSKUNDEN_AGENTURGESCHAEFT.equals(bereich)) {
//
//				result.add(BCnUserRole.GKGLV);
//			}
//			else if (BCnKulanzAnlassBereich.GEBRAUCHTWAGEN.equals(bereich)) {
//				result.add(BCnUserRole.GW_ABT);
//				result.add(BCnUserRole.GW_LTG);
//			}
			break;
		default:
			throw illegalStateException("Unsupported email notification type.", null);
		}

		return result;
	}

	/**
	 * @param aKulanzEntity Kulanz entity
	 * @param aRecepientUserRoles user roles that should get email
	 * @param aTemplate email configuration template
	 * @return comma delimited addresses in string format
	 */
	private String buildToAddresses(
			final BCcKulanzEO aKulanzEntity,
			final Set<BCnBenutzerRolle> aRecepientUserRoles,
			final BCiAnfrageEmailConfigurationTemplateITO aTemplate) {

		String hnummer = aKulanzEntity.getHaendler().getNummer();
		Set<String> addresses = this.getEmailAddresses(hnummer, aRecepientUserRoles, aTemplate);

		return StringUtils.join(addresses, ",");
	}

	/**
	 * For GLV, RL and GLGK select corresponding managers (without Vertretung). Usually it is only one
	 * manager. For all other user groups select all users with the given workflow role.
	 *
	 * @param aHnummer dealer number
	 * @param aUserRoles list of user roles which the email should be sent to
	 * @param aTemplate email configuration template
	 * @return list of email addresses
	 */
	private Set<String> getEmailAddresses(
			final String aHnummer,
			final Set<BCnBenutzerRolle> aUserRoles,
			final BCiAnfrageEmailConfigurationTemplateITO aTemplate) {

		Set<String> result = new HashSet<>();
		boolean sendToPraemien = false;

		for (BCnBenutzerRolle userRole : aUserRoles) {
//			List<BCiSeatSsoUser> usersList = null;
//
//			switch (userRole) {
//			case DISTRICT_DIRECTOR:
//				usersList = this.benutzerDAO.getDistriktleiterEmailList();
//				break;
//			case REGION_DIRECTOR:
//				usersList = this.benutzerDAO.getRegionalSalesManagers(aHnummer, BCnSeatdeSsoResponsibilityFilterType.EMPTY);
//				break;
//			case SYS_ADM:
//				usersList = this.benutzerDAO.getDistrictFleetSalesManagers(aHnummer, BCnSeatdeSsoResponsibilityFilterType.EMPTY);
//				break;
//			case DEALER:
//				throw illegalStateException("Email to HDL should never be sent.", null);
//			case INTERNAL_DEPARTMENTS_ADMIN:
//				sendToPraemien = true;
//				break;
//			case INTERNAL_DEPARTMENTS_ADMIN:
//				sendToPraemien = true;
//			break;
//			default:
//				usersList = this.benutzerDAO.getUsersForRole(userRole);
//			}
//
//			if (usersList != null) {
//				for (BCiSeatSsoUser ssoUser : usersList) {
//					if (ssoUser != null && StringUtils.isNotBlank(ssoUser.getEmail())) {
//						result.add(ssoUser.getEmail());
//					}
//				}
//			}
		}

//		if (sendToPraemien) {
//			result.add(aTemplate.getPraemienAddress());
//		}

		return result;
	}

	/**
	 * @param aRecepientUserRoles recipient user roles
	 * @return recipients text
	 */
	private String getRecipientText(final Set<BCnBenutzerRolle> aRecepientUserRoles) {
		List<String> userRoleNames = new ArrayList<>();
		for (BCnBenutzerRolle userRole : aRecepientUserRoles) {
			userRoleNames.add(BCsLocalizator.getText(userRole.getLocalizationKey()));
		}

		return StringUtils.join(userRoleNames, ", ");
	}

	/**
	 * Compose message body just from such parts, which data are available for.
	 *
	 * @param aEmailTemplate template data
	 * @param aNotificationType notification type
	 * @return message body as a text
	 */
	private String composeBodyText(
			final BCiAnfrageEmailConfigurationTemplateITO aEmailTemplate,
			final BCnAnfrageEmailNotificationType aNotificationType) {

		String title = BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Anfrageantrag##"));
		String body;

		switch (aNotificationType) {
		case FREIGABE:
			body = aEmailTemplate.getBodyFreigabe();
			break;
		case ABLEHNUNG:
			body = aEmailTemplate.getBodyAblehnung();
			break;
		case GELOESCHT:
			body = aEmailTemplate.getBodyGeloescht();
			break;
		case UMGESETZT:
			body = aEmailTemplate.getBodyUmgesetzt();
			break;
		default:
			throw illegalStateException("Unsupported type.", null);
		}

		return BCsMailUtils.buildSimpleHtmlEmailBody(title, body, null);
	}

}