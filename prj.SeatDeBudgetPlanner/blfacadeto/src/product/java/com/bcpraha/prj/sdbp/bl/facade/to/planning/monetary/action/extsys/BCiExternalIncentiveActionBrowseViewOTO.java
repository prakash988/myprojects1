package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys;

import com.bcpraha.common.common.datalist.BCiSummarizableDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalIncentiveActionItemOTO;

/**
 * <p>
 * Title: {@link BCiExternalIncentiveActionBrowseViewOTO}
 * </p>
 * <p>
 * Description: External bank action browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 16:38
 */
@PlTO
public interface BCiExternalIncentiveActionBrowseViewOTO extends BCiSummarizableDataListOTO<BCiExternalIncentiveActionItemOTO> {

	/**
	 * @return permission level for exporting external incentive action list
	 */
	BCnPermissionLevel getExternalIncentiveActionExportListPermissionLevel();

	/**
	 * @return external data updating permission level
	 */
	BCnPermissionLevel getExternalActionDataUpdatingPermissionLevel();

}
