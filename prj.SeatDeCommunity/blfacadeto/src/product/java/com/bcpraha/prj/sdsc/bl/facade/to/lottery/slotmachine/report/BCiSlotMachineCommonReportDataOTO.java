package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiSlotMachineCommonReportDataOTO}
 * </p>
 * <p>
 * Description: Slot machine info report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2017 10:10
 */
public interface BCiSlotMachineCommonReportDataOTO<T extends BCiOutputDataObject> extends BCiOutputDataObject {

	/**
	 * @return competition name
	 */
	String getCompetitionName();

	/**
	 * @return title
	 */
	String getSlotMachinePeriodName();

	/**
	 * @return report item list
	 */
	List<T> getReportItemList();

}
