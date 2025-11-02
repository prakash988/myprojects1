package com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewSalesAreaITO}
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
public interface BCiNewSalesAreaITO extends BCiSalesAreaITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();

	/**
	 * @return sales area type
	 */
	@Nullable(BCcgTOConstraintMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_TYPE_NULLABLE)
	BCnSalesAreaType getSalesAreaType();

}
