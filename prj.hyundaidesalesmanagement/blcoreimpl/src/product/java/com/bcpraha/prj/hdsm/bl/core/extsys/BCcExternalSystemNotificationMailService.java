package com.bcpraha.prj.hdsm.bl.core.extsys;

import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.hdsm.bl.core.common.mail.BCcAbstractHdsmMailService;
import com.bcpraha.prj.hdsm.common.to.extsys.BCiExternalSystemNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.hdsm.common.to.extsys.BCiExternalSystemNotificationEmailDataOTO;

/**
 * <p>
 * Title: {@link BCcExternalSystemNotificationMailService}
 * </p>
 * <p>
 * Description: Extsys notification mail service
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
 * @date May 22, 2014 11:35:48 AM
 */
@Service
public class BCcExternalSystemNotificationMailService extends BCcAbstractHdsmMailService<BCiExternalSystemNotificationEmailDataOTO>
		implements BCiExternalSystemNotificationMailService {

	@Autowired
	private BCiExternalSystemNotificationEmailConfigurationTemplateITO extsysNotificationEmailConfigurationTemplate;

	@Override
	protected BCiExternalSystemNotificationEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return extsysNotificationEmailConfigurationTemplate;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class, propagation = Propagation.REQUIRES_NEW)
	public void sendEmail(BCiMailDataCommand<BCiExternalSystemNotificationEmailDataOTO> aMailDataCommand) {
		this.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiExternalSystemNotificationEmailDataOTO aData) {

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("OPERATION_NAME", aData.getOperationName());
		parameters.put("USER_NAME", aData.getUserName());
		parameters.put("EXCEPTION", aData.getStackTrace());
		parameters.put("SUCCESSFUL_ENTRY_COUNT", aData.getSuccessfulEntryCount());
		parameters.put("FAILED_ENTRY_COUNT", aData.getFailedLineNumbers().length);
		parameters.put("FAILED_LINE_NUMBERS", StringUtils.join(aData.getFailedLineNumbers(), ", "));
		parameters.put("ADDITIONAL_INFORMATION", aData.getAdditionalInformation());

		return parameters;
	}

//	@Override
//	protected void afterSendEmail(BCiEmailConfigurationITO aEmailConfigurationITO, BCiExternalSystemNotificationEmailDataOTO aMailData) {
//		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
//		BCcEmailEO emailEO = resolveEmailEO(new BCcEmailEO(), aEmailConfigurationITO);
//		systemDAO.insertEmail(emailEO);
//	}
}
