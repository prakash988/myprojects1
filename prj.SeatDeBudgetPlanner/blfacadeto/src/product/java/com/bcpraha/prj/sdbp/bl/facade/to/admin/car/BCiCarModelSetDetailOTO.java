package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarModelSetDetailOTO}
 * </p>
 * <p>
 * Description: Car model set detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2023 9:53
 */
@PlTO
@BlTO
public interface BCiCarModelSetDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return car model set
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	BCcDataId getCarModelSetId();

	/**
	 * @return planning year
	 */
	@Nullable(false)
	Integer getYear();

	/**
	 * Gets planning instrument type
	 *
	 * @return Planning instrument type
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE)
	BCnPlanningInstrumentType getPlanningInstrumentType();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return the created by user name
	 */
	//@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	//@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the changed by user name
	 */
//	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
//	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/**
	 * @return car model list
	 */
	@Valid
	@NotNull
	List<BCiCarModelSetMemberItemOTO> getCarModelList();

	/* Field permissions */

	/**
	 * @return the "year" field permission level
	 */
	BCnPermissionLevel getYearFieldPermissionLevel();

	/**
	 * @return the "planning instrument type" field permission level
	 */
	BCnPermissionLevel getPlanningInstrumentTypeFieldPermissionLevel();

	/**
	 * @return the active field permission level
	 */
	BCnPermissionLevel getActiveFieldPermissionLevel();


	/* Action securities */

	/**
	 * Indicates whether "car model set" can be modified or not
	 *
	 * @return permission level for the "car model set" modified
	 */
	BCnPermissionLevel getCarModelSetModificationPermissionLevel();

	/**
	 * Indicates whether "car model set" can be deleted or not
	 *
	 * @return permission level for the "car model set" deletion
	 */
	BCnPermissionLevel getCarModelSetDeletionPermissionLevel();

}
