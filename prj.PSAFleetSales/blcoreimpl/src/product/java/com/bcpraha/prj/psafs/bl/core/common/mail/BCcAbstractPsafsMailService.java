package com.bcpraha.prj.psafs.bl.core.common.mail;

import javax.mail.Address;
import javax.mail.SendFailedException;
import javax.mail.internet.InternetAddress;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.mail.BCcAbstractMailService;
import com.bcpraha.common.util.mail.BCiMailService;
import com.bcpraha.common.util.mail.exception.BCxEmailTransferException;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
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

	protected BCcEmailEO resolveEmailEO(BCcEmailEO aEmailEO, BCiEmailConfigurationITO aEmailConfigurationITO) {

		aEmailEO.setEmailFrom(aEmailConfigurationITO.getFromField());
		aEmailEO.setEmailTo(aEmailConfigurationITO.getToField());
		aEmailEO.setEmailCc(aEmailConfigurationITO.getCcField());
		aEmailEO.setEmailBcc(aEmailConfigurationITO.getBccField());
		aEmailEO.setSubject(aEmailConfigurationITO.getSubject());
		aEmailEO.setBody(aEmailConfigurationITO.getBody());

		return aEmailEO;
	}

	@Override
	protected void handleEmailTransferException(BCxEmailTransferException aEmailTransferException) {

		Throwable exception = aEmailTransferException.getCause();

		if (log.isWarnEnabled()) {
			StringBuilder builder = new StringBuilder();

			builder.append("Email sending failed");

			if ((exception instanceof SendFailedException)) {
				SendFailedException sendFailedException = (SendFailedException) exception;

				Address[] invalidAdresses = sendFailedException.getInvalidAddresses();
				if (invalidAdresses != null) {
					builder.append(" [Invalid adresses: ");
					for (Address invalidAddress : invalidAdresses) {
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
