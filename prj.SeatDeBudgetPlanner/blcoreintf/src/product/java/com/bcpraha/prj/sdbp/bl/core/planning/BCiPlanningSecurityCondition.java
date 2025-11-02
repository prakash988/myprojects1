package com.bcpraha.prj.sdbp.bl.core.planning;

import java.util.Set;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>
 * Title: {@link BCiPlanningSecurityCondition}
 * </p>
 * <p>
 * Description: Planning security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2022 12:57
 */
public interface BCiPlanningSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return planning sheet type set
	 */
	Set<BCnPlanningSheetType> getPlanningSheetTypeSet();

	/**
	 * @return planning instrument type set
	 */
	Set<BCnPlanningInstrumentType> getPlanningInstrumentTypeSet();

}
