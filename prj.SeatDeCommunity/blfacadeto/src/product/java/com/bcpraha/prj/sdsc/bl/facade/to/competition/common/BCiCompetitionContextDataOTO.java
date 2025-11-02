package com.bcpraha.prj.sdsc.bl.facade.to.competition.common;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiCompetitionContextDataOTO}
 * </p>
 * <p>
 * Description: Competition context data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.12.2018 14:56
 */
@PlTO
public interface BCiCompetitionContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return the identifier of the competition
	 */
	@NotNull
	BCcDataId getCompetitionId();

	/**
	 * @return the competition code
	 */
	@NotNull
	String getCompetitionCode();

	/**
	 * @return competition name
	 */
	String getCompetitionName();
}
