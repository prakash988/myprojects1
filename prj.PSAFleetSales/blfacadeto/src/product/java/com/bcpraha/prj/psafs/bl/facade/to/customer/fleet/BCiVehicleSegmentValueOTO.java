package com.bcpraha.prj.psafs.bl.facade.to.customer.fleet;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiVehicleSegmentValueOTO}
 * </p>
 * <p>
 * Description: The vehicle segment value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 2. 12. 2013 13:16:38
 * @version $Rev$
 */
@PlTO
public interface BCiVehicleSegmentValueOTO extends BCiOutputDataObject {

	/**
	 * @return the total number of vehicles in the segment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.TOTAL_VEHICLE_COUNT_NULLABLE)
	Integer getTotalVehicleCount();

	/**
	 * @return the total number of vehicles in the segment but only for the mandant/brand
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.MANDANT_VEHICLE_COUNT_NULLABLE)
	Integer getMandantVehicleCount();
	
}
