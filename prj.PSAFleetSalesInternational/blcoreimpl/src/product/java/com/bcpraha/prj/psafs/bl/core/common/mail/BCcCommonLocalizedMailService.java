package com.bcpraha.prj.psafs.bl.core.common.mail;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.resmng.BCxResourceException;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.io.BCiResourceLoader;
import com.bcpraha.prj.psafs.bl.common.to.mail.BCiCommonLocalizedMailDataOTO;

/**
 * <p>
 * Title: {@link BCcCommonLocalizedMailService}
 * </p>
 * <p>
 * Description: Common localized mail service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.08.2022 10:45
 */
public abstract class BCcCommonLocalizedMailService<T extends BCiCommonLocalizedMailDataOTO, U> extends BCcAbstractPsafsMailService<T>
		implements BCiCommonLocalizedMailService<T, U> {

	@Autowired
	private BCiResourceLoader resourceLoader;

	@Override
	public Set<String> getSupportedTemplateLanguageCodeSet(
			String aTemplateMarketCode,
			U aLanguageContextData,
			Set<String> aAvailableLanguageCodeSet) {
		Set<String> supportedLanguageCodeSet = new HashSet<>();

		for (String languageCode : aAvailableLanguageCodeSet) {

			InputStream inputStream = loadTemplateAsStream(aTemplateMarketCode, languageCode, aLanguageContextData, false);
			try {
				if (inputStream != null) {
					supportedLanguageCodeSet.add(languageCode);
				}
				else {
					inputStream = loadTemplateAsStream(null, languageCode, aLanguageContextData, false);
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
	public BCiTemplateLanguageContext getTemplateLanguageContext(
			String aTemplateMarketCode,
			String aTemplateLanguageCode,
			U aLanguageContextData) {

		InputStream inputStream = loadTemplateAsStream(aTemplateMarketCode, aTemplateLanguageCode, aLanguageContextData, false);
		try {
			if (inputStream != null) {
				return new BCcTemplateLanguageContext(aTemplateMarketCode, aTemplateLanguageCode);
			}
			else {
				inputStream = loadTemplateAsStream(null, aTemplateLanguageCode, aLanguageContextData, false);
				if (inputStream != null) {
					return new BCcTemplateLanguageContext(null, aTemplateLanguageCode);
				}
			}
		}
		finally {
			BCsStreamUtils.closeStream(inputStream);
		}

		return null;
	}

	private InputStream loadTemplateAsStream(
			String aTemplateMarketCode,
			String aTemplateLanguageCode,
			U aLanguageContextData,
			boolean aThrowException) {
		try {
			return this.getResourceLoader().getResourceAsStream(
					"classpath:" + this.resolveTemplatePath(aTemplateMarketCode, aTemplateLanguageCode, aLanguageContextData));
		}
		catch (IOException e) {
			if (aThrowException) {
				throw new IllegalArgumentException(e);
			}
			return null;
		}
	}

	protected String resolveTemplatePath(String aTemplateMarketCode, String aTemplateLanguageCode, U aLanguageContextData) {

		String path = getTemplateRootDirectory(aLanguageContextData);
		if (path == null) {
			path = "";
		}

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
		/* The package is in lower case */
		path = StringUtils.lowerCase(path);

		/* The template file has to be kept case sensitive */
		path += getTemplateFileName(aLanguageContextData);

		return path;
	}

	protected String resolveHtmlTemplateBody(
			String aTemplateMarketCode,
			String aTemplateLanguageCode,
			U aLanguageContextData,
			Map<String, Object> aParameters) {

		String body = loadHtmlTemplateBody(aTemplateMarketCode, aTemplateLanguageCode, aLanguageContextData);
		if (aParameters != null) {
			body = super.applyParameters(body, aParameters);
		}

		return body;
	}

	protected String loadHtmlTemplateBody(String aTemplateMarketCode, String aTemplateLanguageCode, U aLanguageContextData) {
		String body;
		StringBuilder sb = new StringBuilder();
		InputStream is = null;
		try {
			is = loadTemplateAsStream(aTemplateMarketCode, aTemplateLanguageCode, aLanguageContextData, true);
			if (is != null) {
				BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
				while (br.ready()) {
					sb.append(br.readLine());
				}
			}
		}
		catch (IOException e) {
			throw new BCxResourceException("The HTML template could not have been loaded!");
		}
		finally {
			BCsStreamUtils.closeStream(is);
		}
		body = sb.toString();

		return body;
	}

	protected String resolveDefaultLanguageCode() {
		return "en";
	}

	protected abstract String getTemplateRootDirectory(U aLanguageContextData);

	protected abstract String getTemplateFileName(U aLanguageContextData);

	protected final BCiResourceLoader getResourceLoader() {
		return resourceLoader;
	}

	protected BCiTemplateLanguageContext createTemplateLanguageContext(String aMarketCode, String aLanguageCode) {
		return new BCcTemplateLanguageContext(aMarketCode, aLanguageCode);
	}

	protected static class BCcTemplateLanguageContext implements BCiTemplateLanguageContext {

		private final String marketCode;
		private final String languageCode;

		/**
		 * @param aMarketCode market code
		 * @param aLanguageCode language iso2 code
		 */
		protected BCcTemplateLanguageContext(String aMarketCode, String aLanguageCode) {
			marketCode = aMarketCode;
			languageCode = aLanguageCode;
		}

		@Override
		public String getMarketCode() {
			return marketCode;
		}

		@Override
		public String getLanguageCode() {
			return languageCode;
		}

		@Override
		public boolean equals(Object aOther) {
			if (this == aOther) {
				return true;
			}

			if (aOther == null || getClass() != aOther.getClass()) {
				return false;
			}

			BCcTemplateLanguageContext that = (BCcTemplateLanguageContext) aOther;

			return new EqualsBuilder().append(marketCode, that.marketCode)
					.append(languageCode, that.languageCode).isEquals();
		}

		@Override
		public int hashCode() {
			return new HashCodeBuilder(17, 37).append(marketCode).append(languageCode).toHashCode();
		}
	}

}
