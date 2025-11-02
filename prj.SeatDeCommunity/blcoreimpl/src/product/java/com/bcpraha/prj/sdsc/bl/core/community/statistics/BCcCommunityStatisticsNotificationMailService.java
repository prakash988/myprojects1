package com.bcpraha.prj.sdsc.bl.core.community.statistics;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.to.community.statistics.BCiCommunityStatisticsNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.statistics.BCiCommunityStatisticsNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.mail.BCcAbstractSeatdescMailService;

/**
 * <p>
 * Title: {@link BCcCommunityStatisticsNotificationMailService}
 * </p>
 * <p>
 * Description: Community statistics notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 27. 1. 2017 13:47:51
 */
@Service
public class BCcCommunityStatisticsNotificationMailService extends
		BCcAbstractSeatdescMailService<BCiCommunityStatisticsNotificationMailDataOTO> implements BCiCommunityStatisticsNotificationMailService {

	@Autowired
	private BCiCommunityStatisticsNotificationEmailConfigurationTemplateITO communityWeeklyNotificationEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiCommunityStatisticsNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiCommunityStatisticsNotificationMailDataOTO aData) {

		String body = resolveHtmlTemplateBody(communityWeeklyNotificationEmailConfigurationTemplateITO.getHtmlTemplatePath(), null);

		int week = BCsCommonUtils.resolveWeek(aData.getStartDate(), LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("BODY", body);
		parameters.put("WEEK", week);

		return parameters;
	}

	@Override
	protected BCiEmailConfigurationITO doPrepareEmailConfiguration(BCiCommunityStatisticsNotificationMailDataOTO aMailData) {
		BCiEmailConfigurationITO emailConfigurationITO = super.doPrepareEmailConfiguration(aMailData);
		attachDocuments(emailConfigurationITO, aMailData.getReport());

		return emailConfigurationITO;
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return communityWeeklyNotificationEmailConfigurationTemplateITO;
	}
}
