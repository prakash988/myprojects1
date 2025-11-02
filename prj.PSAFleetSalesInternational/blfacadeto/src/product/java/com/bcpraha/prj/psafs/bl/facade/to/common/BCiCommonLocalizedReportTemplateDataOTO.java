package com.bcpraha.prj.psafs.bl.facade.to.common;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommonLocalizedReportTemplateDataOTO}
 * </p>
 * <p>
 * Description: Localized report template data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.06.2021 17:45
 */
public interface BCiCommonLocalizedReportTemplateDataOTO extends BCiOutputDataObject {

	/**
	 * @return market code
	 */
	String getTemplateMarketCode();

	/**
	 * @return language code
	 */
	String getTemplateLanguageCode();

}
