package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcAbstractHtmlPdfReportService;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionTocDocumentReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionTocDocumentReportItemOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionTocDocumentReportService}
 * </p>
 * <p>
 * Description: Promote action toc document report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 08.09.2022 15:41
 */
@Service
public class BCcPromoteActionTocDocumentReportService
		extends BCcAbstractHtmlPdfReportService<BCiPromoteActionTocDocumentReportDataOTO>
		implements BCiPromoteActionTocDocumentReportService {

	private static final String TEMPLATE_ROOT_DIRECTORY = "com/bcpraha/prj/sdbp/bl/facade/planning/monetary/toc/";
	private static final String REPORT_TEMPLATE_PATH = TEMPLATE_ROOT_DIRECTORY + "toc_document_report_template.html";
	private static final String ITEM_TEMPLATE_PATH = TEMPLATE_ROOT_DIRECTORY + "toc_document_item_template.html";
	private static final String HEAD_TEMPLATE_PATH = TEMPLATE_ROOT_DIRECTORY + "head_template.html";
	private static final String LOGO_PATH = TEMPLATE_ROOT_DIRECTORY + "logo_%s.png";

	@Override
	protected String generateHtmlBody(BCiPromoteActionTocDocumentReportDataOTO aReportData) {
		String template = loadHtmlTemplateBody(REPORT_TEMPLATE_PATH);

		StringBuilder dataHtml = new StringBuilder();
		for (BCiPromoteActionTocDocumentReportItemOTO reportItemOTO : aReportData.getItemList()) {

			String itemHtml = resolveReportItemHtml(reportItemOTO);
			dataHtml.append(itemHtml);
		}

		Date validSince = aReportData.getPromoteActionVersionValidSince();
		Date validUntil = aReportData.getPromoteActionVersionValidUntil();

		String validSinceFormat = !Objects.equals(
				BCsDateTimeUtils.createYearOfDate(
						validSince,
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale()),
				BCsDateTimeUtils.createYearOfDate(
						validUntil,
						LocaleContextHolder.getTimeZone(),
						LocaleContextHolder.getLocale())) ? "dd. MMMM yyyy" : "dd. MMMM";

		String validSinceString = BCsCommonUtils.formatDateTime(
				validSince,
				validSinceFormat,
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		String validUntilString = BCsCommonUtils.formatDateTime(
				aReportData.getPromoteActionVersionValidUntil(),
				"dd. MMMM yyyy",
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());
		String changedAtDateString = BCsCommonUtils.formatShortDate(
				aReportData.getChangedAt(),
				LocaleContextHolder.getTimeZone(),
				LocaleContextHolder.getLocale());

		Map<String, Object> parameters = new HashMap<>();
		parameters.put("PROMOTE_ACTION_NAME", aReportData.getPromoteActionName());
		parameters.put("DESCRIPTION", aReportData.getDescription());
		parameters.put("VALID_SINCE", validSinceString);
		parameters.put("VALID_UNTIL", validUntilString);
		parameters.put("VERSION_NUMBER", String.format("%02d", aReportData.getPromoteActionVersionNumber()));
		parameters.put("CHANGED_AT", changedAtDateString);
		parameters.put("DOCUMENT_TYPE", resolveDocumentTypeString(aReportData.getDocumentType()));
		parameters.put("DATA", dataHtml.toString());
		parameters.put("LOGO_PATH", resolveLogoPath(aReportData.getPromoteActionCarBrand()));

		String html = applyParameters(template, parameters);
		return html;
	}

	private String resolveReportItemHtml(BCiPromoteActionTocDocumentReportItemOTO aReportItemOTO) {
		String itemTemplate = loadHtmlTemplateBody(ITEM_TEMPLATE_PATH);

		Map<String, Object> parameters = new HashMap<>();
		parameters.put("CATEGORY_NAME", aReportItemOTO.getCategoryName());
		parameters.put("FORMATTED_TEXT", aReportItemOTO.getFormattedText());

		String itemHtml = applyParameters(itemTemplate, parameters);
		return itemHtml;
	}

	private String resolveDocumentTypeString(BCnPromoteActionSectionDocumentType aDocumentType) {

		String documentTypeString;
		if (BCnPromoteActionSectionDocumentType.INTERNAL.equals(aDocumentType)) {
			documentTypeString = BCsLocalizator.getText(BCrgSDBPBundle.FACADE_PROMOTEACTIONTOCDOCUMENTSERVICE_INTERNALDOCUMENTTYPE);
		}
		else if (BCnPromoteActionSectionDocumentType.DEALER.equals(aDocumentType)) {
			documentTypeString = BCsLocalizator.getText(BCrgSDBPBundle.FACADE_PROMOTEACTIONTOCDOCUMENTSERVICE_INTERNALDOCUMENTTYPE1);
		}
		else if (BCnPromoteActionSectionDocumentType.CUSTOMER.equals(aDocumentType)) {
			documentTypeString = BCsLocalizator.getText(BCrgSDBPBundle.FACADE_PROMOTEACTIONTOCDOCUMENTSERVICE_INTERNALDOCUMENTTYPE2);
		}
		else {
			throw new IllegalArgumentException("Unsupported document type [" + aDocumentType + "]!");
		}

		return documentTypeString;
	}

	private String resolveLogoPath(BCnPromoteActionCarBrand aPromoteActionCarBrand) {
		return String.format(LOGO_PATH, aPromoteActionCarBrand.getText().toLowerCase());
	}

	@Override
	protected String generateHtmlHeader(BCiReportDataCommand<BCiPromoteActionTocDocumentReportDataOTO> aDataCommand) {
		String headerTemplate = loadHtmlTemplateBody(HEAD_TEMPLATE_PATH);
		return headerTemplate;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiPromoteActionTocDocumentReportDataOTO> aDataCommand) {
		BCiPromoteActionTocDocumentReportDataOTO dataOTO = aDataCommand.getData();

		String documentName;
		if (BCnPromoteActionSectionDocumentType.INTERNAL.equals(dataOTO.getDocumentType())) {
			documentName = BCsLocalizator.getText(BCrgSDBPBundle.FACADE_PROMOTEACTIONTOCDOCUMENTSERVICE_INTERNALDOCUMENTNAME);
		}
		else if (BCnPromoteActionSectionDocumentType.DEALER.equals(dataOTO.getDocumentType())) {
			documentName = BCsLocalizator.getText(BCrgSDBPBundle.FACADE_PROMOTEACTIONTOCDOCUMENTSERVICE_DEALERDOCUMENTNAME);
		}
		else if (BCnPromoteActionSectionDocumentType.CUSTOMER.equals(dataOTO.getDocumentType())) {
			documentName = BCsLocalizator.getText(BCrgSDBPBundle.FACADE_PROMOTEACTIONTOCDOCUMENTSERVICE_CUSTOMERDOCUMENTNAME);
		}
		else {
			throw new IllegalArgumentException("Unsupported document type [" + dataOTO.getDocumentType() + "]!");
		}

		return documentName;
	}
}