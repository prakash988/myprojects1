package com.bcpraha.prj.psafs.bl.core.extsys;

import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCigdEmailConfigurationITO;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemNotificationEmailDataOTO;
import com.bcpraha.prj.psafs.bl.core.common.mail.BCcAbstractPsafsMailService;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcEmailEO;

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
public class BCcExternalSystemNotificationMailService extends BCcAbstractPsafsMailService<BCiExternalSystemNotificationEmailDataOTO>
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

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("OPERATION_NAME", aData.getOperationName());
		parameters.put("USER_NAME", aData.getUserName());
		parameters.put("CC", aData.getCcField());
		parameters.put("EXCEPTION", aData.getStackTrace());
		parameters.put("P_SUCCESSFUL_ENTRY_COUNT", aData.getPeugeotSuccessfulEntryCount());
		parameters.put("P_FAILED_ENTRY_COUNT", aData.getPeugeotFailedLineNumbers().length);
		parameters.put("P_FAILED_LINE_NUMBERS", StringUtils.join(aData.getPeugeotFailedLineNumbers(), ", "));
		parameters.put("C_SUCCESSFUL_ENTRY_COUNT", aData.getCitroenSuccessfulEntryCount());
		parameters.put("C_FAILED_ENTRY_COUNT", aData.getCitroenFailedLineNumbers().length);
		parameters.put("C_FAILED_LINE_NUMBERS", StringUtils.join(aData.getCitroenFailedLineNumbers(), ", "));
		parameters.put("D_SUCCESSFUL_ENTRY_COUNT", aData.getDsSuccessfulEntryCount());
		parameters.put("D_FAILED_ENTRY_COUNT", aData.getDsFailedLineNumbers().length);
		parameters.put("D_FAILED_LINE_NUMBERS", StringUtils.join(aData.getDsFailedLineNumbers(), ", "));
		parameters.put("ADDITIONAL_INFORMATION", aData.getAdditionalInformation());
		parameters.put("OPERATION_DURATION", aData.getOperationDuration());

		return parameters;
	}

	@Override
	protected void afterSendEmail(BCiEmailConfigurationITO aEmailConfigurationITO, BCiExternalSystemNotificationEmailDataOTO aMailData) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcEmailEO emailEO = resolveEmailEO(new BCcEmailEO(), aEmailConfigurationITO);
		systemDAO.insertEmail(emailEO);
	}

	@Override
	protected BCiEmailConfigurationITO doPrepareEmailConfiguration(BCiExternalSystemNotificationEmailDataOTO aMailData) {
		BCigdEmailConfigurationITO aEmailConfigurationITO = (BCigdEmailConfigurationITO) super.doPrepareEmailConfiguration(aMailData);
		aEmailConfigurationITO.setHighPriority(aMailData.isHighPriority());
		return aEmailConfigurationITO;
	}
}
