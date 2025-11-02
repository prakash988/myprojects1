package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiStichtagPortletOTO}
 * </p>
 * <p>
 * Description: For Stichtag combo in RF Portlet
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 04.02.2021 9:39
 */

@PlTO
public interface BCiStichtagPortletOTO extends BCiOutputDataObject {

	/**id that should be sent to PL to be used in Stichtag combobox
	 */
	Long getIdStichtag();

	/**
	 * @return text that should be sent to PL to be used in Stichtag combobox
	 */
	String getStichtagText();

	/**
	 * @return year that should be sent to PL to be used in Stichtag combobox
	 */
	Integer getJahr();
}
