package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewSpinningWheelPrizeCategoryITO}
 * </p>
 * <p>
 * Description: New spinning wheel prize category ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:10
 */
@PlTO
public interface BCiNewSpinningWheelPrizeCategoryITO extends BCiSpinningWheelPrizeCategoryITO {

	/**
	 * @return identifier of the spinning wheel period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSpinningWheelPeriodId();
}
