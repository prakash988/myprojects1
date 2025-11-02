package com.bcpraha.prj.sdsc.bl.core.community.common;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationITO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.to.community.common.BCiCommunityNotificationEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.common.BCiCommunityNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCiForumTopicMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.mail.BCcAbstractSeatdescMailService;

/**
 * <p>
 * Title: {@link BCcCommunityNotificationMailService}
 * </p>
 * <p>
 * Description: Community notification mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 19. 12. 2016 9:30:37
 */
@Service
public class BCcCommunityNotificationMailService extends BCcAbstractSeatdescMailService<BCiCommunityNotificationMailDataOTO>
		implements BCiCommunityNotificationMailService {

	@Autowired
	private BCiCommunityNotificationEmailConfigurationTemplateITO communityNotificationEmailConfigurationTemplateITO;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiCommunityNotificationMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiCommunityNotificationMailDataOTO aData) {

		List<BCiForumTopicMailDataOTO> forumTopicList = aData.getForumTopicList();
		String articleHtmlTemplate = loadHtmlTemplateBody(communityNotificationEmailConfigurationTemplateITO.getTopicHtmlTemplatePath());

		String topicList = forumTopicList.stream().map(e -> {
			Map<String, Object> articleParameters = new HashMap<>();
			articleParameters.put("FORUM", e.getForumName());
			articleParameters.put("TOPIC", e.getForumTopicName());
			articleParameters.put("CATEGORY", e.getForumCategoryName());

			String article = super.applyParameters(articleHtmlTemplate, articleParameters);
			return article;

		}).sorted(String::compareToIgnoreCase).collect(Collectors.joining());

		Locale locale = BCsCommonUtils.resolveLocale(LocaleContextHolder.getLocale(), aData.getDepartment());
		String applicationName = BCsLocalizator.getText(BCrgSDSCBundle.CORE_EMAIL_APPLICATIONNAME, locale);
		String signature = BCsLocalizator.getText(BCrgSDSCBundle.CORE_COMMUNITY_NOTIFICATION_SIGNATURE, locale);

		String startDate = BCsCommonUtils.formatShortDate(
				aData.getStartDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		String endDate = BCsCommonUtils.formatShortDate(
				aData.getEndDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		Map<String, Object> bodyParameters = new HashMap<>();

		bodyParameters.put("APPLICATION_NAME", applicationName);
		bodyParameters.put("SIGNATURE", signature);
		bodyParameters.put("START_DATE", startDate);
		bodyParameters.put("END_DATE", endDate);
		bodyParameters.put("TOPIC_LIST", topicList);

		String bodyHtmlTemplatePath = forumTopicList.isEmpty()
				? communityNotificationEmailConfigurationTemplateITO.getNoArticleHtmlTemplatePath()
				: communityNotificationEmailConfigurationTemplateITO.getHtmlTemplatePath();

		String body = resolveHtmlTemplateBody(bodyHtmlTemplatePath, bodyParameters);

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put("APPLICATION_NAME", applicationName);
		parameters.put("BODY", body);
		parameters.put("START_DATE", startDate);
		parameters.put("END_DATE", endDate);
		parameters.put("BCC", aData.getBcc());

		return parameters;
	}

	@Override
	protected BCiEmailConfigurationITO doPrepareEmailConfiguration(BCiCommunityNotificationMailDataOTO aMailData) {
		BCiEmailConfigurationITO emailConfigurationITO = super.doPrepareEmailConfiguration(aMailData);
		BCiDocumentOTO documentOTO = aMailData.getReport();
		if (documentOTO != null) {
			attachDocuments(emailConfigurationITO, documentOTO);
		}

		return emailConfigurationITO;
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return communityNotificationEmailConfigurationTemplateITO;
	}

}
