package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPromoteActionVersionOverviewOTO}
 * </p>
 * <p>
 * Description: promote action version overview
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/4/2020 9:49 AM
 */
@PlTO
public interface BCiPromoteActionVersionOverviewOTO extends BCiOutputDataObject {

	/**
	 * Gets budget pending approval count
	 *
	 * @return budget pending approval count
	 */
	Integer getBudgetPendingApprovalCount();

	/**
	 * Gets toc pending approval count
	 *
	 * @return pending approval count
	 */
	Integer getTocPendingApprovalCount();

	/**
	 * Gets budget pending approval total count
	 *
	 * @return budget pending approval total count
	 */
	Integer getBudgetPendingApprovalTotalCount();

	/**
	 * Gets toc pending approval total count
	 *
	 * @return pending approval total count
	 */
	Integer getTocPendingApprovalTotalCount();

	/* Action permissions */

	/**
	 * Gets view promote action version list permission level
	 *
	 * @return view promote action version list permission level
	 */
	BCnPermissionLevel getViewPromoteActionVersionListPermissionLevel();

}
