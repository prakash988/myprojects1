package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedSlotMachinePrizeParameterITO}
 * </p>
 * <p>
 * Description: Slot machine prize parameter id
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.10.2017 8:16
 */
@PlTO
public interface BCiChangedSlotMachinePrizeParameterITO extends BCiSlotMachinePrizeParameterITO, BCiVersionable {

	/**
	 * @return slot machine prize parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	BCcDataId getSlotMachinePrizeParameterId();

}
