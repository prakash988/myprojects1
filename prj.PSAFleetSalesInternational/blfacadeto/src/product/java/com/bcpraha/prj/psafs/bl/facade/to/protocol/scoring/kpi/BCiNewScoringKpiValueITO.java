package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;

/**
 * <p>
 * Title: {@link BCiNewScoringKpiValueITO}
 * </p>
 * <p>
 * Description: New scoring kpi value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2023 15:31
 */
@PlTO
public interface BCiNewScoringKpiValueITO extends BCiScoringKpiValueITO {

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return scoring kpi type
	 */
	BCnScoringKpiType getScoringKpiType();

}
