package com.bcpraha.prj.psafs.bl.core.customer.mail;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateDynamicField;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerPaymentTermNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCcCommonDynamicLocalizedMailService;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermNotificationMailService}
 * </p>
 * <p>
 * Description: Customer payment term notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.06.2023 11:10
 */
@Service
public class BCcCustomerPaymentTermNotificationMailService
		extends BCcCommonDynamicLocalizedMailService<BCiCustomerPaymentTermApprovalNotificationMailDataOTO>
		implements BCiCustomerPaymentTermNotificationMailService {

	@Autowired
	private BCiCustomerPaymentTermNotificationEmailConfigurationTemplateITO customerPaymentTermNotificationEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiCustomerPaymentTermApprovalNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return customerPaymentTermNotificationEmailConfigurationTemplateITO;
	}

	@Override
	protected void afterSendEmail(
			BCiEmailConfigurationITO aEmailConfigurationITO,
			BCiCustomerPaymentTermApprovalNotificationMailDataOTO aMailData) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcEmailEO emailEO = resolveEmailEO(new BCcEmailEO(), aEmailConfigurationITO);
		systemDAO.insertEmail(emailEO);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiCustomerPaymentTermApprovalNotificationMailDataOTO aData) {

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("BCC", aData.getBcc());

		return parameters;
	}

	@Override
	protected Map<BCnEmailTemplateDynamicField, Object> resolveDynamicFieldValueMap(BCiCustomerPaymentTermApprovalNotificationMailDataOTO aData) {

		Locale locale = resolveLocale(aData.getLanguageCode());

		Map<BCnEmailTemplateDynamicField, Object> dynamicParameters = new HashMap<>();
		dynamicParameters.put(BCnEmailTemplateDynamicField.MARKET_NAME, aData.getMarketName());
		dynamicParameters.put(BCnEmailTemplateDynamicField.CUSTOMER_NAME, aData.getCustomerName());
		dynamicParameters.put(BCnEmailTemplateDynamicField.URL, resolveLinkText(locale, aData.getUrl(), aData.getUrlTextResourceKey()));

		return dynamicParameters;
	}
}
