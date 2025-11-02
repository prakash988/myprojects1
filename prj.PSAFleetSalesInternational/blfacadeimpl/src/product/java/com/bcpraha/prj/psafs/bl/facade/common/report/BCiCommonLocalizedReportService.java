package com.bcpraha.prj.psafs.bl.facade.common.report;

import java.util.Set;

import com.bcpraha.common.util.report.BCiCommonReportService;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiCommonLocalizedReportTemplateDataOTO;

/**
 * <p>
 * Title: {@link BCiCommonLocalizedReportService}
 * </p>
 * <p>
 * Description: The common localized report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.06.2021 23:22
 */
public interface BCiCommonLocalizedReportService<T extends BCiCommonLocalizedReportTemplateDataOTO> extends BCiCommonReportService<T> {

	/**
	 * Gets the set of supported template language codes
	 *
	 * @param aTemplateMarketCode the template market
	 * @param aIsDefaultTemplateSupported indicates if default template is supported or not
	 * @param aAvailableLanguageCodeSet the set of available language codes
	 * @return the set of supported language codes
	 */
	Set<String> getSupportedTemplateLanguageCodeSet(
			String aTemplateMarketCode,
			boolean aIsDefaultTemplateSupported,
			Set<String> aAvailableLanguageCodeSet);

	/**
	 * Gets the template market code
	 *
	 * @param aTemplateMarketCode the template market code
	 * @param aTemplateLanguageCode the template language code
	 * @return the template market code
	 */
	String getTemplateMarketCode(String aTemplateMarketCode, String aTemplateLanguageCode);
}
