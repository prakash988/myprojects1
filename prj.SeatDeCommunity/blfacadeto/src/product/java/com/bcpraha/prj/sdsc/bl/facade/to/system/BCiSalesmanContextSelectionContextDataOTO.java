package com.bcpraha.prj.sdsc.bl.facade.to.system;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiSalesmanContextSelectionContextDataOTO}
 * </p>
 * <p>
 * Description: Salesman context selection context OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2019 11:26
 */
@PlTO
public interface BCiSalesmanContextSelectionContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return the identifier of the competition
	 */
	BCcDataId getCompetitionId();

}
