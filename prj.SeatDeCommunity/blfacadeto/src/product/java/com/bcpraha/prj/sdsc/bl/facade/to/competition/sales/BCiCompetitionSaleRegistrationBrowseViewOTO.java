package com.bcpraha.prj.sdsc.bl.facade.to.competition.sales;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.competition.sales.BCiCompetitionSaleRegistrationItemOTO;

/**
 * <p>
 * Title: {@link BCiCompetitionSaleRegistrationBrowseViewOTO}
 * </p>
 * <p>
 * Description: Salesman sale registration browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 11:44
 */
@PlTO
public interface BCiCompetitionSaleRegistrationBrowseViewOTO extends BCiBaseDataListOTO<BCiCompetitionSaleRegistrationItemOTO> {

	/**
	 * @return the identifier of the competition
	 */
	BCcDataId getCompetitionId();

	/* Action permissions */

	/**
	 * Indicates whether a competition sale registration list can be exported
	 *
	 * @return permission level for the competition sale registration list export
	 */
	BCnPermissionLevel getCompetitionSaleRegistrationListExportPermissionLevel();

	/**
	 * @return sale registration statistics viewing permission level
	 */
	BCnPermissionLevel getSaleRegistrationStatisticsViewingPermissionLevel();

	/**
	 * @return user account group existence notification viewing permission level
	 */
	BCnPermissionLevel getUerAccountGroupExistenceNotificationViewingPermissionLevel();

}
