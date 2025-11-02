package com.bcpraha.prj.sdbp.bl.core.planning.volume;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnPotentialVolumePlanningSecurityAction}
 * </p>
 * <p>
 * Description: Potential volume planning security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.09.2021 13:50
 */
public enum BCnPotentialVolumePlanningSecurityAction implements BCiSecurityAction {

	VIEW_POTENTIAL_VOLUME_PLAN_OVERVIEW,

	CREATE_POTENTIAL_VOLUME_PLAN,
	VIEW_POTENTIAL_VOLUME_PLAN,

	VIEW_POTENTIAL_VOLUME_PLAN_TOTAL_DATA,

	VIEW_POTENTIAL_VOLUME_PLAN_SECTION_DATA,
	CREATE_POTENTIAL_VOLUME_PLAN_SECTION,
	MODIFY_POTENTIAL_VOLUME_PLAN_SECTION_DATA,
	DELETE_POTENTIAL_VOLUME_PLAN_SECTION,

	FREEZE_POTENTIAL_VOLUME_PLAN,
	PUBLISH_POTENTIAL_VOLUME_PLAN,
	VALIDATE_POTENTIAL_VOLUME_PLAN,
	CALCULATE_POTENTIAL_VOLUME_PLAN_DATA,
	GENERATE_POTENTIAL_VOLUME_PLAN_REPORT,

}
