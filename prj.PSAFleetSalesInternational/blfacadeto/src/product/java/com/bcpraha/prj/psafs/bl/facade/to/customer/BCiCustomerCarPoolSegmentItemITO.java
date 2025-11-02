package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerCarPoolSegmentItemITO}
 * </p>
 * <p>
 * Description: Customer car pool segment item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.12.2020 12:41
 */
@PlTO
public interface BCiCustomerCarPoolSegmentItemITO extends BCiInputDataObject {

	/**
	 * @return the total number of cars in the segment
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	BCcDataId getCarSegmentId();

	/**
	 * {@link BCiCustomerCarPoolDescriptionOTO#getIdent()} is used as the map key
	 *
	 * @return the map of the car counts
	 */
	@Nullable(false)
	Map<String, Integer> getCarCountMap();
}
