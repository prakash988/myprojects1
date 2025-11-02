package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionDataOTO}
 * </p>
 * <p>
 * Description: Potential based volume plan section data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2021 14:34
 */
@PlTO
public interface BCiPotentialVolumePlanningSectionDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return potential volume plan section id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	BCcDataId getPotentialVolumePlanningSectionId();

	/**
	 * @return section name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_LENGTH)
	String getPlanningSectionName();

	/**
	 * @return section type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_TYPE_NULLABLE)
	BCnPotentialVolumePlanningSectionType getPlanningSectionType();

	/**
	 * @return available planning section type list
	 */
	List<BCnPotentialVolumePlanningSectionType> getAvailablePlanningSectionTypeList();

	/**
	 * @return get planning sections conditions
	 */
	@Valid
	BCiPotentialVolumePlanningSectionConditionsOTO getPlanningSectionConditions();

	/**
	 * @return car model data
	 */
	@Valid
	BCiPotentialVolumePlanCarModelDataOTO getCarModelData();

	/* Permissions */

	/**
	 * @return permission level for section modification
	 */
	BCnPermissionLevel getPotentialVolumePlanningSectionModificationPermissionLevel();

	/**
	 * @return permission level for section deletion
	 */
	BCnPermissionLevel getPotentialVolumePlanningSectionDeletionPermissionLevel();

}
