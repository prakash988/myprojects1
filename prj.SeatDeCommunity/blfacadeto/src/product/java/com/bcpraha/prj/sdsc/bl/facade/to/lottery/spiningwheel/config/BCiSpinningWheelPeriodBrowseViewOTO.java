package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPeriodItemOTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPeriodBrowseViewOTO}
 * </p>
 * <p>
 * Description: Spinning wheel period browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 14:08
 */
@PlTO
public interface BCiSpinningWheelPeriodBrowseViewOTO extends BCiBaseDataListOTO<BCiSpinningWheelPeriodItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "period" can be created or not
	 *
	 * @return permission level for the "period" creation
	 */
	BCnPermissionLevel getSpinningWheelPeriodCreationPermissionLevel();

	/**
	 * Indicates whether a new "period" can be created as copy or not
	 *
	 * @return permission level for the "period" copying
	 */
	BCnPermissionLevel getSpinningWheelPeriodCopyingPermissionLevel();
}
