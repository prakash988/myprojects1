package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineOTO}
 * </p>
 * <p>
 * Description: Slot machine OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 2. 8. 2017 10:21:35
 */
@PlTO
public interface BCiSlotMachineOTO extends BCiComponentSkinOTO {

	/**
	 * @return image id list
	 */
	List<BCcDataId> getImageIdList();

	/**
	 * @return slot machine start delay
	 */
	Integer getSlotMachineStartDelay();

}
