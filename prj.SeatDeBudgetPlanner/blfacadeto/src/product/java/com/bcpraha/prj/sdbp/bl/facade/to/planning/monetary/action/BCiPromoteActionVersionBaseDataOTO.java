package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPromoteActionVersionBaseDataOTO}
 * </p>
 * <p>
 * Description: Promote action version OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.02.2020 15:41
 */
@PlTO
@BlTO
public interface BCiPromoteActionVersionBaseDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return promote action version id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_NULLABLE)
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return promote action version code
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VERSION_NUMBER_NULLABLE)
	Integer getVersionNumber();

	/**
	 * @return the start date of the promote action
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the end date of the promote action
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return volume basic version
	 */
	@Nullable(BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VOLUME_PLANNING_SHEET_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getVolumeBasisVersion();

	/**
	 * @return the car model condition for the promote action
	 */
	@Valid
	@NotNull
	BCiPromoteActionConditionOTO getCarModelCondition();

	/**
	 * @return the customer category condition for the promote action
	 */
	@Valid
	@NotNull
	BCiPromoteActionConditionOTO getCustomerCategoryCondition();

	/**
	 * @return the external action condition for the promote action
	 */
	@Valid
	@NotNull
	BCiPromoteActionConditionOTO getExternalActionCondition();

	/* Permissions */

	/**
	 * @return valid time period modification permission level
	 */
	BCnPermissionLevel getValidTimePeriodModificationPermissionLevel();

	/**
	 * @return volume basis version modification permission level
	 */
	BCnPermissionLevel getVolumeBasisVersionModificationPermissionLevel();

}
