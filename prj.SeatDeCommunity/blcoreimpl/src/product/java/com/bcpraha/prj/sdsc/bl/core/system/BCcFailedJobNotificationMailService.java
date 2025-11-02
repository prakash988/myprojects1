package com.bcpraha.prj.sdsc.bl.core.system;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdsc.bl.common.to.system.BCiFailedJobNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.system.BCiFailedJobNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.mail.BCcAbstractSeatdescMailService;

/**
 * <p>
 * Title: {@link BCcFailedJobNotificationMailService}
 * </p>
 * <p>
 * Description: Failed Job Notification Mail Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.09.2019 13:53
 */
@Service
public class BCcFailedJobNotificationMailService extends BCcAbstractSeatdescMailService<BCiFailedJobNotificationMailDataOTO>
		implements BCiFailedJobNotificationMailService {

	@Autowired
	private BCiFailedJobNotificationEmailConfigurationTemplateITO failedJobNotificationEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiFailedJobNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiFailedJobNotificationMailDataOTO aData) {

		String exceptionString = Arrays.stream(aData.getException().getStackTrace())
				.map(StackTraceElement::toString)
				.collect(Collectors.joining("\n"));

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("JOB_NAME", aData.getJobName());
		parameters.put("SERVER_INFO", aData.getServerInfo());
		parameters.put("EXCEPTION", exceptionString);

		return parameters;
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return failedJobNotificationEmailConfigurationTemplateITO;
	}
}
