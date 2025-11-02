package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCarModelSetITO}
 * </p>
 * <p>
 * Description: Changed car model set ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2023 10:31
 */
@PlTO
public interface BCiChangedCarModelSetITO extends BCiCarModelSetITO, BCiVersionable {

	/**
	 * @return car model set
	 */
	@Nullable(BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	BCcDataId getCarModelSetId();

}
