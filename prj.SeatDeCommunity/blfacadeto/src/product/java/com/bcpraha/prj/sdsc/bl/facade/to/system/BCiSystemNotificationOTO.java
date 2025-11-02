package com.bcpraha.prj.sdsc.bl.facade.to.system;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;

/**
 * <p>
 * Title: {@link BCiSystemNotificationOTO}
 * </p>
 * <p>
 * Description: System notification OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.05.2019 11:39
 */
@PlTO
public interface BCiSystemNotificationOTO extends BCiOutputDataObject {

	/**
	 * @return notification type
	 */
	BCnSystemNotificationType getNotificationType();

	/**
	 * @return message
	 */
	String getMessage();

	/**
	 * @return link text
	 */
	String getLinkText();

	/**
	 * @return view type
	 */
	BCnViewType getViewType();

	/**
	 * @return params
	 */
	Map<String, String> getUrlParams();

}
