package com.bcpraha.prj.sdsc.bl.core.community.forum;

import java.util.Locale;
import java.util.Map;

import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.mail.BCcgdEmailConfigurationOTO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationOTO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTO;
import com.bcpraha.common.common.mail.BCiEmailConfigurationTemplateITO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.mail.BCiMailDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCiForumArticleComplaintEmailConfigurationTemplateITO;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCiForumArticleComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.common.mail.BCcAbstractSeatdescMailService;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;

/**
 * <p>
 * Title: {@link BCcForumArticleComplaintMailService}
 * </p>
 * <p>
 * Description: Forum article complaint mail service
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
 * @date 16. 12. 2016 14:52:03
 */
@Service
public class BCcForumArticleComplaintMailService extends BCcAbstractSeatdescMailService<BCiForumArticleComplaintMailDataOTO>
		implements BCiForumArticleComplaintMailService {

	@Autowired
	private BCiForumArticleComplaintEmailConfigurationTemplateITO forumArticleComplaintEmailConfigurationTemplateITO;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	public void sendEmail(BCiMailDataCommand<BCiForumArticleComplaintMailDataOTO> aMailDataCommand) {
		super.doSend(aMailDataCommand);
	}

	@Override
	protected Map<String, Object> initializeParameters(BCiForumArticleComplaintMailDataOTO aData) {

		Locale locale = BCsCommonUtils.resolveLocale(LocaleContextHolder.getLocale(), aData.getDepartment());

		Map<String, Object> parameters = super.initializeParameters(aData);
		parameters.put(
				"APPLICATION_NAME",
				BCsLocalizator.getText(BCrgSDSCBundle.CORE_EMAIL_APPLICATIONNAME, locale));
		parameters.put("FORUM", aData.getForumName());
		parameters.put("TOPIC", aData.getForumTopicName());
		parameters.put("AUTHOR", aData.getAuthorName());

		String articleText = Jsoup.parse(aData.getArticleText()).text();
		parameters.put("ARTICLE", articleText);

		String articleCreatedAt = BCsCommonUtils.formatShortDateAndTime(
				aData.getArticleCreatedAt(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		parameters.put("CREATED_AT", articleCreatedAt);

		String articleUrl = applicationLinkProvider.createForumTopicArticleLink(
				aData.getForumTopicId(),
				aData.getArticleId(),
				aData.getDepartment());
		parameters.put("URL", articleUrl);

		return parameters;
	}

	@Override
	protected BCiEmailConfigurationTemplateITO getEmailConfigurationTemplate() {
		return forumArticleComplaintEmailConfigurationTemplateITO;
	}

	@Override
	public BCiEmailConfigurationOTO prepareEmailConfiguration(BCiForumArticleComplaintMailDataOTO aForumArticleComplaintMailDataOTO) {
		BCiEmailConfigurationTO emailConfigurationTO = super.doPrepareEmailConfiguration(aForumArticleComplaintMailDataOTO);

		BCiEmailConfigurationOTO emailConfigurationOTO = BCsBeanUtils.copyObjectProperties(
				BCcgdEmailConfigurationOTO.class,
				emailConfigurationTO);

		return emailConfigurationOTO;
	}
}
