package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPeriodExtraSecurityActionOTO}
 * </p>
 * <p>
 * Description: Spinning wheel period extra security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 15:31
 */
@PlTO
public interface BCiSpinningWheelPeriodExtraSecurityActionOTO extends BCiOutputDataObject {

	/**
	 * Indicates whether "spinning wheel report" can be generated or not
	 *
	 * @return permission level for the "spinning wheel report"  generation
	 */
	BCnPermissionLevel getSpinningWheelDrawReportGenerationPermissionLevel();

	/**
	 * Indicates whether "spinning wheel prize overview report" can be generated or not
	 *
	 * @return permission level for the "spinning wheel prize overview report"  generation
	 */
	BCnPermissionLevel getSpinningWheelPrizeOverviewReportGenerationPermissionLevel();

	/**
	 * Indicates whether "spinning wheel daily overview report" can be generated or not
	 *
	 * @return permission level for the "spinning wheel daily overview report"  generation
	 */
	BCnPermissionLevel getSpinningWheelDailyOverviewReportGenerationPermissionLevel();

	/**
	 * Indicates whether "spinning wheel salesman report" can be generated or not
	 *
	 * @return permission level for the "spinning wheel salesman report"  generation
	 */
	BCnPermissionLevel getSpinningWheelSalesmanReportGenerationPermissionLevel();

	/**
	 * Indicates whether "new spinning wheel prizes" can be distributed or not
	 *
	 * @return permission level for the "new spinning wheel prizes" distribution
	 */
	BCnPermissionLevel getNewSpinningWheelPrizesDistributionPermissionLevel();

	/**
	 * Indicates whether "all spinning wheel prizes"  can be redistributed or not
	 *
	 * @return permission level for the "all spinning wheel prizes" redistribution
	 */
	BCnPermissionLevel getAllSpinningWheelPrizesRedistributionPermissionLevel();
}
