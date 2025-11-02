package com.bcpraha.prj.psafs.bl.facade.to.common;

/**
 * <p>
 * Title: {@link BCiCommonLocalizedReportDataOTO}
 * </p>
 * <p>
 * Description: Localized report OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.05.2021 13:30
 */
public interface BCiCommonLocalizedReportDataOTO extends BCiCommonLocalizedReportTemplateDataOTO {

	/**
	 * @return market code
	 */
	String getMarketCode();

	/**
	 * @return language code
	 */
	String getLanguageCode();

	/**
	 * @return timezone ID
	 */
	String getTimeZoneID();

}
