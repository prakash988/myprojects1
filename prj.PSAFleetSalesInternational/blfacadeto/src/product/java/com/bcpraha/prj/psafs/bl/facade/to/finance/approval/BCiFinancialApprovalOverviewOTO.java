package com.bcpraha.prj.psafs.bl.facade.to.finance.approval;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalOverviewOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.03.2023 10:05
 */
@PlTO
public interface BCiFinancialApprovalOverviewOTO extends BCiOutputDataObject {

	/**
	 * Gets the selected authorization group. If the user is <code>null</code>, "all" users are considered
	 *
	 * @return the identifier of the kam responsible user
	 */
	@Valid
	BCiKeyValueOTO<BCcDataId, String> getAuthorizationGroup();

	/**
	 * @return pending authorizations
	 */
	@Valid
	@NotNull
	BCiFinancialApprovalOverviewItemOTO getPendingAuthorizations();

	/**
	 * @return permission level for accessing financial approval list
	 */
	BCnPermissionLevel getViewFinancialApprovalListPermissionLevel();

}
