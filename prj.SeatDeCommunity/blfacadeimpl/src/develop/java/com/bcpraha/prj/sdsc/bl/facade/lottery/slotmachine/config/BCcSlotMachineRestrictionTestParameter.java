package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSlotMachineRestrictionTestParameter}
 * </p>
 * <p>
 * Description: Slot machine restriction test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.10.2017 14:52
 */
public class BCcSlotMachineRestrictionTestParameter implements BCiSlotMachineRestrictionTestParameter {

	private final BCcDataId slotMachineRestrictionId;
	private final BCcDataId salesmanId;
	private final Integer slotMachineRestrictionExpectedCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aSlotMachineRestrictionId slot machine restriction id
	 * @param aSalesmanId salesman id
	 * @param aSlotMachineRestrictionExpectedCount slot machine restriction expected count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcSlotMachineRestrictionTestParameter(
			BCcDataId aSlotMachineRestrictionId,
			BCcDataId aSalesmanId, Integer aSlotMachineRestrictionExpectedCount,
			BCiExpectedExceptions aExpectedExceptions) {
		slotMachineRestrictionId = aSlotMachineRestrictionId;
		salesmanId = aSalesmanId;
		slotMachineRestrictionExpectedCount = aSlotMachineRestrictionExpectedCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getSlotMachineRestrictionId() {
		return slotMachineRestrictionId;
	}

	@Override
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

	@Override
	public Integer getSlotMachineRestrictionExpectedCount() {
		return slotMachineRestrictionExpectedCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
