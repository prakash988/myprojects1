package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePanelOTO}
 * </p>
 * <p>
 * Description: Slot machine panel OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 9. 8. 2017 9:17:09
 * @version $Rev$
 */
@PlTO
public interface BCiSlotMachinePanelOTO extends BCiOutputDataObject {

	/**
	 * @return slot machine
	 */
	@Valid
	BCiSlotMachineOTO getSlotMachine();

	/**
	 * @return slot machine lever
	 */
	@Valid
	BCiSlotMachineLeverOTO getLever();

	/**
	 * @return slot machine background id
	 */
	BCcDataId getSlotMachineBackgroundImageId();

}
