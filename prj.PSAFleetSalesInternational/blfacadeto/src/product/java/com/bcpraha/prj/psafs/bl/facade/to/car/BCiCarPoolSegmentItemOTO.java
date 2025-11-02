package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCarPoolSegmentItemOTO}
 * </p>
 * <p>
 * Description: Car pool segment item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 14:11
 */
public interface BCiCarPoolSegmentItemOTO extends BCiOutputDataObject {

	/**
	 * @return car segment id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_SEGMENT_ENTITY.CAR_SEGMENT_ID_NULLABLE)
	BCcDataId getCarSegmentId();

	/**
	 * @return car segment title
	 */
	@Nullable(value = false)
	String getCarSegmentTitle();

	/**
	 * @return car segment tooltip
	 */
	String getCarSegmentTooltip();

}