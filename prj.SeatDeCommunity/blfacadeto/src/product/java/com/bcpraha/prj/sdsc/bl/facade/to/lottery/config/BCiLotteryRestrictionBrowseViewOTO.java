package com.bcpraha.prj.sdsc.bl.facade.to.lottery.config;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.config.BCiLotteryRestrictionItemOTO;

/**
 * <p>
 * Title: {@link BCiLotteryRestrictionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Lottery restriction browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:36
 */
@PlTO
public interface BCiLotteryRestrictionBrowseViewOTO extends BCiBaseDataListOTO<BCiLotteryRestrictionItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "lottery restriction" can be created or not
	 *
	 * @return permission level for the "lottery restriction" creation
	 */
	BCnPermissionLevel getLotteryRestrictionCreationPermissionLevel();
}
