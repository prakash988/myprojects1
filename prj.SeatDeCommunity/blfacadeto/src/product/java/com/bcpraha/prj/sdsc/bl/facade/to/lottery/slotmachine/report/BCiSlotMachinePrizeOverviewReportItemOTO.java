package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeOverviewReportItemOTO}
 * </p>
 * <p>
 * Description: Slot machine prize overview report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2017 9:29
 */
public interface BCiSlotMachinePrizeOverviewReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return prize category name
	 */
	String getPrizeCategoryName();

	/**
	 * @return prize total count
	 */
	Integer getPrizeTotalCount();

	/**
	 * @return won lottery prize category count
	 */
	Integer getWonLotteryPrizeCategoryCount();

	/**
	 * @return prize name
	 */
	String getPrizeName();

	/**
	 * @return prize count
	 */
	Integer getPrizeCount();

	/**
	 * @return won lottery prize count
	 */
	Integer getWonLotteryPrizeCount();

	/**
	 * @return available prize count
	 */
	Integer getAvailablePrizeCount();

}
