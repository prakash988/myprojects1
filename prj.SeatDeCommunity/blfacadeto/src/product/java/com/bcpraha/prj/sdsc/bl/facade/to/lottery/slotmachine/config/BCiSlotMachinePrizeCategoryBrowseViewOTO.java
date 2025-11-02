package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryItemOTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeCategoryBrowseViewOTO}
 * </p>
 * <p>
 * Description: Slot machine prize category browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:42
 */
@PlTO
public interface BCiSlotMachinePrizeCategoryBrowseViewOTO extends BCiBaseDataListOTO<BCiSlotMachinePrizeCategoryItemOTO> {


	/* Activity permissions */

	/**
	 * Indicates whether a new "prize category" can be created or not
	 *
	 * @return permission level for the "prize category" creation
	 */
	BCnPermissionLevel getSlotMachinePrizeCategoryCreationPermissionLevel();

}
