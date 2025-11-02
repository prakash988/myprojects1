package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;

/**
 * <p>
 * Title: {@link BCiPlanningInstrumentItemOTO}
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
 * @author vojtech.foret
 * @date 24.08.2021 8:36
 */
@PlTO(idProperty = "itemId")
public interface BCiPlanningInstrumentItemOTO extends BCiPlanningTreeItemOTO {

	/**
	 * Gets planning instrument type
	 *
	 * @return Planning instrument type
	 */
	BCnPlanningInstrumentType getType();
}
