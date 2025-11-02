package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPrizeParameterItemOTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeParameterBrowseViewOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 12:45
 */
@PlTO
public interface BCiSpinningWheelPrizeParameterBrowseViewOTO extends BCiBaseDataListOTO<BCiSpinningWheelPrizeParameterItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "spinning wheel prize parameter" can be created or not
	 *
	 * @return permission level for the "spinning wheel prize parameter" creation
	 */
	BCnPermissionLevel getSpinningWheelPrizeParameterCreationPermissionLevel();
}
