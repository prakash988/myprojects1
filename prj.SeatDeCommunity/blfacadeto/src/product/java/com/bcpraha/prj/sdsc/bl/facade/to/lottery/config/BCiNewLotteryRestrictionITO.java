package com.bcpraha.prj.sdsc.bl.facade.to.lottery.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewLotteryRestrictionITO}
 * </p>
 * <p>
 * Description: New lottery restriction ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:54
 */
@PlTO
public interface BCiNewLotteryRestrictionITO extends BCiLotteryRestrictionITO {

	/**
	 * @return competition id
	 */
	BCcDataId getCompetitionId();
}
