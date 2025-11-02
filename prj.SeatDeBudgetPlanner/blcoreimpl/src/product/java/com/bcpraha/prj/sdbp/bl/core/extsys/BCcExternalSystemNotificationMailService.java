package com.bcpraha.prj.sdbp.bl.core.extsys;

import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCigdEmailConfigurationITO;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdbp.bl.common.to.extsys.BCiExternalSystemNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdbp.bl.common.to.extsys.BCiExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.sdbp.bl.core.common.mail.BCcAbstractSeatdebpMailService;

/**
 * <p>
 * Title: {@link BCcExternalSystemNotificationMailService}
 * </p>
 * <p>
 * Description: Extsys notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/15/2020 2:43 PM
 */
@Service
public class BCcExternalSystemNotificationMailService extends BCcAbstractSeatdebpMailService<BCiExternalSystemNotificationEmailDataOTO>
		implements BCiExternalSystemNotificationMailService {

	@Autowired
	private BCiExternalSystemNotificationEmailConfigurationTemplateITO extsysNotificationEmailConfigurationTemplate;

	@Override
	protected BCiExternalSystemNotificationEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return extsysNotificationEmailConfigurationTemplate;
	}

	@Override
	public void sendEmail(BCiMailDataCommand<BCiExternalSystemNotificationEmailDataOTO> aMailDataCommand) {
		this.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiExternalSystemNotificationEmailDataOTO aData) {

		String[] failedLineNumbers = aData.getFailedLineNumbers();
		int failedEntryCount = failedLineNumbers == null ? 0 : failedLineNumbers.length;

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("OPERATION_NAME", aData.getOperationName());
		parameters.put("USER_NAME", aData.getUserName());
		parameters.put("CC", aData.getCcField());
		parameters.put("EXCEPTION", aData.getStackTrace());
		parameters.put("SUCCESSFUL_ENTRY_COUNT", aData.getSuccessfulEntryCount());
		parameters.put("FAILED_ENTRY_COUNT", failedEntryCount);
		parameters.put("FAILED_LINE_NUMBERS", StringUtils.join(failedLineNumbers, ", "));
		parameters.put("ADDITIONAL_INFORMATION", aData.getAdditionalInformation());
		parameters.put("OPERATION_DURATION", aData.getOperationDuration());

		return parameters;
	}

	@Override
	protected BCiEmailConfigurationITO doPrepareEmailConfiguration(BCiExternalSystemNotificationEmailDataOTO aMailData) {
		BCigdEmailConfigurationITO aEmailConfigurationITO = (BCigdEmailConfigurationITO) super.doPrepareEmailConfiguration(aMailData);
		aEmailConfigurationITO.setHighPriority(aMailData.isHighPriority());
		return aEmailConfigurationITO;
	}
}
