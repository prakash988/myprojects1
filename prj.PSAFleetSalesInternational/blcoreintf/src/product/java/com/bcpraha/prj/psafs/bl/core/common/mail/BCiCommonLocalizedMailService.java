package com.bcpraha.prj.psafs.bl.core.common.mail;

import java.util.Set;

import com.bcpraha.common.util.mail.BCiCommonMailService;
import com.bcpraha.prj.psafs.bl.common.to.mail.BCiCommonLocalizedMailDataOTO;

/**
 * <p>
 * Title: {@link BCiCommonLocalizedMailService}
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
 * @date 12.08.2022 10:29
 */
public interface BCiCommonLocalizedMailService<T extends BCiCommonLocalizedMailDataOTO, U> extends BCiCommonMailService<T> {

	/**
	 * Gets the set of supported template language codes
	 *
	 * @param aTemplateMarketCode the template market
	 * @param aLanguageContextData a language context data
	 * @param aAvailableLanguageCodeSet the set of available language codes
	 * @return the set of supported language codes
	 */
	Set<String> getSupportedTemplateLanguageCodeSet(
			String aTemplateMarketCode,
			U aLanguageContextData,
			Set<String> aAvailableLanguageCodeSet);

	/**
	 * Gets the template market code
	 *
	 * @param aTemplateMarketCode the template market code
	 * @param aTemplateLanguageCode the template language code
	 * @param aLanguageContextData a language context data
	 * @return the template market code
	 */
	BCiTemplateLanguageContext getTemplateLanguageContext(
			String aTemplateMarketCode,
			String aTemplateLanguageCode,
			U aLanguageContextData);

	interface BCiTemplateLanguageContext {

		/**
		 * @return market code
		 */
		String getMarketCode();

		/**
		 * @return language code
		 */
		String getLanguageCode();

	}

}
