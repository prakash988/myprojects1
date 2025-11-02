package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewSlotMachinePrizeCategoryITO}
 * </p>
 * <p>
 * Description: New slot machine prize category ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.10.2017 10:54
 */
@PlTO
public interface BCiNewSlotMachinePrizeCategoryITO extends BCiSlotMachinePrizeCategoryITO {

	/**
	 *
	 * @return identifier of the slot machine period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

}
