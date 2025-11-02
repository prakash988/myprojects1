package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionPlanModificationResultOTO}
 * </p>
 * <p>
 * Description: Promote action plan modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.02.2020 9:00
 */
@PlTO
public interface BCiPromoteActionPlanModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is validation success
	 */
	boolean isSuccess();

	/**
	 * @return is necessary to reset all promote action approvals
	 */
	boolean isResetOfAllPromoteActionApprovalsRequired();

}
