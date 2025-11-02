package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePreviewITO}
 * </p>
 * <p>
 * Description: Slot machine preview ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.11.2017 12:20
 */
@PlTO
public interface BCiSlotMachinePreviewITO extends BCiInputDataObject {

	/**
	 * @return slot machine period
	 */
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return slot machine image
	 */
	BCcDataId getSlotMachineImageId();

	/**
	 * @return preview date
	 */
	Date getPreviewDate();

}
