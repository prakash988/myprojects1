package com.bcpraha.prj.psafs.bl.core.finance.mail;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateDynamicField;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.finance.approval.BCiFinancialApprovalNotificationMailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCcCommonDynamicLocalizedMailService;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalNotificationMailService}
 * </p>
 * <p>
 * Description: financial approval notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 22.09.2022 11:29
 */
@Service
public class BCcFinancialApprovalNotificationMailService
		extends BCcCommonDynamicLocalizedMailService<BCiFinancialApprovalNotificationMailDataOTO>
		implements BCiFinancialApprovalNotificationMailService {

	@Autowired
	private BCiFinancialApprovalNotificationEmailConfigurationTemplateITO financialApprovalNotificationEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiFinancialApprovalNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return financialApprovalNotificationEmailConfigurationTemplateITO;
	}

	@Override
	protected void afterSendEmail(BCiEmailConfigurationITO aEmailConfigurationITO, BCiFinancialApprovalNotificationMailDataOTO aMailData) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcEmailEO emailEO = resolveEmailEO(new BCcEmailEO(), aEmailConfigurationITO);
		systemDAO.insertEmail(emailEO);

		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aMailData.getFinancialApprovalId(), LockMode.NONE);

		BCcFinancialApprovalNotificationEO financialApprovalNotificationEO = new BCcFinancialApprovalNotificationEO();
		financialApprovalNotificationEO.setFinancialApproval(financialApprovalEO);
		financialApprovalNotificationEO.setEmail(emailEO);
		financialApprovalNotificationEO.setSentAt(BCsDateTimeUtils.createCurrentDate());

		financeDAO.insertFinancialApprovalNotification(financialApprovalNotificationEO);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiFinancialApprovalNotificationMailDataOTO aData) {

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("BCC", aData.getBcc());

		return parameters;
	}

	@Override
	protected Map<BCnEmailTemplateDynamicField, Object> resolveDynamicFieldValueMap(BCiFinancialApprovalNotificationMailDataOTO aData) {

		Locale locale = resolveLocale(aData.getLanguageCode());

		Map<BCnEmailTemplateDynamicField, Object> dynamicParameters = new HashMap<>();
		dynamicParameters.put(BCnEmailTemplateDynamicField.MARKET_NAME, aData.getMarketName());
		dynamicParameters.put(
				BCnEmailTemplateDynamicField.MANDANT_NAME,
				BCsLocalizator.getText(aData.getMandant().getLocalizationKey(), locale));
		dynamicParameters.put(BCnEmailTemplateDynamicField.CUSTOMER_NAME, aData.getCustomerName());
		dynamicParameters.put(
				BCnEmailTemplateDynamicField.URL,
				resolveLinkText(locale, aData.getUrl(), BCrgPSAFSBundle.FINANCIALAPPROVALNOTIFICATIONMAILSERVICE_CORE_APPLICATIONLI));

		return dynamicParameters;
	}

}