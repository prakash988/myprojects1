package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarModelDetailOTO}
 * </p>
 * <p>
 * Description: Car model detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.07.2023 16:28
 */
@PlTO
@BlTO
public interface BCiCarModelDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return car model id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	BCcDataId getCarModelId();

	/**
	 * @return the carModelSetCode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_LENGTH)
	String getCarModelCode();

	/**
	 * @return the carModelSetName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_LENGTH)
	String getCarModelName();

	/**
	 * @return car brand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_BRAND_NULLABLE)
	BCnCarBrand getCarBrand();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return the created by user name
	 */
	//@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_NULLABLE)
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

	/* Field permissions */

	/**
	 * @return the carmodel code field permission level
	 */
	BCnPermissionLevel getCarModelCodeFieldPermissionLevel();

	/**
	 * @return the car brand field permission level
	 */
	BCnPermissionLevel getCarBrandFieldPermissionLevel();

	/**
	 * @return the active field permission level
	 */
	BCnPermissionLevel getActiveFieldPermissionLevel();


	/* Action securities */

	/**
	 * Indicates whether "car model" can be modified or not
	 *
	 * @return permission level for the "car model" modified
	 */
	BCnPermissionLevel getCarModelModificationPermissionLevel();

	/**
	 * Indicates whether "car model" can be deleted or not
	 *
	 * @return permission level for the "car model" deletion
	 */
	BCnPermissionLevel getCarModelDeletionPermissionLevel();

}
