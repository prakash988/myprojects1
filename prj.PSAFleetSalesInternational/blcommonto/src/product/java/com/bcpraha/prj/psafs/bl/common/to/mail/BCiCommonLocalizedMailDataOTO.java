package com.bcpraha.prj.psafs.bl.common.to.mail;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommonLocalizedMailDataOTO}
 * </p>
 * <p>
 * Description: Common localized mail data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.08.2022 10:56
 */
public interface BCiCommonLocalizedMailDataOTO extends BCiOutputDataObject {

	/**
	 * @return market code
	 */
	String getMarketCode();

	/**
	 * @return language code
	 */
	String getLanguageCode();
}
