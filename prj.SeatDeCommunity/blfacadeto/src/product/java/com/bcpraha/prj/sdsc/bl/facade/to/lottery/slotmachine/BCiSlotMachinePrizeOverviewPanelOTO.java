package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeOverviewPanelOTO}
 * </p>
 * <p>
 * Description: Slot machine prize panel OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 9. 8. 2017 9:38:09
 * @version $Rev$
 */
@PlTO
public interface BCiSlotMachinePrizeOverviewPanelOTO extends BCiOutputDataObject {

	/**
	 * @return slot machine prize list
	 */
	@Valid
	List<BCiSlotMachinePrizeOverviewOTO> getSlotMachinePrizeOverviewList();

}
