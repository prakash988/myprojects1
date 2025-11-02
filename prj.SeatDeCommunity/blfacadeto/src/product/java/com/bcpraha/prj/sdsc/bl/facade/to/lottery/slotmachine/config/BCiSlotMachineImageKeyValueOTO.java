package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineImageKeyValueOTO}
 * </p>
 * <p>
 * Description: Image OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2017 13:31
 */
@PlTO
public interface BCiSlotMachineImageKeyValueOTO extends BCiSlotMachineImageFieldKeyValueOTO {

	/**
	 * @return slot machine image id
	 */
	BCcDataId getSlotMachineImageId();

	/**
	 * @return title
	 */
	String getTitle();

}
