package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationAdvertisingSubsidyItemOTO;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO}
 * </p>
 * <p>
 * Description: Car bonus application advertising subsidy browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 22. 3. 2019 8:43:28
 */
@PlTO
public interface BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO
		extends BCiBaseDataListOTO<BCiCarBonusApplicationAdvertisingSubsidyItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a car bonus application advertising subsidy list can be exported
	 *
	 * @return permission level for the car bonus application advertising subsidy list export
	 */
	BCnPermissionLevel getCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel();

}
