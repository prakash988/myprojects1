package com.bcpraha.prj.sdbp.bl.core.planning;

import java.util.Collections;
import java.util.Set;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;

/**
 * <p>
 * Title: {@link BCcPlanningSecurityCondition}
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
 * @date 24.05.2022 13:25
 */
public class BCcPlanningSecurityCondition implements BCiPlanningSecurityCondition {

	private final Set<BCnPlanningSheetType> planningSheetTypeSet;
	private final Set<BCnPlanningInstrumentType> planningInstrumentTypeSet;

	/**
	 * @param aPlanningSheetTypeSet planning sheet type set
	 * @param aPlanningInstrumentTypeSet planning instrument type set
	 */
	public BCcPlanningSecurityCondition(
			Set<BCnPlanningSheetType> aPlanningSheetTypeSet,
			Set<BCnPlanningInstrumentType> aPlanningInstrumentTypeSet) {
		planningSheetTypeSet = aPlanningSheetTypeSet != null ? Collections.unmodifiableSet(aPlanningSheetTypeSet) : null;
		planningInstrumentTypeSet = aPlanningInstrumentTypeSet != null ? Collections.unmodifiableSet(aPlanningInstrumentTypeSet) : null;
	}

	@Override
	public Set<BCnPlanningSheetType> getPlanningSheetTypeSet() {
		return planningSheetTypeSet;
	}

	@Override
	public Set<BCnPlanningInstrumentType> getPlanningInstrumentTypeSet() {
		return planningInstrumentTypeSet;
	}
}
