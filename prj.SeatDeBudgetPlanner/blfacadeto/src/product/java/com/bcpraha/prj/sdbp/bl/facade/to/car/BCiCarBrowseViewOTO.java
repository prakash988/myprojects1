package com.bcpraha.prj.sdbp.bl.facade.to.car;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCiCarItemOTO;

/**
 * <p>
 * Title: {@link BCiCarBrowseViewOTO}
 * </p>
 * <p>
 * Description: Car Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 9:44
 */
@PlTO
public interface BCiCarBrowseViewOTO extends BCiBaseDataListOTO<BCiCarItemOTO> {

	/**
	 * Indicates whether a list of cars can be exported
	 *
	 * @return permission level for the car list exporting
	 */
	BCnPermissionLevel getCorrectionPlanningParameterListExportPermissionLevel();

	/**
	 * Indicates whether car data can be modified in bulk
	 *
	 * @return permission level for the car data bulk modification
	 */
	BCnPermissionLevel getCarDataBulkModificationPermissionLevel();
}
