package com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarBrandITO}
 * </p>
 * <p>
 * Description: Car brand ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 12:04
 */
@PlTO
public interface BCiCarBrandITO extends BCiInputDataObject {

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

}
