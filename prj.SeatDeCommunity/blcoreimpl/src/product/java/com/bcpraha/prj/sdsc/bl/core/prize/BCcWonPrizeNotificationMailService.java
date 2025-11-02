package com.bcpraha.prj.sdsc.bl.core.prize;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiWonPrizeNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiWonPrizeNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.mail.BCcAbstractSeatdescMailService;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;

/**
 * <p>
 * Title: {@link BCcWonPrizeNotificationMailService}
 * </p>
 * <p>
 * Description: Won Prize Notification Mail Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 24.05.2019 10:37
 */
@Service
public class BCcWonPrizeNotificationMailService extends BCcAbstractSeatdescMailService<BCiWonPrizeNotificationMailDataOTO>
		implements BCiWonPrizeNotificationMailService {

	@Autowired
	private BCiWonPrizeNotificationEmailConfigurationTemplateITO wonPrizeNotificationEmailConfigurationTemplateITO;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiWonPrizeNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiWonPrizeNotificationMailDataOTO aData) {

		Map<String, Object> bodyParameters = new HashMap<>();

		bodyParameters.put("FIRST_NAME", aData.getFirstName());
		bodyParameters.put("LAST_NAME", aData.getLastName());
		bodyParameters.put("URL", applicationLinkProvider.createSalesmanPrizeLink(aData.getDepartment()));

		String body = super.resolveHtmlTemplateBody(wonPrizeNotificationEmailConfigurationTemplateITO.getHtmlTemplatePath(), bodyParameters);

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("BODY", body);
		parameters.put("TO", aData.getTo());

		return parameters;
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return wonPrizeNotificationEmailConfigurationTemplateITO;
	}
}
