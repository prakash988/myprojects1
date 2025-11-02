package com.bcpraha.prj.sdbp.bl.core.planning.volume;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnVolumeForecastPlanningSecurityAction}
 * </p>
 * <p>
 * Description: Volume forecast planning security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 9:58
 */
public enum BCnVolumeForecastPlanningSecurityAction implements BCiSecurityAction {

	CREATE_VOLUME_FORECAST_PLAN,
	VIEW_VOLUME_FORECAST_PLAN,

	PUBLISH_VOLUME_FORECAST_PLAN,
	EXPORT_VOLUME_FORECAST_PLAN_DATA

}
