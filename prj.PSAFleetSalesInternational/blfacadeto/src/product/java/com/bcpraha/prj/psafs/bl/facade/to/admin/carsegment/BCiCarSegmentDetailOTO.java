package com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarSegmentDetailOTO}
 * </p>
 * <p>
 * Description: Car segment detail OTO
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
public interface BCiCarSegmentDetailOTO extends BCiVersionable, BCiOutputDataObject {

	/**
	 * Gets car segment id.
	 *
	 * @return the car segment id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	BCcDataId getCarSegmentId();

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

	/**
	 * Gets car segment modification permission level.
	 *
	 * @return the car segment modification permission level
	 */
	BCnPermissionLevel getCarSegmentModificationPermissionLevel();

	/**
	 * Gets car segment deletion permission level.
	 *
	 * @return the car segment deletion permission level
	 */
	BCnPermissionLevel getCarSegmentDeletionPermissionLevel();

}
