package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewSlotMachineRestrictionITO}
 * </p>
 * <p>
 * Description: New slot machine restriction ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.11.2017 15:04
 */
@PlTO
public interface BCiNewSlotMachineRestrictionITO extends BCiSlotMachineRestrictionITO {

	/**
	 * @return competition id
	 */
	BCcDataId getCompetitionId();

}
