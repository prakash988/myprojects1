package com.bcpraha.prj.psafs.bl.core.common.mail;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import javax.mail.Address;
import javax.mail.SendFailedException;
import javax.mail.internet.InternetAddress;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.resmng.BCxResourceException;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.mail.BCcAbstractMailService;
import com.bcpraha.common.util.mail.BCiMailService;
import com.bcpraha.common.util.mail.exception.BCxEmailTransferException;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;
import com.sun.mail.smtp.SMTPAddressFailedException;

/**
 * <p>
 * Title: {@link BCcAbstractPsafsMailService}
 * </p>
 * <p>
 * Description: Abstract PSAFS mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @param <T> Parameter
 * @author jan.milota
 * @version $Rev$
 * @date 10. 3. 2014 11:06:46
 */
public abstract class BCcAbstractPsafsMailService<T extends BCiOutputDataObject> extends BCcAbstractMailService<T> {

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCiMailService mailService;

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	protected BCiMailService getMailService() {
		return this.mailService;
	}

	/**
	 * @return dao manager
	 */
	protected BCiDaoManager getDaoManager() {
		return daoManager;
	}

	protected String loadHtmlTemplateBody(String aHtmlTemplatePath) {
		String body = null;
		if (StringUtils.isNotEmpty(aHtmlTemplatePath)) {

			StringBuilder sb = new StringBuilder();
			InputStream is = null;
			try {
				is = BCsStreamUtils.loadStream(null, aHtmlTemplatePath, true);
				BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
				while (br.ready()) {
					sb.append(br.readLine());
				}
			}
			catch (IOException e) {
				throw new BCxResourceException("The HTML template could not have been loaded!");
			}
			finally {
				BCsStreamUtils.closeStream(is);
			}
			body = sb.toString();
		}

		return body;
	}

	protected String resolveHtmlTemplateBody(String aHtmlTemplatePath, Map<String, Object> aParameters) {

		String body = loadHtmlTemplateBody(aHtmlTemplatePath);

		if (aParameters != null) {
			body = super.applyParameters(body, aParameters);
		}

		return body;
	}

	protected BCcEmailEO resolveEmailEO(BCcEmailEO aEmailEO, BCiEmailConfigurationITO aEmailConfigurationITO) {

		aEmailEO.setEmailFrom(adjustEmailAttributeValue(aEmailConfigurationITO.getFromField(), BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_FROM_LENGTH, "from"));
		aEmailEO.setEmailTo(adjustEmailAttributeValue(aEmailConfigurationITO.getToField(), BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_TO_LENGTH, "to"));
		aEmailEO.setEmailCc(adjustEmailAttributeValue(aEmailConfigurationITO.getCcField(), BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_CC_LENGTH, "cc"));
		aEmailEO.setEmailBcc(adjustEmailAttributeValue(aEmailConfigurationITO.getBccField(), BCcgMetadata.DSY_EMAIL_ENTITY.EMAIL_BCC_LENGTH, "bcc"));
		aEmailEO.setSubject(adjustEmailAttributeValue(aEmailConfigurationITO.getSubject(), BCcgMetadata.DSY_EMAIL_ENTITY.SUBJECT_LENGTH, "subject"));
		aEmailEO.setBody(aEmailConfigurationITO.getBody());

		return aEmailEO;
	}

	private String adjustEmailAttributeValue(String aValue, int aMaxSize, String aAttributeName) {
		if (aValue == null) {
			return null;
		}

		if (aValue.length() <= aMaxSize) {
			return aValue;
		}

		if (log.isWarnEnabled()) {
			log.warn("The value [" + aValue + "] exceeds the maximal size [" + aMaxSize + "] for the email attribute [" + aAttributeName + "]. The value is truncated!");
		}

		return StringUtils.substring(aValue, 0, aMaxSize);
	}

	@Override
	protected void handleEmailTransferException(BCxEmailTransferException aEmailTransferException) {

		Throwable exception = aEmailTransferException.getCause();

		if (log.isWarnEnabled()) {
			StringBuilder builder = new StringBuilder();

			builder.append("Email sending failed");

			if ((exception instanceof SendFailedException)) {
				SendFailedException sendFailedException = (SendFailedException) exception;

				Address[] invalidAddresses = sendFailedException.getInvalidAddresses();
				if (invalidAddresses != null) {
					builder.append(" [Invalid addresses: ");
					for (Address invalidAddress : invalidAddresses) {
						builder.append(invalidAddress.toString()).append(";");
					}
					builder.append("]");
				}

				if (sendFailedException.getCause() instanceof SMTPAddressFailedException) {
					SMTPAddressFailedException addressFailedException = (SMTPAddressFailedException) sendFailedException.getCause();

					builder.append(" [Server return code: ").append(addressFailedException.getReturnCode()).append(";");

					InternetAddress failedAddress = addressFailedException.getAddress();
					if (failedAddress != null) {
						builder.append("Failed address: ").append(failedAddress.getAddress());
					}
					builder.append("]");
				}
			}
			log.warn(builder.toString(), aEmailTransferException);
		}

		String localizedMessage = BCsLocalizator.getText(BCrgPSAFSBundle.COMMON_MAIL_SENDFAILED);
		throw BCsExceptionFactory.localizableException(
				localizedMessage,
				exception instanceof Exception ? (Exception) exception : null,
				BCnMessageType.WARNING);
	}
}
