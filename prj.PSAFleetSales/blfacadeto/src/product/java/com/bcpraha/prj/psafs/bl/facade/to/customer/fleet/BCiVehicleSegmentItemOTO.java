package com.bcpraha.prj.psafs.bl.facade.to.customer.fleet;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiVehicleSegmentItemOTO}
 * </p>
 * <p>
 * Description: The vehicle segment item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 2. 12. 2013 13:17:49
 * @version $Rev$
 */
@PlTO
public interface BCiVehicleSegmentItemOTO extends BCiVehicleSegmentValueOTO {

	/**
	 * @return the total number of vehicles in the segment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_ID_NULLABLE)
	BCcDataId getVehicleSegmentId();

	/**
	 * @return the total number of vehicles in the segment
	 */
	@Size(max = BCcgTOConstraintMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_NAME_LENGTH
			+ BCcgTOConstraintMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_DESCRIPTION_LENGTH + 4)
	@Nullable(value = BCcgTOConstraintMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_NAME_NULLABLE)
	String getVehicleSegmentName();

}
