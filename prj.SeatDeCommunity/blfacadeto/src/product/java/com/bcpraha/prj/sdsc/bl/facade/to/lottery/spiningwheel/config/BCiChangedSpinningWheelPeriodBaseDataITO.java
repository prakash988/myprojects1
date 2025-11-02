package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedSpinningWheelPeriodBaseDataITO}
 * </p>
 * <p>
 * Description: Changed spinning wheel period ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 16:13
 */
@PlTO
public interface BCiChangedSpinningWheelPeriodBaseDataITO extends BCiSpinningWheelPeriodITO, BCiVersionable {

	/**
	 * @return spinning wheel period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSpinningWheelPeriodId();
}
