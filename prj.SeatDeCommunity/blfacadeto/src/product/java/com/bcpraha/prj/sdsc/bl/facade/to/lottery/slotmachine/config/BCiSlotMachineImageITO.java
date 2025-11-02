package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineImageITO}
 * </p>
 * <p>
 * Description: Slot machine image ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.09.2017 16:36
 */
@PlTO
public interface BCiSlotMachineImageITO extends BCiInputDataObject {

	/**
	 * @return slot machine image id
	 */
	@Nullable(value = true)
	BCcDataId getSlotMachineImageId();

	/**
	 * @return image id
	 */
	@Nullable(value = false)
	BCcDataId getImageId();

	/**
	 * @return title
	 */
	String getTitle();
}
