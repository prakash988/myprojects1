package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanningYearItemOTO}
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
 * @date 24.08.2021 8:33
 */
@PlTO(idProperty = "itemId")
public interface BCiPlanningYearItemOTO extends BCiPlanningTreeItemOTO {

	/**
	 * Gets planning year
	 *
	 * @return Planning year
	 */
	Integer getYear();
}
