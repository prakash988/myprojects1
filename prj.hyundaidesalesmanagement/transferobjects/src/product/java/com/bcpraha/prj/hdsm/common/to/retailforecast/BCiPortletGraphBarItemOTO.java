package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnPortletGraphCheckmark;

/**
 * <p>
 * Title: {@link BCiPortletGraphBarItemOTO}
 * </p>
 * <p>
 * Description: Represents bar graph data definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.11.2020 10:12
 */

@PlTO
public interface BCiPortletGraphBarItemOTO extends BCiOutputDataObject {

	String getTitle();
	Integer getForecast();
	Integer getZiel();
	BCnPortletGraphCheckmark getCheckmark();
	String getCheckmarkTooltip();
	String getBarTooltip();
}
