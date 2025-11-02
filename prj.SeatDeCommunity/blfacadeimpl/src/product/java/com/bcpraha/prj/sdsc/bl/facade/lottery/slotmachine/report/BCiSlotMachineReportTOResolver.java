package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCiCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDailyOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDrawReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachinePrizeOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineSalesmanReportDataOTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineReportTOResolver}
 * </p>
 * <p>
 * Description: Lottery report TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2017 9:36
 */
public interface BCiSlotMachineReportTOResolver extends BCiCommonTOResolver {

	/**
	 * Gets slot machine draw report data OTO
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return report data OTO
	 */
	BCiSlotMachineDrawReportDataOTO getSlotMachineDrawReportData(BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets slot machine prize overview report data OTO
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return report data OTO
	 */
	BCiSlotMachinePrizeOverviewReportDataOTO getSlotMachinePrizeOverviewReportData(BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets slot machine daily overview report data OTO
	 *
	 * @param aSessionUser session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return report data OTO
	 */
	BCiSlotMachineDailyOverviewReportDataOTO getSlotMachineDailyOverviewReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets slot machine salesman report data OTO
	 *
	 * @param aSessionUser session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return report data OTO
	 */
	BCiSlotMachineSalesmanReportDataOTO getSlotMachineSalesmanReportData(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

}
