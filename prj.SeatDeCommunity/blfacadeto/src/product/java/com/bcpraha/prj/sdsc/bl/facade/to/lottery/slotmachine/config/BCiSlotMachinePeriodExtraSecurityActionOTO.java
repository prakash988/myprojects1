package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSlotMachinePeriodExtraSecurityActionOTO}
 * </p>
 * <p>
 * Description: Slot machine period extra security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2017 12:39
 */
@PlTO
public interface BCiSlotMachinePeriodExtraSecurityActionOTO extends BCiOutputDataObject {

	/**
	 * Indicates whether "slot machine report" can be generated or not
	 *
	 * @return permission level for the "slot machine report"  generation
	 */
	BCnPermissionLevel getSlotMachineDrawReportGenerationPermissionLevel();

	/**
	 * Indicates whether "slot machine prize overview report" can be generated or not
	 *
	 * @return permission level for the "slot machine prize overview report"  generation
	 */
	BCnPermissionLevel getSlotMachinePrizeOverviewReportGenerationPermissionLevel();

	/**
	 * Indicates whether "slot machine daily overview report" can be generated or not
	 *
	 * @return permission level for the "slot machine daily overview report"  generation
	 */
	BCnPermissionLevel getSlotMachineDailyOverviewReportGenerationPermissionLevel();

	/**
	 * Indicates whether "slot machine salesman report" can be generated or not
	 *
	 * @return permission level for the "slot machine salesman report"  generation
	 */
	BCnPermissionLevel getSlotMachineSalesmanReportGenerationPermissionLevel();

	/**
	 * Indicates whether "new slot machine prizes" can be distributed or not
	 *
	 * @return permission level for the "new slot machine prizes" distribution
	 */
	BCnPermissionLevel getNewSlotMachinePrizesDistributionPermissionLevel();

	/**
	 * Indicates whether "all slot machine prizes"  can be redistributed or not
	 *
	 * @return permission level for the "all slot machine prizes" redistribution
	 */
	BCnPermissionLevel getAllSlotMachinePrizesRedistributionPermissionLevel();
}
