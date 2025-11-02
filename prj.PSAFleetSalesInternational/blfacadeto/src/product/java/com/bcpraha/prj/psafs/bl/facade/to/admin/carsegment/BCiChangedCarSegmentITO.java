package com.bcpraha.prj.psafs.bl.facade.to.admin.carsegment;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCarSegmentITO}
 * </p>
 * <p>
 * Description: Changed car segment ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.02.2021 12:05
 */
@PlTO
public interface BCiChangedCarSegmentITO extends BCiCarSegmentITO, BCiVersionable {

	/**
	 * Gets car segment id.
	 *
	 * @return the car segment id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	BCcDataId getCarSegmentId();

}
