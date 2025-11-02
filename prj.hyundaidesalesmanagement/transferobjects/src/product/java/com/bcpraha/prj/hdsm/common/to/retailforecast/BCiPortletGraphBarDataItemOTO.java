package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnPortletGraphCheckmark;

/**
 * <p>
 * Title: {@link BCiPortletGraphBarDataItemOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 24.02.2021 14:26
 */
public interface BCiPortletGraphBarDataItemOTO extends BCiOutputDataObject {

	String getTitle();
	Integer getForecast();
	Integer getZiel();
	BCnPortletGraphCheckmark getCheckmark();
	String getCheckmarkUsername();
	Date getCheckmarkConfirmedDate();
	String getBarTooltip();
}