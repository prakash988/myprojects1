package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionVersionModificationResultOTO}
 * </p>
 * <p>
 * Description: Promote action version modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.03.2020 15:49
 */
@PlTO
public interface BCiPromoteActionVersionModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is validation success
	 */
	boolean isSuccess();

	/**
	 * @return is necessary to reset all promote action plan data
	 */
	boolean isResetOfPromoteActionPlanRequired();

}
