package com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewCustomerOriginITO}
 * </p>
 * <p>
 * Description: New customer origin ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:21
 */
@PlTO
public interface BCiNewCustomerOriginITO extends BCiCustomerOriginITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

}
