package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSlotMachinePeriodTestParameter}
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
 * @date 21.09.2017 13:27
 */
public class BCcSlotMachinePeriodTestParameter implements BCiSlotMachinePeriodTestParameter {

	private final BCcDataId slotMachinePeriodId;
	private final Date slotMachinePeriodValidSince;
	private final Integer expectedSlotMachinePeriodCount;
	private final BCcDataId slotMachineButtonImageId;
	private final BCcDataId slotMachineOverviewBackgroundImageId;
	private final BCcDataId slotMachinePrizeOverviewBackgroundImageId;
	private final BCcDataId slotMachinePanelBackgroundImageId;
	private final BCcDataId slotMachineBoxBackgroundImageId;
	private final BCcDataId slotMachineImageId;
	private final BCcDataId leverImageId;
	private final BCiSlotMachinePeriodExpectedExceptions slotMachinePeriodExpectedExceptions;

	/**
	 * Constructs {@link BCcSlotMachinePeriodTestParameter}
	 *
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 * @param aSlotMachinePeriodValidSince valid since
	 * @param aExpectedSlotMachinePeriodCount expected slot machine period count
	 * @param aSlotMachineButtonImageId slot machine button image
	 * @param aSlotMachineOverviewBackgroundImageId image id
	 * @param aSlotMachinePrizeOverviewBackgroundImageId image id
	 * @param aSlotMachinePanelBackgroundImageId image id
	 * @param aSlotMachineBoxBackgroundImageId image id
	 * @param aSlotMachineImageId image id
	 * @param aLeverImageId image id
	 * @param aSlotMachinePeriodExpectedExceptions expected exceptions
	 */
	public BCcSlotMachinePeriodTestParameter(
			BCcDataId aSlotMachinePeriodId,
			Date aSlotMachinePeriodValidSince,
			Integer aExpectedSlotMachinePeriodCount,
			BCcDataId aSlotMachineButtonImageId,
			BCcDataId aSlotMachineOverviewBackgroundImageId,
			BCcDataId aSlotMachinePrizeOverviewBackgroundImageId,
			BCcDataId aSlotMachinePanelBackgroundImageId,
			BCcDataId aSlotMachineBoxBackgroundImageId,
			BCcDataId aSlotMachineImageId,
			BCcDataId aLeverImageId,
			BCiSlotMachinePeriodExpectedExceptions aSlotMachinePeriodExpectedExceptions) {
		slotMachinePeriodId = aSlotMachinePeriodId;
		slotMachinePeriodValidSince = aSlotMachinePeriodValidSince;
		expectedSlotMachinePeriodCount = aExpectedSlotMachinePeriodCount;
		slotMachineButtonImageId = aSlotMachineButtonImageId;
		slotMachineOverviewBackgroundImageId = aSlotMachineOverviewBackgroundImageId;
		slotMachinePrizeOverviewBackgroundImageId = aSlotMachinePrizeOverviewBackgroundImageId;
		slotMachinePanelBackgroundImageId = aSlotMachinePanelBackgroundImageId;
		slotMachineBoxBackgroundImageId = aSlotMachineBoxBackgroundImageId;
		slotMachineImageId = aSlotMachineImageId;
		leverImageId = aLeverImageId;
		slotMachinePeriodExpectedExceptions = aSlotMachinePeriodExpectedExceptions;
	}

	@Override
	public BCcDataId getSlotMachinePeriodId() {
		return slotMachinePeriodId;
	}

	@Override
	public Date getSlotMachinePeriodValidSince() {
		return slotMachinePeriodValidSince;
	}

	@Override
	public Integer getExpectedSlotMachinePeriodCount() {
		return expectedSlotMachinePeriodCount;
	}

	@Override
	public BCcDataId getSlotMachineButtonImageId() {
		return slotMachineButtonImageId;
	}

	@Override
	public BCiSlotMachinePeriodExpectedExceptions getSlotMachinePeriodExpectedExceptions() {
		return slotMachinePeriodExpectedExceptions;
	}

	@Override
	public BCcDataId getSlotMachineOverviewBackgroundImageId() {
		return slotMachineOverviewBackgroundImageId;
	}

	@Override
	public BCcDataId getSlotMachinePrizeOverviewBackgroundImageId() {
		return slotMachinePrizeOverviewBackgroundImageId;
	}

	@Override
	public BCcDataId getSlotMachinePanelBackgroundImageId() {
		return slotMachinePanelBackgroundImageId;
	}

	@Override
	public BCcDataId getSlotMachineBoxBackgroundImageId() {
		return slotMachineBoxBackgroundImageId;
	}

	@Override
	public BCcDataId getSlotMachineImageId() {
		return slotMachineImageId;
	}

	@Override
	public BCcDataId getLeverImageId() {
		return leverImageId;
	}
}
