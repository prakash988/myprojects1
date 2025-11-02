package com.bcpraha.prj.sdbp.bl.facade.to.admin.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedCustomerCategoryStructureMemberITO}
 * </p>
 * <p>
 * Description: Customer category structure common member detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2023 12:48
 */
@PlTO
public interface BCiChangedCustomerCategoryStructureMemberITO extends BCiCustomerCategoryStructureMemberITO {

	/**
	 * Gets customer category.
	 *
	 * @return the customer category
	 */
	@Nullable(BCcgTOConstraintMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	BCcDataId getCustomerCategoryId();

}
