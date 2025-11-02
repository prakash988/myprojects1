package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineGameResultOTO}
 * </p>
 * <p>
 * Description: Slot machine game result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 2. 8. 2017 11:58:18
 * @version $Rev$
 */
@PlTO
public interface BCiSlotMachineGameResultOTO extends BCiOutputDataObject {

	/**
	 * @return game result data
	 */
	@Valid
	BCiSlotMachineGameResultDataOTO getGameResultData();

	/**
	 * @return slot machine data
	 */
	@Valid
	BCiSlotMachineDataOTO getSlotMachineData();

}
