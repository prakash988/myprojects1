package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewSlotMachinePeriodITO}
 * </p>
 * <p>
 * Description: New slot machine period ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.09.2017 9:54
 */
@PlTO
public interface BCiNewSlotMachinePeriodITO extends BCiSlotMachinePeriodITO {

	/**
	 * @return the identifier of the competition
	 */
	@Nullable(false)
	BCcDataId getCompetitionId();

}
