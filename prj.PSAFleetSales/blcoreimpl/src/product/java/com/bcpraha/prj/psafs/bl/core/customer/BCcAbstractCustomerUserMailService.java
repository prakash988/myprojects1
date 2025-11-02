package com.bcpraha.prj.psafs.bl.core.customer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.resmng.BCxResourceException;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerUserEmailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCcAbstractPsafsMailService;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;

/**
 * <p>
 * Title: {@link BCcAbstractCustomerUserMailService}
 * </p>
 * <p>
 * Description: The customer user abstract mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 8.12.2015 15:05:44
 */
public abstract class BCcAbstractCustomerUserMailService extends BCcAbstractPsafsMailService<BCiCustomerUserEmailDataOTO>
		implements BCiCustomerUserMailService {

	@Override
	protected abstract BCiCustomerUserEmailConfigurationTemplateITO getEmailConfigurationTemplate();

	@Override
	public void sendEmail(BCiMailDataCommand<BCiCustomerUserEmailDataOTO> aMailDataCommand) {
		this.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiCustomerUserEmailDataOTO aData) {

		BCiCustomerUserEmailConfigurationTemplateITO emailConfigurationTemplateITO = getEmailConfigurationTemplate();

		String linkUrl = emailConfigurationTemplateITO.getLinkUrl();

		String htmlTemplatePath;
		BCnMandant currentMandant = aData.getMandant();

		if (BCnMandant.PEUGEOT.equals(currentMandant)) {
			htmlTemplatePath = emailConfigurationTemplateITO.getPeugeotHtmlTemplatePath();
		}
		else if (BCnMandant.CITROEN.equals(currentMandant)) {
			htmlTemplatePath = emailConfigurationTemplateITO.getCitroenHtmlTemplatePath();
		}
		else if (BCnMandant.DS.equals(currentMandant)) {
			htmlTemplatePath = emailConfigurationTemplateITO.getDsHtmlTemplatePath();
		}
		else {
			throw new IllegalArgumentException("Unknown mandant [" + currentMandant + "]!");
		}

		String body = null;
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
				throw new BCxResourceException("The HTML template could not have been loaded!", e);
			}
			finally {
				BCsStreamUtils.closeStream(is);
			}
			body = sb.toString();
		}

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("TO", aData.getTo());

		Locale locale = BCsCommonUtils.resolveLocale(LocaleContextHolder.getLocale(), currentMandant);

		parameters.put("MANDANT", aData.getMandant().getText());
		parameters.put("CUSTOMER_PORTAL_NAME", BCsLocalizator.getText(BCrgPSAFSBundle.CORE_CUSTOMER_CUSTOMERPORTALNAME, locale));

		linkUrl = applyParameters(linkUrl, parameters);
		if (linkUrl != null) {
			linkUrl = linkUrl.toLowerCase();
		}

		String kamUserNameAndPhone = aData.getResponsibleSalesAreaKamUserName();
		if (StringUtils.isNotEmpty(kamUserNameAndPhone)) {
			if (StringUtils.isNotEmpty(aData.getResponsibleSalesAreaKamUserPhone())) {
				kamUserNameAndPhone =
						", " + kamUserNameAndPhone + " " + BCsLocalizator.getText(BCrgPSAFSBundle.CUSTOMERUSER_USER_AND_PHONE, locale) + " "
								+ aData.getResponsibleSalesAreaKamUserPhone() + ",";
			}
			else {
				kamUserNameAndPhone = " " + kamUserNameAndPhone;
			}
		}

		parameters.put("LINK_URL", linkUrl);
		parameters.put("CUSTOMER_USER_SALUTATION", aData.getCustomerUserSalutation());
		parameters.put("BUSINESS_CUSTOMER_NUMBER", aData.getBusinessCustomerNumber());
		parameters.put("CUSTOMER_USER_NAME", aData.getCustomerUserName());
		parameters.put("CUSTOMER_USER_PASSWORD", aData.getCustomerUserPassword());
		parameters.put("KAM_USER_NAME_AND_PHONE", kamUserNameAndPhone);

		parameters.put("BODY", applyParameters(body, parameters));

		return parameters;
	}

	@Override
	protected void afterSendEmail(BCiEmailConfigurationITO aEmailConfigurationITO, BCiCustomerUserEmailDataOTO aMailData) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailEO emailEO = resolveEmailEO(new BCcEmailEO(), aEmailConfigurationITO);
		systemDAO.insertEmail(emailEO);
	}

}
