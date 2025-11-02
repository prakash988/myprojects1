package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeDataOTO}
 * </p>
 * <p>
 * Description: Slot machine prize data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.08.2017 15:01
 */
@PlTO
public interface BCiSlotMachinePrizeDataOTO extends BCiOutputDataObject {

	/**
	 * @return slot machine data
	 */
	@Valid
	BCiSlotMachineDataOTO getSlotMachineData();

	/**
	 * @return slot machine prize panel
	 */
	@Valid
	BCiSlotMachinePrizeOverviewPanelOTO getSlotMachinePrizeOverviewPanel();

}
