package com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiTrophyListContextDataOTO}
 * </p>
 * <p>
 * Description: Salesman trophy list context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2019 9:15
 */
@PlTO
public interface BCiTrophyListContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return the identifier of the step
	 */
	BCcDataId getTrophyStepId();

	/**
	 * @return is active filter
	 */
	boolean isActive();

}
