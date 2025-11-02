package com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedSalesAreaITO}
 * </p>
 * <p>
 * Description: New sales area ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.11.2021 16:03
 */
@PlTO
public interface BCiChangedSalesAreaITO extends BCiSalesAreaITO, BCiVersionable {

	/**
	 * Gets kam district id.
	 *
	 * @return the kam district id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	BCcDataId getSalesAreaId();

}
