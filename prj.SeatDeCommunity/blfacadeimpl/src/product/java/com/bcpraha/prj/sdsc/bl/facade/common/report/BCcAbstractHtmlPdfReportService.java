package com.bcpraha.prj.sdsc.bl.facade.common.report;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.regex.Matcher;

import org.apache.commons.lang3.StringUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.safety.Safelist;
import org.springframework.beans.factory.annotation.Autowired;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.resmng.BCxResourceException;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.lowagie.text.DocumentException;

/**
 * <p>
 * Title: {@link BCcAbstractHtmlPdfReportService}
 * </p>
 * <p>
 * Description: Abstract html pdf report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.11.2017 10:10
 */
public abstract class BCcAbstractHtmlPdfReportService<T extends BCiOutputDataObject> implements BCiCommonReportService<T> {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	public BCiDocumentOTO generate(BCiReportDataCommand<T> aReportDataCommand) {

		String htmlBody = generateHtmlBody(aReportDataCommand.getData());
		String htmlHeader = generateHtmlHeader(aReportDataCommand);

		String html = composeHtmlStructure(htmlBody, htmlHeader);

		ITextRenderer renderer = new ITextRenderer();
		renderer.getSharedContext().setReplacedElementFactory(new BCcHtmlPdfReportImageReplacedElementFactory(
				renderer.getOutputDevice(),
				applicationLinkProvider,
				daoManager));
		renderer.setDocumentFromString(html);
		renderer.layout();

		try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
			renderer.createPDF(os);
			BCiDocumentOTO documentOTO = createDocumentDescriptor(os.toByteArray(), aReportDataCommand);
			return documentOTO;
		}
		catch (IOException | DocumentException aE) {
			throw new IllegalArgumentException(aE);
		}
	}

	protected String cleanCode(String aHtml) {
		Document.OutputSettings outputSettings = new Document.OutputSettings()
				.syntax(Document.OutputSettings.Syntax.xml)
				.charset(StandardCharsets.UTF_8)
				.prettyPrint(false);

		Safelist safelist = Safelist.relaxed();
		safelist.addTags("meta");
		safelist.removeProtocols("img", "src", "http", "https");
		safelist.addAttributes(":all", "style");
		safelist.addAttributes(":all", "class");

		String cleanHtml = Jsoup.clean(
				aHtml,
				"",
				safelist.preserveRelativeLinks(true),
				outputSettings);

		return cleanHtml;
	}

	protected String composeHtmlStructure(String aHtmlBody, String aHtmlHeader) {

		String body = StringUtils.defaultIfEmpty(cleanCode(aHtmlBody), "");
		String header = StringUtils.defaultIfEmpty(aHtmlHeader, "");

		String html =
				"<!DOCTYPE html><html>"
						+ header
						+ "<body>"
						+ body
						+ "</body></html>";

		return html;
	}

	protected abstract String generateHtmlBody(T aReportData);

	protected abstract String generateHtmlHeader(BCiReportDataCommand<T> aDataCommand);

	protected abstract String getReportName(BCiReportDataCommand<T> aDataCommand);

	protected BCiDocumentOTO createDocumentDescriptor(byte[] aDocumentData, BCiReportDataCommand<T> aReportDataCommand) {

		BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
		documentOTO.setDocumentData(aDocumentData);
		documentOTO.setDocumentExtension("pdf");
		documentOTO.setDocumentName(getReportName(aReportDataCommand));

		return documentOTO;
	}

	protected String resolveTemplatePath(String aRootPath, String aTemplateName) {
		return aRootPath + "\\" + aTemplateName;
	}

	protected String loadHtmlTemplateBody(String aHtmlTemplatePath) {

		String body = null;
		if (StringUtils.isNotEmpty(aHtmlTemplatePath)) {

			StringBuilder sb = new StringBuilder();
			InputStream is = null;
			try {
				is = BCsStreamUtils.loadStream(null, aHtmlTemplatePath, true);
				BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
				while (br.ready()) {
					sb.append(br.readLine());
				}
			}
			catch (IOException e) {
				throw new BCxResourceException("The HTML template could not have been loaded!");
			}
			finally {
				BCsStreamUtils.closeStream(is);
			}
			body = sb.toString();
		}

		return body;
	}

	protected String applyParameters(String aText, Map<String, Object> aParameters) {
		String resultText = aText;
		if (resultText != null) {
			for (Map.Entry<String, Object> entry : aParameters.entrySet()) {
				if (resultText.contains("{" + entry.getKey() + "}")) {
					Object value = entry.getValue();
					String escapedValue = value == null ? "" : Matcher.quoteReplacement(value.toString());
					resultText = resultText.replaceAll("\\{" + entry.getKey() + "}", escapedValue);
				}
			}
		}
		return resultText;
	}

}
