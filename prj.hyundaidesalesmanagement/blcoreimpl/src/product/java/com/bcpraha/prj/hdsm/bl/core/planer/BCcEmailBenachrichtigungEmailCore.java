package com.bcpraha.prj.hdsm.bl.core.planer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnBenachrichtigungEmailModelInfoMessageType;
import com.bcpraha.prj.hdsm.bl.core.common.mail.BCcAbstractEmailCore;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdHmdSmsEmailConfigurationTemplateITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiHmdSmsEmailConfigurationTemplateITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailInfoMessage;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailModelSetOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiBenachrichtigungEmailRegionOTO;

/**
 * <p>
 * Title: {@link BCcEmailBenachrichtigungEmailCore}
 * </p>
 * <p>
 * Description: Core implementation for sending EmailBenachrichtigung emails according to the parameters.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 14.08.2020 19:34
 */
@Service
public class BCcEmailBenachrichtigungEmailCore extends BCcAbstractEmailCore implements BCiEmailBenachrichtigungEmailCore {

	@Autowired
	@Qualifier(value = "emailBenachrichtigungEmailConfigurationTemplate")
	BCiHmdSmsEmailConfigurationTemplateITO emailConfigTemplate;

	public static final String FILIALE = "Filiale";
	public static final String HAENDLER = "Händler";
	public static final String DISTRIKT = "Distrikt";
	public static final String REGION = "Region";
	public static final String LAGERWAGEN = "Lagerwagen:";
	public static final String VORFUEHRWAGEN = "Vorführwagen:";
	public static final String FBC_VORFUEHRWAGEN = "FleetBusinessCenter-Vorführwagen:";
	public static final String VFW_FILIALEN_VORFUEHRWAGEN = "Vorführwagen-Filialen:";
	public static final String HTML_BR = "<br />";
	public static final String HTML_B = "<b>";
	public static final String HTML_B_CLOSE = "</b>";
	public static final String HTML_SPAN_MESSAGE_BLACK = "<span>";
	public static final String HTML_SPAN_MESSAGE_REDDARK = "<span style=\"color:#F12525;\">";
	public static final String HTML_SPAN_MESSAGE_RED = "<span style=\"color:#FF5B57;\">";
	public static final String HTML_SPAN_CLOSE = "</span>";
	public static final String HTML_U = "<u>";
	public static final String HTML_U_CLOSE = "</u>";
	public static final String FAHRZEUGE_FEHLEN = "Fahrzeuge fehlen";
	public static final String FAHRZEUG_FEHLT = "1 Fahrzeug fehlt";
	public static final String FAHRZEUGE_HEUTE_ERSETZEN = "Fahrzeuge heute ersetzen!!!";
	public static final String TAG = "Tag!!";
	public static final String TAGEN = "Tagen!";
	public static final String FAHRZEUG_ERSETZEN_IN = "Fahrzeuge ersetzen in ";
	public static final String SMP_EMAIL = "SMP@hyundai.de";
	public static final String SMP_EMAIL_TO = "tomas.vinkler@bcpraha.com";
	public static final String SUBJECT = "H-SMP Status {OPERATION_NAME} – Ende/Ablauf der LW/VFW Erfüllung - LW/VFW ersetzen";
	public static final String DAVON_TEXT = "&nbsp;&nbsp;&nbsp;davon&nbsp;";

	/**
	 * This method formates emails according to the parameters and sends them. 
	 * @throws Exception
	 */
	public void sendEmails (BCiBenachrichtigungEmailOTO aEmailData) throws Exception /*or alternatively use throws BCxBadEmailConfigurationException, BCxEmailTransferException*/ {

		if (aEmailData == null || aEmailData.getRegionList() == null) {
			return;
		}

		aEmailData.getRegionList().sort(Comparator.comparing(BCiBenachrichtigungEmailRegionOTO::getRegion));
		for (BCiBenachrichtigungEmailRegionOTO region : aEmailData.getRegionList())
		{
			String regionEmailText = HTML_B + HTML_U + REGION + " " + region.getRegion() + HTML_U_CLOSE + HTML_B_CLOSE + HTML_BR + HTML_BR;

			region.getDistriktList().sort(Comparator.comparing(BCiBenachrichtigungEmailDistriktOTO::getDistriktCode));
			for (BCiBenachrichtigungEmailDistriktOTO distrikt : region.getDistriktList()) {
				String distriktEmailText = HTML_B + DISTRIKT + " " + distrikt.getDistriktCode() + HTML_B_CLOSE + HTML_BR + HTML_BR;

				distrikt.getHaendlerList().sort(Comparator.comparing(BCiBenachrichtigungEmailHaendlerOTO::getHaendlerNummer));
				for (BCiBenachrichtigungEmailHaendlerOTO haendler : distrikt.getHaendlerList()) {
						String haendlerEmailText = this.getHaendlerEmailText(haendler, null);

						if (haendler.getFilialenHaendlerList()!=null) {
							for (var filialeHaendler : haendler.getFilialenHaendlerList()) {
								String filialeHaendlerEmailText = this.getHaendlerEmailText(filialeHaendler, haendler.getHaendlerNummer());
								haendlerEmailText += HTML_BR + filialeHaendlerEmailText;
							}
						}

						distriktEmailText += haendlerEmailText + HTML_BR;  // one empty row after each Händler
						this.sendEmailToHaendler(haendler, haendlerEmailText);
				}

				regionEmailText += distriktEmailText;
				this.sendEmailToDistrikt(distrikt, distriktEmailText);
			}

			this.sendEmailToRegion(region, regionEmailText);
		}
	}

	private void sendEmailToRegion(BCiBenachrichtigungEmailRegionOTO region, String aEmailText) throws Exception {
		if (aEmailText.equals("")) {
			return;
		}

		String betreff = REGION + " " + region.getRegion();
		List<String> emailsToList = region.getRegionEmails();
		List<String> emailsBCCList = new ArrayList<>();
		emailsBCCList.add(SMP_EMAIL);

		BCcgdHmdSmsEmailConfigurationTemplateITO emailConfig = BCsBeanUtils.copyObjectProperties(
				BCcgdHmdSmsEmailConfigurationTemplateITO.class,
				this.emailConfigTemplate);


		emailConfig.setSubject(emailConfig.getSubject().replace("{OPERATION_NAME}", betreff));
		emailConfig.setBody(aEmailText);

		if (emailsToList.size() > 0) {
			emailConfig.setToField(StringUtils.join(emailsToList, ","));
		}

		this.sendEmail(emailConfig);
	}

	private void sendEmailToDistrikt(BCiBenachrichtigungEmailDistriktOTO distrikt, String aEmailText) throws Exception {
		if (aEmailText.equals("")) {
			return;
		}

		String betreff = DISTRIKT + " " + distrikt.getDistriktCode();
		List<String> emailsToList = distrikt.getDistriktEmails();
		List<String> emailsBCCList = new ArrayList<>();
		emailsBCCList.add(SMP_EMAIL);

		BCcgdHmdSmsEmailConfigurationTemplateITO emailConfig = BCsBeanUtils.copyObjectProperties(BCcgdHmdSmsEmailConfigurationTemplateITO.class, this.emailConfigTemplate);

		emailConfig.setSubject(emailConfig.getSubject().replace("{OPERATION_NAME}", betreff));
		emailConfig.setBody(aEmailText);

		if (emailsToList.size() > 0) {
			emailConfig.setToField(StringUtils.join(emailsToList, ","));
		}

		this.sendEmail(emailConfig);
	}

	private void sendEmailToHaendler(BCiBenachrichtigungEmailHaendlerOTO haendler, String aEmailText) throws Exception {
		if (aEmailText.equals("")) {
			return;
		}

		String betreff = HAENDLER + " " + haendler.getHaendlerNummer();
		List<String> emailsToList = haendler.getHaendlerEmails();
		List<String> emailsBCCList = new ArrayList<>();
		emailsBCCList.add(SMP_EMAIL);

		BCcgdHmdSmsEmailConfigurationTemplateITO emailConfig = BCsBeanUtils.copyObjectProperties(BCcgdHmdSmsEmailConfigurationTemplateITO.class,	this.emailConfigTemplate);

		emailConfig.setSubject(emailConfig.getSubject().replace("{OPERATION_NAME}", betreff));
		emailConfig.setBody(aEmailText);

		if (emailsToList.size() > 0) {
			emailConfig.setToField(StringUtils.join(emailsToList, ","));
		}

		this.sendEmail(emailConfig);
	}

	private String getHaendlerEmailText(BCiBenachrichtigungEmailHaendlerOTO haendler, String aHauptHNummer) {
		if (haendler == null) {
			return "";
		}

		String emailText = HTML_U + (aHauptHNummer==null ? this.HAENDLER : this.FILIALE) + " " + haendler.getHaendlerNummer() + " " + haendler.getHaendlerName()
				+ (aHauptHNummer==null ? "" : " - " + this.HAENDLER + " " + aHauptHNummer)
				+ HTML_U_CLOSE + HTML_BR;
		String modelSetGruppeSeparator = "";

		// Portlet data are provided in the opposite ordered (ModellSets are rendered as Y axe from bottom up).
		// That is why we revert the order of the ModellSets here	 for the email.
		Collections.reverse(haendler.getLwModelSetList());
		Collections.reverse(haendler.getVfwWModelSetList());
		Collections.reverse(haendler.getFbcVfwModelSetList());
		Collections.reverse(haendler.getVfwFilialenModelSetList());

		String modelSetLWText = "";
		for (BCiBenachrichtigungEmailModelSetOTO ms : haendler.getLwModelSetList()) {
			modelSetLWText = modelSetLWText + this.getInfoMessageTextForModelSet(ms, "") + HTML_BR;
		}
		if (!modelSetLWText.equals("")) {
			emailText = emailText + LAGERWAGEN + HTML_BR + modelSetLWText;
			modelSetGruppeSeparator = ""; // no empty row between Lagerwagen and Vorführwagen rows
		}

		String modelSetVfwText = "";
		// CLONE LIST
		List<BCiBenachrichtigungEmailModelSetOTO> vfwmodelSetList
				= new ArrayList<BCiBenachrichtigungEmailModelSetOTO>(haendler.getVfwWModelSetList());

		for (BCiBenachrichtigungEmailModelSetOTO ms : haendler.getVfwWModelSetList()) {

			String davonText = "";
			// IF SUB MODELL SET AND EXIST MAIN MODEL SET IN LIST, SO ADD DAVON TEXT
			if (ms.getIdModellSetAlsHaupt() != null &&
					!ms.getIdModellSetAlsHaupt().equals(ms.getIdModellSet()) &&
					vfwmodelSetList.stream().anyMatch(i -> i.getIdModellSet().equals(ms.getIdModellSetAlsHaupt()))
			)
			{
				davonText = DAVON_TEXT;
			}
			modelSetVfwText = modelSetVfwText + this.getInfoMessageTextForModelSet(ms, davonText) + HTML_BR;
		}
		if (!modelSetVfwText.equals("")) {
			emailText = emailText + modelSetGruppeSeparator + VORFUEHRWAGEN + HTML_BR + modelSetVfwText;
		}

		String modelSetFbcVfwText = "";
		// CLONE LIST
		List<BCiBenachrichtigungEmailModelSetOTO> fbcVfwmodelSetList
				= new ArrayList<BCiBenachrichtigungEmailModelSetOTO>(haendler.getFbcVfwModelSetList());
		for (BCiBenachrichtigungEmailModelSetOTO ms : haendler.getFbcVfwModelSetList()) {

			String davonText = "";
			// IF SUB MODELL SET AND EXIST MAIN MODEL SET IN LIST, SO ADD DAVON TEXT
			if (ms.getIdModellSetAlsHaupt() != null &&
					!ms.getIdModellSetAlsHaupt().equals(ms.getIdModellSet()) &&
					fbcVfwmodelSetList.stream().anyMatch(i -> i.getIdModellSet().equals(ms.getIdModellSetAlsHaupt()))
			)	{
				davonText = DAVON_TEXT;
			}
			modelSetFbcVfwText = modelSetFbcVfwText + this.getInfoMessageTextForModelSet(ms, davonText) + HTML_BR;
		}
		/* HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment */
		if (!modelSetFbcVfwText.equals("")) {
			emailText = emailText + modelSetGruppeSeparator + FBC_VORFUEHRWAGEN + HTML_BR + modelSetFbcVfwText;
		}

		String modelSetFilialenVfwText = "";
		// CLONE LIST
		List<BCiBenachrichtigungEmailModelSetOTO> VfwFilialenmodelSetList
				= new ArrayList<BCiBenachrichtigungEmailModelSetOTO>(haendler.getVfwFilialenModelSetList());
		for (BCiBenachrichtigungEmailModelSetOTO ms : haendler.getVfwFilialenModelSetList()) {

			String davonText = "";
			// IF SUB MODELL SET AND EXIST MAIN MODEL SET IN LIST, SO ADD DAVON TEXT
			if (ms.getIdModellSetAlsHaupt() != null &&
					!ms.getIdModellSetAlsHaupt().equals(ms.getIdModellSet()) &&
					VfwFilialenmodelSetList.stream().anyMatch(i -> i.getIdModellSet().equals(ms.getIdModellSetAlsHaupt()))
			)	{
				davonText = DAVON_TEXT;
			}
			modelSetFilialenVfwText = modelSetFilialenVfwText + this.getInfoMessageTextForModelSet(ms, davonText) + HTML_BR;
		}
		/* HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment */
		if (!modelSetFilialenVfwText.equals("")) {
			emailText = emailText + modelSetGruppeSeparator + VFW_FILIALEN_VORFUEHRWAGEN + HTML_BR + modelSetFilialenVfwText;
		}

		return emailText;
	}

	private String getInfoMessageTextForModelSet(BCiBenachrichtigungEmailModelSetOTO aModelSet, String aDavonText) {
		String infoMessageText = "";

		for (BCiBenachrichtigungEmailInfoMessage message : aModelSet.getInfoMessageList()) {
			String span = message.getBenachrichtigungEmailModelInfoMessageType() == BCnBenachrichtigungEmailModelInfoMessageType.FAHRZEUGE_FEHLEN
					? this.HTML_SPAN_MESSAGE_REDDARK
					: message.getTagenZumEndeKarenzzeit() > 1
							? this.HTML_SPAN_MESSAGE_BLACK
							: this.HTML_SPAN_MESSAGE_RED;

			String speparator = infoMessageText.equals("") ? "" : HTML_BR;
			String msg = aModelSet.getModellSetName() + " - " + message.getWarningMessage();
//			// FAHRZEUG_FEHLEN
//			if (message.getBenachrichtigungEmailModelInfoMessageType() == BCnBenachrichtigungEmailModelInfoMessageType.FAHRZEUG_FEHLEN) {
//				msg = message.getCount() > 1
//						?  aModelSet.getModellSetName() + " - " + message.getCount().toString() + " " + FAHRZEUGE_FEHLEN
//						:  aModelSet.getModellSetName() + " - " + FAHRZEUG_FEHLT;
//			}
//			// FAHRZEUG_ERSETZEN
//			else {
//				msg = aModelSet.getModellSetName() + " - " + message.getWarningMessage();
//
//				/*
//				String tagen = message.getTagenZumEndeKarenzzeit() > 1
//						? TAGEN
//						:  TAG;
//
//				if (message.getTagenZumEndeKarenzzeit() > 0) {
//					msg = FAHRZEUG_ERSETZEN_IN + message.getTagenZumEndeKarenzzeit().toString() + " " + tagen;
//				}
//				// heute
//				else {
//					msg = FAHRZEUGE_HEUTE_ERSETZEN;
//				}*/
//			}

			infoMessageText = infoMessageText + speparator + span + aDavonText + msg + HTML_SPAN_CLOSE;
		}

		return infoMessageText;
	}
	
}
