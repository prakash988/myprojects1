package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanDetailOTO}
 * </p>
 * <p>
 * Description: Potential base volume plan detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2021 14:28
 */
@PlTO
public interface BCiPotentialVolumePlanDetailOTO extends BCiOutputDataObject {

	/**
	 * @return potential based volume plan id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	BCcDataId getPotentialVolumePlanId();

	/**
	 * @return plan name
	 */
	String getPlanName();

	/**
	 * @return state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_NULLABLE)
	BCnPotentialVolumePlanningSheetState getState();

	/**
	 * @return created by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.CREATE_USER_ID_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.CREATE_DATE_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.CHANGE_USER_ID_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.CHANGE_DATE_NULLABLE)
	Date getChangedAt();

	/**
	 * @return state changed by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_BY_NULLABLE)
	String getStateChangedByUserName();

	/**
	 * @return state changed at
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SHEET_ENTITY.STATE_CHANGED_AT_NULLABLE)
	Date getStateChangedAt();

	/* tabs */

	/**
	 * @return the dynamic list of protocol requests
	 */
	List<BCiPotentialVolumePlanningSectionViewDescriptorOTO> getPotentialVolumePlanningSectionList();

	/**
	 * @return permission level for accessing plan base data
	 */
	BCnPermissionLevel getViewPotentialBasedVolumePlanTotalDataPermissionLevel();

	/* Action permissions */

	/**
	 * @return permission level for section creation
	 */
	BCnPermissionLevel getPotentialVolumePlanningSectionCreationPermissionLevel();

	/**
	 * @return permission level for report generation
	 */
	BCnPermissionLevel getPotentialVolumePlanReportGenerationPermissionLevel();

	/**
	 * @return potential volume plan data calculation
	 */
	BCnPermissionLevel getPotentialVolumePlanDataCalculationPermissionLevel();

	/**
	 * @return permission level for plan validation
	 */
	BCnPermissionLevel getPotentialVolumePlanValidationPermissionLevel();

	/**
	 * @return permission level for plan publishing
	 */
	BCnPermissionLevel getPotentialVolumePlanPublishingPermissionLevel();

	/**
	 * @return permission level for plan freezing
	 */
	BCnPermissionLevel getPotentialVolumePlanFreezingPermissionLevel();

}
