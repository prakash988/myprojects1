package com.bcpraha.prj.sdsc.bl.facade.community.report;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.report.BCcAbstractHtmlPdfReportService;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportDataTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicReportGroupItemOTO;

/**
 * <p>
 * Title: {@link BCcForumTopicArticleReportService}
 * </p>
 * <p>
 * Description: Forum topic article report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.11.2017 10:40
 */
@Service
public class BCcForumTopicArticleReportService extends BCcAbstractHtmlPdfReportService<BCiForumTopicArticleReportDataTO>
		implements BCiForumTopicArticleReportService {

	private static final String TEMPLATE_ROOT_DIRECTORY = "com/bcpraha/prj/sdsc/bl/facade/htmlreport/community/forumtopicarticle/";
	private static final String REPORT_TEMPLATE_PATH = TEMPLATE_ROOT_DIRECTORY + "forum_topic_article_report_template.html";
	private static final String GROUP_TEMPLATE_PATH = TEMPLATE_ROOT_DIRECTORY + "forum_topic_group_template.html";
	private static final String ARTICLE_TEMPLATE_PATH = TEMPLATE_ROOT_DIRECTORY + "article_report_template.html";
	private static final String HEAD_TEMPLATE_PATH = TEMPLATE_ROOT_DIRECTORY + "head_template.html";

	@Override
	protected String generateHtmlBody(BCiForumTopicArticleReportDataTO aReportData) {
		String template = loadHtmlTemplateBody(REPORT_TEMPLATE_PATH);

		String dataHtml = resolveReportDataHtml(aReportData);

		String startDate = BCsCommonUtils.formatShortDate(
				aReportData.getStartDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		String endDate = BCsCommonUtils.formatShortDate(
				aReportData.getEndDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		Map<String, Object> parameters = new HashMap<>();
		parameters.put("START_DATE", startDate);
		parameters.put("END_DATE", endDate);
		parameters.put("DATA", dataHtml);

		String html = applyParameters(template, parameters);
		return html;
	}

	private String resolveReportDataHtml(BCiForumTopicArticleReportDataTO aReportData) {
		String groupTemplate = loadHtmlTemplateBody(GROUP_TEMPLATE_PATH);
		String articleTemplate = loadHtmlTemplateBody(ARTICLE_TEMPLATE_PATH);

		StringBuilder sbGroup = new StringBuilder();
		for (BCiForumTopicReportGroupItemOTO forumTopicReportGroupItemOTO : aReportData.getItemList()) {
			Map<String, Object> groupParameters = new HashMap<>();
			groupParameters.put("FORUM", forumTopicReportGroupItemOTO.getForumName());
			groupParameters.put("TOPIC", forumTopicReportGroupItemOTO.getForumTopicName());
			groupParameters.put("CATEGORY", forumTopicReportGroupItemOTO.getForumCategoryName());

			StringBuilder sbArticle = new StringBuilder();
			for (BCiForumTopicArticleReportItemOTO articleReportItemOTO : forumTopicReportGroupItemOTO.getItemList()) {
				Map<String, Object> articleParameters = new HashMap<>();

				String articleCreatedAt = BCsCommonUtils.formatShortDateAndTime(
						articleReportItemOTO.getArticleChangedAt(),
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale());

				articleParameters.put("CHANGED_AT", articleCreatedAt);
				articleParameters.put("AUTHOR", articleReportItemOTO.getAuthorName());
				articleParameters.put("ARTICLE", articleReportItemOTO.getArticleText());

				String articleHtml = applyParameters(articleTemplate, articleParameters);
				sbArticle.append(articleHtml);

			}
			groupParameters.put("ARTICLE_LIST", sbArticle.toString());

			String groupHtml = applyParameters(groupTemplate, groupParameters);
			sbGroup.append(groupHtml);
		}

		return sbGroup.toString();
	}

	@Override
	protected String generateHtmlHeader(BCiReportDataCommand<BCiForumTopicArticleReportDataTO> aDataCommand) {
		String headerTemplate = loadHtmlTemplateBody(HEAD_TEMPLATE_PATH);
		return headerTemplate;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiForumTopicArticleReportDataTO> aDataCommand) {

		BCiForumTopicArticleReportDataTO forumTopicArticleReportDataTO = aDataCommand.getData();

		String startDate = BCsCommonUtils.formatShortDate(
				forumTopicArticleReportDataTO.getStartDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		String endDate = BCsCommonUtils.formatShortDate(
				forumTopicArticleReportDataTO.getEndDate(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		return "Tagesreport_Verkäufer_Community_" + startDate + "-" + endDate;
	}
}
