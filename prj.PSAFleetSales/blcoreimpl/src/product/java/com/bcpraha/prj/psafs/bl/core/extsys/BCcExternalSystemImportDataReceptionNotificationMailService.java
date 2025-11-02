package com.bcpraha.prj.psafs.bl.core.extsys;

import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCigdEmailConfigurationITO;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemImportDataReceptionNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemImportDataReceptionNotificationEmailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCcAbstractPsafsMailService;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemImportDataReceptionNotificationMailService}
 * </p>
 * <p>
 * Description: external system import data reception notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/15/2021 8:06 AM
 */
@Service
public class BCcExternalSystemImportDataReceptionNotificationMailService extends
		BCcAbstractPsafsMailService<BCiExternalSystemImportDataReceptionNotificationEmailDataOTO>
		implements BCiExternalSystemImportDataReceptionNotificationMailService {

	@Autowired
	private BCiExternalSystemImportDataReceptionNotificationEmailConfigurationTemplateITO extsysImportDataReceptionNotificationEmailConfigurationTemplate;

	@Override
	protected BCiExternalSystemImportDataReceptionNotificationEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return extsysImportDataReceptionNotificationEmailConfigurationTemplate;
	}

	@Override
	public void sendEmail(BCiMailDataCommand<BCiExternalSystemImportDataReceptionNotificationEmailDataOTO> aMailDataCommand) {
		this.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiExternalSystemImportDataReceptionNotificationEmailDataOTO aData) {

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("EXTERNAL_SYSTEM", aData.getExternalSystem());
		parameters.put("WARNING_NOTIFICATIONS", aData.getWarningNotifications());

		return parameters;
	}

	@Override
	protected void afterSendEmail(BCiEmailConfigurationITO aEmailConfigurationITO, BCiExternalSystemImportDataReceptionNotificationEmailDataOTO aMailData) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcEmailEO emailEO = resolveEmailEO(new BCcEmailEO(), aEmailConfigurationITO);
		systemDAO.insertEmail(emailEO);
	}
}
