package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiChangedPromoteActionVersionDataITO}
 * </p>
 * <p>
 * Description: Changed promote action version data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.02.2020 14:33
 */
@PlTO
public interface BCiChangedPromoteActionVersionDataITO
		extends BCiCommonPromoteActionDataITO<BCiChangedPromoteActionITO, BCiChangedPromoteActionVersionITO> {

	/**
	 * @return is reset the promote action plan enabled
	 */
	boolean isResetOfPromoteActionPlanEnabled();
}
