package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCarModelITO}
 * </p>
 * <p>
 * Description: Changed car model ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.07.2023 16:37
 */
@PlTO
public interface BCiChangedCarModelITO extends BCiCarModelITO, BCiVersionable {

	/**
	 * @return car model id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	BCcDataId getCarModelId();

}
