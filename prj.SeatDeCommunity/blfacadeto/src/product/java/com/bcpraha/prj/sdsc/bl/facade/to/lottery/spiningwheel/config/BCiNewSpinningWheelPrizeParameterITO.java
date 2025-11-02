package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewSpinningWheelPrizeParameterITO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 13:02
 */
@PlTO
public interface BCiNewSpinningWheelPrizeParameterITO extends BCiSpinningWheelPrizeParameterITO {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeCategoryId();
}
