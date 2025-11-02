package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPrizeCategoryItemOTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeCategoryBrowseViewOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize category browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 9:39
 */
@PlTO
public interface BCiSpinningWheelPrizeCategoryBrowseViewOTO extends BCiBaseDataListOTO<BCiSpinningWheelPrizeCategoryItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "prize category" can be created or not
	 *
	 * @return permission level for the "prize category" creation
	 */
	BCnPermissionLevel getSpinningWheelPrizeCategoryCreationPermissionLevel();
}
