package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSlotMachinePeriodTestParameter}
 * </p>
 * <p>
 * Description: Slot machine period test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.09.2017 13:23
 */
public interface BCiSlotMachinePeriodTestParameter {

	/**
	 * @return slot machine period id
	 */
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return slot machine period valid since
	 */
	Date getSlotMachinePeriodValidSince();

	/**
	 * @return expected slot machine period count
	 */
	Integer getExpectedSlotMachinePeriodCount();

	/**
	 * @return slot machine button image id
	 */
	BCcDataId getSlotMachineButtonImageId();

	/**
	 * @return overview background image
	 */
	BCcDataId getSlotMachineOverviewBackgroundImageId();

	/**
	 * @return overview background image
	 */
	BCcDataId getSlotMachinePrizeOverviewBackgroundImageId();

	/**
	 * @return slot machine panel background image
	 */
	BCcDataId getSlotMachinePanelBackgroundImageId();

	/**
	 * @return slot machine panel background image
	 */
	BCcDataId getSlotMachineBoxBackgroundImageId();

	/**
	 * @return overview background image
	 */
	BCcDataId getSlotMachineImageId();

	/**
	 * @return overview background image
	 */
	BCcDataId getLeverImageId();

	/**
	 * @return slot machine period expected exceptions
	 */
	BCiSlotMachinePeriodExpectedExceptions getSlotMachinePeriodExpectedExceptions();
}
