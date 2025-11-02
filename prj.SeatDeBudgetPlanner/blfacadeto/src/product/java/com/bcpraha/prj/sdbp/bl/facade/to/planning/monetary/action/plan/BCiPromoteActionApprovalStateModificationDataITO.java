package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiPromoteActionApprovalStateModificationDataITO}
 * </p>
 * <p>
 * Description: Promote action approval state modification data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/5/2020 4:02 PM
 */
@PlTO
public interface BCiPromoteActionApprovalStateModificationDataITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return promote action section approval  id
	 */
	@NotNull
	BCcDataId getPromoteActionSectionApprovalId();

	/**
	 * @return budget section state
	 */
	@NotNull
	BCnPromoteActionApprovalState getPromoteActionApprovalState();

}
