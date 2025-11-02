package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachineRestrictionItemOTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineRestrictionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Slot machine restriction browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.10.2017 15:05
 */
@PlTO
public interface BCiSlotMachineRestrictionBrowseViewOTO extends BCiBaseDataListOTO<BCiSlotMachineRestrictionItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "slot machine restriction" can be created or not
	 *
	 * @return permission level for the "slot machine restriction" creation
	 */
	BCnPermissionLevel getSlotMachineRestrictionCreationPermissionLevel();
}
