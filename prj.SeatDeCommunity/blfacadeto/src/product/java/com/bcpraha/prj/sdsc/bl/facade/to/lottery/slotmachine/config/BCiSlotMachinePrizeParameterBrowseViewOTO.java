package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterItemOTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeParameterBrowseViewOTO}
 * </p>
 * <p>
 * Description: Slot machine prize parameter browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:49
 */
@PlTO
public interface BCiSlotMachinePrizeParameterBrowseViewOTO extends BCiBaseDataListOTO<BCiSlotMachinePrizeParameterItemOTO> {

		/* Activity permissions */

	/**
	 * Indicates whether a new "slot machine prize parameter" can be created or not
	 *
	 * @return permission level for the "slot machine prize parameter" creation
	 */
	BCnPermissionLevel getSlotMachinePrizeParameterCreationPermissionLevel();
}
