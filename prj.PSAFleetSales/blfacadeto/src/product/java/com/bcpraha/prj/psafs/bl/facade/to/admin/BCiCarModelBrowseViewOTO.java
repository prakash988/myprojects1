package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: The car model browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 526 $
 * @date 30.5.2018 19:59:34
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
	 * Indicates whether a "affected lcdv codes report" can be generated
	 *
	 * @return permission level for the "affected lcdv codes report" can be generated
	 */
	BCnPermissionLevel getAffectedLcdvCodesReportGenerationPermissionLevel();

	/**
	 * Indicates whether a list of car models can be exported
	 *
	 * @return permission level for the car model list exporting
	 */
	BCnPermissionLevel getCarModelListExportPermissionLevel();
}
