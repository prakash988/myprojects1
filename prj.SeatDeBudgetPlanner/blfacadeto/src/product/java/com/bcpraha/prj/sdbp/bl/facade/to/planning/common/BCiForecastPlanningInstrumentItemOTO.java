package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiForecastPlanningInstrumentItemOTO}
 * </p>
 * <p>
 * Description: Monthly Planning Instrument Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.08.2021 8:38
 */
@PlTO(idProperty = "itemId")
public interface BCiForecastPlanningInstrumentItemOTO extends BCiPlanningTreeItemOTO {

	/* Permissions  */

	/**
	 * Gets add planning input permission level.
	 *
	 * @return the add planning input permission level
	 */
	BCnPermissionLevel getPlanningInputCreationPermissionLevel();

}
