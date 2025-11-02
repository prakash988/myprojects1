package com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerOriginITO}
 * </p>
 * <p>
 * Description: Changed customer origin ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:22
 */
@PlTO
public interface BCiChangedCustomerOriginITO extends BCiCustomerOriginITO, BCiVersionable {

	/**
	 * Gets identifier of the customer origin
	 *
	 * @return identifier of the customer origin
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.CUSTOMER_ORIGIN_ID_NULLABLE)
	BCcDataId getCustomerOriginId();

}
