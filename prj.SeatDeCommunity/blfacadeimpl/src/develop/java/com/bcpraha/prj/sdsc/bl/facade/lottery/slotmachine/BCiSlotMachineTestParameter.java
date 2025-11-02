package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSlotMachineTestParameter}
 * </p>
 * <p>
 * Description: Slot machine test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 15:31
 */
public interface BCiSlotMachineTestParameter extends BCiCommonTestParameter {

	/**
	 * @return Identifier of the competition
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return use extra coins
	 */
	boolean getUseExtraCoins();

	/**
	 * @return expected exceptions
	 */
	BCiSlotMachineExpectedExceptions getExpectedExceptions();

}
