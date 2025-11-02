package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiPromoteActionDetailOTO}
 * </p>
 * <p>
 * Description: Promote action detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2019 14:16
 */
@PlTO
public interface BCiPromoteActionDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return the unique code of the promote action
	 */
	String getPromoteActionCode();

	/**
	 * @return the name of the promote action
	 */
	String getPromoteActionName();

	/**
	 * @return promote action type name
	 */
	String getPromoteActionTypeName();

	/**
	 * @return promote action type group name
	 */
	String getPromoteActionTypeGroupName();

	/**
	 * @return the data source type
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return sales type
	 */
	BCnPromoteActionSalesType getSalesType();

	/**
	 * @return planning year
	 */
	Integer getPlanningYear();

	/**
	 * @return selected promote action version is
	 */
	BCcDataId getSelectedPromoteActionVersionId();

	/**
	 * @return promote action plan version list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionVersionInfoItemOTO> getPromoteActionVersionInfoList();

	/* Activity permissions */

	/**
	 * Indicates whether "promote action" can be deleted or not
	 *
	 * @return permission level for the "promote action" deletion
	 */
	BCnPermissionLevel getPromoteActionDeletionPermissionLevel();

	/* View/Tab permissions */

	/**
	 * @return permission level for accessing promote action data
	 */
	BCnPermissionLevel getViewPromoteActionDataPermissionLevel();

	/**
	 * @return permission level for accessing promote action plan data
	 */
	BCnPermissionLevel getViewPromoteActionPlanDataPermissionLevel();

	/**
	 * @return permission level for accessing promote action toc data
	 */
	BCnPermissionLevel getViewPromoteActionPlanTocDataPermissionLevel();

	/**
	 * @return permission level for accessing external incentive action list
	 */
	BCnPermissionLevel getViewExternalIncentiveActionListPermissionLevel();

	/**
	 * @return permission level for accessing external bank action list
	 */
	BCnPermissionLevel getViewExternalBankActionListPermissionLevel();

	/**
	 * @return permission level for accessing promote action promote action statistics data
	 */
	BCnPermissionLevel getViewPromoteActionStatisticsDataPermissionLevel();

	/**
	 * @return permission level for accessing promote action document list
	 */
	BCnPermissionLevel getViewPromoteActionDocumentListPermissionLevel();
}
