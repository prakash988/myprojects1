package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;

/**
 * <p>
 * Title: {@link BCiCarModelSetBrowseViewOTO}
 * </p>
 * <p>
 * Description: The car model set browse view OTO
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
 * @date 30.5.2018 14:04:34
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
	 * Indicates whether a car model set condition template can be generated
	 *
	 * @return permission level for the car model set condition template can be generated
	 */
	BCnPermissionLevel getCarModelSetConditionTemplateGenerationPermissionLevel();

	/**
	 * Indicates whether a list of car model sets can be exported
	 *
	 * @return permission level for the car model set list exporting
	 */
	BCnPermissionLevel getCarModelSetListExportPermissionLevel();
}
