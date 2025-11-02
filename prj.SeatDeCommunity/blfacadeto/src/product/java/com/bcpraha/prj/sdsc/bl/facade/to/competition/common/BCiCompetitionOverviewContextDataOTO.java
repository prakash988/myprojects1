package com.bcpraha.prj.sdsc.bl.facade.to.competition.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCompetitionOverviewContextDataOTO}
 * </p>
 * <p>
 * Description: Competition overview context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.02.2019 15:16
 */
@PlTO
public interface BCiCompetitionOverviewContextDataOTO extends BCiCompetitionContextDataOTO {

	/**
	 * @return competition overview
	 */
	BCcDataId getCompetitionOverviewId();

}
