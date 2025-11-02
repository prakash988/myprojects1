package com.bcpraha.prj.psafs.bl.facade.to.admin.carbrand;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCarBrandITO}
 * </p>
 * <p>
 * Description: Changed car brand ITO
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
public interface BCiChangedCarBrandITO extends BCiCarBrandITO, BCiVersionable {

	/**
	 * Gets car brand id.
	 *
	 * @return the car brand id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_ID_NULLABLE)
	BCcDataId getCarBrandId();

}
