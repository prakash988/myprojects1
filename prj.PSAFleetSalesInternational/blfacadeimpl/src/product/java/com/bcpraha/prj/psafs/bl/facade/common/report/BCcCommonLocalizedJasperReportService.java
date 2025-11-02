package com.bcpraha.prj.psafs.bl.facade.common.report;

import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormatSymbols;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiCommonLocalizedReportDataOTO;

/**
 * <p>
 * Title: {@link BCcCommonLocalizedJasperReportService}
 * </p>
 * <p>
 * Description: Abstract report service implementation handling report generation and storing of
 * documents into the database.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 464 $
 * @date 13.5.2013 17:41:41
 */
public abstract class BCcCommonLocalizedJasperReportService<T extends BCiCommonLocalizedReportDataOTO>
		extends BCcAbstractPsafsJasperReportService<T> implements BCiCommonLocalizedReportService<T> {

	@Override
	public Set<String> getSupportedTemplateLanguageCodeSet(
			String aTemplateMarketCode,
			boolean aIsDefaultTemplateSupported,
			Set<String> aAvailableLanguageCodeSet) {

		Set<String> supportedLanguageCodeSet = new HashSet<>();

		for (String languageCode : aAvailableLanguageCodeSet) {

			InputStream inputStream = loadReportAsStream(aTemplateMarketCode, languageCode, false);
			try {
				if (inputStream != null) {
					supportedLanguageCodeSet.add(languageCode);
				}
				else if (aIsDefaultTemplateSupported) {
					inputStream = loadReportAsStream(null, languageCode, false);
					if (inputStream != null) {
						supportedLanguageCodeSet.add(languageCode);
					}
				}
			}
			finally {
				BCsStreamUtils.closeStream(inputStream);
			}
		}

		return supportedLanguageCodeSet;
	}

	@Override
	public String getTemplateMarketCode(String aTemplateMarketCode, String aTemplateLanguageCode) {

		InputStream inputStream = loadReportAsStream(aTemplateMarketCode, aTemplateLanguageCode, false);
		try {
			if (inputStream != null) {
				return aTemplateMarketCode;
			}
			else {
				inputStream = loadReportAsStream(null, aTemplateLanguageCode, false);
				if (inputStream != null) {
					return null;
				}
			}
		}
		finally {
			BCsStreamUtils.closeStream(inputStream);
		}

		throw new IllegalArgumentException(
				"There is not template for the template market [" + aTemplateMarketCode + "] and the language [" + aTemplateLanguageCode + "]!");
	}

	@Override
	protected InputStream loadReportAsAstream(BCiReportDataCommand<T> aReportDataCommand) {

		T data = aReportDataCommand.getData();
		return loadReportAsStream(data.getTemplateMarketCode(), data.getTemplateLanguageCode(), true);
	}

	private InputStream loadReportAsStream(String aTemplateMarketCode, String aTemplateLanguageCode, boolean aThrowException) {
		try {
			return this.getResourceLoader().getResourceAsStream(
					"classpath:" + this.resolveLocalizationDirectory(this.getSubreportDirectory(), aTemplateMarketCode, aTemplateLanguageCode)
							+ this.getReportTemplateFileName());
		}
		catch (IOException e) {
			if (aThrowException) {
				throw new IllegalArgumentException(e);
			}
			return null;
		}
	}

	@Override
	protected final InputStream loadReportAsAstream() {
		throw new UnsupportedOperationException();
	}

	@Override
	protected Map<String, Object> initializeReportParameters(BCiReportDataCommand<T> aReportDataCommand) {
		T data = aReportDataCommand.getData();

		Locale locale = LocaleUtils.toLocale(data.getLanguageCode());
		TimeZone timeZone = TimeZone.getTimeZone(data.getTimeZoneID());

		Map<String, Object> parameters = new HashMap<>();
		/* HPTASK simon.kohout 28.05.2021 14:59 create constants... */
		parameters.put("SUBREPORT_DIR", this.resolveLocalizationDirectory(this.getSubreportDirectory(), aReportDataCommand));
		parameters.put("REPORT_LOCALE", locale);
		parameters.put("REPORT_TIME_ZONE", timeZone);
		parameters.put("MONTH_NAMES", new DateFormatSymbols(locale).getShortMonths());

		return parameters;
	}

	@Override
	protected final Map<String, Object> initializeReportParameters() {
		throw new UnsupportedOperationException();
	}

	@Override
	protected final Locale getLocale() {
		throw new UnsupportedOperationException();
	}

	@Override
	protected final TimeZone getTimeZone() {
		throw new UnsupportedOperationException();
	}

	@Override
	protected String getSubreportDirectory() {
		return this.getRootDirectory();
	}

	protected String resolveLocalizationDirectory(String aDirectory, String aTemplateMarketCode, String aTemplateLanguageCode) {

		String path = aDirectory == null ? "" : aDirectory;

		if (StringUtils.isNotEmpty(aTemplateMarketCode)) {
			path = path + aTemplateMarketCode + "/";
		}
		else {
			path = path + "common/";
		}

		if (StringUtils.isNotEmpty(aTemplateLanguageCode)) {
			path = path + aTemplateLanguageCode + "/";
		}
		else {
			path = path + resolveDefaultLanguageCode() + "/";
		}
		return StringUtils.lowerCase(path);
	}

	protected String resolveLocalizationDirectory(String aDirectory, BCiReportDataCommand<T> aReportDataCommand) {

		T data = aReportDataCommand.getData();
		return resolveLocalizationDirectory(aDirectory, data.getTemplateMarketCode(), data.getTemplateLanguageCode());
	}

	protected String resolveDefaultLanguageCode() {
		return "en";
	}

}
