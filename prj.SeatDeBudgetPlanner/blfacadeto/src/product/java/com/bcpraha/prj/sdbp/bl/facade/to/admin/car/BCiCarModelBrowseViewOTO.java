package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCiCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: Car model browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.07.2023 16:26
 */
@PlTO
public interface BCiCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiCarModelItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new car model can be created or not
	 *
	 * @return permission level for the car model creation
	 */
	BCnPermissionLevel getCarModelCreationPermissionLevel();

	/**
	 * Indicates whether a list of car models can be exported
	 *
	 * @return permission level for the car model list exporting
	 */
	BCnPermissionLevel getCarModelListExportPermissionLevel();
}