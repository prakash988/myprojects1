package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewSpinningWheelPeriodITO}
 * </p>
 * <p>
 * Description: New spinning wheel period ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 15:47
 */
@PlTO
public interface BCiNewSpinningWheelPeriodITO extends BCiSpinningWheelPeriodITO {

	/**
	 * @return the identifier of the competition
	 */
	@Nullable(false)
	BCcDataId getCompetitionId();
}
