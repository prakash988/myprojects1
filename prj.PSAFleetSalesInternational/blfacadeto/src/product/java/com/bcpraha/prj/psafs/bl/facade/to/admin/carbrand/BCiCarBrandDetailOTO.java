package com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarBrandDetailOTO}
 * </p>
 * <p>
 * Description: Car brand detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 11:54
 */
@PlTO
public interface BCiCarBrandDetailOTO extends BCiVersionable, BCiOutputDataObject {

	/**
	 * Gets car brand id.
	 *
	 * @return the car brand id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_ID_NULLABLE)
	BCcDataId getCarBrandId();

	/**
	 * Gets car brand code.
	 *
	 * @return the car brand code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_CODE_LENGTH)
	String getCarBrandCode();

	/**
	 * Gets car brand name.
	 *
	 * @return the car brand name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_NAME_LENGTH)
	String getCarBrandName();

	/**
	 * Gets car brand modification permission level.
	 *
	 * @return the car brand modification permission level
	 */
	BCnPermissionLevel getCarBrandModificationPermissionLevel();

	/**
	 * Gets car brand deletion permission level.
	 *
	 * @return the car brand deletion permission level
	 */
	BCnPermissionLevel getCarBrandDeletionPermissionLevel();

}
