package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiTreeItemOTO;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryStructurePlanningLevelTreeItemOTO}
 * </p>
 * <p>
 * Description: Customer category structure planning level tree item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.10.2023 14:30
 */
@PlTO(idProperty = "customerCategoryId")
public interface BCiCustomerCategoryStructurePlanningLevelTreeItemOTO
		extends BCiTreeItemOTO<BCiCustomerCategoryStructurePlanningLevelTreeItemOTO> {

	/**
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * @return item name
	 */
	String getItemName();

	/**
	 * @return is selectable
	 */
	boolean isSelectable();

	/**
	 * @return is planning level
	 */
	boolean isPlanningLevel();

}
