package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanDetailOTO}
 * </p>
 * <p>
 * Description: New volume forecast plan OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.05.2022 14:46
 */
@PlTO
public interface BCiVolumeForecastPlanDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return potential based volume plan id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	BCcDataId getVolumeForecastPlanId();

	/**
	 * @return plan name
	 */
	String getPlanName();

	/**
	 * @return description
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPL_PLANNING_SHEET_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

	/**
	 * @return created by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PLANNING_SHEET_ENTITY.CREATE_USER_ID_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PLANNING_SHEET_ENTITY.CREATE_DATE_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the planning sheet state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PLANNING_SHEET_ENTITY.STATE_NULLABLE)
	BCnPlanningSheetState getState();

	/**
	 * @return state changed by user name
	 */
	String getPublishedByUserName();

	/**
	 * @return state changed at
	 */
	Date getPublishedAt();

	/* Permissions */

	/**
	 * @return permission level for the "volume forecast plan" data export
	 */
	BCnPermissionLevel getVolumeForecastPlanDataExportPermissionLevel();

	/**
	 * @return permission level for the "volume forecast plan" publishing
	 */
	BCnPermissionLevel getVolumeForecastPlanPublishingPermissionLevel();

}
