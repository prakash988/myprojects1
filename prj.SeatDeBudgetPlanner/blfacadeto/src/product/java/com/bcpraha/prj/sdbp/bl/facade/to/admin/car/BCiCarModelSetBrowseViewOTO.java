package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelSetItemOTO;

/**
 * <p>
 * Title: {@link BCiCarModelSetBrowseViewOTO}
 * </p>
 * <p>
 * Description: Car model set browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2023 09:26
 */
@PlTO
public interface BCiCarModelSetBrowseViewOTO extends BCiBaseDataListOTO<BCiCarModelSetItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a new car model set can be created or not
	 *
	 * @return permission level for the car model set creation
	 */
	BCnPermissionLevel getCarModelSetCreationPermissionLevel();

	/**
	 * Indicates whether a list of car models can be exported
	 *
	 * @return permission level for the car model set list exporting
	 */
	BCnPermissionLevel getCarModelSetListExportPermissionLevel();
}