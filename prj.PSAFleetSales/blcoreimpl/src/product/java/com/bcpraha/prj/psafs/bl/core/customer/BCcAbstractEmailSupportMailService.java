package com.bcpraha.prj.psafs.bl.core.customer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.resmng.BCxResourceException;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiEmailSupportEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiEmailSupportEmailDataOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCsEmailSupportUtils;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCcAbstractPsafsMailService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInCapableEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiOptInEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcAbstractEmailSupportMailService}
 * </p>
 * <p>
 * Description: Abstract PSAFS e-mail support mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 10. 3. 2014 15:38:41
 */
public abstract class BCcAbstractEmailSupportMailService<T extends BCiOptInCapableEO<T>, S extends BCiOptInEmailEO<T>> extends
		BCcAbstractPsafsMailService<BCiEmailSupportEmailDataOTO> implements BCiEmailSupportMailService<BCiEmailSupportEmailDataOTO> {

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	private final ThreadLocal<BCcDataId> optInId = new ThreadLocal<>();

	private BCcDataId getOptInId() {
		return optInId.get();
	}

	private void setOptInId(BCcDataId aOptInId) {
		optInId.set(aOptInId);
	}

	/**
	 * @return customer core service
	 */
	protected BCiCustomerCoreService getCustomerCoreService() {
		return customerCoreService;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class, propagation = Propagation.REQUIRES_NEW)
	public void sendEmail(BCiMailDataCommand<BCiEmailSupportEmailDataOTO> aMailDataCommand) {

		try {
			optInId.remove();
			this.doSend(aMailDataCommand);
		}
		finally {
			optInId.remove();
		}
	}

	@Override
	public String getMailBody(BCiMailDataCommand<BCiEmailSupportEmailDataOTO> aMailDataCommand) {

		BCiEmailConfigurationITO emailConfiguration = doPrepareEmailConfiguration(aMailDataCommand);
		return emailConfiguration.getBody();
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiEmailSupportEmailDataOTO aData) {

		BCiEmailSupportEmailConfigurationTemplateITO emailConfigurationTemplate = (BCiEmailSupportEmailConfigurationTemplateITO) getEmailConfigurationTemplate();

		String linkUrlPrefix = emailConfigurationTemplate.getLinkUrlPrefix();
		String staticUrlPrefix = emailConfigurationTemplate.getStaticUrlPrefix();
		String acceptLink = BCsEmailSupportUtils.encodeLinkData(
				aData.getMandant(),
				aData.getUserId(),
				aData.getUserRole(),
				aData.getLinkDataType(),
				aData.getEntityDataId(),
				aData.getTo(),
				BCnEmailSupportType.SUPPORT_VIA_EMAIL_CONFIRMED,
				aData.getSentAt().getTime());
		String declineLink = BCsEmailSupportUtils.encodeLinkData(
				aData.getMandant(),
				aData.getUserId(),
				aData.getUserRole(),
				aData.getLinkDataType(),
				aData.getEntityDataId(),
				aData.getTo(),
				BCnEmailSupportType.NO_CONSENT,
				aData.getSentAt().getTime());

		BCcDataId optInId = this.optInId.get();
		String displayLink = optInId == null ? StringUtils.EMPTY : BCsEmailSupportUtils.encodeLinkData(
				aData.getMandant(),
				aData.getUserId(),
				aData.getUserRole(),
				aData.getLinkDataType(),
				optInId,
				null,
				null,
				null);

		String htmlTemplatePath = null;
		BCnMandant currentMandant = aData.getMandant();

		if (BCnMandant.PEUGEOT.equals(currentMandant)) {
			htmlTemplatePath = emailConfigurationTemplate.getPeugeotHtmlTemplatePath();
		}
		else if (BCnMandant.CITROEN.equals(currentMandant)) {
			htmlTemplatePath = emailConfigurationTemplate.getCitroenHtmlTemplatePath();
		}
		else if (BCnMandant.DS.equals(currentMandant)) {
			htmlTemplatePath = emailConfigurationTemplate.getDsHtmlTemplatePath();
		}

		String body;

		if (StringUtils.isNotEmpty(htmlTemplatePath)) {

			StringBuilder sb = new StringBuilder();
			InputStream is = null;
			try {
				is = BCsStreamUtils.loadStream(null, htmlTemplatePath, true);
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
		else {
			body = emailConfigurationTemplate.getDefaultBody();
		}

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("FROM", aData.getFrom());
		parameters.put("TO", aData.getTo());
		parameters.put("CC", aData.getCc());
		parameters.put("LINK_PREFIX", linkUrlPrefix);
		parameters.put("STATIC_PREFIX", staticUrlPrefix);
		parameters.put("NAME", aData.getRecipientName());
		parameters.put("MANDANT", BCsLocalizator.getText(aData.getMandant().getLocalizationKey()));
		parameters.put("ACCEPT_LINK", acceptLink);
		parameters.put("DECLINE_LINK", declineLink);
		parameters.put("DISPLAY_LINK", displayLink);
		parameters.put("STREET_AND_NUMBER", aData.getStreetAndNumber());
		parameters.put("ZIP_AND_CITY", aData.getZipAndCity());
		parameters.put("SHOW_BROWSER_LINK", optInId == null ? "none" : StringUtils.EMPTY);
		parameters.put("BODY", applyParameters(body, parameters));

		return parameters;
	}

	@Override
	protected void beforeSendEmail(BCiEmailSupportEmailDataOTO aMailData) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		T optInCapableEO = getOptInCapableEO(aMailData.getEntityDataId());

		S lastOptInEmailEO;

		// We know the cast is OK
		@SuppressWarnings("unchecked")
		Collection<S> optInEmailCollection = (Collection<S>) optInCapableEO.getOptInEmailCollection();
		lastOptInEmailEO = optInEmailCollection.stream().findFirst().orElse(null);

		if (lastOptInEmailEO != null && BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL.equals(lastOptInEmailEO.getEmailSupportType())) {
			lastOptInEmailEO.setEmailSupportType(BCnEmailSupportType.NO_CONSENT);
			lastOptInEmailEO.setCanceledAt(new Date());
		}

		BCcUserEO userEO = systemDAO.getUser(aMailData.getSentByUserId(), LockMode.NONE);

		BCcEmailEO emailEO = getEmptyEmailEO();
		emailEO = systemDAO.insertEmail(emailEO);

		S optInEmailEO = createOptInEmailEO();
		optInEmailEO.setReferencedData(optInCapableEO);
		optInEmailEO.setSentEmail(emailEO);
		optInEmailEO.setSentBy(userEO);
		optInEmailEO.setSentAt(aMailData.getSentAt());
		optInEmailEO.setEmail(aMailData.getTo());
		optInEmailEO.setEmailSupportType(BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL);
		optInEmailEO.setResponseReceivedAt(null);
		optInEmailEO.setCanceledAt(null);
		optInEmailEO = insertOptInEmailEO(optInEmailEO);

		optInCapableEO.setEmailSupportType(BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL);

		setOptInId(optInEmailEO.getOptInEmailId());
	}

	@Override
	protected void afterSendEmail(BCiEmailConfigurationITO aEmailConfigurationITO, BCiEmailSupportEmailDataOTO aMailData) {
		S optInEmailEO = getOptInEmailEO(getOptInId());
		optInEmailEO.setSentEmail(resolveEmailEO(optInEmailEO.getSentEmail(), aEmailConfigurationITO));
	}

	protected abstract T getOptInCapableEO(BCcDataId aDataId);

	protected abstract S createOptInEmailEO();

	protected abstract S getOptInEmailEO(BCcDataId aDataId);

	protected abstract S insertOptInEmailEO(S aOptInEmailEO);

	protected BCcEmailEO getEmptyEmailEO() {

		BCcEmailEO emailEO = new BCcEmailEO();
		emailEO.setBody(StringUtils.EMPTY);
		emailEO.setEmailBcc(StringUtils.EMPTY);
		emailEO.setEmailCc(StringUtils.EMPTY);
		emailEO.setEmailFrom(StringUtils.EMPTY);
		emailEO.setEmailTo(StringUtils.EMPTY);
		emailEO.setSubject(StringUtils.EMPTY);

		return emailEO;
	}
}
