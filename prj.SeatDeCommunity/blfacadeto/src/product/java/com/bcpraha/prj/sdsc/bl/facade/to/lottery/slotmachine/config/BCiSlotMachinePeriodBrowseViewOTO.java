package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePeriodItemOTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePeriodBrowseViewOTO}
 * </p>
 * <p>
 * Description: Slot machine period browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:30
 */
@PlTO
public interface BCiSlotMachinePeriodBrowseViewOTO extends BCiBaseDataListOTO<BCiSlotMachinePeriodItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "period" can be created or not
	 *
	 * @return permission level for the "period" creation
	 */
	BCnPermissionLevel getSlotMachinePeriodCreationPermissionLevel();

	/**
	 * Indicates whether a new "period" can be created as copy or not
	 *
	 * @return permission level for the "period" copying
	 */
	BCnPermissionLevel getSlotMachinePeriodCopyingPermissionLevel();

}
