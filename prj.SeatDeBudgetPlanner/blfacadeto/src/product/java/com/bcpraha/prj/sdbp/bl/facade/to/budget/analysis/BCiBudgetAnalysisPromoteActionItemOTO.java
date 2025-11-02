package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisPromoteActionItemOTO}
 * </p>
 * <p>
 * Description: Budget analysis promote action item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.04.2021 15:00
 */
@PlTO(idProperty = "promoteActionId")
public interface BCiBudgetAnalysisPromoteActionItemOTO extends BCiOutputDataObject {

	/**
	 * @return promote action id
	 */
	@NotNull
	BCcDataId getPromoteActionId();

	/**
	 * @return is selected
	 */
	boolean isSelected();

	/**
	 * @return the the unique code of the promote action
	 */
	String getPromoteActionCode();

	/**
	 * @return the name of the promote action
	 */
	String getPromoteActionName();

	/**
	 * @return the promote action type budget group name
	 */
	String getPromoteActionTypeBudgetGroupName();

	/**
	 * @return the data source types
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return the sales type
	 */
	BCnPromoteActionSalesType getSalesType();

	/**
	 * @return promote action version
	 */
	BCiKeyValueOTO<BCcDataId, String> getPromoteActionVersion();

	/**
	 * @return the valid since
	 */
	Date getValidSince();

	/**
	 * @return the end date of the promote action
	 */
	Date getValidUntil();

	/**
	 * @return volume basis version
	 */
	String getVolumeBasisVersion();

	/**
	 * @return tooltip
	 */
	String getVolumeBasisVersionTooltip();

	/**
	 * @return the valid period warning flag
	 */
	boolean isValidPeriodWarning();

	/**
	 * @return promote action version modification permission level
	 */
	BCnPermissionLevel getPromoteActionVersionModificationPermissionLevel();

}
