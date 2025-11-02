package com.bcpraha.prj.sdsc.bl.facade.to.common.view;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiWidgetConfigurationOTO}
 * </p>
 * <p>
 * Description: Widget configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.11.2018 16:06
 */
@PlTO
public interface BCiWidgetConfigurationOTO extends BCiOutputDataObject {

	/**
	 * @return widget type
	 */
	BCnWidgetType getWidgetType();

	/**
	 * @return widget context data
	 */
	BCiWidgetContextDataOTO getWidgetContextData();

}
