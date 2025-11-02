package com.bcpraha.prj.sdsc.bl.core.prize;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeRefusalDeadlineNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.prize.BCiPrizeRefusalDeadlineNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.mail.BCcAbstractSeatdescMailService;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeNotificationEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcEmailEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPrizeRefusalDeadlineNotificationService}
 * </p>
 * <p>
 * Description: Prize Refusal Deadline Notification Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 27.05.2019 9:26
 */
@Service
public class BCcPrizeRefusalDeadlineNotificationService
		extends BCcAbstractSeatdescMailService<BCiPrizeRefusalDeadlineNotificationMailDataOTO>
		implements BCiPrizeRefusalDeadlineNotificationService {

	@Autowired
	private BCiPrizeRefusalDeadlineNotificationEmailConfigurationTemplateITO prizeRefusalDeadlineNotificationEmailConfigurationTemplateITO;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiPrizeRefusalDeadlineNotificationMailDataOTO> aMailDataCommand) {
		doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiPrizeRefusalDeadlineNotificationMailDataOTO aData) {

		int remainingDaysCount = aData.getPrizeRefusalDeadlineNotificationType().getRemainingDaysCount();
		StringBuilder remainingDaysCountBuilder = new StringBuilder();
		remainingDaysCountBuilder.append(remainingDaysCount);
		if (remainingDaysCount == 1) {
			remainingDaysCountBuilder.append(" Tage");
		}
		else {
			remainingDaysCountBuilder.append(" Tagen");
		}
		String remainingDaysCountString = remainingDaysCountBuilder.toString();

		Map<String, Object> bodyParameters = new HashMap<>();

		bodyParameters.put("FIRST_NAME", aData.getFirstName());
		bodyParameters.put("LAST_NAME", aData.getLastName());
		bodyParameters.put("URL", applicationLinkProvider.createSalesmanPrizeLink(aData.getDepartment()));
		bodyParameters.put("REMAINING_DAYS_COUNT", remainingDaysCountString);

		String body = super.resolveHtmlTemplateBody(
				prizeRefusalDeadlineNotificationEmailConfigurationTemplateITO.getHtmlTemplatePath(),
				bodyParameters);

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("BODY", body);
		parameters.put("TO", aData.getTo());
		parameters.put("REMAINING_DAYS_COUNT", remainingDaysCountString);

		return parameters;
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return prizeRefusalDeadlineNotificationEmailConfigurationTemplateITO;
	}

	@Override
	protected void afterSendEmail(
			BCiEmailConfigurationITO aEmailConfigurationITO,
			BCiPrizeRefusalDeadlineNotificationMailDataOTO aMailData) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcPrizeEO prizeEO = prizeDAO.getPrize(aMailData.getPrizeId(), LockMode.NONE);
		BCcUserEO userEO = systemDAO.getUser(aMailData.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcEmailEO emailEO = new BCcEmailEO();
		emailEO.setBody(aEmailConfigurationITO.getBody());
		emailEO.setEmailBcc(aEmailConfigurationITO.getBccField());
		emailEO.setEmailCc(aEmailConfigurationITO.getCcField());
		emailEO.setEmailFrom(aEmailConfigurationITO.getFromField());
		emailEO.setEmailTo(aEmailConfigurationITO.getToField());
		emailEO.setSubject(aEmailConfigurationITO.getSubject());

		BCcPrizeNotificationEO prizeNotificationEO = new BCcPrizeNotificationEO();
		prizeNotificationEO.setEmail(emailEO);
		prizeNotificationEO.setPrizeRefusalDeadlineNotificationType(aMailData.getPrizeRefusalDeadlineNotificationType());
		prizeNotificationEO.setPrize(prizeEO);
		prizeNotificationEO.setSentAt(currentDate);
		prizeNotificationEO.setSentBy(userEO);

		systemDAO.insertEmail(emailEO);
		prizeDAO.insertPrizeNotification(prizeNotificationEO);
	}
}
