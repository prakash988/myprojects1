package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedSpinningWheelPrizeParameterITO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter id
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 13:06
 */
@PlTO
public interface BCiChangedSpinningWheelPrizeParameterITO extends BCiSpinningWheelPrizeParameterITO, BCiVersionable {

	/**
	 * @return spinning wheel prize parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeParameterId();
}
