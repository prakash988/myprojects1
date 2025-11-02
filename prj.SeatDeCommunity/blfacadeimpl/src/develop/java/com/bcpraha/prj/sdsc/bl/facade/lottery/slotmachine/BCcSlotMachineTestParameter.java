package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSlotMachineTestParameter}
 * </p>
 * <p>
 * Description: The slot machine test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 15:40
 */
public class BCcSlotMachineTestParameter extends BCcCommonTestParameter implements BCiSlotMachineTestParameter {

	private final BCcDataId competitionId;
	private final boolean useExtraCoins;
	private final BCiSlotMachineExpectedExceptions expectedExceptions;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aCompetitionId Identifier of the competition
	 * @param aUseExtraCoins use extra coins flag
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcSlotMachineTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCompetitionId,
			boolean aUseExtraCoins,
			BCiSlotMachineExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		competitionId = aCompetitionId;
		useExtraCoins = aUseExtraCoins;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	@Override
	public boolean getUseExtraCoins() {
		return useExtraCoins;
	}

	@Override
	public BCiSlotMachineExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
