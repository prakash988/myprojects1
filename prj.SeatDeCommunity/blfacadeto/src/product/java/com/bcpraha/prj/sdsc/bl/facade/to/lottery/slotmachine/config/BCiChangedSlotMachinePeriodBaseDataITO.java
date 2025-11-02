package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedSlotMachinePeriodBaseDataITO}
 * </p>
 * <p>
 * Description: Changed slot machine period ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.09.2017 9:56
 */
@PlTO
public interface BCiChangedSlotMachinePeriodBaseDataITO extends BCiSlotMachinePeriodITO, BCiVersionable {

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

}
