package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSlotMachineConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Slot machine configuration test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2017 16:17
 */
public class BCcSlotMachineConfigurationTestParameter extends BCcCommonTestParameter implements BCiSlotMachineConfigurationTestParameter {

	private final BCcDataId competitionId;
	private final BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter;
	private final BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter;
	private final BCiSlotMachinePrizeParameterTestParameter slotMachinePrizeParameterTestParameter;
	private final BCiSlotMachineRestrictionTestParameter slotMachineRestrictionTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCompetitionId identifier of the competition
	 * @param aSlotMachinePeriodTestParameter slot machine period test parameter
	 * @param aSlotMachinePrizeCategoryTestParameter slot machine prize category test parameter
	 * @param aSlotMachinePrizeParameterTestParameter slot machine prize parameter test parameter
	 * @param aSlotMachineRestrictionTestParameter slot machine restriction test parameter
	 */
	public BCcSlotMachineConfigurationTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCompetitionId,
			BCiSlotMachinePeriodTestParameter aSlotMachinePeriodTestParameter,
			BCiSlotMachinePrizeCategoryTestParameter aSlotMachinePrizeCategoryTestParameter,
			BCiSlotMachinePrizeParameterTestParameter aSlotMachinePrizeParameterTestParameter,
			BCiSlotMachineRestrictionTestParameter aSlotMachineRestrictionTestParameter) {
		super(aUserTestParameter);
		competitionId = aCompetitionId;
		slotMachinePeriodTestParameter = aSlotMachinePeriodTestParameter;
		slotMachinePrizeCategoryTestParameter = aSlotMachinePrizeCategoryTestParameter;
		slotMachinePrizeParameterTestParameter = aSlotMachinePrizeParameterTestParameter;
		slotMachineRestrictionTestParameter = aSlotMachineRestrictionTestParameter;
	}

	@Override
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	@Override
	public BCiSlotMachinePeriodTestParameter getSlotMachinePeriodTestParameter() {
		return slotMachinePeriodTestParameter;
	}

	@Override
	public BCiSlotMachinePrizeCategoryTestParameter getSlotMachinePrizeCategoryTestParameter() {
		return slotMachinePrizeCategoryTestParameter;
	}

	@Override
	public BCiSlotMachinePrizeParameterTestParameter getSlotMachinePrizeParameterTestParameter() {
		return slotMachinePrizeParameterTestParameter;
	}

	@Override
	public BCiSlotMachineRestrictionTestParameter getSlotMachineRestrictionTestParameter() {
		return slotMachineRestrictionTestParameter;
	}
}
