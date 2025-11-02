package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningItemType;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiPlanningTreeItemOTO}
 * </p>
 * <p>
 * Description: Planning Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.08.2021 8:32
 */
@PlTO(idProperty = "itemId")
public interface BCiPlanningTreeItemOTO extends BCiTreeItemOTO<BCiPlanningTreeItemOTO> {

	/**
	 * Gets identifier of item
	 *
	 * @return identifier of item
	 */
	BCcDataId getItemId();

	/**
	 * Gets name of the item
	 *
	 * @return name of the item
	 */
	String getName();

	/**
	 * Gets the type of the planning item
	 *
	 * @return planning item type
	 */
	BCnPlanningItemType getPlaningItemType();
}
