package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarModelITO}
 * </p>
 * <p>
 * Description: Car model ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.07.2023 16:35
 */
@PlTO
public interface BCiCarModelITO extends BCiInputDataObject {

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

}
