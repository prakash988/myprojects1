package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCarModelSetITO}
 * </p>
 * <p>
 * Description: Changed car model set ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2018 12:28
 */
@PlTO
public interface BCiChangedCarModelSetITO extends BCiCarModelSetITO, BCiVersionable {

	/**
	 * @return car model set id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	BCcDataId getCarModelSetId();
}
