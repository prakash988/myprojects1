package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiMonthlyPlanningInstrumentInputItemOTO}
 * </p>
 * <p>
 * Description: Monthly Planning Instrument Input Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.08.2021 8:42
 */
@PlTO
public interface BCiMonthlyPlanningInstrumentInputItemOTO extends BCiPlanningTreeItemOTO, BCiVersionable {

	/* Permissions  */

	/**
	 * Gets modify planning input permission level.
	 *
	 * @return the modify planning input permission level
	 */
	BCnPermissionLevel getPlanningInputModificationPermissionLevel();

	/**
	 * @return potential volume plan creation permission level
	 */
	BCnPermissionLevel getPotentialVolumePlanCreationPermissionLevel();

}
