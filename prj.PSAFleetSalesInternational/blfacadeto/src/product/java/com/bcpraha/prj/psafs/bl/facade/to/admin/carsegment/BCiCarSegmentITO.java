package com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarSegmentITO}
 * </p>
 * <p>
 * Description: Car segment ITO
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
public interface BCiCarSegmentITO extends BCiInputDataObject {

	/**
	 * Gets market id
	 *
	 * @return market id
	 */
	@Nullable(value = false)
	BCcDataId getMarketId();

	/**
	 * Gets car segment code.
	 *
	 * @return the car segment code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_CODE_LENGTH)
	String getCarSegmentCode();

	/**
	 * Gets car segment name.
	 *
	 * @return the car segment name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_NAME_LENGTH)
	String getCarSegmentName();

	/**
	 * @return car utilization
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_UTILIZATION_TYPE_NULLABLE)
	BCnCarUtilizationType getCarUtilizationType();

	/**
	 * Gets market car segment description
	 *
	 * @return market car segment description
	 */
	@Nullable(value = true)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_SEGMENT_DESCRIPTION_LENGTH)
	String getMarketCarSegmentDescription();

	/**
	 * Gets market car models
	 *
	 * @return market car models
	 */
	@Nullable(value = true)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_DESCRIPTION_ENTITY.CAR_MODELS_LENGTH)
	String getMarketCarModels();

}
