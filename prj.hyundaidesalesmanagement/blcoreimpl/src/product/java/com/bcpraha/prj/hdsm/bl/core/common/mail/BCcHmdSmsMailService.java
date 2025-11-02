package com.bcpraha.prj.hdsm.bl.core.common.mail;

import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.enums.BCnMailContentType;
import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCiEmailServerConfigurationITO;
import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.mail.BCcMailService;
import com.bcpraha.common.util.mail.BCiMailService;
import com.bcpraha.common.util.mail.exception.BCxBadEmailConfigurationException;
import com.bcpraha.common.util.mail.exception.BCxEmailTransferException;
import com.bcpraha.prj.hdsm.bl.common.BCsApplicationConfiguration;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdHmdSmsEmailConfigurationTemplateITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiHmdSmsEmailConfigurationTemplateITO;
import com.bcpraha.prj.hdsm.common.to.common.BCigdHmdSmsEmailConfigurationTemplateITO;

/**
 * <p>
 * Title: {@link BCcHmdSmsMailService}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 11.08.2020 19:37
 */
@Service
public class BCcHmdSmsMailService extends BCcMailService implements BCiMailService {

	@AutowiredLogger
	private final Logger log = null;

	@Override
	public void sendEmail(final BCiEmailConfigurationITO aEmailConfiguration) throws BCxBadEmailConfigurationException,
			BCxEmailTransferException {

		/* NPTASK ladislav.nagy 11.08.2020 20:22 This retyping overtaken from other projects is not nice. Think about it. */
		BCigdHmdSmsEmailConfigurationTemplateITO emailConfigurationITO = BCsBeanUtils.copyObjectProperties(
				BCcgdHmdSmsEmailConfigurationTemplateITO.class,
				aEmailConfiguration);

		// restriction to avoid sending of mails out of BC
		/* HPTASK ladislav.nagy 11.08.2020 20:45  IMPLEMENT !!! */
		if (BCsApplicationConfiguration.isTestEnvironment()) {
			// this part is for testing environment only so we don't need to solve that the HTML in the
			// mails won't be valid (we append text after the end HTML tag)...
			BCnMailContentType configurationContentType = (BCnMailContentType) ObjectUtils.defaultIfNull(
					aEmailConfiguration.getContentType(),
					BCnMailContentType.PLAIN_TEXT);
			String delimiter = BCnMailContentType.HTML.equals(configurationContentType) ? "<br />" : "\n";

			StringBuilder builder = new StringBuilder();
			builder.append(delimiter);
			builder.append(delimiter);
			builder.append(delimiter);
			builder.append("----------------------------");
			builder.append("The original email settings:");
			builder.append(delimiter);
			builder.append("TO: ");
			builder.append(emailConfigurationITO.getToField());
			builder.append(delimiter);
			builder.append("CC: ");
			builder.append(emailConfigurationITO.getCcField());
			builder.append(delimiter);
			builder.append("BCC: ");
			builder.append(emailConfigurationITO.getBccField());

			// Clear email addresses and send emails only to the development team adresses. Never send emails to dealers, DLs, RLs, ... from any test environment.
			emailConfigurationITO.setToField(emailConfigurationITO.getDevelopAddress());
			emailConfigurationITO.setCcField(null);
			emailConfigurationITO.setBccField(null);

			emailConfigurationITO.setBody(emailConfigurationITO.getBody() + builder.toString());
		}

		try {
			log.info("The application is going to send an email. \n" + getEmailConfigurationAsStringForLog(emailConfigurationITO));

			super.sendEmail(emailConfigurationITO);
		}
		catch (Exception e) {
			log.error("The application could not send an email. \n" + getEmailConfigurationAsStringForLog(emailConfigurationITO), e);
		}
	}

	private String getEmailConfigurationAsStringForLog(BCiHmdSmsEmailConfigurationTemplateITO aEmailConfigurationITO) {

		StringBuilder sb = new StringBuilder("\n Email definition: \n ");
		sb.append(String.format("  FROM:<%s>\n", aEmailConfigurationITO.getFromField()));
		sb.append(String.format("  TO:<%s>\n", aEmailConfigurationITO.getToField()));
		sb.append(String.format("  CC:<%s>\n", aEmailConfigurationITO.getCcField()));
		sb.append(String.format("  BCC :<%s>\n", aEmailConfigurationITO.getBccField()));
		sb.append(String.format("  Subject:<%s>\n", aEmailConfigurationITO.getSubject()));
		sb.append(String.format("  Body:<%s>\n", aEmailConfigurationITO.getBody()));
		sb.append(String.format("  Enabled:<%b>\n", aEmailConfigurationITO.isEnabled()));
		sb.append(String.format(
				"  EmailServerCount:<%d>\n",
				aEmailConfigurationITO.getEmailServerConfigurationList() == null
						? -1
						: aEmailConfigurationITO.getEmailServerConfigurationList().size()));
		sb.append(String.format("  HighPriority:<%b>\n", aEmailConfigurationITO.isHighPriority()));
		sb.append(String.format("  SubjectPostfix:<%s>\n", aEmailConfigurationITO.getSubjectPostfix()));
		sb.append(String.format(
				"  AttachementCount:<%d>\n",
				aEmailConfigurationITO.getAttachments() == null ? -1 : aEmailConfigurationITO.getAttachments().size()));
		sb.append(String.format("  Charset:<%s>\n", aEmailConfigurationITO.getCharset()));
		sb.append(String.format(
				"  ContentType:<%s>\n",
				aEmailConfigurationITO.getContentType() == null ? "null" : aEmailConfigurationITO.getContentType().getText()));
		sb.append(String.format("  DevelopAddress:<%s>\n", aEmailConfigurationITO.getDevelopAddress()));
		sb.append("  EmailServerConfigurations:<%s>\n");
		int i = 1;
		for (BCiEmailServerConfigurationITO server : aEmailConfigurationITO.getEmailServerConfigurationList()) {
			sb.append(String.format("     EmailServerConfigurations Index:<%d>\n", new Integer(i)));
			sb.append(String.format("        Enabled:<%b>\n", server.isEnabled()));
			sb.append(String.format("        Smtp:<%s>\n", server.getSmtp()));
			sb.append(String.format("        Port:<%d>\n", server.getPort()));
			sb.append(String.format("        Auth:<%b>\n", server.getAuth()));
			sb.append(String.format("        Username:<%s>\n", server.getUsername()));
			// We do not log the password
			// sb.append(String.format("        Password:<%s>\n", server.getPassword()));
		}

		return sb.toString();
	}
}
